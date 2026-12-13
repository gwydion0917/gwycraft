package gwydion0917.gwycraft.worldgen;

import gwydion0917.gwycraft.Gwycraft;
import gwydion0917.gwycraft.enums.EnumGemType;
import net.minecraft.core.HolderSet;
import net.minecraft.core.RegistrySetBuilder;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.neoforged.neoforge.common.world.BiomeModifier;
import net.neoforged.neoforge.registries.NeoForgeRegistries;


/**
 * Worldgen datapack entries for GwyCraft (ConfiguredFeatures, PlacedFeatures,
 * and the biome_modifier JSON). BUILDER is handed to
 * GatherDataEvent#createDatapackRegistryObjects in GwycraftDataGen.
 * Output: data/gwycraft/worldgen/ + data/gwycraft/neoforge/biome_modifier/
 */
public final class ModWorldGenProvider {

    public static final RegistrySetBuilder BUILDER = new RegistrySetBuilder()
            .add(Registries.CONFIGURED_FEATURE, ModWorldGen::bootstrapConfiguredFeatures)
            .add(Registries.PLACED_FEATURE, ModWorldGen::bootstrapPlacedFeatures)
            .add(NeoForgeRegistries.Keys.BIOME_MODIFIERS, ModWorldGenProvider::bootstrapBiomeModifiers);

    private ModWorldGenProvider() {}

    /**
     * Bootstrap the single biome_modifier entry that references all gem ore placed features.
     * The modifier checks config at world-load time; the JSON just wires the feature sets.
     */
    private static void bootstrapBiomeModifiers(
            net.minecraft.data.worldgen.BootstrapContext<BiomeModifier> ctx) {
        var pfLookup = ctx.lookup(Registries.PLACED_FEATURE);

        // Collect overworld and nether holders
        var overworldHolders = new java.util.ArrayList<net.minecraft.core.Holder<net.minecraft.world.level.levelgen.placement.PlacedFeature>>();
        var netherHolders    = new java.util.ArrayList<net.minecraft.core.Holder<net.minecraft.world.level.levelgen.placement.PlacedFeature>>();

        for (EnumGemType gem : EnumGemType.values()) {
            overworldHolders.add(pfLookup.getOrThrow(ModWorldGen.PF_OVERWORLD.get(gem)));
            netherHolders.add(   pfLookup.getOrThrow(ModWorldGen.PF_NETHER.get(gem)));
        }

        ctx.register(
                net.minecraft.resources.ResourceKey.create(NeoForgeRegistries.Keys.BIOME_MODIFIERS,
                        Identifier.fromNamespaceAndPath(Gwycraft.MOD_ID, "add_gem_ores")),
                new GemOreBiomeModifier(
                        HolderSet.direct(overworldHolders),
                        HolderSet.direct(netherHolders)
                )
        );
    }
}
