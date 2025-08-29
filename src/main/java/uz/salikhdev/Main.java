package uz.salikhdev;

import org.telegram.telegrambots.meta.TelegramBotsApi;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;
import org.telegram.telegrambots.updatesreceivers.DefaultBotSession;


public class Main {
    public static void main(String[] args) {

        try {
            TelegramBotsApi bot = new TelegramBotsApi(DefaultBotSession.class);
            bot.registerBot(new MyBot());
            System.out.println("Ishga tushdi");
        } catch (TelegramApiException e) {
            System.out.println("Hatolik");
        }

    }
}