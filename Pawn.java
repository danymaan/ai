{\rtf1\ansi\ansicpg1252\cocoartf2822
\cocoatextscaling0\cocoaplatform0{\fonttbl\f0\fswiss\fcharset0 Helvetica;}
{\colortbl;\red255\green255\blue255;}
{\*\expandedcolortbl;;}
\margl1440\margr1440\vieww11520\viewh8400\viewkind0
\pard\tx720\tx1440\tx2160\tx2880\tx3600\tx4320\tx5040\tx5760\tx6480\tx7200\tx7920\tx8640\pardirnatural\partightenfactor0

\f0\fs24 \cf0 import java.util.*;\
\
public class Pawn extends Piece \{\
    private static final int VALUE = 1;\
\
    public Pawn(Board board, boolean side, Coordinate position) \{\
        super(board, side, position);\
    \}\
\
    @Override\
    public String getStringRep() \{\
        return "\uc0\u9650 ";\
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
        int direction = side ? 1 : -1;\
        Coordinate forwardOne = position.add(new Coordinate(0, direction));\
\
        if (board.isValidPos(forwardOne) && board.pieceAtPosition(forwardOne) == null) \{\
            moves.add(new Move(this, forwardOne));\
\
            if (movesMade == 0) \{\
                Coordinate forwardTwo = position.add(new Coordinate(0, 2 * direction));\
                if (board.pieceAtPosition(forwardTwo) == null) \{\
                    moves.add(new Move(this, forwardTwo));\
                \}\
            \}\
        \}\
\
        // Captures\
        for (int rankDir : new int[]\{-1, 1\}) \{\
            Coordinate capturePos = position.add(new Coordinate(rankDir, direction));\
            if (board.isValidPos(capturePos)) \{\
                Piece targetPiece = board.pieceAtPosition(capturePos);\
                if (targetPiece != null && targetPiece.getSide() != side) \{\
                    moves.add(new Move(this, capturePos, targetPiece));\
                \}\
            \}\
        \}\
\
        // En passant\
        Move lastMove = board.getLastMove();\
        if (lastMove != null && lastMove != new NullMove()) \{\
            Piece lastMovedPiece = lastMove.getPiece();\
            if (lastMovedPiece instanceof Pawn && lastMovedPiece.getSide() != side) \{\
                int rankDiff = Math.abs(lastMove.getOldPos().getFile() - lastMove.getNewPos().getFile());\
                if (rankDiff == 2 && lastMove.getNewPos().getRank() == position.getRank()) \{\
                    Coordinate enPassantPos = position.add(new Coordinate(\
                            lastMove.getNewPos().getRank() - position.getRank(), direction\
                    ));\
                    moves.add(createEnPassantMove(enPassantPos, lastMovedPiece));\
                \}\
            \}\
        \}\
\
        return moves.iterator();\
    \}\
\
    private Move createEnPassantMove(Coordinate newPos, Piece capturedPawn) \{\
        Move move = new Move(this, newPos, capturedPawn);\
        move.setPassant(true);\
        move.setSpecialMovePiece(capturedPawn);\
        return move;\
    \}\
\}}