package com.ugreen.webview.bridge;

import Wb.c;
import com.ugreen.webview.DBRequest;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH¦@¢\u0006\u0002\u0010\nJ\u0016\u0010\u000b\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0086@¢\u0006\u0002\u0010\f¨\u0006\r"}, d2 = {"Lcom/ugreen/webview/bridge/DBOperation;", "Lcom/ugreen/webview/bridge/IOperation;", "<init>", "()V", "onSubOperation", "", "request", "Lcom/ugreen/webview/DBRequest;", "jsonObject", "Lorg/json/JSONObject;", "(Lcom/ugreen/webview/DBRequest;Lorg/json/JSONObject;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onOperation", "(Lcom/ugreen/webview/DBRequest;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "webView_domesticRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public abstract class DBOperation implements IOperation {

    /* JADX INFO: renamed from: com.ugreen.webview.bridge.DBOperation$onOperation$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @c(c = "com.ugreen.webview.bridge.DBOperation", f = "DBOperation.kt", l = {22, 24, 26, 28, 30}, m = "onOperation")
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
            return DBOperation.this.onOperation(null, this);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:56:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00ba, code lost:
    
        if (r11 == r1) goto L65;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object onOperation(com.ugreen.webview.DBRequest r10, kotlin.coroutines.Continuation<java.lang.Object> r11) throws com.ugreen.common.exce.AppException {
        /*
            Method dump skipped, instruction units count: 236
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ugreen.webview.bridge.DBOperation.onOperation(com.ugreen.webview.DBRequest, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public abstract Object onSubOperation(DBRequest dBRequest, JSONObject jSONObject, Continuation<Object> continuation);
}
