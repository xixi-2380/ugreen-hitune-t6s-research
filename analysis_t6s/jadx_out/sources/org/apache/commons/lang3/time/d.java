package org.apache.commons.lang3.time;

import androidx.appcompat.widget.d1;
import java.text.ParsePosition;
import java.util.Calendar;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class d extends h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f36466a;

    public d(String str) {
        this.f36466a = str;
    }

    @Override // org.apache.commons.lang3.time.h
    public final boolean a() {
        return false;
    }

    @Override // org.apache.commons.lang3.time.h
    public final boolean b(FastDateParser fastDateParser, Calendar calendar, String str, ParsePosition parsePosition, int i3) {
        int i10 = 0;
        while (true) {
            String str2 = this.f36466a;
            if (i10 >= str2.length()) {
                parsePosition.setIndex(parsePosition.getIndex() + str2.length());
                return true;
            }
            int index = parsePosition.getIndex() + i10;
            if (index == str.length()) {
                parsePosition.setErrorIndex(index);
                return false;
            }
            if (str2.charAt(i10) != str.charAt(index)) {
                parsePosition.setErrorIndex(index);
                return false;
            }
            i10++;
        }
    }

    public final String toString() {
        return d1.p(this.f36466a, "]", new StringBuilder("CopyQuotedStrategy [formatField="));
    }
}
