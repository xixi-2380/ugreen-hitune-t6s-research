package E1;

import com.airbnb.lottie.model.content.ShapeTrimPath$Type;
import com.airbnb.lottie.w;
import p287y1.r;
import p287y1.v;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class j implements b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1207a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f1208b;
    public final D1.b c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f1209d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final D1.g f1210e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Object f1211f;

    public j(String str, D1.b bVar, D1.b bVar2, D1.f fVar, boolean z10) {
        this.f1208b = str;
        this.c = bVar;
        this.f1210e = bVar2;
        this.f1211f = fVar;
        this.f1209d = z10;
    }

    @Override // E1.b
    public final p287y1.c a(w wVar, com.airbnb.lottie.j jVar, F1.b bVar) {
        switch (this.f1207a) {
            case 0:
                return new p287y1.q(wVar, bVar, this);
            case 1:
                return new r(wVar, bVar, this);
            default:
                return new v(bVar, this);
        }
    }

    public String toString() {
        switch (this.f1207a) {
            case 0:
                return "RectangleShape{position=" + this.f1210e + ", size=" + ((D1.g) this.f1211f) + '}';
            case 1:
            default:
                return super.toString();
            case 2:
                return "Trim Path: {start: " + this.c + ", end: " + ((D1.b) this.f1210e) + ", offset: " + ((D1.b) this.f1211f) + "}";
        }
    }

    public j(String str, D1.g gVar, D1.a aVar, D1.b bVar, boolean z10) {
        this.f1208b = str;
        this.f1210e = gVar;
        this.f1211f = aVar;
        this.c = bVar;
        this.f1209d = z10;
    }

    public j(String str, ShapeTrimPath$Type shapeTrimPath$Type, D1.b bVar, D1.b bVar2, D1.b bVar3, boolean z10) {
        this.f1208b = shapeTrimPath$Type;
        this.c = bVar;
        this.f1210e = bVar2;
        this.f1211f = bVar3;
        this.f1209d = z10;
    }
}
