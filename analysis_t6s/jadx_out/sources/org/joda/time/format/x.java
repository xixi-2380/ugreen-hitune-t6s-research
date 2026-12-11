package org.joda.time.format;

import org.joda.time.MutablePeriod;
import org.joda.time.Period;
import org.joda.time.PeriodType;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final F f36892a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final E f36893b;
    public final PeriodType c;

    public x(F f10, E e10) {
        this.f36892a = f10;
        this.f36893b = e10;
        this.c = null;
    }

    public final MutablePeriod a(String str) {
        E e10 = this.f36893b;
        if (e10 == null) {
            throw new UnsupportedOperationException("Parsing not supported");
        }
        MutablePeriod mutablePeriod = new MutablePeriod(0L, this.c);
        int iD = e10.d(mutablePeriod, str, 0);
        if (iD < 0) {
            iD = ~iD;
        } else if (iD >= str.length()) {
            return mutablePeriod;
        }
        throw new IllegalArgumentException(u.d(iD, str));
    }

    public final Period b(String str) {
        if (this.f36893b != null) {
            return a(str).toPeriod();
        }
        throw new UnsupportedOperationException("Parsing not supported");
    }

    public final String c(ye.f fVar) {
        F f10 = this.f36892a;
        if (f10 == null) {
            throw new UnsupportedOperationException("Printing not supported");
        }
        StringBuffer stringBuffer = new StringBuffer(f10.b(fVar));
        f10.a(stringBuffer, fVar);
        return stringBuffer.toString();
    }

    public final x d(PeriodType periodType) {
        return periodType == this.c ? this : new x(this.f36892a, this.f36893b, periodType);
    }

    public x(F f10, E e10, PeriodType periodType) {
        this.f36892a = f10;
        this.f36893b = e10;
        this.c = periodType;
    }
}
