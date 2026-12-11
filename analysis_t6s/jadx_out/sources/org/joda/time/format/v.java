package org.joda.time.format;

import io.netty.util.internal.StringUtil;
import org.apache.commons.codec.language.Soundex;
import org.joda.time.DateTimeFieldType;
import org.joda.time.DateTimeZone;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class v {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public static final C2163b f36838A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public static final C2163b f36839B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public static final C2163b f36840C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public static final C2163b f36841D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public static final C2163b f36842E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public static final C2163b f36843F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public static final C2163b f36844G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public static final C2163b f36845H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public static final C2163b f36846I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public static final C2163b f36847J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public static final C2163b f36848K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public static final C2163b f36849L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public static final C2163b f36850M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public static final C2163b f36851N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    public static final C2163b f36852O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    public static final C2163b f36853P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    public static final C2163b f36854Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    public static final C2163b f36855R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    public static final C2163b f36856S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    public static final C2163b f36857T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    public static final C2163b f36858U;
    public static final C2163b V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public static final C2163b f36859W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    public static final C2163b f36860X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public static final C2163b f36861Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public static final C2163b f36862Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public static final C2163b f36864a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public static final C2163b f36866b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public static final C2163b f36867c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public static final C2163b f36869d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public static final C2163b f36871e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public static final C2163b f36873f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public static final C2163b f36875g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final C2163b f36876h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final C2163b f36877i;
    public static final C2163b j;
    public static final C2163b k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final C2163b f36878l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final C2163b f36879m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final C2163b f36880n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final C2163b f36881o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final C2163b f36882p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final C2163b f36883q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final C2163b f36884r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final C2163b f36885s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final C2163b f36886t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final C2163b f36887u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final C2163b f36888v;
    public static final C2163b w;
    public static final C2163b x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final C2163b f36889y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final C2163b f36890z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C2163b f36863a = B();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C2163b f36865b = s();
    public static final C2163b c = j();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final C2163b f36868d = A();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final C2163b f36870e = z();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final C2163b f36872f = k();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final C2163b f36874g = l();

    static {
        C2163b c2163bM = m();
        f36876h = c2163bM;
        f36877i = r();
        j = v();
        C2163b c2163bP0 = k;
        if (c2163bP0 == null) {
            kotlin.reflect.jvm.internal.impl.load.java.z zVar = new kotlin.reflect.jvm.internal.impl.load.java.z(10);
            zVar.I('.');
            zVar.H(DateTimeFieldType.secondOfDay(), 3, 9);
            c2163bP0 = zVar.p0();
        }
        k = c2163bP0;
        f36878l = t();
        f36879m = q();
        C2163b c2163bP1 = f36880n;
        if (c2163bP1 == null) {
            kotlin.reflect.jvm.internal.impl.load.java.z zVar2 = new kotlin.reflect.jvm.internal.impl.load.java.z(10);
            zVar2.z(B());
            zVar2.z(s());
            c2163bP1 = zVar2.p0();
        }
        f36880n = c2163bP1;
        C2163b c2163bP2 = f36881o;
        if (c2163bP2 == null) {
            kotlin.reflect.jvm.internal.impl.load.java.z zVar3 = new kotlin.reflect.jvm.internal.impl.load.java.z(10);
            zVar3.z(B());
            zVar3.z(s());
            zVar3.z(j());
            c2163bP2 = zVar3.p0();
        }
        f36881o = c2163bP2;
        C2163b c2163bP3 = f36882p;
        if (c2163bP3 == null) {
            kotlin.reflect.jvm.internal.impl.load.java.z zVar4 = new kotlin.reflect.jvm.internal.impl.load.java.z(10);
            zVar4.z(A());
            zVar4.z(z());
            c2163bP3 = zVar4.p0();
        }
        f36882p = c2163bP3;
        C2163b c2163bP4 = f36883q;
        if (c2163bP4 == null) {
            kotlin.reflect.jvm.internal.impl.load.java.z zVar5 = new kotlin.reflect.jvm.internal.impl.load.java.z(10);
            zVar5.z(A());
            zVar5.z(z());
            zVar5.z(k());
            c2163bP4 = zVar5.p0();
        }
        f36883q = c2163bP4;
        C2163b c2163bP5 = f36884r;
        if (c2163bP5 == null) {
            kotlin.reflect.jvm.internal.impl.load.java.z zVar6 = new kotlin.reflect.jvm.internal.impl.load.java.z(10);
            zVar6.z(m());
            zVar6.z(r());
            c2163bP5 = zVar6.p0();
        }
        f36884r = c2163bP5;
        f36885s = n();
        f36886t = p();
        f36887u = o();
        C2163b c2163bP6 = f36888v;
        if (c2163bP6 == null) {
            kotlin.reflect.jvm.internal.impl.load.java.z zVar7 = new kotlin.reflect.jvm.internal.impl.load.java.z(10);
            zVar7.z(c2163bP2);
            zVar7.z(q());
            zVar7.z(c2163bM);
            c2163bP6 = zVar7.p0();
        }
        f36888v = c2163bP6;
        C2163b c2163bP7 = w;
        if (c2163bP7 == null) {
            kotlin.reflect.jvm.internal.impl.load.java.z zVar8 = new kotlin.reflect.jvm.internal.impl.load.java.z(10);
            zVar8.z(c2163bP2);
            zVar8.z(q());
            zVar8.z(c2163bP5);
            c2163bP7 = zVar8.p0();
        }
        w = c2163bP7;
        C2163b c2163bP8 = x;
        if (c2163bP8 == null) {
            kotlin.reflect.jvm.internal.impl.load.java.z zVar9 = new kotlin.reflect.jvm.internal.impl.load.java.z(10);
            zVar9.z(c2163bP2);
            zVar9.z(q());
            zVar9.z(n());
            c2163bP8 = zVar9.p0();
        }
        x = c2163bP8;
        C2163b c2163bP9 = f36889y;
        if (c2163bP9 == null) {
            kotlin.reflect.jvm.internal.impl.load.java.z zVar10 = new kotlin.reflect.jvm.internal.impl.load.java.z(10);
            zVar10.z(c2163bP2);
            zVar10.z(q());
            zVar10.z(p());
            c2163bP9 = zVar10.p0();
        }
        f36889y = c2163bP9;
        C2163b c2163bP10 = f36890z;
        if (c2163bP10 == null) {
            kotlin.reflect.jvm.internal.impl.load.java.z zVar11 = new kotlin.reflect.jvm.internal.impl.load.java.z(10);
            zVar11.z(c2163bP2);
            zVar11.z(q());
            zVar11.z(o());
            c2163bP10 = zVar11.p0();
        }
        f36890z = c2163bP10;
        C2163b c2163bP11 = f36838A;
        if (c2163bP11 == null) {
            kotlin.reflect.jvm.internal.impl.load.java.z zVar12 = new kotlin.reflect.jvm.internal.impl.load.java.z(10);
            zVar12.z(o());
            zVar12.z(t());
            c2163bP11 = zVar12.p0();
        }
        f36838A = c2163bP11;
        C2163b c2163bP12 = f36839B;
        if (c2163bP12 == null) {
            kotlin.reflect.jvm.internal.impl.load.java.z zVar13 = new kotlin.reflect.jvm.internal.impl.load.java.z(10);
            zVar13.z(n());
            zVar13.z(t());
            c2163bP12 = zVar13.p0();
        }
        f36839B = c2163bP12;
        f36840C = w();
        f36841D = x();
        C2163b c2163bP13 = f36842E;
        if (c2163bP13 == null) {
            kotlin.reflect.jvm.internal.impl.load.java.z zVar14 = new kotlin.reflect.jvm.internal.impl.load.java.z(10);
            zVar14.z(c2163bP2);
            zVar14.z(w());
            c2163bP13 = zVar14.p0();
        }
        f36842E = c2163bP13;
        C2163b c2163bP14 = f36843F;
        if (c2163bP14 == null) {
            kotlin.reflect.jvm.internal.impl.load.java.z zVar15 = new kotlin.reflect.jvm.internal.impl.load.java.z(10);
            zVar15.z(c2163bP2);
            zVar15.z(x());
            c2163bP14 = zVar15.p0();
        }
        f36843F = c2163bP14;
        C2163b c2163bP15 = f36844G;
        if (c2163bP15 == null) {
            kotlin.reflect.jvm.internal.impl.load.java.z zVar16 = new kotlin.reflect.jvm.internal.impl.load.java.z(10);
            zVar16.z(c2163bP4);
            zVar16.z(w());
            c2163bP15 = zVar16.p0();
        }
        f36844G = c2163bP15;
        C2163b c2163bP16 = f36845H;
        if (c2163bP16 == null) {
            kotlin.reflect.jvm.internal.impl.load.java.z zVar17 = new kotlin.reflect.jvm.internal.impl.load.java.z(10);
            zVar17.z(c2163bP4);
            zVar17.z(x());
            c2163bP16 = zVar17.p0();
        }
        f36845H = c2163bP16;
        f36846I = u();
        C2163b c2163bP17 = f36847J;
        if (c2163bP17 == null) {
            kotlin.reflect.jvm.internal.impl.load.java.z zVar18 = new kotlin.reflect.jvm.internal.impl.load.java.z(10);
            zVar18.z(u());
            zVar18.z(w());
            c2163bP17 = zVar18.p0();
        }
        f36847J = c2163bP17;
        C2163b c2163bP18 = f36848K;
        if (c2163bP18 == null) {
            kotlin.reflect.jvm.internal.impl.load.java.z zVar19 = new kotlin.reflect.jvm.internal.impl.load.java.z(10);
            zVar19.z(u());
            zVar19.z(x());
            c2163bP18 = zVar19.p0();
        }
        f36848K = c2163bP18;
        f36849L = a();
        f36850M = e();
        f36851N = f();
        f36852O = c();
        f36853P = d();
        C2163b c2163bP19 = f36854Q;
        if (c2163bP19 == null) {
            kotlin.reflect.jvm.internal.impl.load.java.z zVar20 = new kotlin.reflect.jvm.internal.impl.load.java.z(10);
            zVar20.z(a());
            zVar20.z(c());
            c2163bP19 = zVar20.p0();
        }
        f36854Q = c2163bP19;
        C2163b c2163bP20 = f36855R;
        if (c2163bP20 == null) {
            kotlin.reflect.jvm.internal.impl.load.java.z zVar21 = new kotlin.reflect.jvm.internal.impl.load.java.z(10);
            zVar21.z(a());
            zVar21.z(d());
            c2163bP20 = zVar21.p0();
        }
        f36855R = c2163bP20;
        f36856S = b();
        C2163b c2163bP21 = f36857T;
        if (c2163bP21 == null) {
            kotlin.reflect.jvm.internal.impl.load.java.z zVar22 = new kotlin.reflect.jvm.internal.impl.load.java.z(10);
            zVar22.z(b());
            zVar22.z(c());
            c2163bP21 = zVar22.p0();
        }
        f36857T = c2163bP21;
        C2163b c2163bP22 = f36858U;
        if (c2163bP22 == null) {
            kotlin.reflect.jvm.internal.impl.load.java.z zVar23 = new kotlin.reflect.jvm.internal.impl.load.java.z(10);
            zVar23.z(b());
            zVar23.z(d());
            c2163bP22 = zVar23.p0();
        }
        f36858U = c2163bP22;
        V = g();
        C2163b c2163bP23 = f36859W;
        if (c2163bP23 == null) {
            kotlin.reflect.jvm.internal.impl.load.java.z zVar24 = new kotlin.reflect.jvm.internal.impl.load.java.z(10);
            zVar24.z(g());
            zVar24.z(c());
            c2163bP23 = zVar24.p0();
        }
        f36859W = c2163bP23;
        C2163b c2163bP24 = f36860X;
        if (c2163bP24 == null) {
            kotlin.reflect.jvm.internal.impl.load.java.z zVar25 = new kotlin.reflect.jvm.internal.impl.load.java.z(10);
            zVar25.z(g());
            zVar25.z(d());
            c2163bP24 = zVar25.p0();
        }
        f36860X = c2163bP24;
        f36861Y = h();
        f36862Z = y();
        C2163b c2163bP25 = f36864a0;
        if (c2163bP25 == null) {
            kotlin.reflect.jvm.internal.impl.load.java.z zVar26 = new kotlin.reflect.jvm.internal.impl.load.java.z(10);
            zVar26.I('T');
            zVar26.z(t());
            p pVarQ0 = zVar26.q0();
            kotlin.reflect.jvm.internal.impl.load.java.z zVar27 = new kotlin.reflect.jvm.internal.impl.load.java.z(10);
            zVar27.z(h());
            zVar27.K(pVarQ0);
            c2163bP25 = zVar27.p0();
        }
        f36864a0 = c2163bP25;
        C2163b c2163bK = f36866b0;
        if (c2163bK == null) {
            c2163bK = h().k(DateTimeZone.UTC);
        }
        f36866b0 = c2163bK;
        C2163b c2163bP26 = f36867c0;
        if (c2163bP26 == null) {
            kotlin.reflect.jvm.internal.impl.load.java.z zVar28 = new kotlin.reflect.jvm.internal.impl.load.java.z(10);
            zVar28.K(q().f36796b);
            zVar28.z(y());
            zVar28.K(t().f36796b);
            c2163bP26 = zVar28.p0();
        }
        f36867c0 = c2163bP26;
        C2163b c2163bK2 = f36869d0;
        if (c2163bK2 == null) {
            kotlin.reflect.jvm.internal.impl.load.java.z zVar29 = new kotlin.reflect.jvm.internal.impl.load.java.z(10);
            zVar29.K(q().f36796b);
            zVar29.z(y());
            c2163bK2 = zVar29.p0().k(DateTimeZone.UTC);
        }
        f36869d0 = c2163bK2;
        C2163b c2163bP27 = f36871e0;
        if (c2163bP27 == null) {
            kotlin.reflect.jvm.internal.impl.load.java.z zVar30 = new kotlin.reflect.jvm.internal.impl.load.java.z(10);
            zVar30.I('T');
            zVar30.z(y());
            zVar30.K(t().f36796b);
            p pVarQ1 = zVar30.q0();
            kotlin.reflect.jvm.internal.impl.load.java.z zVar31 = new kotlin.reflect.jvm.internal.impl.load.java.z(10);
            zVar31.A(new p[]{pVarQ1, i().f36796b});
            c2163bP27 = zVar31.p0();
        }
        f36871e0 = c2163bP27;
        f36873f0 = i();
        C2163b c2163bK3 = f36875g0;
        if (c2163bK3 == null) {
            kotlin.reflect.jvm.internal.impl.load.java.z zVar32 = new kotlin.reflect.jvm.internal.impl.load.java.z(10);
            zVar32.I('T');
            zVar32.z(y());
            p pVarQ2 = zVar32.q0();
            kotlin.reflect.jvm.internal.impl.load.java.z zVar33 = new kotlin.reflect.jvm.internal.impl.load.java.z(10);
            zVar33.z(h());
            zVar33.K(pVarQ2);
            c2163bK3 = zVar33.p0().k(DateTimeZone.UTC);
        }
        f36875g0 = c2163bK3;
    }

    public static C2163b A() {
        C2163b c2163b = f36868d;
        if (c2163b != null) {
            return c2163b;
        }
        kotlin.reflect.jvm.internal.impl.load.java.z zVar = new kotlin.reflect.jvm.internal.impl.load.java.z(10);
        zVar.L(DateTimeFieldType.weekyear(), 4, 9);
        return zVar.p0();
    }

    public static C2163b B() {
        C2163b c2163b = f36863a;
        if (c2163b != null) {
            return c2163b;
        }
        kotlin.reflect.jvm.internal.impl.load.java.z zVar = new kotlin.reflect.jvm.internal.impl.load.java.z(10);
        zVar.L(DateTimeFieldType.year(), 4, 9);
        return zVar.p0();
    }

    public static C2163b a() {
        C2163b c2163b = f36849L;
        if (c2163b != null) {
            return c2163b;
        }
        kotlin.reflect.jvm.internal.impl.load.java.z zVar = new kotlin.reflect.jvm.internal.impl.load.java.z(10);
        zVar.L(DateTimeFieldType.year(), 4, 4);
        zVar.G(DateTimeFieldType.monthOfYear(), 2);
        zVar.G(DateTimeFieldType.dayOfMonth(), 2);
        return zVar.p0();
    }

    public static C2163b b() {
        C2163b c2163b = f36856S;
        if (c2163b != null) {
            return c2163b;
        }
        kotlin.reflect.jvm.internal.impl.load.java.z zVar = new kotlin.reflect.jvm.internal.impl.load.java.z(10);
        zVar.L(DateTimeFieldType.year(), 4, 4);
        zVar.G(DateTimeFieldType.dayOfYear(), 3);
        return zVar.p0();
    }

    public static C2163b c() {
        C2163b c2163b = f36852O;
        if (c2163b != null) {
            return c2163b;
        }
        kotlin.reflect.jvm.internal.impl.load.java.z zVar = new kotlin.reflect.jvm.internal.impl.load.java.z(10);
        zVar.z(q());
        zVar.z(e());
        return zVar.p0();
    }

    public static C2163b d() {
        C2163b c2163b = f36853P;
        if (c2163b != null) {
            return c2163b;
        }
        kotlin.reflect.jvm.internal.impl.load.java.z zVar = new kotlin.reflect.jvm.internal.impl.load.java.z(10);
        zVar.z(q());
        zVar.z(f());
        return zVar.p0();
    }

    public static C2163b e() {
        C2163b c2163b = f36850M;
        if (c2163b != null) {
            return c2163b;
        }
        kotlin.reflect.jvm.internal.impl.load.java.z zVar = new kotlin.reflect.jvm.internal.impl.load.java.z(10);
        zVar.G(DateTimeFieldType.hourOfDay(), 2);
        zVar.G(DateTimeFieldType.minuteOfHour(), 2);
        zVar.G(DateTimeFieldType.secondOfMinute(), 2);
        zVar.I('.');
        zVar.H(DateTimeFieldType.secondOfDay(), 3, 9);
        zVar.B(new m("Z", "Z", false, 2));
        return zVar.p0();
    }

    public static C2163b f() {
        C2163b c2163b = f36851N;
        if (c2163b != null) {
            return c2163b;
        }
        kotlin.reflect.jvm.internal.impl.load.java.z zVar = new kotlin.reflect.jvm.internal.impl.load.java.z(10);
        zVar.G(DateTimeFieldType.hourOfDay(), 2);
        zVar.G(DateTimeFieldType.minuteOfHour(), 2);
        zVar.G(DateTimeFieldType.secondOfMinute(), 2);
        zVar.B(new m("Z", "Z", false, 2));
        return zVar.p0();
    }

    public static C2163b g() {
        C2163b c2163b = V;
        if (c2163b != null) {
            return c2163b;
        }
        kotlin.reflect.jvm.internal.impl.load.java.z zVar = new kotlin.reflect.jvm.internal.impl.load.java.z(10);
        zVar.L(DateTimeFieldType.weekyear(), 4, 4);
        zVar.I('W');
        zVar.G(DateTimeFieldType.weekOfWeekyear(), 2);
        zVar.G(DateTimeFieldType.dayOfWeek(), 1);
        return zVar.p0();
    }

    public static C2163b h() {
        C2163b c2163b = f36861Y;
        if (c2163b != null) {
            return c2163b;
        }
        kotlin.reflect.jvm.internal.impl.load.java.z zVar = new kotlin.reflect.jvm.internal.impl.load.java.z(10);
        kotlin.reflect.jvm.internal.impl.load.java.z zVar2 = new kotlin.reflect.jvm.internal.impl.load.java.z(10);
        zVar2.z(B());
        kotlin.reflect.jvm.internal.impl.load.java.z zVar3 = new kotlin.reflect.jvm.internal.impl.load.java.z(10);
        zVar3.z(s());
        zVar3.K(j().f36796b);
        zVar2.K(zVar3.q0());
        p pVarQ0 = zVar2.q0();
        kotlin.reflect.jvm.internal.impl.load.java.z zVar4 = new kotlin.reflect.jvm.internal.impl.load.java.z(10);
        zVar4.z(A());
        zVar4.z(z());
        zVar4.K(k().f36796b);
        p pVarQ1 = zVar4.q0();
        kotlin.reflect.jvm.internal.impl.load.java.z zVar5 = new kotlin.reflect.jvm.internal.impl.load.java.z(10);
        zVar5.z(B());
        zVar5.z(l());
        zVar.A(new p[]{pVarQ0, pVarQ1, zVar5.q0()});
        return zVar.p0();
    }

    public static C2163b i() {
        C2163b c2163b = f36873f0;
        if (c2163b != null) {
            return c2163b;
        }
        kotlin.reflect.jvm.internal.impl.load.java.z zVar = new kotlin.reflect.jvm.internal.impl.load.java.z(10);
        zVar.I('T');
        zVar.K(y().f36796b);
        zVar.K(t().f36796b);
        p pVarQ0 = zVar.q0();
        kotlin.reflect.jvm.internal.impl.load.java.z zVar2 = new kotlin.reflect.jvm.internal.impl.load.java.z(10);
        zVar2.z(h());
        zVar2.K(pVarQ0);
        return zVar2.p0();
    }

    public static C2163b j() {
        C2163b c2163b = c;
        if (c2163b != null) {
            return c2163b;
        }
        kotlin.reflect.jvm.internal.impl.load.java.z zVar = new kotlin.reflect.jvm.internal.impl.load.java.z(10);
        zVar.I(Soundex.SILENT_MARKER);
        zVar.D(2);
        return zVar.p0();
    }

    public static C2163b k() {
        C2163b c2163b = f36872f;
        if (c2163b != null) {
            return c2163b;
        }
        kotlin.reflect.jvm.internal.impl.load.java.z zVar = new kotlin.reflect.jvm.internal.impl.load.java.z(10);
        zVar.I(Soundex.SILENT_MARKER);
        zVar.E(1);
        return zVar.p0();
    }

    public static C2163b l() {
        C2163b c2163b = f36874g;
        if (c2163b != null) {
            return c2163b;
        }
        kotlin.reflect.jvm.internal.impl.load.java.z zVar = new kotlin.reflect.jvm.internal.impl.load.java.z(10);
        zVar.I(Soundex.SILENT_MARKER);
        zVar.F(DateTimeFieldType.dayOfYear(), 3, 3);
        return zVar.p0();
    }

    public static C2163b m() {
        C2163b c2163b = f36876h;
        if (c2163b != null) {
            return c2163b;
        }
        kotlin.reflect.jvm.internal.impl.load.java.z zVar = new kotlin.reflect.jvm.internal.impl.load.java.z(10);
        zVar.F(DateTimeFieldType.hourOfDay(), 2, 2);
        return zVar.p0();
    }

    public static C2163b n() {
        C2163b c2163b = f36885s;
        if (c2163b != null) {
            return c2163b;
        }
        kotlin.reflect.jvm.internal.impl.load.java.z zVar = new kotlin.reflect.jvm.internal.impl.load.java.z(10);
        zVar.z(m());
        zVar.z(r());
        zVar.z(v());
        return zVar.p0();
    }

    public static C2163b o() {
        C2163b c2163b = f36887u;
        if (c2163b != null) {
            return c2163b;
        }
        kotlin.reflect.jvm.internal.impl.load.java.z zVar = new kotlin.reflect.jvm.internal.impl.load.java.z(10);
        zVar.z(m());
        zVar.z(r());
        zVar.z(v());
        C2163b c2163bP0 = k;
        if (c2163bP0 == null) {
            kotlin.reflect.jvm.internal.impl.load.java.z zVar2 = new kotlin.reflect.jvm.internal.impl.load.java.z(10);
            zVar2.I('.');
            zVar2.H(DateTimeFieldType.secondOfDay(), 3, 9);
            c2163bP0 = zVar2.p0();
        }
        zVar.z(c2163bP0);
        return zVar.p0();
    }

    public static C2163b p() {
        C2163b c2163b = f36886t;
        if (c2163b != null) {
            return c2163b;
        }
        kotlin.reflect.jvm.internal.impl.load.java.z zVar = new kotlin.reflect.jvm.internal.impl.load.java.z(10);
        zVar.z(m());
        zVar.z(r());
        zVar.z(v());
        zVar.I('.');
        zVar.H(DateTimeFieldType.secondOfDay(), 3, 3);
        return zVar.p0();
    }

    public static C2163b q() {
        C2163b c2163b = f36879m;
        if (c2163b != null) {
            return c2163b;
        }
        kotlin.reflect.jvm.internal.impl.load.java.z zVar = new kotlin.reflect.jvm.internal.impl.load.java.z(10);
        zVar.I('T');
        return zVar.p0();
    }

    public static C2163b r() {
        C2163b c2163b = f36877i;
        if (c2163b != null) {
            return c2163b;
        }
        kotlin.reflect.jvm.internal.impl.load.java.z zVar = new kotlin.reflect.jvm.internal.impl.load.java.z(10);
        zVar.I(':');
        zVar.F(DateTimeFieldType.minuteOfHour(), 2, 2);
        return zVar.p0();
    }

    public static C2163b s() {
        C2163b c2163b = f36865b;
        if (c2163b != null) {
            return c2163b;
        }
        kotlin.reflect.jvm.internal.impl.load.java.z zVar = new kotlin.reflect.jvm.internal.impl.load.java.z(10);
        zVar.I(Soundex.SILENT_MARKER);
        zVar.F(DateTimeFieldType.monthOfYear(), 2, 2);
        return zVar.p0();
    }

    public static C2163b t() {
        C2163b c2163b = f36878l;
        if (c2163b != null) {
            return c2163b;
        }
        kotlin.reflect.jvm.internal.impl.load.java.z zVar = new kotlin.reflect.jvm.internal.impl.load.java.z(10);
        zVar.B(new m("Z", "Z", true, 4));
        return zVar.p0();
    }

    public static C2163b u() {
        C2163b c2163b = f36846I;
        if (c2163b != null) {
            return c2163b;
        }
        kotlin.reflect.jvm.internal.impl.load.java.z zVar = new kotlin.reflect.jvm.internal.impl.load.java.z(10);
        zVar.z(B());
        zVar.z(l());
        return zVar.p0();
    }

    public static C2163b v() {
        C2163b c2163b = j;
        if (c2163b != null) {
            return c2163b;
        }
        kotlin.reflect.jvm.internal.impl.load.java.z zVar = new kotlin.reflect.jvm.internal.impl.load.java.z(10);
        zVar.I(':');
        zVar.F(DateTimeFieldType.secondOfMinute(), 2, 2);
        return zVar.p0();
    }

    public static C2163b w() {
        C2163b c2163b = f36840C;
        if (c2163b != null) {
            return c2163b;
        }
        kotlin.reflect.jvm.internal.impl.load.java.z zVar = new kotlin.reflect.jvm.internal.impl.load.java.z(10);
        zVar.z(q());
        C2163b c2163bP0 = f36838A;
        if (c2163bP0 == null) {
            kotlin.reflect.jvm.internal.impl.load.java.z zVar2 = new kotlin.reflect.jvm.internal.impl.load.java.z(10);
            zVar2.z(o());
            zVar2.z(t());
            c2163bP0 = zVar2.p0();
        }
        zVar.z(c2163bP0);
        return zVar.p0();
    }

    public static C2163b x() {
        C2163b c2163b = f36841D;
        if (c2163b != null) {
            return c2163b;
        }
        kotlin.reflect.jvm.internal.impl.load.java.z zVar = new kotlin.reflect.jvm.internal.impl.load.java.z(10);
        zVar.z(q());
        C2163b c2163bP0 = f36839B;
        if (c2163bP0 == null) {
            kotlin.reflect.jvm.internal.impl.load.java.z zVar2 = new kotlin.reflect.jvm.internal.impl.load.java.z(10);
            zVar2.z(n());
            zVar2.z(t());
            c2163bP0 = zVar2.p0();
        }
        zVar.z(c2163bP0);
        return zVar.p0();
    }

    public static C2163b y() {
        C2163b c2163b = f36862Z;
        if (c2163b != null) {
            return c2163b;
        }
        kotlin.reflect.jvm.internal.impl.load.java.z zVar = new kotlin.reflect.jvm.internal.impl.load.java.z(10);
        kotlin.reflect.jvm.internal.impl.load.java.z zVar2 = new kotlin.reflect.jvm.internal.impl.load.java.z(10);
        zVar2.I('.');
        p pVarQ0 = zVar2.q0();
        kotlin.reflect.jvm.internal.impl.load.java.z zVar3 = new kotlin.reflect.jvm.internal.impl.load.java.z(10);
        zVar3.I(StringUtil.COMMA);
        zVar.A(new p[]{pVarQ0, zVar3.q0()});
        p pVarQ1 = zVar.q0();
        kotlin.reflect.jvm.internal.impl.load.java.z zVar4 = new kotlin.reflect.jvm.internal.impl.load.java.z(10);
        zVar4.z(m());
        kotlin.reflect.jvm.internal.impl.load.java.z zVar5 = new kotlin.reflect.jvm.internal.impl.load.java.z(10);
        zVar5.z(r());
        kotlin.reflect.jvm.internal.impl.load.java.z zVar6 = new kotlin.reflect.jvm.internal.impl.load.java.z(10);
        zVar6.z(v());
        kotlin.reflect.jvm.internal.impl.load.java.z zVar7 = new kotlin.reflect.jvm.internal.impl.load.java.z(10);
        zVar7.C(null, pVarQ1);
        zVar7.H(DateTimeFieldType.secondOfDay(), 1, 9);
        zVar6.K(zVar7.q0());
        p pVarQ2 = zVar6.q0();
        kotlin.reflect.jvm.internal.impl.load.java.z zVar8 = new kotlin.reflect.jvm.internal.impl.load.java.z(10);
        zVar8.C(null, pVarQ1);
        zVar8.H(DateTimeFieldType.minuteOfDay(), 1, 9);
        zVar5.A(new p[]{pVarQ2, zVar8.q0(), null});
        p pVarQ3 = zVar5.q0();
        kotlin.reflect.jvm.internal.impl.load.java.z zVar9 = new kotlin.reflect.jvm.internal.impl.load.java.z(10);
        zVar9.C(null, pVarQ1);
        zVar9.H(DateTimeFieldType.hourOfDay(), 1, 9);
        zVar4.A(new p[]{pVarQ3, zVar9.q0(), null});
        return zVar4.p0();
    }

    public static C2163b z() {
        C2163b c2163b = f36870e;
        if (c2163b != null) {
            return c2163b;
        }
        kotlin.reflect.jvm.internal.impl.load.java.z zVar = new kotlin.reflect.jvm.internal.impl.load.java.z(10);
        zVar.J("-W");
        zVar.F(DateTimeFieldType.weekOfWeekyear(), 2, 2);
        return zVar.p0();
    }
}
