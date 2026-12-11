package androidx.compose.runtime;

import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.coroutines.EmptyCoroutineContext;

/* JADX INFO: renamed from: androidx.compose.runtime.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0687l extends AbstractC0695p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f10774a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f10775b;
    public final boolean c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public HashSet f10776d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final LinkedHashSet f10777e = new LinkedHashSet();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C0682i0 f10778f = C0663c.J(androidx.compose.runtime.internal.f.f10763f, T.f10669d);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ C0691n f10779g;

    public C0687l(C0691n c0691n, int i3, boolean z10, boolean z11, T t3) {
        this.f10779g = c0691n;
        this.f10774a = i3;
        this.f10775b = z10;
        this.c = z11;
    }

    @Override // androidx.compose.runtime.AbstractC0695p
    public final void a(C0700s c0700s, androidx.compose.runtime.internal.a aVar) {
        this.f10779g.f10800b.a(c0700s, aVar);
    }

    @Override // androidx.compose.runtime.AbstractC0695p
    public final void b() {
        this.f10779g.f10819z--;
    }

    @Override // androidx.compose.runtime.AbstractC0695p
    public final boolean c() {
        return this.f10779g.f10800b.c();
    }

    @Override // androidx.compose.runtime.AbstractC0695p
    public final boolean d() {
        return this.f10775b;
    }

    @Override // androidx.compose.runtime.AbstractC0695p
    public final boolean e() {
        return this.c;
    }

    @Override // androidx.compose.runtime.AbstractC0695p
    public final InterfaceC0688l0 f() {
        return (InterfaceC0688l0) this.f10778f.getValue();
    }

    @Override // androidx.compose.runtime.AbstractC0695p
    public final int g() {
        return this.f10774a;
    }

    @Override // androidx.compose.runtime.AbstractC0695p
    public final kotlin.coroutines.h h() {
        return this.f10779g.f10800b.h();
    }

    @Override // androidx.compose.runtime.AbstractC0695p
    public final kotlin.coroutines.h i() {
        kotlin.coroutines.h hVarI = this.f10779g.f10804g.f10843a.i();
        return hVarI == null ? EmptyCoroutineContext.INSTANCE : hVarI;
    }

    @Override // androidx.compose.runtime.AbstractC0695p
    public final void j(C0700s c0700s) {
        C0691n c0691n = this.f10779g;
        c0691n.f10800b.j(c0691n.f10804g);
        c0691n.f10800b.j(c0700s);
    }

    @Override // androidx.compose.runtime.AbstractC0695p
    public final void k(Set set) {
        HashSet hashSet = this.f10776d;
        if (hashSet == null) {
            hashSet = new HashSet();
            this.f10776d = hashSet;
        }
        hashSet.add(set);
    }

    @Override // androidx.compose.runtime.AbstractC0695p
    public final void l(C0691n c0691n) {
        this.f10777e.add(c0691n);
    }

    @Override // androidx.compose.runtime.AbstractC0695p
    public final void m(C0700s c0700s) {
        this.f10779g.f10800b.m(c0700s);
    }

    @Override // androidx.compose.runtime.AbstractC0695p
    public final void n() {
        this.f10779g.f10819z++;
    }

    @Override // androidx.compose.runtime.AbstractC0695p
    public final void o(InterfaceC0683j interfaceC0683j) {
        HashSet<Set> hashSet = this.f10776d;
        if (hashSet != null) {
            for (Set set : hashSet) {
                kotlin.jvm.internal.h.e(interfaceC0683j, "null cannot be cast to non-null type androidx.compose.runtime.ComposerImpl");
                set.remove(((C0691n) interfaceC0683j).c);
            }
        }
        LinkedHashSet linkedHashSet = this.f10777e;
        kotlin.jvm.internal.n.a(linkedHashSet);
        linkedHashSet.remove(interfaceC0683j);
    }

    @Override // androidx.compose.runtime.AbstractC0695p
    public final void p(C0700s c0700s) {
        this.f10779g.f10800b.p(c0700s);
    }

    public final void q() {
        LinkedHashSet<C0691n> linkedHashSet = this.f10777e;
        if (linkedHashSet.isEmpty()) {
            return;
        }
        HashSet hashSet = this.f10776d;
        if (hashSet != null) {
            for (C0691n c0691n : linkedHashSet) {
                Iterator it = hashSet.iterator();
                while (it.hasNext()) {
                    ((Set) it.next()).remove(c0691n.c);
                }
            }
        }
        linkedHashSet.clear();
    }
}
