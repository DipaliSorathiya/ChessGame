package org.example.PieceFactoryPackage;

import org.example.PieceFactoryPackage.ConcretePieces.*;

public class PieceFactory {

    public static Piece createPiece(String peiceType, boolean isWhitePiece) {
        switch(peiceType.toLowerCase()) {
            case "king" :
                return new King(isWhitePiece);
            case "queen":
                return new Queen(isWhitePiece);
            case "bishop":
                return new Bishop(isWhitePiece);
            case "knight":
                return new Knight(isWhitePiece);
            case "rook":
                return new Rook(isWhitePiece);
            case "pawn":
                return new Pawn(isWhitePiece);
            default:
                throw new IllegalArgumentException("Unknown piece type: "+peiceType);
        }
    }
}
