package com.fletchingsetcounter;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import javax.inject.Inject;
import net.runelite.client.ui.FontManager;
import net.runelite.client.ui.overlay.Overlay;
import net.runelite.client.ui.overlay.OverlayPosition;

class FletchingSetCounterOverlay extends Overlay
{
	private static final Color TRACK = new Color(20, 20, 20, 190);
	private static final Color DIVIDER = new Color(0, 0, 0, 140);
	private static final Color STOPPED = new Color(190, 110, 20, 240);
	private static final Color OUT = new Color(90, 90, 90, 230);
	private static final int FLASH_MILLIS = 500;

	private final FletchingSetCounterPlugin plugin;
	private final FletchingSetCounterConfig config;

	@Inject
	FletchingSetCounterOverlay(FletchingSetCounterPlugin plugin, FletchingSetCounterConfig config)
	{
		super(plugin);
		this.plugin = plugin;
		this.config = config;
		// Sits just above the chatbox; players can Alt+drag it elsewhere
		setPosition(OverlayPosition.BOTTOM_LEFT);
	}

	@Override
	public Dimension render(Graphics2D graphics)
	{
		BatchTracker tracker = plugin.getTracker();
		BatchTracker.State state = tracker.getState();
		if (state == BatchTracker.State.IDLE)
		{
			return null;
		}

		int width = config.barWidth();
		int height = config.barHeight();
		int made = tracker.getMade();

		Color fill;
		String text;
		boolean prompt = false;
		switch (state)
		{
			case DONE:
				fill = config.readyColor();
				text = Messages.fill(config.doneMessage(), tracker.getItemName(), made, tracker.getSetsLeft());
				if (text.isEmpty())
				{
					text = Messages.fill(Messages.DONE, tracker.getItemName(), made, tracker.getSetsLeft());
				}
				prompt = true;
				break;
			case STOPPED:
				fill = STOPPED;
				text = "Stopped at " + made + "/10 - Start again!";
				prompt = true;
				break;
			case OUT_OF_MATERIALS:
				fill = OUT;
				text = made + "/10 - Out of materials";
				break;
			default:
				fill = config.progressColor();
				text = made + "/10";
				if (config.showItemName())
				{
					text = tracker.getItemName() + " " + text;
				}
				if (config.showSetsLeft())
				{
					text += "  (" + tracker.getSetsLeft() + " sets left)";
				}
				break;
		}

		graphics.setColor(TRACK);
		graphics.fillRect(0, 0, width, height);

		// Prompts fill the whole bar so they stand out; progress fills one segment per set
		int segments = prompt ? BatchTracker.BATCH_SIZE : made;
		boolean dim = prompt && config.flashBar() && System.currentTimeMillis() / FLASH_MILLIS % 2 == 0;
		graphics.setColor(dim ? fill.darker().darker() : fill);
		graphics.fillRect(0, 0, width * segments / BatchTracker.BATCH_SIZE, height);

		graphics.setColor(DIVIDER);
		if (!prompt)
		{
			for (int i = 1; i < BatchTracker.BATCH_SIZE; i++)
			{
				int x = width * i / BatchTracker.BATCH_SIZE;
				graphics.drawLine(x, 0, x, height - 1);
			}
		}
		graphics.drawRect(0, 0, width - 1, height - 1);

		graphics.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
		float size = Math.max(12f, height * 0.62f);
		Font font = FontManager.getRunescapeBoldFont().deriveFont(size);
		FontMetrics fm = graphics.getFontMetrics(font);
		int available = width - 8;
		if (fm.stringWidth(text) > available)
		{
			font = font.deriveFont(size * available / fm.stringWidth(text));
			fm = graphics.getFontMetrics(font);
		}
		graphics.setFont(font);

		int x = (width - fm.stringWidth(text)) / 2;
		int y = (height - fm.getHeight()) / 2 + fm.getAscent();
		graphics.setColor(Color.BLACK);
		graphics.drawString(text, x + 1, y + 1);
		graphics.setColor(Color.WHITE);
		graphics.drawString(text, x, y);

		return new Dimension(width, height);
	}
}
