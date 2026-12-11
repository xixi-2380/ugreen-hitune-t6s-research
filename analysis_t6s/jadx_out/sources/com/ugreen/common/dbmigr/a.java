package com.ugreen.common.dbmigr;

import androidx.compose.foundation.text.o;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f27563a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f27564b;
    public final int c;

    public a(int i3, int i10, int i11) {
        this.f27563a = i3;
        this.f27564b = i10;
        this.c = i11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f27563a == aVar.f27563a && this.f27564b == aVar.f27564b && this.c == aVar.c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.c) + o.c(this.f27564b, Integer.hashCode(this.f27563a) * 31, 31);
    }

    public final String toString() {
        return o.p(androidx.media3.common.d.l(this.f27563a, this.f27564b, "BatchMigrationStats(filesCreated=", ", recordingsMigrated=", ", transcriptionsMigrated="), this.c, ")");
    }
}
