package com.hindengine.editor

import kotlin.math.abs

data class GridCell(val x:Int,val z:Int)
class NavigationGrid(val width:Int,val height:Int,blocked:Set<GridCell> = emptySet()) {
    private val walls=blocked.toMutableSet()
    init { require(width>0 && height>0) }
    fun setBlocked(cell:GridCell,value:Boolean){if(value)walls+=cell else walls-=cell}
    fun walkable(c:GridCell)=c.x in 0 until width && c.z in 0 until height && c !in walls
    /** Four-neighbour A* with Manhattan heuristic. Returns empty when no route exists. */
    fun findPath(start:GridCell,goal:GridCell):List<GridCell> {
        if(!walkable(start)||!walkable(goal)) return emptyList()
        val open=mutableSetOf(start);val came=mutableMapOf<GridCell,GridCell>();val g=mutableMapOf(start to 0);val f=mutableMapOf(start to h(start,goal))
        while(open.isNotEmpty()) { val current=open.minBy{f[it]?:Int.MAX_VALUE}; if(current==goal){val path=mutableListOf(current);var c=current;while(c in came){c=came.getValue(c);path.add(c)};return path.asReversed()};open.remove(current)
            val neighbours=listOf(GridCell(current.x+1,current.z),GridCell(current.x-1,current.z),GridCell(current.x,current.z+1),GridCell(current.x,current.z-1))
            for(n in neighbours.filter(::walkable)){val tentative=(g[current]?:Int.MAX_VALUE)+1;if(tentative<(g[n]?:Int.MAX_VALUE)){came[n]=current;g[n]=tentative;f[n]=tentative+h(n,goal);open+=n}}
        };return emptyList()
    }
    private fun h(a:GridCell,b:GridCell)=abs(a.x-b.x)+abs(a.z-b.z)
}
