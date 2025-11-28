{\rtf1\ansi\ansicpg1252\cocoartf2822
\cocoatextscaling0\cocoaplatform0{\fonttbl\f0\fswiss\fcharset0 Helvetica;}
{\colortbl;\red255\green255\blue255;}
{\*\expandedcolortbl;;}
\margl1440\margr1440\vieww11520\viewh8400\viewkind0
\pard\tx720\tx1440\tx2160\tx2880\tx3600\tx4320\tx5040\tx5760\tx6480\tx7200\tx7920\tx8640\pardirnatural\partightenfactor0

\f0\fs24 \cf0 import java.util.*;\
\
public class Board \{\
    public static final boolean WHITE = true;\
    public static final boolean BLACK = false;\
\
    private List<Piece> pieces;\
    private List<Object[]> history; // Object[] = \{Move, Piece\}\
    private int points;\
    private boolean currentSide;\
    private int movesMade;\
    private boolean checkmate;\
    private String whiteColor;\
    private String blackColor;\
    private boolean isCheckered;\
    private Map<Integer, String> tileColors;\
\
    public Board() \{\
        this(false, false, false, false);\
    \}\
\
    public Board(boolean mateInOne, boolean castleBoard, boolean passant, boolean promotion) \{\
        pieces = new ArrayList<>();\
        history = new ArrayList<>();\
        points = 0;\
        currentSide = WHITE;\
        movesMade = 0;\
        checkmate = false;\
        whiteColor = "white";\
        blackColor = "black";\
        isCheckered = false;\
        tileColors = new HashMap<>();\
        tileColors.put(0, "#769656");\
        tileColors.put(1, "#BACA44");\
\
        initializeBoard(mateInOne, castleBoard, passant, promotion);\
    \}\
\
    private void initializeBoard(boolean mateInOne, boolean castleBoard, boolean passant, boolean promotion) \{\
        if (!mateInOne && !castleBoard && !passant && !promotion) \{\
            // Black back rank\
            pieces.add(new Rook(this, BLACK, new Coordinate(0, 7)));\
            pieces.add(new Knight(this, BLACK, new Coordinate(1, 7)));\
            pieces.add(new Bishop(this, BLACK, new Coordinate(2, 7)));\
            pieces.add(new Queen(this, BLACK, new Coordinate(3, 7)));\
            pieces.add(new King(this, BLACK, new Coordinate(4, 7)));\
            pieces.add(new Bishop(this, BLACK, new Coordinate(5, 7)));\
            pieces.add(new Knight(this, BLACK, new Coordinate(6, 7)));\
            pieces.add(new Rook(this, BLACK, new Coordinate(7, 7)));\
\
            // Black pawns\
            for (int x = 0; x < 8; x++) \{\
                pieces.add(new Pawn(this, BLACK, new Coordinate(x, 6)));\
            \}\
\
            // White pawns\
            for (int x = 0; x < 8; x++) \{\
                pieces.add(new Pawn(this, WHITE, new Coordinate(x, 1)));\
            \}\
\
            // White back rank\
            pieces.add(new Rook(this, WHITE, new Coordinate(0, 0)));\
            pieces.add(new Knight(this, WHITE, new Coordinate(1, 0)));\
            pieces.add(new Bishop(this, WHITE, new Coordinate(2, 0)));\
            pieces.add(new Queen(this, WHITE, new Coordinate(3, 0)));\
            pieces.add(new King(this, WHITE, new Coordinate(4, 0)));\
            pieces.add(new Bishop(this, WHITE, new Coordinate(5, 0)));\
            pieces.add(new Knight(this, WHITE, new Coordinate(6, 0)));\
            pieces.add(new Rook(this, WHITE, new Coordinate(7, 0)));\
        \} else if (promotion) \{\
            Pawn pawnToPromote = new Pawn(this, WHITE, new Coordinate(1, 6));\
            pawnToPromote.setMovesMade(1);\
            pieces.add(pawnToPromote);\
            pieces.add(new King(this, WHITE, new Coordinate(4, 0)));\
            pieces.add(new King(this, BLACK, new Coordinate(3, 2)));\
        \}\
    \}\
\
    public void makeMove(Move move) \{\
        addMoveToHistory(move);\
\
        if (move.isKingsideCastle() || move.isQueensideCastle()) \{\
            King king = (King) move.getPiece();\
            Piece rook = move.getSpecialMovePiece();\
\
            movePieceToPosition(king, move.getNewPos());\
            movePieceToPosition(rook, move.getRookMove().getNewPos());\
\
            king.setMovesMade(king.getMovesMade() + 1);\
            rook.setMovesMade(rook.getMovesMade() + 1);\
        \} else if (move.isPromotion()) \{\
            Piece pieceToTake = move.getPieceToCapture();\
            pieces.remove(move.getPiece());\
\
            if (pieceToTake != null) \{\
                if (pieceToTake.getSide() == WHITE) points -= pieceToTake.getValue();\
                if (pieceToTake.getSide() == BLACK) points += pieceToTake.getValue();\
                pieces.remove(pieceToTake);\
            \}\
\
            pieces.add(move.getSpecialMovePiece());\
            if (move.getPiece().getSide() == WHITE)\
                points += move.getSpecialMovePiece().getValue() - 1;\
            if (move.getPiece().getSide() == BLACK)\
                points -= move.getSpecialMovePiece().getValue() - 1;\
\
            move.getPiece().setMovesMade(move.getPiece().getMovesMade() + 1);\
        \} else \{\
            Piece pieceToMove = move.getPiece();\
            Piece pieceToTake = move.getPieceToCapture();\
\
            if (pieceToTake != null) \{\
                if (pieceToTake.getSide() == WHITE) points -= pieceToTake.getValue();\
                if (pieceToTake.getSide() == BLACK) points += pieceToTake.getValue();\
                pieces.remove(pieceToTake);\
            \}\
\
            movePieceToPosition(pieceToMove, move.getNewPos());\
            pieceToMove.setMovesMade(pieceToMove.getMovesMade() + 1);\
        \}\
\
        movesMade++;\
        currentSide = !currentSide;\
    \}\
\
    public void undoLastMove() \{\
        if (history.isEmpty()) return;\
\
        Object[] lastEntry = history.remove(history.size() - 1);\
        Move lastMove = (Move) lastEntry[0];\
        Piece pieceTaken = (Piece) lastEntry[1];\
\
        if (lastMove.isKingsideCastle() || lastMove.isQueensideCastle()) \{\
            King king = (King) lastMove.getPiece();\
            Piece rook = lastMove.getSpecialMovePiece();\
\
            movePieceToPosition(king, lastMove.getOldPos());\
            king.setMovesMade(king.getMovesMade() - 1);\
\
            if (rook != null) \{\
                movePieceToPosition(rook, lastMove.getRookMove().getOldPos());\
                rook.setMovesMade(rook.getMovesMade() - 1);\
            \}\
        \} else if (lastMove.isPromotion()) \{\
            Piece pawnPromoted = lastMove.getPiece();\
            Piece promotedPiece = pieceAtPosition(lastMove.getNewPos());\
            pieces.remove(promotedPiece);\
\
            if (pieceTaken != null) \{\
                if (pieceTaken.getSide() == WHITE) points += pieceTaken.getValue();\
                if (pieceTaken.getSide() == BLACK) points -= pieceTaken.getValue();\
                pieces.add(pieceTaken);\
            \}\
\
            pieces.add(pawnPromoted);\
            if (pawnPromoted.getSide() == WHITE)\
                points -= promotedPiece.getValue() - 1;\
            else if (pawnPromoted.getSide() == BLACK)\
                points += promotedPiece.getValue() - 1;\
\
            pawnPromoted.setMovesMade(pawnPromoted.getMovesMade() - 1);\
        \} else \{\
            Piece pieceToMoveBack = lastMove.getPiece();\
            movePieceToPosition(pieceToMoveBack, lastMove.getOldPos());\
\
            if (pieceTaken != null) \{\
                if (pieceTaken.getSide() == WHITE) points += pieceTaken.getValue();\
                if (pieceTaken.getSide() == BLACK) points -= pieceTaken.getValue();\
                pieces.add(pieceTaken);\
            \}\
\
            pieceToMoveBack.setMovesMade(pieceToMoveBack.getMovesMade() - 1);\
        \}\
\
        currentSide = !currentSide;\
    \}\
\
    public boolean isCheckmate() \{\
        return getAllMovesLegal(currentSide).isEmpty() && isInCheck(currentSide);\
    \}\
\
    public boolean isStalemate() \{\
        return getAllMovesLegal(currentSide).isEmpty() && !isInCheck(currentSide);\
    \}\
\
    public boolean isInCheck(boolean side) \{\
        for (Move move : getAllMovesUnfiltered(!side)) \{\
            Piece targetPiece = move.getPieceToCapture();\
            if (targetPiece != null && targetPiece.getStringRep().equals("K")) \{\
                return true;\
            \}\
        \}\
        return false;\
    \}\
\
    public boolean noMatingMaterial() \{\
        if (pieces.size() == 2) return true;\
\
        if (pieces.size() == 3) \{\
            for (Piece piece : pieces) \{\
                if (piece.getStringRep().equals("B") || piece.getStringRep().equals("N")) \{\
                    return true;\
                \}\
            \}\
        \}\
\
        return false;\
    \}\
\
    public Move getLastMove() \{\
        return history.isEmpty() ? new NullMove() : (Move) history.get(history.size() - 1)[0];\
    \}\
\
    public Piece getLastPieceMoved() \{\
        return history.isEmpty() ? new NullPiece() : ((Move) history.get(history.size() - 1)[0]).getPiece();\
    \}\
\
    private void addMoveToHistory(Move move) \{\
        Piece pieceTaken = null;\
\
        if (move.isPassant()) \{\
            pieceTaken = move.getSpecialMovePiece();\
        \} else if (move.getPieceToCapture() != null) \{\
            pieceTaken = move.getPieceToCapture();\
        \}\
\
        history.add(new Object[]\{move, pieceTaken\});\
    \}\
\
    public String toString() \{\
        return wrapStringRep(makeUnicodeStringRep(pieces));\
    \}\
\
    private String makeUnicodeStringRep(List<Piece> pieces) \{\
        Map<String, String> displayLookup = new HashMap<>();\
        displayLookup.put("R", "\uc0\u9820 ");\
        displayLookup.put("N", "\uc0\u9822 ");\
        displayLookup.put("B", "\uc0\u9821 ");\
        displayLookup.put("K", "\uc0\u9818 ");\
        displayLookup.put("Q", "\uc0\u9819 ");\
        displayLookup.put("\uc0\u9650 ", "\u9823 ");\
\
        StringBuilder sb = new StringBuilder();\
\
        for (int y = 7; y >= 0; y--) \{\
            for (int x = 0; x < 8; x++) \{\
                Piece piece = pieceAtPosition(new Coordinate(x, y));\
                String pieceRep = "  ";\
\
                if (piece != null) \{\
                    String fgColor = piece.getSide() == WHITE ? "\\u001B[37m" : "\\u001B[30m";\
                    pieceRep = fgColor + displayLookup.get(piece.getStringRep()) + " \\u001B[0m";\
                \}\
\
                sb.append(pieceRep);\
            \}\
            sb.append("\\n");\
        \}\
\
        return sb.toString().trim();\
    \}\
\
    private String wrapStringRep(String stringRep) \{\
        String[] lines = stringRep.split("\\n");\
        StringBuilder sb = new StringBuilder();\
\
        for (int r = 0; r < lines.length; r++) \{\
            sb.append((8 - r)).append("  ").append(lines[r].trim()).append("\\n");\
        \}\
\
        sb.append("\\n   a b c d e f g h");\
        return sb.toString().trim();\
    \}\
\
    public String rankOfPiece(Piece piece) \{\
        return String.valueOf(piece.getPosition().getFile() + 1);\
    \}\
\
    public String fileOfPiece(Piece piece) \{\
        String[] files = \{"a", "b", "c", "d", "e", "f", "g", "h"\};\
        return files[piece.getPosition().getRank()];\
    \}\
\
    public String positionToHumanCoord(Coordinate pos) \{\
        String[] files = \{"a", "b", "c", "d", "e", "f", "g", "h"\};\
        return files[pos.getRank()] + (pos.getFile() + 1);\
    \}\
\
    public boolean isValidPos(Coordinate pos) \{\
        return pos.getRank() >= 0 && pos.getRank() <= 7 && pos.getFile() >= 0 && pos.getFile() <= 7;\
    \}\
\
    public Piece pieceAtPosition(Coordinate pos) \{\
        for (Piece piece : pieces) \{\
            if (piece.getPosition().equals(pos)) \{\
                return piece;\
            \}\
        \}\
        return null;\
    \}\
\
    public void movePieceToPosition(Piece piece, Coordinate pos) \{\
        piece.setPosition(pos);\
    \}\
\
    public int getPointAdvantageOfSide(boolean side) \{\
        int whitePoints = 0, blackPoints = 0;\
\
        for (Piece piece : pieces) \{\
            if (piece.getSide() == WHITE) \{\
                whitePoints += piece.getValue();\
            \} else \{\
                blackPoints += piece.getValue();\
            \}\
        \}\
\
        return side == WHITE ? whitePoints - blackPoints : blackPoints - whitePoints;\
    \}\
\
    public List<Move> getAllMovesUnfiltered(boolean side) \{\
        List<Move> moves = new ArrayList<>();\
\
        for (Piece piece : pieces) \{\
            if (piece.getSide() == side) \{\
                Iterator<Move> pieceMoves = piece.getPossibleMoves();\
                while (pieceMoves.hasNext()) \{\
                    moves.add(pieceMoves.next());\
                \}\
            \}\
        \}\
\
        return moves;\
    \}\
\
    public boolean testIfLegalBoard(boolean side) \{\
        for (Move move : getAllMovesUnfiltered(side)) \{\
            Piece targetPiece = move.getPieceToCapture();\
            if (targetPiece != null && targetPiece.getStringRep().equals("K")) \{\
                return false;\
            \}\
        \}\
        return true;\
    \}\
\
    public boolean moveIsLegal(Move move) \{\
        boolean side = move.getPiece().getSide();\
        makeMove(move);\
        boolean isLegal = testIfLegalBoard(!side);\
        undoLastMove();\
        return isLegal;\
    \}\
\
    public List<Move> getAllMovesLegal(boolean side) \{\
        List<Move> legalMoves = new ArrayList<>();\
\
        for (Move move : getAllMovesUnfiltered(side)) \{\
            if (moveIsLegal(move)) \{\
                legalMoves.add(move);\
            \}\
        \}\
\
        return legalMoves;\
    \}\
\
    // Getters\
    public List<Piece> getPieces() \{ return pieces; \}\
    public List<Object[]> getHistory() \{ return history; \}\
    public int getPoints() \{ return points; \}\
    public boolean getCurrentSide() \{ return currentSide; \}\
    public int getMovesMade() \{ return movesMade; \}\
    public boolean isCheckmate() \{ return checkmate; \}\
\}}