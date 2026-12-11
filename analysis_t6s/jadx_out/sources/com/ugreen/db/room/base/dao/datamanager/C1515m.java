package com.ugreen.db.room.base.dao.datamanager;

/* JADX INFO: renamed from: com.ugreen.db.room.base.dao.datamanager.m, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class C1515m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f27950a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f27951b;

    public C1515m(long j, int i3) {
        this.f27950a = j;
        this.f27951b = i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1515m)) {
            return false;
        }
        C1515m c1515m = (C1515m) obj;
        return this.f27950a == c1515m.f27950a && this.f27951b == c1515m.f27951b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f27951b) + (Long.hashCode(this.f27950a) * 31);
    }

    public final String toString() {
        return "DeviceFileCount(device_id=" + this.f27950a + ", count=" + this.f27951b + ")";
    }
}
