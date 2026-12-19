package com.hindengine.editor

class DeterministicRandom(seed:Long) { private var state=if(seed==0L) -7046029254386353131L else seed; fun nextLong():Long { var z=(state+ -7046029254386353131L);state=z;z=(z xor (z ushr 30))* -4658895280553007687L;z=(z xor (z ushr 27))* -7723592293110705685L;return z xor (z ushr 31) }; fun nextFloat():Float=((nextLong() ushr 40).toFloat()/16777216f); fun nextInt(bound:Int):Int { require(bound>0);return ((nextLong() ushr 1)%bound).toInt() } }
