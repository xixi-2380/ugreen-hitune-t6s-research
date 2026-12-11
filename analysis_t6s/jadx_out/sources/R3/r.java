package R3;

import com.google.android.exoplayer2.AbstractC1141j;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final t f4486a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final t f4487b;

    public r(t tVar, t tVar2) {
        this.f4486a = tVar;
        this.f4487b = tVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && r.class == obj.getClass()) {
            r rVar = (r) obj;
            if (this.f4486a.equals(rVar.f4486a) && this.f4487b.equals(rVar.f4487b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f4487b.hashCode() + (this.f4486a.hashCode() * 31);
    }

    public final String toString() {
        String string;
        t tVar = this.f4486a;
        String strValueOf = String.valueOf(tVar);
        t tVar2 = this.f4487b;
        if (tVar.equals(tVar2)) {
            string = "";
        } else {
            String strValueOf2 = String.valueOf(tVar2);
            StringBuilder sb2 = new StringBuilder(strValueOf2.length() + 2);
            sb2.append(", ");
            sb2.append(strValueOf2);
            string = sb2.toString();
        }
        StringBuilder sb3 = new StringBuilder(AbstractC1141j.b(strValueOf.length() + 2, string));
        sb3.append("[");
        sb3.append(strValueOf);
        sb3.append(string);
        sb3.append("]");
        return sb3.toString();
    }
}
