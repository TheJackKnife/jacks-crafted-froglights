package jack.craftedfroglights;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.RotatedPillarBlock;
import net.minecraft.world.level.block.sounds.BlockSoundSets;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;

public class CraftedFroglights implements ModInitializer {
	public static final String MOD_ID = "craftedfroglights";

	public static Block BLUE_FROGLIGHT;   public static Item BLUE_FROGLIGHT_ITEM;
	public static Block RED_FROGLIGHT;    public static Item RED_FROGLIGHT_ITEM;
	public static Block TEAL_FROGLIGHT;   public static Item TEAL_FROGLIGHT_ITEM;
	public static Block FROST_FROGLIGHT;  public static Item FROST_FROGLIGHT_ITEM;
	public static Block VIOLET_FROGLIGHT; public static Item VIOLET_FROGLIGHT_ITEM;
	public static Block EMBER_FROGLIGHT;  public static Item EMBER_FROGLIGHT_ITEM;
	public static Block GLOW_FROGLIGHT;   public static Item GLOW_FROGLIGHT_ITEM;
	public static Block ORCHID_FROGLIGHT; public static Item ORCHID_FROGLIGHT_ITEM;

	@Override
	public void onInitialize() {
		// Eight new froglights. Ids blue_froglight and red_froglight are Azure and Crimson in game; never rename them.
		BLUE_FROGLIGHT = block("blue_froglight", MapColor.COLOR_LIGHT_BLUE);      BLUE_FROGLIGHT_ITEM = item(BLUE_FROGLIGHT, "blue_froglight");
		RED_FROGLIGHT = block("red_froglight", MapColor.COLOR_RED);               RED_FROGLIGHT_ITEM = item(RED_FROGLIGHT, "red_froglight");
		TEAL_FROGLIGHT = block("teal_froglight", MapColor.COLOR_CYAN);            TEAL_FROGLIGHT_ITEM = item(TEAL_FROGLIGHT, "teal_froglight");
		FROST_FROGLIGHT = block("frost_froglight", MapColor.ICE);                 FROST_FROGLIGHT_ITEM = item(FROST_FROGLIGHT, "frost_froglight");
		VIOLET_FROGLIGHT = block("violet_froglight", MapColor.COLOR_PURPLE);      VIOLET_FROGLIGHT_ITEM = item(VIOLET_FROGLIGHT, "violet_froglight");
		EMBER_FROGLIGHT = block("ember_froglight", MapColor.COLOR_ORANGE);        EMBER_FROGLIGHT_ITEM = item(EMBER_FROGLIGHT, "ember_froglight");
		GLOW_FROGLIGHT = block("glow_froglight", MapColor.COLOR_LIGHT_GREEN);     GLOW_FROGLIGHT_ITEM = item(GLOW_FROGLIGHT, "glow_froglight");
		ORCHID_FROGLIGHT = block("orchid_froglight", MapColor.COLOR_MAGENTA);     ORCHID_FROGLIGHT_ITEM = item(ORCHID_FROGLIGHT, "orchid_froglight");

		for (String tab : new String[] {"functional_blocks", "natural_blocks"}) {
			ResourceKey<CreativeModeTab> key = ResourceKey.create(Registries.CREATIVE_MODE_TAB, Identifier.withDefaultNamespace(tab));
			CreativeModeTabEvents.modifyOutputEvent(key).register(output -> output.insertAfter(Items.PEARLESCENT_FROGLIGHT,
					RED_FROGLIGHT_ITEM, EMBER_FROGLIGHT_ITEM, GLOW_FROGLIGHT_ITEM, TEAL_FROGLIGHT_ITEM,
					FROST_FROGLIGHT_ITEM, BLUE_FROGLIGHT_ITEM, VIOLET_FROGLIGHT_ITEM, ORCHID_FROGLIGHT_ITEM));
		}
	}

	private static Block block(String id, MapColor color) {
		ResourceKey<Block> key = ResourceKey.create(Registries.BLOCK, Identifier.fromNamespaceAndPath(MOD_ID, id));
		BlockBehaviour.Properties props = BlockBehaviour.Properties.of()
				.mapColor(color).strength(0.3f).lightLevel(state -> 15).sound(BlockSoundSets.FROGLIGHT).setId(key);
		return Registry.register(BuiltInRegistries.BLOCK, key, new RotatedPillarBlock(props));
	}

	private static Item item(Block block, String id) {
		ResourceKey<Item> key = ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(MOD_ID, id));
		BlockItem item = new BlockItem(block, new Item.Properties().useBlockDescriptionPrefix().setId(key));
		item.registerBlocks(Item.BY_BLOCK, item);
		return Registry.register(BuiltInRegistries.ITEM, key, item);
	}
}
