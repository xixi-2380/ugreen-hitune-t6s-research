package com.ugreen.care.repo.download;

import com.google.android.exoplayer2.P;
import com.ugreen.care.domain.repo.i;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.f;
import kotlin.jvm.functions.Function2;
import kotlin.m;
import kotlinx.coroutines.B;
import kotlinx.coroutines.D;
import kotlinx.coroutines.L;
import kotlinx.coroutines.android.d;
import kotlinx.coroutines.internal.e;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.care.repo.download.CommonDownloadManager$startDownload$1", f = "CommonDownloadManager.kt", l = {100}, m = "invokeSuspend")
final class CommonDownloadManager$startDownload$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ String $fileDir;
    final /* synthetic */ String $fileName;
    final /* synthetic */ i $listener;
    final /* synthetic */ boolean $reDownload;
    final /* synthetic */ String $requestId;
    final /* synthetic */ String $url;
    int label;
    final /* synthetic */ b this$0;

    /* JADX INFO: renamed from: com.ugreen.care.repo.download.CommonDownloadManager$startDownload$1$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {2, 1, 0})
    @Wb.c(c = "com.ugreen.care.repo.download.CommonDownloadManager$startDownload$1$1", f = "CommonDownloadManager.kt", l = {90}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ a $downloadListener;
        final /* synthetic */ String $fileDir;
        final /* synthetic */ String $fileName;
        final /* synthetic */ boolean $reDownload;
        final /* synthetic */ String $requestId;
        final /* synthetic */ String $url;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(String str, String str2, String str3, String str4, boolean z10, a aVar, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$requestId = str;
            this.$url = str2;
            this.$fileDir = str3;
            this.$fileName = str4;
            this.$reDownload = z10;
            this.$downloadListener = aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<m> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$requestId, this.$url, this.$fileDir, this.$fileName, this.$reDownload, this.$downloadListener, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i3 = this.label;
            if (i3 == 0) {
                f.b(obj);
                com.ugreen.download.a aVar = com.ugreen.download.a.f28198a;
                String str = this.$requestId;
                String str2 = this.$url;
                String str3 = this.$fileDir;
                String str4 = this.$fileName;
                boolean z10 = this.$reDownload;
                a aVar2 = this.$downloadListener;
                this.label = 1;
                if (com.ugreen.download.a.e(str, str2, str3, str4, z10, aVar2, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                f.b(obj);
            }
            return m.f33901a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(B b10, Continuation<? super m> continuation) {
            return ((AnonymousClass1) create(b10, continuation)).invokeSuspend(m.f33901a);
        }
    }

    /* JADX INFO: renamed from: com.ugreen.care.repo.download.CommonDownloadManager$startDownload$1$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {2, 1, 0})
    @Wb.c(c = "com.ugreen.care.repo.download.CommonDownloadManager$startDownload$1$2", f = "CommonDownloadManager.kt", l = {}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ Exception $e;
        final /* synthetic */ i $listener;
        final /* synthetic */ String $requestId;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(i iVar, String str, Exception exc, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$listener = iVar;
            this.$requestId = str;
            this.$e = exc;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<m> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$listener, this.$requestId, this.$e, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            f.b(obj);
            ((P) this.$listener).e(this.$requestId, this.$e);
            return m.f33901a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(B b10, Continuation<? super m> continuation) {
            return ((AnonymousClass2) create(b10, continuation)).invokeSuspend(m.f33901a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommonDownloadManager$startDownload$1(b bVar, i iVar, String str, String str2, String str3, String str4, boolean z10, Continuation<? super CommonDownloadManager$startDownload$1> continuation) {
        super(2, continuation);
        this.this$0 = bVar;
        this.$listener = iVar;
        this.$requestId = str;
        this.$url = str2;
        this.$fileDir = str3;
        this.$fileName = str4;
        this.$reDownload = z10;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<m> create(Object obj, Continuation<?> continuation) {
        return new CommonDownloadManager$startDownload$1(this.this$0, this.$listener, this.$requestId, this.$url, this.$fileDir, this.$fileName, this.$reDownload, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.label;
        if (i3 == 0) {
            f.b(obj);
            try {
                b bVar = this.this$0;
                i iVar = this.$listener;
                String str = this.$requestId;
                a aVar = new a(bVar, iVar, str);
                e eVar = bVar.f27517a;
                if (eVar != null) {
                    D.A(eVar, null, null, new AnonymousClass1(str, this.$url, this.$fileDir, this.$fileName, this.$reDownload, aVar, null), 3);
                }
            } catch (Exception e10) {
                Zc.e eVar2 = L.f35054a;
                d dVar = kotlinx.coroutines.internal.m.f35302a;
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$listener, this.$requestId, e10, null);
                this.label = 1;
                if (D.N(dVar, anonymousClass2, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            f.b(obj);
        }
        return m.f33901a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(B b10, Continuation<? super m> continuation) {
        return ((CommonDownloadManager$startDownload$1) create(b10, continuation)).invokeSuspend(m.f33901a);
    }
}
