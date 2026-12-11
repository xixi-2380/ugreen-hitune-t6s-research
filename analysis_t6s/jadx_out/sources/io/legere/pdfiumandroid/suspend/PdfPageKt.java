package io.legere.pdfiumandroid.suspend;

import Wb.c;
import Zc.e;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Point;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.Surface;
import com.alibaba.fastjson.asm.Opcodes;
import io.legere.pdfiumandroid.Logger;
import io.legere.pdfiumandroid.PdfDocument;
import io.legere.pdfiumandroid.PdfPage;
import io.legere.pdfiumandroid.PdfiumCore;
import io.legere.pdfiumandroid.util.Size;
import java.io.Closeable;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.f;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.h;
import kotlin.m;
import kotlinx.coroutines.AbstractC2133w;
import kotlinx.coroutines.B;
import kotlinx.coroutines.D;
import kotlinx.coroutines.L;
import kotlinx.coroutines.android.d;
import p080g.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@a
@Metadata(d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bH\u0086@¢\u0006\u0004\b\t\u0010\nJ\u0018\u0010\r\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000bH\u0086@¢\u0006\u0004\b\r\u0010\u000eJ\u0018\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u000bH\u0086@¢\u0006\u0004\b\u000f\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000bH\u0086@¢\u0006\u0004\b\u0010\u0010\nJ\u0010\u0010\u0011\u001a\u00020\u000bH\u0086@¢\u0006\u0004\b\u0011\u0010\nJ\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0086@¢\u0006\u0004\b\u0013\u0010\nJ\u0010\u0010\u0014\u001a\u00020\u000bH\u0086@¢\u0006\u0004\b\u0014\u0010\nJ\u0010\u0010\u0016\u001a\u00020\u0015H\u0086@¢\u0006\u0004\b\u0016\u0010\nJ\u0010\u0010\u0017\u001a\u00020\u0015H\u0086@¢\u0006\u0004\b\u0017\u0010\nJ\u0010\u0010\u0018\u001a\u00020\u0015H\u0086@¢\u0006\u0004\b\u0018\u0010\nJ\u0010\u0010\u0019\u001a\u00020\u0015H\u0086@¢\u0006\u0004\b\u0019\u0010\nJ\u0010\u0010\u001a\u001a\u00020\u0015H\u0086@¢\u0006\u0004\b\u001a\u0010\nJ\u0010\u0010\u001b\u001a\u00020\u0015H\u0086@¢\u0006\u0004\b\u001b\u0010\nJ\u0018\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\f\u001a\u00020\u000bH\u0086@¢\u0006\u0004\b\u001d\u0010\u000eJX\u0010(\u001a\u00020$2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\u0006\u0010 \u001a\u00020\u000b2\u0006\u0010!\u001a\u00020\u000b2\u0006\u0010\"\u001a\u00020\u000b2\u0006\u0010#\u001a\u00020\u000b2\b\b\u0002\u0010%\u001a\u00020$2\b\b\u0002\u0010&\u001a\u00020\u000b2\b\b\u0002\u0010'\u001a\u00020\u000bH\u0086@¢\u0006\u0004\b(\u0010)JR\u0010(\u001a\u00020$2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\u0006\u0010*\u001a\u00020\u00122\u0006\u0010+\u001a\u00020\u00152\b\b\u0002\u0010%\u001a\u00020$2\b\b\u0002\u0010,\u001a\u00020$2\b\b\u0002\u0010&\u001a\u00020\u000b2\b\b\u0002\u0010'\u001a\u00020\u000bH\u0086@¢\u0006\u0004\b(\u0010-J`\u00101\u001a\u0002002\u0006\u0010/\u001a\u00020.2\u0006\u0010 \u001a\u00020\u000b2\u0006\u0010!\u001a\u00020\u000b2\u0006\u0010\"\u001a\u00020\u000b2\u0006\u0010#\u001a\u00020\u000b2\b\b\u0002\u0010%\u001a\u00020$2\b\b\u0002\u0010,\u001a\u00020$2\b\b\u0002\u0010&\u001a\u00020\u000b2\b\b\u0002\u0010'\u001a\u00020\u000bH\u0086@¢\u0006\u0004\b1\u00102JR\u00101\u001a\u0002002\b\u0010/\u001a\u0004\u0018\u00010.2\u0006\u0010*\u001a\u00020\u00122\u0006\u0010+\u001a\u00020\u00152\b\b\u0002\u0010%\u001a\u00020$2\b\b\u0002\u0010,\u001a\u00020$2\b\b\u0002\u0010&\u001a\u00020\u000b2\b\b\u0002\u0010'\u001a\u00020\u000bH\u0086@¢\u0006\u0004\b1\u00103J\u0016\u00106\u001a\b\u0012\u0004\u0012\u00020504H\u0086@¢\u0006\u0004\b6\u0010\nJH\u0010>\u001a\u00020=2\u0006\u0010 \u001a\u00020\u000b2\u0006\u0010!\u001a\u00020\u000b2\u0006\u00107\u001a\u00020\u000b2\u0006\u00108\u001a\u00020\u000b2\u0006\u00109\u001a\u00020\u000b2\u0006\u0010;\u001a\u00020:2\u0006\u0010<\u001a\u00020:H\u0086@¢\u0006\u0004\b>\u0010?JH\u0010C\u001a\u00020B2\u0006\u0010 \u001a\u00020\u000b2\u0006\u0010!\u001a\u00020\u000b2\u0006\u00107\u001a\u00020\u000b2\u0006\u00108\u001a\u00020\u000b2\u0006\u00109\u001a\u00020\u000b2\u0006\u0010@\u001a\u00020\u000b2\u0006\u0010A\u001a\u00020\u000bH\u0086@¢\u0006\u0004\bC\u0010DJ@\u0010G\u001a\u00020F2\u0006\u0010 \u001a\u00020\u000b2\u0006\u0010!\u001a\u00020\u000b2\u0006\u00107\u001a\u00020\u000b2\u0006\u00108\u001a\u00020\u000b2\u0006\u00109\u001a\u00020\u000b2\u0006\u0010E\u001a\u00020\u0015H\u0086@¢\u0006\u0004\bG\u0010HJ@\u0010I\u001a\u00020\u00152\u0006\u0010 \u001a\u00020\u000b2\u0006\u0010!\u001a\u00020\u000b2\u0006\u00107\u001a\u00020\u000b2\u0006\u00108\u001a\u00020\u000b2\u0006\u00109\u001a\u00020\u000b2\u0006\u0010E\u001a\u00020FH\u0086@¢\u0006\u0004\bI\u0010JJ\u000f\u0010K\u001a\u000200H\u0016¢\u0006\u0004\bK\u0010LJ\r\u0010M\u001a\u00020$¢\u0006\u0004\bM\u0010NR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010O\u001a\u0004\bP\u0010QR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010R¨\u0006S"}, d2 = {"Lio/legere/pdfiumandroid/suspend/PdfPageKt;", "Ljava/io/Closeable;", "Lio/legere/pdfiumandroid/PdfPage;", "page", "Lkotlinx/coroutines/w;", "dispatcher", "<init>", "(Lio/legere/pdfiumandroid/PdfPage;Lkotlinx/coroutines/w;)V", "Lio/legere/pdfiumandroid/suspend/PdfTextPageKt;", "openTextPage", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "screenDpi", "getPageWidth", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPageHeight", "getPageWidthPoint", "getPageHeightPoint", "Landroid/graphics/Matrix;", "getPageMatrix", "getPageRotation", "Landroid/graphics/RectF;", "getPageCropBox", "getPageMediaBox", "getPageBleedBox", "getPageTrimBox", "getPageArtBox", "getPageBoundingBox", "Lio/legere/pdfiumandroid/util/Size;", "getPageSize", "Landroid/view/Surface;", "surface", "startX", "startY", "drawSizeX", "drawSizeY", "", "renderAnnot", "canvasColor", "pageBackgroundColor", "renderPage", "(Landroid/view/Surface;IIIIZIILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "matrix", "clipRect", "textMask", "(Landroid/view/Surface;Landroid/graphics/Matrix;Landroid/graphics/RectF;ZZIILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroid/graphics/Bitmap;", "bitmap", "Lkotlin/m;", "renderPageBitmap", "(Landroid/graphics/Bitmap;IIIIZZIILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "(Landroid/graphics/Bitmap;Landroid/graphics/Matrix;Landroid/graphics/RectF;ZZIILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "Lio/legere/pdfiumandroid/PdfDocument$Link;", "getPageLinks", "sizeX", "sizeY", "rotate", "", "pageX", "pageY", "Landroid/graphics/Point;", "mapPageCoordsToDevice", "(IIIIIDDLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deviceX", "deviceY", "Landroid/graphics/PointF;", "mapDeviceCoordsToPage", "(IIIIIIILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "coords", "Landroid/graphics/Rect;", "mapRectToDevice", "(IIIIILandroid/graphics/RectF;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "mapRectToPage", "(IIIIILandroid/graphics/Rect;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "close", "()V", "safeClose", "()Z", "Lio/legere/pdfiumandroid/PdfPage;", "getPage", "()Lio/legere/pdfiumandroid/PdfPage;", "Lkotlinx/coroutines/w;", "pdfiumandroid_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PdfPageKt implements Closeable {
    private final AbstractC2133w dispatcher;
    private final PdfPage page;

    /* JADX INFO: renamed from: io.legere.pdfiumandroid.suspend.PdfPageKt$getPageArtBox$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Landroid/graphics/RectF;", "<anonymous>", "(Lkotlinx/coroutines/B;)Landroid/graphics/RectF;"}, k = 3, mv = {2, 0, 0})
    @c(c = "io.legere.pdfiumandroid.suspend.PdfPageKt$getPageArtBox$2", f = "PdfPageKt.kt", l = {}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends SuspendLambda implements Function2 {
        int label;

        public AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<m> create(Object obj, Continuation<?> continuation) {
            return PdfPageKt.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            f.b(obj);
            return PdfPageKt.this.getPage().getPageArtBox();
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(B b10, Continuation<? super RectF> continuation) {
            return ((AnonymousClass2) create(b10, continuation)).invokeSuspend(m.f33901a);
        }
    }

    /* JADX INFO: renamed from: io.legere.pdfiumandroid.suspend.PdfPageKt$getPageBleedBox$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Landroid/graphics/RectF;", "<anonymous>", "(Lkotlinx/coroutines/B;)Landroid/graphics/RectF;"}, k = 3, mv = {2, 0, 0})
    @c(c = "io.legere.pdfiumandroid.suspend.PdfPageKt$getPageBleedBox$2", f = "PdfPageKt.kt", l = {}, m = "invokeSuspend")
    public static final class C17742 extends SuspendLambda implements Function2 {
        int label;

        public C17742(Continuation<? super C17742> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<m> create(Object obj, Continuation<?> continuation) {
            return PdfPageKt.this.new C17742(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            f.b(obj);
            return PdfPageKt.this.getPage().getPageBleedBox();
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(B b10, Continuation<? super RectF> continuation) {
            return ((C17742) create(b10, continuation)).invokeSuspend(m.f33901a);
        }
    }

    /* JADX INFO: renamed from: io.legere.pdfiumandroid.suspend.PdfPageKt$getPageBoundingBox$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Landroid/graphics/RectF;", "<anonymous>", "(Lkotlinx/coroutines/B;)Landroid/graphics/RectF;"}, k = 3, mv = {2, 0, 0})
    @c(c = "io.legere.pdfiumandroid.suspend.PdfPageKt$getPageBoundingBox$2", f = "PdfPageKt.kt", l = {}, m = "invokeSuspend")
    public static final class C17752 extends SuspendLambda implements Function2 {
        int label;

        public C17752(Continuation<? super C17752> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<m> create(Object obj, Continuation<?> continuation) {
            return PdfPageKt.this.new C17752(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            f.b(obj);
            return PdfPageKt.this.getPage().getPageBoundingBox();
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(B b10, Continuation<? super RectF> continuation) {
            return ((C17752) create(b10, continuation)).invokeSuspend(m.f33901a);
        }
    }

    /* JADX INFO: renamed from: io.legere.pdfiumandroid.suspend.PdfPageKt$getPageCropBox$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Landroid/graphics/RectF;", "<anonymous>", "(Lkotlinx/coroutines/B;)Landroid/graphics/RectF;"}, k = 3, mv = {2, 0, 0})
    @c(c = "io.legere.pdfiumandroid.suspend.PdfPageKt$getPageCropBox$2", f = "PdfPageKt.kt", l = {}, m = "invokeSuspend")
    public static final class C17762 extends SuspendLambda implements Function2 {
        int label;

        public C17762(Continuation<? super C17762> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<m> create(Object obj, Continuation<?> continuation) {
            return PdfPageKt.this.new C17762(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            f.b(obj);
            return PdfPageKt.this.getPage().getPageCropBox();
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(B b10, Continuation<? super RectF> continuation) {
            return ((C17762) create(b10, continuation)).invokeSuspend(m.f33901a);
        }
    }

    /* JADX INFO: renamed from: io.legere.pdfiumandroid.suspend.PdfPageKt$getPageHeight$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "", "<anonymous>", "(Lkotlinx/coroutines/B;)I"}, k = 3, mv = {2, 0, 0})
    @c(c = "io.legere.pdfiumandroid.suspend.PdfPageKt$getPageHeight$2", f = "PdfPageKt.kt", l = {}, m = "invokeSuspend")
    public static final class C17772 extends SuspendLambda implements Function2 {
        final /* synthetic */ int $screenDpi;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C17772(int i3, Continuation<? super C17772> continuation) {
            super(2, continuation);
            this.$screenDpi = i3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<m> create(Object obj, Continuation<?> continuation) {
            return PdfPageKt.this.new C17772(this.$screenDpi, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            f.b(obj);
            return new Integer(PdfPageKt.this.getPage().getPageHeight(this.$screenDpi));
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(B b10, Continuation<? super Integer> continuation) {
            return ((C17772) create(b10, continuation)).invokeSuspend(m.f33901a);
        }
    }

    /* JADX INFO: renamed from: io.legere.pdfiumandroid.suspend.PdfPageKt$getPageHeightPoint$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "", "<anonymous>", "(Lkotlinx/coroutines/B;)I"}, k = 3, mv = {2, 0, 0})
    @c(c = "io.legere.pdfiumandroid.suspend.PdfPageKt$getPageHeightPoint$2", f = "PdfPageKt.kt", l = {}, m = "invokeSuspend")
    public static final class C17782 extends SuspendLambda implements Function2 {
        int label;

        public C17782(Continuation<? super C17782> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<m> create(Object obj, Continuation<?> continuation) {
            return PdfPageKt.this.new C17782(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            f.b(obj);
            return new Integer(PdfPageKt.this.getPage().getPageHeightPoint());
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(B b10, Continuation<? super Integer> continuation) {
            return ((C17782) create(b10, continuation)).invokeSuspend(m.f33901a);
        }
    }

    /* JADX INFO: renamed from: io.legere.pdfiumandroid.suspend.PdfPageKt$getPageLinks$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/B;", "", "Lio/legere/pdfiumandroid/PdfDocument$Link;", "<anonymous>", "(Lkotlinx/coroutines/B;)Ljava/util/List;"}, k = 3, mv = {2, 0, 0})
    @c(c = "io.legere.pdfiumandroid.suspend.PdfPageKt$getPageLinks$2", f = "PdfPageKt.kt", l = {}, m = "invokeSuspend")
    public static final class C17792 extends SuspendLambda implements Function2 {
        int label;

        public C17792(Continuation<? super C17792> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<m> create(Object obj, Continuation<?> continuation) {
            return PdfPageKt.this.new C17792(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            f.b(obj);
            return PdfPageKt.this.getPage().getPageLinks();
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(B b10, Continuation<? super List<PdfDocument.Link>> continuation) {
            return ((C17792) create(b10, continuation)).invokeSuspend(m.f33901a);
        }
    }

    /* JADX INFO: renamed from: io.legere.pdfiumandroid.suspend.PdfPageKt$getPageMatrix$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Landroid/graphics/Matrix;", "<anonymous>", "(Lkotlinx/coroutines/B;)Landroid/graphics/Matrix;"}, k = 3, mv = {2, 0, 0})
    @c(c = "io.legere.pdfiumandroid.suspend.PdfPageKt$getPageMatrix$2", f = "PdfPageKt.kt", l = {}, m = "invokeSuspend")
    public static final class C17802 extends SuspendLambda implements Function2 {
        int label;

        public C17802(Continuation<? super C17802> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<m> create(Object obj, Continuation<?> continuation) {
            return PdfPageKt.this.new C17802(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            f.b(obj);
            return PdfPageKt.this.getPage().getPageMatrix();
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(B b10, Continuation<? super Matrix> continuation) {
            return ((C17802) create(b10, continuation)).invokeSuspend(m.f33901a);
        }
    }

    /* JADX INFO: renamed from: io.legere.pdfiumandroid.suspend.PdfPageKt$getPageMediaBox$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Landroid/graphics/RectF;", "<anonymous>", "(Lkotlinx/coroutines/B;)Landroid/graphics/RectF;"}, k = 3, mv = {2, 0, 0})
    @c(c = "io.legere.pdfiumandroid.suspend.PdfPageKt$getPageMediaBox$2", f = "PdfPageKt.kt", l = {}, m = "invokeSuspend")
    public static final class C17812 extends SuspendLambda implements Function2 {
        int label;

        public C17812(Continuation<? super C17812> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<m> create(Object obj, Continuation<?> continuation) {
            return PdfPageKt.this.new C17812(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            f.b(obj);
            return PdfPageKt.this.getPage().getPageMediaBox();
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(B b10, Continuation<? super RectF> continuation) {
            return ((C17812) create(b10, continuation)).invokeSuspend(m.f33901a);
        }
    }

    /* JADX INFO: renamed from: io.legere.pdfiumandroid.suspend.PdfPageKt$getPageRotation$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "", "<anonymous>", "(Lkotlinx/coroutines/B;)I"}, k = 3, mv = {2, 0, 0})
    @c(c = "io.legere.pdfiumandroid.suspend.PdfPageKt$getPageRotation$2", f = "PdfPageKt.kt", l = {}, m = "invokeSuspend")
    public static final class C17822 extends SuspendLambda implements Function2 {
        int label;

        public C17822(Continuation<? super C17822> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<m> create(Object obj, Continuation<?> continuation) {
            return PdfPageKt.this.new C17822(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            f.b(obj);
            return new Integer(PdfPageKt.this.getPage().getPageRotation());
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(B b10, Continuation<? super Integer> continuation) {
            return ((C17822) create(b10, continuation)).invokeSuspend(m.f33901a);
        }
    }

    /* JADX INFO: renamed from: io.legere.pdfiumandroid.suspend.PdfPageKt$getPageSize$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lio/legere/pdfiumandroid/util/Size;", "<anonymous>", "(Lkotlinx/coroutines/B;)Lio/legere/pdfiumandroid/util/Size;"}, k = 3, mv = {2, 0, 0})
    @c(c = "io.legere.pdfiumandroid.suspend.PdfPageKt$getPageSize$2", f = "PdfPageKt.kt", l = {}, m = "invokeSuspend")
    public static final class C17832 extends SuspendLambda implements Function2 {
        final /* synthetic */ int $screenDpi;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C17832(int i3, Continuation<? super C17832> continuation) {
            super(2, continuation);
            this.$screenDpi = i3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<m> create(Object obj, Continuation<?> continuation) {
            return PdfPageKt.this.new C17832(this.$screenDpi, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            f.b(obj);
            return PdfPageKt.this.getPage().getPageSize(this.$screenDpi);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(B b10, Continuation<? super Size> continuation) {
            return ((C17832) create(b10, continuation)).invokeSuspend(m.f33901a);
        }
    }

    /* JADX INFO: renamed from: io.legere.pdfiumandroid.suspend.PdfPageKt$getPageTrimBox$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Landroid/graphics/RectF;", "<anonymous>", "(Lkotlinx/coroutines/B;)Landroid/graphics/RectF;"}, k = 3, mv = {2, 0, 0})
    @c(c = "io.legere.pdfiumandroid.suspend.PdfPageKt$getPageTrimBox$2", f = "PdfPageKt.kt", l = {}, m = "invokeSuspend")
    public static final class C17842 extends SuspendLambda implements Function2 {
        int label;

        public C17842(Continuation<? super C17842> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<m> create(Object obj, Continuation<?> continuation) {
            return PdfPageKt.this.new C17842(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            f.b(obj);
            return PdfPageKt.this.getPage().getPageTrimBox();
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(B b10, Continuation<? super RectF> continuation) {
            return ((C17842) create(b10, continuation)).invokeSuspend(m.f33901a);
        }
    }

    /* JADX INFO: renamed from: io.legere.pdfiumandroid.suspend.PdfPageKt$getPageWidth$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "", "<anonymous>", "(Lkotlinx/coroutines/B;)I"}, k = 3, mv = {2, 0, 0})
    @c(c = "io.legere.pdfiumandroid.suspend.PdfPageKt$getPageWidth$2", f = "PdfPageKt.kt", l = {}, m = "invokeSuspend")
    public static final class C17852 extends SuspendLambda implements Function2 {
        final /* synthetic */ int $screenDpi;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C17852(int i3, Continuation<? super C17852> continuation) {
            super(2, continuation);
            this.$screenDpi = i3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<m> create(Object obj, Continuation<?> continuation) {
            return PdfPageKt.this.new C17852(this.$screenDpi, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            f.b(obj);
            return new Integer(PdfPageKt.this.getPage().getPageWidth(this.$screenDpi));
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(B b10, Continuation<? super Integer> continuation) {
            return ((C17852) create(b10, continuation)).invokeSuspend(m.f33901a);
        }
    }

    /* JADX INFO: renamed from: io.legere.pdfiumandroid.suspend.PdfPageKt$getPageWidthPoint$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "", "<anonymous>", "(Lkotlinx/coroutines/B;)I"}, k = 3, mv = {2, 0, 0})
    @c(c = "io.legere.pdfiumandroid.suspend.PdfPageKt$getPageWidthPoint$2", f = "PdfPageKt.kt", l = {}, m = "invokeSuspend")
    public static final class C17862 extends SuspendLambda implements Function2 {
        int label;

        public C17862(Continuation<? super C17862> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<m> create(Object obj, Continuation<?> continuation) {
            return PdfPageKt.this.new C17862(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            f.b(obj);
            return new Integer(PdfPageKt.this.getPage().getPageWidthPoint());
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(B b10, Continuation<? super Integer> continuation) {
            return ((C17862) create(b10, continuation)).invokeSuspend(m.f33901a);
        }
    }

    /* JADX INFO: renamed from: io.legere.pdfiumandroid.suspend.PdfPageKt$mapDeviceCoordsToPage$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Landroid/graphics/PointF;", "<anonymous>", "(Lkotlinx/coroutines/B;)Landroid/graphics/PointF;"}, k = 3, mv = {2, 0, 0})
    @c(c = "io.legere.pdfiumandroid.suspend.PdfPageKt$mapDeviceCoordsToPage$2", f = "PdfPageKt.kt", l = {}, m = "invokeSuspend")
    public static final class C17872 extends SuspendLambda implements Function2 {
        final /* synthetic */ int $deviceX;
        final /* synthetic */ int $deviceY;
        final /* synthetic */ int $rotate;
        final /* synthetic */ int $sizeX;
        final /* synthetic */ int $sizeY;
        final /* synthetic */ int $startX;
        final /* synthetic */ int $startY;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C17872(int i3, int i10, int i11, int i12, int i13, int i14, int i15, Continuation<? super C17872> continuation) {
            super(2, continuation);
            this.$startX = i3;
            this.$startY = i10;
            this.$sizeX = i11;
            this.$sizeY = i12;
            this.$rotate = i13;
            this.$deviceX = i14;
            this.$deviceY = i15;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<m> create(Object obj, Continuation<?> continuation) {
            return PdfPageKt.this.new C17872(this.$startX, this.$startY, this.$sizeX, this.$sizeY, this.$rotate, this.$deviceX, this.$deviceY, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            f.b(obj);
            return PdfPageKt.this.getPage().mapDeviceCoordsToPage(this.$startX, this.$startY, this.$sizeX, this.$sizeY, this.$rotate, this.$deviceX, this.$deviceY);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(B b10, Continuation<? super PointF> continuation) {
            return ((C17872) create(b10, continuation)).invokeSuspend(m.f33901a);
        }
    }

    /* JADX INFO: renamed from: io.legere.pdfiumandroid.suspend.PdfPageKt$mapPageCoordsToDevice$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Landroid/graphics/Point;", "<anonymous>", "(Lkotlinx/coroutines/B;)Landroid/graphics/Point;"}, k = 3, mv = {2, 0, 0})
    @c(c = "io.legere.pdfiumandroid.suspend.PdfPageKt$mapPageCoordsToDevice$2", f = "PdfPageKt.kt", l = {}, m = "invokeSuspend")
    public static final class C17882 extends SuspendLambda implements Function2 {
        final /* synthetic */ double $pageX;
        final /* synthetic */ double $pageY;
        final /* synthetic */ int $rotate;
        final /* synthetic */ int $sizeX;
        final /* synthetic */ int $sizeY;
        final /* synthetic */ int $startX;
        final /* synthetic */ int $startY;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C17882(int i3, int i10, int i11, int i12, int i13, double d10, double d11, Continuation<? super C17882> continuation) {
            super(2, continuation);
            this.$startX = i3;
            this.$startY = i10;
            this.$sizeX = i11;
            this.$sizeY = i12;
            this.$rotate = i13;
            this.$pageX = d10;
            this.$pageY = d11;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<m> create(Object obj, Continuation<?> continuation) {
            return PdfPageKt.this.new C17882(this.$startX, this.$startY, this.$sizeX, this.$sizeY, this.$rotate, this.$pageX, this.$pageY, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            f.b(obj);
            return PdfPageKt.this.getPage().mapPageCoordsToDevice(this.$startX, this.$startY, this.$sizeX, this.$sizeY, this.$rotate, this.$pageX, this.$pageY);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(B b10, Continuation<? super Point> continuation) {
            return ((C17882) create(b10, continuation)).invokeSuspend(m.f33901a);
        }
    }

    /* JADX INFO: renamed from: io.legere.pdfiumandroid.suspend.PdfPageKt$mapRectToDevice$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Landroid/graphics/Rect;", "<anonymous>", "(Lkotlinx/coroutines/B;)Landroid/graphics/Rect;"}, k = 3, mv = {2, 0, 0})
    @c(c = "io.legere.pdfiumandroid.suspend.PdfPageKt$mapRectToDevice$2", f = "PdfPageKt.kt", l = {}, m = "invokeSuspend")
    public static final class C17892 extends SuspendLambda implements Function2 {
        final /* synthetic */ RectF $coords;
        final /* synthetic */ int $rotate;
        final /* synthetic */ int $sizeX;
        final /* synthetic */ int $sizeY;
        final /* synthetic */ int $startX;
        final /* synthetic */ int $startY;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C17892(int i3, int i10, int i11, int i12, int i13, RectF rectF, Continuation<? super C17892> continuation) {
            super(2, continuation);
            this.$startX = i3;
            this.$startY = i10;
            this.$sizeX = i11;
            this.$sizeY = i12;
            this.$rotate = i13;
            this.$coords = rectF;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<m> create(Object obj, Continuation<?> continuation) {
            return PdfPageKt.this.new C17892(this.$startX, this.$startY, this.$sizeX, this.$sizeY, this.$rotate, this.$coords, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            f.b(obj);
            return PdfPageKt.this.getPage().mapRectToDevice(this.$startX, this.$startY, this.$sizeX, this.$sizeY, this.$rotate, this.$coords);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(B b10, Continuation<? super Rect> continuation) {
            return ((C17892) create(b10, continuation)).invokeSuspend(m.f33901a);
        }
    }

    /* JADX INFO: renamed from: io.legere.pdfiumandroid.suspend.PdfPageKt$mapRectToPage$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Landroid/graphics/RectF;", "<anonymous>", "(Lkotlinx/coroutines/B;)Landroid/graphics/RectF;"}, k = 3, mv = {2, 0, 0})
    @c(c = "io.legere.pdfiumandroid.suspend.PdfPageKt$mapRectToPage$2", f = "PdfPageKt.kt", l = {}, m = "invokeSuspend")
    public static final class C17902 extends SuspendLambda implements Function2 {
        final /* synthetic */ Rect $coords;
        final /* synthetic */ int $rotate;
        final /* synthetic */ int $sizeX;
        final /* synthetic */ int $sizeY;
        final /* synthetic */ int $startX;
        final /* synthetic */ int $startY;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C17902(int i3, int i10, int i11, int i12, int i13, Rect rect, Continuation<? super C17902> continuation) {
            super(2, continuation);
            this.$startX = i3;
            this.$startY = i10;
            this.$sizeX = i11;
            this.$sizeY = i12;
            this.$rotate = i13;
            this.$coords = rect;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<m> create(Object obj, Continuation<?> continuation) {
            return PdfPageKt.this.new C17902(this.$startX, this.$startY, this.$sizeX, this.$sizeY, this.$rotate, this.$coords, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            f.b(obj);
            return PdfPageKt.this.getPage().mapRectToPage(this.$startX, this.$startY, this.$sizeX, this.$sizeY, this.$rotate, this.$coords);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(B b10, Continuation<? super RectF> continuation) {
            return ((C17902) create(b10, continuation)).invokeSuspend(m.f33901a);
        }
    }

    /* JADX INFO: renamed from: io.legere.pdfiumandroid.suspend.PdfPageKt$openTextPage$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lio/legere/pdfiumandroid/suspend/PdfTextPageKt;", "<anonymous>", "(Lkotlinx/coroutines/B;)Lio/legere/pdfiumandroid/suspend/PdfTextPageKt;"}, k = 3, mv = {2, 0, 0})
    @c(c = "io.legere.pdfiumandroid.suspend.PdfPageKt$openTextPage$2", f = "PdfPageKt.kt", l = {}, m = "invokeSuspend")
    public static final class C17912 extends SuspendLambda implements Function2 {
        int label;

        public C17912(Continuation<? super C17912> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<m> create(Object obj, Continuation<?> continuation) {
            return PdfPageKt.this.new C17912(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            f.b(obj);
            return new PdfTextPageKt(PdfPageKt.this.getPage().openTextPage(), PdfPageKt.this.dispatcher);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(B b10, Continuation<? super PdfTextPageKt> continuation) {
            return ((C17912) create(b10, continuation)).invokeSuspend(m.f33901a);
        }
    }

    /* JADX INFO: renamed from: io.legere.pdfiumandroid.suspend.PdfPageKt$renderPage$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @c(c = "io.legere.pdfiumandroid.suspend.PdfPageKt", f = "PdfPageKt.kt", l = {399, 167, Opcodes.PUTFIELD, 194}, m = "renderPage")
    public static final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        int I$1;
        int I$2;
        int I$3;
        int I$4;
        int I$5;
        long J$0;
        long J$1;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        boolean Z$0;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PdfPageKt.this.renderPage(null, 0, 0, 0, 0, false, 0, 0, this);
        }
    }

    /* JADX INFO: renamed from: io.legere.pdfiumandroid.suspend.PdfPageKt$renderPage$3, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @c(c = "io.legere.pdfiumandroid.suspend.PdfPageKt", f = "PdfPageKt.kt", l = {399, 218, 235, 249}, m = "renderPage")
    public static final class AnonymousClass3 extends ContinuationImpl {
        int I$0;
        int I$1;
        long J$0;
        long J$1;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        boolean Z$0;
        boolean Z$1;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass3(Continuation<? super AnonymousClass3> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return PdfPageKt.this.renderPage(null, null, null, false, false, 0, 0, this);
        }
    }

    /* JADX INFO: renamed from: io.legere.pdfiumandroid.suspend.PdfPageKt$renderPageBitmap$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {2, 0, 0})
    @c(c = "io.legere.pdfiumandroid.suspend.PdfPageKt$renderPageBitmap$2", f = "PdfPageKt.kt", l = {}, m = "invokeSuspend")
    public static final class C17922 extends SuspendLambda implements Function2 {
        final /* synthetic */ Bitmap $bitmap;
        final /* synthetic */ int $canvasColor;
        final /* synthetic */ int $drawSizeX;
        final /* synthetic */ int $drawSizeY;
        final /* synthetic */ int $pageBackgroundColor;
        final /* synthetic */ boolean $renderAnnot;
        final /* synthetic */ int $startX;
        final /* synthetic */ int $startY;
        final /* synthetic */ boolean $textMask;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C17922(Bitmap bitmap, int i3, int i10, int i11, int i12, boolean z10, boolean z11, int i13, int i14, Continuation<? super C17922> continuation) {
            super(2, continuation);
            this.$bitmap = bitmap;
            this.$startX = i3;
            this.$startY = i10;
            this.$drawSizeX = i11;
            this.$drawSizeY = i12;
            this.$renderAnnot = z10;
            this.$textMask = z11;
            this.$canvasColor = i13;
            this.$pageBackgroundColor = i14;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<m> create(Object obj, Continuation<?> continuation) {
            return PdfPageKt.this.new C17922(this.$bitmap, this.$startX, this.$startY, this.$drawSizeX, this.$drawSizeY, this.$renderAnnot, this.$textMask, this.$canvasColor, this.$pageBackgroundColor, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            f.b(obj);
            PdfPageKt.this.getPage().renderPageBitmap(this.$bitmap, this.$startX, this.$startY, this.$drawSizeX, this.$drawSizeY, this.$renderAnnot, this.$textMask, this.$canvasColor, this.$pageBackgroundColor);
            return m.f33901a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(B b10, Continuation<? super m> continuation) {
            return ((C17922) create(b10, continuation)).invokeSuspend(m.f33901a);
        }
    }

    /* JADX INFO: renamed from: io.legere.pdfiumandroid.suspend.PdfPageKt$renderPageBitmap$4, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {2, 0, 0})
    @c(c = "io.legere.pdfiumandroid.suspend.PdfPageKt$renderPageBitmap$4", f = "PdfPageKt.kt", l = {}, m = "invokeSuspend")
    public static final class AnonymousClass4 extends SuspendLambda implements Function2 {
        final /* synthetic */ Bitmap $bitmap;
        final /* synthetic */ int $canvasColor;
        final /* synthetic */ RectF $clipRect;
        final /* synthetic */ Matrix $matrix;
        final /* synthetic */ int $pageBackgroundColor;
        final /* synthetic */ boolean $renderAnnot;
        final /* synthetic */ boolean $textMask;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass4(Bitmap bitmap, Matrix matrix, RectF rectF, boolean z10, boolean z11, int i3, int i10, Continuation<? super AnonymousClass4> continuation) {
            super(2, continuation);
            this.$bitmap = bitmap;
            this.$matrix = matrix;
            this.$clipRect = rectF;
            this.$renderAnnot = z10;
            this.$textMask = z11;
            this.$canvasColor = i3;
            this.$pageBackgroundColor = i10;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<m> create(Object obj, Continuation<?> continuation) {
            return PdfPageKt.this.new AnonymousClass4(this.$bitmap, this.$matrix, this.$clipRect, this.$renderAnnot, this.$textMask, this.$canvasColor, this.$pageBackgroundColor, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            f.b(obj);
            PdfPageKt.this.getPage().renderPageBitmap(this.$bitmap, this.$matrix, this.$clipRect, this.$renderAnnot, this.$textMask, this.$canvasColor, this.$pageBackgroundColor);
            return m.f33901a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(B b10, Continuation<? super m> continuation) {
            return ((AnonymousClass4) create(b10, continuation)).invokeSuspend(m.f33901a);
        }
    }

    public PdfPageKt(PdfPage page, AbstractC2133w dispatcher) {
        h.g(page, "page");
        h.g(dispatcher, "dispatcher");
        this.page = page;
        this.dispatcher = dispatcher;
    }

    public static /* synthetic */ Object renderPageBitmap$default(PdfPageKt pdfPageKt, Bitmap bitmap, int i3, int i10, int i11, int i12, boolean z10, boolean z11, int i13, int i14, Continuation continuation, int i15, Object obj) {
        if ((i15 & 32) != 0) {
            z10 = false;
        }
        if ((i15 & 64) != 0) {
            z11 = false;
        }
        if ((i15 & 128) != 0) {
            i13 = -8092540;
        }
        if ((i15 & 256) != 0) {
            i14 = -1;
        }
        return pdfPageKt.renderPageBitmap(bitmap, i3, i10, i11, i12, z10, z11, i13, i14, continuation);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.page.close();
    }

    public final PdfPage getPage() {
        return this.page;
    }

    public final Object getPageArtBox(Continuation<? super RectF> continuation) {
        return D.N(this.dispatcher, new AnonymousClass2(null), continuation);
    }

    public final Object getPageBleedBox(Continuation<? super RectF> continuation) {
        return D.N(this.dispatcher, new C17742(null), continuation);
    }

    public final Object getPageBoundingBox(Continuation<? super RectF> continuation) {
        return D.N(this.dispatcher, new C17752(null), continuation);
    }

    public final Object getPageCropBox(Continuation<? super RectF> continuation) {
        return D.N(this.dispatcher, new C17762(null), continuation);
    }

    public final Object getPageHeight(int i3, Continuation<? super Integer> continuation) {
        return D.N(this.dispatcher, new C17772(i3, null), continuation);
    }

    public final Object getPageHeightPoint(Continuation<? super Integer> continuation) {
        return D.N(this.dispatcher, new C17782(null), continuation);
    }

    public final Object getPageLinks(Continuation<? super List<PdfDocument.Link>> continuation) {
        return D.N(this.dispatcher, new C17792(null), continuation);
    }

    public final Object getPageMatrix(Continuation<? super Matrix> continuation) {
        return D.N(this.dispatcher, new C17802(null), continuation);
    }

    public final Object getPageMediaBox(Continuation<? super RectF> continuation) {
        return D.N(this.dispatcher, new C17812(null), continuation);
    }

    public final Object getPageRotation(Continuation<? super Integer> continuation) {
        return D.N(this.dispatcher, new C17822(null), continuation);
    }

    public final Object getPageSize(int i3, Continuation<? super Size> continuation) {
        return D.N(this.dispatcher, new C17832(i3, null), continuation);
    }

    public final Object getPageTrimBox(Continuation<? super RectF> continuation) {
        return D.N(this.dispatcher, new C17842(null), continuation);
    }

    public final Object getPageWidth(int i3, Continuation<? super Integer> continuation) {
        return D.N(this.dispatcher, new C17852(i3, null), continuation);
    }

    public final Object getPageWidthPoint(Continuation<? super Integer> continuation) {
        return D.N(this.dispatcher, new C17862(null), continuation);
    }

    public final Object mapDeviceCoordsToPage(int i3, int i10, int i11, int i12, int i13, int i14, int i15, Continuation<? super PointF> continuation) {
        return D.N(this.dispatcher, new C17872(i3, i10, i11, i12, i13, i14, i15, null), continuation);
    }

    public final Object mapPageCoordsToDevice(int i3, int i10, int i11, int i12, int i13, double d10, double d11, Continuation<? super Point> continuation) {
        return D.N(this.dispatcher, new C17882(i3, i10, i11, i12, i13, d10, d11, null), continuation);
    }

    public final Object mapRectToDevice(int i3, int i10, int i11, int i12, int i13, RectF rectF, Continuation<? super Rect> continuation) {
        return D.N(this.dispatcher, new C17892(i3, i10, i11, i12, i13, rectF, null), continuation);
    }

    public final Object mapRectToPage(int i3, int i10, int i11, int i12, int i13, Rect rect, Continuation<? super RectF> continuation) {
        return D.N(this.dispatcher, new C17902(i3, i10, i11, i12, i13, rect, null), continuation);
    }

    public final Object openTextPage(Continuation<? super PdfTextPageKt> continuation) {
        return D.N(this.dispatcher, new C17912(null), continuation);
    }

    /* JADX WARN: Code duplicated, block: B:54:0x019d  */
    /* JADX WARN: Code duplicated, block: B:55:0x019e  */
    /* JADX WARN: Code duplicated, block: B:59:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:71:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.Object, kotlin.coroutines.intrinsics.CoroutineSingletons] */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v12 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r4v0, types: [int] */
    /* JADX WARN: Type inference failed for: r5v10, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v11, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r5v15 */
    /* JADX WARN: Type inference failed for: r5v16 */
    /* JADX WARN: Type inference failed for: r5v18 */
    /* JADX WARN: Type inference failed for: r5v19 */
    /* JADX WARN: Type inference failed for: r5v9, types: [java.lang.Object] */
    public final Object renderPage(Surface surface, int i3, int i10, int i11, int i12, boolean z10, int i13, int i14, Continuation<? super Boolean> continuation) throws Throwable {
        AnonymousClass1 anonymousClass1;
        int i15;
        int i16;
        int i17;
        int i18;
        boolean z11;
        int i19;
        int i20;
        Ref$BooleanRef ref$BooleanRef;
        PdfPageKt pdfPageKt;
        Surface surface2;
        kotlinx.coroutines.sync.a aVar;
        long[] jArr;
        kotlinx.coroutines.sync.a aVar2;
        int i21;
        int i22;
        int i23;
        int i24;
        boolean z12;
        int i25;
        int i26;
        Ref$BooleanRef ref$BooleanRef2;
        PdfPageKt pdfPageKt2;
        ?? r5;
        long j;
        long j2;
        AbstractC2133w abstractC2133w;
        PdfPageKt$renderPage$2$2 pdfPageKt$renderPage$2$2;
        Ref$BooleanRef ref$BooleanRef3;
        long j3;
        Ref$BooleanRef ref$BooleanRef4;
        ?? r8;
        kotlinx.coroutines.sync.a aVar3;
        d dVar;
        PdfPageKt$renderPage$2$3 pdfPageKt$renderPage$2$3;
        Ref$BooleanRef ref$BooleanRef5;
        kotlinx.coroutines.sync.a aVar4;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i27 = anonymousClass1.label;
            if ((i27 & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label = i27 - Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object obj = anonymousClass1.result;
        ?? r3 = CoroutineSingletons.COROUTINE_SUSPENDED;
        ?? r10 = anonymousClass1.label;
        try {
            try {
                if (r10 != 0) {
                    if (r10 == 1) {
                        int i28 = anonymousClass1.I$5;
                        int i29 = anonymousClass1.I$4;
                        boolean z13 = anonymousClass1.Z$0;
                        int i30 = anonymousClass1.I$3;
                        int i31 = anonymousClass1.I$2;
                        int i32 = anonymousClass1.I$1;
                        int i33 = anonymousClass1.I$0;
                        kotlinx.coroutines.sync.a aVar5 = (kotlinx.coroutines.sync.a) anonymousClass1.L$3;
                        ref$BooleanRef = (Ref$BooleanRef) anonymousClass1.L$2;
                        surface2 = (Surface) anonymousClass1.L$1;
                        PdfPageKt pdfPageKt3 = (PdfPageKt) anonymousClass1.L$0;
                        f.b(obj);
                        i20 = i28;
                        aVar = aVar5;
                        i18 = i30;
                        i17 = i31;
                        pdfPageKt = pdfPageKt3;
                        i16 = i32;
                        z11 = z13;
                        i15 = i33;
                        i19 = i29;
                    } else {
                        if (r10 == 2) {
                            int i34 = anonymousClass1.I$5;
                            int i35 = anonymousClass1.I$4;
                            boolean z14 = anonymousClass1.Z$0;
                            int i36 = anonymousClass1.I$3;
                            int i37 = anonymousClass1.I$2;
                            int i38 = anonymousClass1.I$1;
                            int i39 = anonymousClass1.I$0;
                            jArr = (long[]) anonymousClass1.L$3;
                            kotlinx.coroutines.sync.a aVar6 = (kotlinx.coroutines.sync.a) anonymousClass1.L$2;
                            Ref$BooleanRef ref$BooleanRef6 = (Ref$BooleanRef) anonymousClass1.L$1;
                            pdfPageKt2 = (PdfPageKt) anonymousClass1.L$0;
                            try {
                                f.b(obj);
                                r5 = r3;
                                aVar2 = aVar6;
                                i26 = i34;
                                ref$BooleanRef2 = ref$BooleanRef6;
                                i25 = i35;
                                z12 = z14;
                                i24 = i36;
                                i23 = i37;
                                i22 = i38;
                                i21 = i39;
                                j = jArr[0];
                                j2 = jArr[1];
                                if (j2 != 0 && j2 != -1 && j != 0 && j != -1) {
                                    abstractC2133w = pdfPageKt2.dispatcher;
                                    pdfPageKt$renderPage$2$2 = new PdfPageKt$renderPage$2$2(ref$BooleanRef2, pdfPageKt2, j2, i21, i22, i23, i24, z12, i25, i26, null);
                                    ref$BooleanRef3 = ref$BooleanRef2;
                                    j3 = j2;
                                    anonymousClass1.L$0 = ref$BooleanRef3;
                                    anonymousClass1.L$1 = aVar2;
                                    anonymousClass1.L$2 = null;
                                    anonymousClass1.L$3 = null;
                                    anonymousClass1.J$0 = j;
                                    anonymousClass1.J$1 = j3;
                                    anonymousClass1.label = 3;
                                    if (D.N(abstractC2133w, pdfPageKt$renderPage$2$2, anonymousClass1) == r5) {
                                        return r5;
                                    }
                                    ref$BooleanRef4 = ref$BooleanRef3;
                                    aVar3 = aVar2;
                                    r8 = r5;
                                    e eVar = L.f35054a;
                                    dVar = kotlinx.coroutines.internal.m.f35302a;
                                    pdfPageKt$renderPage$2$3 = new PdfPageKt$renderPage$2$3(j, j3, null);
                                    anonymousClass1.L$0 = ref$BooleanRef4;
                                    anonymousClass1.L$1 = aVar3;
                                    anonymousClass1.label = 4;
                                    if (D.N(dVar, pdfPageKt$renderPage$2$3, anonymousClass1) == r8) {
                                        return r8;
                                    }
                                    ref$BooleanRef5 = ref$BooleanRef4;
                                    aVar4 = aVar3;
                                }
                                Boolean bool = Boolean.FALSE;
                                ((kotlinx.coroutines.sync.d) aVar2).e(null);
                                return bool;
                            } catch (Throwable th) {
                                th = th;
                                r3 = aVar6;
                                ((kotlinx.coroutines.sync.d) r3).e(null);
                                throw th;
                            }
                        }
                        if (r10 == 3) {
                            j3 = anonymousClass1.J$1;
                            j = anonymousClass1.J$0;
                            kotlinx.coroutines.sync.a aVar7 = (kotlinx.coroutines.sync.a) anonymousClass1.L$1;
                            ref$BooleanRef4 = (Ref$BooleanRef) anonymousClass1.L$0;
                            f.b(obj);
                            r8 = r3;
                            aVar3 = aVar7;
                            e eVar2 = L.f35054a;
                            dVar = kotlinx.coroutines.internal.m.f35302a;
                            pdfPageKt$renderPage$2$3 = new PdfPageKt$renderPage$2$3(j, j3, null);
                            anonymousClass1.L$0 = ref$BooleanRef4;
                            anonymousClass1.L$1 = aVar3;
                            anonymousClass1.label = 4;
                            if (D.N(dVar, pdfPageKt$renderPage$2$3, anonymousClass1) == r8) {
                                return r8;
                            }
                            ref$BooleanRef5 = ref$BooleanRef4;
                            aVar4 = aVar3;
                        } else {
                            if (r10 != 4) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            kotlinx.coroutines.sync.a aVar8 = (kotlinx.coroutines.sync.a) anonymousClass1.L$1;
                            ref$BooleanRef5 = (Ref$BooleanRef) anonymousClass1.L$0;
                            f.b(obj);
                            aVar4 = aVar8;
                        }
                    }
                    ((kotlinx.coroutines.sync.d) aVar4).e(null);
                    return Boolean.valueOf(ref$BooleanRef5.element);
                }
                f.b(obj);
                Ref$BooleanRef ref$BooleanRef7 = new Ref$BooleanRef();
                kotlinx.coroutines.sync.a surfaceMutex = PdfiumCore.INSTANCE.getSurfaceMutex();
                anonymousClass1.L$0 = this;
                anonymousClass1.L$1 = surface;
                anonymousClass1.L$2 = ref$BooleanRef7;
                anonymousClass1.L$3 = surfaceMutex;
                i15 = i3;
                anonymousClass1.I$0 = i15;
                i16 = i10;
                anonymousClass1.I$1 = i16;
                i17 = i11;
                anonymousClass1.I$2 = i17;
                i18 = i12;
                anonymousClass1.I$3 = i18;
                z11 = z10;
                anonymousClass1.Z$0 = z11;
                i19 = i13;
                anonymousClass1.I$4 = i19;
                i20 = i14;
                anonymousClass1.I$5 = i20;
                anonymousClass1.label = 1;
                kotlinx.coroutines.sync.d dVar2 = (kotlinx.coroutines.sync.d) surfaceMutex;
                if (dVar2.c(anonymousClass1) == r3) {
                    return r3;
                }
                ref$BooleanRef = ref$BooleanRef7;
                pdfPageKt = this;
                surface2 = surface;
                aVar = dVar2;
                long[] jArr2 = new long[2];
                e eVar3 = L.f35054a;
                d dVar3 = kotlinx.coroutines.internal.m.f35302a;
                PdfPageKt$renderPage$2$1 pdfPageKt$renderPage$2$1 = new PdfPageKt$renderPage$2$1(surface2, new int[2], jArr2, null);
                anonymousClass1.L$0 = pdfPageKt;
                anonymousClass1.L$1 = ref$BooleanRef;
                anonymousClass1.L$2 = aVar;
                anonymousClass1.L$3 = jArr2;
                anonymousClass1.I$0 = i15;
                anonymousClass1.I$1 = i16;
                anonymousClass1.I$2 = i17;
                anonymousClass1.I$3 = i18;
                anonymousClass1.Z$0 = z11;
                anonymousClass1.I$4 = i19;
                anonymousClass1.I$5 = i20;
                anonymousClass1.label = 2;
                Object objN = D.N(dVar3, pdfPageKt$renderPage$2$1, anonymousClass1);
                ?? r11 = r3;
                if (objN == r11) {
                    return r11;
                }
                jArr = jArr2;
                aVar2 = aVar;
                i21 = i15;
                i22 = i16;
                i23 = i17;
                i24 = i18;
                z12 = z11;
                i25 = i19;
                i26 = i20;
                ref$BooleanRef2 = ref$BooleanRef;
                pdfPageKt2 = pdfPageKt;
                r5 = r11;
                j = jArr[0];
                j2 = jArr[1];
                if (j2 != 0) {
                    abstractC2133w = pdfPageKt2.dispatcher;
                    pdfPageKt$renderPage$2$2 = new PdfPageKt$renderPage$2$2(ref$BooleanRef2, pdfPageKt2, j2, i21, i22, i23, i24, z12, i25, i26, null);
                    ref$BooleanRef3 = ref$BooleanRef2;
                    j3 = j2;
                    anonymousClass1.L$0 = ref$BooleanRef3;
                    anonymousClass1.L$1 = aVar2;
                    anonymousClass1.L$2 = null;
                    anonymousClass1.L$3 = null;
                    anonymousClass1.J$0 = j;
                    anonymousClass1.J$1 = j3;
                    anonymousClass1.label = 3;
                    if (D.N(abstractC2133w, pdfPageKt$renderPage$2$2, anonymousClass1) == r5) {
                        return r5;
                    }
                    ref$BooleanRef4 = ref$BooleanRef3;
                    aVar3 = aVar2;
                    r8 = r5;
                    e eVar4 = L.f35054a;
                    dVar = kotlinx.coroutines.internal.m.f35302a;
                    pdfPageKt$renderPage$2$3 = new PdfPageKt$renderPage$2$3(j, j3, null);
                    anonymousClass1.L$0 = ref$BooleanRef4;
                    anonymousClass1.L$1 = aVar3;
                    anonymousClass1.label = 4;
                    if (D.N(dVar, pdfPageKt$renderPage$2$3, anonymousClass1) == r8) {
                        return r8;
                    }
                    ref$BooleanRef5 = ref$BooleanRef4;
                    aVar4 = aVar3;
                    ((kotlinx.coroutines.sync.d) aVar4).e(null);
                    return Boolean.valueOf(ref$BooleanRef5.element);
                }
                Boolean bool2 = Boolean.FALSE;
                ((kotlinx.coroutines.sync.d) aVar2).e(null);
                return bool2;
            } catch (Throwable th2) {
                th = th2;
                r3 = r10;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public final Object renderPageBitmap(Bitmap bitmap, int i3, int i10, int i11, int i12, boolean z10, boolean z11, int i13, int i14, Continuation<? super m> continuation) throws Throwable {
        Object objN = D.N(this.dispatcher, new C17922(bitmap, i3, i10, i11, i12, z10, z11, i13, i14, null), continuation);
        return objN == CoroutineSingletons.COROUTINE_SUSPENDED ? objN : m.f33901a;
    }

    public final boolean safeClose() {
        try {
            this.page.close();
            return true;
        } catch (IllegalStateException e10) {
            Logger.INSTANCE.e("PdfPageKt", e10, "PdfPageKt.safeClose");
            return false;
        }
    }

    public static /* synthetic */ Object renderPage$default(PdfPageKt pdfPageKt, Surface surface, Matrix matrix, RectF rectF, boolean z10, boolean z11, int i3, int i10, Continuation continuation, int i11, Object obj) {
        if ((i11 & 8) != 0) {
            z10 = false;
        }
        if ((i11 & 16) != 0) {
            z11 = false;
        }
        if ((i11 & 32) != 0) {
            i3 = -8092540;
        }
        if ((i11 & 64) != 0) {
            i10 = -1;
        }
        return pdfPageKt.renderPage(surface, matrix, rectF, z10, z11, i3, i10, continuation);
    }

    public static /* synthetic */ Object renderPageBitmap$default(PdfPageKt pdfPageKt, Bitmap bitmap, Matrix matrix, RectF rectF, boolean z10, boolean z11, int i3, int i10, Continuation continuation, int i11, Object obj) {
        if ((i11 & 8) != 0) {
            z10 = false;
        }
        if ((i11 & 16) != 0) {
            z11 = false;
        }
        if ((i11 & 32) != 0) {
            i3 = -8092540;
        }
        if ((i11 & 64) != 0) {
            i10 = -1;
        }
        return pdfPageKt.renderPageBitmap(bitmap, matrix, rectF, z10, z11, i3, i10, continuation);
    }

    public final Object renderPageBitmap(Bitmap bitmap, Matrix matrix, RectF rectF, boolean z10, boolean z11, int i3, int i10, Continuation<? super m> continuation) throws Throwable {
        Object objN = D.N(this.dispatcher, new AnonymousClass4(bitmap, matrix, rectF, z10, z11, i3, i10, null), continuation);
        return objN == CoroutineSingletons.COROUTINE_SUSPENDED ? objN : m.f33901a;
    }

    /* JADX WARN: Code duplicated, block: B:52:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:53:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:57:0x01ea  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    public final Object renderPage(Surface surface, Matrix matrix, RectF rectF, boolean z10, boolean z11, int i3, int i10, Continuation<? super Boolean> continuation) throws Throwable {
        AnonymousClass3 anonymousClass3;
        Matrix matrix2;
        RectF rectF2;
        boolean z12;
        boolean z13;
        int i11;
        Ref$BooleanRef ref$BooleanRef;
        int i12;
        Surface surface2;
        PdfPageKt pdfPageKt;
        kotlinx.coroutines.sync.a aVar;
        int i13;
        kotlinx.coroutines.sync.a aVar2;
        Matrix matrix3;
        RectF rectF3;
        boolean z14;
        int i14;
        Surface surface3;
        PdfPageKt pdfPageKt2;
        int[] iArr;
        long[] jArr;
        Ref$BooleanRef ref$BooleanRef2;
        boolean z15;
        long j;
        long j2;
        int i15;
        int i16;
        AbstractC2133w abstractC2133w;
        PdfPageKt$renderPage$4$2 pdfPageKt$renderPage$4$2;
        long j3;
        Ref$BooleanRef ref$BooleanRef3;
        kotlinx.coroutines.sync.a aVar3;
        Ref$BooleanRef ref$BooleanRef4;
        kotlinx.coroutines.sync.a aVar4;
        Object obj = "nativeWindow: ";
        if (continuation instanceof AnonymousClass3) {
            anonymousClass3 = (AnonymousClass3) continuation;
            int i17 = anonymousClass3.label;
            if ((i17 & Integer.MIN_VALUE) != 0) {
                anonymousClass3.label = i17 - Integer.MIN_VALUE;
            } else {
                anonymousClass3 = new AnonymousClass3(continuation);
            }
        } else {
            anonymousClass3 = new AnonymousClass3(continuation);
        }
        Object objN = anonymousClass3.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i18 = anonymousClass3.label;
        try {
            try {
                if (i18 == 0) {
                    f.b(objN);
                    Ref$BooleanRef ref$BooleanRef5 = new Ref$BooleanRef();
                    kotlinx.coroutines.sync.a surfaceMutex = PdfiumCore.INSTANCE.getSurfaceMutex();
                    anonymousClass3.L$0 = this;
                    anonymousClass3.L$1 = surface;
                    matrix2 = matrix;
                    anonymousClass3.L$2 = matrix2;
                    rectF2 = rectF;
                    anonymousClass3.L$3 = rectF2;
                    anonymousClass3.L$4 = ref$BooleanRef5;
                    anonymousClass3.L$5 = surfaceMutex;
                    z12 = z10;
                    anonymousClass3.Z$0 = z12;
                    z13 = z11;
                    anonymousClass3.Z$1 = z13;
                    i11 = i3;
                    anonymousClass3.I$0 = i11;
                    anonymousClass3.I$1 = i10;
                    anonymousClass3.label = 1;
                    kotlinx.coroutines.sync.d dVar = (kotlinx.coroutines.sync.d) surfaceMutex;
                    if (dVar.c(anonymousClass3) != coroutineSingletons) {
                        ref$BooleanRef = ref$BooleanRef5;
                        i12 = i10;
                        surface2 = surface;
                        pdfPageKt = this;
                        aVar = dVar;
                    }
                    return coroutineSingletons;
                }
                if (i18 != 1) {
                    if (i18 == 2) {
                        int i19 = anonymousClass3.I$1;
                        int i20 = anonymousClass3.I$0;
                        z13 = anonymousClass3.Z$1;
                        boolean z16 = anonymousClass3.Z$0;
                        jArr = (long[]) anonymousClass3.L$7;
                        iArr = (int[]) anonymousClass3.L$6;
                        kotlinx.coroutines.sync.a aVar5 = (kotlinx.coroutines.sync.a) anonymousClass3.L$5;
                        ref$BooleanRef = (Ref$BooleanRef) anonymousClass3.L$4;
                        RectF rectF4 = (RectF) anonymousClass3.L$3;
                        Matrix matrix4 = (Matrix) anonymousClass3.L$2;
                        surface3 = (Surface) anonymousClass3.L$1;
                        pdfPageKt2 = (PdfPageKt) anonymousClass3.L$0;
                        try {
                            f.b(objN);
                            i13 = i19;
                            rectF3 = rectF4;
                            i14 = i20;
                            matrix3 = matrix4;
                            z14 = z16;
                            aVar2 = aVar5;
                            ref$BooleanRef2 = ref$BooleanRef;
                            z15 = z13;
                            j = jArr[0];
                            j2 = jArr[1];
                            i15 = iArr[0];
                            i16 = iArr[1];
                            Logger.INSTANCE.d("PdfPageKt", "nativeWindow: " + j);
                            if (j2 != 0 && j2 != -1 && j != 0 && j != -1) {
                                abstractC2133w = pdfPageKt2.dispatcher;
                                pdfPageKt$renderPage$4$2 = new PdfPageKt$renderPage$4$2(ref$BooleanRef2, pdfPageKt2, j2, i15, i16, matrix3, rectF3, z14, z15, i14, i13, null);
                                j3 = j2;
                                anonymousClass3.L$0 = surface3;
                                anonymousClass3.L$1 = ref$BooleanRef2;
                                anonymousClass3.L$2 = aVar2;
                                anonymousClass3.L$3 = null;
                                anonymousClass3.L$4 = null;
                                anonymousClass3.L$5 = null;
                                anonymousClass3.L$6 = null;
                                anonymousClass3.L$7 = null;
                                anonymousClass3.J$0 = j;
                                anonymousClass3.J$1 = j3;
                                anonymousClass3.label = 3;
                                if (D.N(abstractC2133w, pdfPageKt$renderPage$4$2, anonymousClass3) == coroutineSingletons) {
                                    ref$BooleanRef3 = ref$BooleanRef2;
                                    aVar3 = aVar2;
                                    e eVar = L.f35054a;
                                    d dVar2 = kotlinx.coroutines.internal.m.f35302a;
                                    PdfPageKt$renderPage$4$3 pdfPageKt$renderPage$4$3 = new PdfPageKt$renderPage$4$3(surface3, j, j3, null);
                                    anonymousClass3.L$0 = ref$BooleanRef3;
                                    anonymousClass3.L$1 = aVar3;
                                    anonymousClass3.L$2 = null;
                                    anonymousClass3.label = 4;
                                    objN = D.N(dVar2, pdfPageKt$renderPage$4$3, anonymousClass3);
                                    if (objN != coroutineSingletons) {
                                        ref$BooleanRef4 = ref$BooleanRef3;
                                        aVar4 = aVar3;
                                    }
                                }
                                return coroutineSingletons;
                            }
                            Boolean bool = Boolean.FALSE;
                            ((kotlinx.coroutines.sync.d) aVar2).e(null);
                            return bool;
                        } catch (Throwable th) {
                            th = th;
                            obj = aVar5;
                            ((kotlinx.coroutines.sync.d) obj).e(null);
                            throw th;
                        }
                    }
                    if (i18 == 3) {
                        j3 = anonymousClass3.J$1;
                        j = anonymousClass3.J$0;
                        kotlinx.coroutines.sync.a aVar6 = (kotlinx.coroutines.sync.a) anonymousClass3.L$2;
                        ref$BooleanRef3 = (Ref$BooleanRef) anonymousClass3.L$1;
                        surface3 = (Surface) anonymousClass3.L$0;
                        f.b(objN);
                        aVar3 = aVar6;
                        e eVar2 = L.f35054a;
                        d dVar3 = kotlinx.coroutines.internal.m.f35302a;
                        PdfPageKt$renderPage$4$3 pdfPageKt$renderPage$4$4 = new PdfPageKt$renderPage$4$3(surface3, j, j3, null);
                        anonymousClass3.L$0 = ref$BooleanRef3;
                        anonymousClass3.L$1 = aVar3;
                        anonymousClass3.L$2 = null;
                        anonymousClass3.label = 4;
                        objN = D.N(dVar3, pdfPageKt$renderPage$4$4, anonymousClass3);
                        if (objN != coroutineSingletons) {
                            ref$BooleanRef4 = ref$BooleanRef3;
                            aVar4 = aVar3;
                        }
                        return coroutineSingletons;
                    }
                    if (i18 != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    kotlinx.coroutines.sync.a aVar7 = (kotlinx.coroutines.sync.a) anonymousClass3.L$1;
                    ref$BooleanRef4 = (Ref$BooleanRef) anonymousClass3.L$0;
                    f.b(objN);
                    aVar4 = aVar7;
                    ((kotlinx.coroutines.sync.d) aVar4).e(null);
                    return Boolean.valueOf(ref$BooleanRef4.element);
                }
                i12 = anonymousClass3.I$1;
                int i21 = anonymousClass3.I$0;
                boolean z17 = anonymousClass3.Z$1;
                boolean z18 = anonymousClass3.Z$0;
                kotlinx.coroutines.sync.a aVar8 = (kotlinx.coroutines.sync.a) anonymousClass3.L$5;
                Ref$BooleanRef ref$BooleanRef6 = (Ref$BooleanRef) anonymousClass3.L$4;
                RectF rectF5 = (RectF) anonymousClass3.L$3;
                Matrix matrix5 = (Matrix) anonymousClass3.L$2;
                surface2 = (Surface) anonymousClass3.L$1;
                pdfPageKt = (PdfPageKt) anonymousClass3.L$0;
                f.b(objN);
                i11 = i21;
                aVar = aVar8;
                rectF2 = rectF5;
                z13 = z17;
                ref$BooleanRef = ref$BooleanRef6;
                z12 = z18;
                matrix2 = matrix5;
                int[] iArr2 = new int[2];
                long[] jArr2 = new long[2];
                e eVar3 = L.f35054a;
                d dVar4 = kotlinx.coroutines.internal.m.f35302a;
                PdfPageKt$renderPage$4$1 pdfPageKt$renderPage$4$1 = new PdfPageKt$renderPage$4$1(surface2, iArr2, jArr2, null);
                anonymousClass3.L$0 = pdfPageKt;
                anonymousClass3.L$1 = surface2;
                anonymousClass3.L$2 = matrix2;
                anonymousClass3.L$3 = rectF2;
                anonymousClass3.L$4 = ref$BooleanRef;
                anonymousClass3.L$5 = aVar;
                anonymousClass3.L$6 = iArr2;
                anonymousClass3.L$7 = jArr2;
                anonymousClass3.Z$0 = z12;
                anonymousClass3.Z$1 = z13;
                anonymousClass3.I$0 = i11;
                anonymousClass3.I$1 = i12;
                anonymousClass3.label = 2;
                coroutineSingletons = coroutineSingletons;
                if (D.N(dVar4, pdfPageKt$renderPage$4$1, anonymousClass3) != coroutineSingletons) {
                    i13 = i12;
                    aVar2 = aVar;
                    matrix3 = matrix2;
                    rectF3 = rectF2;
                    z14 = z12;
                    i14 = i11;
                    surface3 = surface2;
                    pdfPageKt2 = pdfPageKt;
                    iArr = iArr2;
                    jArr = jArr2;
                    ref$BooleanRef2 = ref$BooleanRef;
                    z15 = z13;
                    j = jArr[0];
                    j2 = jArr[1];
                    i15 = iArr[0];
                    i16 = iArr[1];
                    Logger.INSTANCE.d("PdfPageKt", "nativeWindow: " + j);
                    if (j2 != 0) {
                        abstractC2133w = pdfPageKt2.dispatcher;
                        pdfPageKt$renderPage$4$2 = new PdfPageKt$renderPage$4$2(ref$BooleanRef2, pdfPageKt2, j2, i15, i16, matrix3, rectF3, z14, z15, i14, i13, null);
                        j3 = j2;
                        anonymousClass3.L$0 = surface3;
                        anonymousClass3.L$1 = ref$BooleanRef2;
                        anonymousClass3.L$2 = aVar2;
                        anonymousClass3.L$3 = null;
                        anonymousClass3.L$4 = null;
                        anonymousClass3.L$5 = null;
                        anonymousClass3.L$6 = null;
                        anonymousClass3.L$7 = null;
                        anonymousClass3.J$0 = j;
                        anonymousClass3.J$1 = j3;
                        anonymousClass3.label = 3;
                        if (D.N(abstractC2133w, pdfPageKt$renderPage$4$2, anonymousClass3) == coroutineSingletons) {
                            ref$BooleanRef3 = ref$BooleanRef2;
                            aVar3 = aVar2;
                            e eVar4 = L.f35054a;
                            d dVar5 = kotlinx.coroutines.internal.m.f35302a;
                            PdfPageKt$renderPage$4$3 pdfPageKt$renderPage$4$5 = new PdfPageKt$renderPage$4$3(surface3, j, j3, null);
                            anonymousClass3.L$0 = ref$BooleanRef3;
                            anonymousClass3.L$1 = aVar3;
                            anonymousClass3.L$2 = null;
                            anonymousClass3.label = 4;
                            objN = D.N(dVar5, pdfPageKt$renderPage$4$5, anonymousClass3);
                            if (objN != coroutineSingletons) {
                                ref$BooleanRef4 = ref$BooleanRef3;
                                aVar4 = aVar3;
                                ((kotlinx.coroutines.sync.d) aVar4).e(null);
                                return Boolean.valueOf(ref$BooleanRef4.element);
                            }
                        }
                    }
                    Boolean bool2 = Boolean.FALSE;
                    ((kotlinx.coroutines.sync.d) aVar2).e(null);
                    return bool2;
                }
                return coroutineSingletons;
            } catch (Throwable th2) {
                th = th2;
                obj = aVar;
                ((kotlinx.coroutines.sync.d) obj).e(null);
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }
}
