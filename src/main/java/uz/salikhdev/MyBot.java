package uz.salikhdev;

import org.telegram.telegrambots.bots.TelegramLongPollingBot;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.Message;
import org.telegram.telegrambots.meta.api.objects.Update;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;

import java.util.ArrayList;

public class MyBot extends TelegramLongPollingBot {

    private ArrayList<User> users = new ArrayList<>();
    private AllMenus menus = new AllMenus();

    @Override
    public String getBotToken() {
        return "8123720747:AAG0YpF8WcNNK_O9EGJzgHICU3KH4oUFAwg";
    }

    @Override
    public String getBotUsername() {
        return "@unicorn_java_google_bot";
    }

    @Override
    public void onUpdateReceived(Update update) {

        if (update.hasMessage()) {
            Message message = update.getMessage();

            User user = findOrCreateUser(message.getChatId().toString());

            if (message.hasText()) {
                String text = message.getText();

                if (user.getState().equals(UserState.START)) {
                    sendMessageToTelegram(menus.askName(user.getChatId()));
                    user.setState(UserState.NAME);
                }
                else if (user.getState().equals(UserState.NAME)) {
                    user.setName(text);
                    sendMessageToTelegram(menus.askSurName(user.getChatId()));
                    user.setState(UserState.SURNAME);
                }
                else if (user.getState().equals(UserState.SURNAME)) {
                    user.setSurName(text);
                    sendMessageToTelegram(menus.complated(user.getChatId()));
                    user.setState(UserState.MENU);
                }
                else if (user.getState().equals(UserState.MENU)) {

                    if (text.equals("Game Start \uD83C\uDFAE")) {
                        sendMessageToTelegram(menus.startGame(user.getChatId()));
                        user.setState(UserState.GAME);
                    } else if (text.equals("Profile \uD83D\uDCDD")) {
                        sendMessageToTelegram(menus.profileMenu(user));
                        user.setState(UserState.PROFILE);
                    } else if (text.equals("Setting ⚙")) {

                        user.setState(UserState.SETTINGS);
                    } else {
                        sendMessageToTelegram(menus.mainMenu(user.getChatId()));
                    }

                }
                else if (user.getState().equals(UserState.PROFILE)) {
                    if (text.equals("Back 🔙")) {
                        sendMessageToTelegram(menus.mainMenu(user.getChatId()));
                        user.setState(UserState.MENU);
                    } else {
                        sendMessageToTelegram(menus.profileMenu(user));
                    }
                }
                else if (user.getState().equals(UserState.GAME)) {

                    if (text.equals("Ha")) {
                        sendMessageToTelegram(menus.gameStarted(user.getChatId()));
                        sendMessageToTelegram(menus.savolniBerish(user));
                        user.setState(UserState.GAME_STARTED);
                    } else if (text.equals("Yo'q")) {
                        sendMessageToTelegram(menus.mainMenu(user.getChatId()));
                        user.setState(UserState.MENU);
                    } else {
                        sendMessageToTelegram(menus.startGame(user.getChatId()));
                    }

                } else if (user.getState().equals(UserState.GAME_STARTED)) {

                    sendMessageToTelegram(menus.nextOrEndQuestion(user, text));

                }
            }
        }
    }


    private void sendMessageToTelegram(SendMessage sendMessage) {
        try {
            execute(sendMessage);
        } catch (TelegramApiException e) {
            System.out.println("Xatolik yuz berdi: " + e.getMessage());
        }
    }

    private User findOrCreateUser(String chatId) {

        for (User user : users) {
            if (user.getChatId().equals(chatId)) {
                return user;
            }
        }

        User newUser = new User(chatId);
        users.add(newUser);

        return newUser;
    }
}
