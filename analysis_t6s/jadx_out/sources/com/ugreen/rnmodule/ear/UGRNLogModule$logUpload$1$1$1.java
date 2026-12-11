package com.ugreen.rnmodule.ear;

import java.io.File;
import java.io.IOException;
import java.security.NoSuchAlgorithmException;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.rnmodule.ear.UGRNLogModule$logUpload$1$1$1", f = "UGRNLogModule.kt", l = {66}, m = "invokeSuspend")
public final class UGRNLogModule$logUpload$1$1$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ List<File> $logFiles;
    final /* synthetic */ File $zipFile;
    int label;
    final /* synthetic */ UGRNLogModule this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public UGRNLogModule$logUpload$1$1$1(UGRNLogModule uGRNLogModule, File file, List<? extends File> list, Continuation<? super UGRNLogModule$logUpload$1$1$1> continuation) {
        super(2, continuation);
        this.this$0 = uGRNLogModule;
        this.$zipFile = file;
        this.$logFiles = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        return new UGRNLogModule$logUpload$1$1$1(this.this$0, this.$zipFile, this.$logFiles, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws NoSuchAlgorithmException, IOException {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.label;
        if (i3 == 0) {
            kotlin.f.b(obj);
            com.ugreen.rnmodule.ear.controller.A a2 = this.this$0.logController;
            if (a2 != null) {
                File file = this.$zipFile;
                String strA = com.ugreen.common.utils.f.a(file);
                List<File> list = this.$logFiles;
                this.label = 1;
                if (a2.a(file, strA, list, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
        }
        return kotlin.m.f33901a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(kotlinx.coroutines.B b10, Continuation<? super kotlin.m> continuation) {
        return ((UGRNLogModule$logUpload$1$1$1) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
    }
}
