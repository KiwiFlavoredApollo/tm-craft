package kiwiapollo.tmcraft.item.specialmove;

import kiwiapollo.tmcraft.TMCraft;
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.item.ItemGroup;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

public class SpecialMoveItemGroup {
    public static final ItemGroup ITEM_GROUP = FabricItemGroup.builder()
            .icon(() -> new ItemStack(SpecialMoveItem.SPECIAL_ACID))
            .displayName(Text.translatable("item_group.tmcraft.special_move"))
            .build();

    public static final RegistryKey<ItemGroup> ITEM_GROUP_REGISTRY_KEY = RegistryKey.of(Registries.ITEM_GROUP.getKey(), Identifier.of(TMCraft.MOD_ID, "special_move_item_group"));

    public static void initialize() {
        register();
    }

    private static void register() {
        Registry.register(Registries.ITEM_GROUP, SpecialMoveItemGroup.ITEM_GROUP_REGISTRY_KEY, SpecialMoveItemGroup.ITEM_GROUP);

        ItemGroupEvents.modifyEntriesEvent(SpecialMoveItemGroup.ITEM_GROUP_REGISTRY_KEY).register(itemGroup -> {
            SpecialMoveItem.getAll().forEach(itemGroup::add);
        });
    }
}
