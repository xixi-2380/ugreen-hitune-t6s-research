package Oe;

import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.util.Log;
import com.doubaosdk.doubaoagentsdk.api.IAliAgent;
import com.doubaosdk.doubaoagentsdk.api.IAliBt;
import com.doubaosdk.doubaoagentsdk.api.IGTDDataHandler;
import com.doubaosdk.doubaoagentsdk.callback.IBtDataUploadCallback;
import com.doubaosdk.doubaoagentsdk.callback.IConnectCallback;
import com.doubaosdk.doubaoagentsdk.callback.IFgsStateCheckCallback;
import com.doubaosdk.doubaoagentsdk.callback.IHandlerCallback;
import com.doubaosdk.doubaoagentsdk.callback.IID2DispatchCallback;
import com.doubaosdk.doubaoagentsdk.callback.ITransCodeDispatchCallback;
import com.doubaosdk.doubaoagentsdk.domain.ID2Data;
import com.doubaosdk.doubaoagentsdk.domain.SendData;
import com.doubaosdk.doubaoagentsdk.domain.Sid;
import com.google.gson.Gson;
import com.realsil.sdk.bbpro.params.Mmi;
import com.startburst.sdk.req.StartBurstConfig;
import com.ugreen.unisdk.h6magic.jl.operate.c;
import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import org.apache.commons.text.g;
import org.json.JSONException;
import org.json.JSONStringer;
import p013b.f;
import p013b.m;
import p192p2.d;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class a implements IAliAgent, IID2DispatchCallback, IBtDataUploadCallback, ITransCodeDispatchCallback, IHandlerCallback, IConnectCallback {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static String f3940g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static String f3941h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f3942a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public IAliBt f3943b;
    public final c c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public IFgsStateCheckCallback f3944d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public IConnectCallback f3945e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f3946f = false;

    public a(Context context) {
        p169n2.a.b("StbAgentImpl", "---init--");
        b bVarA = b.a(context);
        this.f3942a = bVarA;
        this.c = new c(context);
        if (bVarA != null) {
            bVarA.addId2DispatchCallback(this);
            bVarA.addTransDispatchCallback(this);
            bVarA.addLpConnectStateCallback(this);
        }
        IAliBt iAliBt = this.f3943b;
        if (iAliBt != null) {
            iAliBt.setBtDataUploadCallback(this);
        }
        HandlerThread handlerThread = new HandlerThread("aliAgent");
        handlerThread.start();
        new Handler(handlerThread.getLooper());
    }

    @Override // com.doubaosdk.doubaoagentsdk.api.IAliAgent
    public final void checkFgsState(IFgsStateCheckCallback iFgsStateCheckCallback) {
        this.f3944d = iFgsStateCheckCallback;
        try {
            byte[] bArrA = Tb.a.a(Sid.FGS, new JSONStringer().object().key("msg_type").value("FGS_MSG_TYPE_START_FGS_REQ").key("sidver").value(1L).endObject().toString());
            p169n2.a.b("StbAgentImpl", "checkFgsState mAliBt ==> " + this.f3943b);
            IAliBt iAliBt = this.f3943b;
            if (iAliBt != null) {
                iAliBt.sendData(bArrA, new G1.b(this, 7));
            }
        } catch (JSONException e10) {
            e10.printStackTrace();
        }
    }

    @Override // com.doubaosdk.doubaoagentsdk.api.IAliAgent
    public final void connectLp() {
        byte[] bArr = new byte[16];
        bArr[0] = 1;
        bArr[1] = 13;
        bArr[2] = 0;
        bArr[3] = 49;
        bArr[4] = Mmi.AU_MMI_AV_PLAY_PAUSE;
        bArr[5] = Mmi.AU_MMI_AV_STOP;
        bArr[6] = Mmi.AU_MMAU_MMI_AV_FWD;
        bArr[7] = Mmi.AU_MMI_AV_BWD;
        bArr[8] = Mmi.AU_MMI_AV_FASTFORWARD;
        bArr[9] = Mmi.AU_MMI_AV_REWIND;
        bArr[10] = Mmi.AU_MMI_AV_EQ_MODE_UP;
        bArr[11] = Mmi.AU_MMI_AV_EQ_MODE_DOWN;
        bArr[12] = 48;
        bArr[13] = 49;
        bArr[14] = Mmi.AU_MMI_AV_PLAY_PAUSE;
        bArr[15] = Mmi.AU_MMI_AV_STOP;
        String strValueOf = String.valueOf(System.currentTimeMillis());
        f3940g = strValueOf;
        byte[] bytes = strValueOf.getBytes(StandardCharsets.UTF_8);
        for (int i3 = 0; i3 < 13; i3++) {
            bArr[i3 + 3] = bytes[i3];
        }
        byte[] bArrA = Tb.a.a(Sid.FND, A6.a.a(bArr));
        p169n2.a.b("StbAgentImpl", "connectLp ==> " + this.f3943b);
        IAliBt iAliBt = this.f3943b;
        if (iAliBt != null) {
            iAliBt.sendData(bArrA, new p192p2.c());
        }
    }

    @Override // com.doubaosdk.doubaoagentsdk.api.IAliAgent
    public final boolean connectState() {
        return this.f3946f;
    }

    @Override // com.doubaosdk.doubaoagentsdk.api.IAliAgent
    public final void customBtImpl(IAliBt iAliBt) {
        this.f3943b = iAliBt;
        p169n2.a.b("StbAgentImpl", "customBtImpl aliBt ====> " + iAliBt);
        if (this.f3943b != null) {
            p169n2.a.b("StbAgentImpl", "dev er custom customBtImpl setBtDataUploadCallback");
            this.f3943b.setBtDataUploadCallback(this);
        }
    }

    @Override // com.doubaosdk.doubaoagentsdk.api.IAliAgent
    public final void customGTDDataHandler(IGTDDataHandler iGTDDataHandler) {
        this.c.f29911d = iGTDDataHandler;
    }

    @Override // com.doubaosdk.doubaoagentsdk.api.IAliAgent
    public final void disconnectLp() {
        this.f3942a.disconnect();
    }

    @Override // com.doubaosdk.doubaoagentsdk.api.IAliAgent
    public final void getSignByTokenFromDevice(String str, String str2, String str3) {
        f3941h = str2;
        Charset charset = StandardCharsets.UTF_8;
        byte[] bytes = str.getBytes(charset);
        byte[] bytes2 = str2.getBytes(charset);
        byte[] bytes3 = str3.getBytes(charset);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        DataOutputStream dataOutputStream = new DataOutputStream(byteArrayOutputStream);
        try {
            int length = bytes3.length + 45;
            dataOutputStream.writeByte(1);
            dataOutputStream.write((byte) (length & 255));
            dataOutputStream.write((byte) (length >> 8));
            dataOutputStream.write(bytes);
            dataOutputStream.write(bytes2);
            dataOutputStream.write(bytes3);
            byte[] bArrA = Tb.a.a(Sid.TKN, A6.a.a(byteArrayOutputStream.toByteArray()));
            p169n2.a.b("StbAgentImpl", "connectLp ==> " + this.f3943b);
            IAliBt iAliBt = this.f3943b;
            if (iAliBt != null) {
                iAliBt.sendData(bArrA, new p206q2.a(4));
            }
        } catch (Exception e10) {
            throw new RuntimeException("数据组装失败", e10);
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x008e  */
    @Override // com.doubaosdk.doubaoagentsdk.callback.IBtDataUploadCallback
    public final void onDataUpload(byte[] bArr) {
        byte b10;
        p169n2.a.b("StbAgentImpl", "onDataUpload:");
        IAliBt iAliBt = this.f3943b;
        c cVar = this.c;
        cVar.getClass();
        String str = new String(bArr, StandardCharsets.UTF_8);
        p169n2.a.b("DefaultDataHandler", "从设备端接收的数据:".concat(str));
        try {
            SendData sendData = (SendData) ((Gson) cVar.f29910b).fromJson(str, SendData.class);
            p169n2.a.b("DefaultDataHandler", "sendData ==> " + sendData.toString());
            String sid = sendData.getSid();
            p169n2.a.b("DefaultDataHandler", "sid ==> " + sid);
            int iHashCode = sid.hashCode();
            if (iHashCode != 69554) {
                if (iHashCode != 69756) {
                    if (iHashCode == 83127 && sid.equals(Sid.TKN)) {
                        b10 = 2;
                    } else {
                        b10 = -1;
                    }
                } else if (sid.equals(Sid.FND)) {
                    b10 = 1;
                } else {
                    b10 = -1;
                }
            } else if (sid.equals(Sid.FGS)) {
                b10 = 0;
            } else {
                b10 = -1;
            }
            b bVar = this.f3942a;
            if (b10 == 0) {
                cVar.c(sendData, bVar, iAliBt, this);
                return;
            }
            if (b10 == 1) {
                c.b(sendData, bVar);
            } else if (b10 != 2) {
                Log.d("DefaultDataHandler", "无法识别的sid：".concat(sid));
            } else {
                c.m(sendData, bVar);
            }
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    @Override // com.doubaosdk.doubaoagentsdk.callback.IHandlerCallback
    public final void onFgsCheckFailed(String str, int i3) {
        IFgsStateCheckCallback iFgsStateCheckCallback = this.f3944d;
        if (iFgsStateCheckCallback != null) {
            iFgsStateCheckCallback.onFgsCheckError(str, i3);
        }
    }

    @Override // com.doubaosdk.doubaoagentsdk.callback.IHandlerCallback
    public final void onFgsCheckSuccess() {
        IFgsStateCheckCallback iFgsStateCheckCallback = this.f3944d;
        if (iFgsStateCheckCallback != null) {
            iFgsStateCheckCallback.onFgsCheckSuccess();
        }
    }

    @Override // com.doubaosdk.doubaoagentsdk.callback.IID2DispatchCallback
    public final void onID2Dispatch(String str, String str2, long j) {
        c cVar;
        byte[] bytes;
        p169n2.a.b("StbAgentImpl", "onID2Dispatch ==> topicFragment:" + str);
        p169n2.a.b("StbAgentImpl", "onID2Dispatch ==> data:" + str2);
        p169n2.a.b("StbAgentImpl", "onID2Dispatch ==> msgId:" + j);
        if (this.f3943b == null || (cVar = this.c) == null) {
            return;
        }
        Gson gson = (Gson) cVar.f29910b;
        IGTDDataHandler iGTDDataHandler = (IGTDDataHandler) cVar.f29911d;
        if (iGTDDataHandler != null) {
            bytes = iGTDDataHandler.handleDispatchId2Data(str, str2);
        } else {
            Log.i("DefaultDataHandler", "handleDispatchId2Data ==> " + str2);
            g.a(str2);
            String json = gson.toJson(new ID2Data(str, str2));
            g.a(json);
            String json2 = gson.toJson(new SendData(Sid.GTD, json));
            com.ugreen.unisdk.h6magic.custom.ota.a.c("send to bt id2 ==> ", json2, "DefaultDataHandler");
            bytes = json2.getBytes(StandardCharsets.UTF_8);
        }
        this.f3943b.sendData(bytes, new A3.a(this, str, 19));
    }

    @Override // com.doubaosdk.doubaoagentsdk.callback.IConnectCallback
    public final void onIotConnectFailure(String str, int i3) {
        if (this.f3943b == null) {
            return;
        }
        p169n2.a.b("StbAgentImpl", "onIotConnectFailure ==> " + str + " code " + i3);
        this.f3946f = false;
        IConnectCallback iConnectCallback = this.f3945e;
        if (iConnectCallback != null) {
            iConnectCallback.onIotConnectFailure(str, i3);
        }
    }

    @Override // com.doubaosdk.doubaoagentsdk.callback.IConnectCallback
    public final void onIotConnected() {
        p169n2.a.b("StbAgentImpl", "onIotConnected..." + this.f3943b);
        int i3 = 4;
        if (this.f3943b != null) {
            this.f3946f = true;
            int i10 = Tb.a.f4925a;
            byte[] bArr = {3, 1, 0, Mmi.AU_MMI_DEV_POWER_ON_BUTTON_RELEASE};
            bArr[3] = 0;
            String strA = A6.a.a(bArr);
            p169n2.a.b("DataUtils", "encodeStr ==> " + strA);
            this.f3943b.sendData(Tb.a.a(Sid.FND, strA), new d(i3));
        }
        StartBurstConfig startBurstConfig = com.bumptech.glide.c.f19262d;
        if (startBurstConfig == null || !startBurstConfig.enableEarbudsSwitchSync) {
            p094h1.a.a().h(74, p078fc.b.j(new byte[]{14, 0}, p078fc.b.q(m.a().f13773f, 4)));
        } else {
            if (f.a().f13743e && f.a().f13751o.length > 0) {
                byte[] bArr2 = new byte[1];
                if (f.a().f13753q == 1) {
                    bArr2[0] = 34;
                } else {
                    bArr2[0] = BinaryMemcacheOpcodes.GATKQ;
                }
                p094h1.a.a().h(72, p078fc.b.j(bArr2, f.a().f13751o));
            }
            p094h1.a.a().h(74, p078fc.b.j(new byte[]{14, 0}, p078fc.b.q(m.a().f13773f, 4), new byte[]{(byte) ((m.a().f13771d ? 1 : 0) & 255)}));
        }
        IConnectCallback iConnectCallback = this.f3945e;
        if (iConnectCallback != null) {
            iConnectCallback.onIotConnected();
        }
    }

    @Override // com.doubaosdk.doubaoagentsdk.callback.IConnectCallback
    public final void onIotDisconnected() {
        p169n2.a.b("StbAgentImpl", "onIotDisconnected..." + this.f3943b);
        IConnectCallback iConnectCallback = this.f3945e;
        if (iConnectCallback != null) {
            iConnectCallback.onIotDisconnected();
        }
    }

    @Override // com.doubaosdk.doubaoagentsdk.callback.ITransCodeDispatchCallback
    public final void onTransCodeDispatch(String str, String str2, int i3) {
        c cVar;
        p058e3.a.c(androidx.media3.common.d.o("onTransCodeDispatch ==>  data ", str, " message ==> ", str2, " code ==> "), i3, "StbAgentImpl");
        if (this.f3943b == null || (cVar = this.c) == null) {
            return;
        }
        String json = ((Gson) cVar.f29910b).toJson(new SendData(Sid.CCM, str));
        p169n2.a.a("send to bt trans code ==> " + json);
        this.f3943b.sendData(json.getBytes(StandardCharsets.UTF_8), null);
    }

    @Override // com.doubaosdk.doubaoagentsdk.api.IAliAgent
    public final void setLpConnectedCallback(IConnectCallback iConnectCallback) {
        this.f3945e = iConnectCallback;
    }

    @Override // com.doubaosdk.doubaoagentsdk.callback.IConnectCallback
    public final void onAuthentication() {
    }
}
