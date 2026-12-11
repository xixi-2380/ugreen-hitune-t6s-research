package com.ugreen.iot.viewModel;

/* JADX INFO: renamed from: com.ugreen.iot.viewModel.s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class C1634s extends androidx.p011lifecycle.i0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final androidx.p011lifecycle.b0 f29265b;

    public C1634s(androidx.p011lifecycle.b0 savedStateHandle) {
        kotlin.jvm.internal.h.g(savedStateHandle, "savedStateHandle");
        this.f29265b = savedStateHandle;
    }

    public final boolean i() {
        Boolean bool = (Boolean) this.f29265b.b("key_is_edit_mode");
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }
}
