package com.bumptech.glide.load.engine;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final androidx.core.util.d f19501a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f19502b;
    public final String c;

    public y(Class cls, Class cls2, Class cls3, List list, androidx.core.util.d dVar) {
        this.f19501a = dVar;
        if (list.isEmpty()) {
            throw new IllegalArgumentException("Must not be empty.");
        }
        this.f19502b = list;
        this.c = "Failed LoadPath{" + cls.getSimpleName() + "->" + cls2.getSimpleName() + "->" + cls3.getSimpleName() + "}";
    }

    public final A a(int i3, int i10, N1.g gVar, com.bumptech.glide.load.data.g gVar2, E e10) {
        androidx.core.util.d dVar = this.f19501a;
        Object objAcquire = dVar.acquire();
        p071f2.f.c(objAcquire, "Argument must not be null");
        List list = (List) objAcquire;
        try {
            List list2 = this.f19502b;
            int size = list2.size();
            A a2 = null;
            for (int i11 = 0; i11 < size; i11++) {
                try {
                    a2 = ((k) list2.get(i11)).a(i3, i10, gVar, gVar2, e10);
                } catch (GlideException e11) {
                    list.add(e11);
                }
                if (a2 != null) {
                    break;
                }
            }
            if (a2 == null) {
                throw new GlideException(this.c, new ArrayList(list));
            }
            dVar.release(list);
            return a2;
        } catch (Throwable th) {
            dVar.release(list);
            throw th;
        }
    }

    public final String toString() {
        return "LoadPath{decodePaths=" + Arrays.toString(this.f19502b.toArray()) + '}';
    }
}
