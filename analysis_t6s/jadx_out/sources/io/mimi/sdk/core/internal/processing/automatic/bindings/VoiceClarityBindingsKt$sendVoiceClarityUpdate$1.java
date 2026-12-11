package io.mimi.sdk.core.internal.processing.automatic.bindings;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@Wb.c(c = "io.mimi.sdk.core.internal.processing.automatic.bindings.VoiceClarityBindingsKt", f = "VoiceClarityBindings.kt", l = {137}, m = "sendVoiceClarityUpdate")
final class VoiceClarityBindingsKt$sendVoiceClarityUpdate$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;

    public VoiceClarityBindingsKt$sendVoiceClarityUpdate$1(Continuation<? super VoiceClarityBindingsKt$sendVoiceClarityUpdate$1> continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return d.a(null, this);
    }
}
