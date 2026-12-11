package com.bumptech.glide.load.engine;

import com.bumptech.glide.load.DataSource;
import java.io.File;
import java.util.List;

/* JADX INFO: renamed from: com.bumptech.glide.load.engine.c, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C1035c implements InterfaceC1038f, com.bumptech.glide.load.data.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final List f19390a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final g f19391b;
    public final InterfaceC1037e c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f19392d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public N1.d f19393e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public List f19394f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f19395g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public volatile R1.q f19396h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public File f19397i;

    public C1035c(List list, g gVar, InterfaceC1037e interfaceC1037e) {
        this.f19390a = list;
        this.f19391b = gVar;
        this.c = interfaceC1037e;
    }

    @Override // com.bumptech.glide.load.engine.InterfaceC1038f
    public final boolean b() {
        while (true) {
            List list = this.f19394f;
            boolean z10 = false;
            if (list != null && this.f19395g < list.size()) {
                this.f19396h = null;
                while (!z10 && this.f19395g < this.f19394f.size()) {
                    List list2 = this.f19394f;
                    int i3 = this.f19395g;
                    this.f19395g = i3 + 1;
                    R1.r rVar = (R1.r) list2.get(i3);
                    File file = this.f19397i;
                    g gVar = this.f19391b;
                    this.f19396h = rVar.b(file, gVar.f19402e, gVar.f19403f, gVar.f19406i);
                    if (this.f19396h != null && this.f19391b.c(this.f19396h.c.b()) != null) {
                        this.f19396h.c.e(this.f19391b.f19410o, this);
                        z10 = true;
                    }
                }
                return z10;
            }
            int i10 = this.f19392d + 1;
            this.f19392d = i10;
            if (i10 >= this.f19390a.size()) {
                return false;
            }
            N1.d dVar = (N1.d) this.f19390a.get(this.f19392d);
            g gVar2 = this.f19391b;
            File fileK = gVar2.f19405h.a().k(new C1036d(dVar, gVar2.f19409n));
            this.f19397i = fileK;
            if (fileK != null) {
                this.f19393e = dVar;
                this.f19394f = this.f19391b.c.a().f(fileK);
                this.f19395g = 0;
            }
        }
    }

    @Override // com.bumptech.glide.load.data.d
    public final void c(Exception exc) {
        this.c.c(this.f19393e, exc, this.f19396h.c, DataSource.DATA_DISK_CACHE);
    }

    @Override // com.bumptech.glide.load.engine.InterfaceC1038f
    public final void cancel() {
        R1.q qVar = this.f19396h;
        if (qVar != null) {
            qVar.c.cancel();
        }
    }

    @Override // com.bumptech.glide.load.data.d
    public final void f(Object obj) {
        this.c.a(this.f19393e, obj, this.f19396h.c, DataSource.DATA_DISK_CACHE, this.f19393e);
    }
}
