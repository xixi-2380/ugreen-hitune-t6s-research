package com.ugreen.care.repo.download;

import com.google.android.exoplayer2.P;
import com.ugreen.care.domain.repo.i;
import com.ugreen.rnmodule.ear.controller.z;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.f;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.h;
import kotlin.m;
import kotlinx.coroutines.B;
import p281x9.k;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.care.repo.download.CommonDownloadManager$startDownload$1$downloadListener$1$onUpdate$1", f = "CommonDownloadManager.kt", l = {}, m = "invokeSuspend")
final class CommonDownloadManager$startDownload$1$downloadListener$1$onUpdate$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ long $count;
    final /* synthetic */ i $listener;
    final /* synthetic */ int $progress;
    final /* synthetic */ long $read;
    final /* synthetic */ String $requestId;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommonDownloadManager$startDownload$1$downloadListener$1$onUpdate$1(i iVar, String str, int i3, long j, long j2, Continuation<? super CommonDownloadManager$startDownload$1$downloadListener$1$onUpdate$1> continuation) {
        super(2, continuation);
        this.$listener = iVar;
        this.$requestId = str;
        this.$progress = i3;
        this.$read = j;
        this.$count = j2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<m> create(Object obj, Continuation<?> continuation) {
        return new CommonDownloadManager$startDownload$1$downloadListener$1$onUpdate$1(this.$listener, this.$requestId, this.$progress, this.$read, this.$count, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        f.b(obj);
        i iVar = this.$listener;
        String requestId = this.$requestId;
        int i3 = this.$progress;
        long j = this.$read;
        long j2 = this.$count;
        P p3 = (P) iVar;
        p3.getClass();
        h.g(requestId, "requestId");
        z zVar = (z) p3.f20693b;
        ConcurrentHashMap concurrentHashMap = zVar.f29587d;
        ConcurrentHashMap concurrentHashMap2 = zVar.c;
        Integer num = (Integer) concurrentHashMap.get(requestId);
        int iIntValue = num != null ? num.intValue() : 0;
        int iMax = Math.max(i3, iIntValue);
        long jCurrentTimeMillis = System.currentTimeMillis();
        Long l3 = (Long) concurrentHashMap2.get(requestId);
        long jLongValue = l3 != null ? l3.longValue() : 0L;
        if (iMax > iIntValue && (iMax >= 100 || jCurrentTimeMillis - jLongValue >= 1000)) {
            concurrentHashMap2.put(requestId, Long.valueOf(jCurrentTimeMillis));
            zVar.f29587d.put(requestId, Integer.valueOf(iMax));
            z.f("onProgress: requestId=" + requestId + ", finalProgress=" + iMax + "% (progress=" + i3 + "%, lastSentProgress=" + iIntValue + ")");
            z.b((z) p3.f20693b, requestId, j2, j, k.c, "onProgress");
        }
        return m.f33901a;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(B b10, Continuation<? super m> continuation) {
        return ((CommonDownloadManager$startDownload$1$downloadListener$1$onUpdate$1) create(b10, continuation)).invokeSuspend(m.f33901a);
    }
}
