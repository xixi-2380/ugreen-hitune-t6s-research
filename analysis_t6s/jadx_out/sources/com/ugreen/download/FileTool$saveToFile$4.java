package com.ugreen.download;

import java.io.File;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.m;
import kotlin.text.x;
import kotlinx.coroutines.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.download.FileTool$saveToFile$4", f = "FileTool.kt", l = {}, m = "invokeSuspend")
final class FileTool$saveToFile$4 extends SuspendLambda implements Function2 {
    final /* synthetic */ String $actualMd5;
    final /* synthetic */ String $expectedMd5;
    final /* synthetic */ File $file;
    final /* synthetic */ long $fileLength;
    final /* synthetic */ String $filePath;
    final /* synthetic */ String $key;
    final /* synthetic */ f $loadListener;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FileTool$saveToFile$4(String str, String str2, f fVar, String str3, String str4, long j, File file, Continuation<? super FileTool$saveToFile$4> continuation) {
        super(2, continuation);
        this.$actualMd5 = str;
        this.$expectedMd5 = str2;
        this.$loadListener = fVar;
        this.$key = str3;
        this.$filePath = str4;
        this.$fileLength = j;
        this.$file = file;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<m> create(Object obj, Continuation<?> continuation) {
        return new FileTool$saveToFile$4(this.$actualMd5, this.$expectedMd5, this.$loadListener, this.$key, this.$filePath, this.$fileLength, this.$file, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        kotlin.f.b(obj);
        if (x.n0(this.$actualMd5, this.$expectedMd5, true)) {
            this.$loadListener.c(this.$fileLength, this.$key, this.$filePath);
            this.$loadListener.f(this.$fileLength, this.$key, this.$filePath);
        } else {
            this.$loadListener.d(this.$key, this.$filePath, this.$expectedMd5, this.$actualMd5);
            this.$file.delete();
            this.$loadListener.b(this.$key, new Throwable(androidx.media3.common.d.h("MD5校验失败: 期望=", this.$expectedMd5, ", 实际=", this.$actualMd5)));
        }
        return m.f33901a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(B b10, Continuation<? super m> continuation) {
        return ((FileTool$saveToFile$4) create(b10, continuation)).invokeSuspend(m.f33901a);
    }
}
