package com.ugreen.iot.mimi.data;

import com.jieli.lib.gif.GifError;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@Wb.c(c = "com.ugreen.iot.mimi.data.RemoteMimiIdentityDataSource", f = "RemoteMimiIdentityDataSource.kt", l = {GifError.ERR_D_NOT_ENOUGH_MEM, 118}, m = "saveBinding")
final class RemoteMimiIdentityDataSource$saveBinding$1 extends ContinuationImpl {
    long J$0;
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ i this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RemoteMimiIdentityDataSource$saveBinding$1(i iVar, Continuation<? super RemoteMimiIdentityDataSource$saveBinding$1> continuation) {
        super(continuation);
        this.this$0 = iVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.k(null, null, null, null, null, this);
    }
}
