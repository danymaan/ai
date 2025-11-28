{\rtf1\ansi\ansicpg1252\cocoartf2822
\cocoatextscaling0\cocoaplatform0{\fonttbl\f0\fswiss\fcharset0 Helvetica;}
{\colortbl;\red255\green255\blue255;}
{\*\expandedcolortbl;;}
\margl1440\margr1440\vieww11520\viewh8400\viewkind0
\pard\tx720\tx1440\tx2160\tx2880\tx3600\tx4320\tx5040\tx5760\tx6480\tx7200\tx7920\tx8640\pardirnatural\partightenfactor0

\f0\fs24 \cf0 import java.util.*;\
\
public class Queen extends Piece \{\
    private static final int VALUE = 9;\
    private static final int[][] DIRECTIONS = \{\
            \{1, 0\}, \{-1, 0\}, \{0, 1\}, \{0, -1\},\
            \{1, 1\}, \{1, -1\}, \{-1, 1\}, \{-1, -1\}\
    \};\
\
    public Queen(Board board, boolean side, Coordinate position) \{\
        super(board, side, position);\
    \}\
\
    @Override\
    public String getStringRep() \{\
        return "Q";\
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
        for (int[] dir : DIRECTIONS) \{\
            Coordinate direction = new Coordinate(dir[0], dir[1]);\
            Iterator<Move> dirMoves = movesInDirectionFromPos(position, direction, side);\
            while (dirMoves.hasNext()) \{\
                moves.add(dirMoves.next());\
            \}\
        \}\
\
        return moves.iterator();\
    \}\
\}}