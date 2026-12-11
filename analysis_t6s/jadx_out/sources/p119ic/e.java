package p119ic;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class e implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f31151a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f31152b;

    public e(float f10, float f11) {
        this.f31151a = f10;
        this.f31152b = f11;
    }

    public final boolean a() {
        return this.f31151a > this.f31152b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean b(Comparable comparable, Comparable comparable2) {
        return ((Number) comparable).floatValue() <= ((Number) comparable2).floatValue();
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof e)) {
            return false;
        }
        if (a() && ((e) obj).a()) {
            return true;
        }
        e eVar = (e) obj;
        return this.f31151a == eVar.f31151a && this.f31152b == eVar.f31152b;
    }

    public final int hashCode() {
        if (a()) {
            return -1;
        }
        return Float.hashCode(this.f31152b) + (Float.hashCode(this.f31151a) * 31);
    }

    public final String toString() {
        return this.f31151a + ".." + this.f31152b;
    }
}
