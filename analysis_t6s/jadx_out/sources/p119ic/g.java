package p119ic;

import java.util.Iterator;
import p065ec.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public class g implements Iterable, a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f31153a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f31154b;
    public final int c;

    public g(int i3, int i10, int i11) {
        if (i11 == 0) {
            throw new IllegalArgumentException("Step must be non-zero.");
        }
        if (i11 == Integer.MIN_VALUE) {
            throw new IllegalArgumentException("Step must be greater than Int.MIN_VALUE to avoid overflow on negation.");
        }
        this.f31153a = i3;
        this.f31154b = com.ugreen.unisdk.h6magic.custom.ota.a.I(i3, i10, i11);
        this.c = i11;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof g)) {
            return false;
        }
        if (isEmpty() && ((g) obj).isEmpty()) {
            return true;
        }
        g gVar = (g) obj;
        return this.f31153a == gVar.f31153a && this.f31154b == gVar.f31154b && this.c == gVar.c;
    }

    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (((this.f31153a * 31) + this.f31154b) * 31) + this.c;
    }

    public boolean isEmpty() {
        int i3 = this.c;
        int i10 = this.f31154b;
        int i11 = this.f31153a;
        if (i3 > 0) {
            return i11 > i10;
        }
        return i11 < i10;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new h(this.f31153a, this.f31154b, this.c);
    }

    public String toString() {
        StringBuilder sb2;
        int i3 = this.f31154b;
        int i10 = this.f31153a;
        int i11 = this.c;
        if (i11 > 0) {
            sb2 = new StringBuilder();
            sb2.append(i10);
            sb2.append("..");
            sb2.append(i3);
            sb2.append(" step ");
            sb2.append(i11);
        } else {
            sb2 = new StringBuilder();
            sb2.append(i10);
            sb2.append(" downTo ");
            sb2.append(i3);
            sb2.append(" step ");
            sb2.append(-i11);
        }
        return sb2.toString();
    }
}
