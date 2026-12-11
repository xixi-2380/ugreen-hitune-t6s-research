package com.ugreen.rnmodule.ear.controller;

import android.os.Environment;
import com.alibaba.fastjson.asm.Opcodes;
import com.ugreen.rnmodule.ear.model.ApiBooleanResult;
import com.ugreen.rnmodule.ear.model.ErrorCode;
import com.ugreen.rnmodule.ear.model.ErrorPayload;
import com.ugreen.rnmodule.ear.model.OtaDownloadData;
import com.ugreen.rnmodule.ear.model.OtaDownloadParams;
import java.io.File;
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
@Wb.c(c = "com.ugreen.rnmodule.ear.controller.UGRENEarOtaController$downloadFirmware$1", f = "UGRENEarOtaController.kt", l = {Opcodes.DCMPL}, m = "invokeSuspend")
final class UGRENEarOtaController$downloadFirmware$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ Function1 $onComplete;
    final /* synthetic */ Function1 $onProgress;
    final /* synthetic */ OtaDownloadParams $params;
    int label;
    final /* synthetic */ q this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UGRENEarOtaController$downloadFirmware$1(q qVar, OtaDownloadParams otaDownloadParams, Function1 function1, Function1 function2, Continuation<? super UGRENEarOtaController$downloadFirmware$1> continuation) {
        super(2, continuation);
        this.this$0 = qVar;
        this.$params = otaDownloadParams;
        this.$onComplete = function1;
        this.$onProgress = function2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final kotlin.m invokeSuspend$lambda$0(Function1 function1, int i3) {
        function1.invoke(Integer.valueOf(i3));
        return kotlin.m.f33901a;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        return new UGRENEarOtaController$downloadFirmware$1(this.this$0, this.$params, this.$onComplete, this.$onProgress, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objA;
        ApiBooleanResult apiBooleanResult;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.label;
        if (i3 == 0) {
            kotlin.f.b(obj);
            File externalFilesDir = this.this$0.f29560a.getExternalFilesDir(Environment.DIRECTORY_DOWNLOADS + "/otaPackges");
            if (externalFilesDir == null) {
                externalFilesDir = this.this$0.f29560a.getFilesDir();
            }
            if (!externalFilesDir.exists()) {
                externalFilesDir.mkdirs();
            }
            File file = new File(externalFilesDir, kotlin.text.q.f1(this.$params.getDownloadUrl(), "/", "ear_ota.bin"));
            com.ugreen.net.f fVar = (com.ugreen.net.f) this.this$0.c.getValue();
            String downloadUrl = this.$params.getDownloadUrl();
            p pVar = new p(this.$onProgress, 0);
            this.label = 1;
            objA = fVar.a(downloadUrl, file, pVar, this);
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
        q qVar = this.this$0;
        OtaDownloadParams otaDownloadParams = this.$params;
        Throwable thM711exceptionOrNullimpl = Result.m711exceptionOrNullimpl(objA);
        if (thM711exceptionOrNullimpl == null) {
            File file2 = (File) objA;
            qVar.f29562d = file2;
            qVar.f29563e = otaDownloadParams.getMd5();
            long length = file2.length();
            if (length > 2147483647L) {
                length = 2147483647L;
            }
            String absolutePath = file2.getAbsolutePath();
            kotlin.jvm.internal.h.f(absolutePath, "getAbsolutePath(...)");
            apiBooleanResult = new ApiBooleanResult(true, new OtaDownloadData(absolutePath, (int) length), null);
        } else {
            ErrorCode errorCode = ErrorCode.OTA_DOWNLOAD_FAILED;
            String message = thM711exceptionOrNullimpl.getMessage();
            if (message == null) {
                message = "download ota failed";
            }
            apiBooleanResult = new ApiBooleanResult(false, null, new ErrorPayload(errorCode, message));
        }
        this.$onComplete.invoke(apiBooleanResult);
        return kotlin.m.f33901a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(kotlinx.coroutines.B b10, Continuation<? super kotlin.m> continuation) {
        return ((UGRENEarOtaController$downloadFirmware$1) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
    }
}
