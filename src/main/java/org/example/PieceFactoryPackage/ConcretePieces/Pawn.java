package org.example.PieceFactoryPackage.ConcretePieces;

import org.example.MovementStrategyPattern.ConcreteMovementStrategies.PawnMovementStrategy;
import org.example.PieceFactoryPackage.Piece;
import org.example.UtilityClasses.Board;
import org.example.UtilityClasses.Cell;

public class Pawn extends Piece {

    public Pawn(boolean isWhitePiece) {
        super(isWhitePiece,new PawnMovementStrategy());
    }

    @Override
    public boolean canMove(Board board, Cell startBlock, Cell endBlock) {
        return super.canMove(board, startBlock, endBlock);
    }
}
