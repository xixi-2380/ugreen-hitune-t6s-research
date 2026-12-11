package Ee;

import android.content.Context;
import android.text.TextUtils;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.google.gson.Gson;
import com.iflytek.sparkchain.utils.constants.ErrorCode;
import com.startburst.sdk.api.IVoiceCloneCallback;
import com.startburst.sdk.core.network.NetworkConstants;
import com.startburst.sdk.resp.AuthInfoRes;
import java.util.HashMap;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.WebSocket;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class m {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static m f1497q;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f1498a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Ba.c f1499b;
    public Ba.b c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public OkHttpClient f1501e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f1503g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Me.b f1504h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public byte[] f1505i;
    public boolean j;
    public boolean k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public String f1506l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f1507m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final Object f1508n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public AuthInfoRes f1509o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public IVoiceCloneCallback f1510p;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String[] f1500d = {"我最喜欢的事情就是学习啦，我每天都会看书，学各种知识，希望变得更聪明", "我居然才知道！景山公园的门票居然只要两块钱，也太便宜了吧！而且爬到顶就能看到故宫", "对我来说，这道菜最好吃，因为放了很多醋，比较符合我的胃口，而且经济实惠", "你说的没错呀，我周末也去看了，这部电影可以称得上是5年内最好的动作片了", "哇。你今天的穿搭和平时很不一样，特别像一个明星！很适合你，以后要多走这种风格呀。"};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public WebSocket f1502f = null;

    public m() {
        new Gson();
        this.f1503g = false;
        this.j = false;
        this.k = false;
        this.f1507m = false;
        this.f1508n = new Object();
    }

    public static void b(m mVar) {
        p169n2.a.b("VoiceCloneWs", "initWs  " + mVar.f1509o);
        if (mVar.f1509o == null) {
            return;
        }
        mVar.f1501e = new OkHttpClient.Builder().build();
        mVar.f1509o.getHost();
        p169n2.a.b("VoiceCloneWs", "targetUrl ==> wss://ainf.tis.cn-beijing.volces.com/tis/ai/ws/audio/device/voiceclone");
        Request.Builder builderUrl = new Request.Builder().url(NetworkConstants.VOICE_CLONE_WSS_URL);
        builderUrl.addHeader("appId", mVar.f1509o.getAppId()).addHeader("token", mVar.f1509o.getToken()).addHeader("productKey", mVar.f1509o.getProductKey()).addHeader("deviceName", mVar.f1509o.getDeviceName()).addHeader("timestamp", Oe.a.f3941h).addHeader(TmpConstant.KEY_SIGN_VALUE, mVar.f1509o.getBusinessSign()).addHeader(TmpConstant.KEY_SIGN_METHOD, "hmacsha256");
        if (com.bumptech.glide.c.f19260a != null) {
            p169n2.a.b("VoiceCloneWs", "addHeader ==> " + new Gson().toJson(com.bumptech.glide.c.f19260a));
            for (String str : com.bumptech.glide.c.f19260a.keySet()) {
                String str2 = (String) com.bumptech.glide.c.f19260a.get(str);
                builderUrl.addHeader(str, str2);
                p169n2.a.b("VoiceCloneWs", "addHeader ==> " + str + "==>" + str2);
            }
        }
        mVar.f1502f = mVar.f1501e.newWebSocket(builderUrl.build(), new k(mVar));
    }

    public final void a() {
        if (this.f1507m) {
            p169n2.a.b("VoiceCloneWs", "is starting");
            return;
        }
        if (TextUtils.isEmpty(this.f1506l)) {
            IVoiceCloneCallback iVoiceCloneCallback = this.f1510p;
            if (iVoiceCloneCallback != null) {
                iVoiceCloneCallback.onError(-1, "未获取复刻文字内容");
                return;
            }
            return;
        }
        this.f1505i = new byte[0];
        this.f1507m = true;
        HashMap mapR = androidx.media3.common.d.r("type", "start", "format", "pcm");
        mapR.put("sampleRate", Integer.valueOf(ErrorCode.ERROR_TTS_INVALID_PARA));
        this.j = true;
        String json = new Gson().toJson(mapR);
        p169n2.a.b("VoiceCloneWs", "startJson--" + json);
        c(json);
    }

    public final void c(String str) {
        synchronized (this.f1508n) {
            try {
                if (this.f1502f == null) {
                    if (this.f1498a != null) {
                        p169n2.a.b("VoiceCloneWs", "connectWs");
                        J.c.c(this.f1498a, new Ac.e(this, 4));
                    }
                    c(str);
                } else if (this.f1503g) {
                    p169n2.a.b("VoiceCloneWs", "ws--");
                    this.f1502f.send(str);
                    this.j = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
