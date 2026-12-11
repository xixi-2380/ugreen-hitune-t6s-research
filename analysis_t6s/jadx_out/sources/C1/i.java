package C1;

import androidx.appcompat.widget.d1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f552a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f553b;
    public String c;

    public /* synthetic */ i() {
    }

    public boolean equals(Object obj) {
        switch (this.f552a) {
            case 0:
                if (!(obj instanceof androidx.core.util.b)) {
                    return false;
                }
                if (this.f553b != null) {
                    throw null;
                }
                if (this.c == null) {
                    return true;
                }
                throw null;
            default:
                return super.equals(obj);
        }
    }

    public int hashCode() {
        switch (this.f552a) {
            case 0:
                String str = this.f553b;
                int iHashCode = str == null ? 0 : str.hashCode();
                String str2 = this.c;
                return iHashCode ^ (str2 != null ? str2.hashCode() : 0);
            default:
                return super.hashCode();
        }
    }

    public final String toString() {
        switch (this.f552a) {
            case 0:
                return "Pair{" + ((Object) this.f553b) + " " + ((Object) this.c) + "}";
            default:
                StringBuilder sb2 = new StringBuilder();
                sb2.append(this.f553b);
                sb2.append("(");
                return d1.p(this.c, ")", sb2);
        }
    }

    public i(String str, String str2) {
        this.f553b = str;
        this.c = str2;
    }
}
