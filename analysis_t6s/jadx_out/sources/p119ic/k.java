package p119ic;

import java.util.Iterator;
import p065ec.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class k implements Iterable, a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f31162a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f31163b;
    public final long c;

    public k(long j, long j2) {
        this.f31162a = j;
        if (j < j2) {
            long j3 = j2 % 1;
            long j9 = j % 1;
            long j10 = ((j3 < 0 ? j3 + 1 : j3) - (j9 < 0 ? j9 + 1 : j9)) % 1;
            j2 -= j10 < 0 ? j10 + 1 : j10;
        }
        this.f31163b = j2;
        this.c = 1L;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof k)) {
            return false;
        }
        if (isEmpty() && ((k) obj).isEmpty()) {
            return true;
        }
        k kVar = (k) obj;
        return this.f31162a == kVar.f31162a && this.f31163b == kVar.f31163b;
    }

    public final int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        long j = this.f31162a;
        long j2 = ((long) 31) * (j ^ (j >>> 32));
        long j3 = this.f31163b;
        return (int) (j2 + (j3 ^ (j3 >>> 32)));
    }

    public final boolean isEmpty() {
        return this.f31162a > this.f31163b;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new j(this.f31162a, this.f31163b, this.c);
    }

    public final String toString() {
        return this.f31162a + ".." + this.f31163b;
    }
}
