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
	String RESET_KEY = "resetMessages";
	String[] MESSAGE_KEYS = {"progressMessage", "doneMessage", "stoppedMessage", "outMessage"};

	@ConfigSection(
		name = "Messages",
		description = "Text shown on the bar and in notifications. {item} = what you're making, {made} = sets made, {left} = sets left",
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
		description = "Show what you're making on the bar while making ammo",
		position = 3
	)
	default boolean showItemName()
	{
		return true;
	}

	@ConfigItem(
		keyName = "showSetsLeft",
		name = "Show sets left",
		description = "Show how many more sets you can make while making ammo",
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

	@ConfigItem(
		keyName = "progressMessage",
		name = "While making",
		description = "Shown while ammo is being made. Leave empty to show only the bar. The Show item name and Show sets left switches also apply. {item} = what you're making, {made} = sets made, {left} = sets left",
		position = 0,
		section = messagesSection
	)
	default String progressMessage()
	{
		return Messages.PROGRESS;
	}

	@ConfigItem(
		keyName = "doneMessage",
		name = "All 10 done",
		description = "Shown when all 10 sets are done. {item} = what you're making, {made} = sets made, {left} = sets left",
		position = 1,
		section = messagesSection
	)
	default String doneMessage()
	{
		return Messages.DONE;
	}

	@ConfigItem(
		keyName = "stoppedMessage",
		name = "Stopped early",
		description = "Shown when you stop before 10 sets. {item} = what you're making, {made} = sets made, {left} = sets left",
		position = 2,
		section = messagesSection
	)
	default String stoppedMessage()
	{
		return Messages.STOPPED;
	}

	@ConfigItem(
		keyName = "outMessage",
		name = "Out of materials",
		description = "Shown when you run out of materials. {item} = what you're making, {made} = sets made, {left} = sets left",
		position = 3,
		section = messagesSection
	)
	default String outMessage()
	{
		return Messages.OUT;
	}

	@ConfigItem(
		keyName = RESET_KEY,
		name = "Reset messages",
		description = "Turn on to put all four messages back to their default text. It turns itself off again",
		position = 4,
		section = messagesSection
	)
	default boolean resetMessages()
	{
		return false;
	}
}
