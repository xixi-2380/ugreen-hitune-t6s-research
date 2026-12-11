package I6;

import Z6.j;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final boolean f2691a = p000a.a.f6898b;

    public static boolean a(int i3) {
        if (i3 == 4 || i3 == 6 || i3 == 7 || i3 == 8 || i3 == 13 || i3 == 10) {
            return true;
        }
        F6.b.j(String.format("not support section size check for ic:0x%02X", Integer.valueOf(i3)), f2691a);
        return false;
    }

    public static boolean b(P6.a aVar, j jVar) {
        if (jVar == null) {
            return true;
        }
        int i3 = jVar.f6741e;
        int i10 = aVar.f4091m;
        if (i3 <= 0 || i10 <= i3) {
            F6.b.j("section size validate ok: " + i10, f2691a);
            return true;
        }
        Locale locale = Locale.US;
        F6.b.k("image size(" + i10 + ") is exceed the limit of section size(" + i3 + ")");
        return false;
    }
}
