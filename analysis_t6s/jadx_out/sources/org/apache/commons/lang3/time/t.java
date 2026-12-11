package org.apache.commons.lang3.time;

import java.util.Locale;
import java.util.TimeZone;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TimeZone f36487a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f36488b;
    public final Locale c;

    public t(TimeZone timeZone, boolean z10, int i3, Locale locale) {
        this.f36487a = timeZone;
        if (z10) {
            this.f36488b = Integer.MIN_VALUE | i3;
        } else {
            this.f36488b = i3;
        }
        int i10 = org.apache.commons.lang3.e.f36432a;
        this.c = locale == null ? Locale.getDefault() : locale;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof t) {
            t tVar = (t) obj;
            if (this.f36487a.equals(tVar.f36487a) && this.f36488b == tVar.f36488b && this.c.equals(tVar.c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f36487a.hashCode() + ((this.c.hashCode() + (this.f36488b * 31)) * 31);
    }
}
