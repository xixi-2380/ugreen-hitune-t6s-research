package com.ugreen.iot.viewModel;

import com.ugreen.data.DeviceBean;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class A0 extends B0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final DeviceBean f29100a;

    public A0(DeviceBean deviceBean) {
        this.f29100a = deviceBean;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof A0) && kotlin.jvm.internal.h.b(this.f29100a, ((A0) obj).f29100a);
    }

    public final int hashCode() {
        return this.f29100a.hashCode();
    }

    public final String toString() {
        return "ToLocalDeviceSetup(device=" + this.f29100a + ")";
    }
}
