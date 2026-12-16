package com.fletchingsetcounter;

import net.runelite.client.RuneLite;
import net.runelite.client.externalplugins.ExternalPluginManager;

public class FletchingSetCounterPluginTest
{
	public static void main(String[] args) throws Exception
	{
		ExternalPluginManager.loadBuiltin(FletchingSetCounterPlugin.class);
		RuneLite.main(args);
	}
}
