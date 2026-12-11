package U2;

import B4.C0165e;
import android.os.Build;
import androidx.compose.ui.node.U;
import b3.s;
import com.bumptech.glide.load.resource.bitmap.y;
import com.facebook.imagepipeline.producers.Q;
import java.lang.reflect.Constructor;
import java.util.concurrent.ExecutorService;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class j {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static j f5130o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static g f5131p;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object f5132a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f5133b;
    public Object c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f5134d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f5135e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f5136f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Object f5137g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Object f5138h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Object f5139i;
    public Object j;
    public Object k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Object f5140l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Object f5141m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Object f5142n;

    /* JADX WARN: Type inference failed for: r4v3, types: [java.lang.Object, kotlin.Lazy] */
    public j(i iVar) {
        p058e3.a.s();
        this.f5133b = iVar;
        E4.c cVar = iVar.f5128u;
        cVar.getClass();
        this.f5132a = new Q((ExecutorService) iVar.f5117h.f5077e);
        this.c = new Ac.e(iVar.w);
        p058e3.a.s();
        this.f5134d = iVar.f5115f;
        if (cVar.f1245a) {
            ((Q2.d) Q2.d.f4189d.getValue()).c = true;
        }
    }

    public static synchronized void h(i iVar) {
        try {
            if (f5130o != null) {
                p252u2.a.q(j.class, "ImagePipelineFactory has already been initialized! `ImagePipelineFactory.initialize(...)` should only be called once to avoid unexpected behavior.");
            }
            f5130o = new j(iVar);
        } catch (Throwable th) {
            throw th;
        }
    }

    public void a() {
        S2.b bVarF = f();
        i iVar = (i) this.f5133b;
        a aVar = iVar.f5117h;
        com.facebook.imagepipeline.cache.i iVarB = b();
        iVar.f5128u.getClass();
        iVar.f5128u.getClass();
        iVar.f5128u.getClass();
        iVar.f5128u.getClass();
        iVar.getClass();
        try {
            Class<?> cls = Class.forName("com.facebook.fresco.animation.factory.AnimatedFactoryV2Impl");
            Class cls2 = Boolean.TYPE;
            Class cls3 = Integer.TYPE;
            Constructor<?> constructor = cls.getConstructor(S2.b.class, a.class, com.facebook.imagepipeline.cache.i.class, cls2, cls2, cls3, cls3, p219r2.c.class);
            Boolean bool = Boolean.FALSE;
            kotlin.jvm.internal.h.e(constructor.newInstance(bVarF, aVar, iVarB, bool, bool, 30, 1000, null), "null cannot be cast to non-null type com.facebook.imagepipeline.animated.factory.AnimatedFactory");
            throw new ClassCastException();
        } catch (Throwable unused) {
        }
    }

    public com.facebook.imagepipeline.cache.i b() {
        i iVar = (i) this.f5133b;
        if (((com.facebook.imagepipeline.cache.i) this.f5135e) == null) {
            p031c5.e eVar = iVar.x;
            com.facebook.imagepipeline.cache.f fVar = iVar.f5111a;
            w2.c cVar = iVar.f5119l;
            p206q2.a aVar = iVar.f5112b;
            iVar.f5128u.getClass();
            iVar.f5128u.getClass();
            iVar.getClass();
            eVar.getClass();
            com.facebook.imagepipeline.cache.i iVar2 = new com.facebook.imagepipeline.cache.i(new s(15), fVar);
            cVar.getClass();
            this.f5135e = iVar2;
        }
        return (com.facebook.imagepipeline.cache.i) this.f5135e;
    }

    public y c() {
        if (((y) this.f5137g) == null) {
            com.facebook.imagepipeline.cache.i iVarB = b();
            com.facebook.imagepipeline.cache.m mVar = ((i) this.f5133b).f5118i;
            mVar.getClass();
            this.f5137g = new y(3, iVarB, new C0165e(mVar, 25));
        }
        return (y) this.f5137g;
    }

    public y d() {
        i iVar = (i) this.f5133b;
        if (((y) this.f5138h) == null) {
            iVar.getClass();
            if (((com.facebook.imagepipeline.cache.i) this.f5136f) == null) {
                com.facebook.imagepipeline.cache.h hVar = iVar.f5116g;
                w2.c cVar = iVar.f5119l;
                com.facebook.imagepipeline.cache.i iVar2 = new com.facebook.imagepipeline.cache.i(new com.facebook.imagepipeline.cache.g(15), hVar);
                cVar.getClass();
                this.f5136f = iVar2;
            }
            com.facebook.imagepipeline.cache.i iVar3 = (com.facebook.imagepipeline.cache.i) this.f5136f;
            com.facebook.imagepipeline.cache.m mVar = iVar.f5118i;
            mVar.getClass();
            this.f5138h = new y(3, iVar3, new org.bouncycastle.jcajce.util.a(mVar, 24));
        }
        return (y) this.f5138h;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r1v4 U2.g, still in use, count: 2, list:
          (r1v4 U2.g) from 0x0155: MOVE (r23v0 U2.g) = (r1v4 U2.g) (LINE:342)
          (r1v4 U2.g) from 0x015a: PHI (r23v1 U2.g) = (r23v0 U2.g), (r1v4 U2.g) binds: [B:24:0x0155, B:23:0x0141] A[DONT_GENERATE, DONT_INLINE]
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
        	at jadx.core.utils.InsnRemover.unbindInsn(InsnRemover.java:93)
        	at jadx.core.utils.InsnRemover.addAndUnbind(InsnRemover.java:59)
        	at jadx.core.dex.visitors.ModVisitor.removeStep(ModVisitor.java:463)
        	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:97)
        */
    public U2.g e() {
        /*
            Method dump skipped, instruction units count: 395
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: U2.j.e():U2.g");
    }

    public S2.b f() {
        if (((S2.a) this.f5141m) == null) {
            U poolFactory = ((i) this.f5133b).f5121n;
            p029c3.d platformDecoder = g();
            Ac.e closeableReferenceFactory = (Ac.e) this.c;
            kotlin.jvm.internal.h.g(poolFactory, "poolFactory");
            kotlin.jvm.internal.h.g(platformDecoder, "platformDecoder");
            kotlin.jvm.internal.h.g(closeableReferenceFactory, "closeableReferenceFactory");
            b3.e eVarE = poolFactory.e();
            kotlin.jvm.internal.h.f(eVarE, "getBitmapPool(...)");
            this.f5141m = new S2.a(eVarE, closeableReferenceFactory);
        }
        return (S2.a) this.f5141m;
    }

    public p029c3.d g() {
        Object aVar;
        i iVar = (i) this.f5133b;
        if (((p029c3.b) this.f5142n) == null) {
            U poolFactory = iVar.f5121n;
            iVar.f5128u.getClass();
            iVar.f5128u.getClass();
            p206q2.a platformDecoderOptions = (p206q2.a) iVar.f5128u.f1247d;
            kotlin.jvm.internal.h.g(poolFactory, "poolFactory");
            kotlin.jvm.internal.h.g(platformDecoderOptions, "platformDecoderOptions");
            if (Build.VERSION.SDK_INT >= 26) {
                b3.e eVarE = poolFactory.e();
                kotlin.jvm.internal.h.f(eVarE, "getBitmapPool(...)");
                aVar = new p029c3.c(eVarE, G2.a.j(poolFactory), platformDecoderOptions);
            } else {
                b3.e eVarE2 = poolFactory.e();
                kotlin.jvm.internal.h.f(eVarE2, "getBitmapPool(...)");
                aVar = new p029c3.a(eVarE2, G2.a.j(poolFactory), platformDecoderOptions);
            }
            this.f5142n = aVar;
        }
        return (p029c3.b) this.f5142n;
    }
}
