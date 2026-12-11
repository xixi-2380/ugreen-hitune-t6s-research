package com.ugreen.iot.viewModel;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class W extends androidx.p011lifecycle.i0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final androidx.p011lifecycle.b0 f29188b;

    public W(androidx.p011lifecycle.b0 savedStateHandle) {
        kotlin.jvm.internal.h.g(savedStateHandle, "savedStateHandle");
        this.f29188b = savedStateHandle;
    }

    public final int i() {
        Integer num = (Integer) this.f29188b.b("key_position");
        if (num != null) {
            return num.intValue();
        }
        return -1;
    }
}
