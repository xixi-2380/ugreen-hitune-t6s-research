package com.ugreen.rnmodule.ear.ai.isolate;

import android.content.Context;
import com.tencent.mars.xlog.Log;
import com.tencent.mmkv.MMKV;
import com.ugreen.aiaudio.contract.A;
import com.ugreen.aiaudio.contract.A0;
import com.ugreen.aiaudio.contract.AiAudioOutput;
import com.ugreen.aiaudio.contract.AiAudioSource;
import com.ugreen.aiaudio.contract.AiOperationCommand;
import com.ugreen.aiaudio.contract.AiVendorRecordingAssetType;
import com.ugreen.aiaudio.contract.B0;
import com.ugreen.aiaudio.contract.C1432a;
import com.ugreen.aiaudio.contract.C1445g0;
import com.ugreen.aiaudio.contract.C1457m0;
import com.ugreen.aiaudio.contract.C1458n;
import com.ugreen.aiaudio.contract.C1460o;
import com.ugreen.aiaudio.contract.C1464q;
import com.ugreen.aiaudio.contract.C1468s0;
import com.ugreen.aiaudio.contract.C1469t;
import com.ugreen.aiaudio.contract.C1470t0;
import com.ugreen.aiaudio.contract.C1472u0;
import com.ugreen.aiaudio.contract.C1474v0;
import com.ugreen.aiaudio.contract.C1476w0;
import com.ugreen.aiaudio.contract.D;
import com.ugreen.aiaudio.contract.E;
import com.ugreen.aiaudio.contract.F;
import com.ugreen.aiaudio.contract.G;
import com.ugreen.aiaudio.contract.InterfaceC1473v;
import com.ugreen.aiaudio.contract.J0;
import com.ugreen.aiaudio.contract.N;
import com.ugreen.aiaudio.contract.O;
import com.ugreen.aiaudio.contract.P0;
import com.ugreen.aiaudio.contract.S;
import com.ugreen.aiaudio.contract.T;
import com.ugreen.aiaudio.contract.V;
import com.ugreen.aiaudio.contract.V0;
import com.ugreen.aiaudio.contract.X;
import com.ugreen.aiaudio.contract.x0;
import com.ugreen.aiaudio.contract.y0;
import com.ugreen.aiaudio.contract.z0;
import com.ugreen.aiaudio.core.u;
import com.ugreen.data.UserInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.builders.ListBuilder;
import kotlin.collections.s;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.H0;
import kotlinx.coroutines.flow.InterfaceC2082i;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class c implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.ugreen.aiaudio.core.i f29460a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final e f29461b;
    public final Map c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final LinkedHashMap f29462d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Map f29463e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Map f29464f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Map f29465g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Set f29466h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Function2 f29467i;
    public final p j;
    public final com.ugreen.iot.utils.o k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public volatile String f29468l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public volatile com.ugreen.rnmodule.ear.ai.a f29469m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public volatile u f29470n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final AtomicReference f29471o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public volatile p116i9.a f29472p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public volatile boolean f29473q;

    public c(com.ugreen.aiaudio.core.i iVar, e eVar, Map map, LinkedHashMap linkedHashMap, LinkedHashMap linkedHashMap2, LinkedHashMap linkedHashMap3, LinkedHashMap linkedHashMap4, LinkedHashSet linkedHashSet) {
        com.ugreen.iot.utils.o oVar = com.ugreen.iot.utils.o.f29090a;
        p pVar = p.f29492a;
        this.f29460a = iVar;
        this.f29461b = eVar;
        this.c = map;
        this.f29462d = linkedHashMap;
        this.f29463e = linkedHashMap2;
        this.f29464f = linkedHashMap3;
        this.f29465g = linkedHashMap4;
        this.f29466h = linkedHashSet;
        this.f29467i = com.ugreen.aiisolate.b.f27472a;
        this.j = pVar;
        this.k = oVar;
        this.f29471o = new AtomicReference(null);
    }

    public static H0 D(InterfaceC1473v interfaceC1473v) {
        return new H0(new FacadeBackedIsolateAiProvider$validationFailure$1(interfaceC1473v, null));
    }

    public static H0 v(c cVar, D d10, Function2 function2) {
        return new H0(new FacadeBackedIsolateAiProvider$operationFlow$2(cVar, d10, function2, new com.ugreen.common.dbmigr.e(25), null));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object A(boolean z10, Continuation continuation) {
        FacadeBackedIsolateAiProvider$stopAiChat$1 facadeBackedIsolateAiProvider$stopAiChat$1;
        if (continuation instanceof FacadeBackedIsolateAiProvider$stopAiChat$1) {
            facadeBackedIsolateAiProvider$stopAiChat$1 = (FacadeBackedIsolateAiProvider$stopAiChat$1) continuation;
            int i3 = facadeBackedIsolateAiProvider$stopAiChat$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                facadeBackedIsolateAiProvider$stopAiChat$1.label = i3 - Integer.MIN_VALUE;
            } else {
                facadeBackedIsolateAiProvider$stopAiChat$1 = new FacadeBackedIsolateAiProvider$stopAiChat$1(this, continuation);
            }
        } else {
            facadeBackedIsolateAiProvider$stopAiChat$1 = new FacadeBackedIsolateAiProvider$stopAiChat$1(this, continuation);
        }
        Object obj = facadeBackedIsolateAiProvider$stopAiChat$1.result;
        Object obj2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = facadeBackedIsolateAiProvider$stopAiChat$1.label;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
            return ((Result) obj).getValue();
        }
        kotlin.f.b(obj);
        AiOperationCommand aiOperationCommand = AiOperationCommand.STOP;
        facadeBackedIsolateAiProvider$stopAiChat$1.label = 1;
        Object objO = o(aiOperationCommand, facadeBackedIsolateAiProvider$stopAiChat$1);
        return objO == obj2 ? obj2 : objO;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object B(int i3, int i10, Continuation continuation) {
        FacadeBackedIsolateAiProvider$stopRecording$1 facadeBackedIsolateAiProvider$stopRecording$1;
        if (continuation instanceof FacadeBackedIsolateAiProvider$stopRecording$1) {
            facadeBackedIsolateAiProvider$stopRecording$1 = (FacadeBackedIsolateAiProvider$stopRecording$1) continuation;
            int i11 = facadeBackedIsolateAiProvider$stopRecording$1.label;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                facadeBackedIsolateAiProvider$stopRecording$1.label = i11 - Integer.MIN_VALUE;
            } else {
                facadeBackedIsolateAiProvider$stopRecording$1 = new FacadeBackedIsolateAiProvider$stopRecording$1(this, continuation);
            }
        } else {
            facadeBackedIsolateAiProvider$stopRecording$1 = new FacadeBackedIsolateAiProvider$stopRecording$1(this, continuation);
        }
        Object obj = facadeBackedIsolateAiProvider$stopRecording$1.result;
        Object obj2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i12 = facadeBackedIsolateAiProvider$stopRecording$1.label;
        if (i12 != 0) {
            if (i12 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
            return ((Result) obj).getValue();
        }
        kotlin.f.b(obj);
        AtomicBoolean atomicBoolean = (AtomicBoolean) this.f29471o.get();
        if (atomicBoolean != null) {
            atomicBoolean.set(true);
        }
        AiOperationCommand aiOperationCommand = AiOperationCommand.STOP;
        facadeBackedIsolateAiProvider$stopRecording$1.label = 1;
        Object objO = o(aiOperationCommand, facadeBackedIsolateAiProvider$stopRecording$1);
        return objO == obj2 ? obj2 : objO;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object C(Continuation continuation) {
        FacadeBackedIsolateAiProvider$stopTTS$1 facadeBackedIsolateAiProvider$stopTTS$1;
        if (continuation instanceof FacadeBackedIsolateAiProvider$stopTTS$1) {
            facadeBackedIsolateAiProvider$stopTTS$1 = (FacadeBackedIsolateAiProvider$stopTTS$1) continuation;
            int i3 = facadeBackedIsolateAiProvider$stopTTS$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                facadeBackedIsolateAiProvider$stopTTS$1.label = i3 - Integer.MIN_VALUE;
            } else {
                facadeBackedIsolateAiProvider$stopTTS$1 = new FacadeBackedIsolateAiProvider$stopTTS$1(this, continuation);
            }
        } else {
            facadeBackedIsolateAiProvider$stopTTS$1 = new FacadeBackedIsolateAiProvider$stopTTS$1(this, continuation);
        }
        Object obj = facadeBackedIsolateAiProvider$stopTTS$1.result;
        Object obj2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = facadeBackedIsolateAiProvider$stopTTS$1.label;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
            return ((Result) obj).getValue();
        }
        kotlin.f.b(obj);
        AiOperationCommand aiOperationCommand = AiOperationCommand.STOP;
        facadeBackedIsolateAiProvider$stopTTS$1.label = 1;
        Object objO = o(aiOperationCommand, facadeBackedIsolateAiProvider$stopTTS$1);
        return objO == obj2 ? obj2 : objO;
    }

    public final G E(String str, String str2) {
        String str3 = this.f29468l;
        return str3 == null ? false : str3.equals(O.f27016d) ? new F(str2) : u(str, str2);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object F(int i3, String str, p051dc.o oVar, ContinuationImpl continuationImpl) {
        FacadeBackedIsolateAiProvider$withCatalogGateway$1 facadeBackedIsolateAiProvider$withCatalogGateway$1;
        String str2;
        InterfaceC1473v interfaceC1473v;
        if (continuationImpl instanceof FacadeBackedIsolateAiProvider$withCatalogGateway$1) {
            facadeBackedIsolateAiProvider$withCatalogGateway$1 = (FacadeBackedIsolateAiProvider$withCatalogGateway$1) continuationImpl;
            int i10 = facadeBackedIsolateAiProvider$withCatalogGateway$1.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                facadeBackedIsolateAiProvider$withCatalogGateway$1.label = i10 - Integer.MIN_VALUE;
            } else {
                facadeBackedIsolateAiProvider$withCatalogGateway$1 = new FacadeBackedIsolateAiProvider$withCatalogGateway$1(this, continuationImpl);
            }
        } else {
            facadeBackedIsolateAiProvider$withCatalogGateway$1 = new FacadeBackedIsolateAiProvider$withCatalogGateway$1(this, continuationImpl);
        }
        Object objInvoke = facadeBackedIsolateAiProvider$withCatalogGateway$1.result;
        Object obj = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = facadeBackedIsolateAiProvider$withCatalogGateway$1.label;
        if (i11 == 0) {
            kotlin.f.b(objInvoke);
            G gD0 = com.ugreen.unisdk.h6magic.custom.ota.a.d0(i3);
            if (!(gD0 instanceof F)) {
                if (!(gD0 instanceof E)) {
                    throw new NoWhenBranchMatchedException();
                }
                s(AiBridgeLogLevel.WARN, androidx.media3.common.d.h("catalog rejected: capability=", str, ",errorType=", p195p6.a.f(((E) gD0).f26980a)), null);
                return gD0;
            }
            str2 = ((N) ((F) gD0).f26982a).f27012a;
            if (!this.f29460a.a().contains(new N(str2))) {
                C1460o c1460o = new C1460o(str2);
                AiBridgeLogLevel aiBridgeLogLevel = AiBridgeLogLevel.WARN;
                String simpleName = C1460o.class.getSimpleName();
                StringBuilder sbO = androidx.media3.common.d.o("catalog rejected: capability=", str, ",target=", str2, ",errorType=");
                sbO.append(simpleName);
                s(aiBridgeLogLevel, sbO.toString(), null);
                return new E(c1460o);
            }
            Object obj2 = (S) this.f29465g.get(new N(str2));
            if (obj2 == null) {
                C1469t c1469t = new C1469t(str);
                AiBridgeLogLevel aiBridgeLogLevel2 = AiBridgeLogLevel.WARN;
                String simpleName2 = C1469t.class.getSimpleName();
                StringBuilder sbO2 = androidx.media3.common.d.o("catalog rejected: capability=", str, ",target=", str2, ",errorType=");
                sbO2.append(simpleName2);
                s(aiBridgeLogLevel2, sbO2.toString(), null);
                return new E(c1469t);
            }
            Object n6 = new N(str2);
            facadeBackedIsolateAiProvider$withCatalogGateway$1.L$0 = str;
            facadeBackedIsolateAiProvider$withCatalogGateway$1.L$1 = str2;
            facadeBackedIsolateAiProvider$withCatalogGateway$1.label = 1;
            objInvoke = oVar.invoke(n6, obj2, facadeBackedIsolateAiProvider$withCatalogGateway$1);
            if (objInvoke == obj) {
                return obj;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str2 = (String) facadeBackedIsolateAiProvider$withCatalogGateway$1.L$1;
            str = (String) facadeBackedIsolateAiProvider$withCatalogGateway$1.L$0;
            kotlin.f.b(objInvoke);
        }
        G g3 = (G) objInvoke;
        E e10 = g3 instanceof E ? (E) g3 : null;
        String simpleName3 = (e10 == null || (interfaceC1473v = e10.f26980a) == null) ? null : interfaceC1473v.getClass().getSimpleName();
        boolean z10 = g3 instanceof F;
        AiBridgeLogLevel aiBridgeLogLevel3 = z10 ? AiBridgeLogLevel.INFO : AiBridgeLogLevel.WARN;
        StringBuilder sbO3 = androidx.media3.common.d.o("catalog terminal: capability=", str, ",target=", str2, ",success=");
        sbO3.append(z10);
        sbO3.append(",errorType=");
        sbO3.append(simpleName3);
        s(aiBridgeLogLevel3, sbO3.toString(), null);
        return objInvoke;
    }

    @Override // com.ugreen.rnmodule.ear.ai.isolate.d
    public final InterfaceC2082i a(int i3, String text, String language) {
        kotlin.jvm.internal.h.g(text, "text");
        kotlin.jvm.internal.h.g(language, "language");
        G gE = E("tts", language);
        if (gE instanceof F) {
            return v(this, new P0(text, (String) ((F) gE).f26982a, i3 == 1 ? AiAudioOutput.PHONE : AiAudioOutput.DEVICE), new com.facebook.react.bridge.b(24));
        }
        if (gE instanceof E) {
            return D(((E) gE).f26980a);
        }
        throw new NoWhenBranchMatchedException();
    }

    @Override // com.ugreen.rnmodule.ear.ai.isolate.d
    public final InterfaceC2082i b(String filePath, String str, String str2) {
        kotlin.jvm.internal.h.g(filePath, "filePath");
        G gT = t("fileSource", str);
        if (!(gT instanceof F)) {
            if (gT instanceof E) {
                return D(((E) gT).f26980a);
            }
            throw new NoWhenBranchMatchedException();
        }
        String str3 = (String) ((F) gT).f26982a;
        G gT2 = t("fileTarget", str2);
        if (gT2 instanceof F) {
            return v(this, new C1457m0(filePath, str3, (String) ((F) gT2).f26982a), new com.facebook.react.bridge.b(20));
        }
        if (gT2 instanceof E) {
            return D(((E) gT2).f26980a);
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX WARN: Code duplicated, block: B:78:0x014a  */
    @Override // com.ugreen.rnmodule.ear.ai.isolate.d
    public final InterfaceC2082i c(Context context, String str, final int i3, int i10, String str2, String str3) {
        G f10;
        F f11;
        G gR;
        AiAudioSource aiAudioSource;
        kotlin.jvm.internal.h.g(context, "context");
        e eVar = this.f29461b;
        context.getApplicationContext();
        eVar.getClass();
        e eVar2 = this.f29461b;
        eVar2.getClass();
        eVar2.f29475b = str;
        String str4 = this.f29468l;
        String str5 = O.f27016d;
        if (str4 == null ? false : str4.equals(str5)) {
            if (i3 == 6) {
                String str6 = A.f26962a;
                gR = new F(new Pair(str6, str6));
            } else if (str2 == null) {
                gR = r("recordingSource", "missing", false);
            } else if (i3 == 1 || i3 == 3) {
                f10 = new F(new Pair(str2, null));
                gR = f10;
            } else if (str3 == null) {
                gR = r("recordingTarget", "missing", false);
            } else {
                f11 = new F(new Pair(str2, str3));
                gR = f11;
            }
        } else if (i3 == 6) {
            AiBridgeLogLevel aiBridgeLogLevel = AiBridgeLogLevel.INFO;
            String str7 = A.f26962a;
            s(aiBridgeLogLevel, androidx.compose.foundation.text.o.C("language mapped: field=recording,present=true,canonical=", str7, ",explicitAuto=true"), "AI_LANGUAGE_MAPPED");
            gR = new F(new Pair(str7, str7));
        } else {
            gR = u("recordingSource", str2);
            if (gR instanceof F) {
                String str8 = (String) ((F) gR).f26982a;
                if (i3 == 1 || i3 == 3) {
                    boolean z10 = i3 == 3;
                    AiBridgeLogLevel aiBridgeLogLevel2 = AiBridgeLogLevel.INFO;
                    StringBuilder sbQ = androidx.media3.common.d.q("language mapped: field=recordingTarget,present=", ",canonical=none,ignoredForNormal=", ",ignoredForCall=", str3 != null, !z10);
                    sbQ.append(z10);
                    s(aiBridgeLogLevel2, sbQ.toString(), "AI_LANGUAGE_MAPPED");
                    f10 = new F(new Pair(str8, null));
                } else {
                    f10 = u("recordingTarget", str3);
                    if (f10 instanceof F) {
                        f11 = new F(new Pair(str8, ((F) f10).f26982a));
                        gR = f11;
                    } else if (!(f10 instanceof E)) {
                        throw new NoWhenBranchMatchedException();
                    }
                }
                gR = f10;
            } else if (!(gR instanceof E)) {
                throw new NoWhenBranchMatchedException();
            }
        }
        if (!(gR instanceof F)) {
            if (gR instanceof E) {
                return new H0(new FacadeBackedIsolateAiProvider$recordingValidationFailure$1(((E) gR).f26980a, null));
            }
            throw new NoWhenBranchMatchedException();
        }
        Pair pair = (Pair) ((F) gR).f26982a;
        String str9 = this.f29468l;
        if (i10 == 1) {
            aiAudioSource = AiAudioSource.PHONE_MIC;
        } else {
            if (str9 == null ? false : str9.equals(O.f27015b)) {
                aiAudioSource = AiAudioSource.SYSTEM_AUDIO_ROUTE;
            } else {
                if (str9 == null ? false : str9.equals(O.c)) {
                    aiAudioSource = AiAudioSource.SYSTEM_AUDIO_ROUTE;
                } else {
                    if (str9 == null ? false : str9.equals(str5)) {
                        aiAudioSource = AiAudioSource.SYSTEM_AUDIO_ROUTE;
                    } else {
                        aiAudioSource = str9 == null ? false : str9.equals(O.f27014a) ? AiAudioSource.DEVICE_TRANSPORT : AiAudioSource.EXTERNAL_PCM;
                    }
                }
            }
        }
        B0 b10 = new B0(i3, aiAudioSource, i10 != 1 ? str : null, (String) pair.getFirst(), (String) pair.getSecond());
        final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        this.f29471o.set(atomicBoolean);
        final AtomicBoolean atomicBoolean2 = new AtomicBoolean(false);
        final String str10 = this.f29468l;
        final AtomicReference atomicReference = new AtomicReference(null);
        return new H0(new FacadeBackedIsolateAiProvider$operationFlow$2(this, b10, new Function2() { // from class: com.ugreen.rnmodule.ear.ai.isolate.a
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                A0 event = (A0) obj;
                AtomicBoolean started = (AtomicBoolean) obj2;
                kotlin.jvm.internal.h.g(event, "event");
                kotlin.jvm.internal.h.g(started, "started");
                if (event.equals(C1476w0.f27104a)) {
                    started.set(true);
                    return kotlin.reflect.full.a.H(new com.ugreen.rnmodule.ear.ai.l(true));
                }
                if (event instanceof C1474v0) {
                    C1474v0 c1474v0 = (C1474v0) event;
                    return kotlin.reflect.full.a.H(new com.ugreen.rnmodule.ear.ai.j(c1474v0.f27101a, c1474v0.f27102b, c1474v0.f27103d, c1474v0.c));
                }
                if (event instanceof y0) {
                    y0 y0Var = (y0) event;
                    return kotlin.reflect.full.a.H(new com.ugreen.rnmodule.ear.ai.q(y0Var.f27111a, y0Var.f27112b, y0Var.c));
                }
                if (event instanceof x0) {
                    throw null;
                }
                if (event instanceof z0) {
                    return kotlin.reflect.full.a.H(new com.ugreen.rnmodule.ear.ai.f(((double) p000a.a.p(((z0) event).f27113a, 0, 100)) / 100.0d));
                }
                if (event instanceof C1472u0) {
                    V v3 = ((C1472u0) event).f27100a;
                    atomicReference.set(v3.f27029a);
                    ListBuilder listBuilderP = kotlin.reflect.full.a.p();
                    String str11 = O.f27014a;
                    String str12 = str10;
                    if ((str12 == null ? false : str12.equals(str11)) && i3 == 3 && !atomicBoolean.get() && atomicBoolean2.compareAndSet(false, true)) {
                        listBuilderP.add(new com.ugreen.rnmodule.ear.ai.h(-1, ""));
                    }
                    listBuilderP.add(new com.ugreen.rnmodule.ear.ai.k(v3.f27029a, v3.f27030b, v3.c));
                    return listBuilderP.build();
                }
                boolean zEquals = event.equals(C1468s0.f27094a);
                com.ugreen.rnmodule.ear.ai.g gVar = com.ugreen.rnmodule.ear.ai.g.f29449a;
                if (zEquals) {
                    return kotlin.reflect.full.a.H(gVar);
                }
                if (!(event instanceof C1470t0)) {
                    throw new NoWhenBranchMatchedException();
                }
                ListBuilder listBuilderP2 = kotlin.reflect.full.a.p();
                if (!started.get()) {
                    listBuilderP2.add(new com.ugreen.rnmodule.ear.ai.l(false));
                }
                listBuilderP2.add(p195p6.a.e(((C1470t0) event).f27097a));
                listBuilderP2.add(gVar);
                return listBuilderP2.build();
            }
        }, new K5.c(atomicReference, i3, 1), null));
    }

    @Override // com.ugreen.rnmodule.ear.ai.isolate.d
    public final p116i9.a d() {
        p116i9.a aVar = this.f29472p;
        if (aVar != null) {
            return aVar;
        }
        String str = this.f29468l;
        if (str == null || this.c.get(new N(str)) == null) {
            return null;
        }
        throw new ClassCastException();
    }

    @Override // com.ugreen.rnmodule.ear.ai.isolate.d
    public final InterfaceC2082i e(String recordId, String text, String language, String summaryTemplateId, String str, int i3) {
        kotlin.jvm.internal.h.g(recordId, "recordId");
        kotlin.jvm.internal.h.g(text, "text");
        kotlin.jvm.internal.h.g(language, "language");
        kotlin.jvm.internal.h.g(summaryTemplateId, "summaryTemplateId");
        G gD0 = com.ugreen.unisdk.h6magic.custom.ota.a.d0(i3);
        if (gD0 instanceof F) {
            return v(this, new J0(recordId, text, language, summaryTemplateId, str, ((N) ((F) gD0).f26982a).f27012a), new com.facebook.react.bridge.b(23));
        }
        if (!(gD0 instanceof E)) {
            throw new NoWhenBranchMatchedException();
        }
        AiBridgeLogLevel aiBridgeLogLevel = AiBridgeLogLevel.WARN;
        InterfaceC1473v interfaceC1473v = ((E) gD0).f26980a;
        s(aiBridgeLogLevel, "summary type rejected: present=true,errorType=".concat(p195p6.a.f(interfaceC1473v)), "AI_CONFIG_REJECTED");
        return D(interfaceC1473v);
    }

    @Override // com.ugreen.rnmodule.ear.ai.isolate.d
    public final InterfaceC2082i f(boolean z10) {
        String str = this.f29461b.f29475b;
        if (kotlin.text.q.N0(str)) {
            com.ugreen.rnmodule.ear.ai.a aVar = this.f29461b.f29474a;
            str = aVar != null ? aVar.f29441a : null;
            if (str == null) {
                str = "";
            }
        }
        return v(this, new C1445g0(z10, kotlin.text.q.N0(str) ? null : str), new com.facebook.react.bridge.b(21));
    }

    @Override // com.ugreen.rnmodule.ear.ai.isolate.d
    public final InterfaceC2082i g(String text, String from, String to) {
        kotlin.jvm.internal.h.g(text, "text");
        kotlin.jvm.internal.h.g(from, "from");
        kotlin.jvm.internal.h.g(to, "to");
        G gE = E("source", from);
        if (!(gE instanceof F)) {
            if (gE instanceof E) {
                return D(((E) gE).f26980a);
            }
            throw new NoWhenBranchMatchedException();
        }
        String str = (String) ((F) gE).f26982a;
        G gE2 = E("target", to);
        if (gE2 instanceof F) {
            return v(this, new V0(text, str, (String) ((F) gE2).f26982a), new com.facebook.react.bridge.b(22));
        }
        if (gE2 instanceof E) {
            return D(((E) gE2).f26980a);
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX WARN: Code duplicated, block: B:39:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:41:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:43:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:60:0x0166  */
    /* JADX WARN: Code duplicated, block: B:62:0x016a  */
    /* JADX WARN: Code duplicated, block: B:64:0x0175  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0118, code lost:
    
        if (r12 == r1) goto L45;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object h(kotlin.coroutines.Continuation r12) {
        /*
            Method dump skipped, instruction units count: 400
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ugreen.rnmodule.ear.ai.isolate.c.h(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final Object i(InterfaceC1473v interfaceC1473v, String str, String str2) {
        int i3 = interfaceC1473v instanceof C1458n ? 501 : 519;
        String message = interfaceC1473v.getMessage();
        kotlin.jvm.internal.h.g(message, "message");
        this.f29472p = new p116i9.a(false, i3, message);
        AiBridgeLogLevel aiBridgeLogLevel = AiBridgeLogLevel.ERROR;
        if (str2 == null) {
            str2 = "none";
        }
        String simpleName = interfaceC1473v.getClass().getSimpleName();
        StringBuilder sbO = androidx.media3.common.d.o("auth rejected: target=", str2, ",stage=", str, ",errorType=");
        sbO.append(simpleName);
        s(aiBridgeLogLevel, sbO.toString(), null);
        return Result.m708constructorimpl(kotlin.f.a(new IllegalStateException(interfaceC1473v.getMessage())));
    }

    /* JADX WARN: Code duplicated, block: B:57:0x010b  */
    /* JADX WARN: Code duplicated, block: B:76:0x0164 A[Catch: all -> 0x007c, TryCatch #0 {all -> 0x007c, blocks: (B:28:0x0066, B:30:0x006c, B:34:0x007f, B:36:0x0087, B:40:0x0091, B:43:0x00b3, B:45:0x00b9, B:46:0x00c8, B:48:0x00ce, B:52:0x00d8, B:54:0x00f8, B:58:0x010c, B:60:0x0112, B:64:0x011c, B:66:0x013c, B:67:0x0144, B:69:0x014a, B:74:0x0160, B:77:0x0166, B:79:0x0174, B:83:0x017e, B:85:0x019d, B:87:0x01ad, B:91:0x01b7, B:93:0x01d9, B:95:0x01dd, B:97:0x01e9, B:101:0x01f3, B:102:0x0214, B:106:0x0232, B:76:0x0164), top: B:124:0x0066 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public final Object j(String str, Continuation continuation) {
        FacadeBackedIsolateAiProvider$bindPendingRecording$1 facadeBackedIsolateAiProvider$bindPendingRecording$1;
        Long lValueOf;
        AiVendorRecordingAssetType aiVendorRecordingAssetType;
        Object f10;
        Object next;
        if (continuation instanceof FacadeBackedIsolateAiProvider$bindPendingRecording$1) {
            facadeBackedIsolateAiProvider$bindPendingRecording$1 = (FacadeBackedIsolateAiProvider$bindPendingRecording$1) continuation;
            int i3 = facadeBackedIsolateAiProvider$bindPendingRecording$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                facadeBackedIsolateAiProvider$bindPendingRecording$1.label = i3 - Integer.MIN_VALUE;
            } else {
                facadeBackedIsolateAiProvider$bindPendingRecording$1 = new FacadeBackedIsolateAiProvider$bindPendingRecording$1(this, continuation);
            }
        } else {
            facadeBackedIsolateAiProvider$bindPendingRecording$1 = new FacadeBackedIsolateAiProvider$bindPendingRecording$1(this, continuation);
        }
        Object obj = facadeBackedIsolateAiProvider$bindPendingRecording$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = facadeBackedIsolateAiProvider$bindPendingRecording$1.label;
        if (i10 == 0) {
            kotlin.f.b(obj);
            String str2 = this.f29468l;
            String str3 = O.f27016d;
            if (!(str2 == null ? false : str2.equals(str3))) {
                return Result.m708constructorimpl(null);
            }
            if (this.k == null) {
                return Result.m708constructorimpl(kotlin.f.a(new IllegalStateException("Recording association store is unavailable")));
            }
            facadeBackedIsolateAiProvider$bindPendingRecording$1.label = 1;
            synchronized (com.ugreen.iot.utils.o.f29093e) {
                try {
                    if (kotlin.text.q.N0(str)) {
                        f10 = new E(new C1464q("Business recordId is empty"));
                    } else {
                        com.ugreen.iot.utils.o oVar = com.ugreen.iot.utils.o.f29090a;
                        UserInfo userInfoC = p174n9.a.c();
                        String userId = userInfoC != null ? userInfoC.getUserId() : null;
                        if (userId == null) {
                            userId = "";
                        }
                        String str4 = "pending:" + userId + ":" + str3;
                        String strI = com.ugreen.iot.utils.o.f().i(str4);
                        if (strI == null) {
                            strI = "";
                        }
                        if (kotlin.text.q.N0(strI)) {
                            boolean z10 = com.ugreen.common.l.f27667a;
                            Log.i("CommonAiCode", "AI_TUYA_RECORD_LINK bind_pending,recordPresent=false,fileIdPresent=false,bound=false");
                            f10 = new F(null);
                        } else {
                            UserInfo userInfoC2 = p174n9.a.c();
                            String userId2 = userInfoC2 != null ? userInfoC2.getUserId() : null;
                            if (userId2 == null) {
                                userId2 = "";
                            }
                            String str5 = "pending_provider_file:" + userId2 + ":" + str3;
                            if (com.ugreen.iot.utils.o.f().d(str5)) {
                                long jH = com.ugreen.iot.utils.o.f().h(str5);
                                lValueOf = Long.valueOf(jH);
                                if (jH <= 0) {
                                    lValueOf = null;
                                }
                            } else {
                                lValueOf = null;
                            }
                            UserInfo userInfoC3 = p174n9.a.c();
                            String userId3 = userInfoC3 != null ? userInfoC3.getUserId() : null;
                            if (userId3 == null) {
                                userId3 = "";
                            }
                            String str6 = "pending_asset:" + userId3 + ":" + str3;
                            String strI2 = com.ugreen.iot.utils.o.f().i(str6);
                            if (strI2 != null) {
                                Iterator<E> it = AiVendorRecordingAssetType.getEntries().iterator();
                                do {
                                    if (!it.hasNext()) {
                                        next = null;
                                        break;
                                    }
                                    next = it.next();
                                } while (!kotlin.jvm.internal.h.b(((AiVendorRecordingAssetType) next).name(), strI2));
                                aiVendorRecordingAssetType = (AiVendorRecordingAssetType) next;
                                if (aiVendorRecordingAssetType == null) {
                                    aiVendorRecordingAssetType = AiVendorRecordingAssetType.UNKNOWN;
                                }
                            } else {
                                aiVendorRecordingAssetType = AiVendorRecordingAssetType.UNKNOWN;
                            }
                            com.ugreen.iot.utils.o oVar2 = com.ugreen.iot.utils.o.f29090a;
                            MMKV mmkvF = com.ugreen.iot.utils.o.f();
                            UserInfo userInfoC4 = p174n9.a.c();
                            String userId4 = userInfoC4 != null ? userInfoC4.getUserId() : null;
                            if (userId4 == null) {
                                userId4 = "";
                            }
                            mmkvF.m("link:" + userId4 + ":" + str3 + ":" + str, strI);
                            if (lValueOf != null) {
                                long jLongValue = lValueOf.longValue();
                                MMKV mmkvF2 = com.ugreen.iot.utils.o.f();
                                UserInfo userInfoC5 = p174n9.a.c();
                                String userId5 = userInfoC5 != null ? userInfoC5.getUserId() : null;
                                if (userId5 == null) {
                                    userId5 = "";
                                }
                                mmkvF2.l(jLongValue, "link_provider_file:" + userId5 + ":" + str3 + ":" + str);
                            }
                            if (aiVendorRecordingAssetType != AiVendorRecordingAssetType.UNKNOWN) {
                                MMKV mmkvF3 = com.ugreen.iot.utils.o.f();
                                UserInfo userInfoC6 = p174n9.a.c();
                                String userId6 = userInfoC6 != null ? userInfoC6.getUserId() : null;
                                if (userId6 == null) {
                                    userId6 = "";
                                }
                                mmkvF3.m("link_asset:" + userId6 + ":" + str3 + ":" + str, aiVendorRecordingAssetType.name());
                            }
                            com.ugreen.iot.utils.o.f().q(str4);
                            com.ugreen.iot.utils.o.f().q(str5);
                            com.ugreen.iot.utils.o.f().q(str6);
                            boolean z11 = com.ugreen.common.l.f27667a;
                            boolean z12 = lValueOf != null;
                            String lowerCase = aiVendorRecordingAssetType.name().toLowerCase(Locale.ROOT);
                            kotlin.jvm.internal.h.f(lowerCase, "toLowerCase(...)");
                            Log.i("CommonAiCode", "AI_TUYA_RECORD_LINK bind_pending,recordPresent=true,fileIdPresent=" + z12 + ",assetType=" + lowerCase + ",bound=true");
                            f10 = new F(new T(str3, strI, lValueOf, aiVendorRecordingAssetType));
                        }
                    }
                    coroutineSingletons = coroutineSingletons;
                } catch (Throwable th) {
                    throw th;
                }
            }
            CoroutineSingletons coroutineSingletons2 = coroutineSingletons;
            if (f10 == coroutineSingletons2) {
                return coroutineSingletons2;
            }
            obj = f10;
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
        }
        G g3 = (G) obj;
        if (g3 instanceof F) {
            return Result.m708constructorimpl(((F) g3).f26982a);
        }
        if (g3 instanceof E) {
            return Result.m708constructorimpl(kotlin.f.a(new IllegalStateException(((E) g3).f26980a.getMessage())));
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public final Object k(ContinuationImpl continuationImpl) throws Throwable {
        FacadeBackedIsolateAiProvider$cancelActive$1 facadeBackedIsolateAiProvider$cancelActive$1;
        kotlin.m mVar = kotlin.m.f33901a;
        if (continuationImpl instanceof FacadeBackedIsolateAiProvider$cancelActive$1) {
            facadeBackedIsolateAiProvider$cancelActive$1 = (FacadeBackedIsolateAiProvider$cancelActive$1) continuationImpl;
            int i3 = facadeBackedIsolateAiProvider$cancelActive$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                facadeBackedIsolateAiProvider$cancelActive$1.label = i3 - Integer.MIN_VALUE;
            } else {
                facadeBackedIsolateAiProvider$cancelActive$1 = new FacadeBackedIsolateAiProvider$cancelActive$1(this, continuationImpl);
            }
        } else {
            facadeBackedIsolateAiProvider$cancelActive$1 = new FacadeBackedIsolateAiProvider$cancelActive$1(this, continuationImpl);
        }
        Object objD = facadeBackedIsolateAiProvider$cancelActive$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = facadeBackedIsolateAiProvider$cancelActive$1.label;
        if (i10 == 0) {
            kotlin.f.b(objD);
            u uVar = this.f29470n;
            if (uVar == null) {
                return Result.m708constructorimpl(mVar);
            }
            facadeBackedIsolateAiProvider$cancelActive$1.label = 1;
            objD = uVar.d(facadeBackedIsolateAiProvider$cancelActive$1);
            if (objD == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(objD);
        }
        G g3 = (G) objD;
        if (g3 instanceof F) {
            return Result.m708constructorimpl(mVar);
        }
        if (g3 instanceof E) {
            return Result.m708constructorimpl(kotlin.f.a(new IllegalStateException(((E) g3).f26980a.getMessage())));
        }
        throw new NoWhenBranchMatchedException();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object l(String str, String str2, Continuation continuation) {
        FacadeBackedIsolateAiProvider$cancelSummary$1 facadeBackedIsolateAiProvider$cancelSummary$1;
        if (continuation instanceof FacadeBackedIsolateAiProvider$cancelSummary$1) {
            facadeBackedIsolateAiProvider$cancelSummary$1 = (FacadeBackedIsolateAiProvider$cancelSummary$1) continuation;
            int i3 = facadeBackedIsolateAiProvider$cancelSummary$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                facadeBackedIsolateAiProvider$cancelSummary$1.label = i3 - Integer.MIN_VALUE;
            } else {
                facadeBackedIsolateAiProvider$cancelSummary$1 = new FacadeBackedIsolateAiProvider$cancelSummary$1(this, continuation);
            }
        } else {
            facadeBackedIsolateAiProvider$cancelSummary$1 = new FacadeBackedIsolateAiProvider$cancelSummary$1(this, continuation);
        }
        Object obj = facadeBackedIsolateAiProvider$cancelSummary$1.result;
        Object obj2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = facadeBackedIsolateAiProvider$cancelSummary$1.label;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
            return ((Result) obj).getValue();
        }
        kotlin.f.b(obj);
        facadeBackedIsolateAiProvider$cancelSummary$1.label = 1;
        Object objK = k(facadeBackedIsolateAiProvider$cancelSummary$1);
        return objK == obj2 ? obj2 : objK;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object m(Continuation continuation) {
        FacadeBackedIsolateAiProvider$cancelTranscribe$1 facadeBackedIsolateAiProvider$cancelTranscribe$1;
        if (continuation instanceof FacadeBackedIsolateAiProvider$cancelTranscribe$1) {
            facadeBackedIsolateAiProvider$cancelTranscribe$1 = (FacadeBackedIsolateAiProvider$cancelTranscribe$1) continuation;
            int i3 = facadeBackedIsolateAiProvider$cancelTranscribe$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                facadeBackedIsolateAiProvider$cancelTranscribe$1.label = i3 - Integer.MIN_VALUE;
            } else {
                facadeBackedIsolateAiProvider$cancelTranscribe$1 = new FacadeBackedIsolateAiProvider$cancelTranscribe$1(this, continuation);
            }
        } else {
            facadeBackedIsolateAiProvider$cancelTranscribe$1 = new FacadeBackedIsolateAiProvider$cancelTranscribe$1(this, continuation);
        }
        Object obj = facadeBackedIsolateAiProvider$cancelTranscribe$1.result;
        Object obj2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = facadeBackedIsolateAiProvider$cancelTranscribe$1.label;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
            return ((Result) obj).getValue();
        }
        kotlin.f.b(obj);
        facadeBackedIsolateAiProvider$cancelTranscribe$1.label = 1;
        Object objK = k(facadeBackedIsolateAiProvider$cancelTranscribe$1);
        return objK == obj2 ? obj2 : objK;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object n(Continuation continuation) {
        FacadeBackedIsolateAiProvider$cancelTranslate$1 facadeBackedIsolateAiProvider$cancelTranslate$1;
        if (continuation instanceof FacadeBackedIsolateAiProvider$cancelTranslate$1) {
            facadeBackedIsolateAiProvider$cancelTranslate$1 = (FacadeBackedIsolateAiProvider$cancelTranslate$1) continuation;
            int i3 = facadeBackedIsolateAiProvider$cancelTranslate$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                facadeBackedIsolateAiProvider$cancelTranslate$1.label = i3 - Integer.MIN_VALUE;
            } else {
                facadeBackedIsolateAiProvider$cancelTranslate$1 = new FacadeBackedIsolateAiProvider$cancelTranslate$1(this, continuation);
            }
        } else {
            facadeBackedIsolateAiProvider$cancelTranslate$1 = new FacadeBackedIsolateAiProvider$cancelTranslate$1(this, continuation);
        }
        Object obj = facadeBackedIsolateAiProvider$cancelTranslate$1.result;
        Object obj2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = facadeBackedIsolateAiProvider$cancelTranslate$1.label;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
            return ((Result) obj).getValue();
        }
        kotlin.f.b(obj);
        facadeBackedIsolateAiProvider$cancelTranslate$1.label = 1;
        Object objK = k(facadeBackedIsolateAiProvider$cancelTranslate$1);
        return objK == obj2 ? obj2 : objK;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public final Object o(AiOperationCommand aiOperationCommand, ContinuationImpl continuationImpl) {
        FacadeBackedIsolateAiProvider$control$1 facadeBackedIsolateAiProvider$control$1;
        kotlin.m mVar = kotlin.m.f33901a;
        if (continuationImpl instanceof FacadeBackedIsolateAiProvider$control$1) {
            facadeBackedIsolateAiProvider$control$1 = (FacadeBackedIsolateAiProvider$control$1) continuationImpl;
            int i3 = facadeBackedIsolateAiProvider$control$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                facadeBackedIsolateAiProvider$control$1.label = i3 - Integer.MIN_VALUE;
            } else {
                facadeBackedIsolateAiProvider$control$1 = new FacadeBackedIsolateAiProvider$control$1(this, continuationImpl);
            }
        } else {
            facadeBackedIsolateAiProvider$control$1 = new FacadeBackedIsolateAiProvider$control$1(this, continuationImpl);
        }
        Object objG = facadeBackedIsolateAiProvider$control$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = facadeBackedIsolateAiProvider$control$1.label;
        if (i10 == 0) {
            kotlin.f.b(objG);
            u uVar = this.f29470n;
            if (uVar == null) {
                return Result.m708constructorimpl(mVar);
            }
            facadeBackedIsolateAiProvider$control$1.label = 1;
            objG = uVar.g(aiOperationCommand, facadeBackedIsolateAiProvider$control$1);
            if (objG == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(objG);
        }
        G g3 = (G) objG;
        if (g3 instanceof F) {
            return Result.m708constructorimpl(mVar);
        }
        if (g3 instanceof E) {
            return Result.m708constructorimpl(kotlin.f.a(new IllegalStateException(((E) g3).f26980a.getMessage())));
        }
        throw new NoWhenBranchMatchedException();
    }

    public final int p() {
        String str = this.f29468l;
        if (str == null) {
            s(AiBridgeLogLevel.WARN, "getCurrentAiType: no AI type selected", "AI_CONFIG_REJECTED");
            return -1;
        }
        G gE0 = com.ugreen.unisdk.h6magic.custom.ota.a.e0(str);
        if (gE0 instanceof F) {
            return ((Number) ((F) gE0).f26982a).intValue();
        }
        if (!(gE0 instanceof E)) {
            throw new NoWhenBranchMatchedException();
        }
        AiBridgeLogLevel aiBridgeLogLevel = AiBridgeLogLevel.ERROR;
        E e10 = (E) gE0;
        String strF = p195p6.a.f(e10.f26980a);
        String message = e10.f26980a.getMessage();
        StringBuilder sbO = androidx.media3.common.d.o("getCurrentAiType failed: target=", str, ", errorType=", strF, ", message=");
        sbO.append(message);
        s(aiBridgeLogLevel, sbO.toString(), "AI_CONFIG_REJECTED");
        return -1;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object q(com.ugreen.rnmodule.ear.ai.a aVar, Continuation continuation) {
        FacadeBackedIsolateAiProvider$init$1 facadeBackedIsolateAiProvider$init$1;
        String str;
        if (continuation instanceof FacadeBackedIsolateAiProvider$init$1) {
            facadeBackedIsolateAiProvider$init$1 = (FacadeBackedIsolateAiProvider$init$1) continuation;
            int i3 = facadeBackedIsolateAiProvider$init$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                facadeBackedIsolateAiProvider$init$1.label = i3 - Integer.MIN_VALUE;
            } else {
                facadeBackedIsolateAiProvider$init$1 = new FacadeBackedIsolateAiProvider$init$1(this, continuation);
            }
        } else {
            facadeBackedIsolateAiProvider$init$1 = new FacadeBackedIsolateAiProvider$init$1(this, continuation);
        }
        Object obj = facadeBackedIsolateAiProvider$init$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = facadeBackedIsolateAiProvider$init$1.label;
        if (i10 == 0) {
            kotlin.f.b(obj);
            String str2 = this.f29468l;
            if (str2 == null) {
                s(AiBridgeLogLevel.ERROR, "init failed: AI type is not selected", "AI_CONFIG_REJECTED");
                return Result.m708constructorimpl(kotlin.f.a(new IllegalStateException("aiType not set")));
            }
            this.f29469m = aVar;
            this.f29461b.f29474a = aVar;
            e eVar = this.f29461b;
            String string = kotlin.text.q.l1(aVar.f29441a).toString();
            eVar.getClass();
            kotlin.jvm.internal.h.g(string, "<set-?>");
            eVar.f29475b = string;
            e eVar2 = this.f29461b;
            aVar.f29442b.get(com.quick.qt.analytics.pro.j.al);
            eVar2.getClass();
            com.ugreen.aiaudio.core.i iVar = this.f29460a;
            C1432a c1432a = new C1432a(str2);
            facadeBackedIsolateAiProvider$init$1.L$0 = str2;
            facadeBackedIsolateAiProvider$init$1.label = 1;
            Object objB = iVar.b(c1432a, facadeBackedIsolateAiProvider$init$1);
            if (objB == coroutineSingletons) {
                return coroutineSingletons;
            }
            obj = objB;
            str = str2;
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = (String) facadeBackedIsolateAiProvider$init$1.L$0;
            kotlin.f.b(obj);
        }
        G g3 = (G) obj;
        if (g3 instanceof F) {
            s(AiBridgeLogLevel.INFO, "init success: target=" + str, null);
            return Result.m708constructorimpl(str + " init ok");
        }
        if (!(g3 instanceof E)) {
            throw new NoWhenBranchMatchedException();
        }
        E e10 = (E) g3;
        String strF = p195p6.a.f(e10.f26980a);
        String message = e10.f26980a.getMessage();
        StringBuilder sbO = androidx.media3.common.d.o("init failed: target=", str, ", errorType=", strF, ", message=");
        sbO.append(message);
        String string2 = sbO.toString();
        boolean z10 = e10.f26980a instanceof C1460o;
        s(z10 ? AiBridgeLogLevel.WARN : AiBridgeLogLevel.ERROR, string2, z10 ? "AI_ENGINE_NOT_PACKAGED" : "AI_CONFIG_REJECTED");
        return Result.m708constructorimpl(kotlin.f.a(new IllegalStateException(e10.f26980a.getMessage())));
    }

    public final E r(String str, String str2, boolean z10) {
        AiBridgeLogLevel aiBridgeLogLevel = AiBridgeLogLevel.WARN;
        StringBuilder sbP = androidx.media3.common.d.p("language rejected: field=", str, ",present=", z10, ",reason=");
        sbP.append(str2);
        s(aiBridgeLogLevel, sbP.toString(), "AI_LANGUAGE_REJECTED");
        return new E(new C1464q("Invalid or missing language for ".concat(str)));
    }

    public final void s(AiBridgeLogLevel level, String message, String str) {
        String strH;
        if (str != null && (strH = androidx.media3.common.d.h("code=", str, ", ", message)) != null) {
            message = strH;
        }
        this.j.getClass();
        kotlin.jvm.internal.h.g(level, "level");
        kotlin.jvm.internal.h.g(message, "message");
        int i3 = o.f29491a[level.ordinal()];
        if (i3 == 1) {
            boolean z10 = com.ugreen.common.l.f27667a;
            Log.i("FacadeBackedAiProvider", message);
        } else if (i3 == 2) {
            boolean z11 = com.ugreen.common.l.f27667a;
            Log.w("FacadeBackedAiProvider", message);
        } else {
            if (i3 != 3) {
                throw new NoWhenBranchMatchedException();
            }
            boolean z12 = com.ugreen.common.l.f27667a;
            Log.e("FacadeBackedAiProvider", message);
        }
    }

    public final G t(String str, String str2) {
        if (str2 == null) {
            F f10 = new F(null);
            s(AiBridgeLogLevel.INFO, androidx.compose.foundation.text.o.C("language mapped: field=", str, ",present=false,canonical=none"), "AI_LANGUAGE_MAPPED");
            return f10;
        }
        G gU = u(str, str2);
        if (gU instanceof F) {
            return new F(((F) gU).f26982a);
        }
        if (gU instanceof E) {
            return gU;
        }
        throw new NoWhenBranchMatchedException();
    }

    public final G u(String str, String str2) {
        if (str2 == null) {
            return r(str, "missing", false);
        }
        G gA = A.a(str2);
        if (!(gA instanceof F)) {
            if (gA instanceof E) {
                return r(str, "invalid_format", true);
            }
            throw new NoWhenBranchMatchedException();
        }
        X x = (X) ((F) gA).f26982a;
        if (x.f27038a.equals(A.f26962a)) {
            return r(str, "explicit_auto_not_supported", true);
        }
        String str3 = x.f27038a;
        F f10 = new F(str3);
        s(AiBridgeLogLevel.INFO, androidx.media3.common.d.h("language mapped: field=", str, ",present=true,canonical=", str3), "AI_LANGUAGE_MAPPED");
        return f10;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object w(Continuation continuation) {
        FacadeBackedIsolateAiProvider$pauseRecording$1 facadeBackedIsolateAiProvider$pauseRecording$1;
        if (continuation instanceof FacadeBackedIsolateAiProvider$pauseRecording$1) {
            facadeBackedIsolateAiProvider$pauseRecording$1 = (FacadeBackedIsolateAiProvider$pauseRecording$1) continuation;
            int i3 = facadeBackedIsolateAiProvider$pauseRecording$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                facadeBackedIsolateAiProvider$pauseRecording$1.label = i3 - Integer.MIN_VALUE;
            } else {
                facadeBackedIsolateAiProvider$pauseRecording$1 = new FacadeBackedIsolateAiProvider$pauseRecording$1(this, continuation);
            }
        } else {
            facadeBackedIsolateAiProvider$pauseRecording$1 = new FacadeBackedIsolateAiProvider$pauseRecording$1(this, continuation);
        }
        Object obj = facadeBackedIsolateAiProvider$pauseRecording$1.result;
        Object obj2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = facadeBackedIsolateAiProvider$pauseRecording$1.label;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
            return ((Result) obj).getValue();
        }
        kotlin.f.b(obj);
        AiOperationCommand aiOperationCommand = AiOperationCommand.PAUSE;
        facadeBackedIsolateAiProvider$pauseRecording$1.label = 1;
        Object objO = o(aiOperationCommand, facadeBackedIsolateAiProvider$pauseRecording$1);
        return objO == obj2 ? obj2 : objO;
    }

    public final void x() throws Throwable {
        if (this.f29473q) {
            s(AiBridgeLogLevel.INFO, "provider release skipped: alreadyReleased=true", null);
            return;
        }
        this.f29473q = true;
        this.f29470n = null;
        this.f29471o.set(null);
        this.f29472p = null;
        kotlinx.coroutines.D.F(EmptyCoroutineContext.INSTANCE, new FacadeBackedIsolateAiProvider$release$1(this, null));
        this.f29468l = null;
        this.f29469m = null;
        this.f29461b.f29474a = null;
        this.f29461b.getClass();
        e eVar = this.f29461b;
        eVar.getClass();
        eVar.f29475b = "";
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object y(Continuation continuation) {
        FacadeBackedIsolateAiProvider$resumeRecording$1 facadeBackedIsolateAiProvider$resumeRecording$1;
        if (continuation instanceof FacadeBackedIsolateAiProvider$resumeRecording$1) {
            facadeBackedIsolateAiProvider$resumeRecording$1 = (FacadeBackedIsolateAiProvider$resumeRecording$1) continuation;
            int i3 = facadeBackedIsolateAiProvider$resumeRecording$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                facadeBackedIsolateAiProvider$resumeRecording$1.label = i3 - Integer.MIN_VALUE;
            } else {
                facadeBackedIsolateAiProvider$resumeRecording$1 = new FacadeBackedIsolateAiProvider$resumeRecording$1(this, continuation);
            }
        } else {
            facadeBackedIsolateAiProvider$resumeRecording$1 = new FacadeBackedIsolateAiProvider$resumeRecording$1(this, continuation);
        }
        Object obj = facadeBackedIsolateAiProvider$resumeRecording$1.result;
        Object obj2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = facadeBackedIsolateAiProvider$resumeRecording$1.label;
        if (i10 != 0) {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
            return ((Result) obj).getValue();
        }
        kotlin.f.b(obj);
        AiOperationCommand aiOperationCommand = AiOperationCommand.RESUME;
        facadeBackedIsolateAiProvider$resumeRecording$1.label = 1;
        Object objO = o(aiOperationCommand, facadeBackedIsolateAiProvider$resumeRecording$1);
        return objO == obj2 ? obj2 : objO;
    }

    public final boolean z(int i3) {
        G gD0 = com.ugreen.unisdk.h6magic.custom.ota.a.d0(i3);
        if (gD0 instanceof F) {
            String str = ((N) ((F) gD0).f26982a).f27012a;
            Set setA = this.f29460a.a();
            AiBridgeLogLevel aiBridgeLogLevel = AiBridgeLogLevel.INFO;
            Set set = setA;
            ArrayList arrayList = new ArrayList(kotlin.collections.u.h0(set));
            Iterator it = set.iterator();
            while (it.hasNext()) {
                arrayList.add(((N) it.next()).f27012a);
            }
            List listX0 = s.X0(arrayList);
            StringBuilder sbN = androidx.media3.common.d.n("setAiType configure: legacyType=", i3, ", target=", str, ", packaged=");
            sbN.append(listX0);
            s(aiBridgeLogLevel, sbN.toString(), null);
            this.f29468l = str;
            com.ugreen.rnmodule.ear.ai.a aVar = this.f29469m;
            if (aVar != null) {
                this.f29461b.f29474a = aVar;
            }
            gD0 = (G) kotlinx.coroutines.D.F(EmptyCoroutineContext.INSTANCE, new FacadeBackedIsolateAiProvider$configureAiType$2(this, str, null));
        } else {
            if (!(gD0 instanceof E)) {
                throw new NoWhenBranchMatchedException();
            }
            AiBridgeLogLevel aiBridgeLogLevel2 = AiBridgeLogLevel.WARN;
            E e10 = (E) gD0;
            String strF = p195p6.a.f(e10.f26980a);
            String message = e10.f26980a.getMessage();
            StringBuilder sbN2 = androidx.media3.common.d.n("setAiType rejected: legacyType=", i3, ", errorType=", strF, ", message=");
            sbN2.append(message);
            s(aiBridgeLogLevel2, sbN2.toString(), "AI_CONFIG_REJECTED");
        }
        return gD0 instanceof F;
    }
}
