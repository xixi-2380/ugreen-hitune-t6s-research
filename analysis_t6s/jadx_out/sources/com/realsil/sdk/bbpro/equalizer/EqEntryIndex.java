package com.realsil.sdk.bbpro.equalizer;

import com.google.android.exoplayer2.AbstractC1141j;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class EqEntryIndex {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f25434a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f25435b;
    public int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f25436d;

    public EqEntryIndex(int i3, int i10, int i11, int i12) {
        this.f25436d = i12;
        this.f25434a = i3;
        this.f25435b = i10;
        this.c = i11;
    }

    public int getEqIndex() {
        return this.c;
    }

    public int getEqMode() {
        return this.f25435b;
    }

    public int getEqType() {
        return this.f25434a;
    }

    public int getIndex() {
        return this.c;
    }

    public int getScene() {
        return this.f25436d;
    }

    public boolean isMicEq() {
        return this.f25434a == 1;
    }

    public boolean isSpkEq() {
        return this.f25434a == 0;
    }

    public String toString() {
        return AbstractC1141j.r(Locale.US, "\nscene=0x%02X, eqType=%d,eqMode=%d,eqIndex=%d", new Object[]{Integer.valueOf(this.f25436d), Integer.valueOf(this.f25434a), Integer.valueOf(this.f25435b), Integer.valueOf(this.c)}, new StringBuilder("EqEntryIndex {"), "\n}");
    }
}
