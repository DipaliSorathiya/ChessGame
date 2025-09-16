package org.example.MovementStrategyPattern;

import org.example.UtilityClasses.Board;
import org.example.UtilityClasses.Cell;

public interface MovementStrategy {
    boolean canMove(Board board, Cell startCell, Cell endCell);
}
