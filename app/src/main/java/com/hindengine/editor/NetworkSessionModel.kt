package com.hindengine.editor

/** Transport-agnostic multiplayer session model; it does not open sockets or provide anti-cheat. */
data class NetworkPeer(val id:String,val displayName:String,val isHost:Boolean=false)
class NetworkSessionModel(val sessionId:String,val maxPeers:Int=8){private val peers=linkedMapOf<String,NetworkPeer>();var started=false;private set
    fun join(peer:NetworkPeer):Boolean {if(started||peers.size>=maxPeers||peer.id.isBlank()||peer.id in peers)return false;peers[peer.id]=peer;return true}
    fun leave(id:String){if(!started)peers.remove(id)}
    fun start(hostId:String):Boolean {if(peers[hostId]?.isHost!=true||peers.isEmpty())return false;started=true;return true}
    fun members()=peers.values.toList()
}
