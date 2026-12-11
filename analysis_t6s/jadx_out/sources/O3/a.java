package O3;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3873a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f3874b;

    public static String a(int i3) {
        StringBuilder sb2 = new StringBuilder(4);
        sb2.append((char) ((i3 >> 24) & 255));
        sb2.append((char) ((i3 >> 16) & 255));
        sb2.append((char) ((i3 >> 8) & 255));
        sb2.append((char) (i3 & 255));
        return sb2.toString();
    }

    public static int j(int i3) {
        return (i3 >> 24) & 255;
    }

    public boolean b(int i3) {
        return (this.f3874b & i3) == i3;
    }

    public abstract int c();

    public abstract int d();

    public abstract int f();

    public abstract int g();

    public abstract int i();

    public String toString() {
        switch (this.f3873a) {
            case 2:
                return a(this.f3874b);
            default:
                return super.toString();
        }
    }

    public /* synthetic */ a(int i3, int i10) {
        this.f3873a = i10;
        this.f3874b = i3;
    }
}
