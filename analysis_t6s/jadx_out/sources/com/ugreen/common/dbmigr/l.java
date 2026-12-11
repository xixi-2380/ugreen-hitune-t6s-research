package com.ugreen.common.dbmigr;

import androidx.compose.foundation.text.o;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f27597a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f27598b;
    public int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f27599d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f27600e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f27601f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f27602g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f27603h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f27604i;
    public int j;
    public int k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f27605l;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return this.f27597a == lVar.f27597a && this.f27598b == lVar.f27598b && this.c == lVar.c && this.f27599d == lVar.f27599d && this.f27600e == lVar.f27600e && this.f27601f == lVar.f27601f && this.f27602g == lVar.f27602g && this.f27603h == lVar.f27603h && this.f27604i == lVar.f27604i && this.j == lVar.j && this.k == lVar.k && this.f27605l == lVar.f27605l;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f27605l) + o.c(this.k, o.c(this.j, o.c(this.f27604i, o.c(this.f27603h, o.c(this.f27602g, o.c(this.f27601f, o.c(this.f27600e, o.c(this.f27599d, o.c(this.c, o.c(this.f27598b, Integer.hashCode(this.f27597a) * 31, 31), 31), 31), 31), 31), 31), 31), 31), 31), 31);
    }

    public final String toString() {
        int i3 = this.f27597a;
        int i10 = this.f27598b;
        int i11 = this.c;
        int i12 = this.f27599d;
        int i13 = this.f27600e;
        int i14 = this.f27601f;
        int i15 = this.f27602g;
        int i16 = this.f27603h;
        int i17 = this.f27604i;
        int i18 = this.j;
        int i19 = this.k;
        int i20 = this.f27605l;
        StringBuilder sbL = androidx.media3.common.d.l(i3, i10, "RepairStats(devicesInserted=", ", devicesSkipped=", ", filesInserted=");
        androidx.media3.common.d.B(sbL, i11, ", filesSkipped=", i12, ", recordingsInserted=");
        androidx.media3.common.d.B(sbL, i13, ", recordingsSkipped=", i14, ", transcriptionsInserted=");
        androidx.media3.common.d.B(sbL, i15, ", transcriptionsSkipped=", i16, ", translationsInserted=");
        androidx.media3.common.d.B(sbL, i17, ", translationsSkipped=", i18, ", zeroDeviceFilesFixed=");
        return o.q(sbL, i19, ", zeroDeviceFilesFailed=", i20, ")");
    }
}
