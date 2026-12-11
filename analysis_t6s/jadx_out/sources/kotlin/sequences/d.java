package kotlin.sequences;

import androidx.appcompat.widget.d1;
import java.util.Iterator;
import kotlin.collections.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class d implements j, e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j f34979a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f34980b;

    public d(j sequence, int i3) {
        kotlin.jvm.internal.h.g(sequence, "sequence");
        this.f34979a = sequence;
        this.f34980b = i3;
        if (i3 < 0) {
            throw new IllegalArgumentException(d1.o("count must be non-negative, but was ", i3, '.').toString());
        }
    }

    @Override // kotlin.sequences.e
    public final j a(int i3) {
        int i10 = this.f34980b + i3;
        return i10 < 0 ? new d(this, i3) : new d(this.f34979a, i10);
    }

    @Override // kotlin.sequences.j
    public final Iterator iterator() {
        return new B(this);
    }

    @Override // kotlin.sequences.e
    public final j take() {
        int i3 = this.f34980b;
        int i10 = i3 + 10;
        return i10 < 0 ? new o(this) : new n(this.f34979a, i3, i10);
    }
}
