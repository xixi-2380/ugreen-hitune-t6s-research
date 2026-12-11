package org.joda.time.tz;

import org.joda.time.DateTimeZone;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f36901a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final DateTimeZone f36902b;
    public a c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f36903d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f36904e = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f36905f = Integer.MIN_VALUE;

    public a(DateTimeZone dateTimeZone, long j) {
        this.f36901a = j;
        this.f36902b = dateTimeZone;
    }

    public final String a(long j) {
        a aVar = this.c;
        if (aVar != null && j >= aVar.f36901a) {
            return aVar.a(j);
        }
        if (this.f36903d == null) {
            this.f36903d = this.f36902b.getNameKey(this.f36901a);
        }
        return this.f36903d;
    }

    public final int b(long j) {
        a aVar = this.c;
        if (aVar != null && j >= aVar.f36901a) {
            return aVar.b(j);
        }
        if (this.f36904e == Integer.MIN_VALUE) {
            this.f36904e = this.f36902b.getOffset(this.f36901a);
        }
        return this.f36904e;
    }

    public final int c(long j) {
        a aVar = this.c;
        if (aVar != null && j >= aVar.f36901a) {
            return aVar.c(j);
        }
        if (this.f36905f == Integer.MIN_VALUE) {
            this.f36905f = this.f36902b.getStandardOffset(this.f36901a);
        }
        return this.f36905f;
    }
}
