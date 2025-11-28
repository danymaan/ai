{\rtf1\ansi\ansicpg1252\cocoartf2822
\cocoatextscaling0\cocoaplatform0{\fonttbl\f0\fswiss\fcharset0 Helvetica;}
{\colortbl;\red255\green255\blue255;}
{\*\expandedcolortbl;;}
\margl1440\margr1440\vieww11520\viewh8400\viewkind0
\pard\tx720\tx1440\tx2160\tx2880\tx3600\tx4320\tx5040\tx5760\tx6480\tx7200\tx7920\tx8640\pardirnatural\partightenfactor0

\f0\fs24 \cf0 import java.util.*;\
\
public class AI \{\
    private Board board;\
    private boolean side;\
    private int depth;\
    private Random random;\
\
    public AI(Board board, boolean side, int depth) \{\
        this.board = board;\
        this.side = side;\
        this.depth = depth;\
        this.random = new Random();\
    \}\
\
    public Move getBestMove() \{\
        List<Move> bestMoves = bestMovesWithMoveTree(generateMoveTree(depth));\
        return bestMoves.isEmpty() ? new NullMove() : bestMoves.get(random.nextInt(bestMoves.size()));\
    \}\
\
    public void makeBestMove() \{\
        Move move = getBestMove();\
        if (!(move instanceof NullMove)) \{\
            board.makeMove(move);\
        \}\
    \}\
\
    private MoveNode generateMoveTree(int maxDepth) \{\
        List<Move> rootMoves = board.getAllMovesLegal(side);\
        MoveNode root = new MoveNode(new NullMove(), 0);\
\
        for (Move move : rootMoves) \{\
            MoveNode child = new MoveNode(move, 1);\
            root.addChild(child);\
            populateNodeChildren(child, maxDepth, side);\
        \}\
\
        return root;\
    \}\
\
    private void populateNodeChildren(MoveNode node, int maxDepth, boolean siblingsSide) \{\
        if (node.getDepth() >= maxDepth) return;\
\
        board.makeMove(node.getMove());\
        List<Move> nextMoves = board.getAllMovesLegal(!siblingsSide);\
\
        for (Move move : nextMoves) \{\
            MoveNode child = new MoveNode(move, node.getDepth() + 1);\
            node.addChild(child);\
            populateNodeChildren(child, maxDepth, !siblingsSide);\
        \}\
\
        board.undoLastMove();\
    \}\
\
    private int getOptimalPointAdvantageForNode(MoveNode node, boolean maximizingSide) \{\
        if (node.getChildren().isEmpty()) \{\
            board.makeMove(node.getMove());\
            int advantage = board.getPointAdvantageOfSide(side);\
            board.undoLastMove();\
            return advantage;\
        \}\
\
        if (maximizingSide) \{\
            int maxEval = Integer.MIN_VALUE;\
            for (MoveNode child : node.getChildren()) \{\
                int eval = getOptimalPointAdvantageForNode(child, false);\
                maxEval = Math.max(maxEval, eval);\
            \}\
            return maxEval;\
        \} else \{\
            int minEval = Integer.MAX_VALUE;\
            for (MoveNode child : node.getChildren()) \{\
                int eval = getOptimalPointAdvantageForNode(child, true);\
                minEval = Math.min(minEval, eval);\
            \}\
            return minEval;\
        \}\
    \}\
\
    private List<Move> bestMovesWithMoveTree(MoveNode root) \{\
        List<Move> bestMoves = new ArrayList<>();\
        int bestScore = Integer.MIN_VALUE;\
\
        for (MoveNode child : root.getChildren()) \{\
            int score = getOptimalPointAdvantageForNode(child, false);\
\
            if (score > bestScore) \{\
                bestScore = score;\
                bestMoves.clear();\
                bestMoves.add(child.getMove());\
            \} else if (score == bestScore) \{\
                bestMoves.add(child.getMove());\
            \}\
        \}\
\
        return bestMoves;\
    \}\
\}}