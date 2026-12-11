package p030c4;

import android.text.TextUtils;
import androidx.compose.foundation.text.o;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f14057a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f14058b;
    public final boolean c;

    public g(String str, boolean z10, boolean z11) {
        this.f14057a = str;
        this.f14058b = z10;
        this.c = z11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || obj.getClass() != g.class) {
            return false;
        }
        g gVar = (g) obj;
        return TextUtils.equals(this.f14057a, gVar.f14057a) && this.f14058b == gVar.f14058b && this.c == gVar.c;
    }

    public final int hashCode() {
        return ((o.d(31, 31, this.f14057a) + (this.f14058b ? 1231 : 1237)) * 31) + (this.c ? 1231 : 1237);
    }
}
