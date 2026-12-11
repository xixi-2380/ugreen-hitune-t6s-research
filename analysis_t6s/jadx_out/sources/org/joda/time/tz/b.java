package org.joda.time.tz;

import org.joda.time.chrono.ISOChronology;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final char f36906a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f36907b;
    public final int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f36908d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f36909e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f36910f;

    public b(char c, int i3, int i10, int i11, boolean z10, int i12) {
        if (c != 'u' && c != 'w' && c != 's') {
            throw new IllegalArgumentException("Unknown mode: " + c);
        }
        this.f36906a = c;
        this.f36907b = i3;
        this.c = i10;
        this.f36908d = i11;
        this.f36909e = z10;
        this.f36910f = i12;
    }

    public final long a(ISOChronology iSOChronology, long j) {
        int i3 = this.c;
        if (i3 >= 0) {
            return iSOChronology.dayOfMonth().set(j, i3);
        }
        return iSOChronology.dayOfMonth().add(iSOChronology.monthOfYear().add(iSOChronology.dayOfMonth().set(j, 1), 1), i3);
    }

    public final long b(ISOChronology iSOChronology, long j) {
        try {
            return a(iSOChronology, j);
        } catch (IllegalArgumentException e10) {
            if (this.f36907b != 2 || this.c != 29) {
                throw e10;
            }
            while (!iSOChronology.year().isLeap(j)) {
                j = iSOChronology.year().add(j, 1);
            }
            return a(iSOChronology, j);
        }
    }

    public final long c(ISOChronology iSOChronology, long j) {
        try {
            return a(iSOChronology, j);
        } catch (IllegalArgumentException e10) {
            if (this.f36907b != 2 || this.c != 29) {
                throw e10;
            }
            while (!iSOChronology.year().isLeap(j)) {
                j = iSOChronology.year().add(j, -1);
            }
            return a(iSOChronology, j);
        }
    }

    public final long d(ISOChronology iSOChronology, long j) {
        int i3 = this.f36908d - iSOChronology.dayOfWeek().get(j);
        if (i3 == 0) {
            return j;
        }
        if (this.f36909e) {
            if (i3 < 0) {
                i3 += 7;
            }
        } else if (i3 > 0) {
            i3 -= 7;
        }
        return iSOChronology.dayOfWeek().add(j, i3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof b) {
            b bVar = (b) obj;
            if (this.f36906a == bVar.f36906a && this.f36907b == bVar.f36907b && this.c == bVar.c && this.f36908d == bVar.f36908d && this.f36909e == bVar.f36909e && this.f36910f == bVar.f36910f) {
                return true;
            }
        }
        return false;
    }
}
