package com.caverock.androidsvg;

/* JADX INFO: renamed from: com.caverock.androidsvg.o, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C1066o {
    public static final C1066o c = new C1066o(PreserveAspectRatio$Alignment.none, null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final C1066o f19793d = new C1066o(PreserveAspectRatio$Alignment.xMidYMid, PreserveAspectRatio$Scale.meet);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final PreserveAspectRatio$Alignment f19794a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final PreserveAspectRatio$Scale f19795b;

    static {
        PreserveAspectRatio$Alignment preserveAspectRatio$Alignment = PreserveAspectRatio$Alignment.none;
        PreserveAspectRatio$Alignment preserveAspectRatio$Alignment2 = PreserveAspectRatio$Alignment.none;
        PreserveAspectRatio$Alignment preserveAspectRatio$Alignment3 = PreserveAspectRatio$Alignment.none;
        PreserveAspectRatio$Alignment preserveAspectRatio$Alignment4 = PreserveAspectRatio$Alignment.none;
        PreserveAspectRatio$Scale preserveAspectRatio$Scale = PreserveAspectRatio$Scale.meet;
    }

    public C1066o(PreserveAspectRatio$Alignment preserveAspectRatio$Alignment, PreserveAspectRatio$Scale preserveAspectRatio$Scale) {
        this.f19794a = preserveAspectRatio$Alignment;
        this.f19795b = preserveAspectRatio$Scale;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C1066o.class != obj.getClass()) {
            return false;
        }
        C1066o c1066o = (C1066o) obj;
        return this.f19794a == c1066o.f19794a && this.f19795b == c1066o.f19795b;
    }

    public final String toString() {
        return this.f19794a + " " + this.f19795b;
    }
}
