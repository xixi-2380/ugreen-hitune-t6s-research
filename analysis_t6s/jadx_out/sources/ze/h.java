package ze;

import io.netty.util.internal.StringUtil;
import java.util.Map;
import org.joda.time.DateTime;
import org.joda.time.DateTimeZone;
import org.joda.time.MutableInterval;
import org.joda.time.MutablePeriod;
import org.joda.time.Period;
import org.joda.time.PeriodType;
import org.joda.time.format.C2163b;
import org.joda.time.format.E;
import org.joda.time.format.v;
import org.joda.time.format.w;
import org.joda.time.format.x;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class h extends ve.a implements e, i, d, j, f {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final h f39648d = new h(0);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final h f39649e = new h(1);
    public final /* synthetic */ int c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ h(int i3) {
        super(26);
        this.c = i3;
    }

    @Override // ze.d
    public final long c(Object obj) {
        long j;
        long j2;
        switch (this.c) {
            case 0:
                return 0L;
            default:
                String str = (String) obj;
                int length = str.length();
                if (length >= 4 && ((str.charAt(0) == 'P' || str.charAt(0) == 'p') && (str.charAt(1) == 'T' || str.charAt(1) == 't'))) {
                    int i3 = length - 1;
                    if (str.charAt(i3) == 'S' || str.charAt(i3) == 's') {
                        String strSubstring = str.substring(2, i3);
                        int i10 = 0;
                        int i11 = -1;
                        for (int i12 = 0; i12 < strSubstring.length(); i12++) {
                            if (strSubstring.charAt(i12) < '0' || strSubstring.charAt(i12) > '9') {
                                if (i12 == 0 && strSubstring.charAt(0) == '-') {
                                    i10 = 1;
                                } else {
                                    if (i12 <= i10 || strSubstring.charAt(i12) != '.' || i11 != -1) {
                                        throw new IllegalArgumentException(D0.c.h(StringUtil.DOUBLE_QUOTE, "Invalid format: \"", str));
                                    }
                                    i11 = i12;
                                }
                            }
                        }
                        if (i11 > 0) {
                            j2 = Long.parseLong(strSubstring.substring(i10, i11));
                            String strSubstring2 = strSubstring.substring(i11 + 1);
                            if (strSubstring2.length() != 3) {
                                strSubstring2 = strSubstring2.concat("000").substring(0, 3);
                            }
                            j = Integer.parseInt(strSubstring2);
                        } else {
                            long j3 = i10 != 0 ? Long.parseLong(strSubstring.substring(i10, strSubstring.length())) : Long.parseLong(strSubstring);
                            j = 0;
                            j2 = j3;
                        }
                        return i10 != 0 ? com.bumptech.glide.e.H(com.bumptech.glide.e.J(1000, -j2), -j) : com.bumptech.glide.e.H(com.bumptech.glide.e.J(1000, j2), j);
                    }
                }
                throw new IllegalArgumentException(D0.c.h(StringUtil.DOUBLE_QUOTE, "Invalid format: \"", str));
        }
    }

    @Override // ze.j
    public final void d(MutablePeriod mutablePeriod, Object obj, org.joda.time.a aVar) {
        switch (this.c) {
            case 0:
                mutablePeriod.setPeriod((org.joda.time.j) null);
                return;
            default:
                String str = (String) obj;
                x xVarE = w.e();
                mutablePeriod.clear();
                E e10 = xVarE.f36893b;
                if (e10 == null) {
                    throw new UnsupportedOperationException("Parsing not supported");
                }
                int iD = e10.d(mutablePeriod, str, 0);
                if (iD < str.length()) {
                    if (iD < 0) {
                        xVarE.d(mutablePeriod.getPeriodType()).a(str);
                    }
                    throw new IllegalArgumentException(D0.c.h(StringUtil.DOUBLE_QUOTE, "Invalid format: \"", str));
                }
                return;
        }
    }

    @Override // ve.a, ze.e
    public long f(Object obj, org.joda.time.a aVar) {
        switch (this.c) {
            case 1:
                return v.f36871e0.h(aVar).c((String) obj);
            default:
                return super.f(obj, aVar);
        }
    }

    @Override // ve.a, ze.i
    public int[] g(ye.e eVar, Object obj, org.joda.time.a aVar, C2163b c2163b) {
        switch (this.c) {
            case 1:
                DateTimeZone dateTimeZone = c2163b.f36799f;
                if (dateTimeZone != null) {
                    aVar = aVar.withZone(dateTimeZone);
                }
                return aVar.get(eVar, c2163b.h(aVar).c((String) obj));
            default:
                return super.g(eVar, obj, aVar, c2163b);
        }
    }

    @Override // ze.b
    public final Class h() {
        switch (this.c) {
            case 0:
                return null;
            default:
                return String.class;
        }
    }

    @Override // ze.f
    public final void i(MutableInterval mutableInterval, Object obj, org.joda.time.a aVar) {
        Period periodB;
        long jAdd;
        long jAdd2;
        switch (this.c) {
            case 0:
                mutableInterval.setChronology(aVar);
                Map map = org.joda.time.c.f36703a;
                long jCurrentTimeMillis = System.currentTimeMillis();
                mutableInterval.setInterval(jCurrentTimeMillis, jCurrentTimeMillis);
                return;
            default:
                String str = (String) obj;
                int iIndexOf = str.indexOf(47);
                if (iIndexOf < 0) {
                    throw new IllegalArgumentException("Format requires a '/' separator: ".concat(str));
                }
                String strSubstring = str.substring(0, iIndexOf);
                if (strSubstring.length() <= 0) {
                    throw new IllegalArgumentException("Format invalid: ".concat(str));
                }
                String strSubstring2 = str.substring(iIndexOf + 1);
                if (strSubstring2.length() <= 0) {
                    throw new IllegalArgumentException("Format invalid: ".concat(str));
                }
                C2163b c2163bH = v.f36871e0.h(aVar);
                x xVarE = w.e();
                char cCharAt = strSubstring.charAt(0);
                org.joda.time.a chronology = null;
                if (cCharAt == 'P' || cCharAt == 'p') {
                    periodB = xVarE.d(PeriodType.standard()).b(strSubstring);
                    jAdd = 0;
                } else {
                    DateTime dateTimeA = c2163bH.a(strSubstring);
                    jAdd = dateTimeA.getMillis();
                    chronology = dateTimeA.getChronology();
                    periodB = null;
                }
                char cCharAt2 = strSubstring2.charAt(0);
                if (cCharAt2 != 'P' && cCharAt2 != 'p') {
                    DateTime dateTimeA2 = c2163bH.a(strSubstring2);
                    jAdd2 = dateTimeA2.getMillis();
                    if (chronology == null) {
                        chronology = dateTimeA2.getChronology();
                    }
                    if (aVar != null) {
                        chronology = aVar;
                    }
                    if (periodB != null) {
                        jAdd = chronology.add(periodB, jAdd2, -1);
                    }
                } else {
                    if (periodB != null) {
                        throw new IllegalArgumentException("Interval composed of two durations: ".concat(str));
                    }
                    Period periodB2 = xVarE.d(PeriodType.standard()).b(strSubstring2);
                    if (aVar != null) {
                        chronology = aVar;
                    }
                    jAdd2 = chronology.add(periodB2, jAdd, 1);
                }
                mutableInterval.setInterval(jAdd, jAdd2);
                mutableInterval.setChronology(chronology);
                return;
        }
    }
}
