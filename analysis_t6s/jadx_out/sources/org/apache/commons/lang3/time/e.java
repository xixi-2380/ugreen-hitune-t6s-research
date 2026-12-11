package org.apache.commons.lang3.time;

import java.util.Calendar;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class e extends g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final e f36467b = new e("(Z|(?:[+-]\\d{2}))");
    public static final e c = new e("(Z|(?:[+-]\\d{2}\\d{2}))");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final e f36468d = new e("(Z|(?:[+-]\\d{2}(?::)\\d{2}))");

    public e(String str) {
        this.f36470a = Pattern.compile(str);
    }

    @Override // org.apache.commons.lang3.time.g
    public final void c(Calendar calendar, String str) {
        calendar.setTimeZone(y.a(str));
    }
}
