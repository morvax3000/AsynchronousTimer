package org.morvax.AsynchronousClock;

import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

import org.bukkit.Bukkit;
import org.bukkit.plugin.Plugin;
import org.bukkit.plugin.java.JavaPlugin;
import org.bukkit.scheduler.BukkitTask;

public class AsynchronousTimer extends JavaPlugin{
	//hi
	private volatile long time;
	private final Map<UUID, Long> players;
	private Plugin plugin;
	private BukkitTask task;
	private Runnable action1;
	private Runnable action2;

	
	public AsynchronousTimer(Plugin plugin, Runnable action1, Runnable action2) {
		/*Action 1&2 run every time the timer increments, action 3 runs if the map is empty*/
		this.plugin = plugin;
		this.players = new ConcurrentHashMap<>(); //contains the players that currently use the timer
		this.time = 0;
		this.action1 = action1;
		this.action2 = action2;
	}
	
	public void startTimer() {
		/*Starts the timer */
		task = Bukkit.getScheduler()
				.runTaskTimerAsynchronously(plugin, () -> this.increment(action1, action2), 1L, 1L);
	}
	
	public synchronized void addPlayer(UUID uuid, int timeout) {
		/*Adds the player's UUID and time before timeout (in seconds)
		 * in the players map
		 * */
		getPlayers().put(uuid, time + timeout*20L);
	}
	
	public synchronized boolean isTimed(UUID uuid) {
		/*Returns true if the player is in the players map, false if not*/
		return getPlayers().getOrDefault(uuid, 0L) > time;
	}
	
	public synchronized int  getTimeout(UUID uuid) {
		/*Returns the period before timeout for a specific player*/
		long ticks = getPlayers().getOrDefault(uuid, 0L) - time;
		return (int) ticks;
	}
	
	public void removePlayer(UUID uuid) {
		/*Remove the player from the players map*/
		getPlayers().remove(uuid);
	}
	
	public void stop() {
		/*stops the task, no need to use this outside of the timer plugin*/
		task.cancel();
	}
	
	private synchronized void increment(Runnable action1, Runnable action2) {
		time++;
		getPlayers().values().removeIf(timeout -> timeout <= time);
		if(action1 != null) action1.run();
		if(getPlayers().isEmpty()) {
			time = 0;
			if(action2 != null) action2.run();
		}
	}

	public Map<UUID, Long> getPlayers() {
		return players;
	}
	
}
