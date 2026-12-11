package io.mimi.sdk.testflow.steps.hearingtest.practice;

import Wb.c;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.reflect.y;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@c(c = "io.mimi.sdk.testflow.steps.hearingtest.practice.PracticeContentSection", f = "PracticeContentSection.kt", l = {87}, m = "showActivityIndicator")
final class PracticeContentSection$showActivityIndicator$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ PracticeContentSection this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PracticeContentSection$showActivityIndicator$1(PracticeContentSection practiceContentSection, Continuation<? super PracticeContentSection$showActivityIndicator$1> continuation) {
        super(continuation);
        this.this$0 = practiceContentSection;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        PracticeContentSection practiceContentSection = this.this$0;
        y[] yVarArr = PracticeContentSection.f32298h;
        return practiceContentSection.e(null, this);
    }
}
