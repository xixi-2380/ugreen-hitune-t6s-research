package org.apache.commons.lang3.time;

import java.util.Calendar;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class m implements o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f36477a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final o f36478b;

    public /* synthetic */ m(o oVar, int i3) {
        this.f36477a = i3;
        this.f36478b = oVar;
    }

    @Override // org.apache.commons.lang3.time.q
    public final int a() {
        switch (this.f36477a) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
        }
        return this.f36478b.a();
    }

    @Override // org.apache.commons.lang3.time.q
    public final void b(Calendar calendar, Appendable appendable) {
        switch (this.f36477a) {
            case 0:
                int i3 = calendar.get(7);
                this.f36478b.c(appendable, i3 != 1 ? i3 - 1 : 7);
                break;
            case 1:
                int leastMaximum = calendar.get(10);
                if (leastMaximum == 0) {
                    leastMaximum = calendar.getLeastMaximum(10) + 1;
                }
                this.f36478b.c(appendable, leastMaximum);
                break;
            case 2:
                int maximum = calendar.get(11);
                if (maximum == 0) {
                    maximum = calendar.getMaximum(11) + 1;
                }
                this.f36478b.c(appendable, maximum);
                break;
            default:
                this.f36478b.c(appendable, calendar.getWeekYear());
                break;
        }
    }

    @Override // org.apache.commons.lang3.time.o
    public final void c(Appendable appendable, int i3) {
        switch (this.f36477a) {
            case 0:
                this.f36478b.c(appendable, i3);
                break;
            case 1:
                this.f36478b.c(appendable, i3);
                break;
            case 2:
                this.f36478b.c(appendable, i3);
                break;
            default:
                this.f36478b.c(appendable, i3);
                break;
        }
    }
}
