package androidx.compose.foundation.lazy.layout;

import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0676f0;
import androidx.compose.runtime.C0682i0;
import androidx.compose.runtime.T;
import androidx.compose.ui.layout.S;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class A implements S {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f8914a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final B f8915b;
    public final C0676f0 c = C0663c.I(-1);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C0676f0 f8916d = C0663c.I(0);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C0682i0 f8917e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C0682i0 f8918f;

    public A(Object obj, B b10) {
        this.f8914a = obj;
        this.f8915b = b10;
        T t3 = T.f10671f;
        this.f8917e = C0663c.J(null, t3);
        this.f8918f = C0663c.J(null, t3);
    }

    public final A a() {
        A a2;
        C0676f0 c0676f0 = this.f8916d;
        if (c0676f0.k() == 0) {
            this.f8915b.f8919a.add(this);
            S s10 = (S) this.f8918f.getValue();
            if (s10 != null) {
                a2 = (A) s10;
                a2.a();
            } else {
                a2 = null;
            }
            this.f8917e.setValue(a2);
        }
        c0676f0.l(c0676f0.k() + 1);
        return this;
    }

    public final void b() {
        C0676f0 c0676f0 = this.f8916d;
        if (c0676f0.k() <= 0) {
            throw new IllegalStateException("Release should only be called once");
        }
        c0676f0.l(c0676f0.k() - 1);
        if (c0676f0.k() == 0) {
            this.f8915b.f8919a.remove(this);
            C0682i0 c0682i0 = this.f8917e;
            A a2 = (A) c0682i0.getValue();
            if (a2 != null) {
                a2.b();
            }
            c0682i0.setValue(null);
        }
    }
}
