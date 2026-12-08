/**
 * App
 * 
 * @author lipemlidjobjr
 * @date 2026-12-08
 */
package app;

import model.Message;
import social.SocialSender;
import format.MessageFormatter;

public class Main {
    public static void main(String[] args){

        Message m = new Message("Stock is low","Coca-cola is almost finished","2026-12-08");
        MessageFormatter formatter = new MessageFormatter();
        String finalText = formatter.format(m);

        SocialSender sender = new SocialSender();
        String[] networks = {"Facebook", "WhatsApp", "Twitter", "Instagram"};
        for (String n : networks) {
            sender.send(finalText, n);
        }
    }
}