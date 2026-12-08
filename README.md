### Asynchronous Clock
This is my first real java project, an asynchronous timer for (1.8.8 spigot) Minecaft servers. Instead of creating one task per player, it runs a single main clock and stores when each player's timer ends. This reduces the scheduler loads, and can probably lightly improve server performance.

### Usage
```java
AsynchronousTimer timer = new AsynchronousTimer(plugin); //Initialize the timer

timer.startTimer(); //Start the timer

timer.addPlayer(UUID uuid, int timeout); //Add the player and its timeout value in the main map
boolean active = timer.isTimed(uuid); //Is the player in the main map?
int timeLeft = timer.getTimeOut(uuid); //Returns the period left before a timeout

timer.stop() //stop the timer
```
Here are some example usages of the tool:

```java
private synchronized void increment() {
		time++;
		Bukkit.getOnlinePlayers().forEach(player -> TitleUtil.sendTitle(player, String.format(Locale.US, "%.3f", players.get(player.getUniqueId()) / 1000.0), 0, 0, 0));
		players.values().removeIf(timeout -> timeout <= time);
		if(players.isEmpty()) {
			time = 0;
		}
	}
```
*In this example, i modified the increment method to broadcast the countdown before timeout. This can act as a respawn timer for instance!*

