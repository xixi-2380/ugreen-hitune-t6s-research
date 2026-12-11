package com.ugreen.download;

import androidx.compose.foundation.text.o;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.m;
import kotlinx.coroutines.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.download.FileTool$downToFile$2", f = "FileTool.kt", l = {}, m = "invokeSuspend")
final class FileTool$downToFile$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ String $key;
    final /* synthetic */ f $loadListener;
    final /* synthetic */ String $savePath;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FileTool$downToFile$2(f fVar, String str, String str2, Continuation<? super FileTool$downToFile$2> continuation) {
        super(2, continuation);
        this.$loadListener = fVar;
        this.$key = str;
        this.$savePath = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<m> create(Object obj, Continuation<?> continuation) {
        return new FileTool$downToFile$2(this.$loadListener, this.$key, this.$savePath, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        kotlin.f.b(obj);
        this.$loadListener.b(this.$key, new Throwable(o.C("mkdirs file [", this.$savePath, "]  error")));
        return m.f33901a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(B b10, Continuation<? super m> continuation) {
        return ((FileTool$downToFile$2) create(b10, continuation)).invokeSuspend(m.f33901a);
    }
}
