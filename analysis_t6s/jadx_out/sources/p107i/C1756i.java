package p107i;

import androidx.activity.contextaware.d;
import androidx.activity.o;

/* JADX INFO: renamed from: i.i, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C1756i implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AbstractActivityC1757j f30961a;

    public C1756i(AbstractActivityC1757j abstractActivityC1757j) {
        this.f30961a = abstractActivityC1757j;
    }

    @Override // androidx.activity.contextaware.d
    public final void a(o oVar) {
        AbstractActivityC1757j abstractActivityC1757j = this.f30961a;
        o delegate = abstractActivityC1757j.getDelegate();
        delegate.d();
        abstractActivityC1757j.getSavedStateRegistry().a("androidx:appcompat");
        delegate.g();
    }
}
