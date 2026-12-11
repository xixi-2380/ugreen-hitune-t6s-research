package p194p5;

import androidx.compose.foundation.text.o;
import com.google.zxing.f;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class c extends a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f37051f;

    public /* synthetic */ c(int i3) {
        this.f37051f = i3;
    }

    @Override // p194p5.m
    public final Ac.c d(f fVar) {
        String[] strArrB;
        switch (this.f37051f) {
            case 0:
                String strA = m.a(fVar);
                if (!strA.startsWith("MECARD:") || (strArrB = m.b("N:", strA, ';', true)) == null) {
                    return null;
                }
                String str = strArrB[0];
                int iIndexOf = str.indexOf(44);
                if (iIndexOf >= 0) {
                    str = str.substring(iIndexOf + 1) + ' ' + str.substring(0, iIndexOf);
                }
                String[] strArrB2 = m.b("SOUND:", strA, ';', true);
                String str2 = strArrB2 == null ? null : strArrB2[0];
                String[] strArrB3 = m.b("TEL:", strA, ';', true);
                String[] strArrB4 = m.b("EMAIL:", strA, ';', true);
                String[] strArrB5 = m.b("NOTE:", strA, ';', false);
                String str3 = strArrB5 == null ? null : strArrB5[0];
                String[] strArrB6 = m.b("ADR:", strA, ';', true);
                String[] strArrB7 = m.b("BDAY:", strA, ';', true);
                String str4 = strArrB7 == null ? null : strArrB7[0];
                String str5 = (str4 != null && 8 == str4.length() && m.f37094b.matcher(str4).matches()) ? str4 : null;
                String[] strArrB8 = m.b("URL:", strA, ';', true);
                String[] strArrB9 = m.b("ORG:", strA, ';', true);
                return new d(str != null ? new String[]{str} : null, null, str2, strArrB3, null, strArrB4, null, null, str3, strArrB6, null, strArrB9 == null ? null : strArrB9[0], str5, null, strArrB8, null);
            case 1:
                String strA2 = m.a(fVar);
                if (!strA2.startsWith("BIZCARD:")) {
                    return null;
                }
                String[] strArrB10 = m.b("N:", strA2, ';', true);
                String strG = strArrB10 == null ? null : strArrB10[0];
                String[] strArrB11 = m.b("X:", strA2, ';', true);
                String str6 = strArrB11 == null ? null : strArrB11[0];
                if (strG == null) {
                    strG = str6;
                } else if (str6 != null) {
                    strG = o.g(' ', strG, str6);
                }
                String[] strArrB12 = m.b("T:", strA2, ';', true);
                String str7 = strArrB12 == null ? null : strArrB12[0];
                String[] strArrB13 = m.b("C:", strA2, ';', true);
                String str8 = strArrB13 == null ? null : strArrB13[0];
                String[] strArrB14 = m.b("A:", strA2, ';', true);
                String[] strArrB15 = m.b("B:", strA2, ';', true);
                String str9 = strArrB15 == null ? null : strArrB15[0];
                String[] strArrB16 = m.b("M:", strA2, ';', true);
                String str10 = strArrB16 == null ? null : strArrB16[0];
                String[] strArrB17 = m.b("F:", strA2, ';', true);
                String str11 = strArrB17 == null ? null : strArrB17[0];
                String[] strArrB18 = m.b("E:", strA2, ';', true);
                String str12 = strArrB18 == null ? null : strArrB18[0];
                String[] strArr = strG == null ? null : new String[]{strG};
                ArrayList arrayList = new ArrayList(3);
                if (str9 != null) {
                    arrayList.add(str9);
                }
                if (str10 != null) {
                    arrayList.add(str10);
                }
                if (str11 != null) {
                    arrayList.add(str11);
                }
                int size = arrayList.size();
                return new d(strArr, null, null, size == 0 ? null : (String[]) arrayList.toArray(new String[size]), null, str12 != null ? new String[]{str12} : null, null, null, null, strArrB14, null, str8, null, str7, null, null);
            default:
                String str13 = fVar.f22152a;
                if (str13.startsWith("MEBKM:")) {
                    String strC = m.c("TITLE:", str13, ';', true);
                    String[] strArrB19 = m.b("URL:", str13, ';', true);
                    if (strArrB19 != null) {
                        String str14 = strArrB19[0];
                        if (p.g(str14)) {
                            return new o(str14, strC);
                        }
                    }
                }
                return null;
        }
    }
}
