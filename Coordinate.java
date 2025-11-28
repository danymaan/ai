{\rtf1\ansi\ansicpg1252\cocoartf2822
\cocoatextscaling0\cocoaplatform0{\fonttbl\f0\fswiss\fcharset0 Helvetica;}
{\colortbl;\red255\green255\blue255;}
{\*\expandedcolortbl;;}
\margl1440\margr1440\vieww11520\viewh8400\viewkind0
\pard\tx720\tx1440\tx2160\tx2880\tx3600\tx4320\tx5040\tx5760\tx6480\tx7200\tx7920\tx8640\pardirnatural\partightenfactor0

\f0\fs24 \cf0 public class Coordinate \{\
    private int rank;\
    private int file;\
\
    public Coordinate(int rank, int file) \{\
        this.rank = rank;\
        this.file = file;\
    \}\
\
    public int getRank() \{\
        return rank;\
    \}\
\
    public int getFile() \{\
        return file;\
    \}\
\
    public void setRank(int rank) \{\
        this.rank = rank;\
    \}\
\
    public void setFile(int file) \{\
        this.file = file;\
    \}\
\
    public Coordinate add(Coordinate other) \{\
        return new Coordinate(this.rank + other.rank, this.file + other.file);\
    \}\
\
    public Coordinate subtract(Coordinate other) \{\
        return new Coordinate(this.rank - other.rank, this.file - other.file);\
    \}\
\
    @Override\
    public boolean equals(Object obj) \{\
        if (!(obj instanceof Coordinate)) return false;\
        Coordinate c = (Coordinate) obj;\
        return this.rank == c.rank && this.file == c.file;\
    \}\
\
    @Override\
    public int hashCode() \{\
        return rank * 8 + file;\
    \}\
\
    @Override\
    public String toString() \{\
        return "(" + rank + ", " + file + ")";\
    \}\
\}}