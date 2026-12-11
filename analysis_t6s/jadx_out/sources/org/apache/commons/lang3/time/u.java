package org.apache.commons.lang3.time;

import java.io.IOException;
import java.util.Calendar;
import java.util.Locale;
import java.util.TimeZone;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class u implements q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Locale f36489a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f36490b;
    public final String c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f36491d;

    public u(int i3, TimeZone timeZone, Locale locale) {
        int i10 = org.apache.commons.lang3.e.f36432a;
        this.f36489a = locale != null ? locale : Locale.getDefault();
        this.f36490b = i3;
        this.c = FastDatePrinter.getTimeZoneDisplay(timeZone, false, i3, locale);
        this.f36491d = FastDatePrinter.getTimeZoneDisplay(timeZone, true, i3, locale);
    }

    @Override // org.apache.commons.lang3.time.q
    public final int a() {
        return Math.max(this.c.length(), this.f36491d.length());
    }

    @Override // org.apache.commons.lang3.time.q
    public final void b(Calendar calendar, Appendable appendable) throws IOException {
        TimeZone timeZone = calendar.getTimeZone();
        int i3 = calendar.get(16);
        Locale locale = this.f36489a;
        int i10 = this.f36490b;
        if (i3 == 0) {
            appendable.append(FastDatePrinter.getTimeZoneDisplay(timeZone, false, i10, locale));
        } else {
            appendable.append(FastDatePrinter.getTimeZoneDisplay(timeZone, true, i10, locale));
        }
    }
}
