package io.mimi.sdk.testflow.shared;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f32160a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f32161b;
    public final boolean c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f32162d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p289y3.a f32163e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Integer f32164f;

    public /* synthetic */ i() {
        this(false, false, false, null, null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return this.f32160a == iVar.f32160a && this.f32161b == iVar.f32161b && this.c == iVar.c && this.f32162d == iVar.f32162d && kotlin.jvm.internal.h.b(this.f32163e, iVar.f32163e) && kotlin.jvm.internal.h.b(this.f32164f, iVar.f32164f);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v3, types: [int] */
    /* JADX WARN: Type inference failed for: r1v5, types: [int] */
    /* JADX WARN: Type inference failed for: r1v7, types: [int] */
    /* JADX WARN: Type inference failed for: r2v1, types: [int] */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v3, types: [int] */
    public final int hashCode() {
        boolean z10 = this.f32160a;
        ?? r3 = z10;
        if (z10) {
            r3 = 1;
        }
        int i3 = r3 * 31;
        boolean z11 = this.f32161b;
        ?? r5 = z11;
        if (z11) {
            r5 = 1;
        }
        int i10 = (i3 + r5) * 31;
        boolean z12 = this.c;
        ?? r8 = z12;
        if (z12) {
            r8 = 1;
        }
        int i11 = (i10 + r8) * 31;
        boolean z13 = this.f32162d;
        int i12 = (i11 + (z13 ? 1 : z13)) * 31;
        p289y3.a aVar = this.f32163e;
        int iHashCode = (i12 + (aVar == null ? 0 : aVar.hashCode())) * 31;
        Integer num = this.f32164f;
        return iHashCode + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        return "Config(enableConnectivity=" + this.f32160a + ", enableLoudness=" + this.f32161b + ", enablePhoneVolume=" + this.c + ", enableHeadphoneVolume=" + this.f32162d + ", automaticVolumeAdjustmentType=" + this.f32163e + ", desiredPhoneVolume=" + this.f32164f + ')';
    }

    public i(boolean z10, boolean z11, boolean z12, p289y3.a aVar, Integer num) {
        this.f32160a = true;
        this.f32161b = z10;
        this.c = z11;
        this.f32162d = z12;
        this.f32163e = aVar;
        this.f32164f = num;
    }
}
