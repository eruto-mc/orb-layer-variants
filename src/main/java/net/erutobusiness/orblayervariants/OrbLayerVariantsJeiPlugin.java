package net.erutobusiness.orblayervariants;

import mezz.jei.api.IModPlugin;
import mezz.jei.api.JeiPlugin;
import mezz.jei.api.registration.IExtraIngredientRegistration;
import mezz.jei.api.registration.ISubtypeRegistration;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraftforge.registries.ForgeRegistries;

/**
 * Makes JEI aware of per-layer Orb of Origin variants.
 *
 * <ul>
 *   <li>{@code useNbtForSubtypes} — without it JEI collapses every orb into one entry, because
 *       Origins registers no subtype interpreter of its own.</li>
 *   <li>{@code addExtraItemStacks} — the variants exist only as datapack recipe outputs, so they
 *       are in no creative tab and JEI would never list them.</li>
 * </ul>
 *
 * <p>Once listed, pressing the recipe key on a variant finds the recipe that makes it.
 */
@JeiPlugin
public class OrbLayerVariantsJeiPlugin implements IModPlugin {

    @Override
    public ResourceLocation getPluginUid() {
        return new ResourceLocation(OrbLayerVariants.MOD_ID, "jei");
    }

    @Override
    public void registerItemSubtypes(ISubtypeRegistration registration) {
        Item orb = ForgeRegistries.ITEMS.getValue(OrbLayerVariants.ORB_ID);
        if (orb != null) {
            registration.useNbtForSubtypes(orb);
        }
    }

    @Override
    public void registerExtraIngredients(IExtraIngredientRegistration registration) {
        registration.addExtraItemStacks(OrbLayerVariants.orbVariants());
    }
}
