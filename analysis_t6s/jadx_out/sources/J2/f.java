package J2;

import android.content.res.Resources;
import com.facebook.drawee.controller.AbstractDraweeControllerBuilder$CacheLevel;
import com.facebook.imagepipeline.cache.j;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class f {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final d f2890g = new d();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final NullPointerException f2891h = new NullPointerException("No image request was specified!");

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final AtomicLong f2892i = new AtomicLong();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f2893a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public com.facebook.imagepipeline.request.b f2894b;
    public com.facebook.imagepipeline.request.b c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public h f2895d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f2896e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public N2.a f2897f;

    public final G2.b a() {
        G2.b bVar;
        com.facebook.imagepipeline.cache.a aVarK;
        com.facebook.imagepipeline.request.b bVar2;
        if (this.f2894b == null && (bVar2 = this.c) != null) {
            this.f2894b = bVar2;
            this.c = null;
        }
        p058e3.a.s();
        G2.d dVar = (G2.d) this;
        p058e3.a.s();
        try {
            N2.a aVar = dVar.f2897f;
            String strValueOf = String.valueOf(f2892i.getAndIncrement());
            if (aVar instanceof G2.b) {
                bVar = (G2.b) aVar;
            } else {
                He.d dVar2 = dVar.k;
                G2.b bVar3 = new G2.b((Resources) dVar2.f2552a, (I2.b) dVar2.f2553b, (com.facebook.imagepipeline.cache.g) dVar2.c, (p219r2.d) dVar2.f2554d, (j) dVar2.f2555e);
                if (((com.facebook.datasource.e) dVar2.f2556f) != null) {
                    bVar3.x = Boolean.FALSE.booleanValue();
                }
                bVar = bVar3;
            }
            p242t2.f fVarC = dVar.c(bVar, strValueOf);
            com.facebook.imagepipeline.request.b bVar4 = dVar.f2894b;
            com.facebook.imagepipeline.cache.g gVar = dVar.j.f5101h;
            if (gVar == null || bVar4 == null) {
                aVarK = null;
            } else {
                aVarK = bVar4.getPostprocessor() != null ? gVar.k(bVar4, dVar.f2893a) : gVar.h(bVar4, dVar.f2893a);
            }
            Object obj = dVar.f2893a;
            p058e3.a.s();
            bVar.f(obj, strValueOf);
            bVar.f2883o = false;
            bVar.w = fVarC;
            bVar.r(null);
            bVar.f2117v = aVarK;
            bVar.r(null);
            p058e3.a.s();
            synchronized (bVar) {
                bVar.f2118y = dVar.f2894b;
                bVar.f2119z = dVar.c;
            }
            p058e3.a.s();
            h hVar = this.f2895d;
            if (hVar != null) {
                bVar.a(hVar);
            }
            if (this.f2896e) {
                bVar.a(f2890g);
            }
            p058e3.a.s();
            return bVar;
        } catch (Throwable th) {
            p058e3.a.s();
            throw th;
        }
    }

    public final void b() {
        this.f2893a = null;
        this.f2894b = null;
        this.c = null;
        this.f2895d = null;
        this.f2896e = false;
        this.f2897f = null;
    }

    public final p242t2.f c(G2.b bVar, String str) {
        f fVar;
        G2.b bVar2;
        String str2;
        p242t2.f iVar;
        com.facebook.imagepipeline.request.b bVar3 = this.f2894b;
        if (bVar3 != null) {
            fVar = this;
            bVar2 = bVar;
            str2 = str;
            iVar = new e(fVar, bVar2, str2, bVar3, this.f2893a, AbstractDraweeControllerBuilder$CacheLevel.FULL_FETCH);
        } else {
            fVar = this;
            bVar2 = bVar;
            str2 = str;
            iVar = null;
        }
        if (iVar != null && fVar.c != null) {
            ArrayList arrayList = new ArrayList(2);
            arrayList.add(iVar);
            String str3 = str2;
            arrayList.add(new e(this, bVar2, str3, fVar.c, fVar.f2893a, AbstractDraweeControllerBuilder$CacheLevel.FULL_FETCH));
            iVar = new com.facebook.datasource.i(arrayList);
        }
        return iVar == null ? new com.facebook.datasource.e(0) : iVar;
    }
}
