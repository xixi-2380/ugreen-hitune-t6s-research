package p119ic;

import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class c extends a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ int f31150d = 0;

    static {
        new c((char) 1, (char) 0);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof c)) {
            return false;
        }
        if (isEmpty() && ((c) obj).isEmpty()) {
            return true;
        }
        c cVar = (c) obj;
        return this.f31145a == cVar.f31145a && this.f31146b == cVar.f31146b;
    }

    public final int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (this.f31145a * 31) + this.f31146b;
    }

    public final boolean isEmpty() {
        return h.i(this.f31145a, this.f31146b) > 0;
    }

    public final String toString() {
        return this.f31145a + ".." + this.f31146b;
    }
}
