package games.toost.myfirstplugin;
import org.bukkit.command.CommandSender;

import java.awt.*;

public class Messages {

    public static void noPermission(CommandSender sender) {
        sender.sendMessage("§cJe mag dit commando niet uitvoeren");
    }

    public static void errorMessage(CommandSender sender, String message) {
        sender.sendMessage("§c"+message);
    }

    public static void confirmMessage(CommandSender sender, String message) {
        sender.sendMessage("§a"+message);
    }

    public static void infoMessage(CommandSender sender, Object message) {
        sender.sendMessage("§d"+message);
    }
}
