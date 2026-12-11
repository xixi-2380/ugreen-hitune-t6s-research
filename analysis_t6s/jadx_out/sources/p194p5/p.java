package p194p5;

import Ac.c;
import com.google.zxing.f;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class p extends m {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final Pattern f37100f = Pattern.compile("[-._~:/?#\\[\\]@!$&'()*+,;=%A-Za-z0-9]+");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Pattern f37101g = Pattern.compile(":/*([^/@]+)@[^/]+");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Pattern f37102h = Pattern.compile("[a-zA-Z][a-zA-Z0-9+-.]+:");

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final Pattern f37103i = Pattern.compile("([a-zA-Z0-9\\-]+\\.){1,6}[a-zA-Z]{2,}(:\\d{1,5})?(/|\\?|$)");

    public static boolean g(String str) {
        if (str.contains(" ")) {
            return false;
        }
        Matcher matcher = f37102h.matcher(str);
        if (matcher.find() && matcher.start() == 0) {
            return true;
        }
        Matcher matcher2 = f37103i.matcher(str);
        return matcher2.find() && matcher2.start() == 0;
    }

    @Override // p194p5.m
    public final c d(f fVar) {
        String strA = m.a(fVar);
        if (strA.startsWith("URL:") || strA.startsWith("URI:")) {
            return new o(strA.substring(4).trim(), null);
        }
        String strTrim = strA.trim();
        if (g(strTrim) && f37100f.matcher(strTrim).matches() && !f37101g.matcher(strTrim).find()) {
            return new o(strTrim, null);
        }
        return null;
    }
}
