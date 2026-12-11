package com.caverock.androidsvg;

import android.graphics.Paint;
import android.graphics.Typeface;
import android.util.Log;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class x0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final P f19842a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f19843b;
    public boolean c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Paint f19844d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Paint f19845e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public F.b f19846f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public F.b f19847g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f19848h;

    public x0() {
        Paint paint = new Paint();
        this.f19844d = paint;
        paint.setFlags(193);
        paint.setHinting(0);
        paint.setStyle(Paint.Style.FILL);
        Typeface typeface = Typeface.DEFAULT;
        paint.setTypeface(typeface);
        Paint paint2 = new Paint();
        this.f19845e = paint2;
        paint2.setFlags(193);
        paint2.setHinting(0);
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setTypeface(typeface);
        this.f19842a = P.b();
    }

    public x0(x0 x0Var) {
        this.f19843b = x0Var.f19843b;
        this.c = x0Var.c;
        this.f19844d = new Paint(x0Var.f19844d);
        this.f19845e = new Paint(x0Var.f19845e);
        F.b bVar = x0Var.f19846f;
        if (bVar != null) {
            this.f19846f = new F.b(bVar);
        }
        F.b bVar2 = x0Var.f19847g;
        if (bVar2 != null) {
            this.f19847g = new F.b(bVar2);
        }
        this.f19848h = x0Var.f19848h;
        try {
            this.f19842a = (P) x0Var.f19842a.clone();
        } catch (CloneNotSupportedException e10) {
            Log.e("SVGAndroidRenderer", "Unexpected clone error", e10);
            this.f19842a = P.b();
        }
    }
}
