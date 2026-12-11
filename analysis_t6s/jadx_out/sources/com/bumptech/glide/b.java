package com.bumptech.glide;

import Z1.p;
import android.R;
import android.app.Activity;
import android.app.Fragment;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import androidx.fragment.app.H;
import androidx.fragment.app.M;
import com.bumptech.glide.load.engine.n;
import com.facebook.imagepipeline.cache.m;
import com.google.android.exoplayer2.AbstractC1141j;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class b implements ComponentCallbacks2 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static volatile b f19252h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static volatile boolean f19253i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final com.bumptech.glide.load.engine.bitmap_recycle.a f19254a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final P1.e f19255b;
    public final f c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final com.bumptech.glide.load.engine.bitmap_recycle.f f19256d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Z1.l f19257e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final m f19258f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ArrayList f19259g = new ArrayList();

    public b(Context context, n nVar, P1.e eVar, com.bumptech.glide.load.engine.bitmap_recycle.a aVar, com.bumptech.glide.load.engine.bitmap_recycle.f fVar, Z1.l lVar, m mVar, com.facebook.imagepipeline.cache.g gVar, androidx.collection.f fVar2, List list, ArrayList arrayList, kotlin.reflect.full.a aVar2, G1.d dVar) {
        MemoryCategory memoryCategory = MemoryCategory.LOW;
        this.f19254a = aVar;
        this.f19256d = fVar;
        this.f19255b = eVar;
        this.f19257e = lVar;
        this.f19258f = mVar;
        this.c = new f(context, fVar, new p(this, arrayList, aVar2), new p192p2.d(12), gVar, fVar2, list, nVar, dVar);
    }

    public static b a(Context context) {
        GeneratedAppGlideModule generatedAppGlideModule;
        if (f19252h == null) {
            try {
                generatedAppGlideModule = (GeneratedAppGlideModule) Class.forName("com.bumptech.glide.GeneratedAppGlideModuleImpl").getDeclaredConstructor(Context.class).newInstance(context.getApplicationContext().getApplicationContext());
            } catch (ClassNotFoundException unused) {
                if (Log.isLoggable("Glide", 5)) {
                    Log.w("Glide", "Failed to find GeneratedAppGlideModule. You should include an annotationProcessor compile dependency on com.github.bumptech.glide:compiler in your application and a @GlideModule annotated AppGlideModule implementation or LibraryGlideModules will be silently ignored");
                }
                generatedAppGlideModule = null;
            } catch (IllegalAccessException e10) {
                throw new IllegalStateException("GeneratedAppGlideModuleImpl is implemented incorrectly. If you've manually implemented this class, remove your implementation. The Annotation processor will generate a correct implementation.", e10);
            } catch (InstantiationException e11) {
                throw new IllegalStateException("GeneratedAppGlideModuleImpl is implemented incorrectly. If you've manually implemented this class, remove your implementation. The Annotation processor will generate a correct implementation.", e11);
            } catch (NoSuchMethodException e12) {
                throw new IllegalStateException("GeneratedAppGlideModuleImpl is implemented incorrectly. If you've manually implemented this class, remove your implementation. The Annotation processor will generate a correct implementation.", e12);
            } catch (InvocationTargetException e13) {
                throw new IllegalStateException("GeneratedAppGlideModuleImpl is implemented incorrectly. If you've manually implemented this class, remove your implementation. The Annotation processor will generate a correct implementation.", e13);
            }
            synchronized (b.class) {
                if (f19252h == null) {
                    if (f19253i) {
                        throw new IllegalStateException("Glide has been called recursively, this is probably an internal library error!");
                    }
                    f19253i = true;
                    try {
                        c(context, generatedAppGlideModule);
                        f19253i = false;
                    } catch (Throwable th) {
                        f19253i = false;
                        throw th;
                    }
                }
            }
        }
        return f19252h;
    }

    public static Z1.l b(Context context) {
        p071f2.f.c(context, "You cannot start a load on a not yet attached View or a Fragment where getActivity() returns null (which usually occurs when getActivity() is called before the Fragment is attached or after the Fragment is destroyed).");
        return a(context).f19257e;
    }

    public static void c(Context context, GeneratedAppGlideModule generatedAppGlideModule) {
        androidx.collection.f fVar = new androidx.collection.f(0);
        G1.b bVar = new G1.b(22);
        com.facebook.imagepipeline.cache.g gVar = new com.facebook.imagepipeline.cache.g(13);
        Context applicationContext = context.getApplicationContext();
        List list = Collections.EMPTY_LIST;
        if (Log.isLoggable("ManifestParser", 3)) {
            Log.d("ManifestParser", "Loading Glide modules");
        }
        ArrayList arrayList = new ArrayList();
        try {
            ApplicationInfo applicationInfo = applicationContext.getPackageManager().getApplicationInfo(applicationContext.getPackageName(), 128);
            if (applicationInfo != null && applicationInfo.metaData != null) {
                if (Log.isLoggable("ManifestParser", 2)) {
                    Log.v("ManifestParser", "Got app info metadata: " + applicationInfo.metaData);
                }
                for (String str : applicationInfo.metaData.keySet()) {
                    if ("GlideModule".equals(applicationInfo.metaData.get(str))) {
                        p195p6.a.x(str);
                        throw null;
                    }
                }
                if (Log.isLoggable("ManifestParser", 3)) {
                    Log.d("ManifestParser", "Finished loading Glide modules");
                }
            } else if (Log.isLoggable("ManifestParser", 3)) {
                Log.d("ManifestParser", "Got null app info metadata");
            }
            if (generatedAppGlideModule != null && !new HashSet().isEmpty()) {
                new HashSet();
                Iterator it = arrayList.iterator();
                if (it.hasNext()) {
                    throw AbstractC1141j.j(it);
                }
            }
            if (Log.isLoggable("Glide", 3)) {
                Iterator it2 = arrayList.iterator();
                if (it2.hasNext()) {
                    throw AbstractC1141j.j(it2);
                }
            }
            Iterator it3 = arrayList.iterator();
            if (it3.hasNext()) {
                throw AbstractC1141j.j(it3);
            }
            Q1.b bVar2 = new Q1.b();
            if (Q1.e.c == 0) {
                Q1.e.c = Math.min(4, Runtime.getRuntime().availableProcessors());
            }
            int i3 = Q1.e.c;
            if (TextUtils.isEmpty("source")) {
                throw new IllegalArgumentException("Name must be non-null and non-empty, but given: source");
            }
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            Q1.e eVar = new Q1.e(new ThreadPoolExecutor(i3, i3, 0L, timeUnit, new PriorityBlockingQueue(), new Q1.c(bVar2, "source", false)));
            Q1.b bVar3 = new Q1.b();
            if (TextUtils.isEmpty("disk-cache")) {
                throw new IllegalArgumentException("Name must be non-null and non-empty, but given: disk-cache");
            }
            Q1.e eVar2 = new Q1.e(new ThreadPoolExecutor(1, 1, 0L, timeUnit, new PriorityBlockingQueue(), new Q1.c(bVar3, "disk-cache", true)));
            if (Q1.e.c == 0) {
                Q1.e.c = Math.min(4, Runtime.getRuntime().availableProcessors());
            }
            int i10 = Q1.e.c >= 4 ? 2 : 1;
            Q1.b bVar4 = new Q1.b();
            if (TextUtils.isEmpty("animation")) {
                throw new IllegalArgumentException("Name must be non-null and non-empty, but given: animation");
            }
            Q1.e eVar3 = new Q1.e(new ThreadPoolExecutor(i10, i10, 0L, timeUnit, new PriorityBlockingQueue(), new Q1.c(bVar4, "animation", true)));
            D4.g gVar2 = new D4.g(new P1.f(applicationContext));
            m mVar = new m(7);
            int i11 = gVar2.f842a;
            com.bumptech.glide.load.engine.bitmap_recycle.a gVar3 = i11 > 0 ? new com.bumptech.glide.load.engine.bitmap_recycle.g(i11) : new p206q2.a(13);
            com.bumptech.glide.load.engine.bitmap_recycle.f fVar2 = new com.bumptech.glide.load.engine.bitmap_recycle.f(gVar2.c);
            P1.e eVar4 = new P1.e(gVar2.f843b);
            n nVar = new n(eVar4, new org.bouncycastle.jcajce.util.a(applicationContext), eVar2, eVar, new Q1.e(new ThreadPoolExecutor(0, Integer.MAX_VALUE, Q1.e.f4157b, timeUnit, new SynchronousQueue(), new Q1.c(new Q1.b(), "source-unlimited", false))), eVar3);
            List list2 = Collections.EMPTY_LIST;
            G1.d dVar = new G1.d(bVar);
            b bVar5 = new b(applicationContext, nVar, eVar4, gVar3, fVar2, new Z1.l(dVar), mVar, gVar, fVar, list2, arrayList, generatedAppGlideModule, dVar);
            applicationContext.registerComponentCallbacks(bVar5);
            f19252h = bVar5;
        } catch (PackageManager.NameNotFoundException e10) {
            throw new RuntimeException("Unable to find metadata to parse GlideModules", e10);
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static l d(ImageView imageView) {
        Z1.l lVarB = b(imageView.getContext());
        lVarB.getClass();
        if (p071f2.n.i()) {
            return lVarB.f(imageView.getContext().getApplicationContext());
        }
        p071f2.f.c(imageView.getContext(), "Unable to obtain a request manager for a view without a Context");
        Activity activityA = Z1.l.a(imageView.getContext());
        if (activityA == null) {
            return lVarB.f(imageView.getContext().getApplicationContext());
        }
        Fragment fragment = null;
        H h10 = null;
        if (activityA instanceof M) {
            M m2 = (M) activityA;
            androidx.collection.f fVar = lVarB.f6463f;
            fVar.clear();
            Z1.l.c(m2.getSupportFragmentManager().c.f(), fVar);
            View viewFindViewById = m2.findViewById(R.id.content);
            for (View view = imageView; !view.equals(viewFindViewById) && (h10 = (H) fVar.get(view)) == null && (view.getParent() instanceof View); view = (View) view.getParent()) {
            }
            fVar.clear();
            return h10 != null ? lVarB.g(h10) : lVarB.h(m2);
        }
        androidx.collection.f fVar2 = lVarB.f6464g;
        fVar2.clear();
        lVarB.b(activityA.getFragmentManager(), fVar2);
        View viewFindViewById2 = activityA.findViewById(R.id.content);
        for (View view2 = imageView; !view2.equals(viewFindViewById2) && (fragment = (Fragment) fVar2.get(view2)) == null && (view2.getParent() instanceof View); view2 = (View) view2.getParent()) {
        }
        fVar2.clear();
        if (fragment == null) {
            return lVarB.e(activityA);
        }
        if (fragment.getActivity() == null) {
            throw new IllegalArgumentException("You cannot start a load on a fragment before it is attached");
        }
        if (p071f2.n.i()) {
            return lVarB.f(fragment.getActivity().getApplicationContext());
        }
        if (fragment.getActivity() != null) {
            Z1.e eVar = lVarB.f6466i;
            fragment.getActivity();
            eVar.getClass();
        }
        return lVarB.d(fragment.getActivity(), fragment.getChildFragmentManager(), fragment, fragment.isVisible());
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
        p071f2.n.a();
        this.f19255b.e(0L);
        this.f19254a.b();
        com.bumptech.glide.load.engine.bitmap_recycle.f fVar = this.f19256d;
        synchronized (fVar) {
            fVar.b(0);
        }
    }

    @Override // android.content.ComponentCallbacks2
    public final void onTrimMemory(int i3) {
        long j;
        p071f2.n.a();
        synchronized (this.f19259g) {
            try {
                Iterator it = this.f19259g.iterator();
                while (it.hasNext()) {
                    ((l) it.next()).getClass();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        P1.e eVar = this.f19255b;
        eVar.getClass();
        if (i3 >= 40) {
            eVar.e(0L);
        } else if (i3 >= 20 || i3 == 15) {
            synchronized (eVar) {
                j = eVar.f30302b;
            }
            eVar.e(j / 2);
        }
        this.f19254a.a(i3);
        com.bumptech.glide.load.engine.bitmap_recycle.f fVar = this.f19256d;
        synchronized (fVar) {
            try {
                if (i3 >= 40) {
                    synchronized (fVar) {
                        fVar.b(0);
                    }
                } else if (i3 >= 20 || i3 == 15) {
                    fVar.b(fVar.f19367b / 2);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
    }
}
