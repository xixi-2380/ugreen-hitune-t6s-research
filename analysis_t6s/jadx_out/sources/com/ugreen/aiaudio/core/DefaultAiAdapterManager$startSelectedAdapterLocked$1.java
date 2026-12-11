package com.ugreen.aiaudio.core;

import com.ugreen.aiaudio.contract.InterfaceC1475w;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import okhttp3.internal.http.HttpStatusCodesKt;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@Wb.c(c = "com.ugreen.aiaudio.core.DefaultAiAdapterManager", f = "DefaultAiAdapterManager.kt", l = {366, 369, 370, 373, 376, 377, 387, HttpStatusCodesKt.HTTP_REQ_TOO_LONG, HttpStatusCodesKt.HTTP_UNSUPPORTED_MEDIA_TYPE}, m = "startSelectedAdapterLocked")
final class DefaultAiAdapterManager$startSelectedAdapterLocked$1<E extends InterfaceC1475w> extends ContinuationImpl {
    int I$0;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ h this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DefaultAiAdapterManager$startSelectedAdapterLocked$1(h hVar, Continuation<? super DefaultAiAdapterManager$startSelectedAdapterLocked$1> continuation) {
        super(continuation);
        this.this$0 = hVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.t(null, null, null, null, this);
    }
}
