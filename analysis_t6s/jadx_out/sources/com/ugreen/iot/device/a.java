package com.ugreen.iot.device;

import com.ugreen.data.DeviceBean;
import java.util.ArrayList;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f28396a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final DeviceBean f28397b;
    public final ArrayList c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f28398d;

    public a(long j, DeviceBean device, ArrayList arrayList, boolean z10) {
        h.g(device, "device");
        this.f28396a = j;
        this.f28397b = device;
        this.c = arrayList;
        this.f28398d = z10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f28396a == aVar.f28396a && h.b(this.f28397b, aVar.f28397b) && this.c.equals(aVar.c) && this.f28398d == aVar.f28398d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f28398d) + ((this.c.hashCode() + ((this.f28397b.hashCode() + (Long.hashCode(this.f28396a) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "PendingAttempt(id=" + this.f28396a + ", device=" + this.f28397b + ", identityValues=" + this.c + ", addToFront=" + this.f28398d + ")";
    }
}
