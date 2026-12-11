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
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.download.DownLoadManager$downLoad$2", f = "DownLoadManager.kt", l = {61}, m = "invokeSuspend")
final class DownLoadManager$downLoad$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ String $eTag;
    final /* synthetic */ String $expectedMd5;
    final /* synthetic */ long $expectedSize;
    final /* synthetic */ f $loadListener;
    final /* synthetic */ boolean $reDownload;
    final /* synthetic */ String $saveName;
    final /* synthetic */ String $savePath;
    final /* synthetic */ String $tag;
    final /* synthetic */ String $url;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DownLoadManager$downLoad$2(String str, String str2, String str3, String str4, boolean z10, String str5, String str6, long j, f fVar, Continuation<? super DownLoadManager$downLoad$2> continuation) {
        super(2, continuation);
        this.$tag = str;
        this.$url = str2;
        this.$savePath = str3;
        this.$saveName = str4;
        this.$reDownload = z10;
        this.$eTag = str5;
        this.$expectedMd5 = str6;
        this.$expectedSize = j;
        this.$loadListener = fVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<m> create(Object obj, Continuation<?> continuation) {
        DownLoadManager$downLoad$2 downLoadManager$downLoad$2 = new DownLoadManager$downLoad$2(this.$tag, this.$url, this.$savePath, this.$saveName, this.$reDownload, this.$eTag, this.$expectedMd5, this.$expectedSize, this.$loadListener, continuation);
        downLoadManager$downLoad$2.L$0 = obj;
        return downLoadManager$downLoad$2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i3 = this.label;
        if (i3 == 0) {
            kotlin.f.b(obj);
            B b10 = (B) this.L$0;
            a aVar = a.f28198a;
            String str = this.$tag;
            String str2 = this.$url;
            String str3 = this.$savePath;
            String str4 = this.$saveName;
            boolean z10 = this.$reDownload;
            String str5 = this.$eTag;
            String str6 = this.$expectedMd5;
            long j = this.$expectedSize;
            f fVar = this.$loadListener;
            this.label = 1;
            if (a.a(aVar, str, str2, str3, str4, z10, str5, str6, j, fVar, b10, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.f.b(obj);
        }
        return m.f33901a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(B b10, Continuation<? super m> continuation) {
        return ((DownLoadManager$downLoad$2) create(b10, continuation)).invokeSuspend(m.f33901a);
    }
}
