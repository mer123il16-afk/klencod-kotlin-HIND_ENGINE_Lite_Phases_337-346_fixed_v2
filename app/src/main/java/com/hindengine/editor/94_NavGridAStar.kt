package com.hindengine.editor

import kotlin.math.abs
import java.util.PriorityQueue
data class HGridCell(val x:Int,val y:Int)
class HNavGrid(val width:Int,val height:Int,blocked:Set<HGridCell> = emptySet()){private val walls=blocked.toMutableSet();init{require(width>0&&height>0);require(walls.all{inside(it)})};fun inside(c:HGridCell)=c.x in 0 until width&&c.y in 0 until height;fun setBlocked(c:HGridCell,b:Boolean){require(inside(c));if(b)walls+=c else walls-=c};fun walkable(c:HGridCell)=inside(c)&&c !in walls
 fun findPath(start:HGridCell,goal:HGridCell):List<HGridCell>{if(!walkable(start)||!walkable(goal))return emptyList();val open=PriorityQueue(compareBy<Pair<HGridCell,Int>>{it.second});val g=mutableMapOf(start to 0);val came=mutableMapOf<HGridCell,HGridCell>();open+=start to heuristic(start,goal);val dirs=listOf(HGridCell(1,0),HGridCell(-1,0),HGridCell(0,1),HGridCell(0,-1));while(open.isNotEmpty()){val cur=open.remove().first;if(cur==goal){val path=mutableListOf(cur);var c=cur;while(c!=start){c=came[c]?:break;path+=c};return path.asReversed()};for(d in dirs){val n=HGridCell(cur.x+d.x,cur.y+d.y);if(!walkable(n))continue;val ng=g.getValue(cur)+1;if(ng<(g[n]?:Int.MAX_VALUE)){came[n]=cur;g[n]=ng;open+=n to ng+heuristic(n,goal)}}};return emptyList()}
 private fun heuristic(a:HGridCell,b:HGridCell)=abs(a.x-b.x)+abs(a.y-b.y)
}
