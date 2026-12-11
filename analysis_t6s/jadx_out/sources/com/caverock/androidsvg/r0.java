package com.caverock.androidsvg;

import com.yalantis.ucrop.view.CropImageView;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class r0 implements I {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f19805a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f19806b;
    public float c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public s0 f19807d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f19808e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f19809f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f19810g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f19811h;

    public r0(z0 z0Var, G0 g3) {
        ArrayList arrayList = new ArrayList();
        this.f19805a = arrayList;
        this.f19807d = null;
        this.f19808e = false;
        this.f19809f = true;
        this.f19810g = -1;
        if (g3 == null) {
            return;
        }
        g3.n(this);
        if (this.f19811h) {
            this.f19807d.b((s0) arrayList.get(this.f19810g));
            arrayList.set(this.f19810g, this.f19807d);
            this.f19811h = false;
        }
        s0 s0Var = this.f19807d;
        if (s0Var != null) {
            arrayList.add(s0Var);
        }
    }

    @Override // com.caverock.androidsvg.I
    public final void a(float f10, float f11, float f12, float f13) {
        this.f19807d.a(f10, f11);
        this.f19805a.add(this.f19807d);
        this.f19807d = new s0(f12, f13, f12 - f10, f13 - f11);
        this.f19811h = false;
    }

    @Override // com.caverock.androidsvg.I
    public final void b(float f10, float f11) {
        boolean z10 = this.f19811h;
        ArrayList arrayList = this.f19805a;
        if (z10) {
            this.f19807d.b((s0) arrayList.get(this.f19810g));
            arrayList.set(this.f19810g, this.f19807d);
            this.f19811h = false;
        }
        s0 s0Var = this.f19807d;
        if (s0Var != null) {
            arrayList.add(s0Var);
        }
        this.f19806b = f10;
        this.c = f11;
        this.f19807d = new s0(f10, f11, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO);
        this.f19810g = arrayList.size();
    }

    @Override // com.caverock.androidsvg.I
    public final void c(float f10, float f11, float f12, float f13, float f14, float f15) {
        if (this.f19809f || this.f19808e) {
            this.f19807d.a(f10, f11);
            this.f19805a.add(this.f19807d);
            this.f19808e = false;
        }
        this.f19807d = new s0(f14, f15, f14 - f12, f15 - f13);
        this.f19811h = false;
    }

    @Override // com.caverock.androidsvg.I
    public final void close() {
        this.f19805a.add(this.f19807d);
        e(this.f19806b, this.c);
        this.f19811h = true;
    }

    @Override // com.caverock.androidsvg.I
    public final void d(float f10, float f11, float f12, boolean z10, boolean z11, float f13, float f14) {
        this.f19808e = true;
        this.f19809f = false;
        s0 s0Var = this.f19807d;
        z0.a(s0Var.f19814a, s0Var.f19815b, f10, f11, f12, z10, z11, f13, f14, this);
        this.f19809f = true;
        this.f19811h = false;
    }

    @Override // com.caverock.androidsvg.I
    public final void e(float f10, float f11) {
        this.f19807d.a(f10, f11);
        this.f19805a.add(this.f19807d);
        s0 s0Var = this.f19807d;
        this.f19807d = new s0(f10, f11, f10 - s0Var.f19814a, f11 - s0Var.f19815b);
        this.f19811h = false;
    }
}
