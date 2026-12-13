package gwydion0917.gwycraft.data;

import gwydion0917.gwycraft.Gwycraft;
import gwydion0917.gwycraft.worldgen.ModWorldGenProvider;
import net.neoforged.neoforge.data.event.GatherDataEvent;

import java.util.Set;

/**
 * Entry point for all GwyCraft data generators (Minecraft 26.1.2).
 * The "data" run uses clientData(), which fires GatherDataEvent.Client and generates
 * both client and server data. ExistingFileHelper and the NeoForge
 * BlockStateProvider/ItemModelProvider were removed in 1.21.4; blockstates, block/item
 * models and client item definitions (assets/gwycraft/items) are hand-authored JSON.
 */
public class GwycraftDataGen {

    public static void gatherClientData(GatherDataEvent.Client event) {
        event.createProvider(ModRecipeProvider.Runner::new);
        event.createProvider(ModLootTableProvider::new);
        event.createBlockAndItemTags(ModTagsProvider.GwycraftBlockTags::new,
                ModTagsProvider.GwycraftItemTags::new);

        // WorldGen data (ConfiguredFeatures, PlacedFeatures, BiomeModifier)
        event.createDatapackRegistryObjects(ModWorldGenProvider.BUILDER, Set.of(Gwycraft.MOD_ID));

        event.createProvider(ModLanguageProvider::new);
    }
}
