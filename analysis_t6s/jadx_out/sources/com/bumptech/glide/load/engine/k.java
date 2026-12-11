package com.bumptech.glide.load.engine;

import android.util.Log;
import androidx.compose.foundation.text.o;
import com.bumptech.glide.Registry$MissingComponentException;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.EncodeStrategy;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Class f19444a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List f19445b;
    public final Y1.a c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final androidx.core.util.d f19446d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f19447e;

    public k(Class cls, Class cls2, Class cls3, List list, Y1.a aVar, androidx.core.util.d dVar) {
        this.f19444a = cls;
        this.f19445b = list;
        this.c = aVar;
        this.f19446d = dVar;
        this.f19447e = "Failed DecodePath{" + cls.getSimpleName() + "->" + cls2.getSimpleName() + "->" + cls3.getSimpleName() + "}";
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:37:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:43:0x00d0  */
    public final A a(int i3, int i10, N1.g gVar, com.bumptech.glide.load.data.g gVar2, E e10) {
        A a2;
        N1.j jVar;
        EncodeStrategy encodeStrategyM;
        boolean z10;
        boolean z11;
        boolean z12;
        Object c1036d;
        androidx.core.util.d dVar = this.f19446d;
        Object objAcquire = dVar.acquire();
        p071f2.f.c(objAcquire, "Argument must not be null");
        List list = (List) objAcquire;
        try {
            A aB = b(gVar2, i3, i10, gVar, list);
            dVar.release(list);
            j jVar2 = (j) e10.f19350b;
            DataSource dataSource = (DataSource) e10.f19349a;
            g gVar3 = jVar2.f19423a;
            Class<?> cls = aB.get().getClass();
            N1.i iVarB = null;
            if (dataSource != DataSource.RESOURCE_DISK_CACHE) {
                N1.j jVarE = gVar3.e(cls);
                jVar = jVarE;
                a2 = jVarE.a(jVar2.f19429h, aB, jVar2.f19431l, jVar2.f19432m);
            } else {
                a2 = aB;
                jVar = null;
            }
            if (!aB.equals(a2)) {
                aB.recycle();
            }
            if (gVar3.c.a().f19283d.b(a2.c()) != null) {
                iVarB = gVar3.c.a().f19283d.b(a2.c());
                if (iVarB == null) {
                    final Class clsC = a2.c();
                    throw new Registry$MissingComponentException(clsC) { // from class: com.bumptech.glide.Registry$NoResultEncoderAvailableException
                        {
                            super(o.n("Failed to find result encoder for resource class: ", ", you may need to consider registering a new Encoder for the requested type or DiskCacheStrategy.DATA/DiskCacheStrategy.NONE if caching your transformed resource is unnecessary.", clsC));
                        }
                    };
                }
                encodeStrategyM = iVarB.m(jVar2.f19434o);
            } else {
                encodeStrategyM = EncodeStrategy.NONE;
            }
            N1.i iVar = iVarB;
            N1.d dVar2 = jVar2.w;
            ArrayList arrayListB = gVar3.b();
            int size = arrayListB.size();
            int i11 = 0;
            while (true) {
                if (i11 >= size) {
                    z10 = false;
                    break;
                }
                if (((R1.q) arrayListB.get(i11)).f4413a.equals(dVar2)) {
                    z10 = true;
                    break;
                }
                i11++;
            }
            switch (jVar2.f19433n.f19451a) {
                case 0:
                case 1:
                    z11 = false;
                    break;
                case 2:
                    if (dataSource == DataSource.RESOURCE_DISK_CACHE || dataSource == DataSource.MEMORY_CACHE) {
                        z11 = false;
                    } else {
                        z11 = true;
                    }
                    break;
                default:
                    if (((!z10 && dataSource == DataSource.DATA_DISK_CACHE) || dataSource == DataSource.LOCAL) && encodeStrategyM == EncodeStrategy.TRANSFORMED) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    break;
            }
            if (z11) {
                if (iVar == null) {
                    final Class<?> cls2 = a2.get().getClass();
                    throw new Registry$MissingComponentException(cls2) { // from class: com.bumptech.glide.Registry$NoResultEncoderAvailableException
                        {
                            super(o.n("Failed to find result encoder for resource class: ", ", you may need to consider registering a new Encoder for the requested type or DiskCacheStrategy.DATA/DiskCacheStrategy.NONE if caching your transformed resource is unnecessary.", cls2));
                        }
                    };
                }
                int i12 = h.c[encodeStrategyM.ordinal()];
                if (i12 == 1) {
                    z12 = true;
                    c1036d = new C1036d(jVar2.w, jVar2.f19430i);
                } else {
                    if (i12 != 2) {
                        throw new IllegalArgumentException("Unknown strategy: " + encodeStrategyM);
                    }
                    z12 = true;
                    c1036d = new C(gVar3.c.f19273a, jVar2.w, jVar2.f19430i, jVar2.f19431l, jVar2.f19432m, jVar, cls, jVar2.f19434o);
                }
                z zVar = (z) z.f19503e.acquire();
                zVar.f19506d = 0;
                zVar.c = z12;
                zVar.f19505b = a2;
                com.google.common.reflect.x xVar = jVar2.f19427f;
                xVar.f22065b = c1036d;
                xVar.c = iVar;
                xVar.f22066d = zVar;
                a2 = zVar;
            }
            return this.c.i(a2, gVar);
        } catch (Throwable th) {
            dVar.release(list);
            throw th;
        }
    }

    public final A b(com.bumptech.glide.load.data.g gVar, int i3, int i10, N1.g gVar2, List list) throws GlideException {
        List list2 = this.f19445b;
        int size = list2.size();
        A a2 = null;
        for (int i11 = 0; i11 < size; i11++) {
            N1.h hVar = (N1.h) list2.get(i11);
            try {
                if (hVar.b(gVar.c(), gVar2)) {
                    a2 = hVar.a(gVar.c(), i3, i10, gVar2);
                }
            } catch (IOException | OutOfMemoryError | RuntimeException e10) {
                if (Log.isLoggable("DecodePath", 2)) {
                    Log.v("DecodePath", "Failed to decode data for " + hVar, e10);
                }
                list.add(e10);
            }
            if (a2 != null) {
                break;
            }
        }
        if (a2 != null) {
            return a2;
        }
        throw new GlideException(this.f19447e, new ArrayList(list));
    }

    public final String toString() {
        return "DecodePath{ dataClass=" + this.f19444a + ", decoders=" + this.f19445b + ", transcoder=" + this.c + '}';
    }
}
