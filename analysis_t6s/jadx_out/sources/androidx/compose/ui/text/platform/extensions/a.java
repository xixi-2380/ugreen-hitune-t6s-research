package androidx.compose.ui.text.platform.extensions;

import android.os.LocaleList;
import android.text.style.LocaleSpan;
import androidx.compose.ui.text.platform.d;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Locale;
import kotlin.collections.u;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f12389a = new a();

    public final Object a(S.b bVar) {
        ArrayList arrayList = new ArrayList(u.h0(bVar));
        Iterator it = bVar.f4608a.iterator();
        while (it.hasNext()) {
            arrayList.add((Locale) ((S.a) it.next()).f4607a.f234b);
        }
        Locale[] localeArr = (Locale[]) arrayList.toArray(new Locale[0]);
        return new LocaleSpan(new LocaleList((Locale[]) Arrays.copyOf(localeArr, localeArr.length)));
    }

    public final void b(d dVar, S.b bVar) {
        ArrayList arrayList = new ArrayList(u.h0(bVar));
        Iterator it = bVar.f4608a.iterator();
        while (it.hasNext()) {
            arrayList.add((Locale) ((S.a) it.next()).f4607a.f234b);
        }
        Locale[] localeArr = (Locale[]) arrayList.toArray(new Locale[0]);
        dVar.setTextLocales(new LocaleList((Locale[]) Arrays.copyOf(localeArr, localeArr.length)));
    }
}
