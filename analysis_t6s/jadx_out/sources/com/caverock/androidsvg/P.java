package com.caverock.androidsvg;

import com.yalantis.ucrop.view.CropImageView;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class P implements Cloneable {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public Boolean f19685A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public Boolean f19686B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public Z f19687C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public Float f19688D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public String f19689E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public SVG$Style$FillRule f19690F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public String f19691G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public Z f19692H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public Float f19693I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public Z f19694J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public Float f19695K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public SVG$Style$VectorEffect f19696L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public SVG$Style$RenderQuality f19697M;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f19698a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Z f19699b;
    public SVG$Style$FillRule c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Float f19700d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Z f19701e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Float f19702f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public B f19703g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public SVG$Style$LineCap f19704h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public SVG$Style$LineJoin f19705i;
    public Float j;
    public B[] k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public B f19706l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Float f19707m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public C1069s f19708n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public ArrayList f19709o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public B f19710p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Integer f19711q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public SVG$Style$FontStyle f19712r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public SVG$Style$TextDecoration f19713s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public SVG$Style$TextDirection f19714t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public SVG$Style$TextAnchor f19715u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public Boolean f19716v;
    public D1.e w;
    public String x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public String f19717y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public String f19718z;

    public static P b() {
        P p3 = new P();
        p3.f19698a = -1L;
        C1069s c1069s = C1069s.f19812b;
        p3.f19699b = c1069s;
        SVG$Style$FillRule sVG$Style$FillRule = SVG$Style$FillRule.NonZero;
        p3.c = sVG$Style$FillRule;
        Float fValueOf = Float.valueOf(1.0f);
        p3.f19700d = fValueOf;
        p3.f19701e = null;
        p3.f19702f = fValueOf;
        p3.f19703g = new B(1.0f);
        p3.f19704h = SVG$Style$LineCap.Butt;
        p3.f19705i = SVG$Style$LineJoin.Miter;
        p3.j = Float.valueOf(4.0f);
        p3.k = null;
        p3.f19706l = new B(CropImageView.DEFAULT_ASPECT_RATIO);
        p3.f19707m = fValueOf;
        p3.f19708n = c1069s;
        p3.f19709o = null;
        p3.f19710p = new B(12.0f, SVG$Unit.pt);
        p3.f19711q = 400;
        p3.f19712r = SVG$Style$FontStyle.Normal;
        p3.f19713s = SVG$Style$TextDecoration.None;
        p3.f19714t = SVG$Style$TextDirection.LTR;
        p3.f19715u = SVG$Style$TextAnchor.Start;
        Boolean bool = Boolean.TRUE;
        p3.f19716v = bool;
        p3.w = null;
        p3.x = null;
        p3.f19717y = null;
        p3.f19718z = null;
        p3.f19685A = bool;
        p3.f19686B = bool;
        p3.f19687C = c1069s;
        p3.f19688D = fValueOf;
        p3.f19689E = null;
        p3.f19690F = sVG$Style$FillRule;
        p3.f19691G = null;
        p3.f19692H = null;
        p3.f19693I = fValueOf;
        p3.f19694J = null;
        p3.f19695K = fValueOf;
        p3.f19696L = SVG$Style$VectorEffect.None;
        p3.f19697M = SVG$Style$RenderQuality.auto;
        return p3;
    }

    public final Object clone() {
        P p3 = (P) super.clone();
        B[] bArr = this.k;
        if (bArr != null) {
            p3.k = (B[]) bArr.clone();
        }
        return p3;
    }
}
