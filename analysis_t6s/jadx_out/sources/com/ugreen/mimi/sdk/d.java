package com.ugreen.mimi.sdk;

import android.content.Context;
import android.content.IntentFilter;
import com.google.android.exoplayer2.AbstractC1141j;
import com.ugreen.common.l;
import com.ugreen.unisdk.h6magic.utlis.g;
import io.mimi.sdk.core.Environment;
import io.mimi.sdk.core.model.MimiAuthRoute;
import io.mimi.sdk.core.model.MimiUser;
import io.mimi.sdk.core.model.headphones.MimiHeadphoneIdentifier;
import io.mimi.sdk.core.model.tests.MimiTestResults;
import io.mimi.sdk.testflow.activity.TestFlowBroadcast;
import java.util.Set;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Result;
import kotlin.collections.builders.SetBuilder;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.f;
import kotlin.jvm.internal.h;
import kotlin.m;
import kotlin.text.q;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.D;
import kotlinx.coroutines.L;
import kotlinx.coroutines.internal.e;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p051dc.a f29368a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f29369b = new Object();
    public final Object c = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final kotlinx.coroutines.sync.d f29370d = new kotlinx.coroutines.sync.d();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final e f29371e = D.c(G2.a.H(L.f35055b, D.e()));

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final AtomicLong f29372f = new AtomicLong(0);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public volatile boolean f29373g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public volatile Context f29374h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public volatile String f29375i;
    public volatile J9.a j;
    public volatile boolean k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public B6.a f29376l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f29377m;

    public d(p051dc.a aVar) {
        this.f29368a = aVar;
    }

    public static final void a(d dVar, boolean z10) {
        J9.a aVar = dVar.j;
        if (aVar != null) {
            D.A(dVar.f29371e, null, null, new MimiSdkGateway$dispatchTestLifecycleCommand$1(z10, dVar, aVar, dVar.f29372f.get(), null), 3);
            return;
        }
        j("Ignore TestFlow " + (z10 ? "start" : "finish") + ": no connected Mimi headphone");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001c  */
    public static final Object b(d dVar, J9.a aVar, long j, String str, ContinuationImpl continuationImpl) {
        MimiSdkGateway$sendHearingTestEnd$1 mimiSdkGateway$sendHearingTestEnd$1;
        kotlinx.coroutines.sync.d dVar2;
        kotlinx.coroutines.sync.a aVar2;
        kotlinx.coroutines.sync.a aVar3;
        Object objA;
        Object objM708constructorimpl;
        kotlinx.coroutines.sync.a aVar4;
        dVar.getClass();
        m mVar = m.f33901a;
        if (continuationImpl instanceof MimiSdkGateway$sendHearingTestEnd$1) {
            mimiSdkGateway$sendHearingTestEnd$1 = (MimiSdkGateway$sendHearingTestEnd$1) continuationImpl;
            int i3 = mimiSdkGateway$sendHearingTestEnd$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                mimiSdkGateway$sendHearingTestEnd$1.label = i3 - Integer.MIN_VALUE;
            } else {
                mimiSdkGateway$sendHearingTestEnd$1 = new MimiSdkGateway$sendHearingTestEnd$1(dVar, continuationImpl);
            }
        } else {
            mimiSdkGateway$sendHearingTestEnd$1 = new MimiSdkGateway$sendHearingTestEnd$1(dVar, continuationImpl);
        }
        Object obj = mimiSdkGateway$sendHearingTestEnd$1.result;
        Object obj2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = mimiSdkGateway$sendHearingTestEnd$1.label;
        try {
            if (i10 == 0) {
                f.b(obj);
                dVar2 = dVar.f29370d;
                mimiSdkGateway$sendHearingTestEnd$1.L$0 = aVar;
                mimiSdkGateway$sendHearingTestEnd$1.L$1 = str;
                mimiSdkGateway$sendHearingTestEnd$1.L$2 = dVar2;
                mimiSdkGateway$sendHearingTestEnd$1.J$0 = j;
                mimiSdkGateway$sendHearingTestEnd$1.label = 1;
                if (dVar2.c(mimiSdkGateway$sendHearingTestEnd$1) != obj2) {
                }
                aVar2 = dVar2;
                return obj2;
            }
            if (i10 != 1) {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                aVar3 = (kotlinx.coroutines.sync.a) mimiSdkGateway$sendHearingTestEnd$1.L$0;
                try {
                    f.b(obj);
                    objA = ((Result) obj).getValue();
                    aVar3 = aVar3;
                    dVar.k = false;
                    aVar4 = aVar3;
                    objM708constructorimpl = objA;
                    ((kotlinx.coroutines.sync.d) aVar4).e(null);
                    return objM708constructorimpl;
                } catch (Throwable th) {
                    th = th;
                    ((kotlinx.coroutines.sync.d) aVar3).e(null);
                    throw th;
                }
            }
            j = mimiSdkGateway$sendHearingTestEnd$1.J$0;
            kotlinx.coroutines.sync.a aVar5 = (kotlinx.coroutines.sync.a) mimiSdkGateway$sendHearingTestEnd$1.L$2;
            str = (String) mimiSdkGateway$sendHearingTestEnd$1.L$1;
            J9.a aVar6 = (J9.a) mimiSdkGateway$sendHearingTestEnd$1.L$0;
            f.b(obj);
            aVar2 = aVar5;
            aVar = aVar6;
            aVar2 = dVar2;
            if (!dVar.h(j, aVar)) {
                objM708constructorimpl = Result.m708constructorimpl(mVar);
                aVar4 = aVar2;
            } else {
                if (dVar.k) {
                    j("Send hearing test end from " + str);
                    mimiSdkGateway$sendHearingTestEnd$1.L$0 = aVar2;
                    mimiSdkGateway$sendHearingTestEnd$1.L$1 = null;
                    mimiSdkGateway$sendHearingTestEnd$1.L$2 = null;
                    mimiSdkGateway$sendHearingTestEnd$1.label = 2;
                    objA = aVar.a(mimiSdkGateway$sendHearingTestEnd$1);
                    if (objA != obj2) {
                        aVar3 = aVar2;
                        dVar.k = false;
                        aVar4 = aVar3;
                        objM708constructorimpl = objA;
                    }
                    aVar2 = dVar2;
                    return obj2;
                }
                j("Ignore duplicate hearing test finish from " + str);
                objM708constructorimpl = Result.m708constructorimpl(mVar);
                aVar4 = aVar2;
            }
            ((kotlinx.coroutines.sync.d) aVar4).e(null);
            return objM708constructorimpl;
        } catch (Throwable th2) {
            th = th2;
            aVar3 = aVar2;
            ((kotlinx.coroutines.sync.d) aVar3).e(null);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001a  */
    public static final Object c(d dVar, J9.a aVar, long j, String str, ContinuationImpl continuationImpl) {
        MimiSdkGateway$sendHearingTestStart$1 mimiSdkGateway$sendHearingTestStart$1;
        kotlinx.coroutines.sync.d dVar2;
        kotlinx.coroutines.sync.a aVar2;
        kotlinx.coroutines.sync.a aVar3;
        J9.a aVar4;
        long j2;
        Object value;
        Object objM708constructorimpl;
        kotlinx.coroutines.sync.a aVar5;
        dVar.getClass();
        if (continuationImpl instanceof MimiSdkGateway$sendHearingTestStart$1) {
            mimiSdkGateway$sendHearingTestStart$1 = (MimiSdkGateway$sendHearingTestStart$1) continuationImpl;
            int i3 = mimiSdkGateway$sendHearingTestStart$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                mimiSdkGateway$sendHearingTestStart$1.label = i3 - Integer.MIN_VALUE;
            } else {
                mimiSdkGateway$sendHearingTestStart$1 = new MimiSdkGateway$sendHearingTestStart$1(dVar, continuationImpl);
            }
        } else {
            mimiSdkGateway$sendHearingTestStart$1 = new MimiSdkGateway$sendHearingTestStart$1(dVar, continuationImpl);
        }
        Object obj = mimiSdkGateway$sendHearingTestStart$1.result;
        Object obj2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = mimiSdkGateway$sendHearingTestStart$1.label;
        try {
            if (i10 == 0) {
                f.b(obj);
                dVar2 = dVar.f29370d;
                mimiSdkGateway$sendHearingTestStart$1.L$0 = aVar;
                mimiSdkGateway$sendHearingTestStart$1.L$1 = str;
                mimiSdkGateway$sendHearingTestStart$1.L$2 = dVar2;
                mimiSdkGateway$sendHearingTestStart$1.J$0 = j;
                mimiSdkGateway$sendHearingTestStart$1.label = 1;
                if (dVar2.c(mimiSdkGateway$sendHearingTestStart$1) != obj2) {
                }
                aVar2 = dVar2;
                return obj2;
            }
            if (i10 != 1) {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                j2 = mimiSdkGateway$sendHearingTestStart$1.J$0;
                aVar3 = (kotlinx.coroutines.sync.a) mimiSdkGateway$sendHearingTestStart$1.L$1;
                aVar4 = (J9.a) mimiSdkGateway$sendHearingTestStart$1.L$0;
                try {
                    f.b(obj);
                    value = ((Result) obj).getValue();
                    aVar3 = aVar3;
                    if (Result.m715isSuccessimpl(value) && dVar.h(j2, aVar4)) {
                        dVar.k = true;
                    }
                    objM708constructorimpl = value;
                    aVar5 = aVar3;
                    ((kotlinx.coroutines.sync.d) aVar5).e(null);
                    return objM708constructorimpl;
                } catch (Throwable th) {
                    th = th;
                    ((kotlinx.coroutines.sync.d) aVar3).e(null);
                    throw th;
                }
            }
            j = mimiSdkGateway$sendHearingTestStart$1.J$0;
            kotlinx.coroutines.sync.a aVar6 = (kotlinx.coroutines.sync.a) mimiSdkGateway$sendHearingTestStart$1.L$2;
            str = (String) mimiSdkGateway$sendHearingTestStart$1.L$1;
            J9.a aVar7 = (J9.a) mimiSdkGateway$sendHearingTestStart$1.L$0;
            f.b(obj);
            aVar2 = aVar6;
            aVar = aVar7;
            aVar2 = dVar2;
            if (!dVar.h(j, aVar)) {
                objM708constructorimpl = Result.m708constructorimpl(f.a(new IllegalStateException("Mimi headphone connection changed before hearing test start")));
                aVar5 = aVar2;
            } else {
                if (!dVar.k) {
                    dVar.f29368a.invoke();
                    j("Send hearing test start from " + str);
                    mimiSdkGateway$sendHearingTestStart$1.L$0 = aVar;
                    mimiSdkGateway$sendHearingTestStart$1.L$1 = aVar2;
                    mimiSdkGateway$sendHearingTestStart$1.L$2 = null;
                    mimiSdkGateway$sendHearingTestStart$1.J$0 = j;
                    mimiSdkGateway$sendHearingTestStart$1.label = 2;
                    Object objC = aVar.c(mimiSdkGateway$sendHearingTestStart$1);
                    if (objC != obj2) {
                        aVar4 = aVar;
                        j2 = j;
                        aVar3 = aVar2;
                        value = objC;
                        if (Result.m715isSuccessimpl(value)) {
                            dVar.k = true;
                        }
                        objM708constructorimpl = value;
                        aVar5 = aVar3;
                    }
                    aVar2 = dVar2;
                    return obj2;
                }
                j("Ignore duplicate hearing test start from " + str);
                objM708constructorimpl = Result.m708constructorimpl(m.f33901a);
                aVar5 = aVar2;
            }
            ((kotlinx.coroutines.sync.d) aVar5).e(null);
            return objM708constructorimpl;
        } catch (Throwable th2) {
            th = th2;
            aVar3 = aVar2;
            ((kotlinx.coroutines.sync.d) aVar3).e(null);
            throw th;
        }
    }

    public static void i(String str) {
        boolean z10 = l.f27667a;
        AbstractC1141j.z("[MimiTestLifecycle] ", str, "MimiSdkGateway");
    }

    public static void j(String str) {
        boolean z10 = l.f27667a;
        D0.c.B("[MimiTestLifecycle] ", str, "MimiSdkGateway");
    }

    public static Set n(MimiTestResults mimiTestResults) {
        MimiTestResults.MimiPTTTestResult ptt;
        String id2;
        MimiTestResults.MimiMTTestResult mt;
        String id3;
        SetBuilder setBuilder = new SetBuilder();
        if (mimiTestResults != null && (mt = mimiTestResults.getMt()) != null && (id3 = mt.getId()) != null) {
            if (q.N0(id3)) {
                id3 = null;
            }
            if (id3 != null) {
                setBuilder.add("MT:".concat(id3));
            }
        }
        if (mimiTestResults != null && (ptt = mimiTestResults.getPtt()) != null && (id2 = ptt.getId()) != null) {
            String str = q.N0(id2) ? null : id2;
            if (str != null) {
                setBuilder.add("PTT:".concat(str));
            }
        }
        return setBuilder.build();
    }

    public final void d(String str, J9.a processorTransport) {
        h.g(processorTransport, "processorTransport");
        if (!this.f29373g) {
            throw new IllegalStateException("Mimi SDK has not been started");
        }
        String string = q.l1(str).toString();
        if (string.length() <= 0) {
            throw new IllegalArgumentException("Mimi headphone model is empty");
        }
        if (h.b(this.f29375i, string)) {
            this.j = processorTransport;
            l();
            return;
        }
        if (this.f29375i != null) {
            o();
            this.k = false;
            ((fb.b) ((fb.a) io.mimi.sdk.core.d.f31337b.d()).f30394e.f29948b).f30397a = null;
        }
        long jIncrementAndGet = this.f29372f.incrementAndGet();
        Sa.e eVarD = io.mimi.sdk.core.d.f31337b.d();
        MimiHeadphoneIdentifier mimiHeadphoneIdentifier = new MimiHeadphoneIdentifier(string);
        MimiSdkGateway$connectHeadphone$3 mimiSdkGateway$connectHeadphone$3 = new MimiSdkGateway$connectHeadphone$3(null);
        MimiSdkGateway$connectHeadphone$4 mimiSdkGateway$connectHeadphone$4 = new MimiSdkGateway$connectHeadphone$4(this, processorTransport, jIncrementAndGet, null);
        MimiSdkGateway$connectHeadphone$5 mimiSdkGateway$connectHeadphone$5 = new MimiSdkGateway$connectHeadphone$5(this, processorTransport, jIncrementAndGet, null);
        fb.a aVar = (fb.a) eVarD;
        aVar.getClass();
        g gVar = aVar.f30394e;
        ((fb.b) gVar.f29948b).f30397a = new com.ugreen.unisdk.h6magic.jl.operate.c(7, mimiHeadphoneIdentifier, new Wa.b(), new Wa.a(mimiSdkGateway$connectHeadphone$3, mimiSdkGateway$connectHeadphone$4, mimiSdkGateway$connectHeadphone$5));
        this.f29375i = string;
        this.j = processorTransport;
        l();
    }

    public final String e() {
        MimiUser mimiUser;
        String anonymousId;
        if (this.f29373g && (mimiUser = (MimiUser) ((Oa.a) ((io.mimi.sdk.core.internal.user.a) io.mimi.sdk.core.d.f31337b.e()).f31629h.f31322a.getValue()).f3916a) != null && (anonymousId = mimiUser.getAnonymousId()) != null) {
            String string = q.l1(anonymousId).toString();
            if (string.length() == 36) {
                return string;
            }
        }
        return null;
    }

    public final void f() {
        if (!this.f29373g || this.f29375i == null) {
            return;
        }
        this.f29372f.incrementAndGet();
        o();
        this.k = false;
        ((fb.b) ((fb.a) io.mimi.sdk.core.d.f31337b.d()).f30394e.f29948b).f30397a = null;
        this.f29375i = null;
        this.j = null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object g(ContinuationImpl continuationImpl) {
        MimiSdkGateway$hasLatestHearingData$1 mimiSdkGateway$hasLatestHearingData$1;
        if (continuationImpl instanceof MimiSdkGateway$hasLatestHearingData$1) {
            mimiSdkGateway$hasLatestHearingData$1 = (MimiSdkGateway$hasLatestHearingData$1) continuationImpl;
            int i3 = mimiSdkGateway$hasLatestHearingData$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                mimiSdkGateway$hasLatestHearingData$1.label = i3 - Integer.MIN_VALUE;
            } else {
                mimiSdkGateway$hasLatestHearingData$1 = new MimiSdkGateway$hasLatestHearingData$1(this, continuationImpl);
            }
        } else {
            mimiSdkGateway$hasLatestHearingData$1 = new MimiSdkGateway$hasLatestHearingData$1(this, continuationImpl);
        }
        Object objA = mimiSdkGateway$hasLatestHearingData$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = mimiSdkGateway$hasLatestHearingData$1.label;
        boolean z10 = true;
        if (i10 == 0) {
            f.b(objA);
            if (!this.f29373g) {
                throw new IllegalStateException("Mimi SDK has not been started");
            }
            Sa.e eVarD = io.mimi.sdk.core.d.f31337b.d();
            mimiSdkGateway$hasLatestHearingData$1.label = 1;
            objA = ((fb.a) eVarD).f30391a.a(mimiSdkGateway$hasLatestHearingData$1);
            if (objA == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            f.b(objA);
        }
        MimiTestResults mimiTestResults = (MimiTestResults) objA;
        if (mimiTestResults.getMt() == null && mimiTestResults.getPtt() == null) {
            z10 = false;
        }
        return Boolean.valueOf(z10);
    }

    public final boolean h(long j, J9.a aVar) {
        return this.f29372f.get() == j && this.j == aVar && this.f29375i != null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    public final Object k(String str, ContinuationImpl continuationImpl) {
        MimiSdkGateway$loginAnonymously$1 mimiSdkGateway$loginAnonymously$1;
        String string;
        m mVar = m.f33901a;
        if (continuationImpl instanceof MimiSdkGateway$loginAnonymously$1) {
            mimiSdkGateway$loginAnonymously$1 = (MimiSdkGateway$loginAnonymously$1) continuationImpl;
            int i3 = mimiSdkGateway$loginAnonymously$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                mimiSdkGateway$loginAnonymously$1.label = i3 - Integer.MIN_VALUE;
            } else {
                mimiSdkGateway$loginAnonymously$1 = new MimiSdkGateway$loginAnonymously$1(this, continuationImpl);
            }
        } else {
            mimiSdkGateway$loginAnonymously$1 = new MimiSdkGateway$loginAnonymously$1(this, continuationImpl);
        }
        Object obj = mimiSdkGateway$loginAnonymously$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = mimiSdkGateway$loginAnonymously$1.label;
        if (i10 == 0) {
            f.b(obj);
            if (!this.f29373g) {
                throw new IllegalStateException("Mimi SDK has not been started");
            }
            string = q.l1(str).toString();
            if (string.length() != 36) {
                throw new IllegalArgumentException("UGREEN binding returned an invalid Mimi anonymousId");
            }
            if (!h.b(e(), string)) {
                if (e() != null) {
                    Sa.f fVarE = io.mimi.sdk.core.d.f31337b.e();
                    mimiSdkGateway$loginAnonymously$1.L$0 = string;
                    mimiSdkGateway$loginAnonymously$1.label = 1;
                    if (((io.mimi.sdk.core.internal.user.a) fVarE).b(mimiSdkGateway$loginAnonymously$1) != coroutineSingletons) {
                    }
                }
            }
        }
        if (i10 != 1) {
            if (i10 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            f.b(obj);
            return mVar;
        }
        string = (String) mimiSdkGateway$loginAnonymously$1.L$0;
        f.b(obj);
        Sa.f fVarE2 = io.mimi.sdk.core.d.f31337b.e();
        MimiAuthRoute.LoginAnonymously loginAnonymously = new MimiAuthRoute.LoginAnonymously(string);
        mimiSdkGateway$loginAnonymously$1.L$0 = null;
        mimiSdkGateway$loginAnonymously$1.label = 2;
        return ((io.mimi.sdk.core.internal.user.a) fVarE2).f31626e.a(loginAnonymously, mimiSdkGateway$loginAnonymously$1) == coroutineSingletons ? coroutineSingletons : mVar;
    }

    public final void l() {
        Object objM708constructorimpl;
        Context context = this.f29374h;
        if (context == null) {
            return;
        }
        synchronized (this.c) {
            try {
                if (this.f29377m) {
                    return;
                }
                B6.a aVar = new B6.a(this, 15);
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction(TestFlowBroadcast.ACTION_START.getAction());
                intentFilter.addAction(TestFlowBroadcast.ACTION_FINISH.getAction());
                intentFilter.addAction(TestFlowBroadcast.ACTION_TEST_SUBMISSION_FAILED.getAction());
                try {
                    objM708constructorimpl = Result.m708constructorimpl(T4.c.j(context, aVar, intentFilter, 2));
                } catch (Throwable th) {
                    objM708constructorimpl = Result.m708constructorimpl(f.a(th));
                }
                if (Result.m715isSuccessimpl(objM708constructorimpl)) {
                    this.f29376l = aVar;
                    this.f29377m = true;
                    j("TestFlow lifecycle receiver registered");
                }
                Throwable thM711exceptionOrNullimpl = Result.m711exceptionOrNullimpl(objM708constructorimpl);
                if (thM711exceptionOrNullimpl != null) {
                    i("TestFlow lifecycle receiver registration failed: " + thM711exceptionOrNullimpl.getClass().getSimpleName() + ": " + thM711exceptionOrNullimpl.getMessage());
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public final void m(Context context) {
        h.g(context, "context");
        if (this.f29373g) {
            return;
        }
        synchronized (this.f29369b) {
            if (this.f29373g) {
                return;
            }
            if (q.N0("api-client-ugreen-android") || q.N0("91f0290521cd1914b20dfdf4d7982a8270367ce8529a7051a14ff7dadd75e38f")) {
                throw new IllegalArgumentException("Mimi SDK credentials are not configured");
            }
            this.f29374h = context.getApplicationContext();
            p031c5.e eVar = Qa.b.f4319b;
            io.mimi.sdk.core.d dVar = io.mimi.sdk.core.d.f31337b;
            dVar.f31338a.f31369a.f31380m = false;
            Context applicationContext = context.getApplicationContext();
            h.f(applicationContext, "getApplicationContext(...)");
            int i3 = kotlin.time.a.c;
            io.mimi.sdk.core.c cVar = new io.mimi.sdk.core.c(new io.mimi.sdk.core.g(new io.mimi.sdk.core.h(kotlin.time.e.d(500, DurationUnit.MILLISECONDS)), 1), 9);
            io.mimi.sdk.core.internal.core.a aVar = dVar.f31338a;
            aVar.getClass();
            io.mimi.sdk.core.internal.core.b bVar = aVar.f31369a;
            bVar.getClass();
            bVar.c(applicationContext, cVar, Environment.PRODUCTION, new io.mimi.sdk.core.internal.debug.a());
            this.f29373g = true;
        }
    }

    public final void o() {
        Object objM708constructorimpl;
        synchronized (this.c) {
            if (this.f29377m) {
                this.f29377m = false;
                B6.a aVar = this.f29376l;
                this.f29376l = null;
                if (aVar == null) {
                    return;
                }
                Context context = this.f29374h;
                if (context != null) {
                    try {
                        context.unregisterReceiver(aVar);
                        objM708constructorimpl = Result.m708constructorimpl(m.f33901a);
                    } catch (Throwable th) {
                        objM708constructorimpl = Result.m708constructorimpl(f.a(th));
                    }
                    Throwable thM711exceptionOrNullimpl = Result.m711exceptionOrNullimpl(objM708constructorimpl);
                    if (thM711exceptionOrNullimpl != null) {
                        i("TestFlow lifecycle receiver unregister failed: " + thM711exceptionOrNullimpl.getClass().getSimpleName() + ": " + thM711exceptionOrNullimpl.getMessage());
                    }
                    Result.m707boximpl(objM708constructorimpl);
                }
                j("TestFlow lifecycle receiver unregistered");
            }
        }
    }
}
