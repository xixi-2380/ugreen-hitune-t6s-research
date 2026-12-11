package org.joda.time.format;

import java.util.Locale;
import okio.Utf8;
import org.joda.time.DateTimeFieldType;
import org.joda.time.DateTimeZone;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class o extends h {
    @Override // org.joda.time.format.t
    public final int estimatePrintedLength() {
        return this.f36809b;
    }

    @Override // org.joda.time.format.t
    public final void printTo(StringBuffer stringBuffer, long j, org.joda.time.a aVar, int i3, DateTimeZone dateTimeZone, Locale locale) {
        try {
            u.b(stringBuffer, this.f36808a.getField(aVar).get(j));
        } catch (RuntimeException unused) {
            stringBuffer.append(Utf8.REPLACEMENT_CHARACTER);
        }
    }

    @Override // org.joda.time.format.t
    public final void printTo(StringBuffer stringBuffer, org.joda.time.i iVar, Locale locale) {
        DateTimeFieldType dateTimeFieldType = this.f36808a;
        if (iVar.isSupported(dateTimeFieldType)) {
            try {
                u.b(stringBuffer, iVar.get(dateTimeFieldType));
                return;
            } catch (RuntimeException unused) {
                stringBuffer.append(Utf8.REPLACEMENT_CHARACTER);
                return;
            }
        }
        stringBuffer.append(Utf8.REPLACEMENT_CHARACTER);
    }
}
