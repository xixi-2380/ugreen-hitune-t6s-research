package com.ugreen.mimi.api;

import K9.j;
import K9.k;
import K9.m;
import K9.o;
import android.app.Application;
import android.content.Context;
import androidx.appcompat.widget.d1;
import com.ugreen.iot.mimi.data.i;
import com.ugreen.mimi.domain.model.MimiStage;
import com.ugreen.mimi.sdk.MimiProcessingSessionMode;
import java.util.concurrent.CancellationException;
import kotlin.Result;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlin.text.q;
import kotlinx.coroutines.D;
import kotlinx.coroutines.L;
import kotlinx.coroutines.flow.AbstractC2086k;
import kotlinx.coroutines.flow.G0;
import kotlinx.coroutines.flow.U0;
import kotlinx.coroutines.x0;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i f29310a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Context f29311b;
    public final kotlinx.coroutines.sync.d c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final kotlinx.coroutines.internal.e f29312d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.ugreen.mimi.sdk.d f29313e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final U0 f29314f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final G0 f29315g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final J9.a f29316h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final com.ugreen.mimi.sdk.b f29317i;
    public b j;
    public String k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public x0 f29318l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public x0 f29319m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public long f29320n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public K9.b f29321o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public String f29322p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public c f29323q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public x0 f29324r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public a f29325s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public m f29326t;

    public d(Application application, g gVar, i iVar) {
        com.ugreen.iot.mimi.data.d dVar = com.ugreen.iot.mimi.data.d.f28412a;
        this.f29310a = iVar;
        this.f29311b = application.getApplicationContext();
        this.c = new kotlinx.coroutines.sync.d();
        this.f29312d = D.c(G2.a.H(L.f35055b, D.e()));
        this.f29313e = new com.ugreen.mimi.sdk.d(new DefaultMimiFeatureFacade$gateway$1(f.f29328a));
        U0 u0C = AbstractC2086k.c(k.f3097a);
        this.f29314f = u0C;
        this.f29315g = new G0(u0C);
        this.f29316h = dVar;
        this.f29317i = new com.ugreen.mimi.sdk.b(dVar, new K5.d(this, 25));
        this.f29326t = new m(0, 7);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public static final Object a(d dVar, String str, ContinuationImpl continuationImpl) {
        DefaultMimiFeatureFacade$clearCurrentDeviceRuntime$1 defaultMimiFeatureFacade$clearCurrentDeviceRuntime$1;
        dVar.getClass();
        if (continuationImpl instanceof DefaultMimiFeatureFacade$clearCurrentDeviceRuntime$1) {
            defaultMimiFeatureFacade$clearCurrentDeviceRuntime$1 = (DefaultMimiFeatureFacade$clearCurrentDeviceRuntime$1) continuationImpl;
            int i3 = defaultMimiFeatureFacade$clearCurrentDeviceRuntime$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                defaultMimiFeatureFacade$clearCurrentDeviceRuntime$1.label = i3 - Integer.MIN_VALUE;
            } else {
                defaultMimiFeatureFacade$clearCurrentDeviceRuntime$1 = new DefaultMimiFeatureFacade$clearCurrentDeviceRuntime$1(dVar, continuationImpl);
            }
        } else {
            defaultMimiFeatureFacade$clearCurrentDeviceRuntime$1 = new DefaultMimiFeatureFacade$clearCurrentDeviceRuntime$1(dVar, continuationImpl);
        }
        Object obj = defaultMimiFeatureFacade$clearCurrentDeviceRuntime$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = defaultMimiFeatureFacade$clearCurrentDeviceRuntime$1.label;
        if (i10 == 0) {
            kotlin.f.b(obj);
            dVar.g();
            dVar.f29316h.f(str);
            com.ugreen.mimi.sdk.b bVar = dVar.f29317i;
            defaultMimiFeatureFacade$clearCurrentDeviceRuntime$1.label = 1;
            if (bVar.f(defaultMimiFeatureFacade$clearCurrentDeviceRuntime$1) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
        }
        dVar.f29313e.f();
        dVar.f29325s = null;
        dVar.f29321o = null;
        dVar.k = null;
        dVar.f29322p = null;
        U0 u3 = dVar.f29314f;
        u3.getClass();
        u3.l(null, j.f3096a);
        return kotlin.m.f33901a;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x006c  */
    /* JADX WARN: Code duplicated, block: B:34:0x0074  */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    public static final Object b(d dVar, b bVar, ContinuationImpl continuationImpl) {
        DefaultMimiFeatureFacade$handleConfirmedProfileReset$1 defaultMimiFeatureFacade$handleConfirmedProfileReset$1;
        Object objM708constructorimpl;
        a aVarA;
        U0 u3 = dVar.f29314f;
        com.ugreen.mimi.sdk.b bVar2 = dVar.f29317i;
        if (continuationImpl instanceof DefaultMimiFeatureFacade$handleConfirmedProfileReset$1) {
            defaultMimiFeatureFacade$handleConfirmedProfileReset$1 = (DefaultMimiFeatureFacade$handleConfirmedProfileReset$1) continuationImpl;
            int i3 = defaultMimiFeatureFacade$handleConfirmedProfileReset$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                defaultMimiFeatureFacade$handleConfirmedProfileReset$1.label = i3 - Integer.MIN_VALUE;
            } else {
                defaultMimiFeatureFacade$handleConfirmedProfileReset$1 = new DefaultMimiFeatureFacade$handleConfirmedProfileReset$1(dVar, continuationImpl);
            }
        } else {
            defaultMimiFeatureFacade$handleConfirmedProfileReset$1 = new DefaultMimiFeatureFacade$handleConfirmedProfileReset$1(dVar, continuationImpl);
        }
        DefaultMimiFeatureFacade$handleConfirmedProfileReset$1 defaultMimiFeatureFacade$handleConfirmedProfileReset$2 = defaultMimiFeatureFacade$handleConfirmedProfileReset$1;
        Object obj = defaultMimiFeatureFacade$handleConfirmedProfileReset$2.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = defaultMimiFeatureFacade$handleConfirmedProfileReset$2.label;
        kotlin.m mVar = kotlin.m.f33901a;
        try {
            if (i10 == 0) {
                kotlin.f.b(obj);
                K9.b bVar3 = dVar.f29321o;
                dVar.g();
                a aVar = dVar.f29325s;
                if (aVar == null) {
                    aVarA = null;
                } else {
                    if (aVar.f29303a.equals(bVar.c)) {
                        if (!kotlin.jvm.internal.h.b(aVar.f29304b, bVar3 != null ? q(bVar3) : null) || !bVar2.h(aVar.f29305d)) {
                            aVar = null;
                        }
                    } else {
                        aVar = null;
                    }
                    if (aVar != null) {
                        aVarA = a.a(aVar, null);
                    } else {
                        aVarA = null;
                    }
                }
                dVar.f29325s = aVarA;
                K9.h hVar = new K9.h(bVar.c);
                u3.getClass();
                u3.l(null, hVar);
                if (bVar3 != null) {
                    dVar.f29323q = new c(bVar, bVar3, new e(bVar2.f29365i.get()));
                    D.A(dVar.f29312d, null, null, new DefaultMimiFeatureFacade$handleConfirmedProfileReset$3(dVar, null), 3);
                    i iVar = dVar.f29310a;
                    String str = bVar.f29306a;
                    String str2 = bVar.f29307b;
                    String str3 = bVar3.f3087h;
                    String str4 = bVar3.f3082b;
                    defaultMimiFeatureFacade$handleConfirmedProfileReset$2.label = 1;
                    if (iVar.i(str, str2, str3, str4, defaultMimiFeatureFacade$handleConfirmedProfileReset$2) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                }
                return mVar;
            }
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
            objM708constructorimpl = Result.m708constructorimpl(mVar);
        } catch (Throwable th) {
            objM708constructorimpl = Result.m708constructorimpl(kotlin.f.a(th));
        }
        Throwable thM711exceptionOrNullimpl = Result.m711exceptionOrNullimpl(objM708constructorimpl);
        if (thM711exceptionOrNullimpl != null) {
            K9.f fVar = new K9.f(MimiStage.IDENTITY, o(thM711exceptionOrNullimpl), true);
            u3.getClass();
            u3.l(null, fVar);
        }
        return mVar;
    }

    public static final boolean c(d dVar, b bVar, long j) {
        return dVar.f29320n == j && kotlin.jvm.internal.h.b(dVar.j, bVar);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    public static final Object d(d dVar, String str, ContinuationImpl continuationImpl) {
        DefaultMimiFeatureFacade$teardownFailedPreparation$1 defaultMimiFeatureFacade$teardownFailedPreparation$1;
        dVar.getClass();
        if (continuationImpl instanceof DefaultMimiFeatureFacade$teardownFailedPreparation$1) {
            defaultMimiFeatureFacade$teardownFailedPreparation$1 = (DefaultMimiFeatureFacade$teardownFailedPreparation$1) continuationImpl;
            int i3 = defaultMimiFeatureFacade$teardownFailedPreparation$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                defaultMimiFeatureFacade$teardownFailedPreparation$1.label = i3 - Integer.MIN_VALUE;
            } else {
                defaultMimiFeatureFacade$teardownFailedPreparation$1 = new DefaultMimiFeatureFacade$teardownFailedPreparation$1(dVar, continuationImpl);
            }
        } else {
            defaultMimiFeatureFacade$teardownFailedPreparation$1 = new DefaultMimiFeatureFacade$teardownFailedPreparation$1(dVar, continuationImpl);
        }
        Object obj = defaultMimiFeatureFacade$teardownFailedPreparation$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = defaultMimiFeatureFacade$teardownFailedPreparation$1.label;
        if (i10 == 0) {
            kotlin.f.b(obj);
            dVar.s();
            dVar.g();
            dVar.f29316h.b(str);
            com.ugreen.mimi.sdk.b bVar = dVar.f29317i;
            defaultMimiFeatureFacade$teardownFailedPreparation$1.label = 1;
            if (bVar.f(defaultMimiFeatureFacade$teardownFailedPreparation$1) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
        }
        dVar.f29313e.f();
        dVar.f29325s = null;
        dVar.k = null;
        dVar.f29322p = null;
        return kotlin.m.f33901a;
    }

    public static String o(Throwable th) {
        String message = th.getMessage();
        if (message != null) {
            if (q.N0(message)) {
                message = null;
            }
            if (message != null) {
                return message;
            }
        }
        return th.getClass().getSimpleName();
    }

    public static String q(K9.b bVar) {
        String str = bVar.f3082b;
        String str2 = bVar.f3087h;
        String str3 = bVar.c;
        int i3 = bVar.f3083d;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str);
        sb2.append("|");
        sb2.append(str2);
        sb2.append("|");
        sb2.append(str3);
        return d1.r(sb2, i3, "|");
    }

    /* JADX WARN: Code duplicated, block: B:44:0x009f  */
    /* JADX WARN: Code duplicated, block: B:46:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:47:0x00af  */
    /* JADX WARN: Code duplicated, block: B:49:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:50:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:54:0x00c8 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:55:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    public final Object e(K9.b bVar, ContinuationImpl continuationImpl) {
        DefaultMimiFeatureFacade$activateForNewAnonymousUser$1 defaultMimiFeatureFacade$activateForNewAnonymousUser$1;
        K9.b bVar2;
        int i3;
        K9.b bVar3;
        Object objB;
        Boolean boolValueOf;
        Double d10;
        Object objE;
        com.ugreen.mimi.sdk.b bVar4 = this.f29317i;
        com.ugreen.mimi.sdk.d dVar = this.f29313e;
        if (continuationImpl instanceof DefaultMimiFeatureFacade$activateForNewAnonymousUser$1) {
            defaultMimiFeatureFacade$activateForNewAnonymousUser$1 = (DefaultMimiFeatureFacade$activateForNewAnonymousUser$1) continuationImpl;
            int i10 = defaultMimiFeatureFacade$activateForNewAnonymousUser$1.label;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                defaultMimiFeatureFacade$activateForNewAnonymousUser$1.label = i10 - Integer.MIN_VALUE;
            } else {
                defaultMimiFeatureFacade$activateForNewAnonymousUser$1 = new DefaultMimiFeatureFacade$activateForNewAnonymousUser$1(this, continuationImpl);
            }
        } else {
            defaultMimiFeatureFacade$activateForNewAnonymousUser$1 = new DefaultMimiFeatureFacade$activateForNewAnonymousUser$1(this, continuationImpl);
        }
        DefaultMimiFeatureFacade$activateForNewAnonymousUser$1 defaultMimiFeatureFacade$activateForNewAnonymousUser$2 = defaultMimiFeatureFacade$activateForNewAnonymousUser$1;
        Object obj = defaultMimiFeatureFacade$activateForNewAnonymousUser$2.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = defaultMimiFeatureFacade$activateForNewAnonymousUser$2.label;
        if (i11 == 0) {
            kotlin.f.b(obj);
            this.f29316h.b("Mimi current device requires a new hearing test");
            int i12 = (dVar.e() == null && bVar4.f29364h.getValue() == null) ? 0 : 1;
            defaultMimiFeatureFacade$activateForNewAnonymousUser$2.L$0 = bVar;
            defaultMimiFeatureFacade$activateForNewAnonymousUser$2.I$0 = i12;
            defaultMimiFeatureFacade$activateForNewAnonymousUser$2.label = 1;
            if (bVar4.f(defaultMimiFeatureFacade$activateForNewAnonymousUser$2) != coroutineSingletons) {
                bVar2 = bVar;
                i3 = i12;
            }
            return coroutineSingletons;
        }
        if (i11 == 1) {
            i3 = defaultMimiFeatureFacade$activateForNewAnonymousUser$2.I$0;
            bVar2 = (K9.b) defaultMimiFeatureFacade$activateForNewAnonymousUser$2.L$0;
            kotlin.f.b(obj);
        } else {
            if (i11 != 2) {
                if (i11 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.f.b(obj);
                return obj;
            }
            bVar3 = (K9.b) defaultMimiFeatureFacade$activateForNewAnonymousUser$2.L$0;
            kotlin.f.b(obj);
        }
        bVar2 = bVar3;
        if (dVar.e() != null) {
            throw new IllegalStateException("Mimi user was not cleared for a new device hearing test");
        }
        com.ugreen.mimi.sdk.b bVar5 = this.f29317i;
        m mVar = this.f29326t;
        if (bVar2 != null) {
            boolValueOf = Boolean.valueOf(bVar2.f3084e);
        } else {
            boolValueOf = null;
        }
        if (bVar2 != null) {
            d10 = new Double(bVar2.f3085f);
        } else {
            d10 = null;
        }
        MimiProcessingSessionMode mimiProcessingSessionMode = MimiProcessingSessionMode.ACTIVE;
        defaultMimiFeatureFacade$activateForNewAnonymousUser$2.L$0 = null;
        defaultMimiFeatureFacade$activateForNewAnonymousUser$2.label = 3;
        objE = bVar5.e(mVar, boolValueOf, d10, mimiProcessingSessionMode, defaultMimiFeatureFacade$activateForNewAnonymousUser$2);
        if (objE == coroutineSingletons) {
            return coroutineSingletons;
        }
        return objE;
        if (i3 != 0) {
            defaultMimiFeatureFacade$activateForNewAnonymousUser$2.L$0 = bVar2;
            defaultMimiFeatureFacade$activateForNewAnonymousUser$2.label = 2;
            Object obj2 = kotlin.m.f33901a;
            if (dVar.f29373g && (objB = ((io.mimi.sdk.core.internal.user.a) io.mimi.sdk.core.d.f31337b.e()).b(defaultMimiFeatureFacade$activateForNewAnonymousUser$2)) == coroutineSingletons) {
                obj2 = objB;
            }
            if (obj2 != coroutineSingletons) {
                bVar3 = bVar2;
                bVar2 = bVar3;
                if (dVar.e() != null) {
                    throw new IllegalStateException("Mimi user was not cleared for a new device hearing test");
                }
                com.ugreen.mimi.sdk.b bVar6 = this.f29317i;
                m mVar2 = this.f29326t;
                if (bVar2 != null) {
                    boolValueOf = Boolean.valueOf(bVar2.f3084e);
                } else {
                    boolValueOf = null;
                }
                if (bVar2 != null) {
                    d10 = new Double(bVar2.f3085f);
                } else {
                    d10 = null;
                }
                MimiProcessingSessionMode mimiProcessingSessionMode2 = MimiProcessingSessionMode.ACTIVE;
                defaultMimiFeatureFacade$activateForNewAnonymousUser$2.L$0 = null;
                defaultMimiFeatureFacade$activateForNewAnonymousUser$2.label = 3;
                objE = bVar6.e(mVar2, boolValueOf, d10, mimiProcessingSessionMode2, defaultMimiFeatureFacade$activateForNewAnonymousUser$2);
                if (objE == coroutineSingletons) {
                    return objE;
                }
            }
        } else {
            if (dVar.e() != null) {
                throw new IllegalStateException("Mimi user was not cleared for a new device hearing test");
            }
            com.ugreen.mimi.sdk.b bVar7 = this.f29317i;
            m mVar3 = this.f29326t;
            if (bVar2 != null) {
                boolValueOf = Boolean.valueOf(bVar2.f3084e);
            } else {
                boolValueOf = null;
            }
            if (bVar2 != null) {
                d10 = new Double(bVar2.f3085f);
            } else {
                d10 = null;
            }
            MimiProcessingSessionMode mimiProcessingSessionMode3 = MimiProcessingSessionMode.ACTIVE;
            defaultMimiFeatureFacade$activateForNewAnonymousUser$2.L$0 = null;
            defaultMimiFeatureFacade$activateForNewAnonymousUser$2.label = 3;
            objE = bVar7.e(mVar3, boolValueOf, d10, mimiProcessingSessionMode3, defaultMimiFeatureFacade$activateForNewAnonymousUser$2);
            if (objE == coroutineSingletons) {
                return objE;
            }
        }
        return coroutineSingletons;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object f(ContinuationImpl continuationImpl) throws Throwable {
        DefaultMimiFeatureFacade$clearDeviceSettings$1 defaultMimiFeatureFacade$clearDeviceSettings$1;
        kotlinx.coroutines.sync.d dVar;
        kotlinx.coroutines.sync.a aVar;
        kotlinx.coroutines.sync.a aVar2;
        Throwable th;
        kotlinx.coroutines.sync.a aVar3;
        Object value;
        if (continuationImpl instanceof DefaultMimiFeatureFacade$clearDeviceSettings$1) {
            defaultMimiFeatureFacade$clearDeviceSettings$1 = (DefaultMimiFeatureFacade$clearDeviceSettings$1) continuationImpl;
            int i3 = defaultMimiFeatureFacade$clearDeviceSettings$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                defaultMimiFeatureFacade$clearDeviceSettings$1.label = i3 - Integer.MIN_VALUE;
            } else {
                defaultMimiFeatureFacade$clearDeviceSettings$1 = new DefaultMimiFeatureFacade$clearDeviceSettings$1(this, continuationImpl);
            }
        } else {
            defaultMimiFeatureFacade$clearDeviceSettings$1 = new DefaultMimiFeatureFacade$clearDeviceSettings$1(this, continuationImpl);
        }
        Object obj = defaultMimiFeatureFacade$clearDeviceSettings$1.result;
        Object obj2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = defaultMimiFeatureFacade$clearDeviceSettings$1.label;
        try {
            if (i10 == 0) {
                kotlin.f.b(obj);
                dVar = this.c;
                defaultMimiFeatureFacade$clearDeviceSettings$1.L$0 = dVar;
                defaultMimiFeatureFacade$clearDeviceSettings$1.label = 1;
                if (dVar.c(defaultMimiFeatureFacade$clearDeviceSettings$1) != obj2) {
                }
                aVar = dVar;
                return obj2;
            }
            if (i10 != 1) {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                aVar2 = (kotlinx.coroutines.sync.a) defaultMimiFeatureFacade$clearDeviceSettings$1.L$0;
                try {
                    kotlin.f.b(obj);
                    value = ((Result) obj).getValue();
                    aVar3 = aVar2;
                    ((kotlinx.coroutines.sync.d) aVar3).e(null);
                    return value;
                } catch (Throwable th2) {
                    th = th2;
                    ((kotlinx.coroutines.sync.d) aVar2).e(null);
                    throw th;
                }
            }
            kotlinx.coroutines.sync.a aVar4 = (kotlinx.coroutines.sync.a) defaultMimiFeatureFacade$clearDeviceSettings$1.L$0;
            kotlin.f.b(obj);
            aVar = aVar4;
            aVar = dVar;
            MimiStage mimiStage = MimiStage.PROCESSING_SESSION;
            Function1 defaultMimiFeatureFacade$clearDeviceSettings$2$1 = new DefaultMimiFeatureFacade$clearDeviceSettings$2$1(this, null);
            defaultMimiFeatureFacade$clearDeviceSettings$1.L$0 = aVar;
            defaultMimiFeatureFacade$clearDeviceSettings$1.label = 2;
            Object objN = n(mimiStage, defaultMimiFeatureFacade$clearDeviceSettings$2$1, defaultMimiFeatureFacade$clearDeviceSettings$1);
            if (objN != obj2) {
                aVar3 = aVar;
                value = objN;
                ((kotlinx.coroutines.sync.d) aVar3).e(null);
                return value;
            }
            aVar = dVar;
            return obj2;
        } catch (Throwable th3) {
            aVar2 = aVar;
            th = th3;
            ((kotlinx.coroutines.sync.d) aVar2).e(null);
            throw th;
        }
    }

    public final void g() {
        x0 x0Var = this.f29324r;
        if (x0Var != null) {
            x0Var.a(null);
        }
        this.f29324r = null;
        this.f29323q = null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object h(String str, ContinuationImpl continuationImpl) throws Throwable {
        DefaultMimiFeatureFacade$disconnectDevice$1 defaultMimiFeatureFacade$disconnectDevice$1;
        kotlinx.coroutines.sync.d dVar;
        kotlinx.coroutines.sync.a aVar;
        Throwable th;
        kotlinx.coroutines.sync.a aVar2;
        Object value;
        kotlinx.coroutines.sync.a aVar3;
        if (continuationImpl instanceof DefaultMimiFeatureFacade$disconnectDevice$1) {
            defaultMimiFeatureFacade$disconnectDevice$1 = (DefaultMimiFeatureFacade$disconnectDevice$1) continuationImpl;
            int i3 = defaultMimiFeatureFacade$disconnectDevice$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                defaultMimiFeatureFacade$disconnectDevice$1.label = i3 - Integer.MIN_VALUE;
            } else {
                defaultMimiFeatureFacade$disconnectDevice$1 = new DefaultMimiFeatureFacade$disconnectDevice$1(this, continuationImpl);
            }
        } else {
            defaultMimiFeatureFacade$disconnectDevice$1 = new DefaultMimiFeatureFacade$disconnectDevice$1(this, continuationImpl);
        }
        Object obj = defaultMimiFeatureFacade$disconnectDevice$1.result;
        Object obj2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = defaultMimiFeatureFacade$disconnectDevice$1.label;
        try {
            if (i10 == 0) {
                kotlin.f.b(obj);
                defaultMimiFeatureFacade$disconnectDevice$1.L$0 = str;
                dVar = this.c;
                defaultMimiFeatureFacade$disconnectDevice$1.L$1 = dVar;
                defaultMimiFeatureFacade$disconnectDevice$1.label = 1;
                if (dVar.c(defaultMimiFeatureFacade$disconnectDevice$1) != obj2) {
                }
                aVar = dVar;
                return obj2;
            }
            if (i10 != 1) {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                aVar2 = (kotlinx.coroutines.sync.a) defaultMimiFeatureFacade$disconnectDevice$1.L$0;
                try {
                    kotlin.f.b(obj);
                    value = ((Result) obj).getValue();
                    aVar3 = aVar2;
                    ((kotlinx.coroutines.sync.d) aVar3).e(null);
                    return value;
                } catch (Throwable th2) {
                    th = th2;
                    ((kotlinx.coroutines.sync.d) aVar2).e(null);
                    throw th;
                }
            }
            kotlinx.coroutines.sync.a aVar4 = (kotlinx.coroutines.sync.a) defaultMimiFeatureFacade$disconnectDevice$1.L$1;
            String str2 = (String) defaultMimiFeatureFacade$disconnectDevice$1.L$0;
            kotlin.f.b(obj);
            aVar = aVar4;
            str = str2;
            aVar = dVar;
            MimiStage mimiStage = MimiStage.PROCESSING_SESSION;
            Function1 defaultMimiFeatureFacade$disconnectDevice$2$1 = new DefaultMimiFeatureFacade$disconnectDevice$2$1(this, str, null);
            defaultMimiFeatureFacade$disconnectDevice$1.L$0 = aVar;
            defaultMimiFeatureFacade$disconnectDevice$1.L$1 = null;
            defaultMimiFeatureFacade$disconnectDevice$1.label = 2;
            Object objN = n(mimiStage, defaultMimiFeatureFacade$disconnectDevice$2$1, defaultMimiFeatureFacade$disconnectDevice$1);
            if (objN != obj2) {
                kotlinx.coroutines.sync.a aVar5 = aVar;
                value = objN;
                aVar3 = aVar5;
                ((kotlinx.coroutines.sync.d) aVar3).e(null);
                return value;
            }
            aVar = dVar;
            return obj2;
        } catch (Throwable th3) {
            kotlinx.coroutines.sync.a aVar6 = aVar;
            th = th3;
            aVar2 = aVar6;
            ((kotlinx.coroutines.sync.d) aVar2).e(null);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v17, types: [kotlinx.coroutines.sync.a] */
    /* JADX WARN: Type inference failed for: r0v2, types: [com.ugreen.mimi.api.DefaultMimiFeatureFacade$onUserLogout$1, kotlin.coroutines.Continuation, kotlin.coroutines.jvm.internal.ContinuationImpl] */
    /* JADX WARN: Type inference failed for: r0v20 */
    /* JADX WARN: Type inference failed for: r0v21 */
    /* JADX WARN: Type inference failed for: r0v22 */
    /* JADX WARN: Type inference failed for: r0v23 */
    /* JADX WARN: Type inference failed for: r0v24 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r8v0, types: [com.ugreen.mimi.api.d] */
    /* JADX WARN: Type inference failed for: r9v16 */
    /* JADX WARN: Type inference failed for: r9v18 */
    /* JADX WARN: Type inference failed for: r9v3, types: [java.lang.Object, kotlinx.coroutines.sync.d] */
    /* JADX WARN: Type inference failed for: r9v4, types: [java.lang.Object] */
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
    public final Object i(ContinuationImpl continuationImpl) {
        ?? defaultMimiFeatureFacade$onUserLogout$1;
        ?? r10;
        ?? r11;
        ?? r3;
        Throwable th;
        Object objM708constructorimpl;
        ?? r5;
        if (continuationImpl instanceof DefaultMimiFeatureFacade$onUserLogout$1) {
            DefaultMimiFeatureFacade$onUserLogout$1 defaultMimiFeatureFacade$onUserLogout$2 = (DefaultMimiFeatureFacade$onUserLogout$1) continuationImpl;
            int i3 = defaultMimiFeatureFacade$onUserLogout$2.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                defaultMimiFeatureFacade$onUserLogout$2.label = i3 - Integer.MIN_VALUE;
                defaultMimiFeatureFacade$onUserLogout$1 = defaultMimiFeatureFacade$onUserLogout$2;
            } else {
                defaultMimiFeatureFacade$onUserLogout$1 = new DefaultMimiFeatureFacade$onUserLogout$1(this, continuationImpl);
            }
        } else {
            defaultMimiFeatureFacade$onUserLogout$1 = new DefaultMimiFeatureFacade$onUserLogout$1(this, continuationImpl);
        }
        Object obj = defaultMimiFeatureFacade$onUserLogout$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = defaultMimiFeatureFacade$onUserLogout$1.label;
        U0 u3 = this.f29314f;
        try {
            try {
                if (i10 == 0) {
                    kotlin.f.b(obj);
                    r10 = this.c;
                    defaultMimiFeatureFacade$onUserLogout$1.L$0 = r10;
                    defaultMimiFeatureFacade$onUserLogout$1.label = 1;
                    if (r10.c(defaultMimiFeatureFacade$onUserLogout$1) != coroutineSingletons) {
                    }
                    r11 = r10;
                    return coroutineSingletons;
                }
                if (i10 != 1) {
                    if (i10 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    r3 = (kotlinx.coroutines.sync.a) defaultMimiFeatureFacade$onUserLogout$1.L$0;
                    try {
                        kotlin.f.b(obj);
                        r3 = r3;
                        this.j = null;
                        k kVar = k.f3097a;
                        u3.getClass();
                        u3.l(null, kVar);
                        objM708constructorimpl = Result.m708constructorimpl(kotlin.m.f33901a);
                        r5 = r3;
                    } catch (CancellationException e10) {
                        throw e10;
                    } catch (Throwable th2) {
                        th = th2;
                        K9.f fVar = new K9.f(MimiStage.LOGOUT, o(th), true);
                        u3.getClass();
                        u3.l(null, fVar);
                        objM708constructorimpl = Result.m708constructorimpl(kotlin.f.a(th));
                        r5 = r3;
                    }
                    ((kotlinx.coroutines.sync.d) r5).e(null);
                    return objM708constructorimpl;
                }
                kotlinx.coroutines.sync.a aVar = (kotlinx.coroutines.sync.a) defaultMimiFeatureFacade$onUserLogout$1.L$0;
                kotlin.f.b(obj);
                r11 = aVar;
                r11 = r10;
                defaultMimiFeatureFacade$onUserLogout$1.L$0 = r11;
                defaultMimiFeatureFacade$onUserLogout$1.label = 2;
                if (t(true, true, defaultMimiFeatureFacade$onUserLogout$1) != coroutineSingletons) {
                    r3 = r11;
                    this.j = null;
                    k kVar2 = k.f3097a;
                    u3.getClass();
                    u3.l(null, kVar2);
                    objM708constructorimpl = Result.m708constructorimpl(kotlin.m.f33901a);
                    r5 = r3;
                    ((kotlinx.coroutines.sync.d) r5).e(null);
                    return objM708constructorimpl;
                }
                r11 = r10;
                return coroutineSingletons;
            } catch (CancellationException e11) {
                throw e11;
            } catch (Throwable th3) {
                r3 = r11;
                th = th3;
                K9.f fVar2 = new K9.f(MimiStage.LOGOUT, o(th), true);
                u3.getClass();
                u3.l(null, fVar2);
                objM708constructorimpl = Result.m708constructorimpl(kotlin.f.a(th));
                r5 = r3;
            }
        } catch (Throwable th4) {
            ((kotlinx.coroutines.sync.d) defaultMimiFeatureFacade$onUserLogout$1).e(null);
            throw th4;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object j(ContinuationImpl continuationImpl) {
        DefaultMimiFeatureFacade$prepareForDeviceSwitch$1 defaultMimiFeatureFacade$prepareForDeviceSwitch$1;
        if (continuationImpl instanceof DefaultMimiFeatureFacade$prepareForDeviceSwitch$1) {
            defaultMimiFeatureFacade$prepareForDeviceSwitch$1 = (DefaultMimiFeatureFacade$prepareForDeviceSwitch$1) continuationImpl;
            int i3 = defaultMimiFeatureFacade$prepareForDeviceSwitch$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                defaultMimiFeatureFacade$prepareForDeviceSwitch$1.label = i3 - Integer.MIN_VALUE;
            } else {
                defaultMimiFeatureFacade$prepareForDeviceSwitch$1 = new DefaultMimiFeatureFacade$prepareForDeviceSwitch$1(this, continuationImpl);
            }
        } else {
            defaultMimiFeatureFacade$prepareForDeviceSwitch$1 = new DefaultMimiFeatureFacade$prepareForDeviceSwitch$1(this, continuationImpl);
        }
        Object obj = defaultMimiFeatureFacade$prepareForDeviceSwitch$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = defaultMimiFeatureFacade$prepareForDeviceSwitch$1.label;
        if (i10 == 0) {
            kotlin.f.b(obj);
            s();
            g();
            this.f29316h.b("Mimi physical device is being switched");
            defaultMimiFeatureFacade$prepareForDeviceSwitch$1.label = 1;
            if (this.f29317i.f(defaultMimiFeatureFacade$prepareForDeviceSwitch$1) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
        }
        this.f29313e.f();
        this.f29325s = null;
        this.k = null;
        this.f29322p = null;
        return kotlin.m.f33901a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object k(String str, String str2, ContinuationImpl continuationImpl) throws Throwable {
        DefaultMimiFeatureFacade$prepareForUse$1 defaultMimiFeatureFacade$prepareForUse$1;
        kotlinx.coroutines.sync.d dVar;
        kotlinx.coroutines.sync.a aVar;
        kotlinx.coroutines.sync.a aVar2;
        Object objL;
        kotlinx.coroutines.sync.a aVar3;
        if (continuationImpl instanceof DefaultMimiFeatureFacade$prepareForUse$1) {
            defaultMimiFeatureFacade$prepareForUse$1 = (DefaultMimiFeatureFacade$prepareForUse$1) continuationImpl;
            int i3 = defaultMimiFeatureFacade$prepareForUse$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                defaultMimiFeatureFacade$prepareForUse$1.label = i3 - Integer.MIN_VALUE;
            } else {
                defaultMimiFeatureFacade$prepareForUse$1 = new DefaultMimiFeatureFacade$prepareForUse$1(this, continuationImpl);
            }
        } else {
            defaultMimiFeatureFacade$prepareForUse$1 = new DefaultMimiFeatureFacade$prepareForUse$1(this, continuationImpl);
        }
        Object obj = defaultMimiFeatureFacade$prepareForUse$1.result;
        Object obj2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = defaultMimiFeatureFacade$prepareForUse$1.label;
        try {
            if (i10 == 0) {
                kotlin.f.b(obj);
                defaultMimiFeatureFacade$prepareForUse$1.L$0 = str;
                defaultMimiFeatureFacade$prepareForUse$1.L$1 = str2;
                dVar = this.c;
                defaultMimiFeatureFacade$prepareForUse$1.L$2 = dVar;
                defaultMimiFeatureFacade$prepareForUse$1.label = 1;
                if (dVar.c(defaultMimiFeatureFacade$prepareForUse$1) != obj2) {
                }
                aVar = dVar;
                return obj2;
            }
            if (i10 != 1) {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                aVar2 = (kotlinx.coroutines.sync.a) defaultMimiFeatureFacade$prepareForUse$1.L$0;
                try {
                    kotlin.f.b(obj);
                    objL = ((Result) obj).getValue();
                    aVar3 = aVar2;
                    ((kotlinx.coroutines.sync.d) aVar3).e(null);
                    return objL;
                } catch (Throwable th) {
                    th = th;
                    ((kotlinx.coroutines.sync.d) aVar2).e(null);
                    throw th;
                }
            }
            kotlinx.coroutines.sync.a aVar4 = (kotlinx.coroutines.sync.a) defaultMimiFeatureFacade$prepareForUse$1.L$2;
            str2 = (String) defaultMimiFeatureFacade$prepareForUse$1.L$1;
            String str3 = (String) defaultMimiFeatureFacade$prepareForUse$1.L$0;
            kotlin.f.b(obj);
            aVar = aVar4;
            str = str3;
            aVar = dVar;
            defaultMimiFeatureFacade$prepareForUse$1.L$0 = aVar;
            defaultMimiFeatureFacade$prepareForUse$1.L$1 = null;
            defaultMimiFeatureFacade$prepareForUse$1.L$2 = null;
            defaultMimiFeatureFacade$prepareForUse$1.label = 2;
            objL = l(str, str2, defaultMimiFeatureFacade$prepareForUse$1);
            if (objL != obj2) {
                aVar3 = aVar;
                ((kotlinx.coroutines.sync.d) aVar3).e(null);
                return objL;
            }
            aVar = dVar;
            return obj2;
        } catch (Throwable th2) {
            th = th2;
            aVar2 = aVar;
            ((kotlinx.coroutines.sync.d) aVar2).e(null);
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0229 A[Catch: CancellationException -> 0x0067, all -> 0x00ee, TryCatch #4 {CancellationException -> 0x0067, blocks: (B:16:0x005e, B:164:0x03ad, B:166:0x03ba, B:168:0x03c3, B:170:0x03d9, B:174:0x03e5, B:175:0x03f9, B:177:0x0401, B:179:0x0407, B:181:0x041f, B:183:0x0429, B:185:0x0433, B:186:0x0442, B:188:0x0447, B:189:0x044e, B:23:0x0080, B:149:0x035f, B:151:0x036b, B:153:0x0383, B:154:0x038a, B:28:0x009f, B:139:0x032f, B:145:0x0355, B:33:0x00bf, B:118:0x02c1, B:120:0x02cd, B:122:0x02d1, B:124:0x02d7, B:134:0x02fd, B:135:0x02ff, B:127:0x02e7, B:128:0x02ee, B:129:0x02ef, B:130:0x02f6, B:36:0x00d8, B:115:0x029e, B:39:0x00e9, B:104:0x024a, B:109:0x025b, B:111:0x0267, B:157:0x038f, B:158:0x0396, B:159:0x0397, B:160:0x0399, B:95:0x01ec, B:97:0x0210, B:98:0x0219, B:100:0x0229), top: B:205:0x002d }] */
    /* JADX WARN: Code duplicated, block: B:102:0x0242  */
    /* JADX WARN: Code duplicated, block: B:103:0x0244  */
    /* JADX WARN: Code duplicated, block: B:106:0x0252  */
    /* JADX WARN: Code duplicated, block: B:108:0x0259 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:109:0x025b A[Catch: CancellationException -> 0x0067, all -> 0x02f7, TRY_ENTER, TryCatch #1 {all -> 0x02f7, blocks: (B:109:0x025b, B:111:0x0267, B:157:0x038f, B:158:0x0396, B:159:0x0397), top: B:207:0x0257 }] */
    /* JADX WARN: Code duplicated, block: B:111:0x0267 A[Catch: CancellationException -> 0x0067, all -> 0x02f7, TRY_LEAVE, TryCatch #1 {all -> 0x02f7, blocks: (B:109:0x025b, B:111:0x0267, B:157:0x038f, B:158:0x0396, B:159:0x0397), top: B:207:0x0257 }] */
    /* JADX WARN: Code duplicated, block: B:114:0x0299  */
    /* JADX WARN: Code duplicated, block: B:117:0x02bf  */
    /* JADX WARN: Code duplicated, block: B:118:0x02c1 A[Catch: CancellationException -> 0x0067, all -> 0x00a7, PHI: r0 r2 r6 r8
  0x02c1: PHI (r0v42 K9.b) = (r0v36 K9.b), (r0v47 K9.b) binds: [B:116:0x02bd, B:33:0x00bf] A[DONT_GENERATE, DONT_INLINE]
  0x02c1: PHI (r2v40 java.lang.String) = (r2v34 java.lang.String), (r2v45 java.lang.String) binds: [B:116:0x02bd, B:33:0x00bf] A[DONT_GENERATE, DONT_INLINE]
  0x02c1: PHI (r6v42 K9.b) = (r6v37 K9.b), (r6v44 K9.b) binds: [B:116:0x02bd, B:33:0x00bf] A[DONT_GENERATE, DONT_INLINE]
  0x02c1: PHI (r8v13 com.ugreen.mimi.api.b) = (r8v6 com.ugreen.mimi.api.b), (r8v15 com.ugreen.mimi.api.b) binds: [B:116:0x02bd, B:33:0x00bf] A[DONT_GENERATE, DONT_INLINE], TryCatch #2 {all -> 0x00a7, blocks: (B:28:0x009f, B:33:0x00bf, B:118:0x02c1, B:120:0x02cd, B:122:0x02d1, B:124:0x02d7, B:134:0x02fd, B:127:0x02e7, B:128:0x02ee, B:129:0x02ef, B:130:0x02f6, B:36:0x00d8, B:115:0x029e), top: B:205:0x002d }] */
    /* JADX WARN: Code duplicated, block: B:120:0x02cd A[Catch: CancellationException -> 0x0067, all -> 0x00a7, TryCatch #2 {all -> 0x00a7, blocks: (B:28:0x009f, B:33:0x00bf, B:118:0x02c1, B:120:0x02cd, B:122:0x02d1, B:124:0x02d7, B:134:0x02fd, B:127:0x02e7, B:128:0x02ee, B:129:0x02ef, B:130:0x02f6, B:36:0x00d8, B:115:0x029e), top: B:205:0x002d }] */
    /* JADX WARN: Code duplicated, block: B:122:0x02d1 A[Catch: CancellationException -> 0x0067, all -> 0x00a7, TryCatch #2 {all -> 0x00a7, blocks: (B:28:0x009f, B:33:0x00bf, B:118:0x02c1, B:120:0x02cd, B:122:0x02d1, B:124:0x02d7, B:134:0x02fd, B:127:0x02e7, B:128:0x02ee, B:129:0x02ef, B:130:0x02f6, B:36:0x00d8, B:115:0x029e), top: B:205:0x002d }] */
    /* JADX WARN: Code duplicated, block: B:123:0x02d6  */
    /* JADX WARN: Code duplicated, block: B:126:0x02e1  */
    /* JADX WARN: Code duplicated, block: B:127:0x02e7 A[Catch: CancellationException -> 0x0067, all -> 0x00a7, TryCatch #2 {all -> 0x00a7, blocks: (B:28:0x009f, B:33:0x00bf, B:118:0x02c1, B:120:0x02cd, B:122:0x02d1, B:124:0x02d7, B:134:0x02fd, B:127:0x02e7, B:128:0x02ee, B:129:0x02ef, B:130:0x02f6, B:36:0x00d8, B:115:0x029e), top: B:205:0x002d }] */
    /* JADX WARN: Code duplicated, block: B:129:0x02ef A[Catch: CancellationException -> 0x0067, all -> 0x00a7, TryCatch #2 {all -> 0x00a7, blocks: (B:28:0x009f, B:33:0x00bf, B:118:0x02c1, B:120:0x02cd, B:122:0x02d1, B:124:0x02d7, B:134:0x02fd, B:127:0x02e7, B:128:0x02ee, B:129:0x02ef, B:130:0x02f6, B:36:0x00d8, B:115:0x029e), top: B:205:0x002d }] */
    /* JADX WARN: Code duplicated, block: B:133:0x02fb  */
    /* JADX WARN: Code duplicated, block: B:138:0x0328  */
    /* JADX WARN: Code duplicated, block: B:141:0x034e  */
    /* JADX WARN: Code duplicated, block: B:142:0x0350  */
    /* JADX WARN: Code duplicated, block: B:144:0x0353  */
    /* JADX WARN: Code duplicated, block: B:145:0x0355 A[Catch: CancellationException -> 0x0067, all -> 0x0087, TryCatch #3 {all -> 0x0087, blocks: (B:170:0x03d9, B:174:0x03e5, B:175:0x03f9, B:177:0x0401, B:179:0x0407, B:181:0x041f, B:183:0x0429, B:185:0x0433, B:186:0x0442, B:188:0x0447, B:189:0x044e, B:23:0x0080, B:149:0x035f, B:151:0x036b, B:153:0x0383, B:154:0x038a, B:139:0x032f, B:145:0x0355), top: B:205:0x002d }] */
    /* JADX WARN: Code duplicated, block: B:148:0x035d  */
    /* JADX WARN: Code duplicated, block: B:151:0x036b A[Catch: CancellationException -> 0x0067, all -> 0x0087, TryCatch #3 {all -> 0x0087, blocks: (B:170:0x03d9, B:174:0x03e5, B:175:0x03f9, B:177:0x0401, B:179:0x0407, B:181:0x041f, B:183:0x0429, B:185:0x0433, B:186:0x0442, B:188:0x0447, B:189:0x044e, B:23:0x0080, B:149:0x035f, B:151:0x036b, B:153:0x0383, B:154:0x038a, B:139:0x032f, B:145:0x0355), top: B:205:0x002d }] */
    /* JADX WARN: Code duplicated, block: B:153:0x0383 A[Catch: CancellationException -> 0x0067, all -> 0x0087, TryCatch #3 {all -> 0x0087, blocks: (B:170:0x03d9, B:174:0x03e5, B:175:0x03f9, B:177:0x0401, B:179:0x0407, B:181:0x041f, B:183:0x0429, B:185:0x0433, B:186:0x0442, B:188:0x0447, B:189:0x044e, B:23:0x0080, B:149:0x035f, B:151:0x036b, B:153:0x0383, B:154:0x038a, B:139:0x032f, B:145:0x0355), top: B:205:0x002d }] */
    /* JADX WARN: Code duplicated, block: B:157:0x038f A[Catch: CancellationException -> 0x0067, all -> 0x02f7, TRY_ENTER, TryCatch #1 {all -> 0x02f7, blocks: (B:109:0x025b, B:111:0x0267, B:157:0x038f, B:158:0x0396, B:159:0x0397), top: B:207:0x0257 }] */
    /* JADX WARN: Code duplicated, block: B:159:0x0397 A[Catch: CancellationException -> 0x0067, all -> 0x02f7, TRY_LEAVE, TryCatch #1 {all -> 0x02f7, blocks: (B:109:0x025b, B:111:0x0267, B:157:0x038f, B:158:0x0396, B:159:0x0397), top: B:207:0x0257 }] */
    /* JADX WARN: Code duplicated, block: B:162:0x03aa  */
    /* JADX WARN: Code duplicated, block: B:163:0x03ac  */
    /* JADX WARN: Code duplicated, block: B:166:0x03ba A[Catch: all -> 0x0063, CancellationException -> 0x0067, TryCatch #0 {all -> 0x0063, blocks: (B:16:0x005e, B:164:0x03ad, B:166:0x03ba, B:168:0x03c3, B:160:0x0399), top: B:205:0x002d }] */
    /* JADX WARN: Code duplicated, block: B:167:0x03c1  */
    /* JADX WARN: Code duplicated, block: B:172:0x03e1  */
    /* JADX WARN: Code duplicated, block: B:173:0x03e3 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:177:0x0401 A[Catch: CancellationException -> 0x0067, all -> 0x0087, TryCatch #3 {all -> 0x0087, blocks: (B:170:0x03d9, B:174:0x03e5, B:175:0x03f9, B:177:0x0401, B:179:0x0407, B:181:0x041f, B:183:0x0429, B:185:0x0433, B:186:0x0442, B:188:0x0447, B:189:0x044e, B:23:0x0080, B:149:0x035f, B:151:0x036b, B:153:0x0383, B:154:0x038a, B:139:0x032f, B:145:0x0355), top: B:205:0x002d }] */
    /* JADX WARN: Code duplicated, block: B:178:0x0406  */
    /* JADX WARN: Code duplicated, block: B:181:0x041f A[Catch: CancellationException -> 0x0067, all -> 0x0087, TryCatch #3 {all -> 0x0087, blocks: (B:170:0x03d9, B:174:0x03e5, B:175:0x03f9, B:177:0x0401, B:179:0x0407, B:181:0x041f, B:183:0x0429, B:185:0x0433, B:186:0x0442, B:188:0x0447, B:189:0x044e, B:23:0x0080, B:149:0x035f, B:151:0x036b, B:153:0x0383, B:154:0x038a, B:139:0x032f, B:145:0x0355), top: B:205:0x002d }] */
    /* JADX WARN: Code duplicated, block: B:188:0x0447 A[Catch: CancellationException -> 0x0067, all -> 0x0087, TryCatch #3 {all -> 0x0087, blocks: (B:170:0x03d9, B:174:0x03e5, B:175:0x03f9, B:177:0x0401, B:179:0x0407, B:181:0x041f, B:183:0x0429, B:185:0x0433, B:186:0x0442, B:188:0x0447, B:189:0x044e, B:23:0x0080, B:149:0x035f, B:151:0x036b, B:153:0x0383, B:154:0x038a, B:139:0x032f, B:145:0x0355), top: B:205:0x002d }] */
    /* JADX WARN: Code duplicated, block: B:63:0x017e  */
    /* JADX WARN: Code duplicated, block: B:65:0x0184  */
    /* JADX WARN: Code duplicated, block: B:66:0x0189  */
    /* JADX WARN: Code duplicated, block: B:69:0x0190  */
    /* JADX WARN: Code duplicated, block: B:78:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:79:0x01b0  */
    /* JADX WARN: Code duplicated, block: B:82:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:88:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:8:0x001e  */
    /* JADX WARN: Code duplicated, block: B:97:0x0210 A[Catch: CancellationException -> 0x0067, all -> 0x00ee, TryCatch #4 {CancellationException -> 0x0067, blocks: (B:16:0x005e, B:164:0x03ad, B:166:0x03ba, B:168:0x03c3, B:170:0x03d9, B:174:0x03e5, B:175:0x03f9, B:177:0x0401, B:179:0x0407, B:181:0x041f, B:183:0x0429, B:185:0x0433, B:186:0x0442, B:188:0x0447, B:189:0x044e, B:23:0x0080, B:149:0x035f, B:151:0x036b, B:153:0x0383, B:154:0x038a, B:28:0x009f, B:139:0x032f, B:145:0x0355, B:33:0x00bf, B:118:0x02c1, B:120:0x02cd, B:122:0x02d1, B:124:0x02d7, B:134:0x02fd, B:135:0x02ff, B:127:0x02e7, B:128:0x02ee, B:129:0x02ef, B:130:0x02f6, B:36:0x00d8, B:115:0x029e, B:39:0x00e9, B:104:0x024a, B:109:0x025b, B:111:0x0267, B:157:0x038f, B:158:0x0396, B:159:0x0397, B:160:0x0399, B:95:0x01ec, B:97:0x0210, B:98:0x0219, B:100:0x0229), top: B:205:0x002d }] */
    /* JADX WARN: Code restructure failed: missing block: B:191:0x0468, code lost:
    
        if (kotlinx.coroutines.D.N(r3, r4, r11) == r5) goto L201;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 9, insn: 0x0088: MOVE (r2 I:??[OBJECT, ARRAY]) = (r9 I:??[OBJECT, ARRAY]) (LINE:137), block:B:26:0x0088 */
    /* JADX WARN: Type inference failed for: r15v4 */
    /* JADX WARN: Type inference failed for: r23v0, types: [com.ugreen.mimi.api.d] */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.CharSequence, java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v27 */
    /* JADX WARN: Type inference failed for: r2v30 */
    /* JADX WARN: Type inference failed for: r2v38 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v64 */
    /* JADX WARN: Type inference failed for: r2v65 */
    /* JADX WARN: Type inference failed for: r2v66 */
    /* JADX WARN: Type inference failed for: r2v67 */
    /* JADX WARN: Type inference failed for: r2v7, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v8, types: [com.ugreen.mimi.domain.model.MimiStage] */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v32 */
    /* JADX WARN: Type inference failed for: r3v39 */
    /* JADX WARN: Type inference failed for: r6v0, types: [int] */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v4, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r6v52 */
    /* JADX WARN: Type inference failed for: r6v57 */
    /* JADX WARN: Type inference failed for: r6v58 */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r9v16 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object l(java.lang.String r24, java.lang.String r25, kotlin.coroutines.jvm.internal.ContinuationImpl r26) {
        /*
            Method dump skipped, instruction units count: 1234
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ugreen.mimi.api.d.l(java.lang.String, java.lang.String, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:53:0x00f4 A[Catch: all -> 0x0062, TryCatch #1 {all -> 0x0062, blocks: (B:24:0x0056, B:57:0x0107, B:59:0x010d, B:51:0x00e6, B:53:0x00f4, B:54:0x00f6, B:38:0x00b5, B:40:0x00b9, B:42:0x00bf, B:44:0x00cb, B:46:0x00cf), top: B:88:0x0029 }] */
    /* JADX WARN: Code duplicated, block: B:56:0x0106  */
    /* JADX WARN: Code duplicated, block: B:57:0x0107 A[Catch: all -> 0x0062, PHI: r0 r5 r12
  0x0107: PHI (r0v15 java.lang.Object) = (r0v14 java.lang.Object), (r0v38 java.lang.Object) binds: [B:55:0x0104, B:25:0x005f] A[DONT_GENERATE, DONT_INLINE]
  0x0107: PHI (r5v12 ??) = (r5v27 ??), (r5v28 ??) binds: [B:55:0x0104, B:25:0x005f] A[DONT_GENERATE, DONT_INLINE]
  0x0107: PHI (r12v4 K9.b) = (r12v2 K9.b), (r12v11 K9.b) binds: [B:55:0x0104, B:25:0x005f] A[DONT_GENERATE, DONT_INLINE], TryCatch #1 {all -> 0x0062, blocks: (B:24:0x0056, B:57:0x0107, B:59:0x010d, B:51:0x00e6, B:53:0x00f4, B:54:0x00f6, B:38:0x00b5, B:40:0x00b9, B:42:0x00bf, B:44:0x00cb, B:46:0x00cf), top: B:88:0x0029 }] */
    /* JADX WARN: Code duplicated, block: B:59:0x010d A[Catch: all -> 0x0062, TRY_LEAVE, TryCatch #1 {all -> 0x0062, blocks: (B:24:0x0056, B:57:0x0107, B:59:0x010d, B:51:0x00e6, B:53:0x00f4, B:54:0x00f6, B:38:0x00b5, B:40:0x00b9, B:42:0x00bf, B:44:0x00cb, B:46:0x00cf), top: B:88:0x0029 }] */
    /* JADX WARN: Code duplicated, block: B:63:0x011c  */
    /* JADX WARN: Code duplicated, block: B:64:0x011f A[Catch: all -> 0x014f, CancellationException -> 0x0152, TRY_LEAVE, TryCatch #6 {CancellationException -> 0x0152, all -> 0x014f, blocks: (B:61:0x0116, B:64:0x011f), top: B:94:0x0116 }] */
    /* JADX WARN: Code duplicated, block: B:67:0x012c  */
    /* JADX WARN: Code duplicated, block: B:71:0x0143  */
    /* JADX WARN: Code duplicated, block: B:72:0x0145  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code duplicated, block: B:94:0x0116 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r16v0, types: [com.ugreen.mimi.api.d] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v12, types: [kotlinx.coroutines.sync.a] */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r5v0, types: [int] */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v12, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v16 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v23 */
    /* JADX WARN: Type inference failed for: r5v26 */
    /* JADX WARN: Type inference failed for: r5v27 */
    /* JADX WARN: Type inference failed for: r5v28 */
    /* JADX WARN: Type inference failed for: r5v3 */
    public final Object m(String str, String str2, K9.b bVar, ContinuationImpl continuationImpl) throws Throwable {
        DefaultMimiFeatureFacade$prepareProcessing$1 defaultMimiFeatureFacade$prepareProcessing$1;
        K9.b bVar2;
        String str3;
        kotlinx.coroutines.sync.a aVar;
        String str4;
        int i3;
        kotlinx.coroutines.sync.a aVar2;
        int i10;
        kotlinx.coroutines.sync.a aVar3;
        Object objL;
        Throwable thM711exceptionOrNullimpl;
        ?? r3;
        ?? r5;
        K9.b bVar3;
        boolean zBooleanValue;
        Object objM708constructorimpl;
        ?? r8;
        ?? r10;
        boolean z10;
        com.ugreen.mimi.sdk.d dVar = this.f29313e;
        if (continuationImpl instanceof DefaultMimiFeatureFacade$prepareProcessing$1) {
            defaultMimiFeatureFacade$prepareProcessing$1 = (DefaultMimiFeatureFacade$prepareProcessing$1) continuationImpl;
            int i11 = defaultMimiFeatureFacade$prepareProcessing$1.label;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                defaultMimiFeatureFacade$prepareProcessing$1.label = i11 - Integer.MIN_VALUE;
            } else {
                defaultMimiFeatureFacade$prepareProcessing$1 = new DefaultMimiFeatureFacade$prepareProcessing$1(this, continuationImpl);
            }
        } else {
            defaultMimiFeatureFacade$prepareProcessing$1 = new DefaultMimiFeatureFacade$prepareProcessing$1(this, continuationImpl);
        }
        Object objG = defaultMimiFeatureFacade$prepareProcessing$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        ?? r11 = defaultMimiFeatureFacade$prepareProcessing$1.label;
        try {
            try {
                if (r11 == 0) {
                    kotlin.f.b(objG);
                    defaultMimiFeatureFacade$prepareProcessing$1.L$0 = str;
                    defaultMimiFeatureFacade$prepareProcessing$1.L$1 = str2;
                    bVar2 = bVar;
                    defaultMimiFeatureFacade$prepareProcessing$1.L$2 = bVar2;
                    kotlinx.coroutines.sync.d dVar2 = this.c;
                    defaultMimiFeatureFacade$prepareProcessing$1.L$3 = dVar2;
                    defaultMimiFeatureFacade$prepareProcessing$1.label = 1;
                    if (dVar2.c(defaultMimiFeatureFacade$prepareProcessing$1) != coroutineSingletons) {
                        str3 = str2;
                        aVar = dVar2;
                        str4 = str;
                    }
                    return coroutineSingletons;
                }
                if (r11 != 1) {
                    if (r11 == 2) {
                        i10 = defaultMimiFeatureFacade$prepareProcessing$1.I$0;
                        kotlinx.coroutines.sync.a aVar4 = (kotlinx.coroutines.sync.a) defaultMimiFeatureFacade$prepareProcessing$1.L$3;
                        bVar2 = (K9.b) defaultMimiFeatureFacade$prepareProcessing$1.L$2;
                        str3 = (String) defaultMimiFeatureFacade$prepareProcessing$1.L$1;
                        str4 = (String) defaultMimiFeatureFacade$prepareProcessing$1.L$0;
                        try {
                            kotlin.f.b(objG);
                            aVar2 = aVar4;
                            i3 = i10;
                            aVar3 = aVar2;
                            aVar3 = aVar;
                            this.f29321o = bVar2;
                            this.f29326t = new m(bVar2.f3083d, 6);
                            if (i3 != 0) {
                                this.f29322p = null;
                            }
                            defaultMimiFeatureFacade$prepareProcessing$1.L$0 = bVar2;
                            defaultMimiFeatureFacade$prepareProcessing$1.L$1 = aVar3;
                            defaultMimiFeatureFacade$prepareProcessing$1.L$2 = null;
                            defaultMimiFeatureFacade$prepareProcessing$1.L$3 = null;
                            defaultMimiFeatureFacade$prepareProcessing$1.label = 3;
                            objL = l(str4, str3, defaultMimiFeatureFacade$prepareProcessing$1);
                            r11 = aVar3;
                            if (objL != coroutineSingletons) {
                                thM711exceptionOrNullimpl = Result.m711exceptionOrNullimpl(objL);
                                if (thM711exceptionOrNullimpl != null) {
                                    objM708constructorimpl = Result.m708constructorimpl(kotlin.f.a(thM711exceptionOrNullimpl));
                                    r8 = r11;
                                } else {
                                    if (dVar.e() != null) {
                                        r3 = r11;
                                        zBooleanValue = false;
                                    } else {
                                        defaultMimiFeatureFacade$prepareProcessing$1.L$0 = bVar2;
                                        defaultMimiFeatureFacade$prepareProcessing$1.L$1 = r11;
                                        defaultMimiFeatureFacade$prepareProcessing$1.label = 4;
                                        objG = dVar.g(defaultMimiFeatureFacade$prepareProcessing$1);
                                        if (objG != coroutineSingletons) {
                                            r5 = r11;
                                            bVar3 = bVar2;
                                            zBooleanValue = ((Boolean) objG).booleanValue();
                                            bVar2 = bVar3;
                                            r3 = r5;
                                        }
                                    }
                                    String str5 = bVar2.f3081a;
                                    if (this.f29317i.f29363g.getValue() != null) {
                                        z10 = true;
                                    } else {
                                        z10 = false;
                                    }
                                    objM708constructorimpl = Result.m708constructorimpl(new o(str5, zBooleanValue, z10));
                                    r10 = r3;
                                    r8 = r10;
                                }
                                ((kotlinx.coroutines.sync.d) r8).e(null);
                                return objM708constructorimpl;
                            }
                            return coroutineSingletons;
                        } catch (Throwable th) {
                            th = th;
                            r11 = aVar4;
                            ((kotlinx.coroutines.sync.d) r11).e(null);
                            throw th;
                        }
                    }
                    if (r11 != 3) {
                        if (r11 != 4) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        r3 = (kotlinx.coroutines.sync.a) defaultMimiFeatureFacade$prepareProcessing$1.L$1;
                        bVar3 = (K9.b) defaultMimiFeatureFacade$prepareProcessing$1.L$0;
                        try {
                            kotlin.f.b(objG);
                            r5 = r3;
                            zBooleanValue = ((Boolean) objG).booleanValue();
                            bVar2 = bVar3;
                            r3 = r5;
                            String str6 = bVar2.f3081a;
                            if (this.f29317i.f29363g.getValue() != null) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            objM708constructorimpl = Result.m708constructorimpl(new o(str6, zBooleanValue, z10));
                            r10 = r3;
                        } catch (CancellationException e10) {
                            throw e10;
                        } catch (Throwable th2) {
                            th = th2;
                            U0 u3 = this.f29314f;
                            K9.f fVar = new K9.f(MimiStage.TEST_RESULTS, o(th), true);
                            u3.getClass();
                            u3.l(null, fVar);
                            objM708constructorimpl = Result.m708constructorimpl(kotlin.f.a(th));
                            r10 = r3;
                        }
                        r8 = r10;
                        ((kotlinx.coroutines.sync.d) r8).e(null);
                        return objM708constructorimpl;
                    }
                    kotlinx.coroutines.sync.a aVar5 = (kotlinx.coroutines.sync.a) defaultMimiFeatureFacade$prepareProcessing$1.L$1;
                    K9.b bVar4 = (K9.b) defaultMimiFeatureFacade$prepareProcessing$1.L$0;
                    kotlin.f.b(objG);
                    objL = ((Result) objG).getValue();
                    bVar2 = bVar4;
                    r11 = aVar5;
                    thM711exceptionOrNullimpl = Result.m711exceptionOrNullimpl(objL);
                    if (thM711exceptionOrNullimpl != null) {
                        objM708constructorimpl = Result.m708constructorimpl(kotlin.f.a(thM711exceptionOrNullimpl));
                        r8 = r11;
                    } else {
                        try {
                            if (dVar.e() != null) {
                                defaultMimiFeatureFacade$prepareProcessing$1.L$0 = bVar2;
                                defaultMimiFeatureFacade$prepareProcessing$1.L$1 = r11;
                                defaultMimiFeatureFacade$prepareProcessing$1.label = 4;
                                objG = dVar.g(defaultMimiFeatureFacade$prepareProcessing$1);
                                if (objG != coroutineSingletons) {
                                    r5 = r11;
                                    bVar3 = bVar2;
                                    zBooleanValue = ((Boolean) objG).booleanValue();
                                    bVar2 = bVar3;
                                    r3 = r5;
                                }
                                return coroutineSingletons;
                            }
                            r3 = r11;
                            zBooleanValue = false;
                            String str7 = bVar2.f3081a;
                            if (this.f29317i.f29363g.getValue() != null) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            objM708constructorimpl = Result.m708constructorimpl(new o(str7, zBooleanValue, z10));
                            r10 = r3;
                        } catch (CancellationException e11) {
                            throw e11;
                        } catch (Throwable th3) {
                            th = th3;
                            r3 = r11;
                            U0 u5 = this.f29314f;
                            K9.f fVar2 = new K9.f(MimiStage.TEST_RESULTS, o(th), true);
                            u5.getClass();
                            u5.l(null, fVar2);
                            objM708constructorimpl = Result.m708constructorimpl(kotlin.f.a(th));
                            r10 = r3;
                        }
                        r8 = r10;
                    }
                    ((kotlinx.coroutines.sync.d) r8).e(null);
                    return objM708constructorimpl;
                }
                kotlinx.coroutines.sync.a aVar6 = (kotlinx.coroutines.sync.a) defaultMimiFeatureFacade$prepareProcessing$1.L$3;
                bVar2 = (K9.b) defaultMimiFeatureFacade$prepareProcessing$1.L$2;
                str3 = (String) defaultMimiFeatureFacade$prepareProcessing$1.L$1;
                str4 = (String) defaultMimiFeatureFacade$prepareProcessing$1.L$0;
                kotlin.f.b(objG);
                aVar = aVar6;
                K9.b bVar5 = this.f29321o;
                boolean zB = kotlin.jvm.internal.h.b(bVar5 != null ? q(bVar5) : null, q(bVar2));
                i3 = !zB ? 1 : 0;
                aVar3 = aVar;
                if (zB || this.f29321o == null) {
                    aVar3 = aVar;
                    this.f29321o = bVar2;
                    this.f29326t = new m(bVar2.f3083d, 6);
                    if (i3 != 0) {
                        this.f29322p = null;
                    }
                    defaultMimiFeatureFacade$prepareProcessing$1.L$0 = bVar2;
                    defaultMimiFeatureFacade$prepareProcessing$1.L$1 = aVar3;
                    defaultMimiFeatureFacade$prepareProcessing$1.L$2 = null;
                    defaultMimiFeatureFacade$prepareProcessing$1.L$3 = null;
                    defaultMimiFeatureFacade$prepareProcessing$1.label = 3;
                    objL = l(str4, str3, defaultMimiFeatureFacade$prepareProcessing$1);
                    r11 = aVar3;
                    if (objL != coroutineSingletons) {
                        thM711exceptionOrNullimpl = Result.m711exceptionOrNullimpl(objL);
                        if (thM711exceptionOrNullimpl != null) {
                            objM708constructorimpl = Result.m708constructorimpl(kotlin.f.a(thM711exceptionOrNullimpl));
                            r8 = r11;
                        } else {
                            if (dVar.e() != null) {
                                r3 = r11;
                                zBooleanValue = false;
                            } else {
                                defaultMimiFeatureFacade$prepareProcessing$1.L$0 = bVar2;
                                defaultMimiFeatureFacade$prepareProcessing$1.L$1 = r11;
                                defaultMimiFeatureFacade$prepareProcessing$1.label = 4;
                                objG = dVar.g(defaultMimiFeatureFacade$prepareProcessing$1);
                                if (objG != coroutineSingletons) {
                                    r5 = r11;
                                    bVar3 = bVar2;
                                    zBooleanValue = ((Boolean) objG).booleanValue();
                                    bVar2 = bVar3;
                                    r3 = r5;
                                }
                            }
                            String str8 = bVar2.f3081a;
                            if (this.f29317i.f29363g.getValue() != null) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            objM708constructorimpl = Result.m708constructorimpl(new o(str8, zBooleanValue, z10));
                            r10 = r3;
                            r8 = r10;
                        }
                        ((kotlinx.coroutines.sync.d) r8).e(null);
                        return objM708constructorimpl;
                    }
                } else {
                    defaultMimiFeatureFacade$prepareProcessing$1.L$0 = str4;
                    defaultMimiFeatureFacade$prepareProcessing$1.L$1 = str3;
                    defaultMimiFeatureFacade$prepareProcessing$1.L$2 = bVar2;
                    defaultMimiFeatureFacade$prepareProcessing$1.L$3 = aVar;
                    defaultMimiFeatureFacade$prepareProcessing$1.I$0 = i3;
                    defaultMimiFeatureFacade$prepareProcessing$1.label = 2;
                    if (j(defaultMimiFeatureFacade$prepareProcessing$1) == coroutineSingletons) {
                        aVar3 = aVar;
                    } else {
                        aVar3 = aVar;
                        aVar2 = aVar;
                        i10 = i3;
                        i3 = i10;
                        aVar3 = aVar2;
                        aVar3 = aVar;
                        this.f29321o = bVar2;
                        this.f29326t = new m(bVar2.f3083d, 6);
                        if (i3 != 0) {
                            this.f29322p = null;
                        }
                        defaultMimiFeatureFacade$prepareProcessing$1.L$0 = bVar2;
                        defaultMimiFeatureFacade$prepareProcessing$1.L$1 = aVar3;
                        defaultMimiFeatureFacade$prepareProcessing$1.L$2 = null;
                        defaultMimiFeatureFacade$prepareProcessing$1.L$3 = null;
                        defaultMimiFeatureFacade$prepareProcessing$1.label = 3;
                        objL = l(str4, str3, defaultMimiFeatureFacade$prepareProcessing$1);
                        r11 = aVar3;
                        if (objL != coroutineSingletons) {
                            thM711exceptionOrNullimpl = Result.m711exceptionOrNullimpl(objL);
                            if (thM711exceptionOrNullimpl != null) {
                                objM708constructorimpl = Result.m708constructorimpl(kotlin.f.a(thM711exceptionOrNullimpl));
                                r8 = r11;
                            } else {
                                if (dVar.e() != null) {
                                    r3 = r11;
                                    zBooleanValue = false;
                                } else {
                                    defaultMimiFeatureFacade$prepareProcessing$1.L$0 = bVar2;
                                    defaultMimiFeatureFacade$prepareProcessing$1.L$1 = r11;
                                    defaultMimiFeatureFacade$prepareProcessing$1.label = 4;
                                    objG = dVar.g(defaultMimiFeatureFacade$prepareProcessing$1);
                                    if (objG != coroutineSingletons) {
                                        r5 = r11;
                                        bVar3 = bVar2;
                                        zBooleanValue = ((Boolean) objG).booleanValue();
                                        bVar2 = bVar3;
                                        r3 = r5;
                                    }
                                }
                                String str9 = bVar2.f3081a;
                                if (this.f29317i.f29363g.getValue() != null) {
                                    z10 = true;
                                } else {
                                    z10 = false;
                                }
                                objM708constructorimpl = Result.m708constructorimpl(new o(str9, zBooleanValue, z10));
                                r10 = r3;
                                r8 = r10;
                            }
                            ((kotlinx.coroutines.sync.d) r8).e(null);
                            return objM708constructorimpl;
                        }
                    }
                }
                return coroutineSingletons;
            } catch (Throwable th4) {
                th = th4;
            }
        } catch (Throwable th5) {
            th = th5;
            r11 = dVar;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object n(MimiStage mimiStage, Function1 function1, ContinuationImpl continuationImpl) {
        DefaultMimiFeatureFacade$runFeatureOperation$1 defaultMimiFeatureFacade$runFeatureOperation$1;
        if (continuationImpl instanceof DefaultMimiFeatureFacade$runFeatureOperation$1) {
            defaultMimiFeatureFacade$runFeatureOperation$1 = (DefaultMimiFeatureFacade$runFeatureOperation$1) continuationImpl;
            int i3 = defaultMimiFeatureFacade$runFeatureOperation$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                defaultMimiFeatureFacade$runFeatureOperation$1.label = i3 - Integer.MIN_VALUE;
            } else {
                defaultMimiFeatureFacade$runFeatureOperation$1 = new DefaultMimiFeatureFacade$runFeatureOperation$1(this, continuationImpl);
            }
        } else {
            defaultMimiFeatureFacade$runFeatureOperation$1 = new DefaultMimiFeatureFacade$runFeatureOperation$1(this, continuationImpl);
        }
        Object objInvoke = defaultMimiFeatureFacade$runFeatureOperation$1.result;
        Object obj = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = defaultMimiFeatureFacade$runFeatureOperation$1.label;
        try {
            if (i10 == 0) {
                kotlin.f.b(objInvoke);
                defaultMimiFeatureFacade$runFeatureOperation$1.L$0 = mimiStage;
                defaultMimiFeatureFacade$runFeatureOperation$1.label = 1;
                objInvoke = function1.invoke(defaultMimiFeatureFacade$runFeatureOperation$1);
                if (objInvoke == obj) {
                    return obj;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.f.b(objInvoke);
            }
            return Result.m708constructorimpl(objInvoke);
        } catch (CancellationException e10) {
            throw e10;
        } catch (Throwable th) {
            K9.f fVar = new K9.f(mimiStage, o(th), true);
            U0 u3 = this.f29314f;
            u3.getClass();
            u3.l(null, fVar);
            return Result.m708constructorimpl(kotlin.f.a(th));
        }
    }

    public final void p() {
        c cVar = this.f29323q;
        if (cVar == null) {
            return;
        }
        if (this.f29317i.f29365i.get() > cVar.c.f29327a) {
            x0 x0Var = this.f29324r;
            if (x0Var == null || !x0Var.isActive()) {
                this.f29324r = D.A(this.f29312d, null, null, new DefaultMimiFeatureFacade$schedulePendingBindingCommit$1(this, cVar, null), 3);
            }
        }
    }

    public final void r(b bVar, String str) {
        s();
        long j = this.f29320n + 1;
        this.f29320n = j;
        DefaultMimiFeatureFacade$startIdentityObservation$1 defaultMimiFeatureFacade$startIdentityObservation$1 = new DefaultMimiFeatureFacade$startIdentityObservation$1(str, this, bVar, j, null);
        kotlinx.coroutines.internal.e eVar = this.f29312d;
        this.f29318l = D.A(eVar, null, null, defaultMimiFeatureFacade$startIdentityObservation$1, 3);
        this.f29319m = D.A(eVar, null, null, new DefaultMimiFeatureFacade$startIdentityObservation$2(this, bVar, j, null), 3);
    }

    public final void s() {
        this.f29320n++;
        x0 x0Var = this.f29318l;
        if (x0Var != null) {
            x0Var.a(null);
        }
        this.f29318l = null;
        x0 x0Var2 = this.f29319m;
        if (x0Var2 != null) {
            x0Var2.a(null);
        }
        this.f29319m = null;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0081, code lost:
    
        if (r10 == r4) goto L36;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object t(boolean r9, boolean r10, kotlin.coroutines.jvm.internal.ContinuationImpl r11) {
        /*
            r8 = this;
            kotlin.m r0 = kotlin.m.f33901a
            com.ugreen.mimi.sdk.d r1 = r8.f29313e
            J9.a r2 = r8.f29316h
            boolean r3 = r11 instanceof com.ugreen.mimi.api.DefaultMimiFeatureFacade$teardownCurrentUser$1
            if (r3 == 0) goto L19
            r3 = r11
            com.ugreen.mimi.api.DefaultMimiFeatureFacade$teardownCurrentUser$1 r3 = (com.ugreen.mimi.api.DefaultMimiFeatureFacade$teardownCurrentUser$1) r3
            int r4 = r3.label
            r5 = -2147483648(0xffffffff80000000, float:-0.0)
            r6 = r4 & r5
            if (r6 == 0) goto L19
            int r4 = r4 - r5
            r3.label = r4
            goto L1e
        L19:
            com.ugreen.mimi.api.DefaultMimiFeatureFacade$teardownCurrentUser$1 r3 = new com.ugreen.mimi.api.DefaultMimiFeatureFacade$teardownCurrentUser$1
            r3.<init>(r8, r11)
        L1e:
            java.lang.Object r11 = r3.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r4 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r5 = r3.label
            r6 = 2
            r7 = 1
            if (r5 == 0) goto L42
            if (r5 == r7) goto L3c
            if (r5 != r6) goto L34
            boolean r9 = r3.Z$0
            kotlin.f.b(r11)     // Catch: java.lang.Throwable -> L32
            goto L84
        L32:
            r10 = move-exception
            goto L88
        L34:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L3c:
            boolean r9 = r3.Z$0
            kotlin.f.b(r11)
            goto L65
        L42:
            kotlin.f.b(r11)
            r8.s()
            r8.g()
            if (r10 == 0) goto L53
            java.lang.String r10 = "Mimi user session ended"
            r2.f(r10)
            goto L58
        L53:
            java.lang.String r10 = "Mimi user session is being rebuilt"
            r2.b(r10)
        L58:
            com.ugreen.mimi.sdk.b r10 = r8.f29317i
            r3.Z$0 = r9
            r3.label = r7
            java.lang.Object r10 = r10.f(r3)
            if (r10 != r4) goto L65
            goto L83
        L65:
            r1.f()
            r3.Z$0 = r9     // Catch: java.lang.Throwable -> L32
            r3.label = r6     // Catch: java.lang.Throwable -> L32
            boolean r10 = r1.f29373g     // Catch: java.lang.Throwable -> L32
            if (r10 != 0) goto L71
            goto L80
        L71:
            io.mimi.sdk.core.d r10 = io.mimi.sdk.core.d.f31337b     // Catch: java.lang.Throwable -> L32
            Sa.f r10 = r10.e()     // Catch: java.lang.Throwable -> L32
            io.mimi.sdk.core.internal.user.a r10 = (io.mimi.sdk.core.internal.user.a) r10     // Catch: java.lang.Throwable -> L32
            java.lang.Object r10 = r10.b(r3)     // Catch: java.lang.Throwable -> L32
            if (r10 != r4) goto L80
            goto L81
        L80:
            r10 = r0
        L81:
            if (r10 != r4) goto L84
        L83:
            return r4
        L84:
            kotlin.Result.m708constructorimpl(r0)     // Catch: java.lang.Throwable -> L32
            goto L8f
        L88:
            kotlin.Result$Failure r10 = kotlin.f.a(r10)
            kotlin.Result.m708constructorimpl(r10)
        L8f:
            r10 = 0
            r8.f29325s = r10
            r8.k = r10
            r8.f29322p = r10
            if (r9 == 0) goto L9a
            r8.f29321o = r10
        L9a:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ugreen.mimi.api.d.t(boolean, boolean, kotlin.coroutines.jvm.internal.ContinuationImpl):java.lang.Object");
    }
}
