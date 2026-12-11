package org.joda.time.format;

/* JADX INFO: renamed from: org.joda.time.format.e, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class C2166e extends i {
    @Override // org.joda.time.format.h, org.joda.time.format.p
    public final int parseInto(s sVar, String str, int i3) {
        int i10;
        char cCharAt;
        int into = super.parseInto(sVar, str, i3);
        if (into < 0 || into == (i10 = this.f36809b + i3)) {
            return into;
        }
        if (this.c && ((cCharAt = str.charAt(i3)) == '-' || cCharAt == '+')) {
            i10++;
        }
        if (into > i10) {
            return ~(i10 + 1);
        }
        return into < i10 ? ~into : into;
    }
}
