package com.caverock.androidsvg;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class T extends V implements U, S {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public List f19732i = new ArrayList();
    public HashSet j = null;
    public String k = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public HashSet f19733l = null;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public HashSet f19734m = null;

    @Override // com.caverock.androidsvg.S
    public final Set a() {
        return null;
    }

    @Override // com.caverock.androidsvg.S
    public final String b() {
        return this.k;
    }

    @Override // com.caverock.androidsvg.S
    public final void d(HashSet hashSet) {
        this.j = hashSet;
    }

    @Override // com.caverock.androidsvg.S
    public final Set e() {
        return this.j;
    }

    @Override // com.caverock.androidsvg.U
    public void g(Y y6) {
        this.f19732i.add(y6);
    }

    @Override // com.caverock.androidsvg.U
    public final List getChildren() {
        return this.f19732i;
    }

    @Override // com.caverock.androidsvg.S
    public final void h(HashSet hashSet) {
        this.f19734m = hashSet;
    }

    @Override // com.caverock.androidsvg.S
    public final void i(String str) {
        this.k = str;
    }

    @Override // com.caverock.androidsvg.S
    public final void j(HashSet hashSet) {
        this.f19733l = hashSet;
    }

    @Override // com.caverock.androidsvg.S
    public final Set l() {
        return this.f19733l;
    }

    @Override // com.caverock.androidsvg.S
    public final Set m() {
        return this.f19734m;
    }

    @Override // com.caverock.androidsvg.S
    public final void f(HashSet hashSet) {
    }
}
