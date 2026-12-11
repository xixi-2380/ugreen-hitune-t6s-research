package com.baidu.mapapi.map;

import android.graphics.Point;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final double f17861a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final double f17862b;
    public final double c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final double f17863d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final double f17864e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final double f17865f;

    public m(double d10, double d11, double d12, double d13) {
        this.f17861a = d10;
        this.f17862b = d12;
        this.c = d11;
        this.f17863d = d13;
        this.f17864e = (d10 + d11) / 2.0d;
        this.f17865f = (d12 + d13) / 2.0d;
    }

    public boolean a(double d10, double d11) {
        return this.f17861a <= d10 && d10 <= this.c && this.f17862b <= d11 && d11 <= this.f17863d;
    }

    public boolean b(m mVar) {
        return mVar.f17861a >= this.f17861a && mVar.c <= this.c && mVar.f17862b >= this.f17862b && mVar.f17863d <= this.f17863d;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("minX: " + this.f17861a);
        sb2.append(" minY: " + this.f17862b);
        sb2.append(" maxX: " + this.c);
        sb2.append(" maxY: " + this.f17863d);
        sb2.append(" midX: " + this.f17864e);
        sb2.append(" midY: " + this.f17865f);
        return sb2.toString();
    }

    public boolean a(Point point) {
        return a(point.x, point.y);
    }

    public boolean a(double d10, double d11, double d12, double d13) {
        return d10 < this.c && this.f17861a < d11 && d12 < this.f17863d && this.f17862b < d13;
    }

    public boolean a(m mVar) {
        return a(mVar.f17861a, mVar.c, mVar.f17862b, mVar.f17863d);
    }
}
