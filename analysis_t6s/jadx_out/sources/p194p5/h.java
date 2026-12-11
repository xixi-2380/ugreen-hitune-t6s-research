package p194p5;

import Ac.c;
import com.google.zxing.f;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class h extends a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Pattern f37076f = Pattern.compile("[a-zA-Z0-9@.!#$%&'*+\\-/=?^_`{|}~]+");

    @Override // p194p5.m
    public final c d(f fVar) {
        String[] strArrB;
        String strA = m.a(fVar);
        if (!strA.startsWith("MATMSG:") || (strArrB = m.b("TO:", strA, ';', true)) == null) {
            return null;
        }
        for (String str : strArrB) {
            if (str == null || !f37076f.matcher(str).matches() || str.indexOf(64) < 0) {
                return null;
            }
        }
        String[] strArrB2 = m.b("SUB:", strA, ';', false);
        String str2 = strArrB2 == null ? null : strArrB2[0];
        String[] strArrB3 = m.b("BODY:", strA, ';', false);
        return new f(strArrB, null, null, str2, strArrB3 != null ? strArrB3[0] : null);
    }
}
