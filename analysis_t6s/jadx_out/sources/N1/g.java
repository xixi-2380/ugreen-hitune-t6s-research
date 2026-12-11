package N1;

import java.security.MessageDigest;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class g implements d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p071f2.b f3516b = new p071f2.b(0);

    @Override // N1.d
    public final void b(MessageDigest messageDigest) {
        int i3 = 0;
        while (true) {
            p071f2.b bVar = this.f3516b;
            if (i3 >= bVar.c) {
                return;
            }
            f fVar = (f) bVar.f(i3);
            Object objJ = this.f3516b.j(i3);
            e eVar = fVar.f3514b;
            if (fVar.f3515d == null) {
                fVar.f3515d = fVar.c.getBytes(d.f3511a);
            }
            eVar.d(fVar.f3515d, objJ, messageDigest);
            i3++;
        }
    }

    public final Object c(f fVar) {
        p071f2.b bVar = this.f3516b;
        return bVar.containsKey(fVar) ? bVar.get(fVar) : fVar.f3513a;
    }

    @Override // N1.d
    public final boolean equals(Object obj) {
        if (obj instanceof g) {
            return this.f3516b.equals(((g) obj).f3516b);
        }
        return false;
    }

    @Override // N1.d
    public final int hashCode() {
        return this.f3516b.hashCode();
    }

    public final String toString() {
        return "Options{values=" + this.f3516b + '}';
    }
}
