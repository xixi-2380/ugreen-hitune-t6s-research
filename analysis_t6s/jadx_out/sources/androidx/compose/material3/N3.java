package androidx.compose.material3;

import androidx.p011lifecycle.AbstractC0960s;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class N3 implements androidx.compose.runtime.F {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p051dc.a f9948a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AbstractC0960s f9949b;
    public final /* synthetic */ M3 c;

    public N3(p051dc.a aVar, AbstractC0960s abstractC0960s, M3 m3) {
        this.f9948a = aVar;
        this.f9949b = abstractC0960s;
        this.c = m3;
    }

    @Override // androidx.compose.runtime.F
    public final void dispose() {
        this.f9948a.invoke();
        this.f9949b.c(this.c);
    }
}
