package io.legere.pdfiumandroid.suspend;

import Wb.c;
import io.legere.pdfiumandroid.FindResult;
import java.io.Closeable;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.f;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.h;
import kotlin.m;
import kotlinx.coroutines.AbstractC2133w;
import kotlinx.coroutines.B;
import kotlinx.coroutines.D;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bH\u0086@¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\bH\u0086@¢\u0006\u0004\b\u000b\u0010\nJ\u0010\u0010\r\u001a\u00020\fH\u0086@¢\u0006\u0004\b\r\u0010\nJ\u0010\u0010\u000e\u001a\u00020\fH\u0086@¢\u0006\u0004\b\u000e\u0010\nJ\u0010\u0010\u0010\u001a\u00020\u000fH\u0086@¢\u0006\u0004\b\u0010\u0010\nJ\u000f\u0010\u0011\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0013R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0014¨\u0006\u0015"}, d2 = {"Lio/legere/pdfiumandroid/suspend/FindResultKt;", "Ljava/io/Closeable;", "Lio/legere/pdfiumandroid/FindResult;", "findResult", "Lkotlinx/coroutines/w;", "dispatcher", "<init>", "(Lio/legere/pdfiumandroid/FindResult;Lkotlinx/coroutines/w;)V", "", "findNext", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "findPrev", "", "getSchResultIndex", "getSchCount", "Lkotlin/m;", "closeFind", "close", "()V", "Lio/legere/pdfiumandroid/FindResult;", "Lkotlinx/coroutines/w;", "pdfiumandroid_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class FindResultKt implements Closeable {
    private final AbstractC2133w dispatcher;
    private final FindResult findResult;

    /* JADX INFO: renamed from: io.legere.pdfiumandroid.suspend.FindResultKt$closeFind$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {2, 0, 0})
    @c(c = "io.legere.pdfiumandroid.suspend.FindResultKt$closeFind$2", f = "FindResultKt.kt", l = {}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends SuspendLambda implements Function2 {
        int label;

        public AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<m> create(Object obj, Continuation<?> continuation) {
            return FindResultKt.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            f.b(obj);
            FindResultKt.this.findResult.closeFind();
            return m.f33901a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(B b10, Continuation<? super m> continuation) {
            return ((AnonymousClass2) create(b10, continuation)).invokeSuspend(m.f33901a);
        }
    }

    /* JADX INFO: renamed from: io.legere.pdfiumandroid.suspend.FindResultKt$findNext$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "", "<anonymous>", "(Lkotlinx/coroutines/B;)Z"}, k = 3, mv = {2, 0, 0})
    @c(c = "io.legere.pdfiumandroid.suspend.FindResultKt$findNext$2", f = "FindResultKt.kt", l = {}, m = "invokeSuspend")
    public static final class C17612 extends SuspendLambda implements Function2 {
        int label;

        public C17612(Continuation<? super C17612> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<m> create(Object obj, Continuation<?> continuation) {
            return FindResultKt.this.new C17612(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            f.b(obj);
            return Boolean.valueOf(FindResultKt.this.findResult.findNext());
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(B b10, Continuation<? super Boolean> continuation) {
            return ((C17612) create(b10, continuation)).invokeSuspend(m.f33901a);
        }
    }

    /* JADX INFO: renamed from: io.legere.pdfiumandroid.suspend.FindResultKt$findPrev$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "", "<anonymous>", "(Lkotlinx/coroutines/B;)Z"}, k = 3, mv = {2, 0, 0})
    @c(c = "io.legere.pdfiumandroid.suspend.FindResultKt$findPrev$2", f = "FindResultKt.kt", l = {}, m = "invokeSuspend")
    public static final class C17622 extends SuspendLambda implements Function2 {
        int label;

        public C17622(Continuation<? super C17622> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<m> create(Object obj, Continuation<?> continuation) {
            return FindResultKt.this.new C17622(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            f.b(obj);
            return Boolean.valueOf(FindResultKt.this.findResult.findPrev());
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(B b10, Continuation<? super Boolean> continuation) {
            return ((C17622) create(b10, continuation)).invokeSuspend(m.f33901a);
        }
    }

    /* JADX INFO: renamed from: io.legere.pdfiumandroid.suspend.FindResultKt$getSchCount$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "", "<anonymous>", "(Lkotlinx/coroutines/B;)I"}, k = 3, mv = {2, 0, 0})
    @c(c = "io.legere.pdfiumandroid.suspend.FindResultKt$getSchCount$2", f = "FindResultKt.kt", l = {}, m = "invokeSuspend")
    public static final class C17632 extends SuspendLambda implements Function2 {
        int label;

        public C17632(Continuation<? super C17632> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<m> create(Object obj, Continuation<?> continuation) {
            return FindResultKt.this.new C17632(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            f.b(obj);
            return new Integer(FindResultKt.this.findResult.getSchCount());
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(B b10, Continuation<? super Integer> continuation) {
            return ((C17632) create(b10, continuation)).invokeSuspend(m.f33901a);
        }
    }

    /* JADX INFO: renamed from: io.legere.pdfiumandroid.suspend.FindResultKt$getSchResultIndex$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "", "<anonymous>", "(Lkotlinx/coroutines/B;)I"}, k = 3, mv = {2, 0, 0})
    @c(c = "io.legere.pdfiumandroid.suspend.FindResultKt$getSchResultIndex$2", f = "FindResultKt.kt", l = {}, m = "invokeSuspend")
    public static final class C17642 extends SuspendLambda implements Function2 {
        int label;

        public C17642(Continuation<? super C17642> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<m> create(Object obj, Continuation<?> continuation) {
            return FindResultKt.this.new C17642(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            f.b(obj);
            return new Integer(FindResultKt.this.findResult.getSchResultIndex());
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(B b10, Continuation<? super Integer> continuation) {
            return ((C17642) create(b10, continuation)).invokeSuspend(m.f33901a);
        }
    }

    public FindResultKt(FindResult findResult, AbstractC2133w dispatcher) {
        h.g(findResult, "findResult");
        h.g(dispatcher, "dispatcher");
        this.findResult = findResult;
        this.dispatcher = dispatcher;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.findResult.closeFind();
    }

    public final Object closeFind(Continuation<? super m> continuation) throws Throwable {
        Object objN = D.N(this.dispatcher, new AnonymousClass2(null), continuation);
        return objN == CoroutineSingletons.COROUTINE_SUSPENDED ? objN : m.f33901a;
    }

    public final Object findNext(Continuation<? super Boolean> continuation) {
        return D.N(this.dispatcher, new C17612(null), continuation);
    }

    public final Object findPrev(Continuation<? super Boolean> continuation) {
        return D.N(this.dispatcher, new C17622(null), continuation);
    }

    public final Object getSchCount(Continuation<? super Integer> continuation) {
        return D.N(this.dispatcher, new C17632(null), continuation);
    }

    public final Object getSchResultIndex(Continuation<? super Integer> continuation) {
        return D.N(this.dispatcher, new C17642(null), continuation);
    }
}
