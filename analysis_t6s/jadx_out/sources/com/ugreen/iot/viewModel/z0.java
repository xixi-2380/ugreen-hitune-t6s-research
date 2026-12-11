package com.ugreen.iot.viewModel;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class z0 extends B0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p008a9.b f29295a;

    public z0(p008a9.b device) {
        kotlin.jvm.internal.h.g(device, "device");
        this.f29295a = device;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof z0) && kotlin.jvm.internal.h.b(this.f29295a, ((z0) obj).f29295a);
    }

    public final int hashCode() {
        return this.f29295a.hashCode();
    }

    public final String toString() {
        return "ToIpcDeviceSetup(device=" + this.f29295a + ")";
    }
}
