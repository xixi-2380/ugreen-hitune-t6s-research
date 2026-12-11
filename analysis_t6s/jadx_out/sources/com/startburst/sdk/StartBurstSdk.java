package com.startburst.sdk;

import D7.a;
import Ee.d;
import Ee.h;
import Ee.i;
import Ee.n;
import Ee.p;
import Oe.b;
import android.content.Context;
import android.util.Log;
import com.bumptech.glide.c;
import com.doubaosdk.doubaoagentsdk.AiAgentSdk;
import com.doubaosdk.doubaoagentsdk.callback.IBtReceiverCallback;
import com.google.android.exoplayer2.P;
import com.startburst.sdk.api.BaseOpusDecoder;
import com.startburst.sdk.api.IStartBurstDeviceApi;
import com.startburst.sdk.api.IStartBurstPhoneApi;
import com.startburst.sdk.common.okhttp.OkHttpUtils;
import com.startburst.sdk.common.okhttp.https.HttpsUtils;
import com.startburst.sdk.common.okhttp.log.LoggerInterceptor;
import com.startburst.sdk.req.StartBurstConfig;
import com.swmansion.rnscreens.Y;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.SSLSession;
import okhttp3.OkHttpClient;
import p013b.f;
import p013b.g;
import p013b.l;
import p013b.m;
import p013b.o;
import p082g1.e;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class StartBurstSdk {
    private static final String TAG = "StartBurstSdk";
    private static StartBurstSdk sInstance;
    private Context mContext;
    private IBtReceiverCallback mIBtReceiverCallback;

    private StartBurstSdk() {
    }

    public static StartBurstSdk getInstance() {
        if (sInstance == null) {
            synchronized (StartBurstSdk.class) {
                try {
                    if (sInstance == null) {
                        sInstance = new StartBurstSdk();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return sInstance;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean lambda$init$0(String str, SSLSession sSLSession) {
        return true;
    }

    public IStartBurstDeviceApi getApi() {
        Context context = this.mContext;
        d dVar = d.j;
        dVar.f1447a = context;
        return dVar;
    }

    public Context getContext() {
        return this.mContext;
    }

    public IStartBurstPhoneApi getPhoneApi() {
        Context context = this.mContext;
        e eVar = e.f30468i;
        eVar.f30469a = context;
        return eVar;
    }

    public void init(StartBurstConfig startBurstConfig) {
        Log.d(TAG, "init " + startBurstConfig);
        if (startBurstConfig == null) {
            throw new IllegalArgumentException("config must be not null.");
        }
        Context context = startBurstConfig.context;
        this.mContext = context;
        if (context == null) {
            throw new IllegalArgumentException("context must be not null.");
        }
        c.f19262d = startBurstConfig;
        b.f3952n = startBurstConfig.appId;
        Log.d(TAG, "init " + startBurstConfig.isDebug);
        c.f19260a = StartBurstConfig.debugConfig;
        c.c = startBurstConfig.customPrompt;
        c.f19261b = startBurstConfig.withVoiceClone;
        HttpsUtils.SSLParams sslSocketFactory = HttpsUtils.getSslSocketFactory(null, null, null);
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        OkHttpUtils.initClient(builder.connectTimeout(OkHttpUtils.DEFAULT_MILLISECONDS, timeUnit).readTimeout(OkHttpUtils.DEFAULT_MILLISECONDS, timeUnit).addInterceptor(new LoggerInterceptor(TAG, true)).hostnameVerifier(new a()).sslSocketFactory(sslSocketFactory.sSLSocketFactory, sslSocketFactory.trustManager).build());
        A3.a.u0().f49b = this.mContext;
        Ee.a aVarA = Ee.a.a();
        aVarA.f1429a = this.mContext;
        if (aVarA.c == null) {
            Ba.c cVar = new Ba.c(aVarA, 1);
            aVarA.c = cVar;
            cVar.start();
        }
        if (h.f1460q == null) {
            h.f1460q = new h();
        }
        h hVar = h.f1460q;
        hVar.f1461a = this.mContext;
        if (hVar.c == null) {
            Ba.c cVar2 = new Ba.c(hVar, 2);
            hVar.c = cVar2;
            cVar2.start();
        }
        if (i.f1474q == null) {
            i.f1474q = new i();
        }
        i iVar = i.f1474q;
        iVar.f1475a = this.mContext;
        if (iVar.c == null) {
            Ba.c cVar3 = new Ba.c(iVar, 3);
            iVar.c = cVar3;
            cVar3.start();
        }
        AiAgentSdk aiAgentSdk = AiAgentSdk.getInstance();
        Context context2 = this.mContext;
        boolean z10 = startBurstConfig.isDebug;
        aiAgentSdk.init(context2, z10, z10);
        f fVarA = f.a();
        if (fVarA.f13740a == null) {
            Ba.c cVar4 = new Ba.c(fVarA, 9);
            fVarA.f13740a = cVar4;
            cVar4.start();
        }
        o oVarA = o.a();
        oVarA.f13783f = this.mContext;
        OkHttpClient.Builder builderNewBuilder = new OkHttpClient().newBuilder();
        TimeUnit timeUnit2 = TimeUnit.SECONDS;
        oVarA.f13782e = builderNewBuilder.connectTimeout(OkHttpUtils.DEFAULT_MILLISECONDS, timeUnit2).readTimeout(OkHttpUtils.DEFAULT_MILLISECONDS, timeUnit2).writeTimeout(OkHttpUtils.DEFAULT_MILLISECONDS, timeUnit2).build();
        if (oVarA.f13779a == null) {
            Ba.c cVar5 = new Ba.c(oVarA, 10);
            oVarA.f13779a = cVar5;
            cVar5.start();
        }
        p pVarA = p.a();
        pVarA.f1538b = this.mContext;
        pVarA.f1537a = new OkHttpClient().newBuilder().connectTimeout(OkHttpUtils.DEFAULT_MILLISECONDS, timeUnit2).readTimeout(OkHttpUtils.DEFAULT_MILLISECONDS, timeUnit2).writeTimeout(OkHttpUtils.DEFAULT_MILLISECONDS, timeUnit2).build();
        m mVarA = m.a();
        if (mVarA.f13769a == null) {
            l lVar = new l(mVarA);
            mVarA.f13769a = lVar;
            lVar.start();
        }
        p082g1.b bVarA = p082g1.b.a();
        Context context3 = this.mContext;
        if (bVarA.f30460f == null) {
            Ba.c cVar6 = new Ba.c(bVarA, 12);
            bVarA.f30460f = cVar6;
            cVar6.start();
        }
        bVarA.f30456a = context3;
        Me.c.a().f3502g = new Y(bVarA, 9);
        Me.b bVar = new Me.b();
        bVarA.c = bVar;
        bVar.j = new P(bVarA, 10);
        n.a().f1532y = new p082g1.a(bVarA, 0);
    }

    public void refreshConfig(StartBurstConfig startBurstConfig) {
        Context context = startBurstConfig.context;
        this.mContext = context;
        if (context == null) {
            throw new IllegalArgumentException("context must be not null.");
        }
        c.f19262d = startBurstConfig;
        b.f3952n = startBurstConfig.appId;
        Log.d(TAG, "refreshConfig " + startBurstConfig.isDebug);
        c.f19260a = StartBurstConfig.debugConfig;
        c.c = startBurstConfig.customPrompt;
        c.f19261b = startBurstConfig.withVoiceClone;
    }

    public void setDecordOpus(BaseOpusDecoder baseOpusDecoder) {
        p169n2.a.b(TAG, "setDecordOpus ==> " + baseOpusDecoder);
        f.a().f13754r = baseOpusDecoder;
        baseOpusDecoder.setDecoderStateListener(new g());
        m.a().f13774g = baseOpusDecoder;
        baseOpusDecoder.setDecoderStateListener(new p013b.n());
    }
}
