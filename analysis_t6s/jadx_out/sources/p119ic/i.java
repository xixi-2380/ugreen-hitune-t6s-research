package p119ic;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class i extends g {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final i f31158d = new i(1, 0, 1);

    public final boolean contains(int i3) {
        return this.f31153a <= i3 && i3 <= this.f31154b;
    }

    @Override // p119ic.g
    public final boolean equals(Object obj) {
        if (!(obj instanceof i)) {
            return false;
        }
        if (isEmpty() && ((i) obj).isEmpty()) {
            return true;
        }
        i iVar = (i) obj;
        return this.f31153a == iVar.f31153a && this.f31154b == iVar.f31154b;
    }

    @Override // p119ic.g
    public final int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (this.f31153a * 31) + this.f31154b;
    }

    @Override // p119ic.g
    public final boolean isEmpty() {
        return this.f31153a > this.f31154b;
    }

    @Override // p119ic.g
    public final String toString() {
        return this.f31153a + ".." + this.f31154b;
    }
}
