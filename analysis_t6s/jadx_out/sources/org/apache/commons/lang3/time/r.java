package org.apache.commons.lang3.time;

import java.io.IOException;
import java.util.Calendar;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class r implements q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f36484a;

    public r(String str) {
        this.f36484a = str;
    }

    @Override // org.apache.commons.lang3.time.q
    public final int a() {
        return this.f36484a.length();
    }

    @Override // org.apache.commons.lang3.time.q
    public final void b(Calendar calendar, Appendable appendable) throws IOException {
        appendable.append(this.f36484a);
    }
}
