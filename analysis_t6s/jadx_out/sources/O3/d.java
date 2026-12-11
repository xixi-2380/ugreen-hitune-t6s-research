package O3;

import C4.AbstractC0166a;
import android.text.TextUtils;
import androidx.compose.foundation.text.o;
import com.google.android.exoplayer2.C1155y;
import com.jieli.jl_rcsp.BuildConfig;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f3880a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C1155y f3881b;
    public final C1155y c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f3882d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f3883e;

    public d(String str, C1155y c1155y, C1155y c1155y2, int i3, int i10) {
        AbstractC0166a.e(i3 == 0 || i10 == 0);
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException();
        }
        this.f3880a = str;
        c1155y.getClass();
        this.f3881b = c1155y;
        c1155y2.getClass();
        this.c = c1155y2;
        this.f3882d = i3;
        this.f3883e = i10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && d.class == obj.getClass()) {
            d dVar = (d) obj;
            if (this.f3882d == dVar.f3882d && this.f3883e == dVar.f3883e && this.f3880a.equals(dVar.f3880a) && this.f3881b.equals(dVar.f3881b) && this.c.equals(dVar.c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.f3881b.hashCode() + o.d((((BuildConfig.VERSION_CODE + this.f3882d) * 31) + this.f3883e) * 31, 31, this.f3880a)) * 31);
    }
}
