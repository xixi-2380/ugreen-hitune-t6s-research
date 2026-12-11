package org.joda.time.chrono;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class a {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public org.joda.time.b f36704A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public org.joda.time.b f36705B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public org.joda.time.b f36706C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public org.joda.time.b f36707D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public org.joda.time.b f36708E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public org.joda.time.b f36709F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public org.joda.time.b f36710G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public org.joda.time.b f36711H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public org.joda.time.b f36712I;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public org.joda.time.d f36713a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public org.joda.time.d f36714b;
    public org.joda.time.d c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public org.joda.time.d f36715d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public org.joda.time.d f36716e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public org.joda.time.d f36717f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public org.joda.time.d f36718g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public org.joda.time.d f36719h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public org.joda.time.d f36720i;
    public org.joda.time.d j;
    public org.joda.time.d k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public org.joda.time.d f36721l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public org.joda.time.b f36722m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public org.joda.time.b f36723n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public org.joda.time.b f36724o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public org.joda.time.b f36725p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public org.joda.time.b f36726q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public org.joda.time.b f36727r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public org.joda.time.b f36728s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public org.joda.time.b f36729t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public org.joda.time.b f36730u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public org.joda.time.b f36731v;
    public org.joda.time.b w;
    public org.joda.time.b x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public org.joda.time.b f36732y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public org.joda.time.b f36733z;

    public static boolean b(org.joda.time.b bVar) {
        if (bVar == null) {
            return false;
        }
        return bVar.isSupported();
    }

    public static boolean c(org.joda.time.d dVar) {
        if (dVar == null) {
            return false;
        }
        return dVar.isSupported();
    }

    public final void a(org.joda.time.a aVar) {
        org.joda.time.d dVarMillis = aVar.millis();
        if (c(dVarMillis)) {
            this.f36713a = dVarMillis;
        }
        org.joda.time.d dVarSeconds = aVar.seconds();
        if (c(dVarSeconds)) {
            this.f36714b = dVarSeconds;
        }
        org.joda.time.d dVarMinutes = aVar.minutes();
        if (c(dVarMinutes)) {
            this.c = dVarMinutes;
        }
        org.joda.time.d dVarHours = aVar.hours();
        if (c(dVarHours)) {
            this.f36715d = dVarHours;
        }
        org.joda.time.d dVarHalfdays = aVar.halfdays();
        if (c(dVarHalfdays)) {
            this.f36716e = dVarHalfdays;
        }
        org.joda.time.d dVarDays = aVar.days();
        if (c(dVarDays)) {
            this.f36717f = dVarDays;
        }
        org.joda.time.d dVarWeeks = aVar.weeks();
        if (c(dVarWeeks)) {
            this.f36718g = dVarWeeks;
        }
        org.joda.time.d dVarWeekyears = aVar.weekyears();
        if (c(dVarWeekyears)) {
            this.f36719h = dVarWeekyears;
        }
        org.joda.time.d dVarMonths = aVar.months();
        if (c(dVarMonths)) {
            this.f36720i = dVarMonths;
        }
        org.joda.time.d dVarYears = aVar.years();
        if (c(dVarYears)) {
            this.j = dVarYears;
        }
        org.joda.time.d dVarCenturies = aVar.centuries();
        if (c(dVarCenturies)) {
            this.k = dVarCenturies;
        }
        org.joda.time.d dVarEras = aVar.eras();
        if (c(dVarEras)) {
            this.f36721l = dVarEras;
        }
        org.joda.time.b bVarMillisOfSecond = aVar.millisOfSecond();
        if (b(bVarMillisOfSecond)) {
            this.f36722m = bVarMillisOfSecond;
        }
        org.joda.time.b bVarMillisOfDay = aVar.millisOfDay();
        if (b(bVarMillisOfDay)) {
            this.f36723n = bVarMillisOfDay;
        }
        org.joda.time.b bVarSecondOfMinute = aVar.secondOfMinute();
        if (b(bVarSecondOfMinute)) {
            this.f36724o = bVarSecondOfMinute;
        }
        org.joda.time.b bVarSecondOfDay = aVar.secondOfDay();
        if (b(bVarSecondOfDay)) {
            this.f36725p = bVarSecondOfDay;
        }
        org.joda.time.b bVarMinuteOfHour = aVar.minuteOfHour();
        if (b(bVarMinuteOfHour)) {
            this.f36726q = bVarMinuteOfHour;
        }
        org.joda.time.b bVarMinuteOfDay = aVar.minuteOfDay();
        if (b(bVarMinuteOfDay)) {
            this.f36727r = bVarMinuteOfDay;
        }
        org.joda.time.b bVarHourOfDay = aVar.hourOfDay();
        if (b(bVarHourOfDay)) {
            this.f36728s = bVarHourOfDay;
        }
        org.joda.time.b bVarClockhourOfDay = aVar.clockhourOfDay();
        if (b(bVarClockhourOfDay)) {
            this.f36729t = bVarClockhourOfDay;
        }
        org.joda.time.b bVarHourOfHalfday = aVar.hourOfHalfday();
        if (b(bVarHourOfHalfday)) {
            this.f36730u = bVarHourOfHalfday;
        }
        org.joda.time.b bVarClockhourOfHalfday = aVar.clockhourOfHalfday();
        if (b(bVarClockhourOfHalfday)) {
            this.f36731v = bVarClockhourOfHalfday;
        }
        org.joda.time.b bVarHalfdayOfDay = aVar.halfdayOfDay();
        if (b(bVarHalfdayOfDay)) {
            this.w = bVarHalfdayOfDay;
        }
        org.joda.time.b bVarDayOfWeek = aVar.dayOfWeek();
        if (b(bVarDayOfWeek)) {
            this.x = bVarDayOfWeek;
        }
        org.joda.time.b bVarDayOfMonth = aVar.dayOfMonth();
        if (b(bVarDayOfMonth)) {
            this.f36732y = bVarDayOfMonth;
        }
        org.joda.time.b bVarDayOfYear = aVar.dayOfYear();
        if (b(bVarDayOfYear)) {
            this.f36733z = bVarDayOfYear;
        }
        org.joda.time.b bVarWeekOfWeekyear = aVar.weekOfWeekyear();
        if (b(bVarWeekOfWeekyear)) {
            this.f36704A = bVarWeekOfWeekyear;
        }
        org.joda.time.b bVarWeekyear = aVar.weekyear();
        if (b(bVarWeekyear)) {
            this.f36705B = bVarWeekyear;
        }
        org.joda.time.b bVarWeekyearOfCentury = aVar.weekyearOfCentury();
        if (b(bVarWeekyearOfCentury)) {
            this.f36706C = bVarWeekyearOfCentury;
        }
        org.joda.time.b bVarMonthOfYear = aVar.monthOfYear();
        if (b(bVarMonthOfYear)) {
            this.f36707D = bVarMonthOfYear;
        }
        org.joda.time.b bVarYear = aVar.year();
        if (b(bVarYear)) {
            this.f36708E = bVarYear;
        }
        org.joda.time.b bVarYearOfEra = aVar.yearOfEra();
        if (b(bVarYearOfEra)) {
            this.f36709F = bVarYearOfEra;
        }
        org.joda.time.b bVarYearOfCentury = aVar.yearOfCentury();
        if (b(bVarYearOfCentury)) {
            this.f36710G = bVarYearOfCentury;
        }
        org.joda.time.b bVarCenturyOfEra = aVar.centuryOfEra();
        if (b(bVarCenturyOfEra)) {
            this.f36711H = bVarCenturyOfEra;
        }
        org.joda.time.b bVarEra = aVar.era();
        if (b(bVarEra)) {
            this.f36712I = bVarEra;
        }
    }
}
