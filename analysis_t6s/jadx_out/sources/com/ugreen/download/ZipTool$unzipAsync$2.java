package com.ugreen.download;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.m;
import kotlinx.coroutines.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "", "<anonymous>", "(Lkotlinx/coroutines/B;)Z"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.download.ZipTool$unzipAsync$2", f = "ZipTool.kt", l = {}, m = "invokeSuspend")
final class ZipTool$unzipAsync$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ boolean $deleteZipAfterExtract;
    final /* synthetic */ String $destDirPath;
    final /* synthetic */ g $listener;
    final /* synthetic */ String $zipFilePath;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ZipTool$unzipAsync$2(String str, String str2, boolean z10, g gVar, Continuation<? super ZipTool$unzipAsync$2> continuation) {
        super(2, continuation);
        this.$zipFilePath = str;
        this.$destDirPath = str2;
        this.$deleteZipAfterExtract = z10;
        this.$listener = gVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<m> create(Object obj, Continuation<?> continuation) {
        return new ZipTool$unzipAsync$2(this.$zipFilePath, this.$destDirPath, this.$deleteZipAfterExtract, this.$listener, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        kotlin.f.b(obj);
        return Boolean.valueOf(h.g(this.$zipFilePath, this.$destDirPath, this.$deleteZipAfterExtract, this.$listener));
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(B b10, Continuation<? super Boolean> continuation) {
        return ((ZipTool$unzipAsync$2) create(b10, continuation)).invokeSuspend(m.f33901a);
    }
}
