package com.bumptech.glide.load.engine;

import com.bumptech.glide.load.DataSource;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class B implements InterfaceC1038f, com.bumptech.glide.load.data.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j f19333a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final g f19334b;
    public int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f19335d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public N1.d f19336e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public List f19337f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f19338g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public volatile R1.q f19339h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public File f19340i;
    public C j;

    public B(g gVar, j jVar) {
        this.f19334b = gVar;
        this.f19333a = jVar;
    }

    @Override // com.bumptech.glide.load.engine.InterfaceC1038f
    public final boolean b() {
        List list;
        ArrayList arrayListC;
        ArrayList arrayListA = this.f19334b.a();
        boolean z10 = false;
        if (!arrayListA.isEmpty()) {
            g gVar = this.f19334b;
            com.bumptech.glide.g gVarA = gVar.c.a();
            Class<?> cls = gVar.f19401d.getClass();
            Class cls2 = gVar.f19404g;
            Class cls3 = gVar.k;
            X1.b bVar = gVarA.f19287h;
            p071f2.l lVar = (p071f2.l) ((AtomicReference) bVar.f5600b).getAndSet(null);
            if (lVar == null) {
                lVar = new p071f2.l(cls, cls2, cls3);
            } else {
                lVar.f30305a = cls;
                lVar.f30306b = cls2;
                lVar.c = cls3;
            }
            synchronized (((androidx.collection.f) bVar.c)) {
                list = (List) ((androidx.collection.f) bVar.c).get(lVar);
            }
            ((AtomicReference) bVar.f5600b).set(lVar);
            List list2 = list;
            if (list == null) {
                ArrayList arrayList = new ArrayList();
                R1.u uVar = gVarA.f19281a;
                synchronized (uVar) {
                    arrayListC = uVar.f4416a.c(cls);
                }
                Iterator it = arrayListC.iterator();
                while (it.hasNext()) {
                    for (Class cls4 : gVarA.c.B((Class) it.next(), cls2)) {
                        if (!gVarA.f19285f.b(cls4, cls3).isEmpty() && !arrayList.contains(cls4)) {
                            arrayList.add(cls4);
                        }
                    }
                }
                X1.b bVar2 = gVarA.f19287h;
                List listUnmodifiableList = Collections.unmodifiableList(arrayList);
                synchronized (((androidx.collection.f) bVar2.c)) {
                    ((androidx.collection.f) bVar2.c).put(new p071f2.l(cls, cls2, cls3), listUnmodifiableList);
                }
                list2 = arrayList;
            }
            if (!list2.isEmpty()) {
                while (true) {
                    List list3 = this.f19337f;
                    if (list3 != null && this.f19338g < list3.size()) {
                        this.f19339h = null;
                        while (!z10 && this.f19338g < this.f19337f.size()) {
                            List list4 = this.f19337f;
                            int i3 = this.f19338g;
                            this.f19338g = i3 + 1;
                            R1.r rVar = (R1.r) list4.get(i3);
                            File file = this.f19340i;
                            g gVar2 = this.f19334b;
                            this.f19339h = rVar.b(file, gVar2.f19402e, gVar2.f19403f, gVar2.f19406i);
                            if (this.f19339h != null && this.f19334b.c(this.f19339h.c.b()) != null) {
                                this.f19339h.c.e(this.f19334b.f19410o, this);
                                z10 = true;
                            }
                        }
                        return z10;
                    }
                    int i10 = this.f19335d + 1;
                    this.f19335d = i10;
                    if (i10 >= list2.size()) {
                        int i11 = this.c + 1;
                        this.c = i11;
                        if (i11 >= arrayListA.size()) {
                            break;
                        }
                        this.f19335d = 0;
                    }
                    N1.d dVar = (N1.d) arrayListA.get(this.c);
                    Class cls5 = (Class) list2.get(this.f19335d);
                    N1.j jVarE = this.f19334b.e(cls5);
                    g gVar3 = this.f19334b;
                    this.j = new C(gVar3.c.f19273a, dVar, gVar3.f19409n, gVar3.f19402e, gVar3.f19403f, jVarE, cls5, gVar3.f19406i);
                    File fileK = gVar3.f19405h.a().k(this.j);
                    this.f19340i = fileK;
                    if (fileK != null) {
                        this.f19336e = dVar;
                        this.f19337f = this.f19334b.c.a().f(fileK);
                        this.f19338g = 0;
                    }
                }
            } else if (!File.class.equals(this.f19334b.k)) {
                throw new IllegalStateException("Failed to find any load path from " + this.f19334b.f19401d.getClass() + " to " + this.f19334b.k);
            }
        }
        return false;
    }

    @Override // com.bumptech.glide.load.data.d
    public final void c(Exception exc) {
        this.f19333a.c(this.j, exc, this.f19339h.c, DataSource.RESOURCE_DISK_CACHE);
    }

    @Override // com.bumptech.glide.load.engine.InterfaceC1038f
    public final void cancel() {
        R1.q qVar = this.f19339h;
        if (qVar != null) {
            qVar.c.cancel();
        }
    }

    @Override // com.bumptech.glide.load.data.d
    public final void f(Object obj) {
        this.f19333a.a(this.f19336e, obj, this.f19339h.c, DataSource.RESOURCE_DISK_CACHE, this.j);
    }
}
