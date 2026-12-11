package org.joda.time.format;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import okio.Utf8;
import org.joda.time.DateTimeFieldType;
import org.joda.time.DateTimeZone;
import org.joda.time.MutableDateTime;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class k implements t, p {
    public static final HashMap c = new HashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final DateTimeFieldType f36812a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f36813b;

    public k(DateTimeFieldType dateTimeFieldType, boolean z10) {
        this.f36812a = dateTimeFieldType;
        this.f36813b = z10;
    }

    @Override // org.joda.time.format.p
    public final int estimateParsedLength() {
        return estimatePrintedLength();
    }

    @Override // org.joda.time.format.t
    public final int estimatePrintedLength() {
        return this.f36813b ? 6 : 20;
    }

    @Override // org.joda.time.format.p
    public final int parseInto(s sVar, String str, int i3) {
        int iIntValue;
        Set set;
        Locale locale = sVar.f36830d;
        HashMap map = c;
        synchronized (map) {
            try {
                Map map2 = (Map) map.get(locale);
                if (map2 == null) {
                    map2 = new HashMap();
                    map.put(locale, map2);
                }
                Object[] objArr = (Object[]) map2.get(this.f36812a);
                if (objArr == null) {
                    HashSet hashSet = new HashSet(32);
                    MutableDateTime.Property property = new MutableDateTime(0L, DateTimeZone.UTC).property(this.f36812a);
                    int minimumValueOverall = property.getMinimumValueOverall();
                    int maximumValueOverall = property.getMaximumValueOverall();
                    if (maximumValueOverall - minimumValueOverall > 32) {
                        return ~i3;
                    }
                    iIntValue = property.getMaximumTextLength(locale);
                    while (minimumValueOverall <= maximumValueOverall) {
                        property.set(minimumValueOverall);
                        hashSet.add(property.getAsShortText(locale));
                        hashSet.add(property.getAsShortText(locale).toLowerCase(locale));
                        hashSet.add(property.getAsShortText(locale).toUpperCase(locale));
                        hashSet.add(property.getAsText(locale));
                        hashSet.add(property.getAsText(locale).toLowerCase(locale));
                        hashSet.add(property.getAsText(locale).toUpperCase(locale));
                        minimumValueOverall++;
                    }
                    if ("en".equals(locale.getLanguage()) && this.f36812a == DateTimeFieldType.era()) {
                        hashSet.add("BCE");
                        hashSet.add("bce");
                        hashSet.add("CE");
                        hashSet.add("ce");
                        iIntValue = 3;
                    }
                    map2.put(this.f36812a, new Object[]{hashSet, Integer.valueOf(iIntValue)});
                    set = hashSet;
                } else {
                    Set set2 = (Set) objArr[0];
                    iIntValue = ((Integer) objArr[1]).intValue();
                    set = set2;
                }
                for (int iMin = Math.min(str.length(), iIntValue + i3); iMin > i3; iMin--) {
                    String strSubstring = str.substring(i3, iMin);
                    if (set.contains(strSubstring)) {
                        sVar.e(new q(this.f36812a.getField(sVar.f36828a), strSubstring, locale));
                        return iMin;
                    }
                }
                return ~i3;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // org.joda.time.format.t
    public final void printTo(StringBuffer stringBuffer, long j, org.joda.time.a aVar, int i3, DateTimeZone dateTimeZone, Locale locale) {
        try {
            org.joda.time.b field = this.f36812a.getField(aVar);
            stringBuffer.append(this.f36813b ? field.getAsShortText(j, locale) : field.getAsText(j, locale));
        } catch (RuntimeException unused) {
            stringBuffer.append(Utf8.REPLACEMENT_CHARACTER);
        }
    }

    @Override // org.joda.time.format.t
    public final void printTo(StringBuffer stringBuffer, org.joda.time.i iVar, Locale locale) {
        String asText;
        try {
            DateTimeFieldType dateTimeFieldType = this.f36812a;
            if (iVar.isSupported(dateTimeFieldType)) {
                org.joda.time.b field = dateTimeFieldType.getField(iVar.getChronology());
                if (this.f36813b) {
                    asText = field.getAsShortText(iVar, locale);
                } else {
                    asText = field.getAsText(iVar, locale);
                }
            } else {
                asText = "�";
            }
            stringBuffer.append(asText);
        } catch (RuntimeException unused) {
            stringBuffer.append(Utf8.REPLACEMENT_CHARACTER);
        }
    }
}
