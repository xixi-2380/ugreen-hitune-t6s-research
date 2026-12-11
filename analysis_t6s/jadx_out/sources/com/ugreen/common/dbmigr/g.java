package com.ugreen.common.dbmigr;

import androidx.appcompat.widget.d1;
import androidx.compose.foundation.text.o;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f27570a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f27571b;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return this.f27570a == gVar.f27570a && this.f27571b == gVar.f27571b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f27571b) + o.c(this.f27570a, o.c(0, Integer.hashCode(0) * 31, 31), 31);
    }

    public final String toString() {
        return d1.l(this.f27570a, this.f27571b, "MigrationStats(totalDbs=0, receivedDbs=0, savedRecordings=", ", savedTranslations=", ")");
    }
}
