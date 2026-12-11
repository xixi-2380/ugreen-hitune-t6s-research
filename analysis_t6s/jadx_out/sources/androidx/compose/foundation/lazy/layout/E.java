package androidx.compose.foundation.lazy.layout;

import androidx.compose.ui.layout.a0;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class E implements C {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f8921a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f8922b;
    public a0 c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f8923d;

    public E(int i3, long j) {
        this.f8921a = i3;
        this.f8922b = j;
    }

    @Override // androidx.compose.foundation.lazy.layout.C
    public final void cancel() {
        if (this.f8923d) {
            return;
        }
        this.f8923d = true;
        a0 a0Var = this.c;
        if (a0Var != null) {
            a0Var.dispose();
        }
        this.c = null;
    }
}
