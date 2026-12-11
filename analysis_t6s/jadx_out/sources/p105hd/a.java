package p105hd;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class a extends p195p6.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final char f30835e;

    public a(char c) {
        this.f30835e = c;
    }

    @Override // p105hd.d
    public final int a(char[] cArr, int i3) {
        return this.f30835e == cArr[i3] ? 1 : 0;
    }

    public final String toString() {
        return super.toString() + "['" + this.f30835e + "']";
    }
}
