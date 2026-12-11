package io.mimi.sdk.core.internal.processing.recommendation.detection;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@Wb.c(c = "io.mimi.sdk.core.internal.processing.recommendation.detection.DetectionCommonChecksKt$filterAtRest$$inlined$transform$1$1", f = "DetectionCommonChecks.kt", l = {223}, m = "emit")
public final class DetectionCommonChecksKt$filterAtRest$$inlined$transform$1$1$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ C1838f this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DetectionCommonChecksKt$filterAtRest$$inlined$transform$1$1$1(C1838f c1838f, Continuation continuation) {
        super(continuation);
        this.this$0 = c1838f;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.emit(null, this);
    }
}
