package com.ugreen.common.dbmigr;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@Wb.c(c = "com.ugreen.common.dbmigr.WrongDatabaseRepair", f = "WrongDatabaseRepair.kt", l = {549, 557, 570}, m = "fixZeroDeviceIdFiles")
final class WrongDatabaseRepair$fixZeroDeviceIdFiles$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ m this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WrongDatabaseRepair$fixZeroDeviceIdFiles$1(m mVar, Continuation<? super WrongDatabaseRepair$fixZeroDeviceIdFiles$1> continuation) {
        super(continuation);
        this.this$0 = mVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        m mVar = this.this$0;
        m mVar2 = m.f27606a;
        return mVar.d(null, null, null, null, this);
    }
}
