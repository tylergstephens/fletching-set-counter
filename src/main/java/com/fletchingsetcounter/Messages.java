package com.fletchingsetcounter;

/** Default text and placeholder filling for the custom done message. */
final class Messages
{
	static final String DONE = "10/10 - Make 10 more!";

	private Messages()
	{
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
