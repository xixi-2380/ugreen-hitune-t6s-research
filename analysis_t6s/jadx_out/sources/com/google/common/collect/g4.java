package com.google.common.collect;

import java.util.ConcurrentModificationException;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class g4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f21864a;

    public final void a(Object obj, f4 f4Var) {
        if (this.f21864a != obj) {
            throw new ConcurrentModificationException();
        }
        this.f21864a = f4Var;
    }
}
