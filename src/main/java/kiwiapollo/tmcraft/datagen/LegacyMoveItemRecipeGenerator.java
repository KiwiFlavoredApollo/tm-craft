package kiwiapollo.tmcraft.datagen;

import kiwiapollo.tmcraft.item.legacymove.LegacyMoveItem;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricRecipeProvider;
import net.minecraft.data.server.recipe.CookingRecipeJsonBuilder;
import net.minecraft.data.server.recipe.RecipeExporter;
import net.minecraft.item.Item;
import net.minecraft.item.ItemConvertible;
import net.minecraft.item.Items;
import net.minecraft.recipe.Ingredient;
import net.minecraft.recipe.book.RecipeCategory;
import net.minecraft.registry.Registries;
import net.minecraft.registry.RegistryWrapper;
import net.minecraft.util.Identifier;

import java.util.List;
import java.util.concurrent.CompletableFuture;

public class LegacyMoveItemRecipeGenerator extends FabricRecipeProvider {
    private static final float EXPERIENCE = 0;
    private static final int COOKING_TIME = 200;
    private static final String GROUP = "legacy";

    public LegacyMoveItemRecipeGenerator(FabricDataOutput output, CompletableFuture<RegistryWrapper.WrapperLookup> lookup) {
        super(output, lookup);
    }

    public void generate(RecipeExporter exporter) {
        for (Item legacy : LegacyMoveItem.getAll()) {
            offerSmelting(
                    exporter,
                    getInputItems(legacy),
                    RecipeCategory.MISC,
                    legacy,
                    EXPERIENCE,
                    COOKING_TIME,
                    GROUP
            );
        }
    }

    private List<ItemConvertible> getInputItems(Item legacy) {
        return List.of(
                getTmMoveItem(legacy),
                getEggMoveItem(legacy),
                getTutorMoveItem(legacy)
        );
    }

    private Item getTmMoveItem(Item legacy) {
        Identifier identifier = Registries.ITEM.getId(legacy);
        Identifier i = Identifier.tryParse(identifier.toString().replace("legacy_", "tm_"));
        return Registries.ITEM.get(i);
    }

    private Item getEggMoveItem(Item legacy) {
        Identifier identifier = Registries.ITEM.getId(legacy);
        Identifier i = Identifier.tryParse(identifier.toString().replace("legacy_", "egg_"));
        return Registries.ITEM.get(i);

    }

    private Item getTutorMoveItem(Item legacy) {
        Identifier identifier = Registries.ITEM.getId(legacy);
        Identifier i = Identifier.tryParse(identifier.toString().replace("legacy_", "tutor_"));
        return Registries.ITEM.get(i);
    }
}
