package org.apache.commons.lang3.time;

import java.text.ParsePosition;
import java.util.Calendar;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public class f extends h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f36469a;

    public f(int i3) {
        this.f36469a = i3;
    }

    @Override // org.apache.commons.lang3.time.h
    public final boolean a() {
        return true;
    }

    @Override // org.apache.commons.lang3.time.h
    public final boolean b(FastDateParser fastDateParser, Calendar calendar, String str, ParsePosition parsePosition, int i3) {
        int index = parsePosition.getIndex();
        int length = str.length();
        if (i3 == 0) {
            while (index < length && Character.isWhitespace(str.charAt(index))) {
                index++;
            }
            parsePosition.setIndex(index);
        } else {
            int i10 = i3 + index;
            if (length > i10) {
                length = i10;
            }
        }
        while (index < length && Character.isDigit(str.charAt(index))) {
            index++;
        }
        if (parsePosition.getIndex() == index) {
            parsePosition.setErrorIndex(index);
            return false;
        }
        int i11 = Integer.parseInt(str.substring(parsePosition.getIndex(), index));
        parsePosition.setIndex(index);
        calendar.set(this.f36469a, c(fastDateParser, i11));
        return true;
    }

    public final String toString() {
        return androidx.compose.foundation.text.o.p(new StringBuilder("NumberStrategy [field="), this.f36469a, "]");
    }

    public int c(FastDateParser fastDateParser, int i3) {
        return i3;
    }
}
