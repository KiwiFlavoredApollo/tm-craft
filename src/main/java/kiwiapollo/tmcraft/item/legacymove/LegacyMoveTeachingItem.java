package kiwiapollo.tmcraft.item.legacymove;

import com.cobblemon.mod.common.api.types.ElementalType;
import com.cobblemon.mod.common.pokemon.Pokemon;
import kiwiapollo.tmcraft.item.MoveTeachingItem;

public class LegacyMoveTeachingItem extends MoveTeachingItem {
    public LegacyMoveTeachingItem(String move, ElementalType type) {
        super(move, type, "item.tmcraft.legacy_move_item");
    }

    @Override
    protected boolean isPokemonAbleToLearnMove(Pokemon pokemon) {
        return isLearnedByLegacy(pokemon);
    }
}
