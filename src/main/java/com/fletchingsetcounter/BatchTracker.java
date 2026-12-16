package com.fletchingsetcounter;

/**
 * Follows one Make-X batch of ammunition. The game makes up to 10 sets
 * and then stops until the player starts again.
 * Has no RuneLite dependencies so it can be unit tested.
 */
class BatchTracker
{
	static final int BATCH_SIZE = 10;

	// A set takes 2 ticks, so this long without one means the batch was interrupted
	static final int STALL_TICKS = 5;
	// Time allowed to pick an amount in the Make-X menu before the bar hides
	static final int MENU_TICKS = 10;

	enum State
	{
		/** Nothing to show */
		IDLE,
		/** Make-X menu opened for another batch, nothing made yet */
		STARTING,
		/** Batch in progress */
		MAKING,
		/** All 10 sets were made */
		DONE,
		/** Stopped before 10 sets */
		STOPPED,
		/** Nothing left to fletch */
		OUT_OF_MATERIALS
	}

	private State state = State.IDLE;
	private int made;
	private int ticksInState;
	private int setsLeft;
	private String itemName = "";

	/**
	 * Call once per game tick.
	 *
	 * @param sets sets fletched this tick, usually 0 or 1
	 * @param name what was fletched; only read when sets is above 0
	 * @param left sets that can still be made
	 * @param hideAfterTicks how long a finished batch stays visible
	 * @return true if the player should be prompted now
	 */
	boolean tick(int sets, String name, int left, int hideAfterTicks)
	{
		if (sets > 0)
		{
			setsLeft = left;
			if (state != State.MAKING || !name.equals(itemName))
			{
				made = 0;
				itemName = name;
			}
			made = Math.min(BATCH_SIZE, made + sets);

			if (left == 0)
			{
				setState(State.OUT_OF_MATERIALS);
				return true;
			}
			if (made >= BATCH_SIZE)
			{
				setState(State.DONE);
				return true;
			}
			setState(State.MAKING);
			return false;
		}

		ticksInState++;
		switch (state)
		{
			case STARTING:
				if (ticksInState >= MENU_TICKS)
				{
					// The menu was closed, or used for something else
					reset();
				}
				return false;
			case MAKING:
				if (ticksInState >= STALL_TICKS)
				{
					setState(State.STOPPED);
					return true;
				}
				return false;
			case DONE:
			case STOPPED:
			case OUT_OF_MATERIALS:
				if (ticksInState >= hideAfterTicks)
				{
					reset();
				}
				return false;
			default:
				return false;
		}
	}

	/** Opening the Make-X menu ends the current batch, so the count starts over. */
	void menuOpened()
	{
		if (state != State.IDLE && state != State.OUT_OF_MATERIALS)
		{
			made = 0;
			setState(State.STARTING);
		}
	}

	/** Hides the bar. */
	void reset()
	{
		made = 0;
		setState(State.IDLE);
	}

	private void setState(State newState)
	{
		state = newState;
		ticksInState = 0;
	}

	State getState()
	{
		return state;
	}

	int getMade()
	{
		return made;
	}

	int getSetsLeft()
	{
		return setsLeft;
	}

	String getItemName()
	{
		return itemName;
	}
}
