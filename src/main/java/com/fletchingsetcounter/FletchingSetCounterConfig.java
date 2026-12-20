package com.fletchingsetcounter;

import java.awt.Color;
import net.runelite.client.config.Alpha;
import net.runelite.client.config.Config;
import net.runelite.client.config.ConfigGroup;
import net.runelite.client.config.ConfigItem;
import net.runelite.client.config.Notification;
import net.runelite.client.config.Range;

@ConfigGroup(FletchingSetCounterConfig.GROUP)
public interface FletchingSetCounterConfig extends Config
{
	String GROUP = "fletchingsetcounter";

	@ConfigItem(
		keyName = "notification",
		name = "Notify when it's time",
		description = "Also send a RuneLite notification (sound, screen flash, etc.) when 10 sets finish or the batch stops early",
		position = 0
	)
	default Notification notification()
	{
		return Notification.OFF;
	}

	@ConfigItem(
		keyName = "flashBar",
		name = "Flash bar when it's time",
		description = "Flash the bar until you start the next set",
		position = 1
	)
	default boolean flashBar()
	{
		return true;
	}

	@ConfigItem(
		keyName = "doneMessage",
		name = "Done message",
		description = "Text shown when all 10 sets are done. {item} = what you're making, {made} = sets made, {left} = sets left",
		position = 2
	)
	default String doneMessage()
	{
		return Messages.DONE;
	}

	@ConfigItem(
		keyName = "showSetsLeft",
		name = "Show sets left",
		description = "Show how many more sets you can make with the items in your inventory",
		position = 3
	)
	default boolean showSetsLeft()
	{
		return true;
	}

	@ConfigItem(
		keyName = "showItemName",
		name = "Show item name",
		description = "Show what you're making on the bar",
		position = 4
	)
	default boolean showItemName()
	{
		return true;
	}

	@Range(min = 5, max = 600)
	@ConfigItem(
		keyName = "hideAfter",
		name = "Hide after (seconds)",
		description = "Hide the bar if you don't start another set within this time",
		position = 5
	)
	default int hideAfter()
	{
		return 60;
	}

	@Range(min = 150, max = 500)
	@ConfigItem(
		keyName = "barWidth",
		name = "Bar width",
		description = "Width of the bar. Hold Alt and drag the bar to move it",
		position = 6
	)
	default int barWidth()
	{
		return 320;
	}

	@Range(min = 16, max = 60)
	@ConfigItem(
		keyName = "barHeight",
		name = "Bar height",
		description = "Height of the bar. The text grows with it",
		position = 7
	)
	default int barHeight()
	{
		return 26;
	}

	@Alpha
	@ConfigItem(
		keyName = "progressColor",
		name = "Progress color",
		description = "Color of the bar while ammo is being made",
		position = 8
	)
	default Color progressColor()
	{
		return new Color(40, 130, 190, 230);
	}

	@Alpha
	@ConfigItem(
		keyName = "readyColor",
		name = "Ready color",
		description = "Color of the bar when it's time to make the next set",
		position = 9
	)
	default Color readyColor()
	{
		return new Color(30, 150, 50, 240);
	}

}
