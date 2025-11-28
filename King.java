{\rtf1\ansi\ansicpg1252\cocoartf2822
\cocoatextscaling0\cocoaplatform0{\fonttbl\f0\fswiss\fcharset0 Helvetica;}
{\colortbl;\red255\green255\blue255;}
{\*\expandedcolortbl;;}
\margl1440\margr1440\vieww11520\viewh8400\viewkind0
\pard\tx720\tx1440\tx2160\tx2880\tx3600\tx4320\tx5040\tx5760\tx6480\tx7200\tx7920\tx8640\pardirnatural\partightenfactor0

\f0\fs24 \cf0 import java.util.*;\
\
public class King extends Piece \{\
    private static final int VALUE = 100;\
    private static final int[][] DIRECTIONS = \{\
            \{1, 0\}, \{-1, 0\}, \{0, 1\}, \{0, -1\},\
            \{1, 1\}, \{1, -1\}, \{-1, 1\}, \{-1, -1\}\
    \};\
\
    public King(Board board, boolean side, Coordinate position) \{\
        super(board, side, position);\
    \}\
\
    @Override\
    public String getStringRep() \{\
        return "K";\
    \}\
\
    @Override\
    public int getValue() \{\
        return VALUE;\
    \}\
\
    @Override\
    public Iterator<Move> getPossibleMoves() \{\
        List<Move> moves = new ArrayList<>();\
\
        // Regular king moves\
        for (int[] dir : DIRECTIONS) \{\
            Coordinate targetPos = position.add(new Coordinate(dir[0], dir[1]));\
\
            if (!board.isValidPos(targetPos)) continue;\
\
            Piece targetPiece = board.pieceAtPosition(targetPos);\
            if (targetPiece == null) \{\
                moves.add(new Move(this, targetPos));\
            \} else if (targetPiece.getSide() != side) \{\
                moves.add(new Move(this, targetPos, targetPiece));\
            \}\
        \}\
\
        // Castling\
        if (movesMade == 0 && !board.isInCheck(side)) \{\
            // Kingside castling\
            if (canCastleKingside()) \{\
                Move castleMove = new Move(this, position.add(new Coordinate(2, 0)));\
                castleMove.setKingsideCastle(true);\
                moves.add(castleMove);\
            \}\
\
            // Queenside castling\
            if (canCastleQueenside()) \{\
                Move castleMove = new Move(this, position.add(new Coordinate(-2, 0)));\
                castleMove.setQueensideCastle(true);\
                moves.add(castleMove);\
            \}\
        \}\
\
        return moves.iterator();\
    \}\
\
    private boolean canCastleKingside() \{\
        int rookFile = 7;\
        Coordinate rookPos = new Coordinate(rookFile, position.getFile());\
        Piece rook = board.pieceAtPosition(rookPos);\
\
        if (rook == null || !(rook instanceof Rook) || rook.getMovesMade() != 0) \{\
            return false;\
        \}\
\
        for (int i = position.getRank() + 1; i < rookFile; i++) \{\
            if (board.pieceAtPosition(new Coordinate(i, position.getFile())) != null) \{\
                return false;\
            \}\
        \}\
\
        return true;\
    \}\
\
    private boolean canCastleQueenside() \{\
        int rookFile = 0;\
        Coordinate rookPos = new Coordinate(rookFile, position.getFile());\
        Piece rook = board.pieceAtPosition(rookPos);\
\
        if (rook == null || !(rook instanceof Rook) || rook.getMovesMade() != 0) \{\
            return false;\
        \}\
\
        for (int i = position.getRank() - 1; i > rookFile; i--) \{\
            if (board.pieceAtPosition(new Coordinate(i, position.getFile())) != null) \{\
                return false;\
            \}\
        \}\
\
        return true;\
    \}\
\}}