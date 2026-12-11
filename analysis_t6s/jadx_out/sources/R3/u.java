package R3;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f4490a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f4491b;
    public final int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f4492d;

    public u(int i3, int i10, int i11, byte[] bArr) {
        this.f4490a = i3;
        this.f4491b = bArr;
        this.c = i10;
        this.f4492d = i11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && u.class == obj.getClass()) {
            u uVar = (u) obj;
            if (this.f4490a == uVar.f4490a && this.c == uVar.c && this.f4492d == uVar.f4492d && Arrays.equals(this.f4491b, uVar.f4491b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((Arrays.hashCode(this.f4491b) + (this.f4490a * 31)) * 31) + this.c) * 31) + this.f4492d;
    }
}
