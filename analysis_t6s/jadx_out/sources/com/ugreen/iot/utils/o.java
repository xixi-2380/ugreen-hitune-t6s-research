package com.ugreen.iot.utils;

import android.content.Context;
import com.tencent.mars.xlog.Log;
import com.tencent.mmkv.MMKV;
import com.ugreen.aiaudio.contract.C1436c;
import com.ugreen.aiaudio.contract.C1442f;
import com.ugreen.aiaudio.contract.C1447h0;
import com.ugreen.aiaudio.contract.C1458n;
import com.ugreen.aiaudio.contract.C1464q;
import com.ugreen.aiaudio.contract.E;
import com.ugreen.aiaudio.contract.F;
import com.ugreen.aiaudio.contract.G;
import com.ugreen.aiaudio.contract.InterfaceC1444g;
import com.ugreen.aiaudio.contract.O;
import com.ugreen.aiaudio.contract.P;
import com.ugreen.aiaudio.contract.Q;
import com.ugreen.common.aiutils.AiLicenseInfo;
import com.ugreen.data.EnvData;
import com.ugreen.data.UserInfo;
import com.ugreen.iot.base.MyApplication;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class o implements Q, InterfaceC1444g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Lazy f29091b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Lazy f29092d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final o f29090a = new o();
    public static final ConcurrentHashMap c = new ConcurrentHashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Object f29093e = new Object();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final kotlinx.coroutines.sync.d f29094f = new kotlinx.coroutines.sync.d();

    static {
        final int i3 = 0;
        f29091b = kotlin.d.b(new p051dc.a() { // from class: com.ugreen.iot.utils.m
            @Override // p051dc.a
            public final Object invoke() {
                switch (i3) {
                    case 0:
                        return new com.ugreen.iot.repository.m();
                    default:
                        return com.ugreen.common.h.b(com.ugreen.common.h.f27662b.q(), "ai_tuya_record_links");
                }
            }
        });
        final int i10 = 1;
        f29092d = kotlin.d.b(new p051dc.a() { // from class: com.ugreen.iot.utils.m
            @Override // p051dc.a
            public final Object invoke() {
                switch (i10) {
                    case 0:
                        return new com.ugreen.iot.repository.m();
                    default:
                        return com.ugreen.common.h.b(com.ugreen.common.h.f27662b.q(), "ai_tuya_record_links");
                }
            }
        });
    }

    public static final void c(p116i9.a aVar) {
        if (aVar == null) {
            return;
        }
        int i3 = aVar.f31135b;
        if (aVar.f31134a || !kotlin.collections.p.U0(new Integer[]{517, 518, 519}).contains(Integer.valueOf(i3))) {
            return;
        }
        if (com.th3rdwave.safeareacontext.g.c == null) {
            com.th3rdwave.safeareacontext.g.c = new com.ugreen.unisdk.h6magic.jl.operate.c(5, false);
        }
        com.ugreen.unisdk.h6magic.jl.operate.c cVar = com.th3rdwave.safeareacontext.g.c;
        if (cVar != null) {
            String str = aVar.c;
            com.ugreen.rnmodule.ear.ai.isolate.l lVar = (com.ugreen.rnmodule.ear.ai.isolate.l) cVar.f29910b;
            if (lVar != null) {
                lVar.invoke(Boolean.FALSE, Integer.valueOf(i3), str);
            }
        }
    }

    public static MMKV f() {
        return (MMKV) f29092d.getValue();
    }

    public static com.ugreen.iot.repository.m g() {
        return (com.ugreen.iot.repository.m) f29091b.getValue();
    }

    @Override // com.ugreen.aiaudio.contract.Q
    public final G a() {
        String phoneCode;
        String string;
        UserInfo userInfoC = p174n9.a.c();
        if (userInfoC == null) {
            return new E(new com.ugreen.aiaudio.contract.r("AI user is not signed in"));
        }
        EnvData envData = (EnvData) p087g9.c.f30625a.e().d().getValue();
        String str = null;
        if (envData != null && (phoneCode = envData.getPhoneCode()) != null && (string = kotlin.text.q.l1(phoneCode).toString()) != null && !kotlin.text.q.N0(string)) {
            str = string;
        }
        if (kotlin.text.q.N0(userInfoC.getUserId())) {
            boolean z10 = com.ugreen.common.l.f27667a;
            Log.w("CommonAiCode", "user context rejected: required fields are missing");
            return new E(new com.ugreen.aiaudio.contract.r("AI user context is incomplete"));
        }
        boolean z11 = com.ugreen.common.l.f27667a;
        Log.i("CommonAiCode", "user context resolved");
        return new F(new P(userInfoC.getUserId(), str));
    }

    @Override // com.ugreen.aiaudio.contract.InterfaceC1444g
    public final G b(String str) {
        String string = kotlin.text.q.l1(str).toString();
        if (string.length() == 0) {
            boolean z10 = com.ugreen.common.l.f27667a;
            Log.w("CommonAiCode", "device context rejected: required fields are missing");
            return new E(new com.ugreen.aiaudio.contract.r("Tuya device context is incomplete"));
        }
        if (com.th3rdwave.safeareacontext.g.f26796b == null) {
            com.th3rdwave.safeareacontext.g.f26796b = new S9.a();
        }
        S9.a aVar = com.th3rdwave.safeareacontext.g.f26796b;
        String str2 = aVar != null ? aVar.f4693b : null;
        boolean z11 = com.ugreen.common.l.f27667a;
        Log.i("CommonAiCode", "device context resolved");
        return new F(new C1442f(string, str2, 4));
    }

    public final Object d(C1436c c1436c, Continuation continuation) {
        String str = c1436c.f27046a;
        if (kotlin.jvm.internal.h.b(str, O.c)) {
            return e(c1436c, (ContinuationImpl) continuation);
        }
        if (kotlin.jvm.internal.h.b(str, O.f27015b)) {
            return h(c1436c, (ContinuationImpl) continuation);
        }
        if (kotlin.jvm.internal.h.b(str, O.f27016d)) {
            return i(c1436c, (ContinuationImpl) continuation);
        }
        boolean z10 = com.ugreen.common.l.f27667a;
        Log.w("CommonAiCode", "credential rejected: aiType=" + str);
        return new E(new C1464q(D0.c.k("Unsupported credential type: ", str)));
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public final Object e(C1436c c1436c, ContinuationImpl continuationImpl) {
        CommonAiCode$edgeCredential$1 commonAiCode$edgeCredential$1;
        if (continuationImpl instanceof CommonAiCode$edgeCredential$1) {
            commonAiCode$edgeCredential$1 = (CommonAiCode$edgeCredential$1) continuationImpl;
            int i3 = commonAiCode$edgeCredential$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                commonAiCode$edgeCredential$1.label = i3 - Integer.MIN_VALUE;
            } else {
                commonAiCode$edgeCredential$1 = new CommonAiCode$edgeCredential$1(this, continuationImpl);
            }
        } else {
            commonAiCode$edgeCredential$1 = new CommonAiCode$edgeCredential$1(this, continuationImpl);
        }
        CommonAiCode$edgeCredential$1 commonAiCode$edgeCredential$2 = commonAiCode$edgeCredential$1;
        Object objA = commonAiCode$edgeCredential$2.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = commonAiCode$edgeCredential$2.label;
        if (i10 == 0) {
            kotlin.f.b(objA);
            String str = c1436c.c.f27057b;
            if (str == null) {
                if (com.th3rdwave.safeareacontext.g.f26796b == null) {
                    com.th3rdwave.safeareacontext.g.f26796b = new S9.a();
                }
                S9.a aVar = com.th3rdwave.safeareacontext.g.f26796b;
                str = aVar != null ? aVar.f4693b : null;
                if (str == null) {
                    str = "";
                }
            }
            String str2 = str;
            com.ugreen.iot.repository.m mVarG = g();
            MyApplication myApplication = F0.a.f1568a;
            if (myApplication == null) {
                kotlin.jvm.internal.h.n("app");
                throw null;
            }
            Context applicationContext = myApplication.getApplicationContext();
            kotlin.jvm.internal.h.f(applicationContext, "getApplicationContext(...)");
            String str3 = c1436c.c.f27056a;
            String str4 = c1436c.f27047b.f27017a;
            commonAiCode$edgeCredential$2.label = 1;
            objA = mVarG.a(applicationContext, str2, str3, str4, commonAiCode$edgeCredential$2);
            if (objA == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(objA);
        }
        p116i9.b bVar = (p116i9.b) objA;
        AiLicenseInfo aiLicenseInfo = bVar.f31136a;
        if (aiLicenseInfo != null) {
            boolean z10 = com.ugreen.common.l.f27667a;
            Log.i("CommonAiCode", "credential success: aiType=edge");
            return new F(new C1447h0(aiLicenseInfo.getAppId(), aiLicenseInfo.getApiKey(), aiLicenseInfo.getApiSecret(), aiLicenseInfo.getSdkLicenseCode(), aiLicenseInfo.getWorkHost(), aiLicenseInfo.getAsrApiKey(), aiLicenseInfo.getTranslateApiKey(), aiLicenseInfo.getTtsApiKey()));
        }
        boolean z11 = com.ugreen.common.l.f27667a;
        Log.w("CommonAiCode", "credential failed: aiType=edge, errorCode=" + bVar.f31137b.f31135b);
        return new E(new C1458n(bVar.f31137b.c));
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00d8, code lost:
    
        if (r14 == r0) goto L52;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object h(com.ugreen.aiaudio.contract.C1436c r13, kotlin.coroutines.jvm.internal.ContinuationImpl r14) {
        /*
            Method dump skipped, instruction units count: 313
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ugreen.iot.utils.o.h(com.ugreen.aiaudio.contract.c, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00d8, code lost:
    
        if (r14 == r0) goto L52;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object i(com.ugreen.aiaudio.contract.C1436c r13, kotlin.coroutines.jvm.internal.ContinuationImpl r14) {
        /*
            Method dump skipped, instruction units count: 305
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ugreen.iot.utils.o.i(com.ugreen.aiaudio.contract.c, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }
}
