package com.ugreen.care.repo.languagepack;

import com.alibaba.fastjson.asm.Opcodes;
import com.jieli.lib.gif.GifError;
import com.quick.qt.commonsdk.statistics.UMErrorCode;
import com.realsil.sdk.dfu.DfuException;
import com.ugreen.care.domain.repo.j;
import com.ugreen.rnmodule.ear.controller.w;
import com.ugreen.rnmodule.ear.controller.x;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.h;
import kotlin.m;
import kotlinx.coroutines.B;
import okhttp3.internal.http.HttpStatusCodesKt;
import p281x9.k;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.care.repo.languagepack.LanguagePackageDownloadManager$startLanguagePackage$2", f = "LanguagePackageDownloadManager.kt", l = {85, 91, 97, GifError.ERR_NO_IMAG_DSCR, GifError.ERR_D_NO_COLOR_MAP, UMErrorCode.E_UM_BE_FILE_OVERSIZE, 146, Opcodes.IFNE, 160, 170, 167, 172, Opcodes.INVOKEVIRTUAL, 179, Opcodes.INVOKESTATIC, HttpStatusCodesKt.HTTP_RESET_CONTENT, 223, 229, 236, 233, 238, 243, 249, 257, 254, 259, DfuException.ERROR_READ_DEVICE_INFO_ERROR, DfuException.ERROR_WRITE_CHARAC_ERROR, DfuException.ERROR_READ_PATCH_INFO_ERROR}, m = "invokeSuspend")
final class LanguagePackageDownloadManager$startLanguagePackage$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ p048d9.a $languagePackage;
    final /* synthetic */ j $listener;
    final /* synthetic */ String $parentDir;
    final /* synthetic */ boolean $reDownload;
    final /* synthetic */ String $softwarePackageSerialNo;
    final /* synthetic */ String $zipTempDir;
    int I$0;
    long J$0;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    final /* synthetic */ e this$0;

    /* JADX INFO: renamed from: com.ugreen.care.repo.languagepack.LanguagePackageDownloadManager$startLanguagePackage$2$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {2, 1, 0})
    @Wb.c(c = "com.ugreen.care.repo.languagepack.LanguagePackageDownloadManager$startLanguagePackage$2$1", f = "LanguagePackageDownloadManager.kt", l = {}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ p048d9.a $languagePackage;
        final /* synthetic */ j $listener;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(j jVar, p048d9.a aVar, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$listener = jVar;
            this.$languagePackage = aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<m> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$listener, this.$languagePackage, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
            ((w) this.$listener).b(this.$languagePackage.getSoftwarePackageSerialNo());
            return m.f33901a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(B b10, Continuation<? super m> continuation) {
            return ((AnonymousClass1) create(b10, continuation)).invokeSuspend(m.f33901a);
        }
    }

    /* JADX INFO: renamed from: com.ugreen.care.repo.languagepack.LanguagePackageDownloadManager$startLanguagePackage$2$10, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {2, 1, 0})
    @Wb.c(c = "com.ugreen.care.repo.languagepack.LanguagePackageDownloadManager$startLanguagePackage$2$10", f = "LanguagePackageDownloadManager.kt", l = {}, m = "invokeSuspend")
    public static final class AnonymousClass10 extends SuspendLambda implements Function2 {
        final /* synthetic */ p048d9.a $languagePackage;
        final /* synthetic */ j $listener;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass10(j jVar, p048d9.a aVar, Continuation<? super AnonymousClass10> continuation) {
            super(2, continuation);
            this.$listener = jVar;
            this.$languagePackage = aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<m> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass10(this.$listener, this.$languagePackage, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
            ((w) this.$listener).b(this.$languagePackage.getSoftwarePackageSerialNo());
            return m.f33901a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(B b10, Continuation<? super m> continuation) {
            return ((AnonymousClass10) create(b10, continuation)).invokeSuspend(m.f33901a);
        }
    }

    /* JADX INFO: renamed from: com.ugreen.care.repo.languagepack.LanguagePackageDownloadManager$startLanguagePackage$2$11, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {2, 1, 0})
    @Wb.c(c = "com.ugreen.care.repo.languagepack.LanguagePackageDownloadManager$startLanguagePackage$2$11", f = "LanguagePackageDownloadManager.kt", l = {}, m = "invokeSuspend")
    public static final class AnonymousClass11 extends SuspendLambda implements Function2 {
        final /* synthetic */ p048d9.a $languagePackage;
        final /* synthetic */ j $listener;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass11(j jVar, p048d9.a aVar, Continuation<? super AnonymousClass11> continuation) {
            super(2, continuation);
            this.$listener = jVar;
            this.$languagePackage = aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<m> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass11(this.$listener, this.$languagePackage, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
            ((w) this.$listener).c(this.$languagePackage.getSoftwarePackageSerialNo(), new Throwable("部分小包解压失败"));
            return m.f33901a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(B b10, Continuation<? super m> continuation) {
            return ((AnonymousClass11) create(b10, continuation)).invokeSuspend(m.f33901a);
        }
    }

    /* JADX INFO: renamed from: com.ugreen.care.repo.languagepack.LanguagePackageDownloadManager$startLanguagePackage$2$12, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {2, 1, 0})
    @Wb.c(c = "com.ugreen.care.repo.languagepack.LanguagePackageDownloadManager$startLanguagePackage$2$12", f = "LanguagePackageDownloadManager.kt", l = {}, m = "invokeSuspend")
    public static final class AnonymousClass12 extends SuspendLambda implements Function2 {
        final /* synthetic */ Exception $e;
        final /* synthetic */ j $listener;
        final /* synthetic */ String $softwarePackageSerialNo;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass12(j jVar, String str, Exception exc, Continuation<? super AnonymousClass12> continuation) {
            super(2, continuation);
            this.$listener = jVar;
            this.$softwarePackageSerialNo = str;
            this.$e = exc;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<m> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass12(this.$listener, this.$softwarePackageSerialNo, this.$e, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
            ((w) this.$listener).c(this.$softwarePackageSerialNo, this.$e);
            return m.f33901a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(B b10, Continuation<? super m> continuation) {
            return ((AnonymousClass12) create(b10, continuation)).invokeSuspend(m.f33901a);
        }
    }

    /* JADX INFO: renamed from: com.ugreen.care.repo.languagepack.LanguagePackageDownloadManager$startLanguagePackage$2$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {2, 1, 0})
    @Wb.c(c = "com.ugreen.care.repo.languagepack.LanguagePackageDownloadManager$startLanguagePackage$2$2", f = "LanguagePackageDownloadManager.kt", l = {}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ int $currentProgress;
        final /* synthetic */ long $downloadTotalSize;
        final /* synthetic */ p048d9.a $languagePackage;
        final /* synthetic */ j $listener;
        final /* synthetic */ List<w9.b> $softwareEntities;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(j jVar, p048d9.a aVar, long j, List<w9.b> list, int i3, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$listener = jVar;
            this.$languagePackage = aVar;
            this.$downloadTotalSize = j;
            this.$softwareEntities = list;
            this.$currentProgress = i3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<m> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$listener, this.$languagePackage, this.$downloadTotalSize, this.$softwareEntities, this.$currentProgress, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
            j jVar = this.$listener;
            String softwarePackageSerialNo = this.$languagePackage.getSoftwarePackageSerialNo();
            this.$softwareEntities.size();
            int i3 = this.$currentProgress;
            w wVar = (w) jVar;
            wVar.getClass();
            h.g(softwarePackageSerialNo, "softwarePackageSerialNo");
            x xVar = wVar.f29575a;
            ConcurrentHashMap concurrentHashMap = xVar.f29583f;
            D1.e eVar = xVar.f29581d;
            Integer num = (Integer) concurrentHashMap.get(softwarePackageSerialNo);
            int iMax = Math.max(i3, num != null ? num.intValue() : 0);
            xVar.f29583f.put(softwarePackageSerialNo, Integer.valueOf(iMax));
            k kVar = k.c;
            eVar.T(softwarePackageSerialNo, kVar);
            ((ConcurrentHashMap) eVar.c).put(softwarePackageSerialNo, Integer.valueOf(iMax));
            x.d(wVar.f29575a, softwarePackageSerialNo, wVar.f29576b.getName(), iMax, wVar.c, wVar.f29577d, kVar, "onDownloadStart");
            return m.f33901a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(B b10, Continuation<? super m> continuation) {
            return ((AnonymousClass2) create(b10, continuation)).invokeSuspend(m.f33901a);
        }
    }

    /* JADX INFO: renamed from: com.ugreen.care.repo.languagepack.LanguagePackageDownloadManager$startLanguagePackage$2$4, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {2, 1, 0})
    @Wb.c(c = "com.ugreen.care.repo.languagepack.LanguagePackageDownloadManager$startLanguagePackage$2$4", f = "LanguagePackageDownloadManager.kt", l = {}, m = "invokeSuspend")
    public static final class AnonymousClass4 extends SuspendLambda implements Function2 {
        final /* synthetic */ p048d9.a $languagePackage;
        final /* synthetic */ j $listener;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass4(j jVar, p048d9.a aVar, Continuation<? super AnonymousClass4> continuation) {
            super(2, continuation);
            this.$listener = jVar;
            this.$languagePackage = aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<m> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass4(this.$listener, this.$languagePackage, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
            ((w) this.$listener).a(this.$languagePackage.getSoftwarePackageSerialNo());
            return m.f33901a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(B b10, Continuation<? super m> continuation) {
            return ((AnonymousClass4) create(b10, continuation)).invokeSuspend(m.f33901a);
        }
    }

    /* JADX INFO: renamed from: com.ugreen.care.repo.languagepack.LanguagePackageDownloadManager$startLanguagePackage$2$5, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {2, 1, 0})
    @Wb.c(c = "com.ugreen.care.repo.languagepack.LanguagePackageDownloadManager$startLanguagePackage$2$5", f = "LanguagePackageDownloadManager.kt", l = {}, m = "invokeSuspend")
    public static final class AnonymousClass5 extends SuspendLambda implements Function2 {
        final /* synthetic */ p048d9.a $languagePackage;
        final /* synthetic */ j $listener;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass5(j jVar, p048d9.a aVar, Continuation<? super AnonymousClass5> continuation) {
            super(2, continuation);
            this.$listener = jVar;
            this.$languagePackage = aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<m> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass5(this.$listener, this.$languagePackage, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
            ((w) this.$listener).d(this.$languagePackage.getSoftwarePackageSerialNo());
            return m.f33901a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(B b10, Continuation<? super m> continuation) {
            return ((AnonymousClass5) create(b10, continuation)).invokeSuspend(m.f33901a);
        }
    }

    /* JADX INFO: renamed from: com.ugreen.care.repo.languagepack.LanguagePackageDownloadManager$startLanguagePackage$2$7, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {2, 1, 0})
    @Wb.c(c = "com.ugreen.care.repo.languagepack.LanguagePackageDownloadManager$startLanguagePackage$2$7", f = "LanguagePackageDownloadManager.kt", l = {}, m = "invokeSuspend")
    public static final class AnonymousClass7 extends SuspendLambda implements Function2 {
        final /* synthetic */ p048d9.a $languagePackage;
        final /* synthetic */ j $listener;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass7(j jVar, p048d9.a aVar, Continuation<? super AnonymousClass7> continuation) {
            super(2, continuation);
            this.$listener = jVar;
            this.$languagePackage = aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<m> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass7(this.$listener, this.$languagePackage, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
            ((w) this.$listener).c(this.$languagePackage.getSoftwarePackageSerialNo(), new Throwable("小包下载失败，已取消其余下载"));
            return m.f33901a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(B b10, Continuation<? super m> continuation) {
            return ((AnonymousClass7) create(b10, continuation)).invokeSuspend(m.f33901a);
        }
    }

    /* JADX INFO: renamed from: com.ugreen.care.repo.languagepack.LanguagePackageDownloadManager$startLanguagePackage$2$8, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {2, 1, 0})
    @Wb.c(c = "com.ugreen.care.repo.languagepack.LanguagePackageDownloadManager$startLanguagePackage$2$8", f = "LanguagePackageDownloadManager.kt", l = {}, m = "invokeSuspend")
    public static final class AnonymousClass8 extends SuspendLambda implements Function2 {
        final /* synthetic */ p048d9.a $languagePackage;
        final /* synthetic */ j $listener;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass8(j jVar, p048d9.a aVar, Continuation<? super AnonymousClass8> continuation) {
            super(2, continuation);
            this.$listener = jVar;
            this.$languagePackage = aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<m> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass8(this.$listener, this.$languagePackage, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
            ((w) this.$listener).a(this.$languagePackage.getSoftwarePackageSerialNo());
            return m.f33901a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(B b10, Continuation<? super m> continuation) {
            return ((AnonymousClass8) create(b10, continuation)).invokeSuspend(m.f33901a);
        }
    }

    /* JADX INFO: renamed from: com.ugreen.care.repo.languagepack.LanguagePackageDownloadManager$startLanguagePackage$2$9, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {2, 1, 0})
    @Wb.c(c = "com.ugreen.care.repo.languagepack.LanguagePackageDownloadManager$startLanguagePackage$2$9", f = "LanguagePackageDownloadManager.kt", l = {}, m = "invokeSuspend")
    public static final class AnonymousClass9 extends SuspendLambda implements Function2 {
        final /* synthetic */ p048d9.a $languagePackage;
        final /* synthetic */ j $listener;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass9(j jVar, p048d9.a aVar, Continuation<? super AnonymousClass9> continuation) {
            super(2, continuation);
            this.$listener = jVar;
            this.$languagePackage = aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<m> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass9(this.$listener, this.$languagePackage, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
            ((w) this.$listener).d(this.$languagePackage.getSoftwarePackageSerialNo());
            return m.f33901a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(B b10, Continuation<? super m> continuation) {
            return ((AnonymousClass9) create(b10, continuation)).invokeSuspend(m.f33901a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LanguagePackageDownloadManager$startLanguagePackage$2(e eVar, p048d9.a aVar, String str, boolean z10, String str2, String str3, j jVar, Continuation<? super LanguagePackageDownloadManager$startLanguagePackage$2> continuation) {
        super(2, continuation);
        this.this$0 = eVar;
        this.$languagePackage = aVar;
        this.$parentDir = str;
        this.$reDownload = z10;
        this.$zipTempDir = str2;
        this.$softwarePackageSerialNo = str3;
        this.$listener = jVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<m> create(Object obj, Continuation<?> continuation) {
        LanguagePackageDownloadManager$startLanguagePackage$2 languagePackageDownloadManager$startLanguagePackage$2 = new LanguagePackageDownloadManager$startLanguagePackage$2(this.this$0, this.$languagePackage, this.$parentDir, this.$reDownload, this.$zipTempDir, this.$softwarePackageSerialNo, this.$listener, continuation);
        languagePackageDownloadManager$startLanguagePackage$2.L$0 = obj;
        return languagePackageDownloadManager$startLanguagePackage$2;
    }

    /* JADX WARN: Code duplicated, block: B:103:0x02d8  */
    /* JADX WARN: Code duplicated, block: B:99:0x02bf A[Catch: all -> 0x0027, Exception -> 0x0050, CancellationException -> 0x0638, TRY_LEAVE, TryCatch #0 {Exception -> 0x0050, blocks: (B:16:0x004b, B:19:0x0053, B:199:0x05bd, B:22:0x0064, B:196:0x05a4, B:23:0x006e, B:189:0x055e, B:24:0x0073, B:182:0x051c, B:27:0x0085, B:179:0x0503, B:28:0x008c, B:171:0x04b6, B:31:0x009b, B:159:0x046f, B:148:0x0429, B:150:0x042f, B:152:0x0440, B:155:0x044b, B:166:0x0488, B:168:0x0492, B:174:0x04d0, B:176:0x04da, B:186:0x0538, B:192:0x0578, B:161:0x0477, B:32:0x00a6, B:144:0x0400, B:35:0x00b7, B:141:0x03e7, B:36:0x00c1, B:37:0x00c6, B:125:0x0381, B:40:0x00d8, B:122:0x0368, B:41:0x00df, B:114:0x031b, B:44:0x00f4, B:104:0x02d9, B:108:0x02e2, B:97:0x02b9, B:99:0x02bf, B:100:0x02c5, B:109:0x02eb, B:111:0x02f7, B:117:0x0335, B:119:0x033f, B:129:0x039d, B:147:0x041a, B:132:0x03a5, B:133:0x03a9, B:135:0x03af, B:137:0x03bb, B:48:0x0109, B:92:0x025f, B:93:0x0270, B:95:0x0276, B:96:0x02a5, B:51:0x011e, B:88:0x0237, B:54:0x013a, B:84:0x01fd, B:55:0x0149, B:70:0x01a3, B:58:0x0151, B:65:0x0173, B:67:0x0180, B:76:0x01c6, B:77:0x01cc, B:79:0x01d2, B:80:0x01df, B:62:0x015f), top: B:220:0x0017, outer: #4 }] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:103:0x02d8 -> B:223:0x02d9). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:107:0x02e1 -> B:108:0x02e2). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:158:0x046e -> B:159:0x046f). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r32) {
        /*
            Method dump skipped, instruction units count: 1676
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ugreen.care.repo.languagepack.LanguagePackageDownloadManager$startLanguagePackage$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(B b10, Continuation<? super m> continuation) {
        return ((LanguagePackageDownloadManager$startLanguagePackage$2) create(b10, continuation)).invokeSuspend(m.f33901a);
    }
}
