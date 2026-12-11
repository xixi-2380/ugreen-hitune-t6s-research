package org.apache.commons.lang3.time;

import java.util.Calendar;
import java.util.Locale;
import java.util.Map;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class c extends g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f36464b;
    public final Locale c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Map f36465d;

    public c(int i3, Calendar calendar, Locale locale) {
        this.f36464b = i3;
        int i10 = org.apache.commons.lang3.e.f36432a;
        this.c = locale != null ? locale : Locale.getDefault();
        StringBuilder sbW = androidx.compose.foundation.text.o.w("((?iu)");
        this.f36465d = FastDateParser.appendDisplayNames(calendar, locale, i3, sbW);
        sbW.setLength(sbW.length() - 1);
        sbW.append(")");
        this.f36470a = Pattern.compile(sbW.toString());
    }

    @Override // org.apache.commons.lang3.time.g
    public final void c(Calendar calendar, String str) {
        String lowerCase = str.toLowerCase(this.c);
        Map map = this.f36465d;
        Integer num = (Integer) map.get(lowerCase);
        if (num == null) {
            num = (Integer) map.get(lowerCase + '.');
        }
        calendar.set(this.f36464b, num.intValue());
    }

    @Override // org.apache.commons.lang3.time.g
    public final String toString() {
        return "CaseInsensitiveTextStrategy [field=" + this.f36464b + ", locale=" + this.c + ", lKeyValues=" + this.f36465d + ", pattern=" + this.f36470a + "]";
    }
}
