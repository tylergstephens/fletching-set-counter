package com.fletchingsetcounter;

import java.util.HashMap;
import java.util.Map;
import java.util.function.IntUnaryOperator;

/** Compares the inventory between ticks to spot fletched sets. */
class SetDetector
{
	private Map<Integer, Integer> last;
	private Recipe recipe;
	private int setsMade;

	/** Call once per game tick with a function that counts an item in the inventory. */
	void update(IntUnaryOperator counter)
	{
		Map<Integer, Integer> now = new HashMap<>();
		for (Recipe r : Recipe.ALL)
		{
			now.computeIfAbsent(r.getProduct(), counter::applyAsInt);
			for (int ingredient : r.getIngredients())
			{
				now.computeIfAbsent(ingredient, counter::applyAsInt);
			}
		}

		setsMade = 0;
		if (last != null && !last.equals(now))
		{
			Map<Integer, Integer> before = last;
			for (Recipe r : Recipe.ALL)
			{
				int sets = r.setsMade(before::get, now::get);
				// Never more than 2 sets in a tick by normal means; more is a bank or trade
				if (sets > 0 && sets <= 2)
				{
					recipe = r;
					setsMade = sets;
					break;
				}
			}
		}
		last = now;
	}

	void clear()
	{
		last = null;
		recipe = null;
		setsMade = 0;
	}

	/** Most recently made ammo, or null. */
	Recipe getRecipe()
	{
		return recipe;
	}

	int getSetsMade()
	{
		return setsMade;
	}

	int getSetsLeft()
	{
		return recipe == null || last == null ? 0 : recipe.setsLeft(last::get);
	}
}
