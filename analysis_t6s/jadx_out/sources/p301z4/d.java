package p301z4;

import com.google.android.exoplayer2.C1155y;
import com.google.common.collect.AbstractC1265q0;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class d implements Comparable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f39508a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f39509b;

    public d(C1155y c1155y, int i3) {
        this.f39508a = (c1155y.f20963d & 1) != 0;
        this.f39509b = j.G1(i3, false);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        d dVar = (d) obj;
        return AbstractC1265q0.f21945a.d(this.f39509b, dVar.f39509b).d(this.f39508a, dVar.f39508a).f();
    }
}
