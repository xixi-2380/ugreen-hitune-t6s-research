package com.ugreen.rnmodule.communication;

import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReadableMap;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.m;
import kotlinx.coroutines.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/B;", "Lkotlin/m;", "<anonymous>", "(Lkotlinx/coroutines/B;)V"}, k = 3, mv = {2, 1, 0})
@Wb.c(c = "com.ugreen.rnmodule.communication.UGRNHttpBridge$httpRequest$1$2", f = "UGRNHttpBridge.kt", l = {99, 100, 101, 102}, m = "invokeSuspend")
public final class UGRNHttpBridge$httpRequest$1$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ ReadableMap $headers;
    final /* synthetic */ String $method;
    final /* synthetic */ ReadableMap $params;
    final /* synthetic */ Promise $promise;
    final /* synthetic */ String $url;
    int label;
    final /* synthetic */ UGRNHttpBridge this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UGRNHttpBridge$httpRequest$1$2(String str, UGRNHttpBridge uGRNHttpBridge, String str2, ReadableMap readableMap, ReadableMap readableMap2, Promise promise, Continuation<? super UGRNHttpBridge$httpRequest$1$2> continuation) {
        super(2, continuation);
        this.$method = str;
        this.this$0 = uGRNHttpBridge;
        this.$url = str2;
        this.$params = readableMap;
        this.$headers = readableMap2;
        this.$promise = promise;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<m> create(Object obj, Continuation<?> continuation) {
        return new UGRNHttpBridge$httpRequest$1$2(this.$method, this.this$0, this.$url, this.$params, this.$headers, this.$promise, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:48:0x00cf, code lost:
    
        if (r10 == r1) goto L49;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            Method dump skipped, instruction units count: 276
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ugreen.rnmodule.communication.UGRNHttpBridge$httpRequest$1$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(B b10, Continuation<? super m> continuation) {
        return ((UGRNHttpBridge$httpRequest$1$2) create(b10, continuation)).invokeSuspend(m.f33901a);
    }
}
