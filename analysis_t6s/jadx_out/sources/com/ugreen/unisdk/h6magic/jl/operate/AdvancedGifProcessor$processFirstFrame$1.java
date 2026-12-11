package com.ugreen.unisdk.h6magic.jl.operate;

import android.content.Context;
import com.tencent.mars.xlog.Log;
import com.ugreen.common.l;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.h;
import kotlin.m;
import kotlinx.coroutines.B;
import kotlinx.coroutines.D;
import kotlinx.coroutines.L;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.unisdk.h6magic.jl.operate.AdvancedGifProcessor$processFirstFrame$1", f = "GifFrameProcessor.kt", l = {43}, m = "invokeSuspend")
final class AdvancedGifProcessor$processFirstFrame$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ b $callback;
    final /* synthetic */ Context $context;
    final /* synthetic */ String $gifPath;
    final /* synthetic */ int $targetHeight;
    final /* synthetic */ String $targetPath;
    final /* synthetic */ int $targetWidth;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdvancedGifProcessor$processFirstFrame$1(b bVar, Context context, String str, String str2, int i3, int i10, Continuation<? super AdvancedGifProcessor$processFirstFrame$1> continuation) {
        super(2, continuation);
        this.$callback = bVar;
        this.$context = context;
        this.$gifPath = str;
        this.$targetPath = str2;
        this.$targetWidth = i3;
        this.$targetHeight = i10;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<m> create(Object obj, Continuation<?> continuation) {
        return new AdvancedGifProcessor$processFirstFrame$1(this.$callback, this.$context, this.$gifPath, this.$targetPath, this.$targetWidth, this.$targetHeight, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.label;
        try {
            if (i3 == 0) {
                kotlin.f.b(obj);
                ((com.ugreen.unisdk.h6magic.utlis.d) this.$callback).getClass();
                boolean z10 = l.f27667a;
                Log.e("FatFileHelper", "生成预览图 onStart");
                Zc.d dVar = L.f35055b;
                AdvancedGifProcessor$processFirstFrame$1$resultPath$1 advancedGifProcessor$processFirstFrame$1$resultPath$1 = new AdvancedGifProcessor$processFirstFrame$1$resultPath$1(this.$context, this.$gifPath, this.$targetPath, this.$targetWidth, this.$targetHeight, this.$callback, null);
                this.label = 1;
                obj = D.N(dVar, advancedGifProcessor$processFirstFrame$1$resultPath$1, this);
                if (obj == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.f.b(obj);
            }
            ((com.ugreen.unisdk.h6magic.utlis.d) this.$callback).a((String) obj);
        } catch (Exception e10) {
            ((com.ugreen.unisdk.h6magic.utlis.d) this.$callback).getClass();
            String log = "生成预览图 onFailure: " + e10.getMessage();
            h.g(log, "log");
            boolean z11 = l.f27667a;
            Log.e("FatFileHelper", log);
        }
        return m.f33901a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(B b10, Continuation<? super m> continuation) {
        return ((AdvancedGifProcessor$processFirstFrame$1) create(b10, continuation)).invokeSuspend(m.f33901a);
    }
}
