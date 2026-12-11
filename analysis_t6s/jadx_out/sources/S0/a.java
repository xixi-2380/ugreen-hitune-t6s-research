package S0;

import androidx.appcompat.widget.d1;
import java.util.Locale;
import kotlin.jvm.internal.h;
import kotlin.text.q;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f4611a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f4612b;
    public final boolean c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f4613d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f4614e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f4615f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f4616g;

    public a(String str, String str2, String str3, int i3, int i10, boolean z10) {
        this.f4611a = str;
        this.f4612b = str2;
        this.c = z10;
        this.f4613d = i3;
        this.f4614e = str3;
        this.f4615f = i10;
        Locale US = Locale.US;
        h.f(US, "US");
        String upperCase = str2.toUpperCase(US);
        h.f(upperCase, "this as java.lang.String).toUpperCase(locale)");
        this.f4616g = q.z0(upperCase, "INT", false) ? 3 : (q.z0(upperCase, "CHAR", false) || q.z0(upperCase, "CLOB", false) || q.z0(upperCase, "TEXT", false)) ? 2 : q.z0(upperCase, "BLOB", false) ? 5 : (q.z0(upperCase, "REAL", false) || q.z0(upperCase, "FLOA", false) || q.z0(upperCase, "DOUB", false)) ? 4 : 1;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (this.f4613d != aVar.f4613d) {
                return false;
            }
            int i3 = aVar.f4615f;
            String str = aVar.f4614e;
            if (!this.f4611a.equals(aVar.f4611a) || this.c != aVar.c) {
                return false;
            }
            String str2 = this.f4614e;
            int i10 = this.f4615f;
            if (i10 == 1 && i3 == 2 && str2 != null && !com.bumptech.glide.e.p(str2, str)) {
                return false;
            }
            if (i10 == 2 && i3 == 1 && str != null && !com.bumptech.glide.e.p(str, str2)) {
                return false;
            }
            if (i10 != 0 && i10 == i3) {
                if (str2 != null) {
                    if (!com.bumptech.glide.e.p(str2, str)) {
                        return false;
                    }
                } else if (str != null) {
                    return false;
                }
            }
            if (this.f4616g != aVar.f4616g) {
                return false;
            }
        }
        return true;
    }

    public final int hashCode() {
        return (((((this.f4611a.hashCode() * 31) + this.f4616g) * 31) + (this.c ? 1231 : 1237)) * 31) + this.f4613d;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Column{name='");
        sb2.append(this.f4611a);
        sb2.append("', type='");
        sb2.append(this.f4612b);
        sb2.append("', affinity='");
        sb2.append(this.f4616g);
        sb2.append("', notNull=");
        sb2.append(this.c);
        sb2.append(", primaryKeyPosition=");
        sb2.append(this.f4613d);
        sb2.append(", defaultValue='");
        String str = this.f4614e;
        if (str == null) {
            str = "undefined";
        }
        return d1.p(str, "'}", sb2);
    }
}
