package Id;

import java.util.Arrays;

/* JADX INFO: loaded from: classes5.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f2812a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f2813b;

    public l(byte[] bArr, int i3) {
        this.f2812a = org.bouncycastle.util.d.b(bArr);
        this.f2813b = i3;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        if (lVar.f2813b != this.f2813b) {
            return false;
        }
        return Arrays.equals(this.f2812a, lVar.f2812a);
    }

    public final int hashCode() {
        return org.bouncycastle.util.d.h(this.f2812a) ^ this.f2813b;
    }
}
