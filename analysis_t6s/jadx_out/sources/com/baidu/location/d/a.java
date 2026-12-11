package com.baidu.location.d;

import java.util.Locale;
import okhttp3.internal.http.HttpStatusCodesKt;

/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f16574a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f16575b;
    public int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f16576d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f16577e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f16578f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f16579g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f16580h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public char f16581i;
    public int j;
    public int k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f16582l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public String f16583m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public String f16584n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public String f16585o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private boolean f16586p;

    public a() {
        this.f16574a = -1;
        this.f16575b = -1L;
        this.c = -1;
        this.f16576d = -1;
        this.f16577e = Integer.MAX_VALUE;
        this.f16578f = Integer.MAX_VALUE;
        this.f16579g = 0L;
        this.f16580h = -1;
        this.f16581i = '0';
        this.j = Integer.MAX_VALUE;
        this.k = 0;
        this.f16582l = 0;
        this.f16583m = null;
        this.f16584n = null;
        this.f16585o = null;
        this.f16586p = false;
        this.f16579g = System.currentTimeMillis();
    }

    public boolean a() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = this.f16579g;
        return jCurrentTimeMillis - j > 0 && jCurrentTimeMillis - j < 3000;
    }

    public boolean b() {
        return this.f16574a > -1 && this.f16575b > 0;
    }

    public boolean c() {
        return this.f16574a == -1 && this.f16575b == -1 && this.f16576d == -1 && this.c == -1;
    }

    public boolean d() {
        return this.f16574a > -1 && this.f16575b > -1 && this.f16576d == -1 && this.c == -1;
    }

    public boolean e() {
        return this.f16574a > -1 && this.f16575b > -1 && this.f16576d > -1 && this.c > -1;
    }

    public void f() {
        this.f16586p = true;
    }

    public String g() {
        StringBuffer stringBuffer = new StringBuffer(128);
        stringBuffer.append(this.f16575b + 23);
        stringBuffer.append("H");
        stringBuffer.append(this.f16574a + 45);
        stringBuffer.append("K");
        stringBuffer.append(this.f16576d + 54);
        stringBuffer.append("Q");
        stringBuffer.append(this.c + HttpStatusCodesKt.HTTP_NOT_AUTHORITATIVE);
        return stringBuffer.toString();
    }

    public String h() {
        return String.format(Locale.CHINA, "%d|%d|%d|%d", Integer.valueOf(this.c), Integer.valueOf(this.f16576d), Integer.valueOf(this.f16574a), Long.valueOf(this.f16575b));
    }

    public String i() {
        StringBuffer stringBuffer = new StringBuffer(128);
        stringBuffer.append("&nw=");
        stringBuffer.append(this.f16581i);
        stringBuffer.append(String.format(Locale.CHINA, "&cl=%d|%d|%d|%d&cl_s=%d&clp=%d", Integer.valueOf(this.c), Integer.valueOf(this.f16576d), Integer.valueOf(this.f16574a), Long.valueOf(this.f16575b), Integer.valueOf(this.f16580h), Integer.valueOf(this.k)));
        stringBuffer.append("&cl_t=");
        stringBuffer.append(this.f16579g);
        if (this.j != Integer.MAX_VALUE) {
            stringBuffer.append("&cl_cs=");
            stringBuffer.append(this.j);
        }
        if (this.f16586p) {
            stringBuffer.append("&newcl=1");
        }
        stringBuffer.append("&cl_api=");
        stringBuffer.append(this.f16582l);
        if (this.f16585o != null) {
            stringBuffer.append("&clnrs=");
            stringBuffer.append(this.f16585o);
        }
        stringBuffer.append("&cl_list=");
        stringBuffer.append(b.i());
        return stringBuffer.toString();
    }

    public String j() {
        StringBuffer stringBuffer = new StringBuffer(128);
        stringBuffer.append("&nw2=");
        stringBuffer.append(this.f16581i);
        stringBuffer.append(String.format(Locale.CHINA, "&cl2=%d|%d|%d|%d&cl_s2=%d&clp2=%d&cl_t2=%d", Integer.valueOf(this.c), Integer.valueOf(this.f16576d), Integer.valueOf(this.f16574a), Long.valueOf(this.f16575b), Integer.valueOf(this.f16580h), Integer.valueOf(this.k), Long.valueOf(this.f16579g)));
        if (this.j != Integer.MAX_VALUE) {
            stringBuffer.append("&cl_cs2=");
            stringBuffer.append(this.j);
        }
        if (this.f16585o != null) {
            stringBuffer.append("&clnrs2=");
            stringBuffer.append(this.f16585o);
        }
        return stringBuffer.toString();
    }

    public a(int i3, long j, int i10, int i11, int i12, char c, int i13) {
        this.f16577e = Integer.MAX_VALUE;
        this.f16578f = Integer.MAX_VALUE;
        this.f16579g = 0L;
        this.j = Integer.MAX_VALUE;
        this.k = 0;
        this.f16582l = 0;
        this.f16583m = null;
        this.f16584n = null;
        this.f16585o = null;
        this.f16586p = false;
        this.f16574a = i3;
        this.f16575b = j;
        this.c = i10;
        this.f16576d = i11;
        this.f16580h = i12;
        this.f16581i = c;
        this.f16579g = System.currentTimeMillis();
        this.j = i13;
    }

    public boolean a(a aVar) {
        if (this.f16574a != aVar.f16574a || this.f16575b != aVar.f16575b || this.f16576d != aVar.f16576d || this.c != aVar.c) {
            return false;
        }
        String str = this.f16584n;
        if (str == null || !str.equals(aVar.f16584n)) {
            return this.f16584n == null && aVar.f16584n == null;
        }
        return true;
    }

    public a(a aVar) {
        this(aVar.f16574a, aVar.f16575b, aVar.c, aVar.f16576d, aVar.f16580h, aVar.f16581i, aVar.j);
        this.f16579g = aVar.f16579g;
        this.f16583m = aVar.f16583m;
        this.k = aVar.k;
        this.f16585o = aVar.f16585o;
        this.f16582l = aVar.f16582l;
        this.f16584n = aVar.f16584n;
    }
}
