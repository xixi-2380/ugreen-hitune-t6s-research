package com.ugreen.iot.utils;

import com.tencent.mmkv.MMKV;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.B;
import kotlinx.coroutines.D;
import kotlinx.coroutines.L;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.iot.utils.AssetsCopy$Companion$copyWallpapersIfNeeded$1", f = "AssetsCopy.kt", l = {40}, m = "invokeSuspend")
final class AssetsCopy$Companion$copyWallpapersIfNeeded$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ d $assetCopier;
    final /* synthetic */ String $assetDirPath;
    final /* synthetic */ String $destinationDirPath;
    final /* synthetic */ MMKV $mmkv;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AssetsCopy$Companion$copyWallpapersIfNeeded$1(d dVar, String str, String str2, MMKV mmkv, Continuation<? super AssetsCopy$Companion$copyWallpapersIfNeeded$1> continuation) {
        super(2, continuation);
        this.$assetCopier = dVar;
        this.$assetDirPath = str;
        this.$destinationDirPath = str2;
        this.$mmkv = mmkv;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<kotlin.m> create(Object obj, Continuation<?> continuation) {
        return new AssetsCopy$Companion$copyWallpapersIfNeeded$1(this.$assetCopier, this.$assetDirPath, this.$destinationDirPath, this.$mmkv, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.label;
        if (i3 == 0) {
            kotlin.f.b(obj);
            d dVar = this.$assetCopier;
            String str = this.$assetDirPath;
            String str2 = this.$destinationDirPath;
            this.label = 1;
            dVar.getClass();
            if (D.N(L.f35055b, new AssetsCopy$copyAssetsDirectoryToInternalStorage$2(dVar, str, str2, null), this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
        }
        this.$mmkv.n("KEY_WALLPAPER_COPIED", true);
        return kotlin.m.f33901a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(B b10, Continuation<? super kotlin.m> continuation) {
        return ((AssetsCopy$Companion$copyWallpapersIfNeeded$1) create(b10, continuation)).invokeSuspend(kotlin.m.f33901a);
    }
}
