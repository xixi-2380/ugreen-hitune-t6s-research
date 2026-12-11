package io.legere.pdfiumandroid.suspend;

import Wb.c;
import android.graphics.Matrix;
import android.graphics.RectF;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.f;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.m;
import kotlinx.coroutines.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {2, 0, 0})
@c(c = "io.legere.pdfiumandroid.suspend.PdfPageKt$renderPage$4$2", f = "PdfPageKt.kt", l = {}, m = "invokeSuspend")
public final class PdfPageKt$renderPage$4$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ long $bufferPtr;
    final /* synthetic */ int $canvasColor;
    final /* synthetic */ RectF $clipRect;
    final /* synthetic */ Matrix $matrix;
    final /* synthetic */ int $pageBackgroundColor;
    final /* synthetic */ boolean $renderAnnot;
    final /* synthetic */ Ref$BooleanRef $retValue;
    final /* synthetic */ int $surfaceHeight;
    final /* synthetic */ int $surfaceWidth;
    final /* synthetic */ boolean $textMask;
    int label;
    final /* synthetic */ PdfPageKt this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PdfPageKt$renderPage$4$2(Ref$BooleanRef ref$BooleanRef, PdfPageKt pdfPageKt, long j, int i3, int i10, Matrix matrix, RectF rectF, boolean z10, boolean z11, int i11, int i12, Continuation<? super PdfPageKt$renderPage$4$2> continuation) {
        super(2, continuation);
        this.$retValue = ref$BooleanRef;
        this.this$0 = pdfPageKt;
        this.$bufferPtr = j;
        this.$surfaceWidth = i3;
        this.$surfaceHeight = i10;
        this.$matrix = matrix;
        this.$clipRect = rectF;
        this.$renderAnnot = z10;
        this.$textMask = z11;
        this.$canvasColor = i11;
        this.$pageBackgroundColor = i12;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<m> create(Object obj, Continuation<?> continuation) {
        return new PdfPageKt$renderPage$4$2(this.$retValue, this.this$0, this.$bufferPtr, this.$surfaceWidth, this.$surfaceHeight, this.$matrix, this.$clipRect, this.$renderAnnot, this.$textMask, this.$canvasColor, this.$pageBackgroundColor, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        f.b(obj);
        this.$retValue.element = this.this$0.getPage().renderPage(this.$bufferPtr, this.$surfaceWidth, this.$surfaceHeight, this.$matrix, this.$clipRect, this.$renderAnnot, this.$textMask, this.$canvasColor, this.$pageBackgroundColor);
        return m.f33901a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(B b10, Continuation<? super m> continuation) {
        return ((PdfPageKt$renderPage$4$2) create(b10, continuation)).invokeSuspend(m.f33901a);
    }
}
