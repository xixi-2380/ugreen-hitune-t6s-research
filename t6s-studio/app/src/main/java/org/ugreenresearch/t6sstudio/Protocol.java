package org.ugreenresearch.t6sstudio;

import java.io.ByteArrayOutputStream;
import java.util.Arrays;

/** Typed UG1 operations traced to the supplied APK; no arbitrary-command entry point. */
public final class Protocol {
    private Protocol() {}
    private static final int[] STOCK_DOUBLE_TAP = {0,1,5,4,9};
    private static final int[] EXTENDED_DOUBLE_TAP = {0,1,5,4,9,2,3,6,7,8,11};
    public static final int[][] GESTURE_OPTIONS = {
        {0,1,2,3},EXTENDED_DOUBLE_TAP,{0,6,7,11},{0,6,8},
        {0,1,2,3},EXTENDED_DOUBLE_TAP,{0,6,7,11},{0,6,8}
    };
    public static int crc(byte[] b, int offset, int length, boolean response) {
        int c=0xffff;
        for(int i=offset;i<offset+length;i++) {
            if(response) {
                c^=(b[i]&255)<<8;
                for(int bit=0;bit<8;bit++) c=(c&0x8000)!=0?(c<<1)^0x1021:c<<1;
            } else {
                c^=b[i]&255;
                for(int bit=0;bit<8;bit++) c=(c&1)!=0?(c>>>1)^0xa001:c>>>1;
            }
            c&=0xffff;
        }
        return c;
    }
    private static byte[] frame(int cmd, byte[] data) {
        if(data.length>255) throw new IllegalArgumentException("载荷过长");
        byte[] b=new byte[data.length+7];
        b[0]=(byte)0xaa;b[1]=(byte)0xbb;b[2]=(byte)0xcc;b[3]=(byte)cmd;b[4]=(byte)data.length;
        System.arraycopy(data,0,b,5,data.length);
        int c=crc(b,3,data.length+2,false);
        b[b.length-2]=(byte)c;b[b.length-1]=(byte)(c>>8);
        return b;
    }
    private static byte[] bytes(int... values) {
        byte[] b=new byte[values.length];
        for(int i=0;i<values.length;i++) {
            if(values[i]<0||values[i]>255) throw new IllegalArgumentException("参数不是字节");
            b[i]=(byte)values[i];
        }
        return b;
    }
    public static byte[] query(int cmd) {
        if(cmd!=1&&cmd!=4&&cmd!=13&&cmd!=15&&cmd!=16&&cmd!=31&&cmd!=32)
            throw new IllegalArgumentException("不是已定义的查询");
        return frame(cmd,bytes(cmd==32?1:0));
    }
    public static byte[] eqPreset(int value) { range(value,0,7);return frame(5,bytes(value)); }
    public static byte[] game(boolean on) { return frame(8,bytes(on?1:0)); }
    public static byte[] spatial(boolean on) { return frame(18,bytes(on?1:0)); }
    public static byte[] highQuality(boolean on) { return frame(11,bytes(on?1:0)); }
    public static byte[] dual(boolean on) { return frame(6,bytes(on?1:0)); }
    public static byte[] closeDualDisconnect(int slot, byte[] mac) {
        range(slot,1,2);
        if(mac==null||mac.length!=6) throw new IllegalArgumentException("设备地址无效");
        byte[] data=new byte[8];data[1]=(byte)slot;System.arraycopy(mac,0,data,2,6);
        return frame(6,data);
    }
    public static byte[] anc(int value) {
        int[] known={0,1,2,160,161,162,176,177,178,192,193,194};
        if(!contains(known,value)) throw new IllegalArgumentException("T6s 未确认的降噪值");
        return frame(9,bytes(value));
    }
    public static int ancMode(int current, int mode) {
        range(mode,0,2);
        int band=current&0xf0;
        if(band!=0xa0&&band!=0xb0&&band!=0xc0) band=0xa0;
        return band+mode;
    }
    public static byte[] gestures(int[] values, boolean knownFirmware030) {
        if(values==null||values.length!=8) throw new IllegalArgumentException("需要完整八项手势");
        for(int i=0;i<8;i++) {
            if(!contains(GESTURE_OPTIONS[i],values[i]))
                throw new IllegalArgumentException("该动作不在 T6s 对应手势选项内");
            if(!knownFirmware030&&(i==1||i==5)&&!contains(STOCK_DOUBLE_TAP,values[i]))
                throw new IllegalArgumentException("实验双击需要先读到左右耳固件均为 0.3.0");
        }
        return frame(10,bytes(values));
    }
    public static byte[] promptLanguage(int value) { range(value,0,2);return frame(12,bytes(value)); }
    public static byte[] promptVolume(int value) { range(value,1,15);return frame(17,bytes(value)); }
    public static byte[] find(int side, boolean on) { range(side,1,2);return frame(7,bytes(on?1:0,side)); }
    public static byte[] factoryReset() { return frame(14,bytes(0)); }
    public static byte[] customEq(int[] frequencies, int[] gains, int[] deviceFrequencies) {
        // Only edit frequency slots successfully returned by this device in this connection.
        if(frequencies==null||gains==null||deviceFrequencies==null||frequencies.length==0
                ||frequencies.length!=gains.length||frequencies.length>84
                ||!Arrays.equals(frequencies,deviceFrequencies))
            throw new IllegalArgumentException("须先读到耳机频段，且不能更改频率槽位");
        ByteArrayOutputStream payload=new ByteArrayOutputStream();
        payload.write(1);payload.write(frequencies.length*3);
        for(int i=0;i<frequencies.length;i++) {
            range(frequencies[i],1,65535);range(gains[i],-6,6);
            payload.write(frequencies[i]>>8);payload.write(frequencies[i]&255);payload.write(gains[i]+6);
        }
        return frame(33,payload.toByteArray());
    }
    public static byte[] activateCustomEq(boolean capability) {
        if(!capability) throw new IllegalArgumentException("耳机自定义 EQ 能力尚未确认");
        return frame(5,bytes(160));
    }
    public static void range(int v,int low,int high) {
        if(v<low||v>high) throw new IllegalArgumentException("参数超出范围 "+low+"…"+high);
    }
    public static boolean contains(int[] list,int value) {
        for(int item:list) if(item==value)return true;return false;
    }
    public static String hex(byte[] b) {
        StringBuilder s=new StringBuilder();
        for(byte x:b)s.append(String.format(java.util.Locale.ROOT,"%02X",x&255));
        return s.toString();
    }
}
