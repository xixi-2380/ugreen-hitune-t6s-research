package D;

import D0.c;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f788a;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a) && this.f788a == ((a) obj).f788a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f788a);
    }

    public final String toString() {
        return c.m(new StringBuilder("DeltaCounter(count="), this.f788a, ')');
    }
}
