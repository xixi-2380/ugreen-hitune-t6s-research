package Ea;

import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Locale f1347a = Locale.CHINA;

    public static String a(int i3) {
        String[] strArr = b.f1349b;
        Locale locale = Locale.US;
        Locale locale2 = f1347a;
        if (locale2.equals(locale)) {
            strArr = b.f1350d;
        } else if (locale2.equals(Locale.TRADITIONAL_CHINESE)) {
            strArr = b.f1352f;
        }
        return (i3 < 0 || i3 >= strArr.length) ? "" : strArr[i3];
    }
}
