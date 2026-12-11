package com.ugreen.iot.viewModel;

import com.tencent.mars.xlog.Log;
import com.ugreen.iot.base.MyApplication;
import java.io.File;
import java.io.IOException;
import java.security.NoSuchAlgorithmException;
import java.util.List;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.iot.viewModel.LogViewModel$uploadLog$1$1$1", f = "LogViewModel.kt", l = {30}, m = "invokeSuspend")
public final class LogViewModel$uploadLog$1$1$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ List<File> $logFiles;
    final /* synthetic */ Function1 $onResult;
    final /* synthetic */ File $zipFile;
    int label;
    final /* synthetic */ C1611c0 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public LogViewModel$uploadLog$1$1$1(C1611c0 c1611c0, File file, List<? extends File> list, Function1 function1, Continuation<? super LogViewModel$uploadLog$1$1$1> continuation) {
        super(2, continuation);
        this.this$0 = c1611c0;
        this.$zipFile = file;
        this.$logFiles = list;
        this.$onResult = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        return new LogViewModel$uploadLog$1$1$1(this.this$0, this.$zipFile, this.$logFiles, this.$onResult, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws NoSuchAlgorithmException, IOException {
        Object objA;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.label;
        if (i3 == 0) {
            kotlin.f.b(obj);
            com.ugreen.care.domain.repo.h hVar = this.this$0.f29198e;
            File file = this.$zipFile;
            kotlin.jvm.internal.h.d(file);
            com.ugreen.common.utils.f.a(this.$zipFile);
            this.label = 1;
            objA = hVar.a(file, this);
            if (objA == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
            objA = ((Result) obj).getValue();
        }
        Function1 function1 = this.$onResult;
        Throwable thM711exceptionOrNullimpl = Result.m711exceptionOrNullimpl(objA);
        if (thM711exceptionOrNullimpl != null) {
            function1.invoke(new X(D0.c.k("Upload to OSS failed: ", thM711exceptionOrNullimpl.getMessage())));
        }
        Object obj2 = Result.m714isFailureimpl(objA) ? null : objA;
        kotlin.m mVar = kotlin.m.f33901a;
        if (obj2 == null) {
            boolean z10 = com.ugreen.common.l.f27667a;
            Log.i("WebLogService", "saveLogInfo failed");
            return mVar;
        }
        if (this.$zipFile.exists()) {
            boolean zDelete = this.$zipFile.delete();
            boolean z11 = com.ugreen.common.l.f27667a;
            Log.d("LogViewModel", "Zip file deleted: " + zDelete + ", path: " + this.$zipFile.getAbsolutePath());
        }
        if (Result.m715isSuccessimpl(objA)) {
            for (File file2 : this.$logFiles) {
                if (file2.exists()) {
                    boolean zDelete2 = file2.delete();
                    boolean z12 = com.ugreen.common.l.f27667a;
                    Log.d("LogViewModel", "Log file deleted: " + zDelete2 + ", path: " + file2.getAbsolutePath());
                }
            }
            boolean z13 = com.ugreen.common.l.f27667a;
            MyApplication myApplication = F0.a.f1568a;
            if (myApplication == null) {
                kotlin.jvm.internal.h.n("app");
                throw null;
            }
            com.ugreen.common.k.f(myApplication);
        }
        Function1 function2 = this.$onResult;
        if (Result.m714isFailureimpl(objA)) {
            objA = null;
        }
        String str = (String) objA;
        if (str == null) {
            str = "";
        }
        function2.invoke(new Y(str));
        return mVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(kotlinx.coroutines.B b10, Continuation<? super kotlin.m> continuation) {
        return ((LogViewModel$uploadLog$1$1$1) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
    }
}
