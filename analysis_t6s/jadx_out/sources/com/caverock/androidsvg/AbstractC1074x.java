package com.caverock.androidsvg;

import android.graphics.Matrix;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: renamed from: com.caverock.androidsvg.x, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1074x extends V implements InterfaceC1076z, S {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public HashSet f19838i = null;
    public String j = null;
    public HashSet k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public HashSet f19839l = null;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public HashSet f19840m = null;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Matrix f19841n;

    @Override // com.caverock.androidsvg.S
    public final Set a() {
        return this.k;
    }

    @Override // com.caverock.androidsvg.S
    public final String b() {
        return this.j;
    }

    @Override // com.caverock.androidsvg.S
    public final void d(HashSet hashSet) {
        this.f19838i = hashSet;
    }

    @Override // com.caverock.androidsvg.S
    public final Set e() {
        return this.f19838i;
    }

    @Override // com.caverock.androidsvg.S
    public final void f(HashSet hashSet) {
        this.k = hashSet;
    }

    @Override // com.caverock.androidsvg.S
    public final void h(HashSet hashSet) {
        this.f19840m = hashSet;
    }

    @Override // com.caverock.androidsvg.S
    public final void i(String str) {
        this.j = str;
    }

    @Override // com.caverock.androidsvg.S
    public final void j(HashSet hashSet) {
        this.f19839l = hashSet;
    }

    @Override // com.caverock.androidsvg.InterfaceC1076z
    public final void k(Matrix matrix) {
        this.f19841n = matrix;
    }

    @Override // com.caverock.androidsvg.S
    public final Set l() {
        return this.f19839l;
    }

    @Override // com.caverock.androidsvg.S
    public final Set m() {
        return this.f19840m;
    }
}
