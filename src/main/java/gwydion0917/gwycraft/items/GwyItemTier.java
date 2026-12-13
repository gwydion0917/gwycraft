package gwydion0917.gwycraft.items;

import gwydion0917.gwycraft.data.ModTags;
import gwydion0917.gwycraft.registration.ModItems;
import net.minecraft.core.component.DataComponents;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.item.ToolMaterial;
import net.neoforged.neoforge.event.ModifyDefaultComponentsEvent;

import java.util.List;

/**
 * Tool material for GwyCraft gem tools.
 * 1.21.2+ replaced the Tier interface with the ToolMaterial record; tool behaviour
 * (durability, mining rules, attributes, enchantability) is applied to Item.Properties.
 * Iron-level harvest, 500 uses, speed 8, +2 damage, enchantability 22.
 */
public final class GwyItemTier {

    public static final ToolMaterial MATERIAL = new ToolMaterial(
            BlockTags.INCORRECT_FOR_IRON_TOOL, 500, 8.0F, 2.0F, 22, ModTags.Items.GEMS);

    private GwyItemTier() {}

    /**
     * Gem tools have never been repairable with material (the old isValidRepairItem
     * overrides returned false). ToolMaterial always adds a REPAIRABLE component,
     * so strip it from the gem tools' default components (mod bus listener).
     */
    public static void removeMaterialRepair(ModifyDefaultComponentsEvent event) {
        for (var tool : List.of(ModItems.GEM_HATCHET, ModItems.GEM_HOE, ModItems.GEM_PICKAXE,
                ModItems.GEM_SHOVEL, ModItems.GEM_SWORD)) {
            event.modify(tool.get(), (components, context, key) -> components.set(DataComponents.REPAIRABLE, null));
        }
    }
}
