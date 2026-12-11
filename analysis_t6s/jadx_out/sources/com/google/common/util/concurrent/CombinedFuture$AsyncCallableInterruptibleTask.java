package com.google.common.util.concurrent;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
final class CombinedFuture$AsyncCallableInterruptibleTask extends CombinedFuture$CombinedFutureInterruptibleTask<N> {
    private final r callable;
    final /* synthetic */ x this$0;

    public CombinedFuture$AsyncCallableInterruptibleTask(x xVar, r rVar, Executor executor) {
        super(xVar, executor);
        rVar.getClass();
    }

    @Override // com.google.common.util.concurrent.InterruptibleTask
    public String toPendingString() {
        throw null;
    }

    @Override // com.google.common.util.concurrent.InterruptibleTask
    public N runInterruptibly() throws Exception {
        throw null;
    }

    @Override // com.google.common.util.concurrent.CombinedFuture$CombinedFutureInterruptibleTask
    public void setValue(N n6) {
        throw null;
    }
}
