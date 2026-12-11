package io.mimi.sdk.core.internal.processing.recommendation;

import com.squareup.moshi.z;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class r {
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object a(String str, Function1 function1, ContinuationImpl continuationImpl) {
        RecommendationsKt$recommend$1 recommendationsKt$recommend$1;
        if (continuationImpl instanceof RecommendationsKt$recommend$1) {
            recommendationsKt$recommend$1 = (RecommendationsKt$recommend$1) continuationImpl;
            int i3 = recommendationsKt$recommend$1.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                recommendationsKt$recommend$1.label = i3 - Integer.MIN_VALUE;
            } else {
                recommendationsKt$recommend$1 = new RecommendationsKt$recommend$1(continuationImpl);
            }
        } else {
            recommendationsKt$recommend$1 = new RecommendationsKt$recommend$1(continuationImpl);
        }
        Object objInvoke = recommendationsKt$recommend$1.result;
        Object obj = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i10 = recommendationsKt$recommend$1.label;
        if (i10 == 0) {
            kotlin.f.b(objInvoke);
            recommendationsKt$recommend$1.L$0 = str;
            recommendationsKt$recommend$1.label = 1;
            objInvoke = function1.invoke(recommendationsKt$recommend$1);
            if (objInvoke == obj) {
                return obj;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            str = (String) recommendationsKt$recommend$1.L$0;
            kotlin.f.b(objInvoke);
        }
        io.mimi.sdk.processing.i iVar = (io.mimi.sdk.processing.i) objInvoke;
        if (iVar instanceof io.mimi.sdk.processing.g) {
            throw new ProcessingRecommendationFailedException(str, ((io.mimi.sdk.processing.g) iVar).f31667a);
        }
        z zVar = io.mimi.sdk.core.j.f31635a;
        return kotlin.m.f33901a;
    }
}
