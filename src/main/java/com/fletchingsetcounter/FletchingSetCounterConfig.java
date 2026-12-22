package com.fletchingsetcounter;

import java.awt.Color;
import net.runelite.client.config.Alpha;
import net.runelite.client.config.Config;
import net.runelite.client.config.ConfigGroup;
import net.runelite.client.config.ConfigItem;
import net.runelite.client.config.ConfigSection;
import net.runelite.client.config.Notification;
import net.runelite.client.config.Range;

@ConfigGroup(FletchingSetCounterConfig.GROUP)
public interface FletchingSetCounterConfig extends Config
{
	String GROUP = "fletchingsetcounter";

	@ConfigSection(
		name = "Extra message text",
		description = "Text added to the end of each built-in message, on the bar and in notifications. {item} = what you're making, {made} = sets made, {left} = sets left",
		position = 100
	)
	String messagesSection = "messages";

	@ConfigItem(
		keyName = "notification",
		name = "Notify when it's time",
		description = "Also send a RuneLite notification (sound, screen flash, etc.) when 10 sets finish or the batch stops early",
		position = 1
	)
	default Notification notification()
	{
		return Notification.OFF;
	}

	@ConfigItem(
		keyName = "flashBar",
		name = "Flash bar when it's time",
		description = "Flash the bar until you start the next set",
		position = 2
	)
	default boolean flashBar()
	{
		return true;
	}

	@ConfigItem(
		keyName = "showItemName",
		name = "Show item name",
		description = "Show what you're making in front of the progress",
		position = 3
	)
	default boolean showItemName()
	{
		return true;
	}

	@ConfigItem(
		keyName = "showSetsLeft",
		name = "Show sets left",
		description = "Show how many more sets you can make after the progress",
		position = 4
	)
	default boolean showSetsLeft()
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

	@Alpha
	@ConfigItem(
		keyName = "stoppedColor",
		name = "Stopped color",
		description = "Color of the bar when you stop before 10 sets",
		position = 10
	)
	default Color stoppedColor()
	{
		return new Color(190, 110, 20, 240);
	}

	@Alpha
	@ConfigItem(
		keyName = "outColor",
		name = "Out of materials color",
		description = "Color of the bar when you run out of materials",
		position = 11
	)
	default Color outColor()
	{
		return new Color(90, 90, 90, 230);
	}

	@Alpha
	@ConfigItem(
		keyName = "backgroundColor",
		name = "Background color",
		description = "Color of the empty part of the bar",
		position = 12
	)
	default Color backgroundColor()
	{
		return new Color(20, 20, 20, 190);
	}

	@Alpha
	@ConfigItem(
		keyName = "textColor",
		name = "Text color",
		description = "Color of the text on the bar",
		position = 13
	)
	default Color textColor()
	{
		return Color.WHITE;
	}

	@ConfigItem(
		keyName = "progressExtra",
		name = "While making",
		description = "Extra text added after the progress text, e.g. Keep going!. You can use {item}, {made} and {left}",
		position = 0,
		section = messagesSection
	)
	default String progressExtra()
	{
		return "";
	}

	@ConfigItem(
		keyName = "doneExtra",
		name = "All 10 done",
		description = "Extra text added after \"10/10\". You can use {item}, {made} and {left}",
		position = 1,
		section = messagesSection
	)
	default String doneExtra()
	{
		return "";
	}

	@ConfigItem(
		keyName = "stoppedExtra",
		name = "Stopped early",
		description = "Extra text added after \"Stopped at 6/10\". You can use {item}, {made} and {left}",
		position = 2,
		section = messagesSection
	)
	default String stoppedExtra()
	{
		return "";
	}

	@ConfigItem(
		keyName = "outExtra",
		name = "Out of materials",
		description = "Extra text added after \"6/10\". You can use {item}, {made} and {left}",
		position = 3,
		section = messagesSection
	)
	default String outExtra()
	{
		return "";
	}
}
