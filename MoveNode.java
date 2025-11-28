{\rtf1\ansi\ansicpg1252\cocoartf2822
\cocoatextscaling0\cocoaplatform0{\fonttbl\f0\fswiss\fcharset0 Helvetica;}
{\colortbl;\red255\green255\blue255;}
{\*\expandedcolortbl;;}
\margl1440\margr1440\vieww11520\viewh8400\viewkind0
\pard\tx720\tx1440\tx2160\tx2880\tx3600\tx4320\tx5040\tx5760\tx6480\tx7200\tx7920\tx8640\pardirnatural\partightenfactor0

\f0\fs24 \cf0 import java.util.*;\
\
public class MoveNode implements Comparable<MoveNode> \{\
    private Move move;\
    private List<MoveNode> children;\
    private int depth;\
    private int pointAdvantage;\
\
    public MoveNode(Move move, int depth) \{\
        this.move = move;\
        this.depth = depth;\
        this.children = new ArrayList<>();\
        this.pointAdvantage = 0;\
    \}\
\
    public void addChild(MoveNode child) \{\
        children.add(child);\
    \}\
\
    public Move getMove() \{ return move; \}\
    public List<MoveNode> getChildren() \{ return children; \}\
    public int getDepth() \{ return depth; \}\
    public int getPointAdvantage() \{ return pointAdvantage; \}\
    public void setPointAdvantage(int advantage) \{ this.pointAdvantage = advantage; \}\
\
    @Override\
    public int compareTo(MoveNode other) \{\
        return Integer.compare(other.pointAdvantage, this.pointAdvantage);\
    \}\
\}}