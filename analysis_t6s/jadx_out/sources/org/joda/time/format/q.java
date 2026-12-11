package org.joda.time.format;

import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class q implements Comparable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final org.joda.time.b f36821a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f36822b;
    public final String c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Locale f36823d;

    public q(org.joda.time.b bVar, int i3) {
        this.f36821a = bVar;
        this.f36822b = i3;
        this.c = null;
        this.f36823d = null;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        org.joda.time.b bVar = ((q) obj).f36821a;
        org.joda.time.b bVar2 = this.f36821a;
        int iA = s.a(bVar2.getRangeDurationField(), bVar.getRangeDurationField());
        return iA != 0 ? iA : s.a(bVar2.getDurationField(), bVar.getDurationField());
    }

    public q(org.joda.time.b bVar, String str, Locale locale) {
        this.f36821a = bVar;
        this.f36822b = 0;
        this.c = str;
        this.f36823d = locale;
    }
}
