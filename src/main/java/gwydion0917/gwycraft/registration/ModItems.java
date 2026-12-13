package gwydion0917.gwycraft.registration;

import gwydion0917.gwycraft.Gwycraft;
import gwydion0917.gwycraft.enums.EnumGemType;
import gwydion0917.gwycraft.items.*;
import net.minecraft.core.Direction;
import net.minecraft.world.item.*;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.*;

/**
 * All item registrations for GwyCraft (Minecraft 26.1.2).
 * Block items are registered here with the same name as their block.
 * Standalone items (gems, dyed clay/mud/sticks, tools) are also here.
 * Tab assignment is handled by buildCreativeTab() via BuildCreativeModeTabContentsEvent
 * (Item.Properties.tab() was removed in 1.19.3).
 */
public class ModItems {

    public static final DeferredRegister.Items ITEMS =
            DeferredRegister.createItems(Gwycraft.MOD_ID);

    // 1.21.2+: Item.Properties must carry the item id, so items are registered through
    // DeferredRegister.Items helpers which call setId() on a fresh Properties per item.

    // ── Block item helpers ───────────────────────────────────────────────────

    /** Register BlockItems for every entry in a block family map. */
    private static <K extends Enum<K>> void registerBlockItems(
            Map<K, DeferredHolder<net.minecraft.world.level.block.Block, net.minecraft.world.level.block.Block>> family) {
        for (Map.Entry<K, DeferredHolder<net.minecraft.world.level.block.Block, net.minecraft.world.level.block.Block>> e : family.entrySet()) {
            DeferredHolder<net.minecraft.world.level.block.Block, net.minecraft.world.level.block.Block> ro = e.getValue();
            ITEMS.registerSimpleBlockItem(ro.getId().getPath(), ro);
        }
    }

    // ── Torch items (one item per color places floor OR wall block) ───────────

    public static final Map<DyeColor, DeferredHolder<Item, Item>> TORCH_ITEMS =
            new EnumMap<>(DyeColor.class);

    static {
        for (DyeColor c : DyeColor.values()) {
            DeferredHolder<net.minecraft.world.level.block.Block, net.minecraft.world.level.block.Block> floorRO = ModBlocks.TORCH.get(c);
            DeferredHolder<net.minecraft.world.level.block.Block, net.minecraft.world.level.block.Block> wallRO  = ModBlocks.WALL_TORCH.get(c);
            String name = "torch_" + c.getName();
            // Vanilla item that places the standing block on top faces and the wall
            // variant on side faces - same behaviour vanilla torches use.
            DeferredHolder<Item, Item> item = ITEMS.<Item>registerItem(name, p ->
                    new StandingAndWallBlockItem(floorRO.get(), wallRO.get(), Direction.DOWN, p),
                    () -> new Item.Properties().useBlockDescriptionPrefix());
            ((EnumMap<DyeColor, DeferredHolder<Item, Item>>) TORCH_ITEMS).put(c, item);
        }
    }

    // ── Gem items ─────────────────────────────────────────────────────────────

    /** 16 enchanted gem items, one per EnumGemType. */
    public static final Map<EnumGemType, DeferredHolder<Item, Item>> GEM =
            new EnumMap<>(EnumGemType.class);

    // ── Dyed standalone items ─────────────────────────────────────────────────

    public static final Map<DyeColor, DeferredHolder<Item, Item>> CLAY_BALL  = new EnumMap<>(DyeColor.class);
    public static final Map<DyeColor, DeferredHolder<Item, Item>> CLAY_BRICK  = new EnumMap<>(DyeColor.class);
    public static final Map<DyeColor, DeferredHolder<Item, Item>> MUD_BALL    = new EnumMap<>(DyeColor.class);
    public static final Map<DyeColor, DeferredHolder<Item, Item>> MUD_BRICK   = new EnumMap<>(DyeColor.class);
    public static final Map<DyeColor, DeferredHolder<Item, Item>> DYED_STICK  = new EnumMap<>(DyeColor.class);

    static {
        for (EnumGemType gem : EnumGemType.values()) {
            String name = "gem_" + gem.getName();
            ((EnumMap<EnumGemType, DeferredHolder<Item, Item>>) GEM).put(gem,
                    ITEMS.registerSimpleItem(name));
        }
        for (DyeColor c : DyeColor.values()) {
            final String col = c.getName();
            ((EnumMap<DyeColor, DeferredHolder<Item, Item>>) CLAY_BALL).put(c,
                    ITEMS.registerSimpleItem(col + "_clay_ball"));
            ((EnumMap<DyeColor, DeferredHolder<Item, Item>>) CLAY_BRICK).put(c,
                    ITEMS.registerSimpleItem(col + "_clay_brick"));
            ((EnumMap<DyeColor, DeferredHolder<Item, Item>>) MUD_BALL).put(c,
                    ITEMS.registerSimpleItem(col + "_mud_ball"));
            ((EnumMap<DyeColor, DeferredHolder<Item, Item>>) MUD_BRICK).put(c,
                    ITEMS.registerSimpleItem(col + "_mud_brick"));
            ((EnumMap<DyeColor, DeferredHolder<Item, Item>>) DYED_STICK).put(c,
                    ITEMS.registerSimpleItem(col + "_dyed_stick"));
        }
    }

    // ── Tools ────────────────────────────────────────────────────────────────

    public static final DeferredHolder<Item, Item> GEM_SHEARS  = ITEMS.<Item>registerItem("gem_shears",
            ItemGemShears::new, () -> new Item.Properties().durability(500));
    public static final DeferredHolder<Item, Item> GEM_HATCHET = ITEMS.<Item>registerItem("gem_hatchet", ItemGemHatchet::new);
    public static final DeferredHolder<Item, Item> GEM_HOE     = ITEMS.<Item>registerItem("gem_hoe", ItemGemHoe::new);
    public static final DeferredHolder<Item, Item> GEM_PICKAXE = ITEMS.<Item>registerItem("gem_pickaxe", ItemGemPickaxe::new);
    public static final DeferredHolder<Item, Item> GEM_SHOVEL  = ITEMS.<Item>registerItem("gem_shovel", ItemGemShovel::new);
    public static final DeferredHolder<Item, Item> GEM_SWORD   = ITEMS.<Item>registerItem("gem_sword", ItemGemSword::new);

    // ── Register block items for all families ────────────────────────────────
    // Wall-torch blocks are NOT given block items (handled by GwyTorchItem above).

    static {
        registerBlockItems(ModBlocks.GLOWY_WOOL);

        registerBlockItems(ModBlocks.DYED_STONE);
        registerBlockItems(ModBlocks.GLOWY_DYED_STONE);
        registerBlockItems(ModBlocks.DYED_STONE_PAVER);
        registerBlockItems(ModBlocks.GLOWY_DYED_STONE_PAVER);

        registerBlockItems(ModBlocks.DYED_BOOKCASE);
        registerBlockItems(ModBlocks.GLOWY_DYED_BOOKCASE);

        registerBlockItems(ModBlocks.DYED_BRICK);
        registerBlockItems(ModBlocks.GLOWY_DYED_BRICK);
        registerBlockItems(ModBlocks.DYED_BRICK_PAVER);
        registerBlockItems(ModBlocks.GLOWY_DYED_BRICK_PAVER);

        registerBlockItems(ModBlocks.DYED_CLAY);
        registerBlockItems(ModBlocks.GLOWY_DYED_CLAY);

        registerBlockItems(ModBlocks.DYED_GLASS);
        registerBlockItems(ModBlocks.GLOWY_DYED_GLASS);

        registerBlockItems(ModBlocks.DYED_LEAF);
        registerBlockItems(ModBlocks.GLOWY_DYED_LEAF);

        registerBlockItems(ModBlocks.DYED_MUD_BRICK);
        registerBlockItems(ModBlocks.GLOWY_DYED_MUD_BRICK);
        registerBlockItems(ModBlocks.DYED_MUD_BRICK_PAVER);
        registerBlockItems(ModBlocks.GLOWY_DYED_MUD_BRICK_PAVER);

        registerBlockItems(ModBlocks.DYED_LOG);
        registerBlockItems(ModBlocks.GLOWY_DYED_LOG);

        registerBlockItems(ModBlocks.DYED_PLANK);
        registerBlockItems(ModBlocks.GLOWY_DYED_PLANK);

        registerBlockItems(ModBlocks.DYED_SAND);
        registerBlockItems(ModBlocks.GLOWY_DYED_SAND);

        registerBlockItems(ModBlocks.DYED_SANDSTONE);
        registerBlockItems(ModBlocks.GLOWY_DYED_SANDSTONE);
        registerBlockItems(ModBlocks.DYED_SMOOTH_SANDSTONE);
        registerBlockItems(ModBlocks.GLOWY_DYED_SMOOTH_SANDSTONE);
        registerBlockItems(ModBlocks.DYED_CHISELED_SANDSTONE);
        registerBlockItems(ModBlocks.GLOWY_DYED_CHISELED_SANDSTONE);

        registerBlockItems(ModBlocks.DYED_STONE_BRICK);
        registerBlockItems(ModBlocks.GLOWY_DYED_STONE_BRICK);
        registerBlockItems(ModBlocks.DYED_STONE_BRICK_PAVER);
        registerBlockItems(ModBlocks.GLOWY_DYED_STONE_BRICK_PAVER);

        registerBlockItems(ModBlocks.DYED_COBBLESTONE);
        registerBlockItems(ModBlocks.GLOWY_DYED_COBBLESTONE);
        registerBlockItems(ModBlocks.DYED_COBBLESTONE_PAVER);
        registerBlockItems(ModBlocks.GLOWY_DYED_COBBLESTONE_PAVER);

        registerBlockItems(ModBlocks.DYED_COBBLESTONE_WALL);
        registerBlockItems(ModBlocks.GLOWY_DYED_COBBLESTONE_WALL);

        registerBlockItems(ModBlocks.PLAIN_GREEK_BOTTOM);
        registerBlockItems(ModBlocks.PLAIN_GREEK_PILLAR);
        registerBlockItems(ModBlocks.PLAIN_GREEK_TOP);

        registerBlockItems(ModBlocks.PLAIN_PILLAR_BOTTOM);
        registerBlockItems(ModBlocks.PLAIN_PILLAR);
        registerBlockItems(ModBlocks.PLAIN_PILLAR_TOP);

        registerBlockItems(ModBlocks.PLAIN_WIDE_PILLAR_BOTTOM);
        registerBlockItems(ModBlocks.PLAIN_WIDE_PILLAR);
        registerBlockItems(ModBlocks.PLAIN_WIDE_PILLAR_TOP);

        registerBlockItems(ModBlocks.GREEK_PILLAR_BOTTOM);
        registerBlockItems(ModBlocks.GREEK_PILLAR_TOP);
        registerBlockItems(ModBlocks.GREEK_WIDE_PILLAR_BOTTOM);
        registerBlockItems(ModBlocks.GREEK_WIDE_PILLAR_TOP);
        registerBlockItems(ModBlocks.GREEK2_PILLAR_BOTTOM);
        registerBlockItems(ModBlocks.GREEK2_PILLAR_TOP);
        registerBlockItems(ModBlocks.PLAIN_SLAB);
        registerBlockItems(ModBlocks.GREEK_SLAB);
        registerBlockItems(ModBlocks.FANCY_BOTTOM);
        registerBlockItems(ModBlocks.FANCY_TOP);
        registerBlockItems(ModBlocks.FANCY_GREEK_BOTTOM);
        registerBlockItems(ModBlocks.FANCY_GREEK_TOP);
        registerBlockItems(ModBlocks.FANCY_WIDE_BOTTOM);
        registerBlockItems(ModBlocks.FANCY_WIDE_TOP);
        registerBlockItems(ModBlocks.FANCY_SLAB);

        registerBlockItems(ModBlocks.GLOWY_PLAIN_GREEK_BOTTOM);
        registerBlockItems(ModBlocks.GLOWY_PLAIN_GREEK_PILLAR);
        registerBlockItems(ModBlocks.GLOWY_PLAIN_GREEK_TOP);
        registerBlockItems(ModBlocks.GLOWY_PLAIN_PILLAR_BOTTOM);
        registerBlockItems(ModBlocks.GLOWY_PLAIN_PILLAR);
        registerBlockItems(ModBlocks.GLOWY_PLAIN_PILLAR_TOP);
        registerBlockItems(ModBlocks.GLOWY_PLAIN_WIDE_PILLAR_BOTTOM);
        registerBlockItems(ModBlocks.GLOWY_PLAIN_WIDE_PILLAR);
        registerBlockItems(ModBlocks.GLOWY_PLAIN_WIDE_PILLAR_TOP);
        registerBlockItems(ModBlocks.GLOWY_GREEK_PILLAR_BOTTOM);
        registerBlockItems(ModBlocks.GLOWY_GREEK_PILLAR_TOP);
        registerBlockItems(ModBlocks.GLOWY_GREEK_WIDE_PILLAR_BOTTOM);
        registerBlockItems(ModBlocks.GLOWY_GREEK_WIDE_PILLAR_TOP);
        registerBlockItems(ModBlocks.GLOWY_GREEK2_PILLAR_BOTTOM);
        registerBlockItems(ModBlocks.GLOWY_GREEK2_PILLAR_TOP);
        registerBlockItems(ModBlocks.GLOWY_PLAIN_SLAB);
        registerBlockItems(ModBlocks.GLOWY_GREEK_SLAB);
        registerBlockItems(ModBlocks.GLOWY_FANCY_BOTTOM);
        registerBlockItems(ModBlocks.GLOWY_FANCY_TOP);
        registerBlockItems(ModBlocks.GLOWY_FANCY_GREEK_BOTTOM);
        registerBlockItems(ModBlocks.GLOWY_FANCY_GREEK_TOP);
        registerBlockItems(ModBlocks.GLOWY_FANCY_WIDE_BOTTOM);
        registerBlockItems(ModBlocks.GLOWY_FANCY_WIDE_TOP);
        registerBlockItems(ModBlocks.GLOWY_FANCY_SLAB);

        registerBlockItems(ModBlocks.GEM_ORE);
        registerBlockItems(ModBlocks.COMPRESSED_GEM);
    }
}
