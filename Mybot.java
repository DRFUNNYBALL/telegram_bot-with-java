import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.Update;
import org.telegram.telegrambots.bots.TelegramLongPollingBot;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;

public class Mybot extends TelegramLongPollingBot {

    @Override
    public String getBotUsername() {//باید اسم روبات خودتون باشه
        return "Boocokibot";
    }

    @Override
    public String getBotToken() {//برای توکن که باید اضافه بشه
        return "8297905276:AAGEV5tOXbLjpFyDxvr1R7CJcqeCoI-uTvg";
    }

    @Override
    public void onUpdateReceived(Update update) {
        String text  = update.getMessage().getText();
        long chatid = update.getMessage().getChatId();

        String reply;
        switch (text){
            case "/start":
                reply = "HI WHAT CAN I DO FOR YOU";
                break;
            case  "/Help":
                reply = "if you have problem you will send message to (@MHRSOUR)";
                break;
            case  "/ All branches in person":
                reply = "We currently do not have an in-person Saturday";
                break;
            case "/Download our app":
                reply = "null";
                break;
            case "/ Creator":
                reply = "MOHAMMADREZA SOURI : MORFICE";
                break;
            case "our Telegram group":
                reply = "we don't have telegram group yet";
                break;
            default:
                if (text.startsWith("/echo")){
                    reply = text.substring(6);
                }
                else{
                    reply = "Unknown command";
                }
        }
        SendMessage message = new SendMessage(String.valueOf(chatid),reply);
        try {
            execute(message);
        }catch (TelegramApiException e){
            e.printStackTrace();
        }
    }


}
