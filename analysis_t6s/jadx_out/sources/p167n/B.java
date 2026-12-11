package p167n;

import F6.b;
import android.util.Log;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.E;
import okio.Path;
import org.bouncycastle.pqc.crypto.xmss.a;
import org.bouncycastle.pqc.crypto.xmss.l;
import org.conscrypt.OpenSSLProvider;
import p130jd.C1922q;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class B {
    public static Object a(int i3, List list) {
        return list.get(list.size() - i3);
    }

    public static String b(int i3, String str) {
        return str + i3;
    }

    public static String c(StringBuilder sb2, LinkedHashMap linkedHashMap, char c) {
        sb2.append(linkedHashMap);
        sb2.append(c);
        return sb2.toString();
    }

    public static String d(Path path, String str) {
        return str + path;
    }

    public static StringBuilder e(OpenSSLProvider openSSLProvider, String str, String str2, String str3, String str4) {
        openSSLProvider.put(str, str2);
        openSSLProvider.put(str3, str4);
        return new StringBuilder();
    }

    public static Map f(String str, String str2) {
        return E.N(new Pair(str, str2));
    }

    public static C1922q g(String str) {
        return new C1922q(str).w();
    }

    public static void h(int i3, int i10, C1922q c1922q, HashMap map, Integer num) {
        map.put(num, new l(i3, i10, c1922q));
    }

    public static void i(int i3, String str, String str2) {
        Log.d(str2, str + i3);
    }

    public static void j(int i3, String str, HashMap map, String str2) {
        map.put(str2, new a(i3, str));
    }

    public static void k(StringBuilder sb2, int i3) {
        sb2.append(i3);
        b.i(sb2.toString());
    }

    public static void l(StringBuilder sb2, String str, String str2, OpenSSLProvider openSSLProvider, String str3) {
        sb2.append(str);
        sb2.append(str2);
        openSSLProvider.put(str3, sb2.toString());
    }
}
