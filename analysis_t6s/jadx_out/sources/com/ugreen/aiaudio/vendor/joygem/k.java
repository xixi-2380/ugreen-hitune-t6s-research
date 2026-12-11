package com.ugreen.aiaudio.vendor.joygem;

import com.ugreen.aiaudio.contract.InterfaceC1450j;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f27309a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final InterfaceC1450j f27310b;
    public final List c;

    public k(List endpoints, InterfaceC1450j subscription, List jobs) {
        kotlin.jvm.internal.h.g(endpoints, "endpoints");
        kotlin.jvm.internal.h.g(subscription, "subscription");
        kotlin.jvm.internal.h.g(jobs, "jobs");
        this.f27309a = endpoints;
        this.f27310b = subscription;
        this.c = jobs;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return kotlin.jvm.internal.h.b(this.f27309a, kVar.f27309a) && kotlin.jvm.internal.h.b(this.f27310b, kVar.f27310b) && kotlin.jvm.internal.h.b(this.c, kVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.f27310b.hashCode() + (this.f27309a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "JoyGemDeviceLink(endpoints=" + this.f27309a + ", subscription=" + this.f27310b + ", jobs=" + this.c + ")";
    }
}
