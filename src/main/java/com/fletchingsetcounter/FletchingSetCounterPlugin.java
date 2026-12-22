package com.fletchingsetcounter;

import com.google.inject.Provides;
import javax.inject.Inject;
import net.runelite.api.Client;
import net.runelite.api.GameState;
import net.runelite.api.ItemContainer;
import net.runelite.api.events.GameStateChanged;
import net.runelite.api.events.GameTick;
import net.runelite.api.events.WidgetLoaded;
import net.runelite.api.gameval.InterfaceID;
import net.runelite.api.gameval.InventoryID;
import net.runelite.client.Notifier;
import net.runelite.client.config.ConfigManager;
import net.runelite.client.eventbus.Subscribe;
import net.runelite.client.events.ConfigChanged;
import net.runelite.client.plugins.Plugin;
import net.runelite.client.plugins.PluginDescriptor;
import net.runelite.client.ui.overlay.OverlayManager;

/**
 * Counts sets of ammunition being fletched and prompts the player
 * when the current 10 sets have finished. Display only.
 */
@PluginDescriptor(
	name = "Fletching Set Counter",
	description = "Progress bar for fletching 10 sets of arrows, bolts or javelins, with a prompt to start the next 10",
	tags = {"fletching", "arrows", "bolts", "javelins", "ascension", "counter", "progress"}
)
public class FletchingSetCounterPlugin extends Plugin
{
	private static final double SECONDS_PER_TICK = 0.6;

	@Inject
	private Client client;

	@Inject
	private FletchingSetCounterConfig config;

	@Inject
	private OverlayManager overlayManager;

	@Inject
	private FletchingSetCounterOverlay overlay;

	@Inject
	private Notifier notifier;

	@Inject
	private ConfigManager configManager;

	private final SetDetector detector = new SetDetector();
	private final BatchTracker tracker = new BatchTracker();

	@Override
	protected void startUp()
	{
		clear();
		overlayManager.add(overlay);
	}

	@Override
	protected void shutDown()
	{
		overlayManager.remove(overlay);
		clear();
	}

	@Subscribe
	public void onGameStateChanged(GameStateChanged event)
	{
		if (event.getGameState() == GameState.LOGIN_SCREEN || event.getGameState() == GameState.HOPPING)
		{
			clear();
		}
	}

	@Subscribe
	public void onConfigChanged(ConfigChanged event)
	{
		if (FletchingSetCounterConfig.GROUP.equals(event.getGroup())
			&& FletchingSetCounterConfig.RESET_KEY.equals(event.getKey())
			&& "true".equals(event.getNewValue()))
		{
			for (String key : FletchingSetCounterConfig.MESSAGE_KEYS)
			{
				configManager.unsetConfiguration(FletchingSetCounterConfig.GROUP, key);
			}
			configManager.unsetConfiguration(FletchingSetCounterConfig.GROUP, FletchingSetCounterConfig.RESET_KEY);
		}
	}

	@Subscribe
	public void onWidgetLoaded(WidgetLoaded event)
	{
		if (event.getGroupId() == InterfaceID.SKILLMULTI)
		{
			tracker.menuOpened();
		}
	}

	@Subscribe
	public void onGameTick(GameTick tick)
	{
		ItemContainer inventory = client.getItemContainer(InventoryID.INV);
		if (inventory == null)
		{
			return;
		}

		detector.update(inventory::count);
		Recipe recipe = detector.getRecipe();
		boolean prompt = tracker.tick(
			detector.getSetsMade(),
			recipe == null ? "" : recipe.getName(),
			detector.getSetsLeft(),
			(int) Math.ceil(config.hideAfter() / SECONDS_PER_TICK));

		if (prompt)
		{
			notifier.notify(config.notification(), promptMessage());
		}
	}

	private void clear()
	{
		detector.clear();
		tracker.reset();
	}

	private String promptMessage()
	{
		String template;
		switch (tracker.getState())
		{
			case DONE:
				template = config.doneMessage();
				break;
			case OUT_OF_MATERIALS:
				template = config.outMessage();
				break;
			default:
				template = config.stoppedMessage();
				break;
		}
		String item = tracker.getItemName();
		String text = Messages.fill(template, item, tracker.getMade(), tracker.getSetsLeft());
		// Notifications show without the bar, so say what they are about
		return text.contains(item) ? text : item + ": " + text;
	}

	BatchTracker getTracker()
	{
		return tracker;
	}

	@Provides
	FletchingSetCounterConfig provideConfig(ConfigManager configManager)
	{
		return configManager.getConfig(FletchingSetCounterConfig.class);
	}
}
