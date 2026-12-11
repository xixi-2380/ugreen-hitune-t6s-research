package com.google.android.exoplayer2;

import android.util.Pair;
import p146l4.AbstractC2137a;
import p146l4.C2145i;
import p146l4.C2146j;
import p146l4.C2148l;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class J {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20656a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f20657b;

    public /* synthetic */ J(Object obj, int i3) {
        this.f20656a = i3;
        this.f20657b = obj;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x007d  */
    /* JADX WARN: Code duplicated, block: B:37:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:39:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:42:0x00fa  */
    public final void a(i0 i0Var) {
        long j;
        C2146j c2146j;
        p146l4.q qVarB;
        C2146j c2146j2;
        C2145i c2145i;
        long j2;
        long j3;
        p146l4.o oVarA;
        switch (this.f20656a) {
            case 0:
                ((C1152v) ((M) this.f20657b).f20668f).f20913g.c(22);
                break;
            default:
                C2148l c2148l = (C2148l) this.f20657b;
                g0 g0Var = c2148l.f35594m;
                h0 h0Var = c2148l.f35593l;
                if (!c2148l.f35598q) {
                    boolean zO = i0Var.o();
                    Object obj = C2146j.f35587e;
                    if (!zO) {
                        i0Var.m(0, h0Var, 0L);
                        long j9 = h0Var.f20820l;
                        Object obj2 = h0Var.f20812a;
                        C2145i c2145i2 = c2148l.f35596o;
                        if (c2145i2 != null) {
                            long j10 = c2145i2.f35582b;
                            c2148l.f35595n.g(c2145i2.f35581a.f35603a, g0Var);
                            long j11 = g0Var.f20799e + j10;
                            c2148l.f35595n.m(0, h0Var, 0L);
                            if (j11 != h0Var.f20820l) {
                                j = j11;
                            } else {
                                j = j9;
                            }
                        } else {
                            j = j9;
                        }
                        Pair pairI = i0Var.i(c2148l.f35593l, c2148l.f35594m, 0, j);
                        Object obj3 = pairI.first;
                        long jLongValue = ((Long) pairI.second).longValue();
                        if (c2148l.f35599r) {
                            C2146j c2146j3 = c2148l.f35595n;
                            c2146j = new C2146j(i0Var, c2146j3.c, c2146j3.f35588d);
                        } else {
                            c2146j = new C2146j(i0Var, obj2, obj3);
                        }
                        c2148l.f35595n = c2146j;
                        C2145i c2145i3 = c2148l.f35596o;
                        if (c2145i3 != null) {
                            c2148l.q(jLongValue);
                            p146l4.q qVar = c2145i3.f35581a;
                            Object obj4 = qVar.f35603a;
                            if (c2148l.f35595n.f35588d != null && obj4.equals(obj)) {
                                obj4 = c2148l.f35595n.f35588d;
                            }
                            qVarB = qVar.b(obj4);
                        }
                        c2148l.f35599r = true;
                        c2148l.f35598q = true;
                        c2148l.i(c2148l.f35595n);
                        if (qVarB != null) {
                            c2145i = c2148l.f35596o;
                            c2145i.getClass();
                            j2 = c2145i.f35582b;
                            j3 = c2145i.f35586g;
                            if (j3 != -9223372036854775807L) {
                                j2 = j3;
                            }
                            AbstractC2137a abstractC2137a = c2145i.f35583d;
                            abstractC2137a.getClass();
                            oVarA = abstractC2137a.a(qVarB, c2145i.c, j2);
                            c2145i.f35584e = oVarA;
                            if (c2145i.f35585f != null) {
                                oVarA.c(c2145i, j2);
                            }
                        }
                    } else {
                        if (c2148l.f35599r) {
                            C2146j c2146j4 = c2148l.f35595n;
                            c2146j2 = new C2146j(i0Var, c2146j4.c, c2146j4.f35588d);
                        } else {
                            c2146j2 = new C2146j(i0Var, h0.f20810p, obj);
                        }
                        c2148l.f35595n = c2146j2;
                    }
                } else {
                    C2146j c2146j5 = c2148l.f35595n;
                    c2148l.f35595n = new C2146j(i0Var, c2146j5.c, c2146j5.f35588d);
                    C2145i c2145i4 = c2148l.f35596o;
                    if (c2145i4 != null) {
                        c2148l.q(c2145i4.f35586g);
                    }
                }
                qVarB = null;
                c2148l.f35599r = true;
                c2148l.f35598q = true;
                c2148l.i(c2148l.f35595n);
                if (qVarB != null) {
                    c2145i = c2148l.f35596o;
                    c2145i.getClass();
                    j2 = c2145i.f35582b;
                    j3 = c2145i.f35586g;
                    if (j3 != -9223372036854775807L) {
                        j2 = j3;
                    }
                    AbstractC2137a abstractC2137a2 = c2145i.f35583d;
                    abstractC2137a2.getClass();
                    oVarA = abstractC2137a2.a(qVarB, c2145i.c, j2);
                    c2145i.f35584e = oVarA;
                    if (c2145i.f35585f != null) {
                        oVarA.c(c2145i, j2);
                    }
                }
                break;
        }
    }
}
