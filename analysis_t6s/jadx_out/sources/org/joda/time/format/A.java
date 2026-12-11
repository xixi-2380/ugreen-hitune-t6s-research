package org.joda.time.format;

import org.joda.time.MutablePeriod;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class A implements F, E {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final A f36786b = new A("");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f36787a;

    public A(String str) {
        this.f36787a = str;
    }

    @Override // org.joda.time.format.F
    public final void a(StringBuffer stringBuffer, ye.f fVar) {
        stringBuffer.append(this.f36787a);
    }

    @Override // org.joda.time.format.F
    public final int b(ye.f fVar) {
        return this.f36787a.length();
    }

    @Override // org.joda.time.format.F
    public final int c(ye.f fVar, int i3) {
        return 0;
    }

    @Override // org.joda.time.format.E
    public final int d(MutablePeriod mutablePeriod, String str, int i3) {
        String str2 = this.f36787a;
        return str.regionMatches(true, i3, str2, 0, str2.length()) ? str2.length() + i3 : ~i3;
    }
}
