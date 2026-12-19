package com.hindengine.editor

data class ItemDefinition(val id:String,val displayName:String,val maxStack:Int=99)
data class InventoryStack(val itemId:String,var count:Int)
class InventorySystem(private val definitions:Map<String,ItemDefinition>,val capacity:Int=24) {
    private val stacks=mutableListOf<InventoryStack>()
    fun add(itemId:String,amount:Int):Int {require(amount>=0);val def=definitions[itemId]?:return amount;var left=amount
        for(s in stacks.filter{it.itemId==itemId}){val n=minOf(left,def.maxStack-s.count);s.count+=n;left-=n;if(left==0)return 0}
        while(left>0&&stacks.size<capacity){val n=minOf(left,def.maxStack);stacks+=InventoryStack(itemId,n);left-=n};return left
    }
    fun remove(itemId:String,amount:Int):Boolean {require(amount>=0);if(count(itemId)<amount)return false;var left=amount;val it=stacks.iterator();while(it.hasNext()&&left>0){val s=it.next();if(s.itemId==itemId){val n=minOf(left,s.count);s.count-=n;left-=n;if(s.count==0)it.remove()}};return true}
    fun count(itemId:String)=stacks.filter{it.itemId==itemId}.sumOf{it.count}
    fun snapshot():List<InventoryStack> = stacks.map{it.copy()}
}
