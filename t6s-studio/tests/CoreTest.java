import org.ugreenresearch.t6sstudio.*;
import java.util.*;
import java.io.*;
import java.nio.charset.StandardCharsets;

public class CoreTest {
    static int assertions;
    static void check(boolean value,String name){assertions++;if(!value)throw new AssertionError(name);}
    static void rejects(Runnable action,String name){
        try{action.run();throw new AssertionError("Accepted "+name);}catch(IllegalArgumentException expected){assertions++;}
    }
    static byte[] unhex(String s){byte[] b=new byte[s.length()/2];for(int i=0;i<b.length;i++)b[i]=(byte)Integer.parseInt(s.substring(i*2,i*2+2),16);return b;}
    static byte[] response(int cmd,int status,byte[] payload,boolean special){
        byte[] b=new byte[payload.length+(special?7:8)];
        b[0]=(byte)0xdd;b[1]=(byte)0xee;b[2]=(byte)0xff;b[3]=(byte)cmd;
        int at=4;if(!special)b[at++]=(byte)status;
        b[at++]=(byte)payload.length;System.arraycopy(payload,0,b,at,payload.length);
        int c=Protocol.crc(b,3,b.length-5,true);b[b.length-2]=(byte)c;b[b.length-1]=(byte)(c>>8);return b;
    }
    public static void main(String[] args)throws Exception{
        byte[] vector="123456789".getBytes(StandardCharsets.US_ASCII);
        check(Protocol.crc(vector,0,9,false)==0x4b37,"Modbus reference");
        check(Protocol.crc(vector,0,9,true)==0x29b1,"CCITT reference");
        check(Protocol.hex(Protocol.query(32)).equals("AABBCC200101B05A"),"actual EQ query");
        check(Protocol.hex(Protocol.query(4)).equals("AABBCC0401003191"),"actual state query");
        for(int i=0;i<256;i++){
            final int cmd=i;
            if(!Arrays.asList(1,4,13,15,16,31,32).contains(i))rejects(()->Protocol.query(cmd),"query "+i);
        }
        rejects(()->Protocol.eqPreset(8),"unknown preset");
        rejects(()->Protocol.anc(209),"unconfirmed adaptive ANC");
        rejects(()->Protocol.promptVolume(0),"volume below UI");
        rejects(()->Protocol.promptVolume(16),"volume above UI");
        int[] original={1,5,6,8,1,4,7,8};
        for(int i=0;i<8;i++){
            for(int value:Protocol.GESTURE_OPTIONS[i]){
                int[] g=original.clone();g[i]=value;check(Protocol.gestures(g).length==15,"gesture option");
            }
            final int slot=i;rejects(()->{int[] g=original.clone();g[slot]=10;Protocol.gestures(g);},"undefined gesture");
        }
        byte[] spatialDoubleTap=Protocol.gestures(new int[]{1,11,6,8,1,11,7,8});
        check(Arrays.equals(Arrays.copyOfRange(spatialDoubleTap,3,13),
            new byte[]{10,8,1,11,6,8,1,11,7,8}),"spatial action in both double-tap slots");
        rejects(()->Protocol.gestures(new int[]{11,5,6,8,1,4,7,8}),"spatial action in single-tap slot");
        rejects(()->Protocol.customEq(new int[]{1000},new int[]{1},null),"EQ without device proof");
        rejects(()->Protocol.customEq(new int[]{1000},new int[]{1},new int[]{2000}),"changed frequency slot");
        rejects(()->Protocol.customEq(new int[]{1000},new int[]{7},new int[]{1000}),"gain out of range");
        byte[] eq=Protocol.customEq(new int[]{1000},new int[]{-2},new int[]{1000});
        check((eq[3]&255)==33&&Arrays.equals(Arrays.copyOfRange(eq,5,10),new byte[]{1,3,3,(byte)232,4}),"EQ encode big-endian fc and gain offset");
        rejects(()->Protocol.activateCustomEq(false),"unproven custom mode");
        byte[] version=unhex("DDEEFF01010600030000030026AE");
        byte[] state=unhex("DDEEFF0401163C32FFA00001000001050608010407080100010100009A53");
        byte[] battery=unhex("85868704012828FF");
        List<byte[]> frames=new ArrayList<>();DeviceState model=new DeviceState();
        StreamDecoder decoder=new StreamDecoder(new StreamDecoder.Sink(){
            public void frame(String kind,byte[] bytes){
                frames.add(bytes);
                if(kind.equals("response"))model.response(bytes,1000);
                if(kind.equals("notification"))model.notification(bytes,1000);
            }
            public void discarded(int n){}
        });
        ByteArrayOutputStream stream=new ByteArrayOutputStream();stream.write(new byte[]{9,8,7});stream.write(version);stream.write(state);stream.write(battery);
        for(byte b:stream.toByteArray())decoder.feed(new byte[]{b});
        check(frames.size()==3,"byte-wise split stream");
        check(model.snapshot().get("leftVersion").equals("0.3.0"),"captured firmware");
        check(model.knownFirmware030(),"known WS205 firmware routes EQ diagnosis to RCSP");
        check(model.number("leftBattery",-1)==40&&model.number("rightBattery",-1)==40,"user supplied frame is battery, not EQ");
        check(model.customFrequencies()==null,"battery notice cannot unlock custom EQ");
        check(Arrays.equals(model.gestureValues(),original),"captured gestures");
        check(model.number("dual",-1)==1,"captured dual");
        check(model.number("promptVolume",-1)==1,"present raw volume retained, not invented default");
        DeviceState shortState=new DeviceState();
        shortState.response(response(4,1,Arrays.copyOfRange(state,6,22),false),1001);
        check(shortState.number("promptVolume",-1)==-1,"missing optional volume stays unknown");
        byte[] corrupt=state.clone();corrupt[10]^=1;
        int before=frames.size();decoder.feed(corrupt);decoder.feed(version);
        check(frames.size()==before+1,"bad CRC rejected then recovery");
        byte[] custom=response(32,1,new byte[]{1,3,3,(byte)232,7},true);
        for(byte b:custom)decoder.feed(new byte[]{b});
        check(model.customFrequencies()!=null&&model.customFrequencies()[0]==1000,"split custom EQ TLV");
        Object beforeEqAck=model.snapshot().get("customEq");
        byte[] acceptedEqAck=response(33,1,new byte[]{0},true);
        byte[] rejectedEqAck=response(33,1,new byte[]{1},true);
        before=frames.size();
        decoder.feed(rejectedEqAck);
        check(frames.size()==before+1,"short EQ rejection must not wait for a ninth byte");
        check(!model.response(rejectedEqAck,1002),"EQ acknowledgement result is byte five");
        check(model.response(acceptedEqAck,1003)&&Objects.equals(beforeEqAck,model.snapshot().get("customEq")),"EQ acknowledgement does not update the curve");
        model.clear();check(model.customFrequencies()==null,"capability cleared at disconnect");
        check(!model.knownFirmware030(),"firmware routing cleared at disconnect");
        decoder.feed(response(32,1,new byte[]{1,0},true));
        check(model.customFrequencies()==null,"empty TLV never unlocks writes");
        decoder.feed(unhex("FEDCBAC0C400020204EF"));
        check(model.customFrequencies()==null,"Jieli sync never unlocks EQ");
        check(Protocol.hex(RcspProbe.EQ.request(2)).equals("FEDCBAC007000602FF00001010EF"),"SDK EQ query");
        byte[] capturedEqRejection=unhex("FEDCBA000700020206EF");
        check(RcspProbe.EQ.matches(capturedEqRejection,6)&&RcspProbe.EQ.describe(capturedEqRejection).contains("未知命令")
                &&RcspProbe.EQ.parse(capturedEqRejection).bands.isEmpty(),"observed SPP rejection has no EQ bands");
        check(Protocol.hex(RcspProbe.KEYS.request(3)).equals("FEDCBAC0C1000503FFFFFFFFEF"),"SDK ADV query");
        byte[] rcspEq=unhex("FEDCBA000700060002FF020484EF");
        check(RcspProbe.EQ.matches(rcspEq,2)&&!RcspProbe.EQ.matches(rcspEq,3),"only correlated EQ reply matches");
        check(RcspProbe.EQ.describe(rcspEq).contains("当前模式 4"),"RCSP mode decoded independently");
        byte[] rcspPreset=unhex("FEDCBA000700160002FF120C0103E80000010002000300040005000600EF");
        check(RcspProbe.EQ.matches(rcspPreset,2)&&RcspProbe.EQ.describe(rcspPreset).contains("[1000] Hz"),"RCSP preset table decodes big-endian frequency");
        byte[] rcspCurve=unhex("FEDCBA0007001B0002FF04048401FD120C0103E80000010002000300040005000600EF");
        check(RcspProbe.EQ.matches(rcspCurve,2),"dynamic RCSP fixture has the correct frame size");
        Map<String,Object> band=RcspProbe.EQ.parse(rcspCurve).bands.get(0);
        check(band.get("fc").equals(1000)&&band.get("gain").equals(-3),"active dynamic RCSP curve pairs frequency and signed gain");
        List<byte[]> bleFrames=new ArrayList<>();
        StreamDecoder bleDecoder=new StreamDecoder(new StreamDecoder.Sink(){
            public void frame(String kind,byte[] bytes){if("jieli".equals(kind))bleFrames.add(bytes);}
            public void discarded(int count){}
        });
        bleDecoder.feed(Arrays.copyOfRange(rcspCurve,0,20));
        check(bleFrames.isEmpty(),"partial BLE notification cannot complete EQ query");
        bleDecoder.feed(Arrays.copyOfRange(rcspCurve,20,rcspCurve.length));
        check(bleFrames.size()==1&&RcspProbe.EQ.matches(bleFrames.get(0),2),"split BLE notifications recover correlated EQ reply");
        check(RcspProbe.EQ.parse(rcspPreset).bands.isEmpty(),"preset table alone does not supply the active curve");
        rcspCurve[13]=2;
        check(RcspProbe.EQ.parse(rcspCurve).bands.isEmpty(),"truncated dynamic gain list does not supply a draft");
        byte[] rcspKeys=unhex("FEDCBA00C1000700030402010209EF");
        check(RcspProbe.KEYS.matches(rcspKeys,3)&&RcspProbe.KEYS.describe(rcspKeys).contains("1/2/9"),"RCSP ADV key triple");
        check(!RcspProbe.KEYS.matches(unhex("FEDCBAC0C400020304EF"),3),"sync request cannot complete ADV probe");
        check(RcspProbe.EQ.describe(unhex("FEDCBA000700060002FF050401EF")).contains("长度无效"),"malformed RCSP attribute rejected");
        class End implements MediaHandoff.End {
            String name;List<String> calls;String failure;
            End(String name,List<String> calls,String failure){this.name=name;this.calls=calls;this.failure=failure;}
            void call(String action)throws Exception{calls.add(name+":"+action);if(action.equals(failure))throw new IOException("unconfirmed");}
            public void requireAvailable(boolean target)throws Exception{call(target?"target-ready":"source-ready");}
            public void pauseAndConfirm()throws Exception{call("pause-confirmed");}
            public void playAndConfirm()throws Exception{call("play-confirmed");}
        }
        List<String> calls=new ArrayList<>();
        MediaHandoff.transfer(new End("phone",calls,""),new End("pc",calls,""));
        check(calls.equals(Arrays.asList("phone:source-ready","pc:target-ready","phone:pause-confirmed","pc:play-confirmed")),"pause must be confirmed before remote play");
        calls.clear();
        try{MediaHandoff.transfer(new End("pc",calls,"pause-confirmed"),new End("phone",calls,""));throw new AssertionError("pause failure ignored");}catch(IOException expected){}
        check(!calls.contains("phone:play-confirmed"),"unconfirmed source pause never starts target");
        calls.clear();
        try{MediaHandoff.transfer(new End("phone",calls,""),new End("pc",calls,"target-ready"));throw new AssertionError("target missing ignored");}catch(IOException expected){}
        check(!calls.contains("phone:pause-confirmed"),"missing target leaves source playing");
        System.out.println("Core protocol tests passed: "+assertions+" assertions");
    }
}
