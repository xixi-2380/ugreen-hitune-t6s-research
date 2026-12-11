package com.ugreen.webview.bridge;

import Wb.c;
import com.ugreen.webview.ArgBean;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.h;
import kotlin.m;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001b\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u0018\u0010\n\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u0002H\u0096@¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/ugreen/webview/bridge/DataManagerBridge;", "Lcom/ugreen/webview/bridge/BaseDataManagerBridge;", "Lcom/ugreen/webview/ArgBean;", "Lkotlin/Function1;", "", "Lkotlin/m;", "postToWeb", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "event", "onReceive", "(Lcom/ugreen/webview/ArgBean;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "webView_domesticRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class DataManagerBridge extends BaseDataManagerBridge<ArgBean> {

    /* JADX INFO: renamed from: com.ugreen.webview.bridge.DataManagerBridge$onReceive$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @c(c = "com.ugreen.webview.bridge.DataManagerBridge", f = "DataManagerBridge.kt", l = {29, 33}, m = "onReceive")
    public static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return DataManagerBridge.this.onReceive2((ArgBean) null, (Continuation<? super m>) this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DataManagerBridge(Function1 postToWeb) {
        super(postToWeb);
        h.g(postToWeb, "postToWeb");
    }

    @Override // com.ugreen.webview.bridge.BaseDataManagerBridge
    public /* bridge */ /* synthetic */ Object onReceive(ArgBean argBean, Continuation continuation) {
        return onReceive2(argBean, (Continuation<? super m>) continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0081, code lost:
    
        if (r14 == r1) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x009a, code lost:
    
        if (r14 == r1) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x009c, code lost:
    
        return r1;
     */
    /* JADX INFO: renamed from: onReceive, reason: avoid collision after fix types in other method */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object onReceive2(com.ugreen.webview.ArgBean r13, kotlin.coroutines.Continuation<? super kotlin.m> r14) throws com.ugreen.common.exce.AppException {
        /*
            r12 = this;
            boolean r0 = r14 instanceof com.ugreen.webview.bridge.DataManagerBridge.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r14
            com.ugreen.webview.bridge.DataManagerBridge$onReceive$1 r0 = (com.ugreen.webview.bridge.DataManagerBridge.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.ugreen.webview.bridge.DataManagerBridge$onReceive$1 r0 = new com.ugreen.webview.bridge.DataManagerBridge$onReceive$1
            r0.<init>(r14)
        L18:
            java.lang.Object r14 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L37
            if (r2 == r4) goto L2f
            if (r2 != r3) goto L27
            goto L2f
        L27:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r14 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r14)
            throw r13
        L2f:
            java.lang.Object r13 = r0.L$0
            com.ugreen.webview.DBRequest r13 = (com.ugreen.webview.DBRequest) r13
            kotlin.f.b(r14)
            goto L84
        L37:
            kotlin.f.b(r14)
            java.lang.String r14 = r13.getType()
            java.lang.String r2 = "recording-db-operation"
            boolean r14 = kotlin.jvm.internal.h.b(r14, r2)
            if (r14 == 0) goto Lbe
            com.ugreen.webview.DBRequest r13 = r13.getData()
            java.lang.String r14 = r13.getOperation()
            java.lang.String r2 = "init"
            boolean r14 = kotlin.jvm.internal.h.b(r14, r2)
            if (r14 == 0) goto L69
            com.ugreen.webview.DBResponseData r5 = new com.ugreen.webview.DBResponseData
            java.lang.String r6 = r13.getRequestId()
            r10 = 14
            r11 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r5.<init>(r6, r7, r8, r9, r10, r11)
            r12.toResultWeb(r5)
            goto Lbe
        L69:
            java.lang.String r14 = r13.getTable()
            java.lang.String r2 = "recordings"
            boolean r2 = kotlin.jvm.internal.h.b(r14, r2)
            if (r2 == 0) goto L86
            com.ugreen.webview.bridge.RecordOperation r14 = r12.getRecordOperation()
            r0.L$0 = r13
            r0.label = r4
            java.lang.Object r14 = r14.onOperation(r13, r0)
            if (r14 != r1) goto L84
            goto L9c
        L84:
            r4 = r14
            goto L9d
        L86:
            java.lang.String r2 = "translation"
            boolean r14 = kotlin.jvm.internal.h.b(r14, r2)
            if (r14 == 0) goto Lae
            com.ugreen.webview.bridge.TranslationOperation r14 = r12.getTranslationOperation()
            r0.L$0 = r13
            r0.label = r3
            java.lang.Object r14 = r14.onOperation(r13, r0)
            if (r14 != r1) goto L84
        L9c:
            return r1
        L9d:
            com.ugreen.webview.DBResponseData r0 = new com.ugreen.webview.DBResponseData
            java.lang.String r1 = r13.getRequestId()
            r5 = 6
            r6 = 0
            r2 = 0
            r3 = 0
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r12.toResultWeb(r0)
            goto Lbe
        Lae:
            com.ugreen.common.exce.AppException r14 = new com.ugreen.common.exce.AppException
            java.lang.String r13 = r13.getTable()
            java.lang.String r0 = "不支持的表名："
            java.lang.String r13 = D0.c.k(r0, r13)
            r14.<init>(r13)
            throw r14
        Lbe:
            kotlin.m r13 = kotlin.m.f33901a
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ugreen.webview.bridge.DataManagerBridge.onReceive2(com.ugreen.webview.ArgBean, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
