package io.legere.pdfiumandroid.suspend;

import Wb.c;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.view.Surface;
import io.legere.pdfiumandroid.PdfDocument;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.u;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.f;
import kotlin.jvm.functions.Function2;
import kotlin.m;
import kotlinx.coroutines.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "", "<anonymous>", "(Lkotlinx/coroutines/B;)Z"}, k = 3, mv = {2, 0, 0})
@c(c = "io.legere.pdfiumandroid.suspend.PdfDocumentKt$renderPages$2$1", f = "PdfDocumentKt.kt", l = {}, m = "invokeSuspend")
public final class PdfDocumentKt$renderPages$2$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ int $canvasColor;
    final /* synthetic */ List<RectF> $clipRects;
    final /* synthetic */ List<Matrix> $matrices;
    final /* synthetic */ int $pageBackgroundColor;
    final /* synthetic */ List<PdfPageKt> $pages;
    final /* synthetic */ boolean $renderAnnot;
    final /* synthetic */ Surface $surface;
    final /* synthetic */ boolean $textMask;
    int label;
    final /* synthetic */ PdfDocumentKt this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public PdfDocumentKt$renderPages$2$1(PdfDocumentKt pdfDocumentKt, Surface surface, List<PdfPageKt> list, List<? extends Matrix> list2, List<? extends RectF> list3, boolean z10, boolean z11, int i3, int i10, Continuation<? super PdfDocumentKt$renderPages$2$1> continuation) {
        super(2, continuation);
        this.this$0 = pdfDocumentKt;
        this.$surface = surface;
        this.$pages = list;
        this.$matrices = list2;
        this.$clipRects = list3;
        this.$renderAnnot = z10;
        this.$textMask = z11;
        this.$canvasColor = i3;
        this.$pageBackgroundColor = i10;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<m> create(Object obj, Continuation<?> continuation) {
        return new PdfDocumentKt$renderPages$2$1(this.this$0, this.$surface, this.$pages, this.$matrices, this.$clipRects, this.$renderAnnot, this.$textMask, this.$canvasColor, this.$pageBackgroundColor, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        f.b(obj);
        PdfDocument document = this.this$0.getDocument();
        Surface surface = this.$surface;
        List<PdfPageKt> list = this.$pages;
        ArrayList arrayList = new ArrayList(u.h0(list));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((PdfPageKt) it.next()).getPage());
        }
        return Boolean.valueOf(document.renderPages(surface, arrayList, this.$matrices, this.$clipRects, this.$renderAnnot, this.$textMask, this.$canvasColor, this.$pageBackgroundColor));
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(B b10, Continuation<? super Boolean> continuation) {
        return ((PdfDocumentKt$renderPages$2$1) create(b10, continuation)).invokeSuspend(m.f33901a);
    }
}
