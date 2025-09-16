package org.example.PieceFactoryPackage.ConcretePieces;

import org.example.MovementStrategyPattern.ConcreteMovementStrategies.KingMovementStrategy;
import org.example.PieceFactoryPackage.Piece;
import org.example.UtilityClasses.Board;
import org.example.UtilityClasses.Cell;

public class Knight extends Piece {

    public Knight(boolean isWhitepiece) {
        super(isWhitepiece,new KingMovementStrategy());
    }

    @Override
    public boolean canMove(Board board, Cell startBlock, Cell endBlock) {
        return super.canMove(board, startBlock, endBlock);
    }
}
