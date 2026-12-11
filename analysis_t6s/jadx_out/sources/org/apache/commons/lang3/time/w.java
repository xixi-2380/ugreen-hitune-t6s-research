package org.apache.commons.lang3.time;

import java.io.IOException;
import java.util.Calendar;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class w implements o {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final w f36494b = new w(0);
    public static final w c = new w(1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final w f36495d = new w(2);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f36496a;

    public /* synthetic */ w(int i3) {
        this.f36496a = i3;
    }

    @Override // org.apache.commons.lang3.time.q
    public final int a() {
        switch (this.f36496a) {
        }
        return 2;
    }

    @Override // org.apache.commons.lang3.time.q
    public final void b(Calendar calendar, Appendable appendable) throws IOException {
        switch (this.f36496a) {
            case 0:
                FastDatePrinter.appendDigits(appendable, calendar.get(2) + 1);
                break;
            case 1:
                c(appendable, calendar.get(1) % 100);
                break;
            default:
                c(appendable, calendar.get(2) + 1);
                break;
        }
    }

    @Override // org.apache.commons.lang3.time.o
    public final void c(Appendable appendable, int i3) throws IOException {
        switch (this.f36496a) {
            case 0:
                FastDatePrinter.appendDigits(appendable, i3);
                break;
            case 1:
                FastDatePrinter.appendDigits(appendable, i3 % 100);
                break;
            default:
                if (i3 >= 10) {
                    FastDatePrinter.appendDigits(appendable, i3);
                } else {
                    appendable.append((char) (i3 + 48));
                }
                break;
        }
    }
}
