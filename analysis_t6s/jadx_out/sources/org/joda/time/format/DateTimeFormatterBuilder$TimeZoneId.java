package org.joda.time.format;

import java.io.IOException;
import java.io.Writer;
import java.util.Iterator;
import java.util.Locale;
import java.util.Set;
import org.joda.time.DateTimeZone;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
enum DateTimeFormatterBuilder$TimeZoneId implements t, p {
    INSTANCE;

    static final Set<String> ALL_IDS;
    static final int MAX_LENGTH;

    static {
        int iMax = 0;
        Set<String> availableIDs = DateTimeZone.getAvailableIDs();
        ALL_IDS = availableIDs;
        Iterator<String> it = availableIDs.iterator();
        while (it.hasNext()) {
            iMax = Math.max(iMax, it.next().length());
        }
        MAX_LENGTH = iMax;
    }

    @Override // org.joda.time.format.p
    public int estimateParsedLength() {
        return MAX_LENGTH;
    }

    @Override // org.joda.time.format.t
    public int estimatePrintedLength() {
        return MAX_LENGTH;
    }

    @Override // org.joda.time.format.p
    public int parseInto(s sVar, String str, int i3) {
        String strSubstring = str.substring(i3);
        String str2 = null;
        for (String str3 : ALL_IDS) {
            if (strSubstring.startsWith(str3) && (str2 == null || str3.length() > str2.length())) {
                str2 = str3;
            }
        }
        if (str2 == null) {
            return ~i3;
        }
        DateTimeZone dateTimeZoneForID = DateTimeZone.forID(str2);
        sVar.f36835i = null;
        sVar.f36829b = dateTimeZoneForID;
        return str2.length() + i3;
    }

    public void printTo(Writer writer, org.joda.time.i iVar, Locale locale) throws IOException {
    }

    @Override // org.joda.time.format.t
    public void printTo(StringBuffer stringBuffer, org.joda.time.i iVar, Locale locale) {
    }

    @Override // org.joda.time.format.t
    public void printTo(StringBuffer stringBuffer, long j, org.joda.time.a aVar, int i3, DateTimeZone dateTimeZone, Locale locale) {
        stringBuffer.append(dateTimeZone != null ? dateTimeZone.getID() : "");
    }

    public void printTo(Writer writer, long j, org.joda.time.a aVar, int i3, DateTimeZone dateTimeZone, Locale locale) throws IOException {
        writer.write(dateTimeZone != null ? dateTimeZone.getID() : "");
    }
}
