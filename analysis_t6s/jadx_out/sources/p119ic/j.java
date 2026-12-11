package p119ic;

import java.util.NoSuchElementException;
import kotlin.collections.D;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class j extends D {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f31159a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f31160b;
    public boolean c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f31161d;

    public j(long j, long j2, long j3) {
        this.f31159a = j3;
        this.f31160b = j2;
        boolean z10 = false;
        if (j3 <= 0 ? j >= j2 : j <= j2) {
            z10 = true;
        }
        this.c = z10;
        this.f31161d = z10 ? j : j2;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.c;
    }

    @Override // kotlin.collections.D
    public final long nextLong() {
        long j = this.f31161d;
        if (j != this.f31160b) {
            this.f31161d = this.f31159a + j;
            return j;
        }
        if (!this.c) {
            throw new NoSuchElementException();
        }
        this.c = false;
        return j;
    }
}
