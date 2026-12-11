package p130jd;

import java.util.Arrays;
import org.bouncycastle.util.d;

/* JADX INFO: renamed from: jd.p, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class C1921p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f33686a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f33687b;

    public C1921p(byte[] bArr) {
        this.f33686a = d.h(bArr);
        this.f33687b = bArr;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C1921p)) {
            return false;
        }
        return Arrays.equals(this.f33687b, ((C1921p) obj).f33687b);
    }

    public final int hashCode() {
        return this.f33686a;
    }
}
