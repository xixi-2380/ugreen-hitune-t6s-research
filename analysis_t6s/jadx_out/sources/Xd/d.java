package Xd;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes5.dex */
public final class d implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f5772a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c f5773b;

    public d(a aVar, c cVar) {
        this.f5772a = aVar;
        this.f5773b = cVar;
    }

    @Override // Xd.a
    public final int a() {
        int iA = this.f5772a.a();
        int[] iArr = this.f5773b.f5771a;
        return iArr[iArr.length - 1] * iA;
    }

    @Override // Xd.a
    public final BigInteger b() {
        return this.f5772a.b();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.f5772a.equals(dVar.f5772a) && this.f5773b.equals(dVar.f5773b);
    }

    public final int hashCode() {
        return this.f5772a.hashCode() ^ Integer.rotateLeft(this.f5773b.hashCode(), 16);
    }
}
