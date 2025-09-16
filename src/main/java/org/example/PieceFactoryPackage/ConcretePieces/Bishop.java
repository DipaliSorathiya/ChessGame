package org.example.PieceFactoryPackage.ConcretePieces;

import org.example.MovementStrategyPattern.ConcreteMovementStrategies.BishopMovementStrategy;
import org.example.PieceFactoryPackage.Piece;
import org.example.UtilityClasses.Board;
import org.example.UtilityClasses.Cell;

public class Bishop extends Piece {

    public Bishop(boolean isWhitePeice) {
        super(isWhitePeice,new BishopMovementStrategy());
    }

    @Override
    public boolean canMove(Board board, Cell startBlock, Cell endBlock) {
        return super.canMove(board, startBlock, endBlock);
    }
}
