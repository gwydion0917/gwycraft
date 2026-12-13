package gwydion0917.gwycraft.items;

import net.minecraft.world.item.AxeItem;
import net.minecraft.world.item.Item;

/**
 * Gem axe (hatchet). Random enchant-on-craft is handled by GwycraftPlayerEvents.
 * AxeItem keeps its stripping behaviour; stats come from GwyItemTier.MATERIAL.
 */
public class ItemGemHatchet extends AxeItem {
    public ItemGemHatchet(Item.Properties props) {
        super(GwyItemTier.MATERIAL, 5.0F, -3.0F, props);
    }
}
