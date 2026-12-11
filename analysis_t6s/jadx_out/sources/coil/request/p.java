package coil.request;

import android.graphics.drawable.Drawable;
import androidx.appcompat.widget.d1;
import coil.decode.DataSource;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class p extends k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Drawable f14428a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final j f14429b;
    public final DataSource c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p191p1.b f14430d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f14431e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f14432f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f14433g;

    public p(Drawable drawable, j jVar, DataSource dataSource, p191p1.b bVar, String str, boolean z10, boolean z11) {
        this.f14428a = drawable;
        this.f14429b = jVar;
        this.c = dataSource;
        this.f14430d = bVar;
        this.f14431e = str;
        this.f14432f = z10;
        this.f14433g = z11;
    }

    @Override // coil.request.k
    public final Drawable a() {
        return this.f14428a;
    }

    @Override // coil.request.k
    public final j b() {
        return this.f14429b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p)) {
            return false;
        }
        p pVar = (p) obj;
        return kotlin.jvm.internal.h.b(this.f14428a, pVar.f14428a) && kotlin.jvm.internal.h.b(this.f14429b, pVar.f14429b) && this.c == pVar.c && kotlin.jvm.internal.h.b(this.f14430d, pVar.f14430d) && kotlin.jvm.internal.h.b(this.f14431e, pVar.f14431e) && this.f14432f == pVar.f14432f && this.f14433g == pVar.f14433g;
    }

    public final int hashCode() {
        int iHashCode = (this.c.hashCode() + ((this.f14429b.hashCode() + (this.f14428a.hashCode() * 31)) * 31)) * 31;
        p191p1.b bVar = this.f14430d;
        int iHashCode2 = (iHashCode + (bVar != null ? bVar.hashCode() : 0)) * 31;
        String str = this.f14431e;
        return Boolean.hashCode(this.f14433g) + d1.e((iHashCode2 + (str != null ? str.hashCode() : 0)) * 31, 31, this.f14432f);
    }
}
