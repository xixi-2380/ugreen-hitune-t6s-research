package E1;

import android.graphics.Path;
import androidx.appcompat.widget.d1;
import com.airbnb.lottie.w;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class m implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f1215a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Path.FillType f1216b;
    public final String c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final D1.a f1217d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final D1.a f1218e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f1219f;

    public m(String str, boolean z10, Path.FillType fillType, D1.a aVar, D1.a aVar2, boolean z11) {
        this.c = str;
        this.f1215a = z10;
        this.f1216b = fillType;
        this.f1217d = aVar;
        this.f1218e = aVar2;
        this.f1219f = z11;
    }

    @Override // E1.b
    public final p287y1.c a(w wVar, com.airbnb.lottie.j jVar, F1.b bVar) {
        return new p287y1.g(wVar, bVar, this);
    }

    public final String toString() {
        return d1.u(new StringBuilder("ShapeFill{color=, fillEnabled="), this.f1215a, '}');
    }
}
