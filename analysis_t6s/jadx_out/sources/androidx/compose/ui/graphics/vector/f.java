package androidx.compose.ui.graphics.vector;

import android.graphics.Path;
import android.graphics.PathMeasure;
import androidx.compose.ui.graphics.AbstractC0734q;
import androidx.compose.ui.graphics.C;
import androidx.compose.ui.graphics.C0726i;
import androidx.compose.ui.graphics.C0727j;
import androidx.compose.ui.graphics.O;
import com.yalantis.ucrop.view.CropImageView;
import java.util.List;
import kotlin.LazyThreadSafetyMode;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class f extends p {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public AbstractC0734q f11305b;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f11308f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public AbstractC0734q f11309g;
    public float k;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f11313m;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f11316p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public G.i f11317q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final C0726i f11318r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public C0726i f11319s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final Object f11320t;
    public float c = 1.0f;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public List f11306d = v.f11349a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f11307e = 1.0f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f11310h = 0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f11311i = 0;
    public float j = 4.0f;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public float f11312l = 1.0f;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f11314n = true;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f11315o = true;

    public f() {
        C0726i c0726iG = C.g();
        this.f11318r = c0726iG;
        this.f11319s = c0726iG;
        this.f11320t = kotlin.d.c(LazyThreadSafetyMode.NONE, new p051dc.a() { // from class: androidx.compose.ui.graphics.vector.PathComponent$pathMeasure$2
            @Override // p051dc.a
            public final O invoke() {
                return new C0727j(new PathMeasure());
            }
        });
    }

    @Override // androidx.compose.ui.graphics.vector.p
    public final void a(G.e eVar) {
        G.e eVar2;
        G.i iVar;
        if (this.f11314n) {
            r.e(this.f11306d, this.f11318r);
            e();
        } else if (this.f11316p) {
            e();
        }
        this.f11314n = false;
        this.f11316p = false;
        AbstractC0734q abstractC0734q = this.f11305b;
        if (abstractC0734q != null) {
            eVar2 = eVar;
            G.e.g0(eVar2, this.f11319s, abstractC0734q, this.c, null, 56);
        } else {
            eVar2 = eVar;
        }
        AbstractC0734q abstractC0734q2 = this.f11309g;
        if (abstractC0734q2 != null) {
            G.i iVar2 = this.f11317q;
            if (this.f11315o || iVar2 == null) {
                G.i iVar3 = new G.i(this.f11308f, this.j, this.f11310h, this.f11311i, 16);
                this.f11317q = iVar3;
                this.f11315o = false;
                iVar = iVar3;
            } else {
                iVar = iVar2;
            }
            G.e.g0(eVar2, this.f11319s, abstractC0734q2, this.f11307e, iVar, 48);
        }
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [java.lang.Object, kotlin.Lazy] */
    public final void e() {
        float f10 = this.k;
        C0726i c0726i = this.f11318r;
        if (f10 == CropImageView.DEFAULT_ASPECT_RATIO && this.f11312l == 1.0f) {
            this.f11319s = c0726i;
            return;
        }
        if (kotlin.jvm.internal.h.b(this.f11319s, c0726i)) {
            this.f11319s = C.g();
        } else {
            int i3 = this.f11319s.f11241a.getFillType() == Path.FillType.EVEN_ODD ? 1 : 0;
            this.f11319s.f11241a.rewind();
            this.f11319s.f(i3);
        }
        ?? r3 = this.f11320t;
        ((C0727j) ((O) r3.getValue())).f11244a.setPath(c0726i != null ? c0726i.f11241a : null, false);
        float length = ((C0727j) ((O) r3.getValue())).f11244a.getLength();
        float f11 = this.k;
        float f12 = this.f11313m;
        float f13 = ((f11 + f12) % 1.0f) * length;
        float f14 = ((this.f11312l + f12) % 1.0f) * length;
        if (f13 <= f14) {
            ((C0727j) ((O) r3.getValue())).a(f13, f14, this.f11319s);
        } else {
            ((C0727j) ((O) r3.getValue())).a(f13, length, this.f11319s);
            ((C0727j) ((O) r3.getValue())).a(CropImageView.DEFAULT_ASPECT_RATIO, f14, this.f11319s);
        }
    }

    public final String toString() {
        return this.f11318r.toString();
    }
}
