package com.ugreen.db.room.base.dao.datamanager;

/* JADX INFO: renamed from: com.ugreen.db.room.base.dao.datamanager.s, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class C1520s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f27969a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f27970b;

    public C1520s(long j, long j2) {
        this.f27969a = j;
        this.f27970b = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1520s)) {
            return false;
        }
        C1520s c1520s = (C1520s) obj;
        return this.f27969a == c1520s.f27969a && this.f27970b == c1520s.f27970b;
    }

    public final int hashCode() {
        return Long.hashCode(this.f27970b) + (Long.hashCode(this.f27969a) * 31);
    }

    public final String toString() {
        return D0.c.n(androidx.compose.foundation.text.o.v(this.f27969a, "LegacyAiRecordingCandidate(recordingId=", ", deviceId="), ")", this.f27970b);
    }
}
