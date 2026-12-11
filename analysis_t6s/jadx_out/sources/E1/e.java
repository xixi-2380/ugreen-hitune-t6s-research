package E1;

import com.airbnb.lottie.model.content.GradientType;
import com.airbnb.lottie.model.content.ShapeStroke$LineCapType;
import com.airbnb.lottie.model.content.ShapeStroke$LineJoinType;
import com.airbnb.lottie.w;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class e implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f1183a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final GradientType f1184b;
    public final D1.a c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final D1.a f1185d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final D1.a f1186e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final D1.a f1187f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final D1.b f1188g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ShapeStroke$LineCapType f1189h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final ShapeStroke$LineJoinType f1190i;
    public final float j;
    public final ArrayList k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final D1.b f1191l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final boolean f1192m;

    public e(String str, GradientType gradientType, D1.a aVar, D1.a aVar2, D1.a aVar3, D1.a aVar4, D1.b bVar, ShapeStroke$LineCapType shapeStroke$LineCapType, ShapeStroke$LineJoinType shapeStroke$LineJoinType, float f10, ArrayList arrayList, D1.b bVar2, boolean z10) {
        this.f1183a = str;
        this.f1184b = gradientType;
        this.c = aVar;
        this.f1185d = aVar2;
        this.f1186e = aVar3;
        this.f1187f = aVar4;
        this.f1188g = bVar;
        this.f1189h = shapeStroke$LineCapType;
        this.f1190i = shapeStroke$LineJoinType;
        this.j = f10;
        this.k = arrayList;
        this.f1191l = bVar2;
        this.f1192m = z10;
    }

    @Override // E1.b
    public final p287y1.c a(w wVar, com.airbnb.lottie.j jVar, F1.b bVar) {
        return new p287y1.i(wVar, bVar, this);
    }
}
