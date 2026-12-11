package C8;

import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f704a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final e f705b;

    public d(int i3, e eVar) {
        this.f704a = i3;
        this.f705b = eVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.f704a == dVar.f704a && h.b(this.f705b, dVar.f705b);
    }

    public final int hashCode() {
        return this.f705b.hashCode() + (Integer.hashCode(this.f704a) * 31);
    }

    public final String toString() {
        return "FcLcdShape(lcd=" + this.f704a + ", shape=" + this.f705b + ')';
    }
}
