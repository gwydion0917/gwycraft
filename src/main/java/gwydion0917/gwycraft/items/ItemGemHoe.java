package gwydion0917.gwycraft.items;

import net.minecraft.world.item.HoeItem;
import net.minecraft.world.item.Item;

/**
 * Gem hoe. Random enchant-on-craft is handled by GwycraftPlayerEvents.
 */
public class ItemGemHoe extends HoeItem {
    public ItemGemHoe(Item.Properties props) {
        super(GwyItemTier.MATERIAL, -2.0F, -1.0F, props);
    }
}
