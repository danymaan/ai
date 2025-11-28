{\rtf1\ansi\ansicpg1252\cocoartf2822
\cocoatextscaling0\cocoaplatform0{\fonttbl\f0\fswiss\fcharset0 Helvetica;}
{\colortbl;\red255\green255\blue255;}
{\*\expandedcolortbl;;}
\margl1440\margr1440\vieww11520\viewh8400\viewkind0
\pard\tx720\tx1440\tx2160\tx2880\tx3600\tx4320\tx5040\tx5760\tx6480\tx7200\tx7920\tx8640\pardirnatural\partightenfactor0

\f0\fs24 \cf0 import java.util.*;\
\
public abstract class Piece \{\
    protected Board board;\
    protected boolean side;\
    protected Coordinate position;\
    protected int movesMade;\
\
    public Piece(Board board, boolean side, Coordinate position) \{\
        this.board = board;\
        this.side = side;\
        this.position = position;\
        this.movesMade = 0;\
    \}\
\
    public abstract String getStringRep();\
\
    public abstract int getValue();\
\
    public abstract Iterator<Move> getPossibleMoves();\
\
    public boolean getSide() \{\
        return side;\
    \}\
\
    public Coordinate getPosition() \{\
        return position;\
    \}\
\
    public void setPosition(Coordinate position) \{\
        this.position = position;\
    \}\
\
    public int getMovesMade() \{\
        return movesMade;\
    \}\
\
    public void setMovesMade(int moves) \{\
        this.movesMade = moves;\
    \}\
\
    protected Iterator<Move> movesInDirectionFromPos(\
            Coordinate startPos, Coordinate direction, boolean side) \{\
        List<Move> moves = new ArrayList<>();\
        Coordinate nextPos = startPos.add(direction);\
\
        while (board.isValidPos(nextPos)) \{\
            Piece pieceAtNextPos = board.pieceAtPosition(nextPos);\
\
            if (pieceAtNextPos == null) \{\
                moves.add(new Move(this, nextPos));\
            \} else if (pieceAtNextPos.getSide() != side) \{\
                moves.add(new Move(this, nextPos, pieceAtNextPos));\
                break;\
            \} else \{\
                break;\
            \}\
\
            nextPos = nextPos.add(direction);\
        \}\
\
        return moves.iterator();\
    \}\
\}\
\
class NullPiece extends Piece \{\
    public NullPiece() \{\
        super(null, false, null);\
    \}\
\
    @Override\
    public String getStringRep() \{\
        return "";\
    \}\
\
    @Override\
    public int getValue() \{\
        return 0;\
    \}\
\
    @Override\
    public Iterator<Move> getPossibleMoves() \{\
        return new ArrayList<Move>().iterator();\
    \}\
\}}