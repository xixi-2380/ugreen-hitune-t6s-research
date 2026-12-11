package org.joda.time.format;

import java.util.Locale;
import org.joda.time.DateTimeZone;

/* JADX INFO: renamed from: org.joda.time.format.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class C2164c implements t, p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final char f36800a;

    public C2164c(char c) {
        this.f36800a = c;
    }

    @Override // org.joda.time.format.p
    public final int estimateParsedLength() {
        return 1;
    }

    @Override // org.joda.time.format.t
    public final int estimatePrintedLength() {
        return 1;
    }

    @Override // org.joda.time.format.p
    public final int parseInto(s sVar, String str, int i3) {
        char upperCase;
        char upperCase2;
        if (i3 >= str.length()) {
            return ~i3;
        }
        char cCharAt = str.charAt(i3);
        char c = this.f36800a;
        return (cCharAt == c || (upperCase = Character.toUpperCase(cCharAt)) == (upperCase2 = Character.toUpperCase(c)) || Character.toLowerCase(upperCase) == Character.toLowerCase(upperCase2)) ? i3 + 1 : ~i3;
    }

    @Override // org.joda.time.format.t
    public final void printTo(StringBuffer stringBuffer, long j, org.joda.time.a aVar, int i3, DateTimeZone dateTimeZone, Locale locale) {
        stringBuffer.append(this.f36800a);
    }

    @Override // org.joda.time.format.t
    public final void printTo(StringBuffer stringBuffer, org.joda.time.i iVar, Locale locale) {
        stringBuffer.append(this.f36800a);
    }
}
