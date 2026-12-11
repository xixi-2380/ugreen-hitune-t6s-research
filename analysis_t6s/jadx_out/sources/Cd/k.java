package Cd;

import Qd.q;
import p130jd.AbstractC1919n;
import p130jd.AbstractC1924t;
import p130jd.Y;

/* JADX INFO: loaded from: classes5.dex */
public final class k extends AbstractC1919n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Y f755a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Qd.h f756b;
    public q c;

    public k(Qd.h hVar, byte[] bArr) {
        this.f756b = hVar;
        this.f755a = new Y(org.bouncycastle.util.d.b(bArr));
    }

    @Override // p130jd.AbstractC1919n, p130jd.InterfaceC1912g
    public final AbstractC1924t e() {
        return this.f755a;
    }

    public final synchronized q h() {
        try {
            if (this.c == null) {
                this.c = this.f756b.e(this.f755a.f33694a).o();
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.c;
    }

    public k(q qVar, boolean z10) {
        this.c = qVar.o();
        this.f755a = new Y(qVar.h(z10));
    }
}
