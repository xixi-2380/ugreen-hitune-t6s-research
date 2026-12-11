package com.ugreen.aiaudio.core;

import kotlin.Metadata;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final /* synthetic */ class DefaultOperationResourceScope$callbackGate$1 extends FunctionReferenceImpl implements p051dc.a {
    public DefaultOperationResourceScope$callbackGate$1(Object obj) {
        super(0, obj, o.class, "isActive", "isActive()Z", 0);
    }

    @Override // p051dc.a
    public final Boolean invoke() {
        return Boolean.valueOf(((o) this.receiver).f27145f.get());
    }
}
