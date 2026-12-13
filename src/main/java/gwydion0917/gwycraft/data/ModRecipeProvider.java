package gwydion0917.gwycraft.data;

import gwydion0917.gwycraft.Gwycraft;
import gwydion0917.gwycraft.enums.EnumGemType;
import gwydion0917.gwycraft.registration.ModBlocks;
import gwydion0917.gwycraft.registration.ModItems;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.*;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.CookingBookCategory;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.neoforged.neoforge.common.Tags;

import java.util.concurrent.CompletableFuture;

/**
 * Data generator for GwyCraft recipes (Minecraft 26.1.2).
 * 1.21.4+: RecipeProvider is constructed per run with (HolderLookup.Provider, RecipeOutput)
 * and wrapped by a RecipeProvider.Runner DataProvider; builders are obtained through the
 * provider's shaped()/shapeless() helpers, tag ingredients through tag(), and recipe ids
 * are ResourceKey<Recipe<?>>.
 */
public class ModRecipeProvider extends RecipeProvider {

    protected ModRecipeProvider(HolderLookup.Provider registries, RecipeOutput output) {
        super(registries, output);
    }

    /** DataProvider wrapper - 1.21.4+ splits the provider into a Runner + per-run RecipeProvider. */
    public static class Runner extends RecipeProvider.Runner {
        public Runner(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
            super(output, registries);
        }

        @Override
        protected RecipeProvider createRecipeProvider(HolderLookup.Provider registries, RecipeOutput output) {
            return new ModRecipeProvider(registries, output);
        }

        @Override
        public String getName() {
            return "GwyCraft Recipes";
        }
    }

    @Override
    protected void buildRecipes() {

        for (DyeColor c : DyeColor.values()) {
            Item  dye        = dyeFor(c);
            Block cobble     = ModBlocks.DYED_COBBLESTONE.get(c).get();
            Block gCobble    = ModBlocks.GLOWY_DYED_COBBLESTONE.get(c).get();
            Block cobWall    = ModBlocks.DYED_COBBLESTONE_WALL.get(c).get();
            Block gCobWall   = ModBlocks.GLOWY_DYED_COBBLESTONE_WALL.get(c).get();
            Block cobPaver   = ModBlocks.DYED_COBBLESTONE_PAVER.get(c).get();
            Block gCobPav    = ModBlocks.GLOWY_DYED_COBBLESTONE_PAVER.get(c).get();
            Block stone      = ModBlocks.DYED_STONE.get(c).get();
            Block gStone     = ModBlocks.GLOWY_DYED_STONE.get(c).get();
            Block stonePav   = ModBlocks.DYED_STONE_PAVER.get(c).get();
            Block gStonePav  = ModBlocks.GLOWY_DYED_STONE_PAVER.get(c).get();
            Block stoneBr    = ModBlocks.DYED_STONE_BRICK.get(c).get();
            Block gStoneBr   = ModBlocks.GLOWY_DYED_STONE_BRICK.get(c).get();
            Block sBrPav     = ModBlocks.DYED_STONE_BRICK_PAVER.get(c).get();
            Block gSBrPav    = ModBlocks.GLOWY_DYED_STONE_BRICK_PAVER.get(c).get();
            Block brick      = ModBlocks.DYED_BRICK.get(c).get();
            Block gBrick     = ModBlocks.GLOWY_DYED_BRICK.get(c).get();
            Block brickPav   = ModBlocks.DYED_BRICK_PAVER.get(c).get();
            Block gBrickPav  = ModBlocks.GLOWY_DYED_BRICK_PAVER.get(c).get();
            Block mudBrick   = ModBlocks.DYED_MUD_BRICK.get(c).get();
            Block gMudBr     = ModBlocks.GLOWY_DYED_MUD_BRICK.get(c).get();
            Block mudBrPav   = ModBlocks.DYED_MUD_BRICK_PAVER.get(c).get();
            Block gMudBrPav  = ModBlocks.GLOWY_DYED_MUD_BRICK_PAVER.get(c).get();
            Block log        = ModBlocks.DYED_LOG.get(c).get();
            Block gLog       = ModBlocks.GLOWY_DYED_LOG.get(c).get();
            Block plank      = ModBlocks.DYED_PLANK.get(c).get();
            Block gPlank     = ModBlocks.GLOWY_DYED_PLANK.get(c).get();
            Block sand       = ModBlocks.DYED_SAND.get(c).get();
            Block gSand      = ModBlocks.GLOWY_DYED_SAND.get(c).get();
            Block sandSt     = ModBlocks.DYED_SANDSTONE.get(c).get();
            Block gSandSt    = ModBlocks.GLOWY_DYED_SANDSTONE.get(c).get();
            Block smSandSt   = ModBlocks.DYED_SMOOTH_SANDSTONE.get(c).get();
            Block gSmSandSt  = ModBlocks.GLOWY_DYED_SMOOTH_SANDSTONE.get(c).get();
            Block chisSandSt = ModBlocks.DYED_CHISELED_SANDSTONE.get(c).get();
            Block gChisSandSt= ModBlocks.GLOWY_DYED_CHISELED_SANDSTONE.get(c).get();
            Block bookcase   = ModBlocks.DYED_BOOKCASE.get(c).get();
            Block gBookcase  = ModBlocks.GLOWY_DYED_BOOKCASE.get(c).get();
            Block clay       = ModBlocks.DYED_CLAY.get(c).get();
            Block gClay      = ModBlocks.GLOWY_DYED_CLAY.get(c).get();
            Block glass      = ModBlocks.DYED_GLASS.get(c).get();
            Block gGlass     = ModBlocks.GLOWY_DYED_GLASS.get(c).get();
            Block leaf       = ModBlocks.DYED_LEAF.get(c).get();
            Block gLeaf      = ModBlocks.GLOWY_DYED_LEAF.get(c).get();
            Block gWool      = ModBlocks.GLOWY_WOOL.get(c).get();

            Item  clayBall     = ModItems.CLAY_BALL.get(c).get();
            Item  clayBrick    = ModItems.CLAY_BRICK.get(c).get();
            Item  mudBall      = ModItems.MUD_BALL.get(c).get();
            Item  mudBrickItem = ModItems.MUD_BRICK.get(c).get();
            Item  dStick       = ModItems.DYED_STICK.get(c).get();

            EnumGemType gem    = EnumGemType.values()[c.ordinal() % EnumGemType.values().length];
            Item        gemItem= ModItems.GEM.get(gem).get();
            Block       compGem= ModBlocks.COMPRESSED_GEM.get(gem).get();

            String s = c.getName();

            // ── Compressed gem block: 4 gems → block, block → 4 gems ───────
            shaped(RecipeCategory.MISC, compGem)
                    .pattern("XX").pattern("XX").define('X', gemItem)
                    .unlockedBy("has_gem", has(ModTags.Items.GEMS))
                    .save(output, grl("gem_block_" + gem.getName()));
            shapeless(RecipeCategory.MISC, gemItem, 4)
                    .requires(compGem)
                    .unlockedBy("has_gem_block", has(compGem))
                    .save(output, grl("gem_unpack_" + gem.getName()));

            // ── Dyed cobblestone (8 vanilla cobble + dye) ──────────────────
            shapeless(RecipeCategory.BUILDING_BLOCKS, cobble, 8)
                    .requires(dye).requires(tag(Tags.Items.COBBLESTONES), 8)
                    .unlockedBy("has_cobble", has(Tags.Items.COBBLESTONES))
                    .save(output, grl("dyed_cobble_" + s));
            shapeless(RecipeCategory.BUILDING_BLOCKS, gCobble, 8)
                    .requires(Blocks.GLOWSTONE).requires(cobble, 8)
                    .unlockedBy("has_cobble", has(cobble))
                    .save(output, grl("glowy_dyed_cobble_" + s));

            // ── Cobblestone wall (2 rows of 3 dyed cobble → 6 walls) ───────
            shaped(RecipeCategory.BUILDING_BLOCKS, cobWall, 6)
                    .pattern("XXX").pattern("XXX").define('X', cobble)
                    .unlockedBy("has_cobble", has(cobble))
                    .save(output, grl("dyed_cobble_wall_" + s));
            shaped(RecipeCategory.BUILDING_BLOCKS, gCobWall, 6)
                    .pattern("XXX").pattern("XXX").define('X', gCobble)
                    .unlockedBy("has_cobble", has(gCobble))
                    .save(output, grl("glowy_dyed_cobble_wall_" + s));

            // ── Pavers (2 blocks in a row → 3 pavers) ─────────────────────
            shaped(RecipeCategory.BUILDING_BLOCKS, stonePav, 3)
                    .pattern("XX").define('X', stone)
                    .unlockedBy("has_stone", has(stone)).save(output, grl("dyed_stone_paver_" + s));
            shaped(RecipeCategory.BUILDING_BLOCKS, gStonePav, 3)
                    .pattern("XX").define('X', gStone)
                    .unlockedBy("has_g_stone", has(gStone)).save(output, grl("glowy_dyed_stone_paver_" + s));
            shaped(RecipeCategory.BUILDING_BLOCKS, brickPav, 3)
                    .pattern("XX").define('X', brick)
                    .unlockedBy("has_brick", has(brick)).save(output, grl("dyed_brick_paver_" + s));
            shaped(RecipeCategory.BUILDING_BLOCKS, gBrickPav, 3)
                    .pattern("XX").define('X', gBrick)
                    .unlockedBy("has_g_brick", has(gBrick)).save(output, grl("glowy_dyed_brick_paver_" + s));
            shaped(RecipeCategory.BUILDING_BLOCKS, sBrPav, 3)
                    .pattern("XX").define('X', stoneBr)
                    .unlockedBy("has_stone_brick", has(stoneBr)).save(output, grl("dyed_stone_brick_paver_" + s));
            shaped(RecipeCategory.BUILDING_BLOCKS, gSBrPav, 3)
                    .pattern("XX").define('X', gStoneBr)
                    .unlockedBy("has_g_stone_brick", has(gStoneBr)).save(output, grl("glowy_dyed_stone_brick_paver_" + s));
            shaped(RecipeCategory.BUILDING_BLOCKS, mudBrPav, 3)
                    .pattern("XX").define('X', mudBrick)
                    .unlockedBy("has_mud_brick", has(mudBrick)).save(output, grl("dyed_mud_brick_paver_" + s));
            shaped(RecipeCategory.BUILDING_BLOCKS, gMudBrPav, 3)
                    .pattern("XX").define('X', gMudBr)
                    .unlockedBy("has_g_mud_brick", has(gMudBr)).save(output, grl("glowy_dyed_mud_brick_paver_" + s));
            shaped(RecipeCategory.BUILDING_BLOCKS, cobPaver, 3)
                    .pattern("XX").define('X', cobble)
                    .unlockedBy("has_cobble", has(cobble)).save(output, grl("dyed_cobble_paver_" + s));
            shaped(RecipeCategory.BUILDING_BLOCKS, gCobPav, 3)
                    .pattern("XX").define('X', gCobble)
                    .unlockedBy("has_g_cobble", has(gCobble)).save(output, grl("glowy_dyed_cobble_paver_" + s));

            // ── Dyed log (8 logs + dye → 8 dyed logs) ─────────────────────
            shapeless(RecipeCategory.BUILDING_BLOCKS, log, 8)
                    .requires(dye).requires(tag(ItemTags.LOGS_THAT_BURN), 8)
                    .unlockedBy("has_log", has(ItemTags.LOGS_THAT_BURN))
                    .save(output, grl("dyed_log_" + s));
            shapeless(RecipeCategory.BUILDING_BLOCKS, gLog, 8)
                    .requires(Blocks.GLOWSTONE).requires(log, 8)
                    .unlockedBy("has_log", has(log))
                    .save(output, grl("glowy_dyed_log_" + s));

            // ── Log → planks (1 log → 4 planks) ───────────────────────────
            shapeless(RecipeCategory.BUILDING_BLOCKS, plank, 4)
                    .requires(log)
                    .unlockedBy("has_log", has(log))
                    .save(output, grl("dyed_log_to_plank_" + s));
            shapeless(RecipeCategory.BUILDING_BLOCKS, gPlank, 4)
                    .requires(gLog)
                    .unlockedBy("has_g_log", has(gLog))
                    .save(output, grl("glowy_dyed_log_to_plank_" + s));

            // ── Dyed plank (8 planks + dye) ────────────────────────────────
            shapeless(RecipeCategory.BUILDING_BLOCKS, plank, 8)
                    .requires(dye).requires(tag(ItemTags.PLANKS), 8)
                    .unlockedBy("has_planks", has(ItemTags.PLANKS))
                    .save(output, grl("dyed_plank_" + s));
            shapeless(RecipeCategory.BUILDING_BLOCKS, gPlank, 8)
                    .requires(Blocks.GLOWSTONE).requires(plank, 8)
                    .unlockedBy("has_plank", has(plank))
                    .save(output, grl("glowy_dyed_plank_" + s));

            // ── Dyed sticks (2 dyed planks → 4 sticks) ────────────────────
            shaped(RecipeCategory.MISC, dStick, 4)
                    .pattern("X").pattern("X").define('X', plank)
                    .unlockedBy("has_plank", has(plank)).save(output, grl("dyed_sticks_" + s));

            // ── Stone brick (2×2 dyed stone → 4 stone brick) ──────────────
            shaped(RecipeCategory.BUILDING_BLOCKS, stoneBr, 4)
                    .pattern("XX").pattern("XX").define('X', stone)
                    .unlockedBy("has_stone", has(stone)).save(output, grl("dyed_stone_brick_" + s));
            shaped(RecipeCategory.BUILDING_BLOCKS, gStoneBr, 4)
                    .pattern("XX").pattern("XX").define('X', gStone)
                    .unlockedBy("has_g_stone", has(gStone)).save(output, grl("glowy_dyed_stone_brick_" + s));

            // ── Clay ball → clay brick (smelt) → clay block ────────────────
            shapeless(RecipeCategory.MISC, clayBall, 8)
                    .requires(dye).requires(Items.CLAY_BALL, 8)
                    .unlockedBy("has_clay", has(Items.CLAY_BALL))
                    .save(output, grl("dyed_clay_ball_" + s));
            shaped(RecipeCategory.BUILDING_BLOCKS, clay)
                    .pattern("XX").pattern("XX").define('X', clayBall)
                    .unlockedBy("has_clay_ball", has(clayBall)).save(output, grl("dyed_clay_block_" + s));
            shaped(RecipeCategory.BUILDING_BLOCKS, brick)
                    .pattern("XX").pattern("XX").define('X', clayBrick)
                    .unlockedBy("has_clay_brick", has(clayBrick)).save(output, grl("dyed_brick_block_" + s));

            // ── Mud ball (smelt → mud brick) → mud brick block ─────────────
            shapeless(RecipeCategory.MISC, mudBall, 16)
                    .requires(dye).requires(Items.WATER_BUCKET).requires(Items.CLAY_BALL)
                    .requires(Ingredient.of(Blocks.DIRT), 6)
                    .unlockedBy("has_dirt", has(Blocks.DIRT))
                    .save(output, grl("dyed_mud_ball_" + s));
            shaped(RecipeCategory.BUILDING_BLOCKS, mudBrick)
                    .pattern("XX").pattern("XX").define('X', mudBrickItem)
                    .unlockedBy("has_mud_brick_item", has(mudBrickItem))
                    .save(output, grl("dyed_mud_brick_block_" + s));

            // ── Glowy clay, brick, mud brick ──────────────────────────────
            shapeless(RecipeCategory.BUILDING_BLOCKS, gClay, 8)
                    .requires(Blocks.GLOWSTONE).requires(clay, 8)
                    .unlockedBy("has_clay", has(clay))
                    .save(output, grl("glowy_dyed_clay_" + s));
            shapeless(RecipeCategory.BUILDING_BLOCKS, gBrick, 8)
                    .requires(Blocks.GLOWSTONE).requires(brick, 8)
                    .unlockedBy("has_brick", has(brick))
                    .save(output, grl("glowy_dyed_brick_" + s));
            shapeless(RecipeCategory.BUILDING_BLOCKS, gMudBr, 8)
                    .requires(Ingredient.of(Blocks.GLOWSTONE))
                    .requires(mudBrick, 8)
                    .unlockedBy("has_mud_brick", has(mudBrick))
                    .save(output, grl("glowy_dyed_mud_brick_" + s));

            // ── Dyed torch (coal + dyed stick → 4 torches) ────────────────
            Item torchItem = ModItems.TORCH_ITEMS.get(c).get();
            shaped(RecipeCategory.DECORATIONS, torchItem, 4)
                    .pattern("X").pattern("#").define('X', ItemTags.COALS).define('#', dStick)
                    .unlockedBy("has_stick", has(dStick))
                    .save(output, grl("dyed_torch_" + s));

            // ── Glowy wool (1 glowstone + 8 wool → 8 glowy wool) ──────────
            shapeless(RecipeCategory.BUILDING_BLOCKS, gWool, 8)
                    .requires(Blocks.GLOWSTONE).requires(coloredWoolItem(c), 8)
                    .unlockedBy("has_wool", has(coloredWoolItem(c)))
                    .save(output, grl("glowy_wool_glowstone_" + s));

            // ── Dyed sand & sandstone ──────────────────────────────────────
            shapeless(RecipeCategory.BUILDING_BLOCKS, sand, 8)
                    .requires(dye).requires(Ingredient.of(Blocks.SAND), 8)
                    .unlockedBy("has_sand", has(Blocks.SAND))
                    .save(output, grl("dyed_sand_" + s));
            shapeless(RecipeCategory.BUILDING_BLOCKS, gSand, 8)
                    .requires(Blocks.GLOWSTONE).requires(sand, 8)
                    .unlockedBy("has_sand", has(sand))
                    .save(output, grl("glowy_dyed_sand_" + s));
            shapeless(RecipeCategory.BUILDING_BLOCKS, sandSt, 8)
                    .requires(dye).requires(Ingredient.of(Blocks.SANDSTONE), 8)
                    .unlockedBy("has_sandstone", has(Blocks.SANDSTONE))
                    .save(output, grl("dyed_sandstone_" + s));
            shapeless(RecipeCategory.BUILDING_BLOCKS, gSandSt, 8)
                    .requires(Blocks.GLOWSTONE).requires(sandSt, 8)
                    .unlockedBy("has_sandstone", has(sandSt))
                    .save(output, grl("glowy_dyed_sandstone_" + s));
            shapeless(RecipeCategory.BUILDING_BLOCKS, chisSandSt, 8)
                    .requires(dye).requires(Ingredient.of(Blocks.CHISELED_SANDSTONE), 8)
                    .unlockedBy("has_chiseled_sandstone", has(Blocks.CHISELED_SANDSTONE))
                    .save(output, grl("dyed_chiseled_sandstone_" + s));
            shapeless(RecipeCategory.BUILDING_BLOCKS, gChisSandSt, 8)
                    .requires(Blocks.GLOWSTONE).requires(chisSandSt, 8)
                    .unlockedBy("has_chiseled_sandstone", has(chisSandSt))
                    .save(output, grl("glowy_dyed_chiseled_sandstone_" + s));

            // ── Dyed bookcase ──────────────────────────────────────────────
            shaped(RecipeCategory.BUILDING_BLOCKS, bookcase)
                    .pattern("###").pattern("XXX").pattern("###")
                    .define('#', plank).define('X', Items.BOOK)
                    .unlockedBy("has_book", has(Items.BOOK))
                    .save(output, grl("dyed_bookcase_" + s));
            shaped(RecipeCategory.BUILDING_BLOCKS, gBookcase)
                    .pattern("###").pattern("XXX").pattern("###")
                    .define('#', gPlank).define('X', Items.BOOK)
                    .unlockedBy("has_book", has(Items.BOOK))
                    .save(output, grl("glowy_dyed_bookcase_" + s));

            // ── Dyed leaves ────────────────────────────────────────────────
            shapeless(RecipeCategory.DECORATIONS, leaf, 8)
                    .requires(dye).requires(tag(ItemTags.LEAVES), 8)
                    .unlockedBy("has_leaves", has(ItemTags.LEAVES))
                    .save(output, grl("dyed_leaf_" + s));
            shapeless(RecipeCategory.DECORATIONS, gLeaf, 8)
                    .requires(Blocks.GLOWSTONE).requires(leaf, 8)
                    .unlockedBy("has_leaf", has(leaf))
                    .save(output, grl("glowy_dyed_leaf_" + s));

            // ── Pillar stonecutter (1 dyed_stone → 1 pillar piece) ────────
            Block plainPillarBot   = ModBlocks.PLAIN_PILLAR_BOTTOM.get(c).get();
            Block plainPillar      = ModBlocks.PLAIN_PILLAR.get(c).get();
            Block plainPillarTop   = ModBlocks.PLAIN_PILLAR_TOP.get(c).get();
            Block plainGrkBot      = ModBlocks.PLAIN_GREEK_BOTTOM.get(c).get();
            Block plainGrkPillar   = ModBlocks.PLAIN_GREEK_PILLAR.get(c).get();
            Block plainGrkTop      = ModBlocks.PLAIN_GREEK_TOP.get(c).get();
            Block plainWidePilBot  = ModBlocks.PLAIN_WIDE_PILLAR_BOTTOM.get(c).get();
            Block plainWidePil     = ModBlocks.PLAIN_WIDE_PILLAR.get(c).get();
            Block plainWidePilTop  = ModBlocks.PLAIN_WIDE_PILLAR_TOP.get(c).get();
            Block grkPilBot        = ModBlocks.GREEK_PILLAR_BOTTOM.get(c).get();
            Block grkPilTop        = ModBlocks.GREEK_PILLAR_TOP.get(c).get();
            Block grkWidePilBot    = ModBlocks.GREEK_WIDE_PILLAR_BOTTOM.get(c).get();
            Block grkWidePilTop    = ModBlocks.GREEK_WIDE_PILLAR_TOP.get(c).get();
            Block grk2PilBot       = ModBlocks.GREEK2_PILLAR_BOTTOM.get(c).get();
            Block grk2PilTop       = ModBlocks.GREEK2_PILLAR_TOP.get(c).get();
            Block plainSlab        = ModBlocks.PLAIN_SLAB.get(c).get();
            Block grkSlab          = ModBlocks.GREEK_SLAB.get(c).get();
            Block fancyBot         = ModBlocks.FANCY_BOTTOM.get(c).get();
            Block fancyTop         = ModBlocks.FANCY_TOP.get(c).get();
            Block fancyGrkBot      = ModBlocks.FANCY_GREEK_BOTTOM.get(c).get();
            Block fancyGrkTop      = ModBlocks.FANCY_GREEK_TOP.get(c).get();
            Block fancyWideBot     = ModBlocks.FANCY_WIDE_BOTTOM.get(c).get();
            Block fancyWideTop     = ModBlocks.FANCY_WIDE_TOP.get(c).get();
            Block fancySlab        = ModBlocks.FANCY_SLAB.get(c).get();

            Block gPlainPillarBot  = ModBlocks.GLOWY_PLAIN_PILLAR_BOTTOM.get(c).get();
            Block gPlainPillar     = ModBlocks.GLOWY_PLAIN_PILLAR.get(c).get();
            Block gPlainPillarTop  = ModBlocks.GLOWY_PLAIN_PILLAR_TOP.get(c).get();
            Block gPlainGrkBot     = ModBlocks.GLOWY_PLAIN_GREEK_BOTTOM.get(c).get();
            Block gPlainGrkPillar  = ModBlocks.GLOWY_PLAIN_GREEK_PILLAR.get(c).get();
            Block gPlainGrkTop     = ModBlocks.GLOWY_PLAIN_GREEK_TOP.get(c).get();
            Block gPlainWidePilBot = ModBlocks.GLOWY_PLAIN_WIDE_PILLAR_BOTTOM.get(c).get();
            Block gPlainWidePil    = ModBlocks.GLOWY_PLAIN_WIDE_PILLAR.get(c).get();
            Block gPlainWidePilTop = ModBlocks.GLOWY_PLAIN_WIDE_PILLAR_TOP.get(c).get();
            Block gGrkPilBot       = ModBlocks.GLOWY_GREEK_PILLAR_BOTTOM.get(c).get();
            Block gGrkPilTop       = ModBlocks.GLOWY_GREEK_PILLAR_TOP.get(c).get();
            Block gGrkWidePilBot   = ModBlocks.GLOWY_GREEK_WIDE_PILLAR_BOTTOM.get(c).get();
            Block gGrkWidePilTop   = ModBlocks.GLOWY_GREEK_WIDE_PILLAR_TOP.get(c).get();
            Block gGrk2PilBot      = ModBlocks.GLOWY_GREEK2_PILLAR_BOTTOM.get(c).get();
            Block gGrk2PilTop      = ModBlocks.GLOWY_GREEK2_PILLAR_TOP.get(c).get();
            Block gPlainSlab       = ModBlocks.GLOWY_PLAIN_SLAB.get(c).get();
            Block gGrkSlab         = ModBlocks.GLOWY_GREEK_SLAB.get(c).get();
            Block gFancyBot        = ModBlocks.GLOWY_FANCY_BOTTOM.get(c).get();
            Block gFancyTop        = ModBlocks.GLOWY_FANCY_TOP.get(c).get();
            Block gFancyGrkBot     = ModBlocks.GLOWY_FANCY_GREEK_BOTTOM.get(c).get();
            Block gFancyGrkTop     = ModBlocks.GLOWY_FANCY_GREEK_TOP.get(c).get();
            Block gFancyWideBot    = ModBlocks.GLOWY_FANCY_WIDE_BOTTOM.get(c).get();
            Block gFancyWideTop    = ModBlocks.GLOWY_FANCY_WIDE_TOP.get(c).get();
            Block gFancySlab       = ModBlocks.GLOWY_FANCY_SLAB.get(c).get();

            Ingredient stoneIng  = Ingredient.of(stone);
            Ingredient gStoneIng = Ingredient.of(gStone);
            SingleItemRecipeBuilder.stonecutting(stoneIng, RecipeCategory.BUILDING_BLOCKS, plainPillarBot, 1)
                    .unlockedBy("has_stone", has(stone)).save(output, grl("stonecutter_plain_pillar_bottom_" + s));
            SingleItemRecipeBuilder.stonecutting(stoneIng, RecipeCategory.BUILDING_BLOCKS, plainPillar, 1)
                    .unlockedBy("has_stone", has(stone)).save(output, grl("stonecutter_plain_pillar_" + s));
            SingleItemRecipeBuilder.stonecutting(stoneIng, RecipeCategory.BUILDING_BLOCKS, plainPillarTop, 1)
                    .unlockedBy("has_stone", has(stone)).save(output, grl("stonecutter_plain_pillar_top_" + s));
            SingleItemRecipeBuilder.stonecutting(stoneIng, RecipeCategory.BUILDING_BLOCKS, plainGrkBot, 1)
                    .unlockedBy("has_stone", has(stone)).save(output, grl("stonecutter_plain_greek_bottom_" + s));
            SingleItemRecipeBuilder.stonecutting(stoneIng, RecipeCategory.BUILDING_BLOCKS, plainGrkPillar, 1)
                    .unlockedBy("has_stone", has(stone)).save(output, grl("stonecutter_plain_greek_pillar_" + s));
            SingleItemRecipeBuilder.stonecutting(stoneIng, RecipeCategory.BUILDING_BLOCKS, plainGrkTop, 1)
                    .unlockedBy("has_stone", has(stone)).save(output, grl("stonecutter_plain_greek_top_" + s));
            SingleItemRecipeBuilder.stonecutting(stoneIng, RecipeCategory.BUILDING_BLOCKS, plainWidePilBot, 1)
                    .unlockedBy("has_stone", has(stone)).save(output, grl("stonecutter_plain_wide_pillar_bottom_" + s));
            SingleItemRecipeBuilder.stonecutting(stoneIng, RecipeCategory.BUILDING_BLOCKS, plainWidePil, 1)
                    .unlockedBy("has_stone", has(stone)).save(output, grl("stonecutter_plain_wide_pillar_" + s));
            SingleItemRecipeBuilder.stonecutting(stoneIng, RecipeCategory.BUILDING_BLOCKS, plainWidePilTop, 1)
                    .unlockedBy("has_stone", has(stone)).save(output, grl("stonecutter_plain_wide_pillar_top_" + s));
            SingleItemRecipeBuilder.stonecutting(stoneIng, RecipeCategory.BUILDING_BLOCKS, grkPilBot, 1)
                    .unlockedBy("has_stone", has(stone)).save(output, grl("stonecutter_greek_pillar_bottom_" + s));
            SingleItemRecipeBuilder.stonecutting(stoneIng, RecipeCategory.BUILDING_BLOCKS, grkPilTop, 1)
                    .unlockedBy("has_stone", has(stone)).save(output, grl("stonecutter_greek_pillar_top_" + s));
            SingleItemRecipeBuilder.stonecutting(stoneIng, RecipeCategory.BUILDING_BLOCKS, grkWidePilBot, 1)
                    .unlockedBy("has_stone", has(stone)).save(output, grl("stonecutter_greek_wide_pillar_bottom_" + s));
            SingleItemRecipeBuilder.stonecutting(stoneIng, RecipeCategory.BUILDING_BLOCKS, grkWidePilTop, 1)
                    .unlockedBy("has_stone", has(stone)).save(output, grl("stonecutter_greek_wide_pillar_top_" + s));
            SingleItemRecipeBuilder.stonecutting(stoneIng, RecipeCategory.BUILDING_BLOCKS, grk2PilBot, 1)
                    .unlockedBy("has_stone", has(stone)).save(output, grl("stonecutter_greek2_pillar_bottom_" + s));
            SingleItemRecipeBuilder.stonecutting(stoneIng, RecipeCategory.BUILDING_BLOCKS, grk2PilTop, 1)
                    .unlockedBy("has_stone", has(stone)).save(output, grl("stonecutter_greek2_pillar_top_" + s));
            SingleItemRecipeBuilder.stonecutting(stoneIng, RecipeCategory.BUILDING_BLOCKS, plainSlab, 2)
                    .unlockedBy("has_stone", has(stone)).save(output, grl("stonecutter_plain_slab_" + s));
            SingleItemRecipeBuilder.stonecutting(stoneIng, RecipeCategory.BUILDING_BLOCKS, grkSlab, 2)
                    .unlockedBy("has_stone", has(stone)).save(output, grl("stonecutter_greek_slab_" + s));
            SingleItemRecipeBuilder.stonecutting(stoneIng, RecipeCategory.BUILDING_BLOCKS, fancyBot, 1)
                    .unlockedBy("has_stone", has(stone)).save(output, grl("stonecutter_fancy_bottom_" + s));
            SingleItemRecipeBuilder.stonecutting(stoneIng, RecipeCategory.BUILDING_BLOCKS, fancyTop, 1)
                    .unlockedBy("has_stone", has(stone)).save(output, grl("stonecutter_fancy_top_" + s));
            SingleItemRecipeBuilder.stonecutting(stoneIng, RecipeCategory.BUILDING_BLOCKS, fancyGrkBot, 1)
                    .unlockedBy("has_stone", has(stone)).save(output, grl("stonecutter_fancy_greek_bottom_" + s));
            SingleItemRecipeBuilder.stonecutting(stoneIng, RecipeCategory.BUILDING_BLOCKS, fancyGrkTop, 1)
                    .unlockedBy("has_stone", has(stone)).save(output, grl("stonecutter_fancy_greek_top_" + s));
            SingleItemRecipeBuilder.stonecutting(stoneIng, RecipeCategory.BUILDING_BLOCKS, fancyWideBot, 1)
                    .unlockedBy("has_stone", has(stone)).save(output, grl("stonecutter_fancy_wide_bottom_" + s));
            SingleItemRecipeBuilder.stonecutting(stoneIng, RecipeCategory.BUILDING_BLOCKS, fancyWideTop, 1)
                    .unlockedBy("has_stone", has(stone)).save(output, grl("stonecutter_fancy_wide_top_" + s));
            SingleItemRecipeBuilder.stonecutting(stoneIng, RecipeCategory.BUILDING_BLOCKS, fancySlab, 2)
                    .unlockedBy("has_stone", has(stone)).save(output, grl("stonecutter_fancy_slab_" + s));

            // ── Glowy pillar stonecutter (1 glowy_dyed_stone → 1 glowy pillar piece) ─
            SingleItemRecipeBuilder.stonecutting(gStoneIng, RecipeCategory.BUILDING_BLOCKS, gPlainPillarBot, 1)
                    .unlockedBy("has_g_stone", has(gStone)).save(output, grl("stonecutter_glowy_plain_pillar_bottom_" + s));
            SingleItemRecipeBuilder.stonecutting(gStoneIng, RecipeCategory.BUILDING_BLOCKS, gPlainPillar, 1)
                    .unlockedBy("has_g_stone", has(gStone)).save(output, grl("stonecutter_glowy_plain_pillar_" + s));
            SingleItemRecipeBuilder.stonecutting(gStoneIng, RecipeCategory.BUILDING_BLOCKS, gPlainPillarTop, 1)
                    .unlockedBy("has_g_stone", has(gStone)).save(output, grl("stonecutter_glowy_plain_pillar_top_" + s));
            SingleItemRecipeBuilder.stonecutting(gStoneIng, RecipeCategory.BUILDING_BLOCKS, gPlainGrkBot, 1)
                    .unlockedBy("has_g_stone", has(gStone)).save(output, grl("stonecutter_glowy_plain_greek_bottom_" + s));
            SingleItemRecipeBuilder.stonecutting(gStoneIng, RecipeCategory.BUILDING_BLOCKS, gPlainGrkPillar, 1)
                    .unlockedBy("has_g_stone", has(gStone)).save(output, grl("stonecutter_glowy_plain_greek_pillar_" + s));
            SingleItemRecipeBuilder.stonecutting(gStoneIng, RecipeCategory.BUILDING_BLOCKS, gPlainGrkTop, 1)
                    .unlockedBy("has_g_stone", has(gStone)).save(output, grl("stonecutter_glowy_plain_greek_top_" + s));
            SingleItemRecipeBuilder.stonecutting(gStoneIng, RecipeCategory.BUILDING_BLOCKS, gPlainWidePilBot, 1)
                    .unlockedBy("has_g_stone", has(gStone)).save(output, grl("stonecutter_glowy_plain_wide_pillar_bottom_" + s));
            SingleItemRecipeBuilder.stonecutting(gStoneIng, RecipeCategory.BUILDING_BLOCKS, gPlainWidePil, 1)
                    .unlockedBy("has_g_stone", has(gStone)).save(output, grl("stonecutter_glowy_plain_wide_pillar_" + s));
            SingleItemRecipeBuilder.stonecutting(gStoneIng, RecipeCategory.BUILDING_BLOCKS, gPlainWidePilTop, 1)
                    .unlockedBy("has_g_stone", has(gStone)).save(output, grl("stonecutter_glowy_plain_wide_pillar_top_" + s));
            SingleItemRecipeBuilder.stonecutting(gStoneIng, RecipeCategory.BUILDING_BLOCKS, gGrkPilBot, 1)
                    .unlockedBy("has_g_stone", has(gStone)).save(output, grl("stonecutter_glowy_greek_pillar_bottom_" + s));
            SingleItemRecipeBuilder.stonecutting(gStoneIng, RecipeCategory.BUILDING_BLOCKS, gGrkPilTop, 1)
                    .unlockedBy("has_g_stone", has(gStone)).save(output, grl("stonecutter_glowy_greek_pillar_top_" + s));
            SingleItemRecipeBuilder.stonecutting(gStoneIng, RecipeCategory.BUILDING_BLOCKS, gGrkWidePilBot, 1)
                    .unlockedBy("has_g_stone", has(gStone)).save(output, grl("stonecutter_glowy_greek_wide_pillar_bottom_" + s));
            SingleItemRecipeBuilder.stonecutting(gStoneIng, RecipeCategory.BUILDING_BLOCKS, gGrkWidePilTop, 1)
                    .unlockedBy("has_g_stone", has(gStone)).save(output, grl("stonecutter_glowy_greek_wide_pillar_top_" + s));
            SingleItemRecipeBuilder.stonecutting(gStoneIng, RecipeCategory.BUILDING_BLOCKS, gGrk2PilBot, 1)
                    .unlockedBy("has_g_stone", has(gStone)).save(output, grl("stonecutter_glowy_greek2_pillar_bottom_" + s));
            SingleItemRecipeBuilder.stonecutting(gStoneIng, RecipeCategory.BUILDING_BLOCKS, gGrk2PilTop, 1)
                    .unlockedBy("has_g_stone", has(gStone)).save(output, grl("stonecutter_glowy_greek2_pillar_top_" + s));
            SingleItemRecipeBuilder.stonecutting(gStoneIng, RecipeCategory.BUILDING_BLOCKS, gPlainSlab, 2)
                    .unlockedBy("has_g_stone", has(gStone)).save(output, grl("stonecutter_glowy_plain_slab_" + s));
            SingleItemRecipeBuilder.stonecutting(gStoneIng, RecipeCategory.BUILDING_BLOCKS, gGrkSlab, 2)
                    .unlockedBy("has_g_stone", has(gStone)).save(output, grl("stonecutter_glowy_greek_slab_" + s));
            SingleItemRecipeBuilder.stonecutting(gStoneIng, RecipeCategory.BUILDING_BLOCKS, gFancyBot, 1)
                    .unlockedBy("has_g_stone", has(gStone)).save(output, grl("stonecutter_glowy_fancy_bottom_" + s));
            SingleItemRecipeBuilder.stonecutting(gStoneIng, RecipeCategory.BUILDING_BLOCKS, gFancyTop, 1)
                    .unlockedBy("has_g_stone", has(gStone)).save(output, grl("stonecutter_glowy_fancy_top_" + s));
            SingleItemRecipeBuilder.stonecutting(gStoneIng, RecipeCategory.BUILDING_BLOCKS, gFancyGrkBot, 1)
                    .unlockedBy("has_g_stone", has(gStone)).save(output, grl("stonecutter_glowy_fancy_greek_bottom_" + s));
            SingleItemRecipeBuilder.stonecutting(gStoneIng, RecipeCategory.BUILDING_BLOCKS, gFancyGrkTop, 1)
                    .unlockedBy("has_g_stone", has(gStone)).save(output, grl("stonecutter_glowy_fancy_greek_top_" + s));
            SingleItemRecipeBuilder.stonecutting(gStoneIng, RecipeCategory.BUILDING_BLOCKS, gFancyWideBot, 1)
                    .unlockedBy("has_g_stone", has(gStone)).save(output, grl("stonecutter_glowy_fancy_wide_bottom_" + s));
            SingleItemRecipeBuilder.stonecutting(gStoneIng, RecipeCategory.BUILDING_BLOCKS, gFancyWideTop, 1)
                    .unlockedBy("has_g_stone", has(gStone)).save(output, grl("stonecutter_glowy_fancy_wide_top_" + s));
            SingleItemRecipeBuilder.stonecutting(gStoneIng, RecipeCategory.BUILDING_BLOCKS, gFancySlab, 2)
                    .unlockedBy("has_g_stone", has(gStone)).save(output, grl("stonecutter_glowy_fancy_slab_" + s));

            // ── Smelting ───────────────────────────────────────────────────
            SimpleCookingRecipeBuilder.smelting(Ingredient.of(cobble), RecipeCategory.BUILDING_BLOCKS, CookingBookCategory.BLOCKS, stone, 0.1F, 200)
                    .unlockedBy("has_cobble", has(cobble)).save(output, grl("smelt_cobble_to_stone_" + s));
            SimpleCookingRecipeBuilder.smelting(Ingredient.of(gCobble), RecipeCategory.BUILDING_BLOCKS, CookingBookCategory.BLOCKS, gStone, 0.1F, 200)
                    .unlockedBy("has_g_cobble", has(gCobble)).save(output, grl("smelt_g_cobble_to_g_stone_" + s));
            SimpleCookingRecipeBuilder.smelting(Ingredient.of(clayBall), RecipeCategory.MISC, CookingBookCategory.MISC, clayBrick, 0.1F, 200)
                    .unlockedBy("has_clay_ball", has(clayBall)).save(output, grl("smelt_clay_ball_to_brick_" + s));
            SimpleCookingRecipeBuilder.smelting(Ingredient.of(mudBall), RecipeCategory.MISC, CookingBookCategory.MISC, mudBrickItem, 0.1F, 200)
                    .unlockedBy("has_mud_ball", has(mudBall)).save(output, grl("smelt_mud_ball_to_mud_brick_" + s));
            SimpleCookingRecipeBuilder.smelting(Ingredient.of(sand), RecipeCategory.BUILDING_BLOCKS, CookingBookCategory.BLOCKS, glass, 0.1F, 200)
                    .unlockedBy("has_sand", has(sand)).save(output, grl("smelt_sand_to_glass_" + s));
            SimpleCookingRecipeBuilder.smelting(Ingredient.of(gSand), RecipeCategory.BUILDING_BLOCKS, CookingBookCategory.BLOCKS, gGlass, 0.1F, 200)
                    .unlockedBy("has_g_sand", has(gSand)).save(output, grl("smelt_g_sand_to_g_glass_" + s));
            SimpleCookingRecipeBuilder.smelting(Ingredient.of(sandSt), RecipeCategory.BUILDING_BLOCKS, CookingBookCategory.BLOCKS, smSandSt, 0.1F, 200)
                    .unlockedBy("has_sandstone", has(sandSt)).save(output, grl("smelt_sandstone_to_smooth_" + s));
            SimpleCookingRecipeBuilder.smelting(Ingredient.of(gSandSt), RecipeCategory.BUILDING_BLOCKS, CookingBookCategory.BLOCKS, gSmSandSt, 0.1F, 200)
                    .unlockedBy("has_g_sandstone", has(gSandSt)).save(output, grl("smelt_g_sandstone_to_g_smooth_" + s));
        }

        // ── Per-gem: gem-to-dye and ore crafting ──────────────────────────────
        for (EnumGemType gem : EnumGemType.values()) {
            Item  gemItem  = ModItems.GEM.get(gem).get();
            Block oreBlock = ModBlocks.GEM_ORE.get(gem).get();
            DyeColor matchColor = DyeColor.values()[gem.getIndex() % DyeColor.values().length];
            Item matchDye = dyeFor(matchColor);
            shapeless(RecipeCategory.MISC, matchDye, 4)
                    .requires(gemItem).requires(Items.GUNPOWDER).requires(Items.GLASS_BOTTLE)
                    .unlockedBy("has_gem", has(gemItem))
                    .save(output, grl("gem_to_dye_" + gem.getName()));

            shapeless(RecipeCategory.MISC, oreBlock)
                    .requires(matchDye, 4).requires(Items.GLOWSTONE_DUST, 4).requires(Items.DIAMOND)
                    .unlockedBy("has_gem", has(gemItem))
                    .save(output, grl("gem_ore_craft_" + gem.getName()));
        }

        // ── Gem tools ─────────────────────────────────────────────────────────
        Ingredient gemAny = tag(ModTags.Items.GEMS);
        Ingredient stick  = tag(Tags.Items.RODS_WOODEN);

        shaped(RecipeCategory.TOOLS, ModItems.GEM_SHEARS.get())
                .pattern(" X").pattern("X ").define('X', gemAny)
                .unlockedBy("has_gem", has(ModTags.Items.GEMS))
                .save(output, grl("gem_shears"));
        shaped(RecipeCategory.TOOLS, ModItems.GEM_HATCHET.get())
                .pattern("XX ").pattern("XY ").pattern(" Y ")
                .define('X', gemAny).define('Y', stick)
                .unlockedBy("has_gem", has(ModTags.Items.GEMS))
                .save(output, grl("gem_hatchet_left"));
        shaped(RecipeCategory.TOOLS, ModItems.GEM_HATCHET.get())
                .pattern(" XX").pattern(" YX").pattern(" Y ")
                .define('X', gemAny).define('Y', stick)
                .unlockedBy("has_gem", has(ModTags.Items.GEMS))
                .save(output, grl("gem_hatchet_right"));
        shaped(RecipeCategory.TOOLS, ModItems.GEM_HOE.get())
                .pattern("XX ").pattern(" Y ").pattern(" Y ")
                .define('X', gemAny).define('Y', stick)
                .unlockedBy("has_gem", has(ModTags.Items.GEMS))
                .save(output, grl("gem_hoe_left"));
        shaped(RecipeCategory.TOOLS, ModItems.GEM_HOE.get())
                .pattern(" XX").pattern(" Y ").pattern(" Y ")
                .define('X', gemAny).define('Y', stick)
                .unlockedBy("has_gem", has(ModTags.Items.GEMS))
                .save(output, grl("gem_hoe_right"));
        shaped(RecipeCategory.TOOLS, ModItems.GEM_PICKAXE.get())
                .pattern("XXX").pattern(" Y ").pattern(" Y ")
                .define('X', gemAny).define('Y', stick)
                .unlockedBy("has_gem", has(ModTags.Items.GEMS))
                .save(output, grl("gem_pickaxe"));
        shaped(RecipeCategory.TOOLS, ModItems.GEM_SHOVEL.get())
                .pattern(" X ").pattern(" Y ").pattern(" Y ")
                .define('X', gemAny).define('Y', stick)
                .unlockedBy("has_gem", has(ModTags.Items.GEMS))
                .save(output, grl("gem_shovel"));
        shaped(RecipeCategory.COMBAT, ModItems.GEM_SWORD.get())
                .pattern("X  ").pattern("X  ").pattern("Y  ")
                .define('X', gemAny).define('Y', stick)
                .unlockedBy("has_gem", has(ModTags.Items.GEMS))
                .save(output, grl("gem_sword_left"));
        shaped(RecipeCategory.COMBAT, ModItems.GEM_SWORD.get())
                .pattern(" X ").pattern(" X ").pattern(" Y ")
                .define('X', gemAny).define('Y', stick)
                .unlockedBy("has_gem", has(ModTags.Items.GEMS))
                .save(output, grl("gem_sword_center"));
        shaped(RecipeCategory.COMBAT, ModItems.GEM_SWORD.get())
                .pattern("  X").pattern("  X").pattern("  Y")
                .define('X', gemAny).define('Y', stick)
                .unlockedBy("has_gem", has(ModTags.Items.GEMS))
                .save(output, grl("gem_sword_right"));
    }

    // ── Helpers ───────────────────────────────────────────────────────────────

    private static ResourceKey<Recipe<?>> grl(String path) {
        return ResourceKey.create(Registries.RECIPE, Identifier.fromNamespaceAndPath(Gwycraft.MOD_ID, path));
    }

    private static Item dyeFor(DyeColor c) {
        return switch (c) {
            case WHITE      -> Items.WHITE_DYE;
            case ORANGE     -> Items.ORANGE_DYE;
            case MAGENTA    -> Items.MAGENTA_DYE;
            case LIGHT_BLUE -> Items.LIGHT_BLUE_DYE;
            case YELLOW     -> Items.YELLOW_DYE;
            case LIME       -> Items.LIME_DYE;
            case PINK       -> Items.PINK_DYE;
            case GRAY       -> Items.GRAY_DYE;
            case LIGHT_GRAY -> Items.LIGHT_GRAY_DYE;
            case CYAN       -> Items.CYAN_DYE;
            case PURPLE     -> Items.PURPLE_DYE;
            case BLUE       -> Items.BLUE_DYE;
            case BROWN      -> Items.BROWN_DYE;
            case GREEN      -> Items.GREEN_DYE;
            case RED        -> Items.RED_DYE;
            case BLACK      -> Items.BLACK_DYE;
        };
    }

    private static Item coloredWoolItem(DyeColor c) {
        return switch (c) {
            case WHITE      -> Item.byBlock(Blocks.WHITE_WOOL);
            case ORANGE     -> Item.byBlock(Blocks.ORANGE_WOOL);
            case MAGENTA    -> Item.byBlock(Blocks.MAGENTA_WOOL);
            case LIGHT_BLUE -> Item.byBlock(Blocks.LIGHT_BLUE_WOOL);
            case YELLOW     -> Item.byBlock(Blocks.YELLOW_WOOL);
            case LIME       -> Item.byBlock(Blocks.LIME_WOOL);
            case PINK       -> Item.byBlock(Blocks.PINK_WOOL);
            case GRAY       -> Item.byBlock(Blocks.GRAY_WOOL);
            case LIGHT_GRAY -> Item.byBlock(Blocks.LIGHT_GRAY_WOOL);
            case CYAN       -> Item.byBlock(Blocks.CYAN_WOOL);
            case PURPLE     -> Item.byBlock(Blocks.PURPLE_WOOL);
            case BLUE       -> Item.byBlock(Blocks.BLUE_WOOL);
            case BROWN      -> Item.byBlock(Blocks.BROWN_WOOL);
            case GREEN      -> Item.byBlock(Blocks.GREEN_WOOL);
            case RED        -> Item.byBlock(Blocks.RED_WOOL);
            case BLACK      -> Item.byBlock(Blocks.BLACK_WOOL);
        };
    }
}
