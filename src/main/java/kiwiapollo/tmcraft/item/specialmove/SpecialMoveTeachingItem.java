package kiwiapollo.tmcraft.item.specialmove;

import com.cobblemon.mod.common.api.types.ElementalType;
import com.cobblemon.mod.common.pokemon.Pokemon;
import kiwiapollo.tmcraft.item.MoveTeachingItem;

public class SpecialMoveTeachingItem extends MoveTeachingItem {
    public SpecialMoveTeachingItem(String move, ElementalType type) {
        super(move, type, "item.tmcraft.special_move_item");
    }

    @Override
    protected boolean isPokemonAbleToLearnMove(Pokemon pokemon) {
        return isLearnedBySpecial(pokemon);
    }
}
