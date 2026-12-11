package org.apache.commons.lang3.time;

import java.io.IOException;
import java.util.Calendar;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class x implements o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f36497a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f36498b;

    public /* synthetic */ x(int i3, int i10) {
        this.f36497a = i10;
        this.f36498b = i3;
    }

    @Override // org.apache.commons.lang3.time.q
    public final int a() {
        switch (this.f36497a) {
            case 0:
                return 2;
            default:
                return 4;
        }
    }

    @Override // org.apache.commons.lang3.time.q
    public final void b(Calendar calendar, Appendable appendable) throws IOException {
        switch (this.f36497a) {
            case 0:
                c(appendable, calendar.get(this.f36498b));
                break;
            default:
                c(appendable, calendar.get(this.f36498b));
                break;
        }
    }

    @Override // org.apache.commons.lang3.time.o
    public final void c(Appendable appendable, int i3) throws IOException {
        switch (this.f36497a) {
            case 0:
                if (i3 >= 100) {
                    FastDatePrinter.appendFullDigits(appendable, i3, 2);
                } else {
                    FastDatePrinter.appendDigits(appendable, i3);
                }
                break;
            default:
                if (i3 < 10) {
                    appendable.append((char) (i3 + 48));
                } else if (i3 >= 100) {
                    FastDatePrinter.appendFullDigits(appendable, i3, 1);
                } else {
                    FastDatePrinter.appendDigits(appendable, i3);
                }
                break;
        }
    }
}
