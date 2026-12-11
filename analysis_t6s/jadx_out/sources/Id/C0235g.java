package Id;

import java.util.Arrays;

/* JADX INFO: renamed from: Id.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class C0235g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f2804a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f2805b;

    public C0235g(byte[] bArr, int i3) {
        this.f2804a = org.bouncycastle.util.d.b(bArr);
        this.f2805b = i3;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C0235g)) {
            return false;
        }
        C0235g c0235g = (C0235g) obj;
        if (c0235g.f2805b != this.f2805b) {
            return false;
        }
        return Arrays.equals(this.f2804a, c0235g.f2804a);
    }

    public final int hashCode() {
        return org.bouncycastle.util.d.h(this.f2804a) ^ this.f2805b;
    }
}
