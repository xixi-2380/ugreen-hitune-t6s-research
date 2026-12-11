package io.mimi.sdk.core.internal.update;

import io.mimi.sdk.common.observable.c;
import kotlin.Result;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.f;
import kotlin.jvm.functions.Function2;
import kotlin.m;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class b {
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object a(c cVar, p051dc.a aVar, ContinuationImpl continuationImpl) {
        UpdatesKt$applyToAndIgnoreException$1 updatesKt$applyToAndIgnoreException$1;
        if (continuationImpl instanceof UpdatesKt$applyToAndIgnoreException$1) {
            updatesKt$applyToAndIgnoreException$1 = (UpdatesKt$applyToAndIgnoreException$1) continuationImpl;
            int i3 = updatesKt$applyToAndIgnoreException$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                updatesKt$applyToAndIgnoreException$1.label = i3 - Integer.MIN_VALUE;
            } else {
                updatesKt$applyToAndIgnoreException$1 = new UpdatesKt$applyToAndIgnoreException$1(continuationImpl);
            }
        } else {
            updatesKt$applyToAndIgnoreException$1 = new UpdatesKt$applyToAndIgnoreException$1(continuationImpl);
        }
        Object obj = updatesKt$applyToAndIgnoreException$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = updatesKt$applyToAndIgnoreException$1.label;
        try {
            if (i10 == 0) {
                f.b(obj);
                a aVar2 = (a) aVar.invoke();
                updatesKt$applyToAndIgnoreException$1.label = 1;
                if (aVar2.a(cVar, updatesKt$applyToAndIgnoreException$1) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                f.b(obj);
            }
        } catch (Exception unused) {
        }
        return m.f33901a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object b(c cVar, p051dc.a aVar, ContinuationImpl continuationImpl) {
        UpdatesKt$applyToForResult$1 updatesKt$applyToForResult$1;
        if (continuationImpl instanceof UpdatesKt$applyToForResult$1) {
            updatesKt$applyToForResult$1 = (UpdatesKt$applyToForResult$1) continuationImpl;
            int i3 = updatesKt$applyToForResult$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                updatesKt$applyToForResult$1.label = i3 - Integer.MIN_VALUE;
            } else {
                updatesKt$applyToForResult$1 = new UpdatesKt$applyToForResult$1(continuationImpl);
            }
        } else {
            updatesKt$applyToForResult$1 = new UpdatesKt$applyToForResult$1(continuationImpl);
        }
        Object objA = updatesKt$applyToForResult$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = updatesKt$applyToForResult$1.label;
        try {
            if (i10 == 0) {
                f.b(objA);
                updatesKt$applyToForResult$1.label = 1;
                objA = ((a) aVar.invoke()).a(cVar, updatesKt$applyToForResult$1);
                if (objA == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                f.b(objA);
            }
            return Result.m708constructorimpl(objA);
        } catch (Throwable th) {
            return Result.m708constructorimpl(f.a(th));
        }
    }

    public static final Function2 c() {
        return new Function2() { // from class: io.mimi.sdk.core.internal.update.UpdatesKt$replace$1
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return obj2;
            }
        };
    }
}
