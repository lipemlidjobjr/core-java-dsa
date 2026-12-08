package app;

import model.Message;
import format.MessageFormatter;
import social.SocialSender;

public class Main {
    public static void main(String[] args) {
        Message m = new Message("Stock low", "Coca-Cola is almost finished", "2026-12-08");

        MessageFormatter formatter = new MessageFormatter();
        String finalText = formatter.format(m);

        SocialSender sender = new SocialSender();
        sender.send(finalText, "Facebook");
        sender.send(finalText, "WhatsApp");
    }
}