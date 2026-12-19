package com.hindengine.editor

data class HRect(val x:Float,val y:Float,val width:Float,val height:Float){init{require(width>=0&&height>=0)};fun contains(px:Float,py:Float)=px>=x&&py>=y&&px<=x+width&&py<=y+height}
object HUILayout {fun anchor(parent:HRect,anchorX:Float,anchorY:Float,sizeX:Float,sizeY:Float)=HRect(parent.x+parent.width*anchorX-sizeX/2,parent.y+parent.height*anchorY-sizeY/2,sizeX,sizeY);fun fitAspect(rect:HRect,aspect:Float):HRect{require(aspect>0);val w=minOf(rect.width,rect.height*aspect);val h=w/aspect;return HRect(rect.x+(rect.width-w)/2,rect.y+(rect.height-h)/2,w,h)}}
