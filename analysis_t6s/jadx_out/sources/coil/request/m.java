package coil.request;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import android.os.Build;
import androidx.appcompat.widget.d1;
import coil.p039size.Scale;
import okhttp3.Headers;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Context f14414a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Bitmap.Config f14415b;
    public final ColorSpace c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final coil.p039size.f f14416d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Scale f14417e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f14418f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f14419g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f14420h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final String f14421i;
    public final Headers j;
    public final q k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final n f14422l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final CachePolicy f14423m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final CachePolicy f14424n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final CachePolicy f14425o;

    public m(Context context, Bitmap.Config config, ColorSpace colorSpace, coil.p039size.f fVar, Scale scale, boolean z10, boolean z11, boolean z12, String str, Headers headers, q qVar, n nVar, CachePolicy cachePolicy, CachePolicy cachePolicy2, CachePolicy cachePolicy3) {
        this.f14414a = context;
        this.f14415b = config;
        this.c = colorSpace;
        this.f14416d = fVar;
        this.f14417e = scale;
        this.f14418f = z10;
        this.f14419g = z11;
        this.f14420h = z12;
        this.f14421i = str;
        this.j = headers;
        this.k = qVar;
        this.f14422l = nVar;
        this.f14423m = cachePolicy;
        this.f14424n = cachePolicy2;
        this.f14425o = cachePolicy3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        if (kotlin.jvm.internal.h.b(this.f14414a, mVar.f14414a) && this.f14415b == mVar.f14415b) {
            return (Build.VERSION.SDK_INT < 26 || kotlin.jvm.internal.h.b(this.c, mVar.c)) && kotlin.jvm.internal.h.b(this.f14416d, mVar.f14416d) && this.f14417e == mVar.f14417e && this.f14418f == mVar.f14418f && this.f14419g == mVar.f14419g && this.f14420h == mVar.f14420h && kotlin.jvm.internal.h.b(this.f14421i, mVar.f14421i) && kotlin.jvm.internal.h.b(this.j, mVar.j) && kotlin.jvm.internal.h.b(this.k, mVar.k) && kotlin.jvm.internal.h.b(this.f14422l, mVar.f14422l) && this.f14423m == mVar.f14423m && this.f14424n == mVar.f14424n && this.f14425o == mVar.f14425o;
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (this.f14415b.hashCode() + (this.f14414a.hashCode() * 31)) * 31;
        ColorSpace colorSpace = this.c;
        int iE = d1.e(d1.e(d1.e((this.f14417e.hashCode() + ((this.f14416d.hashCode() + ((iHashCode + (colorSpace != null ? colorSpace.hashCode() : 0)) * 31)) * 31)) * 31, 31, this.f14418f), 31, this.f14419g), 31, this.f14420h);
        String str = this.f14421i;
        return this.f14425o.hashCode() + ((this.f14424n.hashCode() + ((this.f14423m.hashCode() + ((this.f14422l.f14427a.hashCode() + ((this.k.f14435a.hashCode() + ((this.j.hashCode() + ((iE + (str != null ? str.hashCode() : 0)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31);
    }
}
