package enemies;

import interfaces.Treasure;
import treasures.GoldCoin;

public class Goblin extends Enemy {
    public Goblin(int x, int y) {
        super("Goblin", 30, 8, "Un pequeño goblin verde con dientes afilados", 'G', x, y);
    }

    @Override
    public Treasure getDroppedTreasure() {
        return new GoldCoin(x, y);
    }
}