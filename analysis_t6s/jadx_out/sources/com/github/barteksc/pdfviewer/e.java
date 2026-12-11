package com.github.barteksc.pdfviewer;

import androidx.appcompat.widget.y1;
import com.github.barteksc.pdfviewer.util.FitPolicy;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final J3.a f20482a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int[] f20483b = null;
    public boolean c = true;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f20484d = true;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public org.wonday.pdf.a f20485e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public org.wonday.pdf.a f20486f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public org.wonday.pdf.a f20487g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public org.wonday.pdf.a f20488h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public org.wonday.pdf.a f20489i;
    public org.wonday.pdf.a j;
    public F3.b k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f20490l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f20491m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f20492n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public String f20493o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public boolean f20494p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f20495q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f20496r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public FitPolicy f20497s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f20498t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f20499u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final /* synthetic */ org.wonday.pdf.a f20500v;

    public e(org.wonday.pdf.a aVar, J3.a aVar2) {
        this.f20500v = aVar;
        F3.a aVar3 = new F3.a();
        aVar3.f1681a = aVar;
        this.k = aVar3;
        this.f20490l = 0;
        this.f20491m = false;
        this.f20492n = false;
        this.f20493o = null;
        this.f20494p = true;
        this.f20495q = 0;
        this.f20496r = false;
        this.f20497s = FitPolicy.WIDTH;
        this.f20498t = false;
        this.f20499u = false;
        this.f20482a = aVar2;
    }

    public final void a() {
        org.wonday.pdf.a aVar = this.f20500v;
        if (!aVar.f20512L) {
            aVar.f20513M = this;
            return;
        }
        aVar.r();
        y1 y1Var = aVar.f20528r;
        y1Var.f8007a = this.f20486f;
        y1Var.f8008b = this.f20487g;
        y1Var.f8010e = this.f20485e;
        y1Var.c = this.f20488h;
        y1Var.f8009d = this.f20489i;
        y1Var.f8011f = this.j;
        y1Var.getClass();
        aVar.f20528r.f8012g = this.k;
        aVar.setSwipeEnabled(this.c);
        aVar.setNightMode(false);
        aVar.f20501A = this.f20484d;
        aVar.setDefaultPage(this.f20490l);
        aVar.setLandscapeOrientation(false);
        aVar.setDualPageMode(false);
        aVar.setSwipeVertical(!this.f20491m);
        aVar.f20505E = this.f20492n;
        aVar.setScrollHandle(null);
        aVar.f20506F = this.f20494p;
        aVar.setSpacing(this.f20495q);
        aVar.setAutoSpacing(this.f20496r);
        aVar.setPageFitPolicy(this.f20497s);
        aVar.setFitEachPage(false);
        aVar.setPageSnap(this.f20499u);
        aVar.setPageFling(this.f20498t);
        int[] iArr = this.f20483b;
        J3.a aVar2 = this.f20482a;
        if (iArr != null) {
            aVar.m(aVar2, this.f20493o, iArr);
        } else {
            aVar.m(aVar2, this.f20493o, null);
        }
    }
}
