package io.mimi.sdk.testflow.shared;

import kotlin.Result;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class m {
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(Wa.a aVar, ContinuationImpl continuationImpl) {
        QueryIsAbsoluteVolumeSupportedImpl$invoke$1 queryIsAbsoluteVolumeSupportedImpl$invoke$1;
        if (continuationImpl instanceof QueryIsAbsoluteVolumeSupportedImpl$invoke$1) {
            queryIsAbsoluteVolumeSupportedImpl$invoke$1 = (QueryIsAbsoluteVolumeSupportedImpl$invoke$1) continuationImpl;
            int i3 = queryIsAbsoluteVolumeSupportedImpl$invoke$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                queryIsAbsoluteVolumeSupportedImpl$invoke$1.label = i3 - Integer.MIN_VALUE;
            } else {
                queryIsAbsoluteVolumeSupportedImpl$invoke$1 = new QueryIsAbsoluteVolumeSupportedImpl$invoke$1(this, continuationImpl);
            }
        } else {
            queryIsAbsoluteVolumeSupportedImpl$invoke$1 = new QueryIsAbsoluteVolumeSupportedImpl$invoke$1(this, continuationImpl);
        }
        Object objInvoke = queryIsAbsoluteVolumeSupportedImpl$invoke$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = queryIsAbsoluteVolumeSupportedImpl$invoke$1.label;
        try {
            if (i10 == 0) {
                kotlin.f.b(objInvoke);
                Function1 function1 = aVar.f5573a;
                queryIsAbsoluteVolumeSupportedImpl$invoke$1.label = 1;
                objInvoke = function1.invoke(queryIsAbsoluteVolumeSupportedImpl$invoke$1);
                if (objInvoke == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.f.b(objInvoke);
            }
            ((Wa.c) objInvoke).getClass();
            return Result.m708constructorimpl(Boolean.TRUE);
        } catch (Throwable th) {
            return Result.m708constructorimpl(kotlin.f.a(th));
        }
    }
}
