package p094h1;

import B4.z;
import Ba.c;
import Ba.i;
import C4.w;
import android.os.Build;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
import androidx.compose.foundation.text.o;
import com.alibaba.fastjson.asm.Opcodes;
import com.doubaosdk.doubaoagentsdk.AiAgentSdk;
import com.doubaosdk.doubaoagentsdk.callback.IBtDataUploadCallback;
import com.doubaosdk.doubaoagentsdk.callback.OnBtInitStateListener;
import com.jieli.lib.gif.GifError;
import com.startburst.sdk.StartBurstSdk;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import org.apache.commons.codec.digest.MessageDigestAlgorithms;
import p013b.f;
import p013b.k;
import p013b.m;
import p017b4.e;
import p036cc.a56;
import p144l1.a;
import p192p2.d;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class b extends Handler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f30750a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c f30751b;

    public /* synthetic */ b(c cVar, int i3) {
        this.f30750a = i3;
        this.f30751b = cVar;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:44:0x011c  */
    /* JADX WARN: Code duplicated, block: B:47:0x0126  */
    /* JADX WARN: Code duplicated, block: B:64:0x018f  */
    private final void a(Message message) {
        a aVar;
        HashMap map;
        e eVar;
        byte[] bArr;
        byte[] bArr2;
        byte[] bArr3;
        byte[] bArr4;
        c cVar = (c) this.f30751b.f378b;
        super.handleMessage(message);
        int i3 = message.what;
        if (i3 != 101) {
            if (i3 != 102) {
                return;
            }
            a.a().e(79, message.arg1, p078fc.b.r("F10100"));
            return;
        }
        byte[] bArr5 = (byte[]) message.obj;
        if (bArr5.length < 3) {
            aVar = null;
        } else {
            aVar = new a();
            e eVar2 = new e();
            String strP = p078fc.b.p(bArr5[0]);
            p169n2.a.b("BleDataTool", "byte2BleData--firstStr--" + strP);
            eVar2.f13868g = strP.substring(0, 4);
            eVar2.f13864b = Integer.parseInt(strP.substring(6, 7));
            eVar2.c = Integer.parseInt(strP.substring(7, 8));
            byte[] bArr6 = new byte[2];
            System.arraycopy(bArr5, 1, bArr6, 0, 2);
            eVar2.f13865d = p078fc.b.v(bArr6);
            w wVar = new w(3, (byte) 0);
            if (eVar2.c == 1) {
                p169n2.a.b("BleDataTool", "处理分包数据");
                eVar2.f13866e = bArr5[3] & 255;
                int i10 = bArr5[4] & 255;
                eVar2.f13867f = i10;
                if (i10 == 0) {
                    wVar.c = bArr5[5] & 255;
                    wVar.f647d = bArr5[6] & 255;
                }
                if (eVar2.f13864b == 1) {
                    if (bArr5.length < 9) {
                        aVar = null;
                    } else {
                        bArr3 = new byte[bArr5.length - 8];
                        System.arraycopy(bArr5, 6, bArr3, 0, bArr5.length - 8);
                        wVar.f646b = bArr3;
                        bArr2 = wVar.f646b;
                        if (bArr2.length > 0) {
                            wVar.f647d = bArr2[0] & 255;
                        }
                        if (eVar2.f13864b == 1) {
                            byte[] bArr7 = new byte[2];
                            System.arraycopy(bArr5, bArr5.length - 3, bArr7, 0, 2);
                            aVar.c = bArr7;
                        }
                        aVar.f35445a = eVar2;
                        aVar.f35446b = wVar;
                    }
                } else if (bArr5.length < 8) {
                    aVar = null;
                } else {
                    if (i10 == 0) {
                        if (wVar.c == 66) {
                            int length = bArr5.length - 7;
                            bArr4 = new byte[length];
                            System.arraycopy(bArr5, 7, bArr4, 0, length);
                        } else {
                            int length2 = bArr5.length - 6;
                            bArr4 = new byte[length2];
                            System.arraycopy(bArr5, 6, bArr4, 0, length2);
                        }
                        bArr3 = bArr4;
                    } else {
                        int length3 = bArr5.length - 5;
                        byte[] bArr8 = new byte[length3];
                        System.arraycopy(bArr5, 5, bArr8, 0, length3);
                        bArr3 = bArr8;
                    }
                    wVar.f646b = bArr3;
                    bArr2 = wVar.f646b;
                    if (bArr2.length > 0) {
                        wVar.f647d = bArr2[0] & 255;
                    }
                    if (eVar2.f13864b == 1) {
                        byte[] bArr9 = new byte[2];
                        System.arraycopy(bArr5, bArr5.length - 3, bArr9, 0, 2);
                        aVar.c = bArr9;
                    }
                    aVar.f35445a = eVar2;
                    aVar.f35446b = wVar;
                }
            } else {
                p169n2.a.b("BleDataTool", "处理不是分包数据");
                if (bArr5.length < 6) {
                    aVar = null;
                } else {
                    wVar.c = bArr5[3] & 255;
                    if (eVar2.f13864b == 1) {
                        bArr = new byte[bArr5.length - 6];
                        System.arraycopy(bArr5, 4, bArr, 0, bArr5.length - 6);
                    } else {
                        bArr = new byte[bArr5.length - 4];
                        System.arraycopy(bArr5, 4, bArr, 0, bArr5.length - 4);
                    }
                    wVar.f646b = bArr;
                    bArr2 = wVar.f646b;
                    if (bArr2.length > 0) {
                        wVar.f647d = bArr2[0] & 255;
                    }
                    if (eVar2.f13864b == 1) {
                        byte[] bArr10 = new byte[2];
                        System.arraycopy(bArr5, bArr5.length - 3, bArr10, 0, 2);
                        aVar.c = bArr10;
                    }
                    aVar.f35445a = eVar2;
                    aVar.f35446b = wVar;
                }
            }
        }
        if (aVar == null) {
            return;
        }
        if (cVar.f30758h.containsKey(Integer.valueOf(aVar.f35445a.f13865d))) {
            e eVar3 = aVar.f35445a;
            if (eVar3.c == 0) {
                Log.i("BtMsgReceiverHandler", "---没有收到过该消息---马上处理---");
                map = cVar.f30758h;
                eVar = aVar.f35445a;
            } else {
                a aVar2 = (a) cVar.f30758h.get(Integer.valueOf(eVar3.f13865d));
                if (aVar.f35445a.c == 1) {
                    Log.i("BtMsgReceiverHandler", "分包数据 --处理-");
                    map = cVar.f30758h;
                    eVar = aVar.f35445a;
                } else if (p078fc.b.f(aVar2.f35446b.f646b).equals(p078fc.b.f(aVar.f35446b.f646b))) {
                    Log.i("BtMsgReceiverHandler", "---收到过该消息---不做处理---");
                    return;
                } else {
                    map = cVar.f30758h;
                    eVar = aVar.f35445a;
                }
            }
        } else {
            Log.i("BtMsgReceiverHandler", "---没有收到过该消息---马上处理---");
            map = cVar.f30758h;
            eVar = aVar.f35445a;
        }
        map.put(Integer.valueOf(eVar.f13865d), aVar);
        p169n2.a.b("BtMsgReceiverHandler", "distributeBleData--CmdType--" + p078fc.b.f(p078fc.b.q(aVar.f35446b.c, 1)));
        e eVar4 = aVar.f35445a;
        Message message2 = new Message();
        if (eVar4.c == 0) {
            message2.what = aVar.f35446b.c;
            message2.obj = aVar;
            cVar.f30753b.sendMessage(message2);
            return;
        }
        if (Ba.e.k == null) {
            Ba.e.k = new Ba.e();
        }
        Ba.e eVar5 = Ba.e.k;
        eVar5.getClass();
        Message message3 = new Message();
        message3.obj = aVar;
        message3.what = 1001;
        ((d) eVar5.f386g).sendMessage(message3);
    }

    /* JADX WARN: Code duplicated, block: B:71:0x0289 A[Catch: all -> 0x01e6, TryCatch #2 {all -> 0x01e6, blocks: (B:48:0x01d2, B:50:0x01dc, B:51:0x01e3, B:55:0x01e9, B:57:0x0212, B:59:0x0230, B:61:0x023a, B:63:0x0240, B:71:0x0289, B:64:0x0244, B:66:0x024a, B:68:0x024e, B:70:0x0280), top: B:230:0x01d2 }] */
    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        a aVar;
        w wVar;
        e eVar;
        a aVar2;
        byte[] bArr;
        Ba.b bVar;
        switch (this.f30750a) {
            case 0:
                a(message);
                return;
            default:
                super.handleMessage(message);
                e eVar2 = null;
                eVar2 = null;
                w wVar2 = null;
                eVar2 = null;
                try {
                    aVar = (a) message.obj;
                    if (aVar != null) {
                        try {
                            wVar = aVar.f35446b;
                            try {
                                eVar2 = aVar.f35445a;
                                break;
                            } catch (Exception unused) {
                            }
                        } catch (Exception unused2) {
                            wVar = null;
                        }
                        a aVar3 = aVar;
                        eVar = eVar2;
                        wVar2 = wVar;
                        aVar2 = aVar3;
                    } else {
                        aVar2 = aVar;
                        eVar = null;
                    }
                } catch (Exception unused3) {
                    aVar = null;
                    wVar = null;
                }
                int i3 = message.what;
                if (i3 == 72) {
                    p169n2.a.b("BtMsgReceiverHandler", "receiver--data--CMD_AI_ASR");
                    f fVarA = f.a();
                    p013b.e eVar3 = fVarA.f13741b;
                    if (eVar3 != null) {
                        Message messageObtainMessage = eVar3.obtainMessage(aVar2.f35446b.f647d);
                        messageObtainMessage.obj = aVar2;
                        fVarA.f13741b.sendMessage(messageObtainMessage);
                        return;
                    }
                    return;
                }
                if (i3 == 74) {
                    p169n2.a.b("BtMsgReceiverHandler", "receiver--data--CMD_VOICE_CHAT");
                    m mVarA = m.a();
                    k kVar = mVarA.f13770b;
                    if (kVar != null) {
                        Message messageObtainMessage2 = kVar.obtainMessage(aVar2.f35446b.f647d);
                        messageObtainMessage2.obj = aVar2;
                        mVarA.f13770b.sendMessage(messageObtainMessage2);
                        return;
                    }
                    return;
                }
                if (i3 == 127) {
                    p169n2.a.b("BtMsgReceiverHandler", "receiver--data--CMD_CUSTOM_DATA");
                    byte[] bArr2 = wVar2.f646b;
                    int i10 = wVar2.f647d;
                    if (i10 == 0) {
                        byte b10 = bArr2[1];
                        if (b10 != 5) {
                            if (b10 == 6) {
                                byte b11 = bArr2[2];
                                if (b11 == 1 && bArr2[3] == 1) {
                                    Ba.a.g().f();
                                    return;
                                }
                                if (b11 == 1) {
                                    Ba.a aVarG = Ba.a.g();
                                    ((LinkedHashMap) aVarG.f374i).clear();
                                    ((LinkedHashMap) aVarG.k).clear();
                                    aVarG.f368b = -1;
                                }
                                if (bArr2[3] == 1) {
                                    Ba.a aVarG2 = Ba.a.g();
                                    ((HashMap) aVarG2.f372g).clear();
                                    ((LinkedHashMap) aVarG2.j).clear();
                                    aVarG2.f367a = -1;
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        Ba.a aVarG3 = Ba.a.g();
                        aVarG3.getClass();
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        if (aVarG3.f367a != -1) {
                            ((LinkedHashMap) aVarG3.j).put("0-" + aVarG3.f367a, Long.valueOf(jCurrentTimeMillis - aVarG3.f369d));
                        }
                        aVarG3.f369d = jCurrentTimeMillis;
                        aVarG3.f367a++;
                        p058e3.a.c(new StringBuilder("next---"), aVarG3.f367a, "StripWidthTestManage");
                        if (((HashMap) aVarG3.f372g).containsKey(Integer.valueOf(aVarG3.f367a))) {
                            p169n2.a.e("StripWidthTestManage", "send--page--" + (aVarG3.f367a + 1) + "/" + ((HashMap) aVarG3.f372g).keySet().size());
                            a.a().l(127, (byte[]) ((HashMap) aVarG3.f372g).get(Integer.valueOf(aVarG3.f367a)));
                            new Thread(new z(aVarG3, 2)).start();
                            return;
                        }
                        return;
                    }
                    if (i10 == 1) {
                        Ba.a aVarG4 = Ba.a.g();
                        int i11 = eVar.f13865d;
                        byte[] bArr3 = wVar2.f646b;
                        p169n2.a.e("StripWidthTestManage", "--reciverNum--" + (aVarG4.f368b + 1) + "/0");
                        int length = bArr3.length - 3;
                        byte[] bArr4 = new byte[length];
                        byte[] bArr5 = new byte[2];
                        System.arraycopy(bArr3, 1, bArr5, 0, 2);
                        System.arraycopy(bArr3, 3, bArr4, 0, length);
                        String strM = p000a.b.m(bArr4);
                        LinkedHashMap linkedHashMap = (LinkedHashMap) aVarG4.f374i;
                        linkedHashMap.put(Integer.valueOf(i11), p078fc.b.f(bArr5) + "-" + strM);
                        long jCurrentTimeMillis2 = System.currentTimeMillis() - aVarG4.f371f;
                        String strP = o.p(new StringBuilder(), aVarG4.f368b, "");
                        LinkedHashMap linkedHashMap2 = (LinkedHashMap) aVarG4.k;
                        linkedHashMap2.put(strP, Long.valueOf(jCurrentTimeMillis2));
                        if (aVarG4.f368b + 1 >= 0) {
                            p169n2.a.e("StripWidthTestManage", "------带宽测试上行结束------");
                            p169n2.a.e("StripWidthTestManage", "带宽测试配置：null");
                            p169n2.a.e("StripWidthTestManage", "设备缓冲区：" + aVarG4.c);
                            p169n2.a.e("StripWidthTestManage", "MTU：" + a.a().k());
                            p169n2.a.e("StripWidthTestManage", "------上行数据CRC统计------");
                            LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                            linkedHashMap3.putAll(linkedHashMap);
                            for (Integer num : new ArrayList(linkedHashMap3.keySet())) {
                                p169n2.a.e("StripWidthTestManage", "msgId: " + num.intValue() + " CRC: " + ((String) linkedHashMap3.get(num)));
                            }
                            p169n2.a.e("StripWidthTestManage", "------上行数据时间统计------");
                            LinkedHashMap linkedHashMap4 = new LinkedHashMap();
                            linkedHashMap4.putAll(linkedHashMap2);
                            for (String str : new ArrayList(linkedHashMap4.keySet())) {
                                p169n2.a.e("StripWidthTestManage", "第 " + str + " 组数据,接收时间：" + ((Long) linkedHashMap4.get(str)).longValue() + " ms");
                            }
                            p169n2.a.b("StripWidthTestManage", "downing---false");
                            aVarG4.f();
                            return;
                        }
                        return;
                    }
                    return;
                }
                if (i3 == 240) {
                    p169n2.a.b("BtMsgReceiverHandler", "receiver--data--CMD_ERROR_CODE---" + p078fc.b.f(wVar2.f646b));
                    f.a().f((wVar2.f646b[1] & 255) + (-1000));
                    Ba.a.g().f();
                    return;
                }
                switch (i3) {
                    case 64:
                        p169n2.a.a("receiver--data--CMD_ATTRIBUTE_CONFIG");
                        return;
                    case 65:
                        p169n2.a.b("BtMsgReceiverHandler", "receiver--data--CMD_FGS_FND_GTD--" + ((c) this.f30751b.f378b).f30752a);
                        p169n2.a.b("BtMsgReceiverHandler", "receiver--data--CMD_FGS_FND_GTD--" + p078fc.b.f(wVar2.f646b));
                        IBtDataUploadCallback iBtDataUploadCallback = ((c) this.f30751b.f378b).f30752a;
                        if (iBtDataUploadCallback != null) {
                            iBtDataUploadCallback.onDataUpload(wVar2.f646b);
                            return;
                        }
                        return;
                    case 66:
                        p169n2.a.b("BtMsgReceiverHandler", "receiver--data--CMD_FILE");
                        f.a().d(((c) this.f30751b.f378b).c, aVar2);
                        return;
                    case 67:
                        p169n2.a.b("BtMsgReceiverHandler", "receiver--data--CMD_HTTP");
                        i iVarF = p000a.b.f(wVar2.f646b);
                        iVarF.f397g = eVar.f13865d;
                        p169n2.a.e("BtMsgReceiverHandler", "receiver--data--requestBean--" + iVarF.toString());
                        Ba.e.a().d(iVarF);
                        return;
                    case 68:
                        p169n2.a.b("BtMsgReceiverHandler", "receiver--data--CMD_SOCKET");
                        return;
                    case 69:
                        p169n2.a.b("BtMsgReceiverHandler", "receiver--data--CMD_PHYSICAL_MODEL");
                        return;
                    case 70:
                        p169n2.a.b("BtMsgReceiverHandler", "receiver--data--CMD_LOCATION_DATA--" + p078fc.b.f(wVar2.f646b));
                        return;
                    default:
                        int i12 = 20;
                        switch (i3) {
                            case Opcodes.IASTORE /* 79 */:
                                p058e3.a.c(new StringBuilder("receiver--data--CMD_APP_INTERACTING--dataLenth"), wVar2.f646b.length, "BtMsgReceiverHandler");
                                int i13 = wVar2.f647d;
                                if (i13 == 0) {
                                    byte[] bArr6 = wVar2.f646b;
                                    if (bArr6.length >= 27) {
                                        c cVar = (c) this.f30751b.f378b;
                                        p144l1.b bVar2 = new p144l1.b();
                                        StringBuffer stringBuffer = new StringBuffer(p078fc.b.p(bArr6[1]));
                                        bVar2.f35447a = stringBuffer.substring(4, 8);
                                        bVar2.f35448b = stringBuffer.substring(0, 4);
                                        StringBuffer stringBufferReverse = new StringBuffer(p078fc.b.p(bArr6[2])).reverse();
                                        bVar2.f35450e = stringBufferReverse.substring(0, 2);
                                        bVar2.f35451f = Integer.parseInt(stringBufferReverse.substring(2, 3)) == 1;
                                        bVar2.f35452g = Integer.parseInt(stringBufferReverse.substring(4, 5));
                                        bVar2.f35453h = Integer.parseInt(stringBufferReverse.substring(5, 6));
                                        bVar2.f35454i = Integer.parseInt(stringBufferReverse.substring(6, 7));
                                        byte[] bArr7 = new byte[11];
                                        System.arraycopy(bArr6, 3, bArr7, 0, 11);
                                        bVar2.c = p078fc.b.s(bArr7);
                                        byte[] bArr8 = new byte[6];
                                        System.arraycopy(bArr6, 14, bArr8, 0, 6);
                                        for (int i14 = 0; i14 < 6; i14++) {
                                            String.format("%02X:", Byte.valueOf(bArr8[i14]));
                                        }
                                        p078fc.b.s(bArr8);
                                        bVar2.f35449d = p078fc.b.f(bArr8);
                                        byte[] bArr9 = new byte[2];
                                        System.arraycopy(bArr6, 20, bArr9, 0, 2);
                                        bVar2.j = p078fc.b.v(bArr9);
                                        byte[] bArr10 = new byte[2];
                                        System.arraycopy(bArr6, 22, bArr10, 0, 2);
                                        bVar2.k = p078fc.b.v(bArr10);
                                        byte[] bArr11 = new byte[3];
                                        System.arraycopy(bArr6, 24, bArr11, 0, 3);
                                        bVar2.f35455l = p078fc.b.v(bArr11);
                                        cVar.c = bVar2;
                                        c cVar2 = (c) this.f30751b.f378b;
                                        cVar2.c.f35456m = cVar2.f30755e;
                                        p169n2.a.b("BtMsgReceiverHandler", "bleDeviceInfo---" + ((c) this.f30751b.f378b).c.toString());
                                        if (a.a().k() > ((c) this.f30751b.f378b).c.j) {
                                            a aVarA = a.a();
                                            int i15 = ((c) this.f30751b.f378b).c.j;
                                            aVarA.getClass();
                                            p169n2.a.b("BleMsgManager", "BleMsgManager setMsgMtu---" + i15);
                                            if (i15 > 515) {
                                                i15 = 515;
                                            }
                                            aVarA.j = i15;
                                            f.a().j = aVarA.j;
                                        }
                                        a aVarA2 = a.a();
                                        OnBtInitStateListener onBtInitStateListener = aVarA2.f30737b;
                                        if (onBtInitStateListener != null) {
                                            onBtInitStateListener.onSuccess();
                                        }
                                        p169n2.a.b("BleMsgManager", "---init success---");
                                        aVarA2.f30748p = true;
                                        aVarA2.f30744l.removeMessages(GifError.ERR_WRONG_RECORD);
                                        aVarA2.c = 0;
                                        return;
                                    }
                                }
                                if (i13 == 1) {
                                    p169n2.a.b("BtMsgReceiverHandler", "receiver--data--请求连接LP");
                                    byte[] bArr12 = wVar2.f646b;
                                    if (bArr12.length > 2) {
                                        int i16 = bArr12[2] & 255;
                                        byte[] bArr13 = new byte[i16];
                                        F0.a.c(i16, "receiver--data--pk--", "BtMsgReceiverHandler");
                                        System.arraycopy(bArr12, 3, bArr13, 0, i16);
                                        String strS = p078fc.b.s(bArr13);
                                        int i17 = bArr12[i16 + 3] & 255;
                                        F0.a.c(i17, "receiver--data--dnLenth--", "BtMsgReceiverHandler");
                                        byte[] bArr14 = new byte[i17];
                                        System.arraycopy(bArr12, i16 + 4, bArr14, 0, i17);
                                        String strS2 = p078fc.b.s(bArr14);
                                        p169n2.a.b("BtMsgReceiverHandler", "receiver--data--pk dn--" + strS + "--" + strS2);
                                        String strV0 = A3.a.u0().v0(strS + "###" + strS2);
                                        if (!TextUtils.isEmpty(strV0)) {
                                            try {
                                                MessageDigest messageDigest = MessageDigest.getInstance(MessageDigestAlgorithms.MD5);
                                                messageDigest.update(strS.getBytes());
                                                byte[] bArrDigest = messageDigest.digest();
                                                byte[] bArrR = p078fc.b.r(strV0);
                                                SecretKeySpec secretKeySpec = new SecretKeySpec(bArrDigest, "AES");
                                                Cipher cipher = Cipher.getInstance("AES/CBC/PKCS5Padding");
                                                cipher.init(2, secretKeySpec, new IvParameterSpec(bArrDigest));
                                                String strS3 = p078fc.b.s(cipher.doFinal(bArrR));
                                                a56 a56Var = (a56) Tb.b.b(a56.class, strS3);
                                                p169n2.a.b("BtMsgReceiverHandler", "cacheData--".concat(strS3));
                                                if (!TextUtils.isEmpty(a56Var.b89) && a56Var.f14195ee > System.currentTimeMillis() - 18000000) {
                                                    Oe.b.a(StartBurstSdk.getInstance().getContext()).b(strS, strS2, a56Var.f14193cc, a56Var.f14195ee, a56Var.a56, a56Var.b89, a56Var.f14194dd);
                                                    return;
                                                }
                                            } catch (Exception e10) {
                                                e10.printStackTrace();
                                                p169n2.a.b("BtMsgReceiverHandler", "updateToken--" + e10.getMessage());
                                            }
                                        }
                                    }
                                    AiAgentSdk.getInstance().getAgent().checkFgsState(new d(20));
                                    return;
                                }
                                if (i13 == 2) {
                                    p169n2.a.b("BtMsgReceiverHandler", "receiver--data--设备同步时间");
                                    long jCurrentTimeMillis3 = System.currentTimeMillis();
                                    byte[] bArr15 = {(byte) ((jCurrentTimeMillis3 >> 56) & 255), (byte) ((jCurrentTimeMillis3 >> 48) & 255), (byte) ((jCurrentTimeMillis3 >> 40) & 255), (byte) ((jCurrentTimeMillis3 >> 32) & 255), (byte) ((jCurrentTimeMillis3 >> 24) & 255), (byte) ((jCurrentTimeMillis3 >> 16) & 255), (byte) ((jCurrentTimeMillis3 >> 8) & 255), (byte) (jCurrentTimeMillis3 & 255)};
                                    a aVarA3 = a.a();
                                    int i18 = wVar2.f647d;
                                    aVarA3.getClass();
                                    p169n2.a.b("BleMsgManager", "sendRequestMsgNoEncryption--with datatype---cmdType-222--" + p078fc.b.f(p078fc.b.h(79, 1)) + "--msg--8");
                                    StringBuffer stringBuffer2 = new StringBuffer();
                                    stringBuffer2.append(p078fc.b.f(p078fc.b.q(i18, 1)));
                                    stringBuffer2.append(p078fc.b.f(bArr15));
                                    aVarA3.h(79, p078fc.b.r(stringBuffer2.toString()));
                                    return;
                                }
                                if (i13 == 16 || i13 == 17 || i13 == 18 || i13 == 19 || i13 != 240) {
                                    return;
                                }
                                byte[] bArr16 = wVar2.f646b;
                                byte b12 = bArr16[1];
                                if (b12 == 0) {
                                    c cVar3 = (c) this.f30751b.f378b;
                                    cVar3.f30754d = true;
                                    c.b(cVar3, bArr16);
                                    StringBuffer stringBuffer3 = new StringBuffer("F200");
                                    int i19 = Build.VERSION.SDK_INT;
                                    p078fc.b.f(p078fc.b.h(i19, 2));
                                    String str2 = Build.PRODUCT + "-" + Build.MODEL + "-" + Build.BRAND + "-" + Build.MANUFACTURER;
                                    com.ugreen.unisdk.h6magic.custom.ota.a.c("info---", str2, "BtMsgReceiverHandler");
                                    stringBuffer3.append(((c) this.f30751b.f378b).f30756f.containsKey(str2) ? (String) ((c) this.f30751b.f378b).f30756f.get(str2) : i19 <= 29 ? "0000" : "0100");
                                    stringBuffer3.append("0100");
                                    a.a().e(79, eVar.f13865d, p078fc.b.r(stringBuffer3.toString()));
                                    ((c) this.f30751b.f378b).f30759i.removeMessages(102);
                                    a aVarA4 = a.a();
                                    aVarA4.f30744l.removeMessages(GifError.ERR_D_NOT_ENOUGH_MEM);
                                    aVarA4.f30744l.removeMessages(GifError.ERR_WRONG_RECORD);
                                    aVarA4.f30744l.sendEmptyMessage(GifError.ERR_WRONG_RECORD);
                                    return;
                                }
                                if (b12 != 2 && b12 != 1) {
                                    if (b12 == 3 || b12 == 4) {
                                        c.b((c) this.f30751b.f378b, bArr16);
                                        ((c) this.f30751b.f378b).f30759i.removeMessages(102);
                                        return;
                                    }
                                    return;
                                }
                                c.b((c) this.f30751b.f378b, bArr16);
                                if (bArr16[1] == 2) {
                                    Message message2 = new Message();
                                    message2.what = 102;
                                    message2.arg1 = eVar.f13865d;
                                    ((c) this.f30751b.f378b).f30759i.sendMessageDelayed(message2, 1200L);
                                    return;
                                }
                                StringBuffer stringBuffer4 = new StringBuffer("F200");
                                String str3 = Build.PRODUCT + "-" + Build.MODEL + "-" + Build.BRAND + "-" + Build.MANUFACTURER;
                                com.ugreen.unisdk.h6magic.custom.ota.a.c("222--info---", str3, "BtMsgReceiverHandler");
                                stringBuffer4.append(((c) this.f30751b.f378b).f30756f.containsKey(str3) ? (String) ((c) this.f30751b.f378b).f30756f.get(str3) : Build.VERSION.SDK_INT <= 29 ? "0000" : "0100");
                                stringBuffer4.append("0100");
                                a.a().e(79, eVar.f13865d, p078fc.b.r(stringBuffer4.toString()));
                                return;
                            case 80:
                                p169n2.a.b("BtMsgReceiverHandler", "receiver--data--CMD_REQ_TEMPORARY_KEY");
                                return;
                            case 81:
                                p169n2.a.b("BtMsgReceiverHandler", "receiver--data--CMD_ACK_TEMPORARY_KEY");
                                return;
                            case 82:
                                p169n2.a.b("BtMsgReceiverHandler", "receiver--data--CMD_REQ_TRIPLET_INFO");
                                AiAgentSdk.getInstance().getAgent().checkFgsState(new p206q2.a(i12));
                                return;
                            case 83:
                                p169n2.a.b("BtMsgReceiverHandler", "receiver--data--CMD_ACK_TRIPLET_INFO");
                                return;
                            case 84:
                                p169n2.a.b("BtMsgReceiverHandler", "receiver--data--CMD_SURE_TRIPLET_INFO");
                                return;
                            case 85:
                                p169n2.a.b("BtMsgReceiverHandler", "receiver--data--CMD_REQ_DEVICE_KEY");
                                return;
                            case 86:
                                p169n2.a.b("BtMsgReceiverHandler", "receiver--data--CMD_ACK_DEVICE_KEY");
                                return;
                            case 87:
                                p169n2.a.b("BtMsgReceiverHandler", "receiver--data--CMD_BIND_STATE");
                                return;
                            case 88:
                                p169n2.a.b("BtMsgReceiverHandler", "receiver--data--CMD_REQ_SESSION_KEY");
                                return;
                            case Opcodes.DUP /* 89 */:
                                p169n2.a.b("BtMsgReceiverHandler", "receiver--data--CMD_ACK_SESSION_KEY");
                                byte[] bArr17 = new byte[16];
                                if (wVar2 == null || (bArr = wVar2.f646b) == null || bArr.length <= 15) {
                                    return;
                                }
                                System.arraycopy(bArr, 0, bArr17, 0, 16);
                                return;
                            default:
                                switch (i3) {
                                    case 253:
                                        p058e3.a.c(new StringBuilder("receiver--data--CMD_CURRENT_CONTROL--"), wVar2.f647d, "BtMsgReceiverHandler");
                                        return;
                                    case 254:
                                        p169n2.a.b("BtMsgReceiverHandler", "receiver--data--CMD_HEART");
                                        return;
                                    case 255:
                                        byte[] bArr18 = wVar2.f646b;
                                        p169n2.a.b("BtMsgReceiverHandler", "CMD_ACK_SPLIT_DATA--id--" + eVar.f13865d + "---" + p078fc.b.f(bArr18));
                                        p144l1.c cVar4 = new p144l1.c();
                                        cVar4.f35460d = bArr18[0] & 255;
                                        String strP2 = p078fc.b.p(bArr18[2]);
                                        String strP3 = p078fc.b.p(bArr18[1]);
                                        StringBuffer stringBuffer5 = new StringBuffer(strP2);
                                        stringBuffer5.append(strP3);
                                        String strSubstring = stringBuffer5.substring(0, 2);
                                        String strSubstring2 = stringBuffer5.substring(2, stringBuffer5.length());
                                        p169n2.a.b("BleDataTool", "ackGroupByte--" + strSubstring);
                                        p169n2.a.b("BleDataTool", "ackSeqByte--" + strSubstring2);
                                        cVar4.f35458a = strSubstring;
                                        cVar4.f35459b = strSubstring2;
                                        if (!strSubstring.equals("11")) {
                                            int length2 = bArr18.length - 3;
                                            byte[] bArr19 = new byte[length2];
                                            System.arraycopy(bArr18, 3, bArr19, 0, bArr18.length - 3);
                                            ArrayList arrayList = new ArrayList();
                                            for (int i20 = 0; i20 < length2; i20++) {
                                                arrayList.add(new StringBuffer(p078fc.b.p(bArr19[i20])).reverse().toString());
                                            }
                                            cVar4.c = arrayList;
                                            p169n2.a.b("BleDataTool", "dataAck--" + cVar4.toString());
                                        }
                                        if (!cVar4.f35458a.equals("11")) {
                                            ArrayList arrayList2 = cVar4.c;
                                            if (arrayList2 == null || arrayList2.size() <= 0) {
                                                return;
                                            }
                                            if (cVar4.f35460d == 66) {
                                                f fVarA2 = f.a();
                                                int i21 = eVar.f13865d;
                                                p169n2.a.b("FileManage", "resendFile----" + fVarA2.f30766b + "fileTransfering---" + fVarA2.f30771h);
                                                Message message3 = new Message();
                                                message3.obj = cVar4;
                                                message3.arg1 = i21;
                                                message3.what = GifError.ERR_D_NOT_ENOUGH_MEM;
                                                fVarA2.k.sendMessage(message3);
                                                return;
                                            }
                                            p169n2.a.b("BtMsgReceiverHandler", "CMD_ACK_SPLIT_DATA---需要处理非文件分包ack");
                                            a aVarA5 = a.a();
                                            int i22 = eVar.f13865d;
                                            aVarA5.getClass();
                                            p169n2.a.b("BleMsgManager", "resendMsg----" + arrayList2.toString() + "--isSplitSend--" + aVarA5.f30743i + "--msgId--" + i22);
                                            Message message4 = new Message();
                                            message4.obj = cVar4;
                                            message4.arg1 = i22;
                                            message4.what = GifError.ERR_D_DATA_TOO_BIG;
                                            aVarA5.f30744l.sendMessage(message4);
                                            return;
                                        }
                                        p169n2.a.b("BtMsgReceiverHandler", "CMD_ACK_SPLIT_DATA---处理ack回复");
                                        if (B9.b.f359h == null) {
                                            B9.b.f359h = new B9.b();
                                        }
                                        B9.b bVar3 = B9.b.f359h;
                                        int i23 = eVar.f13865d;
                                        synchronized (bVar3.f363e) {
                                            try {
                                                if (((ArrayList) bVar3.f362d).size() == 0) {
                                                    p169n2.a.b("AckQueue", "ackList size 0");
                                                } else {
                                                    p169n2.a.b("AckQueue", "removeAck--111--" + i23);
                                                    String str4 = (String) ((ArrayList) bVar3.f362d).get(0);
                                                    Integer num2 = (Integer) ((HashMap) bVar3.c).get(str4);
                                                    if (num2 == null) {
                                                        p169n2.a.b("AckQueue", "removeAck drop stale ack--" + str4);
                                                        ((ArrayList) bVar3.f362d).remove(0);
                                                        bVar3.f360a = 0;
                                                        if (!bVar3.f361b || ((ArrayList) bVar3.f362d).size() <= 0 || (bVar = (Ba.b) bVar3.f364f) == null) {
                                                            bVar3.f361b = false;
                                                        } else {
                                                            bVar.sendEmptyMessage(101);
                                                        }
                                                    } else if (num2.intValue() == i23 && bVar3.f361b) {
                                                        p169n2.a.b("AckQueue", "removeAck--222--" + i23);
                                                        ((Ba.b) bVar3.f364f).removeMessages(101);
                                                        ((ArrayList) bVar3.f362d).remove(0);
                                                        ((HashMap) bVar3.c).remove(str4);
                                                        bVar3.f360a = 0;
                                                        if (((ArrayList) bVar3.f362d).size() > 0) {
                                                            ((Ba.b) bVar3.f364f).sendEmptyMessage(101);
                                                        } else {
                                                            bVar3.f361b = false;
                                                        }
                                                    }
                                                }
                                            } catch (Throwable th) {
                                                throw th;
                                            }
                                            break;
                                        }
                                        return;
                                    default:
                                        return;
                                }
                        }
                }
        }
    }
}
