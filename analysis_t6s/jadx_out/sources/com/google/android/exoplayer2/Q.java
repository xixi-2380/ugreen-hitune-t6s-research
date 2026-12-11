package com.google.android.exoplayer2;

import C4.C0171f;
import C4.C0172g;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class Q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0172g f20694a;

    static {
        new C0171f(0).f();
    }

    public Q(C0172g c0172g) {
        this.f20694a = c0172g;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Q) {
            return this.f20694a.equals(((Q) obj).f20694a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f20694a.f601a.hashCode();
    }
}
