package org.joda.time.format;

import java.util.Locale;
import java.util.Map;
import org.joda.time.DateTime;
import org.joda.time.DateTimeZone;
import org.joda.time.LocalDateTime;
import org.joda.time.chrono.ISOChronology;

/* JADX INFO: renamed from: org.joda.time.format.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class C2163b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final t f36795a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final p f36796b;
    public final Locale c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f36797d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final org.joda.time.a f36798e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final DateTimeZone f36799f;

    public C2163b(t tVar, p pVar) {
        this.f36795a = tVar;
        this.f36796b = pVar;
        this.c = null;
        this.f36797d = false;
        this.f36798e = null;
        this.f36799f = null;
    }

    public final DateTime a(String str) {
        Integer num;
        p pVar = this.f36796b;
        if (pVar == null) {
            throw new UnsupportedOperationException("Parsing not supported");
        }
        org.joda.time.a aVarG = g(null);
        s sVar = new s(aVarG, this.c);
        int into = pVar.parseInto(sVar, str, 0);
        if (into < 0) {
            into = ~into;
        } else if (into >= str.length()) {
            long jB = sVar.b(str);
            if (!this.f36797d || (num = sVar.c) == null) {
                DateTimeZone dateTimeZone = sVar.f36829b;
                if (dateTimeZone != null) {
                    aVarG = aVarG.withZone(dateTimeZone);
                }
            } else {
                aVarG = aVarG.withZone(DateTimeZone.forOffsetMillis(num.intValue()));
            }
            DateTime dateTime = new DateTime(jB, aVarG);
            DateTimeZone dateTimeZone2 = this.f36799f;
            return dateTimeZone2 != null ? dateTime.withZone(dateTimeZone2) : dateTime;
        }
        throw new IllegalArgumentException(u.d(into, str));
    }

    public final LocalDateTime b(String str) {
        p pVar = this.f36796b;
        if (pVar == null) {
            throw new UnsupportedOperationException("Parsing not supported");
        }
        org.joda.time.a aVarWithUTC = g(null).withUTC();
        s sVar = new s(aVarWithUTC, this.c);
        int into = pVar.parseInto(sVar, str, 0);
        if (into < 0) {
            into = ~into;
        } else if (into >= str.length()) {
            long jB = sVar.b(str);
            Integer num = sVar.c;
            if (num != null) {
                aVarWithUTC = aVarWithUTC.withZone(DateTimeZone.forOffsetMillis(num.intValue()));
            } else {
                DateTimeZone dateTimeZone = sVar.f36829b;
                if (dateTimeZone != null) {
                    aVarWithUTC = aVarWithUTC.withZone(dateTimeZone);
                }
            }
            return new LocalDateTime(jB, aVarWithUTC);
        }
        throw new IllegalArgumentException(u.d(into, str));
    }

    public final long c(String str) {
        p pVar = this.f36796b;
        if (pVar == null) {
            throw new UnsupportedOperationException("Parsing not supported");
        }
        s sVar = new s(g(this.f36798e), this.c);
        int into = pVar.parseInto(sVar, str, 0);
        if (into < 0) {
            into = ~into;
        } else if (into >= str.length()) {
            return sVar.b(str);
        }
        throw new IllegalArgumentException(u.d(into, str));
    }

    public final String d(org.joda.time.i iVar) {
        t tVar = this.f36795a;
        if (tVar == null) {
            throw new UnsupportedOperationException("Printing not supported");
        }
        StringBuffer stringBuffer = new StringBuffer(tVar.estimatePrintedLength());
        if (tVar == null) {
            throw new UnsupportedOperationException("Printing not supported");
        }
        if (iVar == null) {
            throw new IllegalArgumentException("The partial must not be null");
        }
        tVar.printTo(stringBuffer, iVar, this.c);
        return stringBuffer.toString();
    }

    public final String e(ye.c cVar) {
        t tVar = this.f36795a;
        if (tVar == null) {
            throw new UnsupportedOperationException("Printing not supported");
        }
        StringBuffer stringBuffer = new StringBuffer(tVar.estimatePrintedLength());
        Map map = org.joda.time.c.f36703a;
        f(stringBuffer, cVar.getMillis(), org.joda.time.c.c(cVar));
        return stringBuffer.toString();
    }

    public final void f(StringBuffer stringBuffer, long j, org.joda.time.a aVar) {
        long j2 = j;
        t tVar = this.f36795a;
        if (tVar == null) {
            throw new UnsupportedOperationException("Printing not supported");
        }
        org.joda.time.a aVarG = g(aVar);
        DateTimeZone zone = aVarG.getZone();
        int offset = zone.getOffset(j2);
        long j3 = offset;
        long j9 = j2 + j3;
        if ((j2 ^ j9) >= 0 || (j3 ^ j2) < 0) {
            j2 = j9;
        } else {
            zone = DateTimeZone.UTC;
            offset = 0;
        }
        tVar.printTo(stringBuffer, j2, aVarG.withUTC(), offset, zone, this.c);
    }

    public final org.joda.time.a g(org.joda.time.a aVar) {
        Map map = org.joda.time.c.f36703a;
        if (aVar == null) {
            aVar = ISOChronology.getInstance();
        }
        org.joda.time.a aVar2 = this.f36798e;
        if (aVar2 != null) {
            aVar = aVar2;
        }
        DateTimeZone dateTimeZone = this.f36799f;
        return dateTimeZone != null ? aVar.withZone(dateTimeZone) : aVar;
    }

    public final C2163b h(org.joda.time.a aVar) {
        if (this.f36798e == aVar) {
            return this;
        }
        return new C2163b(this.f36795a, this.f36796b, this.c, this.f36797d, aVar, this.f36799f);
    }

    public final C2163b i(Locale locale) {
        Locale locale2 = this.c;
        if (locale == locale2 || (locale != null && locale.equals(locale2))) {
            return this;
        }
        return new C2163b(this.f36795a, this.f36796b, locale, this.f36797d, this.f36798e, this.f36799f);
    }

    public final C2163b j() {
        if (this.f36797d) {
            return this;
        }
        return new C2163b(this.f36795a, this.f36796b, this.c, true, this.f36798e, null);
    }

    public final C2163b k(DateTimeZone dateTimeZone) {
        if (this.f36799f == dateTimeZone) {
            return this;
        }
        return new C2163b(this.f36795a, this.f36796b, this.c, false, this.f36798e, dateTimeZone);
    }

    public C2163b(t tVar, p pVar, Locale locale, boolean z10, org.joda.time.a aVar, DateTimeZone dateTimeZone) {
        this.f36795a = tVar;
        this.f36796b = pVar;
        this.c = locale;
        this.f36797d = z10;
        this.f36798e = aVar;
        this.f36799f = dateTimeZone;
    }
}
