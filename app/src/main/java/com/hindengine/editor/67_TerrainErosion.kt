package com.hindengine.editor

object HTerrainTools {fun smooth(map:HTerrainHeightmap,iterations:Int=1):HTerrainHeightmap{require(iterations in 0..20);var a=map.copySamples();repeat(iterations){val b=a.copyOf();for(z in 1 until map.height-1)for(x in 1 until map.width-1){var sum=0f;for(dz in -1..1)for(dx in -1..1)sum+=a[(z+dz)*map.width+x+dx];b[z*map.width+x]=sum/9f};a=b};return HTerrainHeightmap(map.width,map.height,a)}}
