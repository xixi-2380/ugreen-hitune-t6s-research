package com.ugreen.unisdk.h6magic.custom.ota;

import android.os.Handler;
import com.bumptech.glide.load.resource.bitmap.y;
import com.tencent.mars.xlog.Log;
import com.ugreen.common.l;
import com.ugreen.webview.refactor.k;
import com.yalantis.ucrop.view.CropImageView;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.h;
import kotlin.m;
import kotlinx.coroutines.B;
import kotlinx.coroutines.D;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.unisdk.h6magic.custom.ota.OTACmdOperate$updateProgress$1", f = "OTACmdOperate.kt", l = {329}, m = "invokeSuspend")
final class OTACmdOperate$updateProgress$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ b $callback;
    int label;
    final /* synthetic */ g this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OTACmdOperate$updateProgress$1(g gVar, b bVar, Continuation<? super OTACmdOperate$updateProgress$1> continuation) {
        super(2, continuation);
        this.this$0 = gVar;
        this.$callback = bVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invokeSuspend$lambda$0(b bVar, float f10) {
        if (bVar != null) {
            int i3 = (int) f10;
            String log = "OTA onProgress: " + i3;
            h.g(log, "log");
            boolean z10 = l.f27667a;
            Log.e("FatFileHelper", log);
            ((k) ((y) bVar).f19568b).invoke(Integer.valueOf(i3));
        }
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<m> create(Object obj, Continuation<?> continuation) {
        return new OTACmdOperate$updateProgress$1(this.this$0, this.$callback, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.label;
        if (i3 == 0) {
            kotlin.f.b(obj);
            this.label = 1;
            if (D.m(200L, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
        }
        final float fO = p000a.a.o((this.this$0.f29891e / this.this$0.f29890d) * 100, CropImageView.DEFAULT_ASPECT_RATIO, 100.0f);
        this.this$0.getClass();
        g.c("传输进度：" + fO + "%");
        Handler handler = this.this$0.f29894h;
        final b bVar = this.$callback;
        handler.post(new Runnable() { // from class: com.ugreen.unisdk.h6magic.custom.ota.f
            @Override // java.lang.Runnable
            public final void run() {
                OTACmdOperate$updateProgress$1.invokeSuspend$lambda$0(bVar, fO);
            }
        });
        return m.f33901a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(B b10, Continuation<? super m> continuation) {
        return ((OTACmdOperate$updateProgress$1) create(b10, continuation)).invokeSuspend(m.f33901a);
    }
}
