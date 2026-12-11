package p130jd;

import java.util.HashMap;
import java.util.Locale;

/* JADX INFO: loaded from: classes5.dex */
public abstract class o0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final HashMap f33685a = new HashMap();

    static {
        if ("en".equalsIgnoreCase(Locale.getDefault().getLanguage())) {
            Locale.getDefault();
            return;
        }
        Locale[] availableLocales = Locale.getAvailableLocales();
        for (int i3 = 0; i3 != availableLocales.length; i3++) {
            if ("en".equalsIgnoreCase(availableLocales[i3].getLanguage())) {
                Locale locale = availableLocales[i3];
                return;
            }
        }
        Locale.getDefault();
    }
}
