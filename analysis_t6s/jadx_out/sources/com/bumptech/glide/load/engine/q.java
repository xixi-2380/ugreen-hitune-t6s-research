package com.bumptech.glide.load.engine;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class q implements Iterable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19465a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Iterable f19466b;

    public /* synthetic */ q(Iterable iterable, int i3) {
        this.f19465a = i3;
        this.f19466b = iterable;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        switch (this.f19465a) {
            case 0:
                return ((ArrayList) this.f19466b).iterator();
            default:
                return new com.google.common.base.v(this);
        }
    }
}
