package net.erutobusiness.orblayervariants;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.registries.ForgeRegistries;

import java.util.ArrayList;
import java.util.List;

/**
 * Orb of Origin: Layer Variants — a client-only JEI helper.
 *
 * <p>Origins ships no JEI plugin, so JEI shows a single {@code origins:orb_of_origin} with no NBT.
 * Using that entry re-rolls <b>every</b> layer at once, and per-layer orbs produced by datapack
 * recipes never appear in the item list at all.
 *
 * <p>This mod only talks to JEI. It changes nothing on the server.
 */
@Mod(OrbLayerVariants.MOD_ID)
public class OrbLayerVariants {

    public static final String MOD_ID = "orblayervariants";

    /** The orb item added by Origins. */
    public static final ResourceLocation ORB_ID = new ResourceLocation("origins", "orb_of_origin");

    /**
     * The origin layer that Origins itself defines, and the class layer from Origins: Classes.
     * These are the two layers that exist in a stock Origins setup.
     */
    private static final String[][] LAYERS = {
            {"origins:origin", "種族の珠"},
            {"origins-classes:class", "職業の珠"},
    };

    /**
     * The "no origin" entry. It is registered with {@code special = true}, which is what lets it be
     * used as a target for a layer it is not a member of — that is how "clear this one layer, then
     * open its selection screen" is expressed.
     */
    private static final String EMPTY_ORIGIN = "origins:empty";

    public OrbLayerVariants() {
    }

    /** Builds the orb stacks, matching exactly what the datapack recipes produce. */
    public static List<ItemStack> orbVariants() {
        List<ItemStack> out = new ArrayList<>();
        var item = ForgeRegistries.ITEMS.getValue(ORB_ID);
        if (item == null) {
            return out;
        }
        for (String[] layer : LAYERS) {
            ItemStack stack = new ItemStack(item);
            CompoundTag target = new CompoundTag();
            target.putString("Layer", layer[0]);
            target.putString("Origin", EMPTY_ORIGIN);
            ListTag targets = new ListTag();
            targets.add(target);
            CompoundTag tag = stack.getOrCreateTag();
            tag.put("Targets", targets);
            CompoundTag display = new CompoundTag();
            display.putString("Name", "{\"text\":\"" + layer[1] + "\",\"italic\":false,\"color\":\"light_purple\"}");
            tag.put("display", display);
            out.add(stack);
        }
        return out;
    }
}
