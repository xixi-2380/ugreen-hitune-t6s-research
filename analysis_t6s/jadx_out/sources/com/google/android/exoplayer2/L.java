package com.google.android.exoplayer2;

import java.util.ArrayList;
import p146l4.AbstractC2137a;
import p146l4.C2148l;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class L implements I {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C2148l f20660a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f20662d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f20663e;
    public final ArrayList c = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f20661b = new Object();

    public L(AbstractC2137a abstractC2137a, boolean z10) {
        this.f20660a = new C2148l(abstractC2137a, z10);
    }

    @Override // com.google.android.exoplayer2.I
    public final Object a() {
        return this.f20661b;
    }

    @Override // com.google.android.exoplayer2.I
    public final i0 b() {
        return this.f20660a.f35595n;
    }
}
