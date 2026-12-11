package com.google.common.util.concurrent;

import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
final class TrustedListenableFutureTask$TrustedFutureInterruptibleTask extends InterruptibleTask<Object> {
    private final Callable<Object> callable;
    final /* synthetic */ V this$0;

    public TrustedListenableFutureTask$TrustedFutureInterruptibleTask(V v3, Callable<Object> callable) {
        callable.getClass();
        this.callable = callable;
    }

    @Override // com.google.common.util.concurrent.InterruptibleTask
    public void afterRanInterruptiblyFailure(Throwable th) {
        throw null;
    }

    @Override // com.google.common.util.concurrent.InterruptibleTask
    public void afterRanInterruptiblySuccess(Object obj) {
        throw null;
    }

    @Override // com.google.common.util.concurrent.InterruptibleTask
    public final boolean isDone() {
        throw null;
    }

    @Override // com.google.common.util.concurrent.InterruptibleTask
    public Object runInterruptibly() throws Exception {
        return this.callable.call();
    }

    @Override // com.google.common.util.concurrent.InterruptibleTask
    public String toPendingString() {
        return this.callable.toString();
    }
}
