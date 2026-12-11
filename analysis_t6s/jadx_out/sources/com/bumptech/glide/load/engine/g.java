package com.bumptech.glide.load.engine;

import androidx.compose.foundation.text.o;
import com.bumptech.glide.Priority;
import com.bumptech.glide.Registry$MissingComponentException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ArrayList f19399a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayList f19400b = new ArrayList();
    public com.bumptech.glide.f c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f19401d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f19402e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f19403f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Class f19404g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public m f19405h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public N1.g f19406i;
    public Map j;
    public Class k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f19407l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f19408m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public N1.d f19409n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Priority f19410o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public l f19411p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f19412q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f19413r;

    public final ArrayList a() {
        boolean z10 = this.f19408m;
        ArrayList arrayList = this.f19400b;
        if (!z10) {
            this.f19408m = true;
            arrayList.clear();
            ArrayList arrayListB = b();
            int size = arrayListB.size();
            for (int i3 = 0; i3 < size; i3++) {
                R1.q qVar = (R1.q) arrayListB.get(i3);
                N1.d dVar = qVar.f4413a;
                List list = qVar.f4414b;
                if (!arrayList.contains(dVar)) {
                    arrayList.add(qVar.f4413a);
                }
                for (int i10 = 0; i10 < list.size(); i10++) {
                    if (!arrayList.contains(list.get(i10))) {
                        arrayList.add(list.get(i10));
                    }
                }
            }
        }
        return arrayList;
    }

    public final ArrayList b() {
        boolean z10 = this.f19407l;
        ArrayList arrayList = this.f19399a;
        if (!z10) {
            this.f19407l = true;
            arrayList.clear();
            List listF = this.c.a().f(this.f19401d);
            int size = listF.size();
            for (int i3 = 0; i3 < size; i3++) {
                R1.q qVarB = ((R1.r) listF.get(i3)).b(this.f19401d, this.f19402e, this.f19403f, this.f19406i);
                if (qVarB != null) {
                    arrayList.add(qVarB);
                }
            }
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final y c(Class cls) {
        y yVar;
        Class cls2;
        Class cls3;
        Class cls4;
        y yVar2;
        ArrayList arrayList;
        Y1.a aVar;
        Class cls5 = cls;
        com.bumptech.glide.g gVarA = this.c.a();
        Class cls6 = this.f19404g;
        Class cls7 = this.k;
        p016b2.c cVar = gVarA.f19288i;
        p071f2.l lVar = (p071f2.l) cVar.f13793b.getAndSet(null);
        if (lVar == null) {
            lVar = new p071f2.l();
        }
        lVar.f30305a = cls5;
        lVar.f30306b = cls6;
        lVar.c = cls7;
        synchronized (cVar.f13792a) {
            yVar = (y) cVar.f13792a.get(lVar);
        }
        cVar.f13793b.set(lVar);
        gVarA.f19288i.getClass();
        if (p016b2.c.c.equals(yVar)) {
            return null;
        }
        if (yVar != null) {
            return yVar;
        }
        ArrayList arrayList2 = new ArrayList();
        for (Class<?> cls8 : gVarA.c.B(cls5, cls6)) {
            for (Class cls9 : gVarA.f19285f.b(cls8, cls7)) {
                X1.b bVar = gVarA.c;
                synchronized (bVar) {
                    arrayList = new ArrayList();
                    Iterator it = ((ArrayList) bVar.f5600b).iterator();
                    while (it.hasNext()) {
                        List<p016b2.d> list = (List) ((HashMap) bVar.c).get((String) it.next());
                        if (list != null) {
                            for (p016b2.d dVar : list) {
                                if (dVar.f13794a.isAssignableFrom(cls5) && cls8.isAssignableFrom(dVar.f13795b)) {
                                    arrayList.add(dVar.c);
                                }
                            }
                        }
                    }
                }
                Y1.c cVar2 = gVarA.f19285f;
                synchronized (cVar2) {
                    if (cls9.isAssignableFrom(cls8)) {
                        aVar = Y1.d.f6056b;
                    } else {
                        Iterator it2 = cVar2.f6055a.iterator();
                        while (true) {
                            if (!it2.hasNext()) {
                                throw new IllegalArgumentException("No transcoder registered to transcode from " + cls8 + " to " + cls9);
                            }
                            Y1.b bVar2 = (Y1.b) it2.next();
                            if (bVar2.f6053a.isAssignableFrom(cls8) && cls9.isAssignableFrom(bVar2.f6054b)) {
                                aVar = bVar2.c;
                                break;
                            }
                            cls5 = cls;
                        }
                    }
                }
                arrayList2.add(new k(cls5, cls8, cls9, arrayList, aVar, gVarA.j));
                cls5 = cls;
            }
            cls5 = cls;
        }
        if (arrayList2.isEmpty()) {
            cls2 = cls;
            cls3 = cls6;
            cls4 = cls7;
            yVar2 = null;
        } else {
            cls2 = cls;
            cls3 = cls6;
            cls4 = cls7;
            yVar2 = new y(cls2, cls3, cls4, arrayList2, gVarA.j);
        }
        p016b2.c cVar3 = gVarA.f19288i;
        synchronized (cVar3.f13792a) {
            cVar3.f13792a.put(new p071f2.l(cls2, cls3, cls4), yVar2 != null ? yVar2 : p016b2.c.c);
        }
        return yVar2;
    }

    public final N1.a d(Object obj) {
        N1.a aVar;
        D1.c cVar = this.c.a().f19282b;
        Class<?> cls = obj.getClass();
        synchronized (cVar) {
            Iterator it = cVar.f796a.iterator();
            while (true) {
                if (!it.hasNext()) {
                    aVar = null;
                    break;
                }
                p016b2.a aVar2 = (p016b2.a) it.next();
                if (aVar2.f13789a.isAssignableFrom(cls)) {
                    aVar = aVar2.f13790b;
                    break;
                }
            }
        }
        if (aVar != null) {
            return aVar;
        }
        final Class<?> cls2 = obj.getClass();
        throw new Registry$MissingComponentException(cls2) { // from class: com.bumptech.glide.Registry$NoSourceEncoderAvailableException
            {
                super(o.k(cls2, "Failed to find source encoder for data class: "));
            }
        };
    }

    public final N1.j e(Class cls) {
        N1.j jVar = (N1.j) this.j.get(cls);
        if (jVar == null) {
            for (Map.Entry entry : this.j.entrySet()) {
                if (((Class) entry.getKey()).isAssignableFrom(cls)) {
                    jVar = (N1.j) entry.getValue();
                    break;
                }
            }
        }
        if (jVar != null) {
            return jVar;
        }
        if (this.j.isEmpty() && this.f19412q) {
            throw new IllegalArgumentException(androidx.compose.foundation.text.o.n("Missing transformation for ", ". If you wish to ignore unknown resource types, use the optional transformation methods.", cls));
        }
        return T1.c.f4809b;
    }
}
