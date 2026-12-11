package com.ugreen.unisdk.h6magic.jl.operate;

import android.content.Context;
import android.graphics.Bitmap;
import com.bumptech.glide.i;
import com.bumptech.glide.l;
import com.bumptech.glide.load.resource.bitmap.D;
import com.bumptech.glide.load.resource.bitmap.h;
import com.tencent.mars.xlog.Log;
import java.io.File;
import java.io.FileOutputStream;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.m;
import kotlinx.coroutines.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "", "<anonymous>", "(Lkotlinx/coroutines/B;)Ljava/lang/String;"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.unisdk.h6magic.jl.operate.AdvancedGifProcessor$executeFrameProcessing$2", f = "GifFrameProcessor.kt", l = {}, m = "invokeSuspend")
final class AdvancedGifProcessor$executeFrameProcessing$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ b $callback;
    final /* synthetic */ Context $context;
    final /* synthetic */ String $gifPath;
    final /* synthetic */ int $targetHeight;
    final /* synthetic */ String $targetPath;
    final /* synthetic */ int $targetWidth;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdvancedGifProcessor$executeFrameProcessing$2(int i3, int i10, Context context, String str, b bVar, String str2, Continuation<? super AdvancedGifProcessor$executeFrameProcessing$2> continuation) {
        super(2, continuation);
        this.$targetWidth = i3;
        this.$targetHeight = i10;
        this.$context = context;
        this.$gifPath = str;
        this.$callback = bVar;
        this.$targetPath = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<m> create(Object obj, Continuation<?> continuation) {
        return new AdvancedGifProcessor$executeFrameProcessing$2(this.$targetWidth, this.$targetHeight, this.$context, this.$gifPath, this.$callback, this.$targetPath, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        kotlin.f.b(obj);
        int i3 = this.$targetWidth;
        int i10 = this.$targetHeight;
        boolean z10 = true;
        if (1 > i3 || i3 >= 4097 || 1 > i10 || i10 >= 4097) {
            throw new IllegalArgumentException("尺寸需在1-4096px之间");
        }
        try {
            Context context = this.$context;
            l lVarF = com.bumptech.glide.b.b(context).f(context);
            lVarF.getClass();
            i iVarZ = new i(lVarF.f19305a, lVarF, Bitmap.class, lVarF.f19306b).b(l.k).z(new File(this.$gifPath));
            com.bumptech.glide.request.f fVar = (com.bumptech.glide.request.f) new com.bumptech.glide.request.f().m(D.f19511d, 0L);
            int i11 = this.$targetWidth;
            int i12 = 4096;
            if (i11 > 4096) {
                i11 = 4096;
            }
            int i13 = this.$targetHeight;
            if (i13 <= 4096) {
                i12 = i13;
            }
            i iVarB = iVarZ.b(((com.bumptech.glide.request.f) ((com.bumptech.glide.request.f) fVar.i(i11, i12)).p(new h(), true)).e(com.bumptech.glide.load.engine.l.f19449d));
            iVarB.getClass();
            com.bumptech.glide.request.e eVar = new com.bumptech.glide.request.e();
            iVarB.y(eVar, eVar, iVarB, p071f2.f.f30296b);
            ((com.ugreen.unisdk.h6magic.utlis.d) this.$callback).getClass();
            boolean z11 = com.ugreen.common.l.f27667a;
            Log.e("FatFileHelper", "生成预览图 onProgress: 30");
            Bitmap bitmap = (Bitmap) eVar.get();
            if (bitmap != null) {
                String str = this.$targetPath;
                b bVar = this.$callback;
                try {
                    File parentFile = new File(str).getParentFile();
                    if (parentFile != null) {
                        if (parentFile.exists()) {
                            parentFile = null;
                        }
                        if (parentFile != null) {
                            parentFile.mkdirs();
                        }
                    }
                    FileOutputStream fileOutputStream = new FileOutputStream(str);
                    try {
                        bitmap.compress(bitmap.hasAlpha() ? Bitmap.CompressFormat.PNG : Bitmap.CompressFormat.JPEG, 100, fileOutputStream);
                        fileOutputStream.close();
                        if (!bitmap.isRecycled()) {
                            bitmap.recycle();
                        }
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            R5.a.k(fileOutputStream, th);
                            throw th2;
                        }
                    }
                } catch (Exception unused) {
                    if (!bitmap.isRecycled()) {
                        bitmap.recycle();
                    }
                    z10 = false;
                } catch (Throwable th3) {
                    if (!bitmap.isRecycled()) {
                        bitmap.recycle();
                    }
                    throw th3;
                }
                ((com.ugreen.unisdk.h6magic.utlis.d) bVar).getClass();
                boolean z12 = com.ugreen.common.l.f27667a;
                Log.e("FatFileHelper", "生成预览图 onProgress: 90");
                if (!z10) {
                    throw new IllegalStateException("文件保存失败");
                }
                if (str != null) {
                    return str;
                }
            }
            throw new NullPointerException("Bitmap为空");
        } catch (Exception e10) {
            throw new RuntimeException(D0.c.k("GIF解码失败: ", e10.getMessage()));
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(B b10, Continuation<? super String> continuation) {
        return ((AdvancedGifProcessor$executeFrameProcessing$2) create(b10, continuation)).invokeSuspend(m.f33901a);
    }
}
