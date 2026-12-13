package gwydion0917.gwycraft.items;

import net.minecraft.world.item.Item;

/**
 * Gem sword. SwordItem was removed in 1.21.5; sword behaviour now comes from
 * Item.Properties.sword(). Random enchant-on-craft is handled by GwycraftPlayerEvents.
 */
public class ItemGemSword extends Item {
    public ItemGemSword(Item.Properties props) {
        super(props.sword(GwyItemTier.MATERIAL, 3.0F, -2.4F));
    }
}
