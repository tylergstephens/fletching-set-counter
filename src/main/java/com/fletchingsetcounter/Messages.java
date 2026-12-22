package com.fletchingsetcounter;

/** Default text and placeholder filling for the custom messages. */
final class Messages
{
	static final String PROGRESS = "{item} {made}/10  ({left} sets left)";
	static final String DONE = "10/10 - Make 10 more!";
	static final String STOPPED = "Stopped at {made}/10 - Start again!";
	static final String OUT = "{made}/10 - Out of materials";

	private Messages()
	{
	}

	/**
	 * Removes the item name and/or sets-left parts from a message when their
	 * switches are off. The default "({left} sets left)" chunk is removed whole.
	 */
	static String strip(String template, boolean showItem, boolean showLeft)
	{
		if (template == null)
		{
			return "";
		}
		String result = template;
		if (!showItem)
		{
			result = result.replace("{item}", "");
		}
		if (!showLeft)
		{
			result = result.replace("({left} sets left)", "").replace("{left}", "");
		}
		return result.trim();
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
