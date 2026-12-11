package com.ugreen.common.dbmigr;

import com.alibaba.fastjson.asm.Opcodes;
import com.aliyun.alink.linksdk.alcs.coap.AlcsCoAPConstant;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@Wb.c(c = "com.ugreen.common.dbmigr.DatabaseMigration", f = "DatabaseMigration.kt", l = {Opcodes.LCMP, Opcodes.DCMPL, Opcodes.IFEQ, 175, AlcsCoAPConstant.MessageFormat.RESPONSE_CODE_UPPER_BOUND, 208}, m = "insertRecordingFromH5")
final class DatabaseMigration$insertRecordingFromH5$1 extends ContinuationImpl {
    int I$0;
    long J$0;
    long J$1;
    long J$2;
    long J$3;
    Object L$0;
    Object L$1;
    Object L$10;
    Object L$11;
    Object L$12;
    Object L$13;
    Object L$14;
    Object L$15;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    Object L$8;
    Object L$9;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ d this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DatabaseMigration$insertRecordingFromH5$1(d dVar, Continuation<? super DatabaseMigration$insertRecordingFromH5$1> continuation) {
        super(continuation);
        this.this$0 = dVar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.a(null, null, null, null, this);
    }
}
