package androidx.compose.ui.text;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final long f12370a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f12371b = 0;

    static {
        T.n[] nVarArr = T.m.f4798b;
        f12370a = T.m.c;
    }

    public static final n a(n nVar, int i3, int i10, long j, androidx.compose.ui.text.style.o oVar, p pVar, androidx.compose.ui.text.style.g gVar, int i11, int i12, androidx.compose.ui.text.style.p pVar2) {
        long j2;
        androidx.compose.ui.text.style.o oVar2 = oVar;
        p pVar3 = pVar;
        androidx.compose.ui.text.style.g gVar2 = gVar;
        int i13 = i11;
        int i14 = i12;
        if (i3 == Integer.MIN_VALUE || i3 == nVar.f12362a) {
            if (G2.a.B(j)) {
                j2 = j;
            } else {
                j2 = j;
                if (T.m.a(j2, nVar.c)) {
                }
            }
            if ((oVar2 == null || oVar2.equals(nVar.f12364d)) && ((i10 == Integer.MIN_VALUE || i10 == nVar.f12363b) && ((pVar3 == null || pVar3.equals(nVar.f12365e)) && ((gVar2 == null || gVar2.equals(nVar.f12366f)) && ((i13 == 0 || i13 == nVar.f12367g) && ((i14 == Integer.MIN_VALUE || i14 == nVar.f12368h) && (pVar2 == null || pVar2.equals(nVar.f12369i)))))))) {
                return nVar;
            }
        } else {
            j2 = j;
        }
        long j3 = G2.a.B(j2) ? nVar.c : j2;
        if (oVar2 == null) {
            oVar2 = nVar.f12364d;
        }
        if (i3 == Integer.MIN_VALUE) {
            i3 = nVar.f12362a;
        }
        int i15 = i10 == Integer.MIN_VALUE ? nVar.f12363b : i10;
        p pVar4 = nVar.f12365e;
        if (pVar4 != null && pVar3 == null) {
            pVar3 = pVar4;
        }
        if (gVar2 == null) {
            gVar2 = nVar.f12366f;
        }
        if (i13 == 0) {
            i13 = nVar.f12367g;
        }
        if (i14 == Integer.MIN_VALUE) {
            i14 = nVar.f12368h;
        }
        return new n(i3, i15, j3, oVar2, pVar3, gVar2, i13, i14, pVar2 == null ? nVar.f12369i : pVar2);
    }
}
