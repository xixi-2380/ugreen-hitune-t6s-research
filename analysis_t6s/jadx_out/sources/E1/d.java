package E1;

import android.graphics.Path;
import com.airbnb.lottie.model.content.GradientType;
import com.airbnb.lottie.w;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class d implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final GradientType f1176a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Path.FillType f1177b;
    public final D1.a c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final D1.a f1178d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final D1.a f1179e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final D1.a f1180f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f1181g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f1182h;

    public d(String str, GradientType gradientType, Path.FillType fillType, D1.a aVar, D1.a aVar2, D1.a aVar3, D1.a aVar4, boolean z10) {
        this.f1176a = gradientType;
        this.f1177b = fillType;
        this.c = aVar;
        this.f1178d = aVar2;
        this.f1179e = aVar3;
        this.f1180f = aVar4;
        this.f1181g = str;
        this.f1182h = z10;
    }

    @Override // E1.b
    public final p287y1.c a(w wVar, com.airbnb.lottie.j jVar, F1.b bVar) {
        return new p287y1.h(wVar, jVar, bVar, this);
    }
}
