package com.bumptech.glide.load.engine;

import android.os.SystemClock;
import android.util.Log;
import com.bumptech.glide.load.DataSource;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class F implements InterfaceC1038f, InterfaceC1037e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g f19351a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final j f19352b;
    public volatile int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public volatile C1035c f19353d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public volatile Object f19354e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public volatile R1.q f19355f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public volatile C1036d f19356g;

    public F(g gVar, j jVar) {
        this.f19351a = gVar;
        this.f19352b = jVar;
    }

    @Override // com.bumptech.glide.load.engine.InterfaceC1037e
    public final void a(N1.d dVar, Object obj, com.bumptech.glide.load.data.e eVar, DataSource dataSource, N1.d dVar2) {
        this.f19352b.a(dVar, obj, eVar, this.f19355f.c.d(), dVar);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0020  */
    @Override // com.bumptech.glide.load.engine.InterfaceC1038f
    public final boolean b() {
        boolean z10;
        if (this.f19354e == null) {
            if (this.f19353d != null) {
            }
            this.f19353d = null;
            this.f19355f = null;
            z10 = false;
            while (!z10) {
                ArrayList arrayListB = this.f19351a.b();
                int i3 = this.c;
                this.c = i3 + 1;
                this.f19355f = (R1.q) arrayListB.get(i3);
                if (this.f19355f == null) {
                }
            }
            return z10;
        }
        Object obj = this.f19354e;
        this.f19354e = null;
        try {
            if (d(obj)) {
                if (this.f19353d != null || !this.f19353d.b()) {
                    this.f19353d = null;
                    this.f19355f = null;
                    z10 = false;
                    while (!z10 && this.c < this.f19351a.b().size()) {
                        ArrayList arrayListB2 = this.f19351a.b();
                        int i10 = this.c;
                        this.c = i10 + 1;
                        this.f19355f = (R1.q) arrayListB2.get(i10);
                        if (this.f19355f == null && (this.f19351a.f19411p.a(this.f19355f.c.d()) || this.f19351a.c(this.f19355f.c.b()) != null)) {
                            this.f19355f.c.e(this.f19351a.f19410o, new E(this, this.f19355f));
                            z10 = true;
                        }
                    }
                    return z10;
                }
            }
        } catch (IOException e10) {
            if (Log.isLoggable("SourceGenerator", 3)) {
                Log.d("SourceGenerator", "Failed to properly rewind or write data to cache", e10);
            }
        }
        return true;
    }

    @Override // com.bumptech.glide.load.engine.InterfaceC1037e
    public final void c(N1.d dVar, Exception exc, com.bumptech.glide.load.data.e eVar, DataSource dataSource) {
        this.f19352b.c(dVar, exc, eVar, this.f19355f.c.d());
    }

    @Override // com.bumptech.glide.load.engine.InterfaceC1038f
    public final void cancel() {
        R1.q qVar = this.f19355f;
        if (qVar != null) {
            qVar.c.cancel();
        }
    }

    public final boolean d(Object obj) throws Throwable {
        Throwable th;
        int i3 = p071f2.h.f30298b;
        long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
        boolean z10 = false;
        try {
            com.bumptech.glide.load.data.g gVarG = this.f19351a.c.a().g(obj);
            Object objC = gVarG.c();
            N1.a aVarD = this.f19351a.d(objC);
            com.ugreen.unisdk.h6magic.jl.operate.c cVar = new com.ugreen.unisdk.h6magic.jl.operate.c(17, aVarD, objC, this.f19351a.f19406i);
            N1.d dVar = this.f19355f.f4413a;
            g gVar = this.f19351a;
            C1036d c1036d = new C1036d(dVar, gVar.f19409n);
            P1.a aVarA = gVar.f19405h.a();
            aVarA.o(c1036d, cVar);
            if (Log.isLoggable("SourceGenerator", 2)) {
                Log.v("SourceGenerator", "Finished encoding source to cache, key: " + c1036d + ", data: " + obj + ", encoder: " + aVarD + ", duration: " + p071f2.h.a(jElapsedRealtimeNanos));
            }
            if (aVarA.k(c1036d) != null) {
                this.f19356g = c1036d;
                this.f19353d = new C1035c(Collections.singletonList(this.f19355f.f4413a), this.f19351a, this);
                this.f19355f.c.a();
                return true;
            }
            if (Log.isLoggable("SourceGenerator", 3)) {
                Log.d("SourceGenerator", "Attempt to write: " + this.f19356g + ", data: " + obj + " to the disk cache failed, maybe the disk cache is disabled? Trying to decode the data directly...");
            }
            try {
                this.f19352b.a(this.f19355f.f4413a, gVarG.c(), this.f19355f.c, this.f19355f.c.d(), this.f19355f.f4413a);
                return false;
            } catch (Throwable th2) {
                th = th2;
                z10 = true;
                if (z10) {
                    throw th;
                }
                this.f19355f.c.a();
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }
}
