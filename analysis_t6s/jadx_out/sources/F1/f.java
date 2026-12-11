package F1;

import androidx.compose.foundation.text.o;
import com.airbnb.lottie.model.content.LBlendMode;
import com.airbnb.lottie.model.layer.Layer$LayerType;
import com.airbnb.lottie.model.layer.Layer$MatteType;
import com.facebook.react.views.textinput.ReactEditTextInputConnectionWrapper;
import java.util.List;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f1617a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final com.airbnb.lottie.j f1618b;
    public final String c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f1619d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Layer$LayerType f1620e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f1621f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f1622g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final List f1623h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final D1.f f1624i;
    public final int j;
    public final int k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f1625l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final float f1626m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final float f1627n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final float f1628o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final float f1629p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final D1.a f1630q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final A3.a f1631r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final D1.b f1632s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final List f1633t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final Layer$MatteType f1634u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final boolean f1635v;
    public final Ac.e w;
    public final U2.a x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final LBlendMode f1636y;

    public f(List list, com.airbnb.lottie.j jVar, String str, long j, Layer$LayerType layer$LayerType, long j2, String str2, List list2, D1.f fVar, int i3, int i10, int i11, float f10, float f11, float f12, float f13, D1.a aVar, A3.a aVar2, List list3, Layer$MatteType layer$MatteType, D1.b bVar, boolean z10, Ac.e eVar, U2.a aVar3, LBlendMode lBlendMode) {
        this.f1617a = list;
        this.f1618b = jVar;
        this.c = str;
        this.f1619d = j;
        this.f1620e = layer$LayerType;
        this.f1621f = j2;
        this.f1622g = str2;
        this.f1623h = list2;
        this.f1624i = fVar;
        this.j = i3;
        this.k = i10;
        this.f1625l = i11;
        this.f1626m = f10;
        this.f1627n = f11;
        this.f1628o = f12;
        this.f1629p = f13;
        this.f1630q = aVar;
        this.f1631r = aVar2;
        this.f1633t = list3;
        this.f1634u = layer$MatteType;
        this.f1632s = bVar;
        this.f1635v = z10;
        this.w = eVar;
        this.x = aVar3;
        this.f1636y = lBlendMode;
    }

    public final String a(String str) {
        int i3;
        StringBuilder sbW = o.w(str);
        sbW.append(this.c);
        sbW.append(ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE);
        long j = this.f1621f;
        com.airbnb.lottie.j jVar = this.f1618b;
        f fVar = (f) jVar.f14611i.c(j);
        if (fVar != null) {
            sbW.append("\t\tParents: ");
            sbW.append(fVar.c);
            for (f fVar2 = (f) jVar.f14611i.c(fVar.f1621f); fVar2 != null; fVar2 = (f) jVar.f14611i.c(fVar2.f1621f)) {
                sbW.append("->");
                sbW.append(fVar2.c);
            }
            sbW.append(str);
            sbW.append(ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE);
        }
        List list = this.f1623h;
        if (!list.isEmpty()) {
            sbW.append(str);
            sbW.append("\tMasks: ");
            sbW.append(list.size());
            sbW.append(ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE);
        }
        int i10 = this.j;
        if (i10 != 0 && (i3 = this.k) != 0) {
            sbW.append(str);
            sbW.append("\tBackground: ");
            sbW.append(String.format(Locale.US, "%dx%d %X\n", Integer.valueOf(i10), Integer.valueOf(i3), Integer.valueOf(this.f1625l)));
        }
        List list2 = this.f1617a;
        if (!list2.isEmpty()) {
            sbW.append(str);
            sbW.append("\tShapes:\n");
            for (Object obj : list2) {
                sbW.append(str);
                sbW.append("\t\t");
                sbW.append(obj);
                sbW.append(ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE);
            }
        }
        return sbW.toString();
    }

    public final String toString() {
        return a("");
    }
}
