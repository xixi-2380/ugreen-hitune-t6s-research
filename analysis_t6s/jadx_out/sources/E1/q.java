package E1;

import com.airbnb.lottie.model.content.ShapeStroke$LineCapType;
import com.airbnb.lottie.model.content.ShapeStroke$LineJoinType;
import com.airbnb.lottie.w;
import java.util.ArrayList;
import p287y1.u;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class q implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f1227a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final D1.b f1228b;
    public final ArrayList c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final D1.a f1229d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final D1.a f1230e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final D1.b f1231f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ShapeStroke$LineCapType f1232g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ShapeStroke$LineJoinType f1233h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final float f1234i;
    public final boolean j;

    public q(String str, D1.b bVar, ArrayList arrayList, D1.a aVar, D1.a aVar2, D1.b bVar2, ShapeStroke$LineCapType shapeStroke$LineCapType, ShapeStroke$LineJoinType shapeStroke$LineJoinType, float f10, boolean z10) {
        this.f1227a = str;
        this.f1228b = bVar;
        this.c = arrayList;
        this.f1229d = aVar;
        this.f1230e = aVar2;
        this.f1231f = bVar2;
        this.f1232g = shapeStroke$LineCapType;
        this.f1233h = shapeStroke$LineJoinType;
        this.f1234i = f10;
        this.j = z10;
    }

    @Override // E1.b
    public final p287y1.c a(w wVar, com.airbnb.lottie.j jVar, F1.b bVar) {
        return new u(wVar, bVar, this);
    }
}
