{\rtf1\ansi\ansicpg1252\cocoartf2822
\cocoatextscaling0\cocoaplatform0{\fonttbl\f0\fswiss\fcharset0 Helvetica;}
{\colortbl;\red255\green255\blue255;}
{\*\expandedcolortbl;;}
\margl1440\margr1440\vieww11520\viewh8400\viewkind0
\pard\tx720\tx1440\tx2160\tx2880\tx3600\tx4320\tx5040\tx5760\tx6480\tx7200\tx7920\tx8640\pardirnatural\partightenfactor0

\f0\fs24 \cf0 public class Move \{\
    private Piece piece;\
    private Coordinate oldPos;\
    private Coordinate newPos;\
    private Piece pieceToCapture;\
    private Piece specialMovePiece;\
    private Move rookMove;\
    private boolean kingsideCastle;\
    private boolean queensideCastle;\
    private boolean passant;\
    private boolean promotion;\
    private boolean checkmate;\
    private boolean stalemate;\
    private String notation;\
\
    public Move(Piece piece, Coordinate newPos) \{\
        this.piece = piece;\
        this.oldPos = piece.getPosition();\
        this.newPos = newPos;\
        this.pieceToCapture = null;\
        this.specialMovePiece = null;\
        this.rookMove = null;\
        this.kingsideCastle = false;\
        this.queensideCastle = false;\
        this.passant = false;\
        this.promotion = false;\
        this.checkmate = false;\
        this.stalemate = false;\
        this.notation = "";\
    \}\
\
    public Move(Piece piece, Coordinate newPos, Piece pieceToCapture) \{\
        this(piece, newPos);\
        this.pieceToCapture = pieceToCapture;\
    \}\
\
    // Getters and Setters\
    public Piece getPiece() \{ return piece; \}\
    public Coordinate getOldPos() \{ return oldPos; \}\
    public Coordinate getNewPos() \{ return newPos; \}\
    public Piece getPieceToCapture() \{ return pieceToCapture; \}\
    public void setPieceToCapture(Piece piece) \{ this.pieceToCapture = piece; \}\
    \
    public Piece getSpecialMovePiece() \{ return specialMovePiece; \}\
    public void setSpecialMovePiece(Piece piece) \{ this.specialMovePiece = piece; \}\
    \
    public Move getRookMove() \{ return rookMove; \}\
    public void setRookMove(Move move) \{ this.rookMove = move; \}\
    \
    public boolean isKingsideCastle() \{ return kingsideCastle; \}\
    public void setKingsideCastle(boolean value) \{ this.kingsideCastle = value; \}\
    \
    public boolean isQueensideCastle() \{ return queensideCastle; \}\
    public void setQueensideCastle(boolean value) \{ this.queensideCastle = value; \}\
    \
    public boolean isPassant() \{ return passant; \}\
    public void setPassant(boolean value) \{ this.passant = value; \}\
    \
    public boolean isPromotion() \{ return promotion; \}\
    public void setPromotion(boolean value) \{ this.promotion = value; \}\
    \
    public boolean isCheckmate() \{ return checkmate; \}\
    public void setCheckmate(boolean value) \{ this.checkmate = value; \}\
    \
    public boolean isStalemate() \{ return stalemate; \}\
    public void setStalemate(boolean value) \{ this.stalemate = value; \}\
    \
    public String getNotation() \{ return notation; \}\
    public void setNotation(String notation) \{ this.notation = notation; \}\
\
    @Override\
    public String toString() \{\
        return piece.getStringRep() + oldPos + " -> " + newPos;\
    \}\
\}\
\
class NullMove extends Move \{\
    public NullMove() \{\
        super(new NullPiece(), new Coordinate(0, 0));\
    \}\
\}}