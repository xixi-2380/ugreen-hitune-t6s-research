package Ee;

import android.content.Context;
import android.text.TextUtils;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.doubaosdk.doubaoagentsdk.AiAgentSdk;
import com.google.gson.Gson;
import com.startburst.sdk.api.ISpeekerListCallback;
import com.startburst.sdk.api.IVoiceChatCallback;
import com.startburst.sdk.core.network.NetworkConstants;
import com.startburst.sdk.req.LanguageType;
import com.startburst.sdk.req.OpusExtraInfo;
import com.startburst.sdk.req.StartBurstConfig;
import com.startburst.sdk.req.VcRequest;
import com.startburst.sdk.req.VcSpeeker;
import com.startburst.sdk.req.WsAsrReq;
import com.startburst.sdk.resp.AuthInfoRes;
import java.io.File;
import java.io.FileOutputStream;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.WebSocket;
import okio.ByteString;
import r4.m9$a56;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class n {

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public static n f1511B;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public VcSpeeker f1512A;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f1513a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Ba.c f1514b;
    public Ba.b c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public OkHttpClient f1515d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public WebSocket f1516e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f1517f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final HashMap f1518g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f1519h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public String f1520i;
    public String j;
    public int k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f1521l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f1522m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public String f1523n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public byte[] f1524o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public String f1525p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final m9$a56 f1526q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f1527r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f1528s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f1529t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public LanguageType f1530u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final Object f1531v;
    public AuthInfoRes w;
    public String x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public IVoiceChatCallback f1532y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public ISpeekerListCallback f1533z;

    /* JADX WARN: Type inference failed for: r2v0, types: [r4.m9$a56] */
    public n() {
        new Gson();
        this.f1517f = false;
        this.f1518g = new HashMap();
        this.f1525p = "";
        this.f1526q = new LinkedHashMap<Integer, Integer>() { // from class: r4.m9$a56
            @Override // java.util.LinkedHashMap
            public final boolean removeEldestEntry(Map.Entry<Integer, Integer> entry) {
                return size() > 2;
            }
        };
        this.f1527r = false;
        this.f1528s = false;
        this.f1529t = false;
        this.f1530u = LanguageType.ZH_CN;
        this.f1531v = new Object();
        this.x = "";
    }

    public static n a() {
        if (f1511B == null) {
            f1511B = new n();
        }
        return f1511B;
    }

    public static void d(n nVar, String str) {
        p169n2.a.b("VoiceChatWs", "initWs  " + str);
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        OkHttpClient.Builder timeout = builder.connectTimeout(15L, timeUnit).readTimeout(30L, timeUnit);
        Ba.b bVar = nVar.c;
        if (bVar != null) {
            bVar.removeMessages(102);
        }
        nVar.x = "";
        nVar.f1515d = timeout.build();
        p169n2.a.b("VoiceChatWs", "targetUrl ==> wss://ainf.tis.cn-beijing.volces.com/tis/ai/ws/audio/device/chat");
        p169n2.a.b("VoiceChatWs", "appId==>" + nVar.w.getAppId() + ", token=>" + nVar.w.getToken() + ", productKey = " + nVar.w.getProductKey() + ", deviceName==>" + nVar.w.getDeviceName() + ", timestamp==>" + Oe.a.f3941h + "sign==>" + nVar.w.getBusinessSign());
        Request.Builder builderUrl = new Request.Builder().url(NetworkConstants.CHAT_WSS_URL);
        builderUrl.addHeader("appId", nVar.w.getAppId()).addHeader("token", nVar.w.getToken()).addHeader("productKey", nVar.w.getProductKey()).addHeader("deviceName", nVar.w.getDeviceName()).addHeader("timestamp", Oe.a.f3941h).addHeader(TmpConstant.KEY_SIGN_VALUE, nVar.w.getBusinessSign()).addHeader(TmpConstant.KEY_SIGN_METHOD, "hmacsha256");
        if (com.bumptech.glide.c.f19260a != null) {
            p169n2.a.b("VoiceChatWs", "addHeader ==> " + new Gson().toJson(com.bumptech.glide.c.f19260a));
            for (String str2 : com.bumptech.glide.c.f19260a.keySet()) {
                String str3 = (String) com.bumptech.glide.c.f19260a.get(str2);
                builderUrl.addHeader(str2, str3);
                p169n2.a.b("VoiceChatWs", "addHeader ==> " + str2 + "==>" + str3);
            }
        }
        nVar.f1516e = nVar.f1515d.newWebSocket(builderUrl.build(), new f(nVar, str, 2));
    }

    public final void b(int i3, Context context) {
        p169n2.a.b("VoiceChatWs", "close--" + this.f1516e);
        this.f1513a = context;
        WebSocket webSocket = this.f1516e;
        if (webSocket != null) {
            webSocket.close(i3, "");
        } else if (i3 == 1001) {
            this.f1519h = "";
            e(context);
        }
    }

    public final void c(int i3, String str, String str2, int i10, int i11) {
        if (this.f1527r) {
            p169n2.a.b("VoiceChatWs", "is starting");
            return;
        }
        this.k = i3;
        IVoiceChatCallback iVoiceChatCallback = this.f1532y;
        if (iVoiceChatCallback != null) {
            iVoiceChatCallback.OnStateChange("start", i3);
        }
        if (TextUtils.isEmpty(this.f1523n)) {
            this.f1523n = System.currentTimeMillis() + "";
        }
        this.f1524o = new byte[0];
        this.f1520i = str;
        this.j = str2;
        this.f1521l = i10;
        this.f1522m = i11;
        this.f1529t = false;
        this.f1527r = true;
        VcRequest vcRequest = new VcRequest();
        vcRequest.setContextId(this.f1523n);
        vcRequest.setDialogId(i3);
        vcRequest.setType("start");
        vcRequest.setTts(true);
        vcRequest.setDebugEnable(true);
        vcRequest.setFormat(str);
        vcRequest.setCodec(str2);
        StartBurstConfig startBurstConfig = com.bumptech.glide.c.f19262d;
        if (startBurstConfig != null && startBurstConfig.enableEmotionSync) {
            vcRequest.setEmotion(true);
        }
        vcRequest.setLanguage(this.f1530u.getLanguage());
        if (str2.equals("opus")) {
            OpusExtraInfo opusExtraInfo = new OpusExtraInfo();
            opusExtraInfo.setDecodeOpus(true);
            opusExtraInfo.setOpusInputPackageSize(i10);
            opusExtraInfo.setOpusOutputPackageSize(i11);
            vcRequest.setExtraInfo(opusExtraInfo);
        }
        VcSpeeker vcSpeeker = this.f1512A;
        if (vcSpeeker != null && !TextUtils.isEmpty(vcSpeeker.getId())) {
            vcRequest.setRole(this.f1512A.getRole());
            vcRequest.setTtsSpeakerId(this.f1512A.getId());
        }
        if (!TextUtils.isEmpty(com.bumptech.glide.c.c)) {
            vcRequest.setCustomPrompt(com.bumptech.glide.c.c);
        }
        this.f1519h = new Gson().toJson(vcRequest);
        p078fc.b.g(this.f1519h, "VoiceChatWs", new StringBuilder("startJson--"));
        f(this.f1519h);
    }

    public final void e(Context context) {
        this.f1513a = context;
        if (this.f1514b == null) {
            Ba.c cVar = new Ba.c(this, 5);
            this.f1514b = cVar;
            cVar.start();
        }
        p169n2.a.b("VoiceChatWs", "init");
        if (!this.f1517f) {
            String str = this.f1519h;
            Context context2 = this.f1513a;
            if (context2 != null) {
                J.c.c(context2, new A3.a(this, str, 10));
            }
        }
        HashMap map = this.f1518g;
        D0.c.x(0, map, "Happy", 1, "Sad");
        D0.c.x(2, map, "Caring", 3, "Surprised");
        D0.c.x(4, map, "Afraid", 5, "Disgusted");
        D0.c.x(6, map, "Confused", 7, "Bored");
        D0.c.x(8, map, "Tired", 9, "Curious");
        D0.c.x(10, map, "Relaxed", 11, "Smiling");
        D0.c.x(12, map, "Frowning", 13, "Grimacing");
        D0.c.x(14, map, "Winking", 15, "Neutral");
        D0.c.x(16, map, "Pensive", 17, "Amused");
        D0.c.x(18, map, "Doubtful", 19, "Angry");
        D0.c.x(255, map, "Unknow", 254, "Default smiling");
        D0.c.x(253, map, "Default content Face", 252, "Default thinking Face");
    }

    public final void f(String str) {
        synchronized (this.f1531v) {
            try {
                if (this.f1516e == null) {
                    Context context = this.f1513a;
                    if (context != null) {
                        J.c.c(context, new A3.a(this, str, 10));
                    }
                } else if (this.f1517f) {
                    p169n2.a.b("VoiceChatWs", "ws--");
                    this.f1516e.send(str);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void g(byte[] bArr) {
        if (this.f1517f && this.f1527r) {
            p058e3.a.c(new StringBuilder("data--ws--"), bArr.length, "VoiceChatWs");
            this.f1516e.send(ByteString.of(bArr));
            this.f1524o = p078fc.b.j(this.f1524o, bArr);
        }
    }

    public final void h() {
        if (TextUtils.isEmpty(this.f1519h)) {
            return;
        }
        IVoiceChatCallback iVoiceChatCallback = this.f1532y;
        if (iVoiceChatCallback != null) {
            iVoiceChatCallback.OnStateChange("interrupt", this.k);
        }
        p169n2.a.b("VoiceChatWs", "interrupt--" + this.f1529t);
        if (this.f1529t) {
            return;
        }
        this.f1529t = true;
        VcRequest vcRequest = new VcRequest();
        vcRequest.setType("interrupt");
        f(new Gson().toJson(vcRequest));
        this.f1527r = false;
    }

    public final void i() {
        if (!this.f1527r) {
            p169n2.a.b("VoiceChatWs", "is not starting");
            return;
        }
        IVoiceChatCallback iVoiceChatCallback = this.f1532y;
        if (iVoiceChatCallback != null) {
            iVoiceChatCallback.OnStateChange(WsAsrReq.TYPE_STOP, this.k);
        }
        VcRequest vcRequest = new VcRequest();
        vcRequest.setType(WsAsrReq.TYPE_STOP);
        String json = new Gson().toJson(vcRequest);
        p169n2.a.b("VoiceChatWs", "stop--" + json);
        f(json);
        this.f1527r = false;
        byte[] bArr = this.f1524o;
        String str = AiAgentSdk.getInstance().getSdkPath() + "device/vc/" + androidx.compose.foundation.text.o.m(new SimpleDateFormat("yyyy-MM-dd_HH-mm-ss").format(new Date(System.currentTimeMillis())), ".opus");
        File file = new File(str);
        if (!file.exists()) {
            file.getParentFile().mkdirs();
        }
        try {
            if (!file.exists()) {
                file.createNewFile();
            }
            FileOutputStream fileOutputStream = new FileOutputStream(str);
            fileOutputStream.write(bArr, 0, bArr.length);
            fileOutputStream.close();
            fileOutputStream.flush();
            IVoiceChatCallback iVoiceChatCallback2 = this.f1532y;
            if (iVoiceChatCallback2 != null) {
                iVoiceChatCallback2.onAudioFileSave(str);
            }
            p169n2.a.b("VoiceChatWs", "saveFile--" + str);
        } catch (Exception e10) {
            p169n2.a.b("VoiceChatWs", "saveLog--" + e10.getMessage());
            e10.getMessage();
        }
    }
}
