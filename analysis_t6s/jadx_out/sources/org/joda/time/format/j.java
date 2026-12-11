package org.joda.time.format;

import java.util.Locale;
import org.joda.time.DateTimeZone;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class j implements t, p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f36811a;

    public j(String str) {
        this.f36811a = str;
    }

    @Override // org.joda.time.format.p
    public final int estimateParsedLength() {
        return this.f36811a.length();
    }

    @Override // org.joda.time.format.t
    public final int estimatePrintedLength() {
        return this.f36811a.length();
    }

    @Override // org.joda.time.format.p
    public final int parseInto(s sVar, String str, int i3) {
        String str2 = this.f36811a;
        return str.regionMatches(true, i3, str2, 0, str2.length()) ? str2.length() + i3 : ~i3;
    }

    @Override // org.joda.time.format.t
    public final void printTo(StringBuffer stringBuffer, long j, org.joda.time.a aVar, int i3, DateTimeZone dateTimeZone, Locale locale) {
        stringBuffer.append(this.f36811a);
    }

    @Override // org.joda.time.format.t
    public final void printTo(StringBuffer stringBuffer, org.joda.time.i iVar, Locale locale) {
        stringBuffer.append(this.f36811a);
    }
}
