package com.ugreen.aiaudio.vendor.sparkchain;

import android.content.Context;
import com.iflytek.sparkchain.core.its.ITS;
import com.iflytek.sparkchain.core.its.TransType;
import com.iflytek.sparkchain.core.rtasr.RTASR;
import com.luck.picture.lib.config.PictureMimeType;
import com.ugreen.aiaudio.contract.AiAudioInputPreset;
import com.ugreen.aiaudio.contract.AiAudioRoute;
import com.ugreen.aiaudio.contract.AiAudioSource;
import com.ugreen.aiaudio.contract.AiDiagnosticLevel;
import com.ugreen.aiaudio.contract.B0;
import com.ugreen.aiaudio.contract.C1434b;
import com.ugreen.aiaudio.contract.C1436c;
import com.ugreen.aiaudio.contract.C1440e;
import com.ugreen.aiaudio.contract.C1454l;
import com.ugreen.aiaudio.contract.C1456m;
import com.ugreen.aiaudio.contract.C1458n;
import com.ugreen.aiaudio.contract.C1464q;
import com.ugreen.aiaudio.contract.C1467s;
import com.ugreen.aiaudio.contract.C1471u;
import com.ugreen.aiaudio.contract.D0;
import com.ugreen.aiaudio.contract.InterfaceC1473v;
import com.ugreen.aiaudio.contract.O;
import com.ugreen.aiaudio.contract.P;
import com.ugreen.aiaudio.contract.X;
import com.ugreen.aiaudio.contract.Y;
import com.ugreen.common.aiutils.recorder.AudioSourceHelper;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Iterator;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.C2122k;
import kotlinx.coroutines.L;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class E {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C1492j f27374a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.ugreen.iot.utils.o f27375b;
    public final D1.e c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.ugreen.aiisolate.d f27376d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p206q2.a f27377e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final com.ugreen.aiisolate.e f27378f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final com.ugreen.aiisolate.e f27379g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final com.ugreen.rnmodule.ear.ai.isolate.p f27380h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final kotlinx.coroutines.internal.e f27381i;
    public final kotlinx.coroutines.sync.d j;
    public final kotlinx.coroutines.sync.d k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final kotlinx.coroutines.sync.d f27382l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final AtomicBoolean f27383m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final AtomicBoolean f27384n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public volatile C1434b f27385o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public volatile P f27386p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public volatile String f27387q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public volatile String f27388r;

    public E(Context context, D1.e eVar, p206q2.a aVar, com.ugreen.aiisolate.e eVar2, com.ugreen.aiisolate.e eVar3) {
        com.ugreen.iot.utils.o oVar = com.ugreen.iot.utils.o.f29090a;
        com.ugreen.aiisolate.d dVar = com.ugreen.aiisolate.d.c;
        com.ugreen.rnmodule.ear.ai.isolate.p pVar = com.ugreen.rnmodule.ear.ai.isolate.p.f29493b;
        this.f27374a = new C1492j(context);
        this.f27375b = oVar;
        this.c = eVar;
        this.f27376d = dVar;
        this.f27377e = aVar;
        this.f27378f = eVar2;
        this.f27379g = eVar3;
        this.f27380h = pVar;
        this.f27381i = kotlinx.coroutines.D.c(G2.a.H(L.f35054a, kotlinx.coroutines.D.e()));
        this.j = new kotlinx.coroutines.sync.d();
        this.k = new kotlinx.coroutines.sync.d();
        this.f27382l = new kotlinx.coroutines.sync.d();
        this.f27383m = new AtomicBoolean(false);
        this.f27384n = new AtomicBoolean(false);
        this.f27388r = "";
    }

    public static /* synthetic */ void d(E e10, AiDiagnosticLevel aiDiagnosticLevel, String str, String str2, InterfaceC1473v interfaceC1473v, int i3) {
        e10.c(aiDiagnosticLevel, str, str2, (i3 & 8) != 0 ? null : interfaceC1473v, (i3 & 16) == 0 ? "tts" : null, null);
    }

    public static com.ugreen.aiaudio.contract.G j(String str) {
        com.ugreen.aiaudio.contract.G gA = com.ugreen.aiaudio.contract.A.a(str);
        if (gA instanceof com.ugreen.aiaudio.contract.F) {
            Object obj = o.f27433a;
            return o.a(((X) ((com.ugreen.aiaudio.contract.F) gA).f26982a).f27038a);
        }
        if (gA instanceof com.ugreen.aiaudio.contract.E) {
            return gA;
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX WARN: Code duplicated, block: B:47:0x010f A[Catch: all -> 0x007e, TryCatch #1 {all -> 0x007e, blocks: (B:45:0x0109, B:47:0x010f, B:49:0x0117, B:54:0x011f, B:55:0x0137, B:57:0x013f, B:59:0x0147, B:61:0x014f, B:63:0x0157, B:65:0x015f, B:67:0x0169, B:68:0x018a, B:70:0x018e, B:72:0x01a1, B:73:0x01a6, B:74:0x01a7, B:75:0x01be, B:77:0x01c2, B:80:0x01d9, B:81:0x01de, B:24:0x0068, B:26:0x0070, B:29:0x0082, B:31:0x0086, B:32:0x0094, B:34:0x009e, B:35:0x00b8, B:37:0x00c0, B:39:0x00cc, B:40:0x00e2, B:41:0x00f0), top: B:86:0x0068 }] */
    /* JADX WARN: Code duplicated, block: B:49:0x0117 A[Catch: all -> 0x007e, TRY_LEAVE, TryCatch #1 {all -> 0x007e, blocks: (B:45:0x0109, B:47:0x010f, B:49:0x0117, B:54:0x011f, B:55:0x0137, B:57:0x013f, B:59:0x0147, B:61:0x014f, B:63:0x0157, B:65:0x015f, B:67:0x0169, B:68:0x018a, B:70:0x018e, B:72:0x01a1, B:73:0x01a6, B:74:0x01a7, B:75:0x01be, B:77:0x01c2, B:80:0x01d9, B:81:0x01de, B:24:0x0068, B:26:0x0070, B:29:0x0082, B:31:0x0086, B:32:0x0094, B:34:0x009e, B:35:0x00b8, B:37:0x00c0, B:39:0x00cc, B:40:0x00e2, B:41:0x00f0), top: B:86:0x0068 }] */
    /* JADX WARN: Code duplicated, block: B:51:0x011a  */
    /* JADX WARN: Code duplicated, block: B:54:0x011f A[Catch: all -> 0x007e, TRY_ENTER, TryCatch #1 {all -> 0x007e, blocks: (B:45:0x0109, B:47:0x010f, B:49:0x0117, B:54:0x011f, B:55:0x0137, B:57:0x013f, B:59:0x0147, B:61:0x014f, B:63:0x0157, B:65:0x015f, B:67:0x0169, B:68:0x018a, B:70:0x018e, B:72:0x01a1, B:73:0x01a6, B:74:0x01a7, B:75:0x01be, B:77:0x01c2, B:80:0x01d9, B:81:0x01de, B:24:0x0068, B:26:0x0070, B:29:0x0082, B:31:0x0086, B:32:0x0094, B:34:0x009e, B:35:0x00b8, B:37:0x00c0, B:39:0x00cc, B:40:0x00e2, B:41:0x00f0), top: B:86:0x0068 }] */
    /* JADX WARN: Code duplicated, block: B:55:0x0137 A[Catch: all -> 0x007e, TryCatch #1 {all -> 0x007e, blocks: (B:45:0x0109, B:47:0x010f, B:49:0x0117, B:54:0x011f, B:55:0x0137, B:57:0x013f, B:59:0x0147, B:61:0x014f, B:63:0x0157, B:65:0x015f, B:67:0x0169, B:68:0x018a, B:70:0x018e, B:72:0x01a1, B:73:0x01a6, B:74:0x01a7, B:75:0x01be, B:77:0x01c2, B:80:0x01d9, B:81:0x01de, B:24:0x0068, B:26:0x0070, B:29:0x0082, B:31:0x0086, B:32:0x0094, B:34:0x009e, B:35:0x00b8, B:37:0x00c0, B:39:0x00cc, B:40:0x00e2, B:41:0x00f0), top: B:86:0x0068 }] */
    /* JADX WARN: Code duplicated, block: B:74:0x01a7 A[Catch: all -> 0x007e, TryCatch #1 {all -> 0x007e, blocks: (B:45:0x0109, B:47:0x010f, B:49:0x0117, B:54:0x011f, B:55:0x0137, B:57:0x013f, B:59:0x0147, B:61:0x014f, B:63:0x0157, B:65:0x015f, B:67:0x0169, B:68:0x018a, B:70:0x018e, B:72:0x01a1, B:73:0x01a6, B:74:0x01a7, B:75:0x01be, B:77:0x01c2, B:80:0x01d9, B:81:0x01de, B:24:0x0068, B:26:0x0070, B:29:0x0082, B:31:0x0086, B:32:0x0094, B:34:0x009e, B:35:0x00b8, B:37:0x00c0, B:39:0x00cc, B:40:0x00e2, B:41:0x00f0), top: B:86:0x0068 }] */
    /* JADX WARN: Code duplicated, block: B:75:0x01be A[Catch: all -> 0x007e, TryCatch #1 {all -> 0x007e, blocks: (B:45:0x0109, B:47:0x010f, B:49:0x0117, B:54:0x011f, B:55:0x0137, B:57:0x013f, B:59:0x0147, B:61:0x014f, B:63:0x0157, B:65:0x015f, B:67:0x0169, B:68:0x018a, B:70:0x018e, B:72:0x01a1, B:73:0x01a6, B:74:0x01a7, B:75:0x01be, B:77:0x01c2, B:80:0x01d9, B:81:0x01de, B:24:0x0068, B:26:0x0070, B:29:0x0082, B:31:0x0086, B:32:0x0094, B:34:0x009e, B:35:0x00b8, B:37:0x00c0, B:39:0x00cc, B:40:0x00e2, B:41:0x00f0), top: B:86:0x0068 }] */
    /* JADX WARN: Code duplicated, block: B:77:0x01c2 A[Catch: all -> 0x007e, TRY_LEAVE, TryCatch #1 {all -> 0x007e, blocks: (B:45:0x0109, B:47:0x010f, B:49:0x0117, B:54:0x011f, B:55:0x0137, B:57:0x013f, B:59:0x0147, B:61:0x014f, B:63:0x0157, B:65:0x015f, B:67:0x0169, B:68:0x018a, B:70:0x018e, B:72:0x01a1, B:73:0x01a6, B:74:0x01a7, B:75:0x01be, B:77:0x01c2, B:80:0x01d9, B:81:0x01de, B:24:0x0068, B:26:0x0070, B:29:0x0082, B:31:0x0086, B:32:0x0094, B:34:0x009e, B:35:0x00b8, B:37:0x00c0, B:39:0x00cc, B:40:0x00e2, B:41:0x00f0), top: B:86:0x0068 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:80:0x01d9 A[Catch: all -> 0x007e, TRY_ENTER, TryCatch #1 {all -> 0x007e, blocks: (B:45:0x0109, B:47:0x010f, B:49:0x0117, B:54:0x011f, B:55:0x0137, B:57:0x013f, B:59:0x0147, B:61:0x014f, B:63:0x0157, B:65:0x015f, B:67:0x0169, B:68:0x018a, B:70:0x018e, B:72:0x01a1, B:73:0x01a6, B:74:0x01a7, B:75:0x01be, B:77:0x01c2, B:80:0x01d9, B:81:0x01de, B:24:0x0068, B:26:0x0070, B:29:0x0082, B:31:0x0086, B:32:0x0094, B:34:0x009e, B:35:0x00b8, B:37:0x00c0, B:39:0x00cc, B:40:0x00e2, B:41:0x00f0), top: B:86:0x0068 }] */
    public final Object a(C1440e c1440e, ContinuationImpl continuationImpl) throws Throwable {
        SparkChainSdkRuntime$authenticate$1 sparkChainSdkRuntime$authenticate$1;
        C1440e c1440e2;
        kotlinx.coroutines.sync.a aVar;
        kotlinx.coroutines.sync.a aVar2;
        C1440e c1440e3;
        com.ugreen.aiaudio.contract.G e10;
        Object obj;
        D0 d10;
        if (continuationImpl instanceof SparkChainSdkRuntime$authenticate$1) {
            sparkChainSdkRuntime$authenticate$1 = (SparkChainSdkRuntime$authenticate$1) continuationImpl;
            int i3 = sparkChainSdkRuntime$authenticate$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                sparkChainSdkRuntime$authenticate$1.label = i3 - Integer.MIN_VALUE;
            } else {
                sparkChainSdkRuntime$authenticate$1 = new SparkChainSdkRuntime$authenticate$1(this, continuationImpl);
            }
        } else {
            sparkChainSdkRuntime$authenticate$1 = new SparkChainSdkRuntime$authenticate$1(this, continuationImpl);
        }
        Object objD = sparkChainSdkRuntime$authenticate$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = sparkChainSdkRuntime$authenticate$1.label;
        try {
            if (i10 == 0) {
                kotlin.f.b(objD);
                kotlinx.coroutines.sync.d dVar = this.j;
                sparkChainSdkRuntime$authenticate$1.L$0 = c1440e;
                sparkChainSdkRuntime$authenticate$1.L$1 = dVar;
                sparkChainSdkRuntime$authenticate$1.label = 1;
                if (dVar.c(sparkChainSdkRuntime$authenticate$1) != coroutineSingletons) {
                    c1440e2 = c1440e;
                    aVar = dVar;
                }
                return coroutineSingletons;
            }
            if (i10 != 1) {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                aVar2 = (kotlinx.coroutines.sync.a) sparkChainSdkRuntime$authenticate$1.L$1;
                c1440e3 = (C1440e) sparkChainSdkRuntime$authenticate$1.L$0;
                try {
                    kotlin.f.b(objD);
                    aVar = aVar2;
                    e10 = (com.ugreen.aiaudio.contract.G) objD;
                    if (e10 instanceof com.ugreen.aiaudio.contract.F) {
                        obj = ((com.ugreen.aiaudio.contract.F) e10).f26982a;
                        if (obj instanceof D0) {
                            d10 = (D0) obj;
                        } else {
                            d10 = null;
                        }
                        if (d10 == null) {
                            C1458n c1458n = new C1458n("SparkChain credential is invalid");
                            d(this, AiDiagnosticLevel.ERROR, "AI_SPARKCHAIN_AUTH", "credential_type_mismatch", c1458n, 48);
                            e10 = new com.ugreen.aiaudio.contract.E(c1458n);
                        } else if (!kotlin.text.q.N0(d10.f26973a) || kotlin.text.q.N0(d10.f26974b) || kotlin.text.q.N0(d10.c) || kotlin.text.q.N0(d10.f26975d) || kotlin.text.q.N0(d10.f26976e)) {
                            C1458n c1458n2 = new C1458n("SparkChain credential is invalid");
                            d(this, AiDiagnosticLevel.ERROR, "AI_SPARKCHAIN_AUTH", "credential_field_missing", c1458n2, 48);
                            e10 = new com.ugreen.aiaudio.contract.E(c1458n2);
                        } else {
                            com.ugreen.aiaudio.contract.G gA = this.f27374a.a(d10);
                            if (gA instanceof com.ugreen.aiaudio.contract.F) {
                                this.f27386p = c1440e3.f27052b;
                                this.f27387q = c1440e3.c.f27056a;
                                this.f27388r = d10.f26976e;
                                this.f27384n.set(true);
                                d(this, AiDiagnosticLevel.INFO, "AI_SPARKCHAIN_AUTH", "authenticated", null, 56);
                            } else {
                                if (!(gA instanceof com.ugreen.aiaudio.contract.E)) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                d(this, AiDiagnosticLevel.ERROR, "AI_SPARKCHAIN_AUTH", "sdk_init_failed", ((com.ugreen.aiaudio.contract.E) gA).f26980a, 48);
                            }
                            e10 = gA;
                        }
                    } else {
                        if (e10 instanceof com.ugreen.aiaudio.contract.E) {
                            throw new NoWhenBranchMatchedException();
                        }
                        d(this, AiDiagnosticLevel.ERROR, "AI_SPARKCHAIN_AUTH", "credential_failed", ((com.ugreen.aiaudio.contract.E) e10).f26980a, 48);
                    }
                    ((kotlinx.coroutines.sync.d) aVar).e(null);
                    return e10;
                } catch (Throwable th) {
                    th = th;
                    ((kotlinx.coroutines.sync.d) aVar2).e(null);
                    throw th;
                }
            }
            kotlinx.coroutines.sync.a aVar3 = (kotlinx.coroutines.sync.a) sparkChainSdkRuntime$authenticate$1.L$1;
            C1440e c1440e4 = (C1440e) sparkChainSdkRuntime$authenticate$1.L$0;
            kotlin.f.b(objD);
            aVar = aVar3;
            c1440e2 = c1440e4;
            if (this.f27383m.get()) {
                e10 = new com.ugreen.aiaudio.contract.E(new com.ugreen.aiaudio.contract.r("SparkChain runtime is released"));
            } else if (this.f27385o == null) {
                e10 = new com.ugreen.aiaudio.contract.E(new com.ugreen.aiaudio.contract.r("SparkChain adapter is not configured"));
            } else {
                String str = c1440e2.f27051a;
                String str2 = O.f27015b;
                if (!kotlin.jvm.internal.h.b(str, str2)) {
                    e10 = new com.ugreen.aiaudio.contract.E(new C1464q("SparkChain auth received " + c1440e2.f27051a));
                } else {
                    if (!this.f27384n.get()) {
                        com.ugreen.iot.utils.o oVar = this.f27375b;
                        C1436c c1436c = new C1436c(str2, c1440e2.f27052b, c1440e2.c);
                        sparkChainSdkRuntime$authenticate$1.L$0 = c1440e2;
                        sparkChainSdkRuntime$authenticate$1.L$1 = aVar;
                        sparkChainSdkRuntime$authenticate$1.label = 2;
                        objD = oVar.d(c1436c, sparkChainSdkRuntime$authenticate$1);
                        if (objD != coroutineSingletons) {
                            c1440e3 = c1440e2;
                            e10 = (com.ugreen.aiaudio.contract.G) objD;
                            if (e10 instanceof com.ugreen.aiaudio.contract.F) {
                                obj = ((com.ugreen.aiaudio.contract.F) e10).f26982a;
                                if (obj instanceof D0) {
                                    d10 = (D0) obj;
                                } else {
                                    d10 = null;
                                }
                                if (d10 == null) {
                                    C1458n c1458n3 = new C1458n("SparkChain credential is invalid");
                                    d(this, AiDiagnosticLevel.ERROR, "AI_SPARKCHAIN_AUTH", "credential_type_mismatch", c1458n3, 48);
                                    e10 = new com.ugreen.aiaudio.contract.E(c1458n3);
                                } else if (kotlin.text.q.N0(d10.f26973a)) {
                                    C1458n c1458n4 = new C1458n("SparkChain credential is invalid");
                                    d(this, AiDiagnosticLevel.ERROR, "AI_SPARKCHAIN_AUTH", "credential_field_missing", c1458n4, 48);
                                    e10 = new com.ugreen.aiaudio.contract.E(c1458n4);
                                } else {
                                    C1458n c1458n5 = new C1458n("SparkChain credential is invalid");
                                    d(this, AiDiagnosticLevel.ERROR, "AI_SPARKCHAIN_AUTH", "credential_field_missing", c1458n5, 48);
                                    e10 = new com.ugreen.aiaudio.contract.E(c1458n5);
                                }
                            } else {
                                if (e10 instanceof com.ugreen.aiaudio.contract.E) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                d(this, AiDiagnosticLevel.ERROR, "AI_SPARKCHAIN_AUTH", "credential_failed", ((com.ugreen.aiaudio.contract.E) e10).f26980a, 48);
                            }
                        }
                        return coroutineSingletons;
                    }
                    if (kotlin.jvm.internal.h.b(this.f27387q, c1440e2.c.f27056a)) {
                        d(this, AiDiagnosticLevel.INFO, "AI_SPARKCHAIN_AUTH", "already_authenticated", null, 56);
                        e10 = new com.ugreen.aiaudio.contract.F(kotlin.m.f33901a);
                    } else {
                        e10 = new com.ugreen.aiaudio.contract.E(new com.ugreen.aiaudio.contract.r("SparkChain device changed; configure a new adapter cycle"));
                    }
                }
            }
            ((kotlinx.coroutines.sync.d) aVar).e(null);
            return e10;
        } catch (Throwable th2) {
            th = th2;
            aVar2 = aVar;
            ((kotlinx.coroutines.sync.d) aVar2).e(null);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public final Object b(C1434b c1434b, ContinuationImpl continuationImpl) {
        SparkChainSdkRuntime$initialize$1 sparkChainSdkRuntime$initialize$1;
        kotlinx.coroutines.sync.d dVar;
        kotlinx.coroutines.sync.a aVar;
        Object f10;
        if (continuationImpl instanceof SparkChainSdkRuntime$initialize$1) {
            sparkChainSdkRuntime$initialize$1 = (SparkChainSdkRuntime$initialize$1) continuationImpl;
            int i3 = sparkChainSdkRuntime$initialize$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                sparkChainSdkRuntime$initialize$1.label = i3 - Integer.MIN_VALUE;
            } else {
                sparkChainSdkRuntime$initialize$1 = new SparkChainSdkRuntime$initialize$1(this, continuationImpl);
            }
        } else {
            sparkChainSdkRuntime$initialize$1 = new SparkChainSdkRuntime$initialize$1(this, continuationImpl);
        }
        Object obj = sparkChainSdkRuntime$initialize$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = sparkChainSdkRuntime$initialize$1.label;
        if (i10 == 0) {
            kotlin.f.b(obj);
            dVar = this.j;
            sparkChainSdkRuntime$initialize$1.L$0 = c1434b;
            sparkChainSdkRuntime$initialize$1.L$1 = dVar;
            sparkChainSdkRuntime$initialize$1.label = 1;
            if (dVar.c(sparkChainSdkRuntime$initialize$1) == coroutineSingletons) {
                aVar = dVar;
                return coroutineSingletons;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlinx.coroutines.sync.a aVar2 = (kotlinx.coroutines.sync.a) sparkChainSdkRuntime$initialize$1.L$1;
            C1434b c1434b2 = (C1434b) sparkChainSdkRuntime$initialize$1.L$0;
            kotlin.f.b(obj);
            aVar = aVar2;
            c1434b = c1434b2;
        }
        aVar = dVar;
        try {
            if (this.f27383m.get()) {
                f10 = new com.ugreen.aiaudio.contract.E(new com.ugreen.aiaudio.contract.r("SparkChain runtime is released"));
            } else if (kotlin.jvm.internal.h.b(c1434b.f27044a, O.f27015b)) {
                this.f27385o = c1434b;
                d(this, AiDiagnosticLevel.INFO, "AI_SPARKCHAIN_SESSION", "configured", null, 56);
                f10 = new com.ugreen.aiaudio.contract.F(kotlin.m.f33901a);
            } else {
                f10 = new com.ugreen.aiaudio.contract.E(new C1464q("SparkChain runtime received " + c1434b.f27044a));
            }
            return f10;
        } finally {
            ((kotlinx.coroutines.sync.d) aVar).e(null);
        }
    }

    public final void c(AiDiagnosticLevel aiDiagnosticLevel, String str, String str2, InterfaceC1473v interfaceC1473v, String str3, String str4) {
        String str5 = O.f27015b;
        String simpleName = interfaceC1473v != null ? interfaceC1473v.getClass().getSimpleName() : null;
        C1471u c1471u = interfaceC1473v instanceof C1471u ? (C1471u) interfaceC1473v : null;
        this.f27380h.a(new C1454l(str, aiDiagnosticLevel, str5, str3, str4, simpleName, c1471u != null ? c1471u.f27098a : null, str2));
    }

    public final void e(AiDiagnosticLevel level, String detail, String str, String str2, InterfaceC1473v interfaceC1473v) {
        kotlin.jvm.internal.h.g(level, "level");
        kotlin.jvm.internal.h.g(detail, "detail");
        c(level, "AI_SPARKCHAIN_SESSION", detail, interfaceC1473v, str, str2);
    }

    public final com.ugreen.aiaudio.contract.G f(B0 request, q qVar) {
        String strC;
        Object objM708constructorimpl;
        kotlin.jvm.internal.h.g(request, "request");
        Object obj = o.f27433a;
        String strC2 = o.c(request.f26967d);
        if (strC2 == null) {
            return new com.ugreen.aiaudio.contract.E(new C1464q("SparkChain recording source language is unsupported"));
        }
        if (request.f26965a == 1) {
            strC = strC2;
        } else {
            strC = o.c(request.f26968e);
            if (strC == null) {
                return new com.ugreen.aiaudio.contract.E(new C1464q("SparkChain translation target language is unsupported"));
            }
        }
        if (!strC2.equals("cn") && !strC.equals("cn")) {
            strC = "cn";
        }
        C1492j c1492j = this.f27374a;
        String abilityId = this.f27388r;
        c1492j.getClass();
        kotlin.jvm.internal.h.g(abilityId, "abilityId");
        if (!c1492j.f27422b.get()) {
            return new com.ugreen.aiaudio.contract.E(new com.ugreen.aiaudio.contract.r("SparkChain SDK is not authenticated"));
        }
        try {
            RTASR rtasr = new RTASR(abilityId);
            AtomicBoolean atomicBoolean = new AtomicBoolean(true);
            rtasr.transType("normal");
            rtasr.transStrategy(2);
            rtasr.lang(strC2);
            rtasr.targetLang(strC);
            rtasr.registerCallbacks(new C1488f(atomicBoolean, qVar));
            int iStart = rtasr.start("0");
            if (iStart == 0) {
                objM708constructorimpl = Result.m708constructorimpl(new C1487e(rtasr, atomicBoolean));
                Throwable thM711exceptionOrNullimpl = Result.m711exceptionOrNullimpl(objM708constructorimpl);
                return thM711exceptionOrNullimpl == null ? new com.ugreen.aiaudio.contract.F((C1487e) objM708constructorimpl) : kotlin.reflect.full.a.e(kotlin.reflect.full.a.d(thM711exceptionOrNullimpl.getMessage()), "SparkChain RTASR start failed");
            }
            throw new IllegalStateException(("SparkChain RTASR start failed: " + iStart).toString());
        } catch (Throwable th) {
            objM708constructorimpl = Result.m708constructorimpl(kotlin.f.a(th));
        }
    }

    public final com.ugreen.aiaudio.contract.G g(B0 request) {
        AiAudioInputPreset inputPreset;
        AiAudioRoute aiAudioRoute;
        Object objM708constructorimpl;
        com.ugreen.aiaudio.platform.android.d dVar;
        kotlin.jvm.internal.h.g(request, "request");
        com.ugreen.aiisolate.e eVar = this.f27379g;
        AiAudioSource source = request.f26966b;
        eVar.getClass();
        kotlin.jvm.internal.h.g(source, "source");
        AudioSourceHelper audioSourceHelper = AudioSourceHelper.INSTANCE;
        Context appContext = eVar.f27489a;
        kotlin.jvm.internal.h.f(appContext, "appContext");
        if (audioSourceHelper.isHarmonyOs4(appContext)) {
            inputPreset = AiAudioInputPreset.MICROPHONE;
        } else {
            inputPreset = source == AiAudioSource.SYSTEM_AUDIO_ROUTE ? AiAudioInputPreset.VOICE_COMMUNICATION : AiAudioInputPreset.VOICE_RECOGNITION;
        }
        float digitalGain = audioSourceHelper.getDigitalGain(appContext);
        kotlin.jvm.internal.h.g(inputPreset, "inputPreset");
        int i3 = C.f27371a[request.f26966b.ordinal()];
        if (i3 == 1) {
            aiAudioRoute = AiAudioRoute.PHONE;
        } else {
            if (i3 != 2) {
                if (i3 == 3) {
                    return new com.ugreen.aiaudio.contract.E(new C1464q("External PCM must not open Android capture"));
                }
                if (i3 == 4) {
                    return new com.ugreen.aiaudio.contract.E(new C1464q("SparkChain does not support DEVICE_TRANSPORT audio source"));
                }
                throw new NoWhenBranchMatchedException();
            }
            aiAudioRoute = AiAudioRoute.BLUETOOTH;
        }
        D1.e eVar2 = this.c;
        Y y6 = new Y(aiAudioRoute, digitalGain, inputPreset);
        eVar2.getClass();
        if (((AtomicBoolean) eVar2.f803e).get()) {
            return new com.ugreen.aiaudio.contract.E(new com.ugreen.aiaudio.contract.r("AndroidAudioRuntime is released"));
        }
        F7.c cVar = (F7.c) eVar2.f801b;
        Context appContext2 = (Context) eVar2.c;
        kotlin.jvm.internal.h.f(appContext2, "appContext");
        if (!((Boolean) cVar.invoke(appContext2)).booleanValue()) {
            return new com.ugreen.aiaudio.contract.E(new C1467s());
        }
        try {
            Set resources = (Set) eVar2.f802d;
            kotlin.jvm.internal.h.f(resources, "resources");
            synchronized (resources) {
                if (((AtomicBoolean) eVar2.f803e).get()) {
                    throw new IllegalStateException("AndroidAudioRuntime is released");
                }
                Context appContext3 = (Context) eVar2.c;
                kotlin.jvm.internal.h.f(appContext3, "appContext");
                dVar = new com.ugreen.aiaudio.platform.android.d(appContext3, y6, new com.ugreen.aiaudio.platform.android.w(eVar2, 1));
                ((Set) eVar2.f802d).add(dVar);
            }
            objM708constructorimpl = Result.m708constructorimpl(dVar);
        } catch (Throwable th) {
            objM708constructorimpl = Result.m708constructorimpl(kotlin.f.a(th));
        }
        Throwable thM711exceptionOrNullimpl = Result.m711exceptionOrNullimpl(objM708constructorimpl);
        if (thM711exceptionOrNullimpl == null) {
            return new com.ugreen.aiaudio.contract.F((com.ugreen.aiaudio.platform.android.d) objM708constructorimpl);
        }
        String message = thM711exceptionOrNullimpl.getMessage();
        if (message == null) {
            message = "Unable to open AudioRecord";
        }
        return new com.ugreen.aiaudio.contract.E(new C1456m(message));
    }

    public final com.ugreen.aiaudio.contract.G h(String str, P user) {
        Object objM708constructorimpl;
        kotlin.jvm.internal.h.g(user, "user");
        com.ugreen.aiisolate.e eVar = this.f27378f;
        eVar.getClass();
        String str2 = new SimpleDateFormat("yyyyMMdd-HHmmssSSS", Locale.US).format(new Date());
        Context context = eVar.f27489a;
        File externalFilesDir = context.getExternalFilesDir(null);
        if (externalFilesDir == null) {
            externalFilesDir = context.getFilesDir();
        }
        File file = new File(externalFilesDir, D0.c.k("Records/", user.f27017a));
        com.ugreen.aiaudio.contract.G f10 = (file.exists() || file.mkdirs()) ? new com.ugreen.aiaudio.contract.F(new File(file, androidx.compose.foundation.text.o.m(str2, PictureMimeType.WAV)).getAbsolutePath()) : new com.ugreen.aiaudio.contract.E(new C1456m("SparkChain recording directory is unavailable"));
        if (f10 instanceof com.ugreen.aiaudio.contract.E) {
            return f10;
        }
        if (!(f10 instanceof com.ugreen.aiaudio.contract.F)) {
            throw new NoWhenBranchMatchedException();
        }
        Object obj = ((com.ugreen.aiaudio.contract.F) f10).f26982a;
        if (kotlin.text.q.N0((CharSequence) obj)) {
            return new com.ugreen.aiaudio.contract.E(new C1464q("SparkChain WAV path is blank"));
        }
        String outputPath = (String) obj;
        kotlin.jvm.internal.h.g(outputPath, "outputPath");
        this.f27377e.getClass();
        try {
            objM708constructorimpl = Result.m708constructorimpl(new com.ugreen.aiaudio.platform.android.A(new P1.c(new File(outputPath), 1)));
        } catch (Throwable th) {
            objM708constructorimpl = Result.m708constructorimpl(kotlin.f.a(th));
        }
        Throwable thM711exceptionOrNullimpl = Result.m711exceptionOrNullimpl(objM708constructorimpl);
        if (thM711exceptionOrNullimpl == null) {
            return new com.ugreen.aiaudio.contract.F((com.ugreen.aiaudio.platform.android.A) objM708constructorimpl);
        }
        String message = thM711exceptionOrNullimpl.getMessage();
        if (message == null) {
            message = "Unable to open WAV sink";
        }
        return new com.ugreen.aiaudio.contract.E(new C1456m(message));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public final Object i(Continuation continuation) throws Throwable {
        SparkChainSdkRuntime$release$1 sparkChainSdkRuntime$release$1;
        kotlinx.coroutines.sync.a aVar;
        Object next;
        Object f10;
        kotlin.m mVar = kotlin.m.f33901a;
        if (continuation instanceof SparkChainSdkRuntime$release$1) {
            sparkChainSdkRuntime$release$1 = (SparkChainSdkRuntime$release$1) continuation;
            int i3 = sparkChainSdkRuntime$release$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                sparkChainSdkRuntime$release$1.label = i3 - Integer.MIN_VALUE;
            } else {
                sparkChainSdkRuntime$release$1 = new SparkChainSdkRuntime$release$1(this, continuation);
            }
        } else {
            sparkChainSdkRuntime$release$1 = new SparkChainSdkRuntime$release$1(this, continuation);
        }
        Object obj = sparkChainSdkRuntime$release$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = sparkChainSdkRuntime$release$1.label;
        if (i10 == 0) {
            kotlin.f.b(obj);
            kotlinx.coroutines.sync.d dVar = this.j;
            sparkChainSdkRuntime$release$1.L$0 = dVar;
            sparkChainSdkRuntime$release$1.label = 1;
            if (dVar.c(sparkChainSdkRuntime$release$1) == coroutineSingletons) {
                return coroutineSingletons;
            }
            aVar = dVar;
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            aVar = (kotlinx.coroutines.sync.a) sparkChainSdkRuntime$release$1.L$0;
            kotlin.f.b(obj);
        }
        try {
            try {
                if (this.f27383m.compareAndSet(false, true)) {
                    kotlinx.coroutines.D.i(this.f27381i, null);
                    com.ugreen.aiaudio.contract.G gB = this.f27374a.b();
                    com.ugreen.aiaudio.contract.G gL = this.c.L();
                    this.f27384n.set(false);
                    this.f27386p = null;
                    this.f27387q = null;
                    this.f27388r = "";
                    Iterator it = kotlin.collections.t.b0(gB, gL).iterator();
                    do {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                    } while (!(((com.ugreen.aiaudio.contract.G) next) instanceof com.ugreen.aiaudio.contract.E));
                    f10 = (com.ugreen.aiaudio.contract.G) next;
                    if (f10 == null) {
                        f10 = new com.ugreen.aiaudio.contract.F(mVar);
                    }
                } else {
                    d(this, AiDiagnosticLevel.WARN, "AI_SPARKCHAIN_SESSION", "release_repeated", null, 56);
                    f10 = new com.ugreen.aiaudio.contract.F(mVar);
                }
                ((kotlinx.coroutines.sync.d) aVar).e(null);
                return f10;
            } catch (Throwable th) {
                th = th;
                ((kotlinx.coroutines.sync.d) aVar).e(null);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00e3, code lost:
    
        if (r11 == r1) goto L38;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object k(java.lang.String r9, java.lang.String r10, kotlin.coroutines.jvm.internal.ContinuationImpl r11) {
        /*
            Method dump skipped, instruction units count: 262
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ugreen.aiaudio.vendor.sparkchain.E.k(java.lang.String, java.lang.String, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    public final Object l(String text, String sourceLanguage, String targetLanguage, Continuation continuation) {
        Object objM708constructorimpl;
        Object f10;
        C2122k c2122k = new C2122k(1, J.c.J(continuation));
        c2122k.r();
        AtomicReference atomicReference = new AtomicReference();
        q qVar = new q(c2122k);
        C1492j c1492j = this.f27374a;
        c1492j.getClass();
        kotlin.jvm.internal.h.g(text, "text");
        kotlin.jvm.internal.h.g(sourceLanguage, "sourceLanguage");
        kotlin.jvm.internal.h.g(targetLanguage, "targetLanguage");
        if (c1492j.f27422b.get()) {
            try {
                ITS its = new ITS(TransType.ITRANS);
                final AtomicBoolean atomicBoolean = new AtomicBoolean(true);
                its.fromlanguage(sourceLanguage);
                its.tolanguage(targetLanguage);
                its.registerCallbacks(new C1491i(atomicBoolean, qVar));
                int iArun = its.arun(text, "sparkchain_translation");
                if (iArun != 0) {
                    throw new IllegalStateException(("SparkChain ITS start failed: " + iArun).toString());
                }
                objM708constructorimpl = Result.m708constructorimpl(new p() { // from class: com.ugreen.aiaudio.vendor.sparkchain.d
                    @Override // com.ugreen.aiaudio.vendor.sparkchain.p
                    public final com.ugreen.aiaudio.contract.G cancel() {
                        atomicBoolean.set(false);
                        return new com.ugreen.aiaudio.contract.F(kotlin.m.f33901a);
                    }
                });
                Throwable thM711exceptionOrNullimpl = Result.m711exceptionOrNullimpl(objM708constructorimpl);
                f10 = thM711exceptionOrNullimpl == null ? new com.ugreen.aiaudio.contract.F((p) objM708constructorimpl) : kotlin.reflect.full.a.e(kotlin.reflect.full.a.d(thM711exceptionOrNullimpl.getMessage()), "SparkChain ITS start failed");
            } catch (Throwable th) {
                objM708constructorimpl = Result.m708constructorimpl(kotlin.f.a(th));
            }
        } else {
            f10 = new com.ugreen.aiaudio.contract.E(new com.ugreen.aiaudio.contract.r("SparkChain SDK is not authenticated"));
        }
        if (f10 instanceof com.ugreen.aiaudio.contract.E) {
            if (c2122k.w()) {
                c2122k.resumeWith(Result.m708constructorimpl(f10));
            }
        } else {
            if (!(f10 instanceof com.ugreen.aiaudio.contract.F)) {
                throw new NoWhenBranchMatchedException();
            }
            Object obj = ((com.ugreen.aiaudio.contract.F) f10).f26982a;
            atomicReference.set(obj);
            if (!c2122k.w()) {
                ((p) obj).cancel();
            }
        }
        c2122k.t(new D(atomicReference, 1));
        Object objQ = c2122k.q();
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        return objQ;
    }

    /* JADX WARN: Code duplicated, block: B:70:0x0156  */
    /* JADX WARN: Code duplicated, block: B:72:0x016e A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:73:0x016f  */
    /* JADX WARN: Code duplicated, block: B:77:0x017b  */
    /* JADX WARN: Code duplicated, block: B:79:0x017f  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:73:0x016f -> B:74:0x0174). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object m(com.ugreen.aiaudio.contract.V0 r18, kotlin.coroutines.jvm.internal.ContinuationImpl r19) {
        /*
            Method dump skipped, instruction units count: 404
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ugreen.aiaudio.vendor.sparkchain.E.m(com.ugreen.aiaudio.contract.V0, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:57:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:58:0x00ed A[Catch: all -> 0x005b, TryCatch #2 {all -> 0x005b, blocks: (B:25:0x0056, B:55:0x00e6, B:58:0x00ed, B:60:0x00f1, B:63:0x00fb, B:69:0x0114, B:70:0x0119), top: B:92:0x0056 }] */
    /* JADX WARN: Code duplicated, block: B:60:0x00f1 A[Catch: all -> 0x005b, TryCatch #2 {all -> 0x005b, blocks: (B:25:0x0056, B:55:0x00e6, B:58:0x00ed, B:60:0x00f1, B:63:0x00fb, B:69:0x0114, B:70:0x0119), top: B:92:0x0056 }] */
    /* JADX WARN: Code duplicated, block: B:63:0x00fb A[Catch: all -> 0x005b, TRY_LEAVE, TryCatch #2 {all -> 0x005b, blocks: (B:25:0x0056, B:55:0x00e6, B:58:0x00ed, B:60:0x00f1, B:63:0x00fb, B:69:0x0114, B:70:0x0119), top: B:92:0x0056 }] */
    /* JADX WARN: Code duplicated, block: B:66:0x010e  */
    /* JADX WARN: Code duplicated, block: B:69:0x0114 A[Catch: all -> 0x005b, TRY_ENTER, TryCatch #2 {all -> 0x005b, blocks: (B:25:0x0056, B:55:0x00e6, B:58:0x00ed, B:60:0x00f1, B:63:0x00fb, B:69:0x0114, B:70:0x0119), top: B:92:0x0056 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [com.ugreen.aiaudio.vendor.sparkchain.E] */
    /* JADX WARN: Type inference failed for: r12v0, types: [java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v21 */
    /* JADX WARN: Type inference failed for: r12v25 */
    /* JADX WARN: Type inference failed for: r12v3, types: [java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r12v35 */
    /* JADX WARN: Type inference failed for: r12v4 */
    public final Object n(String str, String str2, String str3, ContinuationImpl continuationImpl) throws Throwable {
        SparkChainSdkRuntime$translateText$1 sparkChainSdkRuntime$translateText$1;
        kotlinx.coroutines.sync.d dVar;
        kotlinx.coroutines.sync.a aVar;
        ?? r12;
        com.ugreen.aiaudio.contract.G gB;
        kotlinx.coroutines.sync.a aVar2;
        kotlinx.coroutines.sync.a aVar3;
        String str4;
        com.ugreen.aiaudio.contract.G g3;
        kotlinx.coroutines.sync.a aVar4;
        kotlinx.coroutines.sync.a aVar5;
        com.ugreen.aiaudio.contract.G g10;
        kotlinx.coroutines.sync.a aVar6;
        if (continuationImpl instanceof SparkChainSdkRuntime$translateText$1) {
            sparkChainSdkRuntime$translateText$1 = (SparkChainSdkRuntime$translateText$1) continuationImpl;
            int i3 = sparkChainSdkRuntime$translateText$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                sparkChainSdkRuntime$translateText$1.label = i3 - Integer.MIN_VALUE;
            } else {
                sparkChainSdkRuntime$translateText$1 = new SparkChainSdkRuntime$translateText$1(this, continuationImpl);
            }
        } else {
            sparkChainSdkRuntime$translateText$1 = new SparkChainSdkRuntime$translateText$1(this, continuationImpl);
        }
        Object objL = sparkChainSdkRuntime$translateText$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = sparkChainSdkRuntime$translateText$1.label;
        try {
            try {
                if (i10 == 0) {
                    kotlin.f.b(objL);
                    sparkChainSdkRuntime$translateText$1.L$0 = str;
                    sparkChainSdkRuntime$translateText$1.L$1 = str2;
                    sparkChainSdkRuntime$translateText$1.L$2 = str3;
                    dVar = this.k;
                    sparkChainSdkRuntime$translateText$1.L$3 = dVar;
                    sparkChainSdkRuntime$translateText$1.label = 1;
                    if (dVar.c(sparkChainSdkRuntime$translateText$1) != coroutineSingletons) {
                    }
                    r12 = str;
                    aVar = dVar;
                    return coroutineSingletons;
                }
                if (i10 != 1) {
                    if (i10 == 2) {
                        str4 = (String) sparkChainSdkRuntime$translateText$1.L$1;
                        kotlinx.coroutines.sync.a aVar7 = (kotlinx.coroutines.sync.a) sparkChainSdkRuntime$translateText$1.L$0;
                        try {
                            kotlin.f.b(objL);
                            aVar3 = aVar7;
                            g3 = (com.ugreen.aiaudio.contract.G) objL;
                            if (!(g3 instanceof com.ugreen.aiaudio.contract.E)) {
                                if (g3 instanceof com.ugreen.aiaudio.contract.F) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                if (kotlin.jvm.internal.h.b(str4, "cn")) {
                                    String str5 = (String) ((com.ugreen.aiaudio.contract.F) g3).f26982a;
                                    sparkChainSdkRuntime$translateText$1.L$0 = aVar3;
                                    sparkChainSdkRuntime$translateText$1.L$1 = null;
                                    sparkChainSdkRuntime$translateText$1.label = 3;
                                    objL = l(str5, "cn", str4, sparkChainSdkRuntime$translateText$1);
                                    if (objL != coroutineSingletons) {
                                        aVar4 = aVar3;
                                    }
                                    r12 = str;
                                    aVar = dVar;
                                    return coroutineSingletons;
                                }
                                aVar5 = aVar;
                                ((kotlinx.coroutines.sync.d) aVar5).e(null);
                                return gB;
                            }
                            aVar5 = aVar3;
                            gB = g3;
                            aVar5 = aVar;
                            ((kotlinx.coroutines.sync.d) aVar5).e(null);
                            return gB;
                        } catch (Throwable th) {
                            th = th;
                            str = aVar7;
                            ((kotlinx.coroutines.sync.d) str).e(null);
                            throw th;
                        }
                    }
                    if (i10 != 3) {
                        if (i10 != 4) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        kotlinx.coroutines.sync.a aVar8 = (kotlinx.coroutines.sync.a) sparkChainSdkRuntime$translateText$1.L$0;
                        kotlin.f.b(objL);
                        aVar2 = aVar8;
                        g10 = (com.ugreen.aiaudio.contract.G) objL;
                        aVar6 = aVar2;
                        gB = g10;
                        aVar5 = aVar6;
                        aVar5 = aVar;
                        ((kotlinx.coroutines.sync.d) aVar5).e(null);
                        return gB;
                    }
                    kotlinx.coroutines.sync.a aVar9 = (kotlinx.coroutines.sync.a) sparkChainSdkRuntime$translateText$1.L$0;
                    kotlin.f.b(objL);
                    aVar4 = aVar9;
                    g10 = (com.ugreen.aiaudio.contract.G) objL;
                    aVar6 = aVar4;
                    gB = g10;
                    aVar5 = aVar6;
                    aVar5 = aVar;
                    ((kotlinx.coroutines.sync.d) aVar5).e(null);
                    return gB;
                }
                kotlinx.coroutines.sync.a aVar10 = (kotlinx.coroutines.sync.a) sparkChainSdkRuntime$translateText$1.L$3;
                str3 = (String) sparkChainSdkRuntime$translateText$1.L$2;
                str2 = (String) sparkChainSdkRuntime$translateText$1.L$1;
                String str6 = (String) sparkChainSdkRuntime$translateText$1.L$0;
                kotlin.f.b(objL);
                aVar = aVar10;
                r12 = str6;
                r12 = str;
                aVar = dVar;
                gB = o.b(str2);
                if (gB instanceof com.ugreen.aiaudio.contract.F) {
                    String str7 = (String) ((com.ugreen.aiaudio.contract.F) gB).f26982a;
                    com.ugreen.aiaudio.contract.G gB2 = o.b(str3);
                    if (gB2 instanceof com.ugreen.aiaudio.contract.F) {
                        String str8 = (String) ((com.ugreen.aiaudio.contract.F) gB2).f26982a;
                        if (kotlin.jvm.internal.h.b(str7, "cn_cantonese")) {
                            str7 = "yue";
                        }
                        if (kotlin.jvm.internal.h.b(str8, "cn_cantonese")) {
                            str8 = "yue";
                        }
                        if (!kotlin.jvm.internal.h.b(str7, str8)) {
                            if (kotlin.jvm.internal.h.b(str7, "cn")) {
                                sparkChainSdkRuntime$translateText$1.L$0 = aVar;
                                sparkChainSdkRuntime$translateText$1.L$1 = null;
                                sparkChainSdkRuntime$translateText$1.L$2 = null;
                                sparkChainSdkRuntime$translateText$1.L$3 = null;
                                sparkChainSdkRuntime$translateText$1.label = 4;
                                Object objL2 = l(r12, str7, str8, sparkChainSdkRuntime$translateText$1);
                                if (objL2 != coroutineSingletons) {
                                    kotlinx.coroutines.sync.a aVar11 = aVar;
                                    objL = objL2;
                                    aVar2 = aVar11;
                                    g10 = (com.ugreen.aiaudio.contract.G) objL;
                                    aVar6 = aVar2;
                                    gB = g10;
                                    aVar5 = aVar6;
                                }
                            } else {
                                sparkChainSdkRuntime$translateText$1.L$0 = aVar;
                                sparkChainSdkRuntime$translateText$1.L$1 = str8;
                                sparkChainSdkRuntime$translateText$1.L$2 = null;
                                sparkChainSdkRuntime$translateText$1.L$3 = null;
                                sparkChainSdkRuntime$translateText$1.label = 2;
                                Object objL3 = l(r12, str7, "cn", sparkChainSdkRuntime$translateText$1);
                                if (objL3 != coroutineSingletons) {
                                    aVar3 = aVar;
                                    objL = objL3;
                                    str4 = str8;
                                    g3 = (com.ugreen.aiaudio.contract.G) objL;
                                    if (!(g3 instanceof com.ugreen.aiaudio.contract.E)) {
                                        if (g3 instanceof com.ugreen.aiaudio.contract.F) {
                                            throw new NoWhenBranchMatchedException();
                                        }
                                        if (kotlin.jvm.internal.h.b(str4, "cn")) {
                                            String str9 = (String) ((com.ugreen.aiaudio.contract.F) g3).f26982a;
                                            sparkChainSdkRuntime$translateText$1.L$0 = aVar3;
                                            sparkChainSdkRuntime$translateText$1.L$1 = null;
                                            sparkChainSdkRuntime$translateText$1.label = 3;
                                            objL = l(str9, "cn", str4, sparkChainSdkRuntime$translateText$1);
                                            if (objL != coroutineSingletons) {
                                                aVar4 = aVar3;
                                                g10 = (com.ugreen.aiaudio.contract.G) objL;
                                                aVar6 = aVar4;
                                                gB = g10;
                                                aVar5 = aVar6;
                                            }
                                        }
                                    }
                                    aVar5 = aVar3;
                                    gB = g3;
                                }
                            }
                            r12 = str;
                            aVar = dVar;
                            return coroutineSingletons;
                        }
                        gB = new com.ugreen.aiaudio.contract.F(r12);
                        aVar5 = aVar;
                    } else {
                        if (!(gB2 instanceof com.ugreen.aiaudio.contract.E)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        gB = gB2;
                        aVar5 = aVar;
                    }
                } else if (!(gB instanceof com.ugreen.aiaudio.contract.E)) {
                    aVar5 = aVar;
                    throw new NoWhenBranchMatchedException();
                }
                aVar5 = aVar;
                ((kotlinx.coroutines.sync.d) aVar5).e(null);
                return gB;
            } catch (Throwable th2) {
                th = th2;
                str = aVar;
                ((kotlinx.coroutines.sync.d) str).e(null);
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }
}
