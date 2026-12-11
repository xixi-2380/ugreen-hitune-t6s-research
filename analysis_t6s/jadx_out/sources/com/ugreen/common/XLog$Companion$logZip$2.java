package com.ugreen.common;

import android.content.Context;
import com.realsil.sdk.dfu.DfuException;
import java.io.File;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.m;
import kotlinx.coroutines.B;
import kotlinx.coroutines.D;
import kotlinx.coroutines.L;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.common.XLog$Companion$logZip$2", f = "XLog.kt", l = {DfuException.ERROR_DFU_ENABLE_BUFFER_CHECK_NO_RESPONSE, DfuException.ERROR_DFU_HAND_SHAKE_FAILED, 294, 299, 303}, m = "invokeSuspend")
final class XLog$Companion$logZip$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ Context $context;
    final /* synthetic */ List<File> $logFiles;
    final /* synthetic */ Function1 $onError;
    final /* synthetic */ Function1 $onSuccess;
    int label;

    /* JADX INFO: renamed from: com.ugreen.common.XLog$Companion$logZip$2$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {2, 1, 0})
    @Wb.c(c = "com.ugreen.common.XLog$Companion$logZip$2$1", f = "XLog.kt", l = {}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ Function1 $onSuccess;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Function1 function1, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$onSuccess = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<m> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$onSuccess, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
            this.$onSuccess.invoke(null);
            return m.f33901a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(B b10, Continuation<? super m> continuation) {
            return ((AnonymousClass1) create(b10, continuation)).invokeSuspend(m.f33901a);
        }
    }

    /* JADX INFO: renamed from: com.ugreen.common.XLog$Companion$logZip$2$2, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {2, 1, 0})
    @Wb.c(c = "com.ugreen.common.XLog$Companion$logZip$2$2", f = "XLog.kt", l = {}, m = "invokeSuspend")
    public static final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ Function1 $onError;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(Function1 function1, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$onError = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<m> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$onError, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
            this.$onError.invoke(new Integer(1002));
            return m.f33901a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(B b10, Continuation<? super m> continuation) {
            return ((AnonymousClass2) create(b10, continuation)).invokeSuspend(m.f33901a);
        }
    }

    /* JADX INFO: renamed from: com.ugreen.common.XLog$Companion$logZip$2$3, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {2, 1, 0})
    @Wb.c(c = "com.ugreen.common.XLog$Companion$logZip$2$3", f = "XLog.kt", l = {}, m = "invokeSuspend")
    public static final class AnonymousClass3 extends SuspendLambda implements Function2 {
        final /* synthetic */ Function1 $onSuccess;
        final /* synthetic */ File $zipFile;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(Function1 function1, File file, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.$onSuccess = function1;
            this.$zipFile = file;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<m> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass3(this.$onSuccess, this.$zipFile, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
            this.$onSuccess.invoke(this.$zipFile);
            return m.f33901a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(B b10, Continuation<? super m> continuation) {
            return ((AnonymousClass3) create(b10, continuation)).invokeSuspend(m.f33901a);
        }
    }

    /* JADX INFO: renamed from: com.ugreen.common.XLog$Companion$logZip$2$4, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {2, 1, 0})
    @Wb.c(c = "com.ugreen.common.XLog$Companion$logZip$2$4", f = "XLog.kt", l = {}, m = "invokeSuspend")
    public static final class AnonymousClass4 extends SuspendLambda implements Function2 {
        final /* synthetic */ Function1 $onError;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass4(Function1 function1, Continuation<? super AnonymousClass4> continuation) {
            super(2, continuation);
            this.$onError = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<m> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass4(this.$onError, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
            this.$onError.invoke(new Integer(1000));
            return m.f33901a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(B b10, Continuation<? super m> continuation) {
            return ((AnonymousClass4) create(b10, continuation)).invokeSuspend(m.f33901a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public XLog$Companion$logZip$2(Context context, List<? extends File> list, Function1 function1, Function1 function2, Continuation<? super XLog$Companion$logZip$2> continuation) {
        super(2, continuation);
        this.$context = context;
        this.$logFiles = list;
        this.$onSuccess = function1;
        this.$onError = function2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<m> create(Object obj, Continuation<?> continuation) {
        return new XLog$Companion$logZip$2(this.$context, this.$logFiles, this.$onSuccess, this.$onError, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:35:0x00a4 A[RETURN] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.label;
        m mVar = m.f33901a;
        try {
            if (i3 == 0) {
                kotlin.f.b(obj);
                boolean z10 = l.f27667a;
                Context context = this.$context;
                List<File> list = this.$logFiles;
                this.label = 1;
                obj = D.N(L.f35055b, new XLog$Companion$packLogFiles$2(list, context, null), this);
                if (obj == coroutineSingletons) {
                }
                return coroutineSingletons;
            }
            if (i3 == 1) {
                kotlin.f.b(obj);
            } else {
                if (i3 == 2 || i3 == 3 || i3 == 4) {
                    kotlin.f.b(obj);
                    return mVar;
                }
                if (i3 != 5) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.f.b(obj);
            }
            return mVar;
            String str = (String) obj;
            if (str == null) {
                Zc.e eVar = L.f35054a;
                kotlinx.coroutines.android.d dVar = kotlinx.coroutines.internal.m.f35302a;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$onSuccess, null);
                this.label = 2;
                if (D.N(dVar, anonymousClass1, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
                return mVar;
            }
            File file = new File(str);
            if (file.exists()) {
                Zc.e eVar2 = L.f35054a;
                kotlinx.coroutines.android.d dVar2 = kotlinx.coroutines.internal.m.f35302a;
                AnonymousClass3 anonymousClass3 = new AnonymousClass3(this.$onSuccess, file, null);
                this.label = 4;
                if (D.N(dVar2, anonymousClass3, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
                return mVar;
            }
            Zc.e eVar3 = L.f35054a;
            kotlinx.coroutines.android.d dVar3 = kotlinx.coroutines.internal.m.f35302a;
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$onError, null);
            this.label = 3;
            if (D.N(dVar3, anonymousClass2, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
            return mVar;
        } catch (Exception unused) {
            Zc.e eVar4 = L.f35054a;
            kotlinx.coroutines.android.d dVar4 = kotlinx.coroutines.internal.m.f35302a;
            AnonymousClass4 anonymousClass4 = new AnonymousClass4(this.$onError, null);
            this.label = 5;
            if (D.N(dVar4, anonymousClass4, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(B b10, Continuation<? super m> continuation) {
        return ((XLog$Companion$logZip$2) create(b10, continuation)).invokeSuspend(m.f33901a);
    }
}
