package org.example.PieceFactoryPackage.ConcretePieces;

import org.example.MovementStrategyPattern.ConcreteMovementStrategies.RookMovementStrategy;
import org.example.PieceFactoryPackage.Piece;
import org.example.UtilityClasses.Board;
import org.example.UtilityClasses.Cell;

public class Rook extends Piece {

    public Rook(boolean isWhitePiece) {
        super(isWhitePiece,new RookMovementStrategy());
    }

    @Override
    public boolean canMove(Board board, Cell startBlock, Cell endBlock) {
        return super.canMove(board, startBlock, endBlock);
    }
}
