package coil.request;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import androidx.appcompat.widget.d1;
import androidx.p011lifecycle.AbstractC0960s;
import coil.p039size.Precision;
import coil.p039size.Scale;
import java.util.List;
import kotlinx.coroutines.AbstractC2133w;
import okhttp3.Headers;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final Scale f14382A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public final n f14383B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public final p191p1.b f14384C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public final Integer f14385D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public final Drawable f14386E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public final Integer f14387F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public final Drawable f14388G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final c f14389H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public final b f14390I;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f14391a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f14392b;
    public final p205q1.a c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final i f14393d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p191p1.b f14394e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final String f14395f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Bitmap.Config f14396g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Precision f14397h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final coil.decode.h f14398i;
    public final List j;
    public final p228s1.d k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Headers f14399l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final q f14400m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final boolean f14401n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final boolean f14402o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final boolean f14403p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final boolean f14404q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final CachePolicy f14405r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final CachePolicy f14406s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final CachePolicy f14407t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final AbstractC2133w f14408u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final AbstractC2133w f14409v;
    public final AbstractC2133w w;
    public final AbstractC2133w x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final AbstractC0960s f14410y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final coil.p039size.g f14411z;

    public j(Context context, Object obj, p205q1.a aVar, i iVar, p191p1.b bVar, String str, Bitmap.Config config, Precision precision, coil.decode.h hVar, List list, p228s1.d dVar, Headers headers, q qVar, boolean z10, boolean z11, boolean z12, boolean z13, CachePolicy cachePolicy, CachePolicy cachePolicy2, CachePolicy cachePolicy3, AbstractC2133w abstractC2133w, AbstractC2133w abstractC2133w2, AbstractC2133w abstractC2133w3, AbstractC2133w abstractC2133w4, AbstractC0960s abstractC0960s, coil.p039size.g gVar, Scale scale, n nVar, p191p1.b bVar2, Integer num, Drawable drawable, Integer num2, Drawable drawable2, c cVar, b bVar3) {
        this.f14391a = context;
        this.f14392b = obj;
        this.c = aVar;
        this.f14393d = iVar;
        this.f14394e = bVar;
        this.f14395f = str;
        this.f14396g = config;
        this.f14397h = precision;
        this.f14398i = hVar;
        this.j = list;
        this.k = dVar;
        this.f14399l = headers;
        this.f14400m = qVar;
        this.f14401n = z10;
        this.f14402o = z11;
        this.f14403p = z12;
        this.f14404q = z13;
        this.f14405r = cachePolicy;
        this.f14406s = cachePolicy2;
        this.f14407t = cachePolicy3;
        this.f14408u = abstractC2133w;
        this.f14409v = abstractC2133w2;
        this.w = abstractC2133w3;
        this.x = abstractC2133w4;
        this.f14410y = abstractC0960s;
        this.f14411z = gVar;
        this.f14382A = scale;
        this.f14383B = nVar;
        this.f14384C = bVar2;
        this.f14385D = num;
        this.f14386E = drawable;
        this.f14387F = num2;
        this.f14388G = drawable2;
        this.f14389H = cVar;
        this.f14390I = bVar3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return kotlin.jvm.internal.h.b(this.f14391a, jVar.f14391a) && this.f14392b.equals(jVar.f14392b) && kotlin.jvm.internal.h.b(this.c, jVar.c) && kotlin.jvm.internal.h.b(this.f14393d, jVar.f14393d) && kotlin.jvm.internal.h.b(this.f14394e, jVar.f14394e) && kotlin.jvm.internal.h.b(this.f14395f, jVar.f14395f) && this.f14396g == jVar.f14396g && this.f14397h == jVar.f14397h && kotlin.jvm.internal.h.b(this.f14398i, jVar.f14398i) && kotlin.jvm.internal.h.b(this.j, jVar.j) && kotlin.jvm.internal.h.b(this.k, jVar.k) && kotlin.jvm.internal.h.b(this.f14399l, jVar.f14399l) && kotlin.jvm.internal.h.b(this.f14400m, jVar.f14400m) && this.f14401n == jVar.f14401n && this.f14402o == jVar.f14402o && this.f14403p == jVar.f14403p && this.f14404q == jVar.f14404q && this.f14405r == jVar.f14405r && this.f14406s == jVar.f14406s && this.f14407t == jVar.f14407t && kotlin.jvm.internal.h.b(this.f14408u, jVar.f14408u) && kotlin.jvm.internal.h.b(this.f14409v, jVar.f14409v) && kotlin.jvm.internal.h.b(this.w, jVar.w) && kotlin.jvm.internal.h.b(this.x, jVar.x) && kotlin.jvm.internal.h.b(this.f14384C, jVar.f14384C) && kotlin.jvm.internal.h.b(this.f14385D, jVar.f14385D) && kotlin.jvm.internal.h.b(this.f14386E, jVar.f14386E) && kotlin.jvm.internal.h.b(this.f14387F, jVar.f14387F) && kotlin.jvm.internal.h.b(this.f14388G, jVar.f14388G) && kotlin.jvm.internal.h.b(this.f14410y, jVar.f14410y) && this.f14411z.equals(jVar.f14411z) && this.f14382A == jVar.f14382A && kotlin.jvm.internal.h.b(this.f14383B, jVar.f14383B) && this.f14389H.equals(jVar.f14389H) && kotlin.jvm.internal.h.b(this.f14390I, jVar.f14390I);
    }

    public final int hashCode() {
        int iHashCode = (this.f14392b.hashCode() + (this.f14391a.hashCode() * 31)) * 31;
        p205q1.a aVar = this.c;
        int iHashCode2 = (iHashCode + (aVar != null ? aVar.f37355b.hashCode() : 0)) * 31;
        i iVar = this.f14393d;
        int iHashCode3 = (iHashCode2 + (iVar != null ? iVar.hashCode() : 0)) * 31;
        p191p1.b bVar = this.f14394e;
        int iHashCode4 = (iHashCode3 + (bVar != null ? bVar.hashCode() : 0)) * 31;
        String str = this.f14395f;
        int iHashCode5 = (this.f14397h.hashCode() + ((this.f14396g.hashCode() + ((iHashCode4 + (str != null ? str.hashCode() : 0)) * 31)) * 961)) * 961;
        coil.decode.h hVar = this.f14398i;
        int iHashCode6 = (this.f14383B.f14427a.hashCode() + ((this.f14382A.hashCode() + ((this.f14411z.hashCode() + ((this.f14410y.hashCode() + ((this.x.hashCode() + ((this.w.hashCode() + ((this.f14409v.hashCode() + ((this.f14408u.hashCode() + ((this.f14407t.hashCode() + ((this.f14406s.hashCode() + ((this.f14405r.hashCode() + d1.e(d1.e(d1.e(d1.e((this.f14400m.f14435a.hashCode() + ((this.f14399l.hashCode() + ((this.k.hashCode() + androidx.compose.foundation.text.o.e(this.j, (iHashCode5 + (hVar != null ? hVar.hashCode() : 0)) * 31, 31)) * 31)) * 31)) * 31, 31, this.f14401n), 31, this.f14402o), 31, this.f14403p), 31, this.f14404q)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31;
        p191p1.b bVar2 = this.f14384C;
        int iHashCode7 = (iHashCode6 + (bVar2 != null ? bVar2.hashCode() : 0)) * 31;
        Integer num = this.f14385D;
        int iHashCode8 = (iHashCode7 + (num != null ? num.hashCode() : 0)) * 31;
        Drawable drawable = this.f14386E;
        int iHashCode9 = (iHashCode8 + (drawable != null ? drawable.hashCode() : 0)) * 31;
        Integer num2 = this.f14387F;
        int iHashCode10 = (iHashCode9 + (num2 != null ? num2.hashCode() : 0)) * 31;
        Drawable drawable2 = this.f14388G;
        return this.f14390I.hashCode() + ((this.f14389H.hashCode() + ((iHashCode10 + (drawable2 != null ? drawable2.hashCode() : 0)) * 29791)) * 31);
    }
}
