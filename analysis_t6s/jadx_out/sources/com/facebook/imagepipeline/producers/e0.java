package com.facebook.imagepipeline.producers;

import android.util.Pair;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class e0 extends AbstractC1095t {
    public final /* synthetic */ f0 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(f0 f0Var, InterfaceC1088l interfaceC1088l) {
        super(interfaceC1088l);
        this.c = f0Var;
    }

    @Override // com.facebook.imagepipeline.producers.AbstractC1095t, com.facebook.imagepipeline.producers.AbstractC1079c
    public final void d() {
        ((AbstractC1079c) this.f20198b).c();
        m();
    }

    @Override // com.facebook.imagepipeline.producers.AbstractC1095t, com.facebook.imagepipeline.producers.AbstractC1079c
    public final void f(Throwable th) {
        ((AbstractC1079c) this.f20198b).e(th);
        m();
    }

    @Override // com.facebook.imagepipeline.producers.AbstractC1079c
    public final void h(int i3, Object obj) {
        ((AbstractC1079c) this.f20198b).g(i3, obj);
        if (AbstractC1079c.a(i3)) {
            m();
        }
    }

    public final void m() {
        Pair pair;
        synchronized (this.c) {
            try {
                pair = (Pair) this.c.c.poll();
                if (pair == null) {
                    this.c.f20161b--;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (pair != null) {
            this.c.f20162d.execute(new d0(this, pair));
        }
    }
}
