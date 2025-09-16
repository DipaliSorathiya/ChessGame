package org.example.MovementStrategyPattern.ConcreteMovementStrategies;

import org.example.MovementStrategyPattern.MovementStrategy;
import org.example.UtilityClasses.Board;
import org.example.UtilityClasses.Cell;

public class KnightMovementStrategy implements MovementStrategy {

    @Override
    public boolean canMove(Board board, Cell startCell, Cell endCell) {
        return false;
    }
}
