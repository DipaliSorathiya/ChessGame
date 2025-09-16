package org.example.PieceFactoryPackage.ConcretePieces;

import org.example.MovementStrategyPattern.ConcreteMovementStrategies.QueenMovementStrategy;
import org.example.PieceFactoryPackage.Piece;
import org.example.UtilityClasses.Board;
import org.example.UtilityClasses.Cell;

public class Queen  extends Piece {

    public Queen(boolean isWhitePiece) {
        super(isWhitePiece,new QueenMovementStrategy());
    }

    @Override
    public boolean canMove(Board board, Cell startBlock, Cell endBlock) {
        return super.canMove(board, startBlock, endBlock);
    }
}
