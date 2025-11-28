{\rtf1\ansi\ansicpg1252\cocoartf2822
\cocoatextscaling0\cocoaplatform0{\fonttbl\f0\fswiss\fcharset0 Helvetica;}
{\colortbl;\red255\green255\blue255;}
{\*\expandedcolortbl;;}
\margl1440\margr1440\vieww11520\viewh8400\viewkind0
\pard\tx720\tx1440\tx2160\tx2880\tx3600\tx4320\tx5040\tx5760\tx6480\tx7200\tx7920\tx8640\pardirnatural\partightenfactor0

\f0\fs24 \cf0 import java.util.*;\
\
public class Main \{\
    private static Board board;\
    private static AI ai;\
    private static Scanner scanner;\
    private static boolean playerSide;\
    private static int aiDepth;\
\
    public static void main(String[] args) \{\
        scanner = new Scanner(System.in);\
        boolean twoPlayer = false;\
        String whiteColor = "white";\
        String blackColor = "black";\
\
        for (String arg : args) \{\
            if (arg.equals("-t")) twoPlayer = true;\
            if (arg.equals("-w")) whiteColor = getColorInput("White");\
            if (arg.equals("-b")) blackColor = getColorInput("Black");\
        \}\
\
        board = new Board();\
        board.whiteColor = whiteColor;\
        board.blackColor = blackColor;\
\
        if (twoPlayer) \{\
            twoPlayerGame();\
        \} else \{\
            startGame();\
        \}\
\
        scanner.close();\
    \}\
\
    private static void startGame() \{\
        playerSide = askForPlayerSide();\
        aiDepth = askForDepthOfAI();\
        ai = new AI(board, !playerSide, aiDepth);\
\
        System.out.println(board);\
\
        while (true) \{\
            if (board.isCheckmate()) \{\
                System.out.println("Checkmate!");\
                System.out.println(board.getCurrentSide() ? "You lost!" : "You won!");\
                break;\
            \}\
\
            if (board.isStalemate()) \{\
                System.out.println("Stalemate!");\
                break;\
            \}\
\
            if (board.noMatingMaterial()) \{\
                System.out.println("Draw: Insufficient mating material");\
                break;\
            \}\
\
            if (board.getCurrentSide() == playerSide) \{\
                playerTurn();\
            \} else \{\
                System.out.println("AI is thinking...");\
                ai.makeBestMove();\
                System.out.println("AI moved to " + board.getLastMove().getNewPos());\
            \}\
\
            System.out.println(board);\
        \}\
    \}\
\
    private static void twoPlayerGame() \{\
        while (true) \{\
            if (board.isCheckmate()) \{\
                System.out.println("Checkmate! " + (board.getCurrentSide() ? "Black" : "White") + " wins!");\
                break;\
            \}\
\
            if (board.isStalemate()) \{\
                System.out.println("Stalemate!");\
                break;\
            \}\
\
            System.out.println(board);\
            System.out.println(board.getCurrentSide() ? "\\nWhite's turn:" : "\\nBlack's turn:");\
            playerTurn();\
        \}\
    \}\
\
    private static void playerTurn() \{\
        System.out.print("Enter your move (or 'help' for options): ");\
        String input = scanner.nextLine().trim();\
\
        if (input.equalsIgnoreCase("help")) \{\
            printCommandOptions();\
            playerTurn();\
            return;\
        \}\
\
        if (input.equalsIgnoreCase("undo") && !board.getHistory().isEmpty()) \{\
            board.undoLastMove();\
            playerTurn();\
            return;\
        \}\
\
        Move move = parseInput(input);\
        if (move instanceof NullMove) \{\
            System.out.println("Invalid move");\
            playerTurn();\
        \} else if (!board.moveIsLegal(move)) \{\
            System.out.println("Move is not legal");\
            playerTurn();\
        \} else \{\
            board.makeMove(move);\
        \}\
    \}\
\
    private static Move parseInput(String input) \{\
        if (input.length() >= 4) \{\
            try \{\
                int fromRank = input.charAt(0) - 'a';\
                int fromFile = Character.getNumericValue(input.charAt(1)) - 1;\
                int toRank = input.charAt(2) - 'a';\
                int toFile = Character.getNumericValue(input.charAt(3)) - 1;\
\
                Coordinate from = new Coordinate(fromRank, fromFile);\
                Coordinate to = new Coordinate(toRank, toFile);\
\
                Piece piece = board.pieceAtPosition(from);\
                if (piece != null && piece.getSide() == board.getCurrentSide()) \{\
                    Piece target = board.pieceAtPosition(to);\
                    return new Move(piece, to, target);\
                \}\
            \} catch (Exception e) \{\
                return new NullMove();\
            \}\
        \}\
\
        return new NullMove();\
    \}\
\
    private static void printCommandOptions() \{\
        System.out.println("\\n--- Command Options ---");\
        System.out.println("move: e2e4 (coordinate notation)");\
        System.out.println("help: show this message");\
        System.out.println("undo: undo last move");\
        System.out.println();\
    \}\
\
    private static boolean askForPlayerSide() \{\
        System.out.print("Do you want to play as White? (y/n): ");\
        return scanner.nextLine().toLowerCase().startsWith("y");\
    \}\
\
    private static int askForDepthOfAI() \{\
        System.out.print("AI difficulty (1-5): ");\
        try \{\
            return Integer.parseInt(scanner.nextLine());\
        \} catch (Exception e) \{\
            return 3;\
        \}\
    \}\
\
    private static String getColorInput(String color) \{\
        System.out.print("Color for " + color + ": ");\
        return scanner.nextLine().toLowerCase();\
    \}\
\}}