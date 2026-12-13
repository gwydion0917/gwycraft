package gwydion0917.gwycraft.items;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.ShovelItem;

/**
 * Gem shovel. Random enchant-on-craft is handled by GwycraftPlayerEvents.
 */
public class ItemGemShovel extends ShovelItem {
    public ItemGemShovel(Item.Properties props) {
        super(GwyItemTier.MATERIAL, 1.5F, -3.0F, props);
    }
}
