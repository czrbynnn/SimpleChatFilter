# SimpleChatFilter

A clean, efficient, and well-structured Minecraft chat filter plugin written in **Kotlin**.  
Designed to be lightweight, performant, and easy to maintain, this plugin filters banned words in chat messages using precompiled regular expressions for maximum efficiency.

---

## Features

- Filters chat messages for banned words loaded from a configurable list (`config.yml`)  
- Case-insensitive matching with strict word boundaries to avoid false positives  
- Permission-based bypass (`chatfilter.bypass`) to allow trusted players to chat freely  
- `/chatfilter reload` command to reload the banned word list without restarting the server (requires `chatfilter.reload` permission)  
- Logs filtered attempts to the server console for monitoring  
- Optimized for performance using asynchronous event handling and precompiled regex patterns

---

## Why This Plugin?

- **Clean, readable Kotlin code:** Fully documented and following Kotlin best practices  
- **Performance-focused:** Efficient filtering that runs in microseconds even with moderate banned word lists  
- **Easy configuration:** Simple `config.yml` to add/remove banned words dynamically  
- **Extensible and maintainable:** Modular code base that is easy to expand or customize

---

## Installation

1. Build the plugin `.jar` file using Gradle  
2. Drop the `.jar` into your server's `plugins` folder  
3. Start the server to generate the default `config.yml`  
4. Edit `config.yml` to add your list of banned words  
5. Reload the plugin or server to apply changes  

---

## Usage

- Chat messages containing banned words will be blocked and the sender notified  
- Players with the `chatfilter.bypass` permission can send messages without filtering  
- Use `/chatfilter reload` (requires `chatfilter.reload` permission) to reload the banned word list on the fly  

---

## Example Test Cases

| Chat Message                | Result     | Explanation                       |
|----------------------------|------------|---------------------------------|
| `Hello world!`             | Allowed    | No banned words                 |
| `This has badword1.`       | Blocked    | Matches banned word `badword1`  |
| `BadWord2 is filtered.`    | Blocked    | Case-insensitive matching       |
| `badword12 is allowed.`    | Allowed    | Word boundary avoids false positive |

---

## Configuration (`config.yml`)

```yaml
banned-words:
  - badword1
  - badword2
  - example
