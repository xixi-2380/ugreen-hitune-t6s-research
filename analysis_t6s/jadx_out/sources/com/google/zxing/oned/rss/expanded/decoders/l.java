package com.google.zxing.oned.rss.expanded.decoders;

import androidx.compose.foundation.text.o;
import com.google.android.exoplayer2.AbstractC1141j;
import com.google.zxing.NotFoundException;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final HashMap f22205a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final HashMap f22206b;
    public static final HashMap c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final HashMap f22207d;

    static {
        HashMap map = new HashMap();
        f22205a = map;
        map.put("00", k.a(18));
        map.put("01", k.a(14));
        map.put("02", k.a(14));
        map.put("10", k.b(20));
        map.put("11", k.a(6));
        map.put("12", k.a(6));
        map.put("13", k.a(6));
        map.put("15", k.a(6));
        map.put("16", k.a(6));
        map.put("17", k.a(6));
        map.put("20", k.a(2));
        map.put("21", k.b(20));
        AbstractC1141j.v(29, map, "22", 8, "30");
        map.put("37", k.b(8));
        for (int i3 = 90; i3 <= 99; i3++) {
            f22205a.put(String.valueOf(i3), k.b(30));
        }
        HashMap map2 = new HashMap();
        f22206b = map2;
        AbstractC1141j.v(28, map2, "235", 30, "240");
        AbstractC1141j.v(30, map2, "241", 6, "242");
        AbstractC1141j.v(20, map2, "243", 30, "250");
        AbstractC1141j.v(30, map2, "251", 30, "253");
        AbstractC1141j.v(20, map2, "254", 25, "255");
        AbstractC1141j.v(30, map2, "400", 30, "401");
        map2.put("402", k.a(17));
        map2.put("403", k.b(30));
        map2.put("410", k.a(13));
        map2.put("411", k.a(13));
        map2.put("412", k.a(13));
        map2.put("413", k.a(13));
        map2.put("414", k.a(13));
        map2.put("415", k.a(13));
        map2.put("416", k.a(13));
        map2.put("417", k.a(13));
        AbstractC1141j.v(20, map2, "420", 15, "421");
        map2.put("422", k.a(3));
        map2.put("423", k.b(15));
        map2.put("424", k.a(3));
        map2.put("425", k.b(15));
        map2.put("426", k.a(3));
        map2.put("427", k.b(3));
        AbstractC1141j.v(20, map2, "710", 20, "711");
        AbstractC1141j.v(20, map2, "712", 20, "713");
        map2.put("714", k.b(20));
        map2.put("715", k.b(20));
        c = new HashMap();
        for (int i10 = 310; i10 <= 316; i10++) {
            c.put(String.valueOf(i10), k.a(6));
        }
        for (int i11 = 320; i11 <= 337; i11++) {
            c.put(String.valueOf(i11), k.a(6));
        }
        for (int i12 = 340; i12 <= 357; i12++) {
            c.put(String.valueOf(i12), k.a(6));
        }
        for (int i13 = 360; i13 <= 369; i13++) {
            c.put(String.valueOf(i13), k.a(6));
        }
        HashMap map3 = c;
        AbstractC1141j.v(15, map3, "390", 18, "391");
        AbstractC1141j.v(15, map3, "392", 18, "393");
        map3.put("394", k.a(4));
        map3.put("395", k.a(6));
        map3.put("703", k.b(30));
        map3.put("723", k.b(30));
        HashMap map4 = new HashMap();
        f22207d = map4;
        AbstractC1141j.v(35, map4, "4300", 35, "4301");
        AbstractC1141j.v(70, map4, "4302", 70, "4303");
        AbstractC1141j.v(70, map4, "4304", 70, "4305");
        map4.put("4306", k.b(70));
        map4.put("4307", k.a(2));
        map4.put("4308", k.b(30));
        map4.put("4309", k.a(20));
        AbstractC1141j.v(35, map4, "4310", 35, "4311");
        AbstractC1141j.v(70, map4, "4312", 70, "4313");
        AbstractC1141j.v(70, map4, "4314", 70, "4315");
        map4.put("4316", k.b(70));
        map4.put("4317", k.a(2));
        AbstractC1141j.v(20, map4, "4318", 30, "4319");
        map4.put("4320", k.b(35));
        map4.put("4321", k.a(1));
        map4.put("4322", k.a(1));
        map4.put("4323", k.a(1));
        map4.put("4324", k.a(10));
        map4.put("4325", k.a(10));
        map4.put("4326", k.a(6));
        map4.put("7001", k.a(13));
        map4.put("7002", k.b(30));
        map4.put("7003", k.a(10));
        AbstractC1141j.v(4, map4, "7004", 12, "7005");
        map4.put("7006", k.a(6));
        map4.put("7007", k.b(12));
        AbstractC1141j.v(3, map4, "7008", 10, "7009");
        AbstractC1141j.v(2, map4, "7010", 10, "7011");
        AbstractC1141j.v(20, map4, "7020", 20, "7021");
        AbstractC1141j.v(20, map4, "7022", 30, "7023");
        map4.put("7040", k.a(4));
        map4.put("7240", k.b(20));
        map4.put("8001", k.a(14));
        map4.put("8002", k.b(20));
        AbstractC1141j.v(30, map4, "8003", 30, "8004");
        map4.put("8005", k.a(6));
        map4.put("8006", k.a(18));
        AbstractC1141j.v(34, map4, "8007", 12, "8008");
        AbstractC1141j.v(50, map4, "8009", 30, "8010");
        AbstractC1141j.v(12, map4, "8011", 20, "8012");
        map4.put("8013", k.b(25));
        map4.put("8017", k.a(18));
        map4.put("8018", k.a(18));
        map4.put("8019", k.b(10));
        map4.put("8020", k.b(25));
        map4.put("8026", k.a(18));
        map4.put("8100", k.a(6));
        map4.put("8101", k.a(10));
        map4.put("8102", k.a(2));
        map4.put("8110", k.b(70));
        map4.put("8111", k.a(4));
        map4.put("8112", k.b(70));
        map4.put("8200", k.b(70));
    }

    public static String a(String str) {
        if (str.isEmpty()) {
            return null;
        }
        if (str.length() < 2) {
            throw NotFoundException.getNotFoundInstance();
        }
        k kVar = (k) f22205a.get(str.substring(0, 2));
        if (kVar != null) {
            int i3 = kVar.f22204b;
            return kVar.f22203a ? c(2, i3, str) : b(2, i3, str);
        }
        if (str.length() < 3) {
            throw NotFoundException.getNotFoundInstance();
        }
        String strSubstring = str.substring(0, 3);
        k kVar2 = (k) f22206b.get(strSubstring);
        if (kVar2 != null) {
            int i10 = kVar2.f22204b;
            return kVar2.f22203a ? c(3, i10, str) : b(3, i10, str);
        }
        if (str.length() < 4) {
            throw NotFoundException.getNotFoundInstance();
        }
        k kVar3 = (k) c.get(strSubstring);
        if (kVar3 != null) {
            int i11 = kVar3.f22204b;
            return kVar3.f22203a ? c(4, i11, str) : b(4, i11, str);
        }
        k kVar4 = (k) f22207d.get(str.substring(0, 4));
        if (kVar4 == null) {
            throw NotFoundException.getNotFoundInstance();
        }
        int i12 = kVar4.f22204b;
        return kVar4.f22203a ? c(4, i12, str) : b(4, i12, str);
    }

    public static String b(int i3, int i10, String str) throws NotFoundException {
        if (str.length() < i3) {
            throw NotFoundException.getNotFoundInstance();
        }
        String strSubstring = str.substring(0, i3);
        int i11 = i10 + i3;
        if (str.length() < i11) {
            throw NotFoundException.getNotFoundInstance();
        }
        String strSubstring2 = str.substring(i3, i11);
        String str2 = "(" + strSubstring + ')' + strSubstring2;
        String strA = a(str.substring(i11));
        return strA == null ? str2 : o.m(str2, strA);
    }

    public static String c(int i3, int i10, String str) {
        String strSubstring = str.substring(0, i3);
        int iMin = Math.min(str.length(), i10 + i3);
        String strSubstring2 = str.substring(i3, iMin);
        String str2 = "(" + strSubstring + ')' + strSubstring2;
        String strA = a(str.substring(iMin));
        return strA == null ? str2 : o.m(str2, strA);
    }
}
