package org.bouncycastle.asn1.x500;

import Ad.a;
import java.util.Enumeration;
import p130jd.AbstractC1919n;
import p130jd.AbstractC1924t;
import p130jd.AbstractC1927w;
import p130jd.AbstractC1928x;
import p130jd.InterfaceC1911f;
import p130jd.InterfaceC1912g;
import p130jd.b0;
import p308zd.b;

/* JADX INFO: loaded from: classes5.dex */
public class X500Name extends AbstractC1919n implements InterfaceC1911f {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final a f36528f = a.f178p;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f36529a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f36530b;
    public p000a.a c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public b[] f36531d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public b0 f36532e;

    public X500Name(p000a.a aVar, AbstractC1927w abstractC1927w) {
        b bVar;
        this.c = aVar;
        this.f36531d = new b[abstractC1927w.size()];
        Enumeration enumerationW = abstractC1927w.w();
        boolean z10 = true;
        int i3 = 0;
        while (enumerationW.hasMoreElements()) {
            Object objNextElement = enumerationW.nextElement();
            if (objNextElement instanceof b) {
                bVar = (b) objNextElement;
            } else if (objNextElement != null) {
                AbstractC1928x abstractC1928xT = AbstractC1928x.t(objNextElement);
                bVar = new b();
                bVar.f39642a = abstractC1928xT;
            } else {
                bVar = null;
            }
            z10 &= bVar == objNextElement;
            this.f36531d[i3] = bVar;
            i3++;
        }
        this.f36532e = z10 ? (b0) abstractC1927w.q() : new b0(this.f36531d, 0);
    }

    public static X500Name h(p000a.a aVar, InterfaceC1912g interfaceC1912g) {
        if (!(interfaceC1912g instanceof X500Name)) {
            if (interfaceC1912g != null) {
                return new X500Name(aVar, AbstractC1927w.u(interfaceC1912g));
            }
            return null;
        }
        X500Name x500Name = (X500Name) interfaceC1912g;
        X500Name x500Name2 = new X500Name();
        x500Name2.c = aVar;
        x500Name2.f36531d = x500Name.f36531d;
        x500Name2.f36532e = x500Name.f36532e;
        return x500Name2;
    }

    @Override // p130jd.AbstractC1919n, p130jd.InterfaceC1912g
    public final AbstractC1924t e() {
        return this.f36532e;
    }

    @Override // p130jd.AbstractC1919n
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof X500Name) && !(obj instanceof AbstractC1927w)) {
            return false;
        }
        if (this.f36532e.o(((InterfaceC1912g) obj).e())) {
            return true;
        }
        try {
            p000a.a aVar = this.c;
            X500Name x500Name = new X500Name(AbstractC1927w.u(((InterfaceC1912g) obj).e()));
            aVar.getClass();
            return p000a.a.i(this, x500Name);
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // p130jd.AbstractC1919n
    public final int hashCode() {
        if (this.f36529a) {
            return this.f36530b;
        }
        this.f36529a = true;
        this.c.getClass();
        b[] bVarArrI = i();
        int iHashCode = 0;
        for (int i3 = 0; i3 != bVarArrI.length; i3++) {
            b bVar = bVarArrI[i3];
            if (bVar.f39642a.f33710a.length > 1) {
                p308zd.a[] aVarArrI = bVar.i();
                for (int i10 = 0; i10 != aVarArrI.length; i10++) {
                    iHashCode = (iHashCode ^ aVarArrI[i10].f39640a.f33691a.hashCode()) ^ p000a.b.o(aVarArrI[i10].f39641b).hashCode();
                }
            } else {
                iHashCode = (iHashCode ^ bVar.h().f39640a.f33691a.hashCode()) ^ p000a.b.o(bVarArrI[i3].h().f39641b).hashCode();
            }
        }
        this.f36530b = iHashCode;
        return iHashCode;
    }

    public final b[] i() {
        return (b[]) this.f36531d.clone();
    }

    public final String toString() {
        return this.c.C0(this);
    }

    public X500Name(p000a.a aVar, b[] bVarArr) {
        this.c = aVar;
        b[] bVarArr2 = (b[]) bVarArr.clone();
        this.f36531d = bVarArr2;
        this.f36532e = new b0(bVarArr2, 0);
    }

    public X500Name(AbstractC1927w abstractC1927w) {
        this(f36528f, abstractC1927w);
    }
}
