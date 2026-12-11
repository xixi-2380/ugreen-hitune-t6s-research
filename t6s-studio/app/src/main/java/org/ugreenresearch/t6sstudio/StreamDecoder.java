package org.ugreenresearch.t6sstudio;

import java.util.Arrays;

/** Handles split and coalesced streams; hardware notifications have no CRC in this format. */
public final class StreamDecoder {
    public interface Sink { void frame(String kind,byte[] bytes);void discarded(int count); }
    private byte[] buffered=new byte[0];
    private final Sink sink;
    public StreamDecoder(Sink sink){this.sink=sink;}
    public void feed(byte[] chunk) {
        byte[] joined=Arrays.copyOf(buffered,buffered.length+chunk.length);
        System.arraycopy(chunk,0,joined,buffered.length,chunk.length);
        buffered=joined;
        while(buffered.length>=3) {
            int start=findHeader(buffered);
            if(start<0) {drop(Math.max(0,buffered.length-2));return;}
            if(start>0)drop(start);
            if(buffered.length<7)return;
            int first=buffered[0]&255,size;
            String kind;
            if(first==0xdd) {
                // Generic app replies include status+length. Custom EQ replies may use length only.
                int regular=(buffered[5]&255)+8;
                int special=(buffered[4]&255)+7;
                size=regular;
                int command=buffered[3]&255;
                if(command==32&&(buffered[4]&255)>1&&buffered[5]==1){
                    size=special;if(buffered.length<size)return;
                } else if(command==33&&buffered[4]==1&&validCrc(buffered,special)){
                    size=special;
                } else if(buffered.length<regular)return;
                if(!validCrc(buffered,size)){drop(1);continue;}
                kind="response";
            } else if(first==0x85) {
                size=(buffered[3]&255)+4;
                if(size<5){drop(1);continue;}
                if(buffered.length<size)return;
                kind="notification";
            } else {
                size=((buffered[5]&255)<<8)+(buffered[6]&255)+8;
                if(size>4096){drop(1);continue;}
                if(buffered.length<size)return;
                if((buffered[size-1]&255)!=0xef){drop(1);continue;}
                kind="jieli";
            }
            byte[] packet=Arrays.copyOf(buffered,size);
            buffered=Arrays.copyOfRange(buffered,size,buffered.length);
            sink.frame(kind,packet);
        }
        if(buffered.length>8192)drop(buffered.length-2);
    }
    private static int findHeader(byte[] b) {
        for(int i=0;i+2<b.length;i++) {
            int a=b[i]&255,c=b[i+1]&255,d=b[i+2]&255;
            if(a==0xdd&&c==0xee&&d==0xff||a==0x85&&c==0x86&&d==0x87
                    ||a==0xfe&&c==0xdc&&d==0xba)return i;
        }
        return -1;
    }
    public static boolean validCrc(byte[] b,int length) {
        if(length<7||length>b.length)return false;
        int wanted=(b[length-2]&255)|((b[length-1]&255)<<8);
        return Protocol.crc(b,3,length-5,true)==wanted;
    }
    private void drop(int count) {
        if(count<=0)return;
        buffered=Arrays.copyOfRange(buffered,count,buffered.length);
        sink.discarded(count);
    }
}
