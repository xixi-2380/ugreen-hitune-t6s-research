package androidx.compose.animation.core;

import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0682i0;
import androidx.compose.runtime.Q0;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C implements Q0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f8134a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f8135b;
    public final Z c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C0682i0 f8136d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public P f8137e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f8138f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f8139g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f8140h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ D f8141i;

    public C(D d10, Number number, Number number2, Z z10, B b10) {
        this.f8141i = d10;
        this.f8134a = number;
        this.f8135b = number2;
        this.c = z10;
        this.f8136d = C0663c.J(number, androidx.compose.runtime.T.f10671f);
        this.f8137e = new P(b10, z10, this.f8134a, this.f8135b, null);
    }

    @Override // androidx.compose.runtime.Q0
    public final Object getValue() {
        return this.f8136d.getValue();
    }
}
