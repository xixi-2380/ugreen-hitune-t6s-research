package androidx.compose.animation.core;

import androidx.appcompat.widget.d1;
import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0682i0;
import androidx.compose.runtime.Q0;

/* JADX INFO: renamed from: androidx.compose.animation.core.h, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0380h implements Q0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Z f8245a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C0682i0 f8246b;
    public AbstractC0385m c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f8247d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f8248e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f8249f;

    public /* synthetic */ C0380h(Z z10, Object obj, AbstractC0385m abstractC0385m, int i3) {
        this(z10, obj, (i3 & 4) != 0 ? null : abstractC0385m, Long.MIN_VALUE, Long.MIN_VALUE, false);
    }

    public final Object b() {
        return ((a0) this.f8245a).f8212b.invoke(this.c);
    }

    @Override // androidx.compose.runtime.Q0
    public final Object getValue() {
        return this.f8246b.getValue();
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("AnimationState(value=");
        sb2.append(this.f8246b.getValue());
        sb2.append(", velocity=");
        sb2.append(b());
        sb2.append(", isRunning=");
        sb2.append(this.f8249f);
        sb2.append(", lastFrameTimeNanos=");
        sb2.append(this.f8247d);
        sb2.append(", finishedTimeNanos=");
        return d1.s(sb2, this.f8248e, ')');
    }

    public C0380h(Z z10, Object obj, AbstractC0385m abstractC0385m, long j, long j2, boolean z11) {
        AbstractC0385m abstractC0385mM;
        this.f8245a = z10;
        this.f8246b = C0663c.J(obj, androidx.compose.runtime.T.f10671f);
        if (abstractC0385m != null) {
            abstractC0385mM = AbstractC0374b.m(abstractC0385m);
        } else {
            abstractC0385mM = (AbstractC0385m) ((a0) z10).f8211a.invoke(obj);
            abstractC0385mM.d();
        }
        this.c = abstractC0385mM;
        this.f8247d = j;
        this.f8248e = j2;
        this.f8249f = z11;
    }
}
