package uz.salikhdev;

import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.ReplyKeyboardMarkup;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.buttons.KeyboardButton;
import org.telegram.telegrambots.meta.api.objects.replykeyboard.buttons.KeyboardRow;

import java.util.ArrayList;
import java.util.List;

public class AllMenus {

    GameController gameController = new GameController(LocalStorage.loadAndGetData());

    public SendMessage askName(String chatId) {
        SendMessage sendMessage = new SendMessage();
        sendMessage.setChatId(chatId);
        sendMessage.setText("Assalomu alaykum! Botga xush kelibsiz. Ismingizni kiriting :");

        return sendMessage;
    }

    public SendMessage askSurName(String chatId) {
        SendMessage sendMessage = new SendMessage();
        sendMessage.setChatId(chatId);
        sendMessage.setText("Familyani kirgiz :");
        return sendMessage;
    }

    public SendMessage complated(String chatId) {
        SendMessage sendMessage = new SendMessage();
        sendMessage.setChatId(chatId);
        sendMessage.setText("Tabriklaymiz! Siz muvaffaqiyatli ro'yxatdan o'tdingiz 🤩. Davom etish uchun /start ni bosing.");
        return sendMessage;
    }

    public SendMessage mainMenu(String chatId) {

        KeyboardButton startGame = new KeyboardButton("Game Start 🎮");
        KeyboardButton profile = new KeyboardButton("Profile 📝");
        KeyboardButton settings = new KeyboardButton("Setting ⚙");

        KeyboardRow row1 = new KeyboardRow();
        row1.add(startGame);

        KeyboardRow row2 = new KeyboardRow();
        row2.add(profile);
        row2.add(settings);

        List<KeyboardRow> listRow = new ArrayList<>();
        listRow.add(row1);
        listRow.add(row2);

        ReplyKeyboardMarkup markup = new ReplyKeyboardMarkup();
        markup.setKeyboard(listRow);
        markup.setResizeKeyboard(true);

        SendMessage sendMessage = new SendMessage();
        sendMessage.setChatId(chatId);
        sendMessage.setText("Asosiy menyu :");
        sendMessage.setReplyMarkup(markup);

        return sendMessage;
    }

    public SendMessage profileMenu(User user) {

        SendMessage sendMessage = new SendMessage();
        sendMessage.setChatId(user.getChatId());
        sendMessage.setText(
                """
                        👤 Profile :
                        ✍ Ismingiz: %s
                        📝 Familyangiz: %s
                        👛 Pulingiz: %s
                        🕹 O'yinlar soni: %s
                        ✅ To'gri Javoblar: %s
                        ❌ Notogri Javoblar: %s
                        """
                        .formatted(user.getName(), user.getSurName(), user.getCoin(), user.getCountGame(), user.getTrueAnswer(), user.getFalseAnswer())
        );

        KeyboardButton back = new KeyboardButton("Back 🔙");

        KeyboardRow row = new KeyboardRow();
        row.add(back);

        List<KeyboardRow> listRow = new ArrayList<>();
        listRow.add(row);

        ReplyKeyboardMarkup markup = new ReplyKeyboardMarkup();
        markup.setResizeKeyboard(true);
        markup.setKeyboard(listRow);

        sendMessage.setReplyMarkup(markup);
        return sendMessage;
    }

    public SendMessage startGame(String chatId) {

        SendMessage sendMessage = new SendMessage();
        sendMessage.setChatId(chatId);
        sendMessage.setText("O'yinni boshlashga tayyormisiz ?");

        KeyboardButton ha = new KeyboardButton("Ha");
        KeyboardButton yoq = new KeyboardButton("Yo'q");

        KeyboardRow row = new KeyboardRow();
        row.add(ha);
        row.add(yoq);

        List<KeyboardRow> listRow = new ArrayList<>();
        listRow.add(row);

        ReplyKeyboardMarkup markup = new ReplyKeyboardMarkup();
        markup.setResizeKeyboard(true);
        markup.setKeyboard(listRow);

        sendMessage.setReplyMarkup(markup);

        return sendMessage;
    }

    public SendMessage gameStarted(String chatId) {
        SendMessage sendMessage = new SendMessage();
        sendMessage.setChatId(chatId);
        sendMessage.setText("O'yin boshlandi 🔫");
        return sendMessage;
    }

    public SendMessage savolniBerish(User user) {

        SendMessage sendMessage = new SendMessage();
        sendMessage.setChatId(user.getChatId());
        sendMessage.setText(
                "Savol: %s".formatted(gameController.getQuestion())
        );

        int a = 0;
        List<KeyboardRow> list = new ArrayList<>();
        for (int i = 0; i < 2; i++) {
            KeyboardRow row = new KeyboardRow();
            for (int j = 0; j < 2; j++) {
                KeyboardButton button = new KeyboardButton();
                button.setText(gameController.getVariants().get(a));
                row.add(button);
                a++;
            }
            list.add(row);
        }

        ReplyKeyboardMarkup markup = new ReplyKeyboardMarkup();
        markup.setResizeKeyboard(true);
        markup.setKeyboard(list);
        sendMessage.setReplyMarkup(markup);


        return sendMessage;
    }


    public SendMessage nextOrEndQuestion(User user, String text) {

        gameController.chekAnswer(text);

        if (!gameController.isFinish()) {
            return savolniBerish(user);
        }


        user.setCountGame(user.getCountGame() + 1);
        user.setCoin(user.getCoin() + gameController.getCoin());
        user.setFalseAnswer(user.getFalseAnswer() + gameController.getFalseAnswer());
        user.setTrueAnswer(user.getTrueAnswer() + gameController.getTrueAnswer());
        user.setState(UserState.MENU);

        KeyboardButton back = new KeyboardButton("Back 🔙");
        KeyboardRow row = new KeyboardRow();
        row.add(back);

        List<KeyboardRow> listRow = new ArrayList<>();
        listRow.add(row);

        ReplyKeyboardMarkup markup = new ReplyKeyboardMarkup();
        markup.setResizeKeyboard(true);
        markup.setKeyboard(listRow);

        SendMessage sendMessage = SendMessage.builder()
                .chatId(user.getChatId())
                .replyMarkup(markup)
                .text("O'yin yakunlandi! \nTo'g'ri javoblaringiz soni: %s\nNotogri javoblar soni: %s".formatted(gameController.getTrueAnswer(), gameController.getFalseAnswer()))
                .build();

        gameController.clearAll();

        return sendMessage;
    }
}
