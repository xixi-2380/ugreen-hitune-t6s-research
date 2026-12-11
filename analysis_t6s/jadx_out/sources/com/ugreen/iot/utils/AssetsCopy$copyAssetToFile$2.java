package com.ugreen.iot.utils;

import android.content.res.AssetManager;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "", "<anonymous>", "(Lkotlinx/coroutines/B;)Ljava/lang/String;"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.iot.utils.AssetsCopy$copyAssetToFile$2", f = "AssetsCopy.kt", l = {}, m = "invokeSuspend")
final class AssetsCopy$copyAssetToFile$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ String $assetPath;
    final /* synthetic */ String $destinationPath;
    int label;
    final /* synthetic */ d this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AssetsCopy$copyAssetToFile$2(d dVar, String str, String str2, Continuation<? super AssetsCopy$copyAssetToFile$2> continuation) {
        super(2, continuation);
        this.this$0 = dVar;
        this.$destinationPath = str;
        this.$assetPath = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        return new AssetsCopy$copyAssetToFile$2(this.this$0, this.$destinationPath, this.$assetPath, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        kotlin.f.b(obj);
        AssetManager assets = this.this$0.f29077a.getAssets();
        File file = new File(this.$destinationPath);
        if (file.exists()) {
            return null;
        }
        try {
            InputStream inputStreamOpen = assets.open(this.$assetPath);
            kotlin.jvm.internal.h.f(inputStreamOpen, "open(...)");
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            byte[] bArr = new byte[1024];
            while (true) {
                int i3 = inputStreamOpen.read(bArr);
                if (i3 == -1) {
                    fileOutputStream.flush();
                    fileOutputStream.close();
                    inputStreamOpen.close();
                    return file.getAbsolutePath();
                }
                fileOutputStream.write(bArr, 0, i3);
            }
        } catch (IOException e10) {
            e10.printStackTrace();
            return null;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(B b10, Continuation<? super String> continuation) {
        return ((AssetsCopy$copyAssetToFile$2) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
    }
}
