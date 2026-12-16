package com.fletchingsetcounter;

import java.util.function.IntUnaryOperator;
import net.runelite.api.gameval.ItemID;

/**
 * Ammunition that is made through the Make-X menu, 10 sets at a time.
 * Darts and feathered bolts are left out because they are made one set per click.
 * Feathers are not listed as an ingredient because many kinds can be used.
 */
class Recipe
{
	static final Recipe[] ALL = {
		new Recipe("Ascension bolts", 10, 1, ItemID.ASCENSION_BOLTS, ItemID.ASCENSION_SHARDS),
		new Recipe("Diamond ascension bolts", 10, 10, ItemID.ASCENSION_BOLTS_DIAMOND_UNENCHANTED, ItemID.ASCENSION_BOLTS, ItemID.XBOWS_BOLT_TIPS_DIAMOND),
		new Recipe("Onyx ascension bolts", 10, 10, ItemID.ASCENSION_BOLTS_ONYX_UNENCHANTED, ItemID.ASCENSION_BOLTS, ItemID.XBOWS_BOLT_TIPS_ONYX),
		new Recipe("Opal bolts", 10, 10, ItemID.OPAL_BOLT, ItemID.BOLT, ItemID.OPAL_BOLTTIPS),
		new Recipe("Jade bolts", 10, 10, ItemID.XBOWS_CROSSBOW_BOLTS_BLURITE_TIPPED_JADE, ItemID.XBOWS_CROSSBOW_BOLTS_BLURITE, ItemID.XBOWS_BOLT_TIPS_JADE),
		new Recipe("Pearl bolts", 10, 10, ItemID.PEARL_BOLT, ItemID.XBOWS_CROSSBOW_BOLTS_IRON, ItemID.PEARL_BOLTTIPS),
		new Recipe("Topaz bolts", 10, 10, ItemID.XBOWS_CROSSBOW_BOLTS_STEEL_TIPPED_REDTOPAZ, ItemID.XBOWS_CROSSBOW_BOLTS_STEEL, ItemID.XBOWS_BOLT_TIPS_REDTOPAZ),
		new Recipe("Barbed bolts", 10, 10, ItemID.BARBED_BOLT, ItemID.BOLT, ItemID.BARBED_BOLTTIPS),
		new Recipe("Sapphire bolts", 10, 10, ItemID.XBOWS_CROSSBOW_BOLTS_MITHRIL_TIPPED_SAPPHIRE, ItemID.XBOWS_CROSSBOW_BOLTS_MITHRIL, ItemID.XBOWS_BOLT_TIPS_SAPPHIRE),
		new Recipe("Emerald bolts", 10, 10, ItemID.XBOWS_CROSSBOW_BOLTS_MITHRIL_TIPPED_EMERALD, ItemID.XBOWS_CROSSBOW_BOLTS_MITHRIL, ItemID.XBOWS_BOLT_TIPS_EMERALD),
		new Recipe("Ruby bolts", 10, 10, ItemID.XBOWS_CROSSBOW_BOLTS_ADAMANTITE_TIPPED_RUBY, ItemID.XBOWS_CROSSBOW_BOLTS_ADAMANTITE, ItemID.XBOWS_BOLT_TIPS_RUBY),
		new Recipe("Diamond bolts", 10, 10, ItemID.XBOWS_CROSSBOW_BOLTS_ADAMANTITE_TIPPED_DIAMOND, ItemID.XBOWS_CROSSBOW_BOLTS_ADAMANTITE, ItemID.XBOWS_BOLT_TIPS_DIAMOND),
		new Recipe("Dragonstone bolts", 10, 10, ItemID.XBOWS_CROSSBOW_BOLTS_RUNITE_TIPPED_DRAGONSTONE, ItemID.XBOWS_CROSSBOW_BOLTS_RUNITE, ItemID.XBOWS_BOLT_TIPS_DRAGONSTONE),
		new Recipe("Onyx bolts", 10, 10, ItemID.XBOWS_CROSSBOW_BOLTS_RUNITE_TIPPED_ONYX, ItemID.XBOWS_CROSSBOW_BOLTS_RUNITE, ItemID.XBOWS_BOLT_TIPS_ONYX),
		new Recipe("Amethyst broad bolts", 10, 10, ItemID.SLAYER_BROAD_BOLT_AMETHYST, ItemID.SLAYER_BROAD_BOLT, ItemID.XBOWS_BOLT_TIPS_AMETHYST),
		new Recipe("Opal dragon bolts", 10, 10, ItemID.DRAGON_BOLTS_UNENCHANTED_OPAL, ItemID.DRAGON_BOLTS, ItemID.OPAL_BOLTTIPS),
		new Recipe("Jade dragon bolts", 10, 10, ItemID.DRAGON_BOLTS_UNENCHANTED_JADE, ItemID.DRAGON_BOLTS, ItemID.XBOWS_BOLT_TIPS_JADE),
		new Recipe("Pearl dragon bolts", 10, 10, ItemID.DRAGON_BOLTS_UNENCHANTED_PEARL, ItemID.DRAGON_BOLTS, ItemID.PEARL_BOLTTIPS),
		new Recipe("Topaz dragon bolts", 10, 10, ItemID.DRAGON_BOLTS_UNENCHANTED_TOPAZ, ItemID.DRAGON_BOLTS, ItemID.XBOWS_BOLT_TIPS_REDTOPAZ),
		new Recipe("Sapphire dragon bolts", 10, 10, ItemID.DRAGON_BOLTS_UNENCHANTED_SAPPHIRE, ItemID.DRAGON_BOLTS, ItemID.XBOWS_BOLT_TIPS_SAPPHIRE),
		new Recipe("Emerald dragon bolts", 10, 10, ItemID.DRAGON_BOLTS_UNENCHANTED_EMERALD, ItemID.DRAGON_BOLTS, ItemID.XBOWS_BOLT_TIPS_EMERALD),
		new Recipe("Ruby dragon bolts", 10, 10, ItemID.DRAGON_BOLTS_UNENCHANTED_RUBY, ItemID.DRAGON_BOLTS, ItemID.XBOWS_BOLT_TIPS_RUBY),
		new Recipe("Diamond dragon bolts", 10, 10, ItemID.DRAGON_BOLTS_UNENCHANTED_DIAMOND, ItemID.DRAGON_BOLTS, ItemID.XBOWS_BOLT_TIPS_DIAMOND),
		new Recipe("Dragonstone dragon bolts", 10, 10, ItemID.DRAGON_BOLTS_UNENCHANTED_DRAGONSTONE, ItemID.DRAGON_BOLTS, ItemID.XBOWS_BOLT_TIPS_DRAGONSTONE),
		new Recipe("Onyx dragon bolts", 10, 10, ItemID.DRAGON_BOLTS_UNENCHANTED_ONYX, ItemID.DRAGON_BOLTS, ItemID.XBOWS_BOLT_TIPS_ONYX),
		new Recipe("Headless arrows", 15, 15, ItemID.HEADLESS_ARROW, ItemID.ARROW_SHAFT),
		new Recipe("Seeking headless arrows", 15, 15, ItemID.SEEKING_HEADLESS_ARROW, ItemID.SEEKING_ARROW_SHAFT),
		new Recipe("Bronze arrows", 15, 15, ItemID.BRONZE_ARROW, ItemID.HEADLESS_ARROW, ItemID.BRONZE_ARROWHEADS),
		new Recipe("Seeking bronze arrows", 15, 15, ItemID.SEEKING_BRONZE_ARROW, ItemID.SEEKING_HEADLESS_ARROW, ItemID.BRONZE_ARROWHEADS),
		new Recipe("Iron arrows", 15, 15, ItemID.IRON_ARROW, ItemID.HEADLESS_ARROW, ItemID.IRON_ARROWHEADS),
		new Recipe("Seeking iron arrows", 15, 15, ItemID.SEEKING_IRON_ARROW, ItemID.SEEKING_HEADLESS_ARROW, ItemID.IRON_ARROWHEADS),
		new Recipe("Steel arrows", 15, 15, ItemID.STEEL_ARROW, ItemID.HEADLESS_ARROW, ItemID.STEEL_ARROWHEADS),
		new Recipe("Seeking steel arrows", 15, 15, ItemID.SEEKING_STEEL_ARROW, ItemID.SEEKING_HEADLESS_ARROW, ItemID.STEEL_ARROWHEADS),
		new Recipe("Mithril arrows", 15, 15, ItemID.MITHRIL_ARROW, ItemID.HEADLESS_ARROW, ItemID.MITHRIL_ARROWHEADS),
		new Recipe("Seeking mithril arrows", 15, 15, ItemID.SEEKING_MITHRIL_ARROW, ItemID.SEEKING_HEADLESS_ARROW, ItemID.MITHRIL_ARROWHEADS),
		new Recipe("Adamant arrows", 15, 15, ItemID.ADAMANT_ARROW, ItemID.HEADLESS_ARROW, ItemID.ADAMANT_ARROWHEADS),
		new Recipe("Seeking adamant arrows", 15, 15, ItemID.SEEKING_ADAMANT_ARROW, ItemID.SEEKING_HEADLESS_ARROW, ItemID.ADAMANT_ARROWHEADS),
		new Recipe("Rune arrows", 15, 15, ItemID.RUNE_ARROW, ItemID.HEADLESS_ARROW, ItemID.RUNE_ARROWHEADS),
		new Recipe("Seeking rune arrows", 15, 15, ItemID.SEEKING_RUNE_ARROW, ItemID.SEEKING_HEADLESS_ARROW, ItemID.RUNE_ARROWHEADS),
		new Recipe("Amethyst arrows", 15, 15, ItemID.AMETHYST_ARROW, ItemID.HEADLESS_ARROW, ItemID.AMETHYST_ARROWHEADS),
		new Recipe("Seeking amethyst arrows", 15, 15, ItemID.SEEKING_AMETHYST_ARROW, ItemID.SEEKING_HEADLESS_ARROW, ItemID.AMETHYST_ARROWHEADS),
		new Recipe("Dragon arrows", 15, 15, ItemID.DRAGON_ARROW, ItemID.HEADLESS_ARROW, ItemID.DRAGON_ARROWHEADS),
		new Recipe("Seeking dragon arrows", 15, 15, ItemID.SEEKING_DRAGON_ARROW, ItemID.SEEKING_HEADLESS_ARROW, ItemID.DRAGON_ARROWHEADS),
		new Recipe("Broad arrows", 15, 15, ItemID.SLAYER_BROAD_ARROWS, ItemID.HEADLESS_ARROW, ItemID.SLAYER_BROAD_ARROWHEAD),
		new Recipe("Broad arrows", 15, 15, ItemID.SLAYERGUIDE_BROAD_ARROWS, ItemID.HEADLESS_ARROW, ItemID.SLAYER_BROAD_ARROWHEAD),
		new Recipe("Seeking broad arrows", 15, 15, ItemID.SEEKING_SLAYER_BROAD_ARROWS, ItemID.SEEKING_HEADLESS_ARROW, ItemID.SLAYER_BROAD_ARROWHEAD),
		new Recipe("Bronze javelins", 15, 15, ItemID.BRONZE_JAVELIN, ItemID.JAVELIN_SHAFT, ItemID.BRONZE_JAVELIN_HEAD),
		new Recipe("Iron javelins", 15, 15, ItemID.IRON_JAVELIN, ItemID.JAVELIN_SHAFT, ItemID.IRON_JAVELIN_HEAD),
		new Recipe("Steel javelins", 15, 15, ItemID.STEEL_JAVELIN, ItemID.JAVELIN_SHAFT, ItemID.STEEL_JAVELIN_HEAD),
		new Recipe("Mithril javelins", 15, 15, ItemID.MITHRIL_JAVELIN, ItemID.JAVELIN_SHAFT, ItemID.MITHRIL_JAVELIN_HEAD),
		new Recipe("Adamant javelins", 15, 15, ItemID.ADAMANT_JAVELIN, ItemID.JAVELIN_SHAFT, ItemID.ADAMANT_JAVELIN_HEAD),
		new Recipe("Rune javelins", 15, 15, ItemID.RUNE_JAVELIN, ItemID.JAVELIN_SHAFT, ItemID.RUNE_JAVELIN_HEAD),
		new Recipe("Amethyst javelins", 15, 15, ItemID.AMETHYST_JAVELIN, ItemID.JAVELIN_SHAFT, ItemID.AMETHYST_JAVELIN_HEAD),
		new Recipe("Dragon javelins", 15, 15, ItemID.DRAGON_JAVELIN, ItemID.JAVELIN_SHAFT, ItemID.DRAGON_JAVELIN_HEAD),
		new Recipe("Flighted ogre arrows", 6, 6, ItemID.OGRE_HEADLESS_ARROW, ItemID.OGRE_ARROW_SHAFT),
		new Recipe("Ogre arrows", 6, 6, ItemID.OGRE_ARROW, ItemID.OGRE_HEADLESS_ARROW, ItemID.WOLFBONE_ARROWHEADS),
		new Recipe("Bronze brutal arrows", 6, 6, ItemID.ZOGRE_BRUTAL_BRONZE, ItemID.OGRE_HEADLESS_ARROW, ItemID.NAILS_BRONZE),
		new Recipe("Iron brutal arrows", 6, 6, ItemID.ZOGRE_BRUTAL_IRON, ItemID.OGRE_HEADLESS_ARROW, ItemID.NAILS_IRON),
		new Recipe("Steel brutal arrows", 6, 6, ItemID.ZOGRE_BRUTAL_STEEL, ItemID.OGRE_HEADLESS_ARROW, ItemID.NAILS),
		new Recipe("Black brutal arrows", 6, 6, ItemID.ZOGRE_BRUTAL_BLACK, ItemID.OGRE_HEADLESS_ARROW, ItemID.NAILS_BLACK),
		new Recipe("Mithril brutal arrows", 6, 6, ItemID.ZOGRE_BRUTAL_MITHRIL, ItemID.OGRE_HEADLESS_ARROW, ItemID.NAILS_MITHRIL),
		new Recipe("Adamant brutal arrows", 6, 6, ItemID.ZOGRE_BRUTAL_ADAMANT, ItemID.OGRE_HEADLESS_ARROW, ItemID.NAILS_ADAMANT),
		new Recipe("Rune brutal arrows", 6, 6, ItemID.ZOGRE_BRUTAL_RUNE, ItemID.OGRE_HEADLESS_ARROW, ItemID.NAILS_RUNE)
	};

	private final String name;
	private final int madePerSet;
	private final int usedPerSet;
	private final int product;
	private final int[] ingredients;

	private Recipe(String name, int madePerSet, int usedPerSet, int product, int... ingredients)
	{
		this.name = name;
		this.madePerSet = madePerSet;
		this.usedPerSet = usedPerSet;
		this.product = product;
		this.ingredients = ingredients;
	}

	/**
	 * Sets made between two inventory snapshots. The product has to go up and every
	 * ingredient has to go down by the matching amount, so banking, dropping and
	 * picking up ammo are not counted.
	 */
	int setsMade(IntUnaryOperator before, IntUnaryOperator now)
	{
		int made = now.applyAsInt(product) - before.applyAsInt(product);
		if (made <= 0)
		{
			return 0;
		}

		int sets = divideUp(made, madePerSet);
		for (int ingredient : ingredients)
		{
			int used = before.applyAsInt(ingredient) - now.applyAsInt(ingredient);
			if (used <= 0 || divideUp(used, usedPerSet) != sets)
			{
				return 0;
			}
		}
		return sets;
	}

	/** Sets that can still be made, counting a smaller last set. */
	int setsLeft(IntUnaryOperator now)
	{
		int left = Integer.MAX_VALUE;
		for (int ingredient : ingredients)
		{
			left = Math.min(left, divideUp(now.applyAsInt(ingredient), usedPerSet));
		}
		return left;
	}

	private static int divideUp(int amount, int size)
	{
		return (amount + size - 1) / size;
	}

	String getName()
	{
		return name;
	}

	int getProduct()
	{
		return product;
	}

	int[] getIngredients()
	{
		return ingredients;
	}
}
