package org.apache.commons.lang3.time;

import java.io.IOException;
import java.util.Calendar;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class p implements o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f36482a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f36483b;

    public p(int i3, int i10) {
        if (i10 < 3) {
            throw new IllegalArgumentException();
        }
        this.f36482a = i3;
        this.f36483b = i10;
    }

    @Override // org.apache.commons.lang3.time.q
    public final int a() {
        return this.f36483b;
    }

    @Override // org.apache.commons.lang3.time.q
    public final void b(Calendar calendar, Appendable appendable) throws IOException {
        c(appendable, calendar.get(this.f36482a));
    }

    @Override // org.apache.commons.lang3.time.o
    public final void c(Appendable appendable, int i3) throws IOException {
        FastDatePrinter.appendFullDigits(appendable, i3, this.f36483b);
    }
}
