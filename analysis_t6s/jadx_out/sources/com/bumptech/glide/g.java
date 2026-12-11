package com.bumptech.glide;

import R1.r;
import R1.t;
import R1.u;
import R1.w;
import androidx.compose.animation.core.d0;
import b3.s;
import com.google.common.reflect.x;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final u f19281a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final D1.c f19282b;
    public final X1.b c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final d0 f19283d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final com.bumptech.glide.load.data.h f19284e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Y1.c f19285f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final p016b2.b f19286g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final X1.b f19287h = new X1.b(21);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final p016b2.c f19288i = new p016b2.c();
    public final x j;

    public g() {
        x xVar = new x(new androidx.core.util.e(20), new s(20), new p031c5.e());
        this.j = xVar;
        this.f19281a = new u(xVar);
        this.f19282b = new D1.c();
        this.c = new X1.b(22);
        this.f19283d = new d0(2);
        this.f19284e = new com.bumptech.glide.load.data.h();
        this.f19285f = new Y1.c(0);
        this.f19286g = new p016b2.b(0, false);
        List listAsList = Arrays.asList("Animation", "Bitmap", "BitmapDrawable");
        ArrayList arrayList = new ArrayList(listAsList.size());
        arrayList.add("legacy_prepend_all");
        Iterator it = listAsList.iterator();
        while (it.hasNext()) {
            arrayList.add((String) it.next());
        }
        arrayList.add("legacy_append");
        X1.b bVar = this.c;
        synchronized (bVar) {
            try {
                ArrayList<String> arrayList2 = new ArrayList((ArrayList) bVar.f5600b);
                ((ArrayList) bVar.f5600b).clear();
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    ((ArrayList) bVar.f5600b).add((String) it2.next());
                }
                for (String str : arrayList2) {
                    if (!arrayList.contains(str)) {
                        ((ArrayList) bVar.f5600b).add(str);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void a(Class cls, N1.a aVar) {
        D1.c cVar = this.f19282b;
        synchronized (cVar) {
            cVar.f796a.add(new p016b2.a(cls, aVar));
        }
    }

    public final void b(Class cls, N1.i iVar) {
        d0 d0Var = this.f19283d;
        synchronized (d0Var) {
            d0Var.f8230a.add(new p016b2.e(cls, iVar));
        }
    }

    public final void c(Class cls, Class cls2, R1.s sVar) {
        u uVar = this.f19281a;
        synchronized (uVar) {
            R1.x xVar = uVar.f4416a;
            synchronized (xVar) {
                try {
                    w wVar = new w(cls, cls2, sVar);
                    ArrayList arrayList = xVar.f4428a;
                    arrayList.add(arrayList.size(), wVar);
                } catch (Throwable th) {
                    throw th;
                }
            }
            uVar.f4417b.f20063a.clear();
        }
    }

    public final void d(String str, Class cls, Class cls2, N1.h hVar) {
        X1.b bVar = this.c;
        synchronized (bVar) {
            bVar.z(str).add(new p016b2.d(cls, cls2, hVar));
        }
    }

    public final ArrayList e() {
        ArrayList arrayList;
        p016b2.b bVar = this.f19286g;
        synchronized (bVar) {
            arrayList = bVar.f13791a;
        }
        if (arrayList.isEmpty()) {
            throw new Registry$MissingComponentException() { // from class: com.bumptech.glide.Registry$NoImageHeaderParserException
            };
        }
        return arrayList;
    }

    public final List f(Object obj) {
        List listUnmodifiableList;
        u uVar = this.f19281a;
        uVar.getClass();
        Class<?> cls = obj.getClass();
        synchronized (uVar) {
            t tVar = (t) uVar.f4417b.f20063a.get(cls);
            listUnmodifiableList = tVar == null ? null : tVar.f4415a;
            if (listUnmodifiableList == null) {
                listUnmodifiableList = Collections.unmodifiableList(uVar.f4416a.b(cls));
                if (((t) uVar.f4417b.f20063a.put(cls, new t(listUnmodifiableList))) != null) {
                    throw new IllegalStateException("Already cached loaders for model: " + cls);
                }
            }
        }
        if (listUnmodifiableList.isEmpty()) {
            throw new Registry$NoModelLoaderAvailableException(obj);
        }
        int size = listUnmodifiableList.size();
        List arrayList = Collections.EMPTY_LIST;
        boolean z10 = true;
        for (int i3 = 0; i3 < size; i3++) {
            r rVar = (r) listUnmodifiableList.get(i3);
            if (rVar.a(obj)) {
                if (z10) {
                    arrayList = new ArrayList(size - i3);
                    z10 = false;
                }
                arrayList.add(rVar);
            }
        }
        if (arrayList.isEmpty()) {
            throw new Registry$NoModelLoaderAvailableException(obj, (List<r>) listUnmodifiableList);
        }
        return arrayList;
    }

    public final com.bumptech.glide.load.data.g g(Object obj) {
        com.bumptech.glide.load.data.g gVarA;
        com.bumptech.glide.load.data.h hVar = this.f19284e;
        synchronized (hVar) {
            try {
                p071f2.f.b(obj);
                com.bumptech.glide.load.data.f fVar = (com.bumptech.glide.load.data.f) ((HashMap) hVar.f19322b).get(obj.getClass());
                if (fVar == null) {
                    for (com.bumptech.glide.load.data.f fVar2 : ((HashMap) hVar.f19322b).values()) {
                        if (fVar2.b().isAssignableFrom(obj.getClass())) {
                            fVar = fVar2;
                            break;
                        }
                    }
                }
                if (fVar == null) {
                    fVar = com.bumptech.glide.load.data.h.c;
                }
                gVarA = fVar.a(obj);
            } catch (Throwable th) {
                throw th;
            }
        }
        return gVarA;
    }

    public final void h(com.bumptech.glide.load.data.f fVar) {
        com.bumptech.glide.load.data.h hVar = this.f19284e;
        synchronized (hVar) {
            ((HashMap) hVar.f19322b).put(fVar.b(), fVar);
        }
    }

    public final void i(Class cls, Class cls2, Y1.a aVar) {
        Y1.c cVar = this.f19285f;
        synchronized (cVar) {
            cVar.f6055a.add(new Y1.b(cls, cls2, aVar));
        }
    }
}
