package com.hindengine.editor

object HPathSmoothing {fun simplify(points:List<Pair<Int,Int>>):List<Pair<Int,Int>>{if(points.size<3)return points;val out=mutableListOf(points.first());for(i in 1 until points.size-1){val a=out.last();val b=points[i];val c=points[i+1];val cross=(b.first-a.first)*(c.second-b.second)-(b.second-a.second)*(c.first-b.first);if(cross!=0)out.add(b)};out.add(points.last());return out}}
