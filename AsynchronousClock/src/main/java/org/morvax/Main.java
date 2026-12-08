package org.morvax;

import org.bukkit.plugin.java.JavaPlugin;

public class Main extends JavaPlugin{
	private Main instance;
	private AsynchronousTimer timer;
	
	@Override
	public void onEnable() {
		instance = this;
		this.timer = new AsynchronousTimer(instance);
		timer.startTimer();
	}	
	
	@Override
	public void onDisable() {
		timer.stop();
	}	
}
