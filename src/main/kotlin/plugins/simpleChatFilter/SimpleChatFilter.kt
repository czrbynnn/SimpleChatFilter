package plugins.simpleChatFilter

import org.bukkit.ChatColor
import org.bukkit.command.Command
import org.bukkit.command.CommandSender
import org.bukkit.event.EventHandler
import org.bukkit.event.Listener
import org.bukkit.event.player.AsyncPlayerChatEvent
import org.bukkit.plugin.java.JavaPlugin
import java.util.regex.Pattern

class SimpleChatFilter : JavaPlugin(), Listener {

    private var bannedPatterns = listOf<Pattern>()

    override fun onEnable() {
        saveDefaultConfig()
        loadBannedPatterns()
        server.pluginManager.registerEvents(this, this)
        logger.info("[SimpleChatFilter] Enabled.")
    }

    override fun onDisable() {
        logger.info("[SimpleChatFilter] Disabled.")
    }

    private fun loadBannedPatterns() {
        val bannedWords = config.getStringList("banned-words")
        bannedPatterns = bannedWords.map {
            Pattern.compile("\\b${Pattern.quote(it)}\\b", Pattern.CASE_INSENSITIVE)
        }
        logger.info("Loaded ${bannedPatterns.size} banned words from configuration!")
    }

    @EventHandler
    fun onChat(event: AsyncPlayerChatEvent) {
        val player = event.player
        if (player.hasPermission("chatfilter.bypass")) return

        val message = event.message

        for (pattern in bannedPatterns) {
            if (pattern.matcher(message).find()) {
                event.isCancelled = true
                player.sendMessage("${ChatColor.RED}Your message contains banned words!")
                logger.info("Blocked message from ${player.name}: $message")
                return
            }
        }
    }

    override fun onCommand(sender: CommandSender, command: Command, label: String, args: Array<String>): Boolean {
        if (command.name.equals("chatfilter", ignoreCase = true)) {
            if (args.isNotEmpty() && args[0].equals("reload", ignoreCase = true)) {
                if (!sender.hasPermission("chatfilter.reload")) {
                    sender.sendMessage("${ChatColor.RED}You don't have permission to do this!")
                    return false
                }
                reloadConfig()
                loadBannedPatterns()
                sender.sendMessage("${ChatColor.GREEN}SimpleChatFilter config reloaded.")
                return true
            }
            sender.sendMessage("${ChatColor.YELLOW}Usage: /chatfilter reload")
            return false
        }
        return false
    }
}
