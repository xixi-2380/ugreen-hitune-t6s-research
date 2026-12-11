package androidx.core.os;

import android.os.LocaleList;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final c f12676b = new c(new d(new LocaleList(new Locale[0])));

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f12677a;

    public c(d dVar) {
        this.f12677a = dVar;
    }

    public static c a(String str) {
        if (str == null || str.isEmpty()) {
            return f12676b;
        }
        String[] strArrSplit = str.split(",", -1);
        int length = strArrSplit.length;
        Locale[] localeArr = new Locale[length];
        for (int i3 = 0; i3 < length; i3++) {
            String str2 = strArrSplit[i3];
            int i10 = b.f12675a;
            localeArr[i3] = Locale.forLanguageTag(str2);
        }
        return new c(new d(new LocaleList(localeArr)));
    }

    public final boolean equals(Object obj) {
        if (obj instanceof c) {
            return this.f12677a.equals(((c) obj).f12677a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f12677a.f12678a.hashCode();
    }

    public final String toString() {
        return this.f12677a.f12678a.toString();
    }
}
