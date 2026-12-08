package org.morvax;

import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

import org.bukkit.Bukkit;
import org.bukkit.plugin.Plugin;
import org.bukkit.scheduler.BukkitTask;

public class AsynchronousTimer {
	//hi
	private volatile long time;
	private final Map<UUID, Long> players;
	private Plugin plugin;
	private BukkitTask task;
	
	public AsynchronousTimer(Plugin plugin) {
		this.plugin = plugin;
		this.players = new ConcurrentHashMap<>(); //contains the players that currently use the timer
		this.time = 0;
	}
	
	public void startTimer() {
		/*Starts the timer */
		task = Bukkit.getScheduler()
				.runTaskTimerAsynchronously(plugin, this::increment, 1L, 1L);
	}
	
	public synchronized void addPlayer(UUID uuid, int timeout) {
		/*Adds the player's UUID and time before timeout (in seconds)
		 * in the players map
		 * */
		players.put(uuid, time + timeout*20L);
	}
	
	public synchronized boolean isTimed(UUID uuid) {
		/*Returns true if the player is in the players map, false if not*/
		return players.getOrDefault(uuid, 0L) > time;
	}
	
	public synchronized int  getTimeout(UUID uuid) {
		/*Returns the period before timeout for a specific player*/
		long ticks = players.getOrDefault(uuid, 0L) - time;
		return (int) ticks;
	}
	
	public void removePlayer(UUID uuid) {
		/*Remove the player from the players map*/
		players.remove(uuid);
	}
	
	public void stop() {
		/*stops the task, no need to use this outside of the timer plugin*/
		task.cancel();
	}
	
	private synchronized void increment() {
		time++;
		players.values().removeIf(timeout -> timeout <= time);
		if(players.isEmpty()) {
			time = 0;
		}
	}
}
