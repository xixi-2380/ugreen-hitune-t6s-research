package com.ugreen.db.room.base.dao.datamanager;

/* JADX INFO: renamed from: com.ugreen.db.room.base.dao.datamanager.x, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class C1525x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f28003a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f28004b;

    public C1525x(int i3, long j) {
        this.f28003a = i3;
        this.f28004b = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1525x)) {
            return false;
        }
        C1525x c1525x = (C1525x) obj;
        return this.f28003a == c1525x.f28003a && this.f28004b == c1525x.f28004b;
    }

    public final int hashCode() {
        return Long.hashCode(this.f28004b) + (Integer.hashCode(this.f28003a) * 31);
    }

    public final String toString() {
        return "RecordingStats(totalCount=" + this.f28003a + ", totalSize=" + this.f28004b + ")";
    }
}
