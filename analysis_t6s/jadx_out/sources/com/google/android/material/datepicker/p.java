package com.google.android.material.datepicker;

import android.icu.text.DateFormat;
import android.icu.text.DisplayContext;
import android.icu.util.TimeZone;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class p implements Comparable, Parcelable {
    public static final Parcelable.Creator<p> CREATOR = new androidx.activity.result.a(15);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Calendar f21209a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f21210b;
    public final int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f21211d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f21212e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f21213f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public String f21214g;

    public p(Calendar calendar) {
        calendar.set(5, 1);
        Calendar calendarA = w.a(calendar);
        this.f21209a = calendarA;
        this.f21210b = calendarA.get(2);
        this.c = calendarA.get(1);
        this.f21211d = calendarA.getMaximum(7);
        this.f21212e = calendarA.getActualMaximum(5);
        this.f21213f = calendarA.getTimeInMillis();
    }

    public static p a(int i3, int i10) {
        Calendar calendarC = w.c(null);
        calendarC.set(1, i3);
        calendarC.set(2, i10);
        return new p(calendarC);
    }

    public static p b(long j) {
        Calendar calendarC = w.c(null);
        calendarC.setTimeInMillis(j);
        return new p(calendarC);
    }

    public final String c() {
        if (this.f21214g == null) {
            long timeInMillis = this.f21209a.getTimeInMillis();
            Locale locale = Locale.getDefault();
            AtomicReference atomicReference = w.f21226a;
            DateFormat instanceForSkeleton = DateFormat.getInstanceForSkeleton("yMMMM", locale);
            instanceForSkeleton.setTimeZone(TimeZone.getTimeZone("UTC"));
            instanceForSkeleton.setContext(DisplayContext.CAPITALIZATION_FOR_STANDALONE);
            this.f21214g = instanceForSkeleton.format(new Date(timeInMillis));
        }
        return this.f21214g;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return this.f21209a.compareTo(((p) obj).f21209a);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p)) {
            return false;
        }
        p pVar = (p) obj;
        return this.f21210b == pVar.f21210b && this.c == pVar.c;
    }

    public final int f(p pVar) {
        if (!(this.f21209a instanceof GregorianCalendar)) {
            throw new IllegalArgumentException("Only Gregorian calendars are supported.");
        }
        return (pVar.f21210b - this.f21210b) + ((pVar.c - this.c) * 12);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f21210b), Integer.valueOf(this.c)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i3) {
        parcel.writeInt(this.c);
        parcel.writeInt(this.f21210b);
    }
}
