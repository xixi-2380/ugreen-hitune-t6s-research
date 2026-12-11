package org.joda.time.format;

import java.util.Locale;
import java.util.Map;
import org.joda.time.DateTimeZone;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class l implements t, p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f36814a;

    public l(int i3) {
        this.f36814a = i3;
    }

    @Override // org.joda.time.format.p
    public final int estimateParsedLength() {
        return this.f36814a == 1 ? 4 : 20;
    }

    @Override // org.joda.time.format.t
    public final int estimatePrintedLength() {
        return this.f36814a == 1 ? 4 : 20;
    }

    @Override // org.joda.time.format.p
    public final int parseInto(s sVar, String str, int i3) {
        Map map = org.joda.time.c.f36703a;
        String strSubstring = str.substring(i3);
        String str2 = null;
        for (String str3 : map.keySet()) {
            if (strSubstring.startsWith(str3) && (str2 == null || str3.length() > str2.length())) {
                str2 = str3;
            }
        }
        if (str2 == null) {
            return ~i3;
        }
        DateTimeZone dateTimeZone = (DateTimeZone) map.get(str2);
        sVar.f36835i = null;
        sVar.f36829b = dateTimeZone;
        return str2.length() + i3;
    }

    @Override // org.joda.time.format.t
    public final void printTo(StringBuffer stringBuffer, org.joda.time.i iVar, Locale locale) {
    }

    @Override // org.joda.time.format.t
    public final void printTo(StringBuffer stringBuffer, long j, org.joda.time.a aVar, int i3, DateTimeZone dateTimeZone, Locale locale) {
        long j2 = j - ((long) i3);
        String name = "";
        if (dateTimeZone != null) {
            int i10 = this.f36814a;
            if (i10 == 0) {
                name = dateTimeZone.getName(j2, locale);
            } else if (i10 == 1) {
                name = dateTimeZone.getShortName(j2, locale);
            }
        }
        stringBuffer.append(name);
    }
}
