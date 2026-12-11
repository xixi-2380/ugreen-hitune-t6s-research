package com.squareup.moshi;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class g extends k {
    public static final C7.d c = new C7.d(6);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k f25989a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f25990b;

    public g(k kVar, int i3) {
        this.f25990b = i3;
        this.f25989a = kVar;
    }

    @Override // com.squareup.moshi.k
    public Object a(n nVar) {
        Collection arrayList;
        switch (this.f25990b) {
            case 0:
                arrayList = new ArrayList();
                break;
            default:
                arrayList = new LinkedHashSet();
                break;
        }
        nVar.a();
        while (nVar.m()) {
            arrayList.add(this.f25989a.a(nVar));
        }
        nVar.d();
        return arrayList;
    }

    @Override // com.squareup.moshi.k
    public /* bridge */ /* synthetic */ void f(r rVar, Object obj) throws IOException {
        switch (this.f25990b) {
            case 1:
                g(rVar, (Set) obj);
                break;
            default:
                g(rVar, (Collection) obj);
                break;
        }
    }

    public final void g(r rVar, Collection collection) throws IOException {
        rVar.a();
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            this.f25989a.f(rVar, it.next());
        }
        ((q) rVar).B(1, 2, ']');
    }

    public final String toString() {
        return this.f25989a + ".collection()";
    }
}
