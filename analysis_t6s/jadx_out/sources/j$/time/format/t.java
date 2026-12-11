package j$.time.format;

import j$.time.Instant;
import j$.time.LocalDate;
import j$.time.LocalDateTime;
import j$.time.LocalTime;
import j$.time.ZoneId;
import j$.time.ZoneOffset;
import j$.time.temporal.TemporalAccessor;
import java.lang.ref.SoftReference;
import java.text.DateFormatSymbols;
import java.util.AbstractMap;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.TimeZone;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes2.dex */
public final class t extends s {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final Map f33319i = new ConcurrentHashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final TextStyle f33320e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f33321f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Map f33322g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Map f33323h;

    public t(TextStyle textStyle, boolean z10) {
        super(j$.time.temporal.r.f33389e, "ZoneText(" + textStyle + ")");
        this.f33322g = new HashMap();
        this.f33323h = new HashMap();
        Objects.requireNonNull(textStyle, "textStyle");
        this.f33320e = textStyle;
        this.f33321f = z10;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0079  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // j$.time.format.s, j$.time.format.e
    public final boolean r(w wVar, StringBuilder sb2) {
        boolean zG;
        String[] strArr;
        ZoneId zoneId = (ZoneId) wVar.b(j$.time.temporal.r.f33386a);
        if (zoneId == null) {
            return false;
        }
        String strP = zoneId.p();
        if (!(zoneId instanceof ZoneOffset)) {
            TemporalAccessor temporalAccessor = wVar.f33331a;
            String str = null;
            Map concurrentHashMap = null;
            if (this.f33321f) {
                zG = 2;
            } else if (temporalAccessor.i(j$.time.temporal.a.INSTANT_SECONDS)) {
                zG = zoneId.z().g(Instant.z(temporalAccessor));
            } else {
                j$.time.temporal.a aVar = j$.time.temporal.a.EPOCH_DAY;
                if (temporalAccessor.i(aVar)) {
                    j$.time.temporal.a aVar2 = j$.time.temporal.a.NANO_OF_DAY;
                    if (temporalAccessor.i(aVar2)) {
                        LocalDateTime localDateTimeL = LocalDate.a0(temporalAccessor.j(aVar)).L(LocalTime.P(temporalAccessor.j(aVar2)));
                        Object objE = zoneId.z().e(localDateTimeL);
                        if ((objE instanceof j$.time.zone.b ? (j$.time.zone.b) objE : null) == null) {
                            zG = zoneId.z().g(localDateTimeL.E(zoneId).toInstant());
                        } else {
                            zG = 2;
                        }
                    } else {
                        zG = 2;
                    }
                } else {
                    zG = 2;
                }
            }
            Locale locale = wVar.f33332b.f33261b;
            TextStyle textStyle = TextStyle.NARROW;
            TextStyle textStyle2 = this.f33320e;
            if (textStyle2 != textStyle) {
                ConcurrentHashMap concurrentHashMap2 = (ConcurrentHashMap) f33319i;
                SoftReference softReference = (SoftReference) concurrentHashMap2.get(strP);
                if (softReference == null || (concurrentHashMap = (Map) softReference.get()) == null || (strArr = (String[]) concurrentHashMap.get(locale)) == null) {
                    TimeZone timeZone = TimeZone.getTimeZone(strP);
                    String[] strArr2 = {strP, timeZone.getDisplayName(false, 1, locale), timeZone.getDisplayName(false, 0, locale), timeZone.getDisplayName(true, 1, locale), timeZone.getDisplayName(true, 0, locale), strP, strP};
                    if (concurrentHashMap == null) {
                        concurrentHashMap = new ConcurrentHashMap();
                    }
                    concurrentHashMap.put(locale, strArr2);
                    concurrentHashMap2.put(strP, new SoftReference(concurrentHashMap));
                    strArr = strArr2;
                }
                if (zG == 0) {
                    str = strArr[textStyle2.f33279a + 1];
                } else if (zG == 1) {
                    str = strArr[textStyle2.f33279a + 3];
                } else {
                    str = strArr[textStyle2.f33279a + 5];
                }
            }
            if (str != null) {
                strP = str;
            }
        }
        sb2.append(strP);
        return true;
    }

    @Override // j$.time.format.s
    public final m a(u uVar) {
        m mVar;
        if (this.f33320e == TextStyle.NARROW) {
            return super.a(uVar);
        }
        Locale locale = uVar.f33324a.f33261b;
        boolean z10 = uVar.f33325b;
        Set set = j$.time.zone.i.f33431d;
        int size = set.size();
        Map map = z10 ? this.f33322g : this.f33323h;
        Map.Entry entry = (Map.Entry) map.get(locale);
        if (entry != null && ((Integer) entry.getKey()).intValue() == size && (mVar = (m) ((SoftReference) entry.getValue()).get()) != null) {
            return mVar;
        }
        m mVar2 = uVar.f33325b ? new m("", null, null) : new l("", null, null);
        for (String[] strArr : DateFormatSymbols.getInstance(locale).getZoneStrings()) {
            String str = strArr[0];
            if (set.contains(str)) {
                mVar2.a(str, str);
                HashMap map2 = (HashMap) D.f33252d;
                String str2 = (String) map2.get(str);
                if (str2 == null) {
                    HashMap map3 = (HashMap) D.f33255g;
                    if (map3.containsKey(str)) {
                        str = (String) map3.get(str);
                        str2 = (String) map2.get(str);
                    }
                }
                if (str2 != null) {
                    Map map4 = (Map) ((HashMap) D.f33254f).get(str2);
                    str = (map4 == null || !map4.containsKey(locale.getCountry())) ? (String) ((HashMap) D.f33253e).get(str2) : (String) map4.get(locale.getCountry());
                }
                HashMap map5 = (HashMap) D.f33255g;
                if (map5.containsKey(str)) {
                    str = (String) map5.get(str);
                }
                for (int i3 = this.f33320e == TextStyle.FULL ? 1 : 2; i3 < strArr.length; i3 += 2) {
                    mVar2.a(strArr[i3], str);
                }
            }
        }
        map.put(locale, new AbstractMap.SimpleImmutableEntry(Integer.valueOf(size), new SoftReference(mVar2)));
        return mVar2;
    }
}
