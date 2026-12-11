package B4;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f303a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f304b;

    public /* synthetic */ w(int i3, long j) {
        this.f303a = i3;
        this.f304b = j;
    }

    public static w a(int i3, int i10, String str) {
        if (i3 >= i10) {
            return null;
        }
        long j = 0;
        int i11 = i3;
        while (i11 < i10) {
            char cCharAt = str.charAt(i11);
            if (cCharAt < '0' || cCharAt > '9') {
                break;
            }
            j = (j * 10) + ((long) (cCharAt - '0'));
            if (j > 2147483647L) {
                return null;
            }
            i11++;
        }
        if (i11 == i3) {
            return null;
        }
        return new w(j, i11);
    }

    public static w b(R3.k kVar, C4.w wVar) {
        kVar.a(0, 8, wVar.f646b);
        wVar.A(0);
        return new w(wVar.f(), wVar.i());
    }

    public w(long j, int i3) {
        this.f304b = j;
        this.f303a = i3;
    }
}
