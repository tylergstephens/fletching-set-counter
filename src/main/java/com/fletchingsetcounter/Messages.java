package com.fletchingsetcounter;

/** Built-in message text, plus the player's extra text added to the end. */
final class Messages
{
	static final String PROGRESS = "{made}/10";
	static final String DONE = "10/10";
	static final String STOPPED = "Stopped at {made}/10";
	static final String OUT = "{made}/10";

	private Messages()
	{
	}

	/** A built-in message with the player's extra text added to the end. */
	static String build(String base, String extra, String item, int made, int left)
	{
		String text = fill(base, item, made, left);
		String more = fill(extra, item, made, left);
		return more.isEmpty() ? text : text + " " + more;
	}

	/**
	 * The text shown while making ammo: the item name in front and the sets left
	 * after when those switches are on, then the player's extra text.
	 */
	static String progress(String extra, String item, int made, int left, boolean showItem, boolean showLeft)
	{
		StringBuilder text = new StringBuilder();
		if (showItem)
		{
			text.append(item).append(' ');
		}
		text.append(fill(PROGRESS, item, made, left));
		if (showLeft)
		{
			text.append("  (").append(left).append(" sets left)");
		}
		String more = fill(extra, item, made, left);
		if (!more.isEmpty())
		{
			text.append(' ').append(more);
		}
		return text.toString().trim();
	}

	/** Fills in {item}, {made} and {left}. Other text is shown as typed. */
	static String fill(String template, String item, int made, int left)
	{
		if (template == null)
		{
			return "";
		}
		return template
			.replace("{item}", item)
			.replace("{made}", Integer.toString(made))
			.replace("{left}", Integer.toString(left))
			.trim();
	}
}
