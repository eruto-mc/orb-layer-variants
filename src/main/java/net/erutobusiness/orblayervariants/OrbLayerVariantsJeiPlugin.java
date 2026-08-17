package net.erutobusiness.orblayervariants;

import java.util.List;
import mezz.jei.api.IModPlugin;
import mezz.jei.api.JeiPlugin;
import mezz.jei.api.constants.VanillaTypes;
import mezz.jei.api.registration.IExtraIngredientRegistration;
import mezz.jei.api.registration.ISubtypeRegistration;
import mezz.jei.api.runtime.IJeiRuntime;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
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

    /**
     * Hides the plain, NBT-less orb from the item list.
     *
     * <p>The plain orb re-rolls <b>every</b> layer at once, which no pack that splits origins into
     * layers wants a player to do by accident. It is the only orb Origins puts in a creative tab,
     * so before this it was the <em>first</em> orb anyone found in JEI.
     *
     * <p>This is safe to do only because {@link #registerItemSubtypes} calls
     * {@code useNbtForSubtypes} on the same item: with subtypes registered, the no-NBT stack is a
     * distinct entry, so removing it leaves the per-layer variants listed. Without that call this
     * would hide every orb.
     *
     * <p>Recipes are unaffected — {@code removeIngredientsAtRuntime} only touches the item list, so
     * a recipe that consumes a plain orb still shows it as an ingredient.
     */
    @Override
    public void onRuntimeAvailable(IJeiRuntime jeiRuntime) {
        Item orb = ForgeRegistries.ITEMS.getValue(OrbLayerVariants.ORB_ID);
        if (orb == null) {
            return;
        }
        jeiRuntime.getIngredientManager()
                .removeIngredientsAtRuntime(VanillaTypes.ITEM_STACK, List.of(new ItemStack(orb)));
    }
}
