package io.mimi.sdk.common.observable;

import kotlin.KotlinNothingValueException;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.k;
import kotlin.m;
import kotlin.reflect.y;
import kotlinx.coroutines.flow.AbstractC2086k;
import kotlinx.coroutines.flow.U0;
import kotlinx.coroutines.flow.X0;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ y[] f31321e = {k.f33897a.h(new PropertyReference1Impl(c.class, "log", "getLog()Lio/mimi/sdk/common/logging/MimiLog;", 0))};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final U0 f31322a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f31323b;
    public final kotlinx.coroutines.sync.d c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Lambda f31324d;

    public c(Object obj, String str) {
        U0 u0C = AbstractC2086k.c(obj);
        this.f31322a = u0C;
        this.f31323b = str;
        p031c5.e eVar = Qa.b.f4319b;
        this.c = new kotlinx.coroutines.sync.d();
        b("CREATE", "state=" + u0C.getValue());
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    /* JADX WARN: Multi-variable type inference failed */
    public static final Object a(c cVar, f fVar, Object obj, Continuation continuation) {
        MimiObservable$safeEmit$1 mimiObservable$safeEmit$1;
        cVar.getClass();
        if (continuation instanceof MimiObservable$safeEmit$1) {
            mimiObservable$safeEmit$1 = (MimiObservable$safeEmit$1) continuation;
            int i3 = mimiObservable$safeEmit$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                mimiObservable$safeEmit$1.label = i3 - Integer.MIN_VALUE;
            } else {
                mimiObservable$safeEmit$1 = new MimiObservable$safeEmit$1(cVar, continuation);
            }
        } else {
            mimiObservable$safeEmit$1 = new MimiObservable$safeEmit$1(cVar, continuation);
        }
        Object obj2 = mimiObservable$safeEmit$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = mimiObservable$safeEmit$1.label;
        try {
            if (i10 == 0) {
                kotlin.f.b(obj2);
                cVar.b("EMIT", "state=" + obj + ", Observer=" + fVar);
                mimiObservable$safeEmit$1.L$0 = cVar;
                mimiObservable$safeEmit$1.L$1 = fVar;
                mimiObservable$safeEmit$1.L$2 = obj;
                mimiObservable$safeEmit$1.label = 1;
                Object objEmit = fVar.emit(obj, mimiObservable$safeEmit$1);
                cVar = objEmit;
                if (objEmit == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                obj = mimiObservable$safeEmit$1.L$2;
                fVar = (f) mimiObservable$safeEmit$1.L$1;
                c cVar2 = (c) mimiObservable$safeEmit$1.L$0;
                kotlin.f.b(obj2);
                cVar = cVar2;
            }
        } catch (Exception e10) {
            cVar.getClass();
            p031c5.e eVar = Qa.b.f4319b;
            p031c5.e.y(cVar, f31321e[0]).b("Error when emitting, value=" + obj + " to observer=" + fVar, e10);
        }
        return m.f33901a;
    }

    public final void b(String str, String str2) {
        p031c5.e eVar = Qa.b.f4319b;
        Qa.b bVarY = p031c5.e.y(this, f31321e[0]);
        StringBuilder sb2 = new StringBuilder();
        Object objValueOf = this.f31323b;
        if (objValueOf == null) {
            objValueOf = Integer.valueOf(hashCode());
        }
        sb2.append(androidx.media3.common.d.i("MimiObservable(tag=", String.valueOf(objValueOf), ") ", str, " -"));
        sb2.append(' ');
        sb2.append(str2);
        p031c5.e.t(bVarY.f4320a, 3, sb2.toString(), null);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final CoroutineSingletons c(String str, f fVar, Continuation continuation) {
        MimiObservable$observe$1 mimiObservable$observe$1;
        if (continuation instanceof MimiObservable$observe$1) {
            mimiObservable$observe$1 = (MimiObservable$observe$1) continuation;
            int i3 = mimiObservable$observe$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                mimiObservable$observe$1.label = i3 - Integer.MIN_VALUE;
            } else {
                mimiObservable$observe$1 = new MimiObservable$observe$1(this, continuation);
            }
        } else {
            mimiObservable$observe$1 = new MimiObservable$observe$1(this, continuation);
        }
        Object obj = mimiObservable$observe$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = mimiObservable$observe$1.label;
        if (i10 == 0) {
            kotlin.f.b(obj);
            b bVar = new b(fVar, str);
            X0 x1 = new X0(this.f31322a, new MimiObservable$observe$2(this, bVar, null));
            a aVar = new a(0, this, bVar);
            mimiObservable$observe$1.label = 1;
            if (x1.c(aVar, mimiObservable$observe$1) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
        }
        throw new KotlinNothingValueException();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object d(String str, Function2 function2, Continuation continuation) throws Throwable {
        MimiObservable$update$1 mimiObservable$update$1;
        c cVar;
        kotlinx.coroutines.sync.a aVar;
        kotlinx.coroutines.sync.a aVar2;
        kotlinx.coroutines.sync.a aVar3;
        if (continuation instanceof MimiObservable$update$1) {
            mimiObservable$update$1 = (MimiObservable$update$1) continuation;
            int i3 = mimiObservable$update$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                mimiObservable$update$1.label = i3 - Integer.MIN_VALUE;
            } else {
                mimiObservable$update$1 = new MimiObservable$update$1(this, continuation);
            }
        } else {
            mimiObservable$update$1 = new MimiObservable$update$1(this, continuation);
        }
        Object obj = mimiObservable$update$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = mimiObservable$update$1.label;
        try {
            if (i10 == 0) {
                kotlin.f.b(obj);
                mimiObservable$update$1.L$0 = this;
                mimiObservable$update$1.L$1 = str;
                mimiObservable$update$1.L$2 = function2;
                kotlinx.coroutines.sync.d dVar = this.c;
                mimiObservable$update$1.L$3 = dVar;
                mimiObservable$update$1.label = 1;
                if (dVar.c(mimiObservable$update$1) != coroutineSingletons) {
                    cVar = this;
                    aVar = dVar;
                }
                return coroutineSingletons;
            }
            if (i10 != 1) {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                aVar2 = (kotlinx.coroutines.sync.a) mimiObservable$update$1.L$0;
                try {
                    kotlin.f.b(obj);
                    aVar3 = aVar2;
                    ((kotlinx.coroutines.sync.d) aVar3).e(null);
                    return obj;
                } catch (Throwable th) {
                    th = th;
                    ((kotlinx.coroutines.sync.d) aVar2).e(null);
                    throw th;
                }
            }
            kotlinx.coroutines.sync.a aVar4 = (kotlinx.coroutines.sync.a) mimiObservable$update$1.L$3;
            function2 = (Function2) mimiObservable$update$1.L$2;
            String str2 = (String) mimiObservable$update$1.L$1;
            cVar = (c) mimiObservable$update$1.L$0;
            kotlin.f.b(obj);
            aVar = aVar4;
            str = str2;
            MimiObservable$update$2$1 mimiObservable$update$2$1 = new MimiObservable$update$2$1(cVar, str);
            mimiObservable$update$1.L$0 = aVar;
            mimiObservable$update$1.L$1 = null;
            mimiObservable$update$1.L$2 = null;
            mimiObservable$update$1.L$3 = null;
            mimiObservable$update$1.label = 2;
            Object objInvoke = function2.invoke(mimiObservable$update$2$1, mimiObservable$update$1);
            if (objInvoke != coroutineSingletons) {
                kotlinx.coroutines.sync.a aVar5 = aVar;
                obj = objInvoke;
                aVar3 = aVar5;
                ((kotlinx.coroutines.sync.d) aVar3).e(null);
                return obj;
            }
            return coroutineSingletons;
        } catch (Throwable th2) {
            th = th2;
            aVar2 = aVar;
            ((kotlinx.coroutines.sync.d) aVar2).e(null);
            throw th;
        }
    }
}
