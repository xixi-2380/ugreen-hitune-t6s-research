package org.ugreenresearch.t6sstudio;

import java.nio.charset.StandardCharsets;
import java.util.*;

public final class DeviceState {
    private final Map<String,Object> values=new LinkedHashMap<>();
    private final Map<Integer,Map<String,Object>> phones=new TreeMap<>();
    private int[] customFrequencies;
    public synchronized void clear() {values.clear();phones.clear();customFrequencies=null;}
    public synchronized void clearPhones(){phones.clear();values.remove("phonesReadAt");}
    synchronized void rcspDiagnostic(RcspProbe probe, RcspProbe.Result result, boolean pending) {
        values.put(probe.field, result.message);
        values.put(probe.field + "Pending", pending);
        if (probe == RcspProbe.EQ) values.put("rcspEqBands", result.bands);
    }
    public synchronized boolean knownFirmware030() {
        return "0.3.0".equals(values.get("leftVersion")) && "0.3.0".equals(values.get("rightVersion"));
    }
    public synchronized Map<String,Object> snapshot() {
        Map<String,Object> result=new LinkedHashMap<>(values);
        result.put("phones",new ArrayList<>(phones.values()));
        result.put("customEqSupported",customFrequencies!=null);
        result.put("knownFirmware030",knownFirmware030());
        return result;
    }
    public synchronized int[] customFrequencies() {
        return customFrequencies==null?null:customFrequencies.clone();
    }
    public synchronized int number(String key,int fallback) {
        Object v=values.get(key);return v instanceof Number?((Number)v).intValue():fallback;
    }
    public synchronized int[] gestureValues() {
        Object v=values.get("gestures");
        if(!(v instanceof int[]))throw new IllegalStateException("尚未读到完整手势");
        return ((int[])v).clone();
    }
    public synchronized boolean response(byte[] b,long timestamp) {
        if(b.length<8)return false;
        int cmd=b[3]&255;
        if(cmd==32) {
            // Newer UG1 query response uses [cmd,length, TLV...]; also accept status variant.
            int start=(b.length==(b[4]&255)+7)?5:6;
            if(start==6&&(b[4]&255)==0)return false;
            if(start+2>b.length-2||b[start]!=1)return false;
            int len=b[start+1]&255;
            if(len==0||len%3!=0||start+2+len!=b.length-2)return false;
            int[] f=new int[len/3],g=new int[len/3];
            List<Map<String,Object>> bands=new ArrayList<>();
            for(int i=0;i<f.length;i++) {
                int at=start+2+i*3;
                f[i]=((b[at]&255)<<8)|(b[at+1]&255);g[i]=(b[at+2]&255)-6;
                if(f[i]==0||g[i]<-6||g[i]>6)return false;
                bands.add(eqBand(f[i],g[i]));
            }
            customFrequencies=f;values.put("customEq",bands);values.put("customEqReadAt",timestamp);
            return true;
        }
        // The RN adapter reads the SET acknowledgement result at offset 5.
        if(cmd==33&&b.length==8&&b[4]==1)return b[5]==0;
        if((b[4]&255)==0)return false;
        byte[] p=Arrays.copyOfRange(b,6,b.length-2);
        if(cmd==1&&p.length>=6) {
            values.put("leftVersion",version(p,0));values.put("rightVersion",version(p,3));
        } else if(cmd==4&&p.length>=16) {
            String[] fields={"leftBattery","rightBattery","caseBattery","noise","eq","dual","game","highQuality"};
            for(int i=0;i<8;i++)values.put(fields[i],p[i]&255);
            int[] gesture=new int[8];for(int i=0;i<8;i++)gesture[i]=p[i+8]&255;
            values.put("gestures",gesture);
            optional(p,16,"language");optional(p,19,"promptVolume");optional(p,20,"spatial");
            optional(p,21,"wear");optional(p,22,"volumeAdd");optional(p,23,"volumeMinus");
            optional(p,24,"audioShare");optional(p,25,"windNoise");
            values.put("readAt",timestamp);
        } else if(cmd==13&&p.length>=2) {
            int count=p[0]&255,slot=p[1]&255;
            if(count==0||slot==0){phones.clear();return true;}
            if(slot<1||slot>2||p.length<8)return false;
            if(count==1)phones.clear();
            Map<String,Object> phone=new LinkedHashMap<>();
            phone.put("slot",slot);
            phone.put("name",new String(p,2,p.length-8,StandardCharsets.UTF_8));
            phone.put("mac",Protocol.hex(Arrays.copyOfRange(p,p.length-6,p.length)));
            phones.put(slot,phone);
            values.put("phonesReadAt",timestamp);
        } else if(cmd==15) {
            for(int i=0;i+1<p.length;i+=2)values.put("codec"+(p[i]&255),p[i+1]&255);
        } else if(p.length>0) {
            String key=cmd==5?"eq":cmd==6?"dual":cmd==8?"game":cmd==9?"noise":
                cmd==11?"highQuality":cmd==12?"language":cmd==16?"inBox":
                cmd==17?"promptVolume":cmd==18?"spatial":null;
            if(key!=null)values.put(key,p[0]&255);
        }
        return true;
    }
    static Map<String,Object> eqBand(int frequency,int gain) {
        Map<String,Object> band=new LinkedHashMap<>();
        band.put("fc",frequency);band.put("gain",gain);
        return band;
    }
    public synchronized void notification(byte[] b,long timestamp) {
        if(b.length<5)return;
        int type=b[4]&255;
        if(type==1&&b.length>=8) {
            values.put("leftBattery",b[5]&255);values.put("rightBattery",b[6]&255);
            values.put("caseBattery",b[7]&255);values.put("batteryAt",timestamp);
        } else if(b.length>=6) {
            String key=type==2?"noise":type==4?"game":type==5?"eq":type==10?"spatial":
                type==11?"audioShare":type==12?"dual":null;
            if(key!=null)values.put(key,b[5]&255);
            // type 8 is earbud master/slave, never an audio-source/gesture event.
        }
    }
    private void optional(byte[] p,int i,String key){if(p.length>i)values.put(key,p[i]&255);else values.remove(key);}
    private static String version(byte[] p,int i){return (p[i]&255)+"."+(p[i+1]&255)+"."+(p[i+2]&255);}
}
