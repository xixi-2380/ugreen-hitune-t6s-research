package com.ugreen.iot.viewModel;

/* JADX INFO: renamed from: com.ugreen.iot.viewModel.i0, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class C1623i0 extends androidx.p011lifecycle.i0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final androidx.p011lifecycle.b0 f29239b;

    public C1623i0(androidx.p011lifecycle.b0 savedStateHandle) {
        kotlin.jvm.internal.h.g(savedStateHandle, "savedStateHandle");
        this.f29239b = savedStateHandle;
    }

    public final void i(boolean z10) {
        this.f29239b.d(Boolean.valueOf(z10), "key_has_started_scan");
    }
}
