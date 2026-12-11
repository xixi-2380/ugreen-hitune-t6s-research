package Ee;

import android.content.Context;
import com.google.gson.Gson;
import com.google.protobuf.DescriptorProtos;
import com.startburst.sdk.req.OpusExtraInfo;
import com.startburst.sdk.req.WsAsrReq;
import com.startburst.sdk.resp.AuthInfoRes;
import okhttp3.OkHttpClient;
import okhttp3.WebSocket;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class a {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static a f1428q;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f1429a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public p070f1.b f1430b;
    public Ba.c c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Ba.b f1431d;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public OkHttpClient f1435h;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public String f1437l;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public AuthInfoRes f1441p;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f1432e = -1;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f1433f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f1434g = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public WebSocket f1436i = null;
    public final Gson j = new Gson();
    public boolean k = false;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f1438m = false;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f1439n = false;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final Object f1440o = new Object();

    public static a a() {
        if (f1428q == null) {
            f1428q = new a();
        }
        return f1428q;
    }

    public final void b(String str) {
        synchronized (this.f1440o) {
            try {
                if (this.f1436i == null) {
                    J.c.c(this.f1429a, new A3.a(this, str, 7));
                } else {
                    p169n2.a.b("AsrWsRequest", "ws--" + this.k);
                    if (this.k && !this.f1438m) {
                        p169n2.a.b("AsrWsRequest", "send state--" + this.f1436i.send(str));
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void c(boolean z10, String str, String str2, boolean z11, String str3, String str4, String str5, String str6, OpusExtraInfo opusExtraInfo, float f10, p070f1.b bVar) {
        if (this.f1439n) {
            p169n2.a.b("AsrWsRequest", "is starting");
            return;
        }
        if (this.f1436i != null) {
            try {
                this.f1438m = false;
                p070f1.b bVar2 = this.f1430b;
                if (bVar2 != null) {
                    bVar2.c();
                }
                this.f1436i.close(1000, "close");
                p169n2.a.a("start---close socket.");
                this.f1436i = null;
                this.f1430b = null;
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }
        this.f1433f = false;
        this.f1431d.removeMessages(101);
        this.f1430b = bVar;
        this.f1438m = false;
        this.f1439n = true;
        p169n2.a.b("AsrWsRequest", "send start...");
        WsAsrReq wsAsrReq = new WsAsrReq();
        wsAsrReq.setType("start");
        wsAsrReq.setTranslate(z10);
        wsAsrReq.setTargetLanguage(str2);
        wsAsrReq.setTtsSpeaker(str5);
        wsAsrReq.setTtsAudioFormat(str4);
        wsAsrReq.setLanguage(str);
        wsAsrReq.setTtsType(str3);
        wsAsrReq.setTtsSpeed(f10);
        wsAsrReq.setTts(z11);
        if (!this.f1434g) {
            wsAsrReq.setEndWindowSize(DescriptorProtos.Edition.EDITION_LEGACY_VALUE);
        }
        if (!z11) {
            wsAsrReq.setEnableTranslateImprove(true);
        }
        wsAsrReq.setCodec(str6);
        wsAsrReq.setFormat("raw");
        if (opusExtraInfo != null) {
            wsAsrReq.setExtraInfo(opusExtraInfo);
        }
        wsAsrReq.setSpeakerSeparate(this.f1434g);
        this.f1437l = this.j.toJson(wsAsrReq);
        p169n2.a.a("start ==> " + this.f1437l);
        b(this.f1437l);
    }

    public final void d(byte[] bArr) {
        WsAsrReq wsAsrReq = new WsAsrReq();
        wsAsrReq.setType("data");
        wsAsrReq.setData(A6.a.a(bArr));
        b(this.j.toJson(wsAsrReq));
        p058e3.a.c(new StringBuilder("send--data--"), bArr.length, "AsrWsRequest");
    }

    public final void e() {
        if (this.f1439n) {
            this.f1431d.removeMessages(102);
            WsAsrReq wsAsrReq = new WsAsrReq();
            wsAsrReq.setType(WsAsrReq.TYPE_STOP);
            String json = this.j.toJson(wsAsrReq);
            p169n2.a.b("AsrWsRequest", "send--stop--" + json);
            b(json);
            this.f1438m = true;
            this.f1439n = false;
            this.f1431d.removeMessages(101);
            this.f1431d.sendEmptyMessageDelayed(101, 5000L);
        }
    }
}
