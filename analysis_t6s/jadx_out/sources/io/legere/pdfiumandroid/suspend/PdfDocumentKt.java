package io.legere.pdfiumandroid.suspend;

import Wb.c;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.view.Surface;
import com.alibaba.fastjson.asm.Opcodes;
import com.quick.qt.analytics.pro.j;
import io.legere.pdfiumandroid.Logger;
import io.legere.pdfiumandroid.PdfDocument;
import io.legere.pdfiumandroid.PdfPage;
import io.legere.pdfiumandroid.PdfTextPage;
import io.legere.pdfiumandroid.PdfWriteCallback;
import io.legere.pdfiumandroid.PdfiumCore;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.u;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.f;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.h;
import kotlin.m;
import kotlinx.coroutines.AbstractC2133w;
import kotlinx.coroutines.B;
import kotlinx.coroutines.D;
import kotlinx.coroutines.sync.d;
import p080g.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@a
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bH\u0086@¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bH\u0086@¢\u0006\u0004\b\f\u0010\nJ\u0018\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\bH\u0086@¢\u0006\u0004\b\u000f\u0010\u0010J\u0018\u0010\u0012\u001a\u00020\u00112\u0006\u0010\r\u001a\u00020\bH\u0086@¢\u0006\u0004\b\u0012\u0010\u0010J&\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00152\u0006\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\bH\u0086@¢\u0006\u0004\b\u0016\u0010\u0017Jr\u0010%\u001a\u00020\u001f2\u0006\u0010\u0019\u001a\u00020\u00182\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00152\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u00152\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\u00152\b\b\u0002\u0010 \u001a\u00020\u001f2\b\b\u0002\u0010!\u001a\u00020\u001f2\b\b\u0002\u0010\"\u001a\u00020\b2\b\b\u0002\u0010#\u001a\u00020\b2\u0006\u0010$\u001a\u00020\u0004H\u0086@¢\u0006\u0004\b%\u0010&J\u0010\u0010(\u001a\u00020'H\u0086@¢\u0006\u0004\b(\u0010\nJ\u0016\u0010*\u001a\b\u0012\u0004\u0012\u00020)0\u0015H\u0086@¢\u0006\u0004\b*\u0010\nJ\u0018\u0010-\u001a\u00020,2\u0006\u0010+\u001a\u00020\u000eH\u0087@¢\u0006\u0004\b-\u0010.J&\u0010/\u001a\b\u0012\u0004\u0012\u00020,0\u00152\u0006\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\bH\u0086@¢\u0006\u0004\b/\u0010\u0017J\u0018\u00102\u001a\u00020\u001f2\u0006\u00101\u001a\u000200H\u0086@¢\u0006\u0004\b2\u00103J\u000f\u00104\u001a\u00020\u0011H\u0016¢\u0006\u0004\b4\u00105J\r\u00106\u001a\u00020\u001f¢\u0006\u0004\b6\u00107R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u00108\u001a\u0004\b9\u0010:R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010;¨\u0006<"}, d2 = {"Lio/legere/pdfiumandroid/suspend/PdfDocumentKt;", "Ljava/io/Closeable;", "Lio/legere/pdfiumandroid/PdfDocument;", "document", "Lkotlinx/coroutines/w;", "dispatcher", "<init>", "(Lio/legere/pdfiumandroid/PdfDocument;Lkotlinx/coroutines/w;)V", "", "getPageCount", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "getPageCharCounts", "pageIndex", "Lio/legere/pdfiumandroid/suspend/PdfPageKt;", "openPage", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlin/m;", "deletePage", "fromIndex", "toIndex", "", "openPages", "(IILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroid/view/Surface;", "surface", j.f24333u, "Landroid/graphics/Matrix;", "matrices", "Landroid/graphics/RectF;", "clipRects", "", "renderAnnot", "textMask", "canvasColor", "pageBackgroundColor", "renderCoroutinesDispatcher", "renderPages", "(Landroid/view/Surface;Ljava/util/List;Ljava/util/List;Ljava/util/List;ZZIILkotlinx/coroutines/w;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lio/legere/pdfiumandroid/PdfDocument$Meta;", "getDocumentMeta", "Lio/legere/pdfiumandroid/PdfDocument$Bookmark;", "getTableOfContents", "page", "Lio/legere/pdfiumandroid/suspend/PdfTextPageKt;", "openTextPage", "(Lio/legere/pdfiumandroid/suspend/PdfPageKt;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "openTextPages", "Lio/legere/pdfiumandroid/PdfWriteCallback;", "callback", "saveAsCopy", "(Lio/legere/pdfiumandroid/PdfWriteCallback;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "close", "()V", "safeClose", "()Z", "Lio/legere/pdfiumandroid/PdfDocument;", "getDocument", "()Lio/legere/pdfiumandroid/PdfDocument;", "Lkotlinx/coroutines/w;", "pdfiumandroid_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PdfDocumentKt implements Closeable {
    private final AbstractC2133w dispatcher;
    private final PdfDocument document;

    /* JADX INFO: renamed from: io.legere.pdfiumandroid.suspend.PdfDocumentKt$deletePage$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {2, 0, 0})
    @c(c = "io.legere.pdfiumandroid.suspend.PdfDocumentKt$deletePage$2", f = "PdfDocumentKt.kt", l = {}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ int $pageIndex;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(int i3, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$pageIndex = i3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<m> create(Object obj, Continuation<?> continuation) {
            return PdfDocumentKt.this.new AnonymousClass2(this.$pageIndex, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            f.b(obj);
            PdfDocumentKt.this.getDocument().deletePage(this.$pageIndex);
            return m.f33901a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(B b10, Continuation<? super m> continuation) {
            return ((AnonymousClass2) create(b10, continuation)).invokeSuspend(m.f33901a);
        }
    }

    /* JADX INFO: renamed from: io.legere.pdfiumandroid.suspend.PdfDocumentKt$getDocumentMeta$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lio/legere/pdfiumandroid/PdfDocument$Meta;", "<anonymous>", "(Lkotlinx/coroutines/B;)Lio/legere/pdfiumandroid/PdfDocument$Meta;"}, k = 3, mv = {2, 0, 0})
    @c(c = "io.legere.pdfiumandroid.suspend.PdfDocumentKt$getDocumentMeta$2", f = "PdfDocumentKt.kt", l = {}, m = "invokeSuspend")
    public static final class C17652 extends SuspendLambda implements Function2 {
        int label;

        public C17652(Continuation<? super C17652> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<m> create(Object obj, Continuation<?> continuation) {
            return PdfDocumentKt.this.new C17652(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            f.b(obj);
            return PdfDocumentKt.this.getDocument().getDocumentMeta();
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(B b10, Continuation<? super PdfDocument.Meta> continuation) {
            return ((C17652) create(b10, continuation)).invokeSuspend(m.f33901a);
        }
    }

    /* JADX INFO: renamed from: io.legere.pdfiumandroid.suspend.PdfDocumentKt$getPageCharCounts$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0015\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "", "<anonymous>", "(Lkotlinx/coroutines/B;)[I"}, k = 3, mv = {2, 0, 0})
    @c(c = "io.legere.pdfiumandroid.suspend.PdfDocumentKt$getPageCharCounts$2", f = "PdfDocumentKt.kt", l = {}, m = "invokeSuspend")
    public static final class C17662 extends SuspendLambda implements Function2 {
        int label;

        public C17662(Continuation<? super C17662> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<m> create(Object obj, Continuation<?> continuation) {
            return PdfDocumentKt.this.new C17662(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            f.b(obj);
            return PdfDocumentKt.this.getDocument().getPageCharCounts();
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(B b10, Continuation<? super int[]> continuation) {
            return ((C17662) create(b10, continuation)).invokeSuspend(m.f33901a);
        }
    }

    /* JADX INFO: renamed from: io.legere.pdfiumandroid.suspend.PdfDocumentKt$getPageCount$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "", "<anonymous>", "(Lkotlinx/coroutines/B;)I"}, k = 3, mv = {2, 0, 0})
    @c(c = "io.legere.pdfiumandroid.suspend.PdfDocumentKt$getPageCount$2", f = "PdfDocumentKt.kt", l = {}, m = "invokeSuspend")
    public static final class C17672 extends SuspendLambda implements Function2 {
        int label;

        public C17672(Continuation<? super C17672> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<m> create(Object obj, Continuation<?> continuation) {
            return PdfDocumentKt.this.new C17672(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            f.b(obj);
            return new Integer(PdfDocumentKt.this.getDocument().getPageCount());
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(B b10, Continuation<? super Integer> continuation) {
            return ((C17672) create(b10, continuation)).invokeSuspend(m.f33901a);
        }
    }

    /* JADX INFO: renamed from: io.legere.pdfiumandroid.suspend.PdfDocumentKt$getTableOfContents$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/B;", "", "Lio/legere/pdfiumandroid/PdfDocument$Bookmark;", "<anonymous>", "(Lkotlinx/coroutines/B;)Ljava/util/List;"}, k = 3, mv = {2, 0, 0})
    @c(c = "io.legere.pdfiumandroid.suspend.PdfDocumentKt$getTableOfContents$2", f = "PdfDocumentKt.kt", l = {}, m = "invokeSuspend")
    public static final class C17682 extends SuspendLambda implements Function2 {
        int label;

        public C17682(Continuation<? super C17682> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<m> create(Object obj, Continuation<?> continuation) {
            return PdfDocumentKt.this.new C17682(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            f.b(obj);
            return PdfDocumentKt.this.getDocument().getTableOfContents();
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(B b10, Continuation<? super List<PdfDocument.Bookmark>> continuation) {
            return ((C17682) create(b10, continuation)).invokeSuspend(m.f33901a);
        }
    }

    /* JADX INFO: renamed from: io.legere.pdfiumandroid.suspend.PdfDocumentKt$openPage$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lio/legere/pdfiumandroid/suspend/PdfPageKt;", "<anonymous>", "(Lkotlinx/coroutines/B;)Lio/legere/pdfiumandroid/suspend/PdfPageKt;"}, k = 3, mv = {2, 0, 0})
    @c(c = "io.legere.pdfiumandroid.suspend.PdfDocumentKt$openPage$2", f = "PdfDocumentKt.kt", l = {}, m = "invokeSuspend")
    public static final class C17692 extends SuspendLambda implements Function2 {
        final /* synthetic */ int $pageIndex;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C17692(int i3, Continuation<? super C17692> continuation) {
            super(2, continuation);
            this.$pageIndex = i3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<m> create(Object obj, Continuation<?> continuation) {
            return PdfDocumentKt.this.new C17692(this.$pageIndex, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            f.b(obj);
            return new PdfPageKt(PdfDocumentKt.this.getDocument().openPage(this.$pageIndex), PdfDocumentKt.this.dispatcher);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(B b10, Continuation<? super PdfPageKt> continuation) {
            return ((C17692) create(b10, continuation)).invokeSuspend(m.f33901a);
        }
    }

    /* JADX INFO: renamed from: io.legere.pdfiumandroid.suspend.PdfDocumentKt$openPages$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/B;", "", "Lio/legere/pdfiumandroid/suspend/PdfPageKt;", "<anonymous>", "(Lkotlinx/coroutines/B;)Ljava/util/List;"}, k = 3, mv = {2, 0, 0})
    @c(c = "io.legere.pdfiumandroid.suspend.PdfDocumentKt$openPages$2", f = "PdfDocumentKt.kt", l = {}, m = "invokeSuspend")
    public static final class C17702 extends SuspendLambda implements Function2 {
        final /* synthetic */ int $fromIndex;
        final /* synthetic */ int $toIndex;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C17702(int i3, int i10, Continuation<? super C17702> continuation) {
            super(2, continuation);
            this.$fromIndex = i3;
            this.$toIndex = i10;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<m> create(Object obj, Continuation<?> continuation) {
            return PdfDocumentKt.this.new C17702(this.$fromIndex, this.$toIndex, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            f.b(obj);
            List<PdfPage> listOpenPages = PdfDocumentKt.this.getDocument().openPages(this.$fromIndex, this.$toIndex);
            PdfDocumentKt pdfDocumentKt = PdfDocumentKt.this;
            ArrayList arrayList = new ArrayList(u.h0(listOpenPages));
            Iterator<T> it = listOpenPages.iterator();
            while (it.hasNext()) {
                arrayList.add(new PdfPageKt((PdfPage) it.next(), pdfDocumentKt.dispatcher));
            }
            return arrayList;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(B b10, Continuation<? super List<PdfPageKt>> continuation) {
            return ((C17702) create(b10, continuation)).invokeSuspend(m.f33901a);
        }
    }

    /* JADX INFO: renamed from: io.legere.pdfiumandroid.suspend.PdfDocumentKt$openTextPage$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lio/legere/pdfiumandroid/suspend/PdfTextPageKt;", "<anonymous>", "(Lkotlinx/coroutines/B;)Lio/legere/pdfiumandroid/suspend/PdfTextPageKt;"}, k = 3, mv = {2, 0, 0})
    @c(c = "io.legere.pdfiumandroid.suspend.PdfDocumentKt$openTextPage$2", f = "PdfDocumentKt.kt", l = {}, m = "invokeSuspend")
    public static final class C17712 extends SuspendLambda implements Function2 {
        final /* synthetic */ PdfPageKt $page;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C17712(PdfPageKt pdfPageKt, Continuation<? super C17712> continuation) {
            super(2, continuation);
            this.$page = pdfPageKt;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<m> create(Object obj, Continuation<?> continuation) {
            return PdfDocumentKt.this.new C17712(this.$page, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            f.b(obj);
            return new PdfTextPageKt(PdfDocumentKt.this.getDocument().openTextPage(this.$page.getPage()), PdfDocumentKt.this.dispatcher);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(B b10, Continuation<? super PdfTextPageKt> continuation) {
            return ((C17712) create(b10, continuation)).invokeSuspend(m.f33901a);
        }
    }

    /* JADX INFO: renamed from: io.legere.pdfiumandroid.suspend.PdfDocumentKt$openTextPages$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/B;", "", "Lio/legere/pdfiumandroid/suspend/PdfTextPageKt;", "<anonymous>", "(Lkotlinx/coroutines/B;)Ljava/util/List;"}, k = 3, mv = {2, 0, 0})
    @c(c = "io.legere.pdfiumandroid.suspend.PdfDocumentKt$openTextPages$2", f = "PdfDocumentKt.kt", l = {}, m = "invokeSuspend")
    public static final class C17722 extends SuspendLambda implements Function2 {
        final /* synthetic */ int $fromIndex;
        final /* synthetic */ int $toIndex;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C17722(int i3, int i10, Continuation<? super C17722> continuation) {
            super(2, continuation);
            this.$fromIndex = i3;
            this.$toIndex = i10;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<m> create(Object obj, Continuation<?> continuation) {
            return PdfDocumentKt.this.new C17722(this.$fromIndex, this.$toIndex, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            f.b(obj);
            List<PdfTextPage> listOpenTextPages = PdfDocumentKt.this.getDocument().openTextPages(this.$fromIndex, this.$toIndex);
            PdfDocumentKt pdfDocumentKt = PdfDocumentKt.this;
            ArrayList arrayList = new ArrayList(u.h0(listOpenTextPages));
            Iterator<T> it = listOpenTextPages.iterator();
            while (it.hasNext()) {
                arrayList.add(new PdfTextPageKt((PdfTextPage) it.next(), pdfDocumentKt.dispatcher));
            }
            return arrayList;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(B b10, Continuation<? super List<PdfTextPageKt>> continuation) {
            return ((C17722) create(b10, continuation)).invokeSuspend(m.f33901a);
        }
    }

    /* JADX INFO: renamed from: io.legere.pdfiumandroid.suspend.PdfDocumentKt$renderPages$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @c(c = "io.legere.pdfiumandroid.suspend.PdfDocumentKt", f = "PdfDocumentKt.kt", l = {171, Opcodes.DUP}, m = "renderPages")
    public static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        int I$1;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        boolean Z$0;
        boolean Z$1;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PdfDocumentKt.this.renderPages(null, null, null, null, false, false, 0, 0, null, this);
        }
    }

    /* JADX INFO: renamed from: io.legere.pdfiumandroid.suspend.PdfDocumentKt$saveAsCopy$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "", "<anonymous>", "(Lkotlinx/coroutines/B;)Z"}, k = 3, mv = {2, 0, 0})
    @c(c = "io.legere.pdfiumandroid.suspend.PdfDocumentKt$saveAsCopy$2", f = "PdfDocumentKt.kt", l = {}, m = "invokeSuspend")
    public static final class C17732 extends SuspendLambda implements Function2 {
        final /* synthetic */ PdfWriteCallback $callback;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C17732(PdfWriteCallback pdfWriteCallback, Continuation<? super C17732> continuation) {
            super(2, continuation);
            this.$callback = pdfWriteCallback;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<m> create(Object obj, Continuation<?> continuation) {
            return PdfDocumentKt.this.new C17732(this.$callback, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            f.b(obj);
            return Boolean.valueOf(PdfDocument.saveAsCopy$default(PdfDocumentKt.this.getDocument(), this.$callback, 0, 2, null));
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(B b10, Continuation<? super Boolean> continuation) {
            return ((C17732) create(b10, continuation)).invokeSuspend(m.f33901a);
        }
    }

    public PdfDocumentKt(PdfDocument document, AbstractC2133w dispatcher) {
        h.g(document, "document");
        h.g(dispatcher, "dispatcher");
        this.document = document;
        this.dispatcher = dispatcher;
    }

    public static /* synthetic */ Object renderPages$default(PdfDocumentKt pdfDocumentKt, Surface surface, List list, List list2, List list3, boolean z10, boolean z11, int i3, int i10, AbstractC2133w abstractC2133w, Continuation continuation, int i11, Object obj) {
        if ((i11 & 16) != 0) {
            z10 = false;
        }
        if ((i11 & 32) != 0) {
            z11 = false;
        }
        if ((i11 & 64) != 0) {
            i3 = -8092540;
        }
        if ((i11 & 128) != 0) {
            i10 = -1;
        }
        return pdfDocumentKt.renderPages(surface, list, list2, list3, z10, z11, i3, i10, abstractC2133w, continuation);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.document.close();
    }

    public final Object deletePage(int i3, Continuation<? super m> continuation) throws Throwable {
        Object objN = D.N(this.dispatcher, new AnonymousClass2(i3, null), continuation);
        return objN == CoroutineSingletons.COROUTINE_SUSPENDED ? objN : m.f33901a;
    }

    public final PdfDocument getDocument() {
        return this.document;
    }

    public final Object getDocumentMeta(Continuation<? super PdfDocument.Meta> continuation) {
        return D.N(this.dispatcher, new C17652(null), continuation);
    }

    public final Object getPageCharCounts(Continuation<? super int[]> continuation) {
        return D.N(this.dispatcher, new C17662(null), continuation);
    }

    public final Object getPageCount(Continuation<? super Integer> continuation) {
        return D.N(this.dispatcher, new C17672(null), continuation);
    }

    public final Object getTableOfContents(Continuation<? super List<PdfDocument.Bookmark>> continuation) {
        return D.N(this.dispatcher, new C17682(null), continuation);
    }

    public final Object openPage(int i3, Continuation<? super PdfPageKt> continuation) {
        return D.N(this.dispatcher, new C17692(i3, null), continuation);
    }

    public final Object openPages(int i3, int i10, Continuation<? super List<PdfPageKt>> continuation) {
        return D.N(this.dispatcher, new C17702(i3, i10, null), continuation);
    }

    public final Object openTextPage(PdfPageKt pdfPageKt, Continuation<? super PdfTextPageKt> continuation) {
        return D.N(this.dispatcher, new C17712(pdfPageKt, null), continuation);
    }

    public final Object openTextPages(int i3, int i10, Continuation<? super List<PdfTextPageKt>> continuation) {
        return D.N(this.dispatcher, new C17722(i3, i10, null), continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object renderPages(Surface surface, List<PdfPageKt> list, List<? extends Matrix> list2, List<? extends RectF> list3, boolean z10, boolean z11, int i3, int i10, AbstractC2133w abstractC2133w, Continuation<? super Boolean> continuation) throws Throwable {
        AnonymousClass1 anonymousClass1;
        kotlinx.coroutines.sync.a aVar;
        AbstractC2133w abstractC2133w2;
        Surface surface2;
        boolean z12;
        int i11;
        int i12;
        List<? extends Matrix> list4;
        List<? extends RectF> list5;
        boolean z13;
        PdfDocumentKt pdfDocumentKt;
        List<PdfPageKt> list6;
        kotlinx.coroutines.sync.a aVar2;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i13 = anonymousClass1.label;
            if ((i13 & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i13 - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object objN = anonymousClass1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i14 = anonymousClass1.label;
        try {
            if (i14 == 0) {
                f.b(objN);
                kotlinx.coroutines.sync.a surfaceMutex = PdfiumCore.INSTANCE.getSurfaceMutex();
                anonymousClass1.L$0 = this;
                anonymousClass1.L$1 = surface;
                anonymousClass1.L$2 = list;
                anonymousClass1.L$3 = list2;
                anonymousClass1.L$4 = list3;
                anonymousClass1.L$5 = abstractC2133w;
                anonymousClass1.L$6 = surfaceMutex;
                anonymousClass1.Z$0 = z10;
                anonymousClass1.Z$1 = z11;
                anonymousClass1.I$0 = i3;
                anonymousClass1.I$1 = i10;
                anonymousClass1.label = 1;
                d dVar = (d) surfaceMutex;
                if (dVar.c(anonymousClass1) != coroutineSingletons) {
                    aVar = dVar;
                    abstractC2133w2 = abstractC2133w;
                    surface2 = surface;
                    z12 = z11;
                    i11 = i3;
                    i12 = i10;
                    list4 = list2;
                    list5 = list3;
                    z13 = z10;
                    pdfDocumentKt = this;
                    list6 = list;
                }
                return coroutineSingletons;
            }
            if (i14 != 1) {
                if (i14 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                aVar2 = (kotlinx.coroutines.sync.a) anonymousClass1.L$0;
                try {
                    f.b(objN);
                    ((d) aVar2).e(null);
                    return objN;
                } catch (Throwable th) {
                    th = th;
                    ((d) aVar2).e(null);
                    throw th;
                }
            }
            int i15 = anonymousClass1.I$1;
            int i16 = anonymousClass1.I$0;
            boolean z14 = anonymousClass1.Z$1;
            boolean z15 = anonymousClass1.Z$0;
            kotlinx.coroutines.sync.a aVar3 = (kotlinx.coroutines.sync.a) anonymousClass1.L$6;
            AbstractC2133w abstractC2133w3 = (AbstractC2133w) anonymousClass1.L$5;
            List<? extends RectF> list7 = (List) anonymousClass1.L$4;
            List<? extends Matrix> list8 = (List) anonymousClass1.L$3;
            List<PdfPageKt> list9 = (List) anonymousClass1.L$2;
            Surface surface3 = (Surface) anonymousClass1.L$1;
            PdfDocumentKt pdfDocumentKt2 = (PdfDocumentKt) anonymousClass1.L$0;
            f.b(objN);
            list5 = list7;
            list4 = list8;
            i12 = i15;
            i11 = i16;
            aVar = aVar3;
            abstractC2133w2 = abstractC2133w3;
            list6 = list9;
            surface2 = surface3;
            z12 = z14;
            z13 = z15;
            pdfDocumentKt = pdfDocumentKt2;
            PdfDocumentKt$renderPages$2$1 pdfDocumentKt$renderPages$2$1 = new PdfDocumentKt$renderPages$2$1(pdfDocumentKt, surface2, list6, list4, list5, z13, z12, i11, i12, null);
            anonymousClass1.L$0 = aVar;
            anonymousClass1.L$1 = null;
            anonymousClass1.L$2 = null;
            anonymousClass1.L$3 = null;
            anonymousClass1.L$4 = null;
            anonymousClass1.L$5 = null;
            anonymousClass1.L$6 = null;
            anonymousClass1.label = 2;
            objN = D.N(abstractC2133w2, pdfDocumentKt$renderPages$2$1, anonymousClass1);
            if (objN != coroutineSingletons) {
                aVar2 = aVar;
                ((d) aVar2).e(null);
                return objN;
            }
            return coroutineSingletons;
        } catch (Throwable th2) {
            th = th2;
            aVar2 = aVar;
            ((d) aVar2).e(null);
            throw th;
        }
    }

    public final boolean safeClose() {
        try {
            this.document.close();
            return true;
        } catch (IllegalStateException e10) {
            Logger.INSTANCE.e("PdfDocumentKt", e10, "PdfDocumentKt.safeClose");
            return false;
        }
    }

    public final Object saveAsCopy(PdfWriteCallback pdfWriteCallback, Continuation<? super Boolean> continuation) {
        return D.N(this.dispatcher, new C17732(pdfWriteCallback, null), continuation);
    }
}
