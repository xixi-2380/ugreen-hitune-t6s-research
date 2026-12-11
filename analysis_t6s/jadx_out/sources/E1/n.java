package E1;

import com.airbnb.lottie.w;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class n implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f1220a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f1221b;
    public final boolean c;

    public n(String str, List list, boolean z10) {
        this.f1220a = str;
        this.f1221b = list;
        this.c = z10;
    }

    @Override // E1.b
    public final p287y1.c a(w wVar, com.airbnb.lottie.j jVar, F1.b bVar) {
        return new p287y1.d(wVar, bVar, this, jVar);
    }

    public final String toString() {
        return "ShapeGroup{name='" + this.f1220a + "' Shapes: " + Arrays.toString(this.f1221b.toArray()) + '}';
    }
}
