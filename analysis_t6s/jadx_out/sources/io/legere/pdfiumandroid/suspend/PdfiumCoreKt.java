package io.legere.pdfiumandroid.suspend;

import Wb.c;
import android.os.ParcelFileDescriptor;
import io.legere.pdfiumandroid.PdfiumCore;
import io.legere.pdfiumandroid.PdfiumSource;
import io.legere.pdfiumandroid.util.Config;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.f;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.h;
import kotlin.m;
import kotlinx.coroutines.AbstractC2133w;
import kotlinx.coroutines.B;
import kotlinx.coroutines.D;
import p080g.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@a
@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0018\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0086@¢\u0006\u0004\b\u000b\u0010\fJ\"\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0086@¢\u0006\u0004\b\u000b\u0010\u000fJ\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0086@¢\u0006\u0004\b\u000b\u0010\u0012J$\u0010\u000b\u001a\u00020\n2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0086@¢\u0006\u0004\b\u000b\u0010\u0013J\u0018\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u0014H\u0086@¢\u0006\u0004\b\u000b\u0010\u0015J\"\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u00142\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0086@¢\u0006\u0004\b\u000b\u0010\u0016R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0017R\u0014\u0010\u0019\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lio/legere/pdfiumandroid/suspend/PdfiumCoreKt;", "", "Lkotlinx/coroutines/w;", "dispatcher", "Lio/legere/pdfiumandroid/util/Config;", "config", "<init>", "(Lkotlinx/coroutines/w;Lio/legere/pdfiumandroid/util/Config;)V", "Landroid/os/ParcelFileDescriptor;", "fd", "Lio/legere/pdfiumandroid/suspend/PdfDocumentKt;", "newDocument", "(Landroid/os/ParcelFileDescriptor;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "password", "(Landroid/os/ParcelFileDescriptor;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "data", "([BLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "([BLjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lio/legere/pdfiumandroid/PdfiumSource;", "(Lio/legere/pdfiumandroid/PdfiumSource;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "(Lio/legere/pdfiumandroid/PdfiumSource;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlinx/coroutines/w;", "Lio/legere/pdfiumandroid/PdfiumCore;", "coreInternal", "Lio/legere/pdfiumandroid/PdfiumCore;", "pdfiumandroid_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class PdfiumCoreKt {
    private final PdfiumCore coreInternal;
    private final AbstractC2133w dispatcher;

    /* JADX INFO: renamed from: io.legere.pdfiumandroid.suspend.PdfiumCoreKt$newDocument$10, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lio/legere/pdfiumandroid/suspend/PdfDocumentKt;", "<anonymous>", "(Lkotlinx/coroutines/B;)Lio/legere/pdfiumandroid/suspend/PdfDocumentKt;"}, k = 3, mv = {2, 0, 0})
    @c(c = "io.legere.pdfiumandroid.suspend.PdfiumCoreKt$newDocument$10", f = "PdfiumCoreKt.kt", l = {}, m = "invokeSuspend")
    public static final class AnonymousClass10 extends SuspendLambda implements Function2 {
        final /* synthetic */ PdfiumSource $data;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass10(PdfiumSource pdfiumSource, Continuation<? super AnonymousClass10> continuation) {
            super(2, continuation);
            this.$data = pdfiumSource;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<m> create(Object obj, Continuation<?> continuation) {
            return PdfiumCoreKt.this.new AnonymousClass10(this.$data, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            f.b(obj);
            return new PdfDocumentKt(PdfiumCoreKt.this.coreInternal.newDocument(this.$data), PdfiumCoreKt.this.dispatcher);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(B b10, Continuation<? super PdfDocumentKt> continuation) {
            return ((AnonymousClass10) create(b10, continuation)).invokeSuspend(m.f33901a);
        }
    }

    /* JADX INFO: renamed from: io.legere.pdfiumandroid.suspend.PdfiumCoreKt$newDocument$12, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lio/legere/pdfiumandroid/suspend/PdfDocumentKt;", "<anonymous>", "(Lkotlinx/coroutines/B;)Lio/legere/pdfiumandroid/suspend/PdfDocumentKt;"}, k = 3, mv = {2, 0, 0})
    @c(c = "io.legere.pdfiumandroid.suspend.PdfiumCoreKt$newDocument$12", f = "PdfiumCoreKt.kt", l = {}, m = "invokeSuspend")
    public static final class AnonymousClass12 extends SuspendLambda implements Function2 {
        final /* synthetic */ PdfiumSource $data;
        final /* synthetic */ String $password;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass12(PdfiumSource pdfiumSource, String str, Continuation<? super AnonymousClass12> continuation) {
            super(2, continuation);
            this.$data = pdfiumSource;
            this.$password = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<m> create(Object obj, Continuation<?> continuation) {
            return PdfiumCoreKt.this.new AnonymousClass12(this.$data, this.$password, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            f.b(obj);
            return new PdfDocumentKt(PdfiumCoreKt.this.coreInternal.newDocument(this.$data, this.$password), PdfiumCoreKt.this.dispatcher);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(B b10, Continuation<? super PdfDocumentKt> continuation) {
            return ((AnonymousClass12) create(b10, continuation)).invokeSuspend(m.f33901a);
        }
    }

    /* JADX INFO: renamed from: io.legere.pdfiumandroid.suspend.PdfiumCoreKt$newDocument$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lio/legere/pdfiumandroid/suspend/PdfDocumentKt;", "<anonymous>", "(Lkotlinx/coroutines/B;)Lio/legere/pdfiumandroid/suspend/PdfDocumentKt;"}, k = 3, mv = {2, 0, 0})
    @c(c = "io.legere.pdfiumandroid.suspend.PdfiumCoreKt$newDocument$2", f = "PdfiumCoreKt.kt", l = {}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ ParcelFileDescriptor $fd;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(ParcelFileDescriptor parcelFileDescriptor, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$fd = parcelFileDescriptor;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<m> create(Object obj, Continuation<?> continuation) {
            return PdfiumCoreKt.this.new AnonymousClass2(this.$fd, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            f.b(obj);
            return new PdfDocumentKt(PdfiumCoreKt.this.coreInternal.newDocument(this.$fd), PdfiumCoreKt.this.dispatcher);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(B b10, Continuation<? super PdfDocumentKt> continuation) {
            return ((AnonymousClass2) create(b10, continuation)).invokeSuspend(m.f33901a);
        }
    }

    /* JADX INFO: renamed from: io.legere.pdfiumandroid.suspend.PdfiumCoreKt$newDocument$4, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lio/legere/pdfiumandroid/suspend/PdfDocumentKt;", "<anonymous>", "(Lkotlinx/coroutines/B;)Lio/legere/pdfiumandroid/suspend/PdfDocumentKt;"}, k = 3, mv = {2, 0, 0})
    @c(c = "io.legere.pdfiumandroid.suspend.PdfiumCoreKt$newDocument$4", f = "PdfiumCoreKt.kt", l = {}, m = "invokeSuspend")
    public static final class AnonymousClass4 extends SuspendLambda implements Function2 {
        final /* synthetic */ ParcelFileDescriptor $fd;
        final /* synthetic */ String $password;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass4(ParcelFileDescriptor parcelFileDescriptor, String str, Continuation<? super AnonymousClass4> continuation) {
            super(2, continuation);
            this.$fd = parcelFileDescriptor;
            this.$password = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<m> create(Object obj, Continuation<?> continuation) {
            return PdfiumCoreKt.this.new AnonymousClass4(this.$fd, this.$password, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            f.b(obj);
            return new PdfDocumentKt(PdfiumCoreKt.this.coreInternal.newDocument(this.$fd, this.$password), PdfiumCoreKt.this.dispatcher);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(B b10, Continuation<? super PdfDocumentKt> continuation) {
            return ((AnonymousClass4) create(b10, continuation)).invokeSuspend(m.f33901a);
        }
    }

    /* JADX INFO: renamed from: io.legere.pdfiumandroid.suspend.PdfiumCoreKt$newDocument$6, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lio/legere/pdfiumandroid/suspend/PdfDocumentKt;", "<anonymous>", "(Lkotlinx/coroutines/B;)Lio/legere/pdfiumandroid/suspend/PdfDocumentKt;"}, k = 3, mv = {2, 0, 0})
    @c(c = "io.legere.pdfiumandroid.suspend.PdfiumCoreKt$newDocument$6", f = "PdfiumCoreKt.kt", l = {}, m = "invokeSuspend")
    public static final class AnonymousClass6 extends SuspendLambda implements Function2 {
        final /* synthetic */ byte[] $data;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass6(byte[] bArr, Continuation<? super AnonymousClass6> continuation) {
            super(2, continuation);
            this.$data = bArr;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<m> create(Object obj, Continuation<?> continuation) {
            return PdfiumCoreKt.this.new AnonymousClass6(this.$data, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            f.b(obj);
            return new PdfDocumentKt(PdfiumCoreKt.this.coreInternal.newDocument(this.$data), PdfiumCoreKt.this.dispatcher);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(B b10, Continuation<? super PdfDocumentKt> continuation) {
            return ((AnonymousClass6) create(b10, continuation)).invokeSuspend(m.f33901a);
        }
    }

    /* JADX INFO: renamed from: io.legere.pdfiumandroid.suspend.PdfiumCoreKt$newDocument$8, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lio/legere/pdfiumandroid/suspend/PdfDocumentKt;", "<anonymous>", "(Lkotlinx/coroutines/B;)Lio/legere/pdfiumandroid/suspend/PdfDocumentKt;"}, k = 3, mv = {2, 0, 0})
    @c(c = "io.legere.pdfiumandroid.suspend.PdfiumCoreKt$newDocument$8", f = "PdfiumCoreKt.kt", l = {}, m = "invokeSuspend")
    public static final class AnonymousClass8 extends SuspendLambda implements Function2 {
        final /* synthetic */ byte[] $data;
        final /* synthetic */ String $password;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass8(byte[] bArr, String str, Continuation<? super AnonymousClass8> continuation) {
            super(2, continuation);
            this.$data = bArr;
            this.$password = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<m> create(Object obj, Continuation<?> continuation) {
            return PdfiumCoreKt.this.new AnonymousClass8(this.$data, this.$password, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            f.b(obj);
            return new PdfDocumentKt(PdfiumCoreKt.this.coreInternal.newDocument(this.$data, this.$password), PdfiumCoreKt.this.dispatcher);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(B b10, Continuation<? super PdfDocumentKt> continuation) {
            return ((AnonymousClass8) create(b10, continuation)).invokeSuspend(m.f33901a);
        }
    }

    public PdfiumCoreKt(AbstractC2133w dispatcher, Config config) {
        h.g(dispatcher, "dispatcher");
        h.g(config, "config");
        this.dispatcher = dispatcher;
        this.coreInternal = new PdfiumCore(null, config, 1, null);
    }

    public final Object newDocument(ParcelFileDescriptor parcelFileDescriptor, Continuation<? super PdfDocumentKt> continuation) {
        return D.N(this.dispatcher, new AnonymousClass2(parcelFileDescriptor, null), continuation);
    }

    public final Object newDocument(ParcelFileDescriptor parcelFileDescriptor, String str, Continuation<? super PdfDocumentKt> continuation) {
        return D.N(this.dispatcher, new AnonymousClass4(parcelFileDescriptor, str, null), continuation);
    }

    public final Object newDocument(byte[] bArr, Continuation<? super PdfDocumentKt> continuation) {
        return D.N(this.dispatcher, new AnonymousClass6(bArr, null), continuation);
    }

    public /* synthetic */ PdfiumCoreKt(AbstractC2133w abstractC2133w, Config config, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(abstractC2133w, (i3 & 2) != 0 ? new Config(null, null, 3, null) : config);
    }

    public final Object newDocument(byte[] bArr, String str, Continuation<? super PdfDocumentKt> continuation) {
        return D.N(this.dispatcher, new AnonymousClass8(bArr, str, null), continuation);
    }

    public final Object newDocument(PdfiumSource pdfiumSource, Continuation<? super PdfDocumentKt> continuation) {
        return D.N(this.dispatcher, new AnonymousClass10(pdfiumSource, null), continuation);
    }

    public final Object newDocument(PdfiumSource pdfiumSource, String str, Continuation<? super PdfDocumentKt> continuation) {
        return D.N(this.dispatcher, new AnonymousClass12(pdfiumSource, str, null), continuation);
    }
}
