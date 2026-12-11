package androidx.activity.compose;

import androidx.activity.A;
import androidx.activity.C0299b;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class i extends A {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public kotlinx.coroutines.internal.e f7454a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Function2 f7455b;
    public h c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f7456d;

    @Override // androidx.activity.A
    public final void handleOnBackCancelled() {
        super.handleOnBackCancelled();
        h hVar = this.c;
        if (hVar != null) {
            hVar.a();
        }
        h hVar2 = this.c;
        if (hVar2 != null) {
            hVar2.f7452a = false;
        }
        this.f7456d = false;
    }

    @Override // androidx.activity.A
    public final void handleOnBackPressed() {
        h hVar = this.c;
        if (hVar != null && !hVar.f7452a) {
            hVar.a();
            this.c = null;
        }
        if (this.c == null) {
            this.c = new h(this.f7454a, false, this.f7455b, this);
        }
        h hVar2 = this.c;
        if (hVar2 != null) {
            hVar2.f7453b.q(null);
        }
        h hVar3 = this.c;
        if (hVar3 != null) {
            hVar3.f7452a = false;
        }
        this.f7456d = false;
    }

    @Override // androidx.activity.A
    public final void handleOnBackProgressed(C0299b c0299b) {
        super.handleOnBackProgressed(c0299b);
        h hVar = this.c;
        if (hVar != null) {
            hVar.f7453b.g(c0299b);
        }
    }

    @Override // androidx.activity.A
    public final void handleOnBackStarted(C0299b c0299b) {
        super.handleOnBackStarted(c0299b);
        h hVar = this.c;
        if (hVar != null) {
            hVar.a();
        }
        if (isEnabled()) {
            this.c = new h(this.f7454a, true, this.f7455b, this);
        }
        this.f7456d = true;
    }
}
