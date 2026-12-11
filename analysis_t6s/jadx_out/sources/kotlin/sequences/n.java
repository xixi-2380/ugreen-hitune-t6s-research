package kotlin.sequences;

import androidx.appcompat.widget.d1;
import java.util.Iterator;
import p167n.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class n implements j, e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j f34993a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f34994b;
    public final int c;

    public n(j sequence, int i3, int i10) {
        kotlin.jvm.internal.h.g(sequence, "sequence");
        this.f34993a = sequence;
        this.f34994b = i3;
        this.c = i10;
        if (i3 < 0) {
            throw new IllegalArgumentException(B.b(i3, "startIndex should be non-negative, but is ").toString());
        }
        if (i10 < 0) {
            throw new IllegalArgumentException(B.b(i10, "endIndex should be non-negative, but is ").toString());
        }
        if (i10 < i3) {
            throw new IllegalArgumentException(d1.k(i10, i3, "endIndex should be not less than startIndex, but was ", " < ").toString());
        }
    }

    @Override // kotlin.sequences.e
    public final j a(int i3) {
        int i10 = this.c;
        int i11 = this.f34994b;
        return i3 >= i10 - i11 ? g.f34985a : new n(this.f34993a, i11 + i3, i10);
    }

    @Override // kotlin.sequences.j
    public final Iterator iterator() {
        return new C.c(this);
    }

    @Override // kotlin.sequences.e
    public final j take() {
        int i3 = this.c;
        int i10 = this.f34994b;
        if (10 >= i3 - i10) {
            return this;
        }
        return new n(this.f34993a, i10, i10 + 10);
    }
}
