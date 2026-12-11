package coil.request;

import android.graphics.Bitmap;
import androidx.appcompat.widget.d1;
import coil.p039size.Precision;
import kotlinx.coroutines.AbstractC2133w;
import kotlinx.coroutines.L;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AbstractC2133w f14349a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final AbstractC2133w f14350b;
    public final AbstractC2133w c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AbstractC2133w f14351d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p228s1.b f14352e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Precision f14353f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Bitmap.Config f14354g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f14355h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final CachePolicy f14356i;
    public final CachePolicy j;
    public final CachePolicy k;

    public b() {
        Zc.e eVar = L.f35054a;
        kotlinx.coroutines.android.d dVar = kotlinx.coroutines.internal.m.f35302a.f35075f;
        Zc.d dVar2 = L.f35055b;
        Precision precision = Precision.AUTOMATIC;
        Bitmap.Config config = coil.util.k.f14465b;
        CachePolicy cachePolicy = CachePolicy.ENABLED;
        this.f14349a = dVar;
        this.f14350b = dVar2;
        this.c = dVar2;
        this.f14351d = dVar2;
        this.f14352e = p228s1.d.f37575a;
        this.f14353f = precision;
        this.f14354g = config;
        this.f14355h = true;
        this.f14356i = cachePolicy;
        this.j = cachePolicy;
        this.k = cachePolicy;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return kotlin.jvm.internal.h.b(this.f14349a, bVar.f14349a) && kotlin.jvm.internal.h.b(this.f14350b, bVar.f14350b) && kotlin.jvm.internal.h.b(this.c, bVar.c) && kotlin.jvm.internal.h.b(this.f14351d, bVar.f14351d) && kotlin.jvm.internal.h.b(this.f14352e, bVar.f14352e) && this.f14353f == bVar.f14353f && this.f14354g == bVar.f14354g && this.f14355h == bVar.f14355h && this.f14356i == bVar.f14356i && this.j == bVar.j && this.k == bVar.k;
    }

    public final int hashCode() {
        int iHashCode = (this.f14351d.hashCode() + ((this.c.hashCode() + ((this.f14350b.hashCode() + (this.f14349a.hashCode() * 31)) * 31)) * 31)) * 31;
        this.f14352e.getClass();
        return this.k.hashCode() + ((this.j.hashCode() + ((this.f14356i.hashCode() + d1.e(d1.e((this.f14354g.hashCode() + ((this.f14353f.hashCode() + ((p228s1.b.class.hashCode() + iHashCode) * 31)) * 31)) * 31, 31, this.f14355h), 923521, false)) * 31)) * 31);
    }
}
