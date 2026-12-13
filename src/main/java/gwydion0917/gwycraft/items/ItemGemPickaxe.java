package gwydion0917.gwycraft.items;

import net.minecraft.world.item.Item;

/**
 * Gem pickaxe. PickaxeItem was removed in 1.21.5; pickaxe behaviour now comes from
 * Item.Properties.pickaxe(). Random enchant-on-craft is handled by GwycraftPlayerEvents.
 */
public class ItemGemPickaxe extends Item {
    public ItemGemPickaxe(Item.Properties props) {
        super(props.pickaxe(GwyItemTier.MATERIAL, 1.0F, -2.8F));
    }
}
