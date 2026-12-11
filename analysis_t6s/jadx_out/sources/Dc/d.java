package Dc;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1057a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f1058b;
    public final int c;

    public /* synthetic */ d(int i3, int i10, int i11) {
        this.f1057a = i11;
        this.f1058b = i3;
        this.c = i10;
    }

    public static b a(d dVar) {
        return new b(dVar.f1058b + dVar.c, 1, 0);
    }

    public static b b() {
        return new b(0, 1, 0);
    }

    public abstract byte[] c();

    public abstract byte[] d(int i3, byte[] bArr);

    public boolean e() {
        return false;
    }

    public d f() {
        throw new UnsupportedOperationException("This luminance source does not support rotation by 90 degrees.");
    }

    public String toString() {
        char c;
        switch (this.f1057a) {
            case 1:
                int i3 = this.f1058b;
                byte[] bArrD = new byte[i3];
                int i10 = this.c;
                StringBuilder sb2 = new StringBuilder((i3 + 1) * i10);
                for (int i11 = 0; i11 < i10; i11++) {
                    bArrD = d(i11, bArrD);
                    for (int i12 = 0; i12 < i3; i12++) {
                        int i13 = bArrD[i12] & 255;
                        if (i13 < 64) {
                            c = '#';
                        } else if (i13 < 128) {
                            c = '+';
                        } else {
                            c = i13 < 192 ? '.' : ' ';
                        }
                        sb2.append(c);
                    }
                    sb2.append('\n');
                }
                return sb2.toString();
            default:
                return super.toString();
        }
    }
}
