package com.ugreen.iot.viewModel;

import com.ugreen.data.EnvData;

/* JADX INFO: renamed from: com.ugreen.iot.viewModel.u, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class C1636u extends AbstractC1637v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final EnvData f29269a;

    public C1636u(EnvData env) {
        kotlin.jvm.internal.h.g(env, "env");
        this.f29269a = env;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1636u) && kotlin.jvm.internal.h.b(this.f29269a, ((C1636u) obj).f29269a);
    }

    public final int hashCode() {
        return this.f29269a.hashCode();
    }

    public final String toString() {
        return "SwitchSuccess(env=" + this.f29269a + ")";
    }
}
