package org.joda.time;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class a {
    public abstract long add(long j, long j2, int i3);

    public abstract long add(j jVar, long j, int i3);

    public abstract d centuries();

    public abstract b centuryOfEra();

    public abstract b clockhourOfDay();

    public abstract b clockhourOfHalfday();

    public abstract b dayOfMonth();

    public abstract b dayOfWeek();

    public abstract b dayOfYear();

    public abstract d days();

    public abstract b era();

    public abstract d eras();

    public abstract int[] get(i iVar, long j);

    public abstract int[] get(j jVar, long j);

    public abstract int[] get(j jVar, long j, long j2);

    public abstract long getDateTimeMillis(int i3, int i10, int i11, int i12);

    public abstract long getDateTimeMillis(int i3, int i10, int i11, int i12, int i13, int i14, int i15);

    public abstract long getDateTimeMillis(long j, int i3, int i10, int i11, int i12);

    public abstract DateTimeZone getZone();

    public abstract b halfdayOfDay();

    public abstract d halfdays();

    public abstract b hourOfDay();

    public abstract b hourOfHalfday();

    public abstract d hours();

    public abstract d millis();

    public abstract b millisOfDay();

    public abstract b millisOfSecond();

    public abstract b minuteOfDay();

    public abstract b minuteOfHour();

    public abstract d minutes();

    public abstract b monthOfYear();

    public abstract d months();

    public abstract b secondOfDay();

    public abstract b secondOfMinute();

    public abstract d seconds();

    public abstract long set(i iVar, long j);

    public abstract String toString();

    public abstract void validate(i iVar, int[] iArr);

    public abstract b weekOfWeekyear();

    public abstract d weeks();

    public abstract b weekyear();

    public abstract b weekyearOfCentury();

    public abstract d weekyears();

    public abstract a withUTC();

    public abstract a withZone(DateTimeZone dateTimeZone);

    public abstract b year();

    public abstract b yearOfCentury();

    public abstract b yearOfEra();

    public abstract d years();
}
