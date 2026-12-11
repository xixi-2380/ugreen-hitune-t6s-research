package p071f2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Class f30305a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Class f30306b;
    public Class c;

    public l(Class cls, Class cls2, Class cls3) {
        this.f30305a = cls;
        this.f30306b = cls2;
        this.c = cls3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || l.class != obj.getClass()) {
            return false;
        }
        l lVar = (l) obj;
        return this.f30305a.equals(lVar.f30305a) && this.f30306b.equals(lVar.f30306b) && n.b(this.c, lVar.c);
    }

    public final int hashCode() {
        int iHashCode = (this.f30306b.hashCode() + (this.f30305a.hashCode() * 31)) * 31;
        Class cls = this.c;
        return iHashCode + (cls != null ? cls.hashCode() : 0);
    }

    public final String toString() {
        return "MultiClassKey{first=" + this.f30305a + ", second=" + this.f30306b + '}';
    }
}
