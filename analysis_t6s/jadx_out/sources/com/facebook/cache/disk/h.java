package com.facebook.cache.disk;

import android.os.StatFs;
import android.os.SystemClock;
import com.facebook.cache.common.CacheErrorLogger$CacheErrorCategory;
import com.facebook.cache.common.CacheEventListener$EvictionReason;
import com.facebook.common.statfs.StatFsHelper$StorageType;
import java.io.File;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class h implements j {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final long f19898m = TimeUnit.HOURS.toMillis(2);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final long f19899n = TimeUnit.MINUTES.toMillis(30);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f19900a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f19901b;
    public long c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final HashSet f19902d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long f19903e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final p288y2.a f19904f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final i f19905g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final p192p2.d f19906h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final p192p2.c f19907i;
    public final p030c4.b j;
    public final A2.c k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Object f19908l = new Object();

    public h(i iVar, p192p2.d dVar, g gVar, p192p2.d dVar2, p192p2.c cVar, ExecutorService executorService) {
        p288y2.a aVar;
        this.f19900a = gVar.f19896a;
        long j = gVar.f19897b;
        this.f19901b = j;
        this.c = j;
        p288y2.a aVar2 = p288y2.a.f39297h;
        synchronized (p288y2.a.class) {
            try {
                if (p288y2.a.f39297h == null) {
                    p288y2.a.f39297h = new p288y2.a();
                }
                aVar = p288y2.a.f39297h;
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f19904f = aVar;
        this.f19905g = iVar;
        this.f19906h = dVar;
        this.f19903e = -1L;
        this.f19907i = cVar;
        p030c4.b bVar = new p030c4.b();
        bVar.f13983a = false;
        bVar.f13984b = -1L;
        bVar.c = -1L;
        this.j = bVar;
        this.k = A2.c.f46a;
        this.f19902d = new HashSet();
        new CountDownLatch(0);
    }

    public final void a(long j) throws IOException {
        i iVar = this.f19905g;
        try {
            ArrayList<a> arrayListC = c(iVar.c());
            p030c4.b bVar = this.j;
            long jA = bVar.a() - j;
            int i3 = 0;
            long j2 = 0;
            for (a aVar : arrayListC) {
                if (j2 > jA) {
                    break;
                }
                long jE = iVar.e(aVar);
                this.f19902d.remove(aVar.f19876a);
                if (jE > 0) {
                    i3++;
                    j2 += jE;
                    k.a().b();
                }
            }
            bVar.b(-j2, -i3);
            iVar.a();
        } catch (IOException e10) {
            CacheErrorLogger$CacheErrorCategory cacheErrorLogger$CacheErrorCategory = CacheErrorLogger$CacheErrorCategory.READ_DECODE;
            e10.getMessage();
            this.f19907i.getClass();
            throw e10;
        }
    }

    public final p181o2.a b(p192p2.e eVar) {
        p181o2.a aVarF;
        k kVarA = k.a();
        try {
            try {
                synchronized (this.f19908l) {
                    try {
                        ArrayList arrayListD = com.facebook.imagepipeline.nativecode.b.D(eVar);
                        String str = null;
                        aVarF = null;
                        for (int i3 = 0; i3 < arrayListD.size() && (aVarF = this.f19905g.f((str = (String) arrayListD.get(i3)), eVar)) == null; i3++) {
                        }
                        if (aVarF == null) {
                            this.f19902d.remove(str);
                        } else {
                            str.getClass();
                            this.f19902d.add(str);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                kVarA.b();
                return aVarF;
            } catch (Throwable th2) {
                kVarA.b();
                throw th2;
            }
        } catch (IOException unused) {
            p192p2.c cVar = this.f19907i;
            CacheErrorLogger$CacheErrorCategory cacheErrorLogger$CacheErrorCategory = CacheErrorLogger$CacheErrorCategory.READ_DECODE;
            cVar.getClass();
            kVarA.b();
            return null;
        }
    }

    public final ArrayList c(Collection collection) {
        this.k.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis() + f19898m;
        ArrayList arrayList = new ArrayList(collection.size());
        ArrayList arrayList2 = new ArrayList(collection.size());
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            a aVar = (a) it.next();
            if (aVar.a() > jCurrentTimeMillis) {
                arrayList.add(aVar);
            } else {
                arrayList2.add(aVar);
            }
        }
        this.f19906h.getClass();
        Collections.sort(arrayList2, new P0.a(9));
        arrayList.addAll(arrayList2);
        return arrayList;
    }

    public final boolean d(p192p2.e eVar) {
        synchronized (this.f19908l) {
            if (e(eVar)) {
                return true;
            }
            try {
                ArrayList arrayListD = com.facebook.imagepipeline.nativecode.b.D(eVar);
                for (int i3 = 0; i3 < arrayListD.size(); i3++) {
                    String str = (String) arrayListD.get(i3);
                    if (this.f19905g.g(str, eVar)) {
                        this.f19902d.add(str);
                        return true;
                    }
                }
                return false;
            } catch (IOException unused) {
                return false;
            }
        }
    }

    public final boolean e(p192p2.e eVar) {
        synchronized (this.f19908l) {
            try {
                ArrayList arrayListD = com.facebook.imagepipeline.nativecode.b.D(eVar);
                for (int i3 = 0; i3 < arrayListD.size(); i3++) {
                    if (this.f19902d.contains((String) arrayListD.get(i3))) {
                        return true;
                    }
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final p181o2.a f(p192p2.a key, F8.d dVar) {
        String strA0;
        p181o2.a aVarA;
        k kVarA = k.a();
        synchronized (this.f19908l) {
            kotlin.jvm.internal.h.g(key, "key");
            try {
                if (key instanceof p192p2.b) {
                    Object obj = ((p192p2.b) key).f36968a.get(0);
                    kotlin.jvm.internal.h.f(obj, "get(...)");
                    strA0 = com.facebook.imagepipeline.nativecode.b.a0((p192p2.a) obj);
                } else {
                    strA0 = com.facebook.imagepipeline.nativecode.b.a0(key);
                }
                try {
                } catch (Throwable th) {
                    kVarA.b();
                    throw th;
                }
            } catch (UnsupportedEncodingException e10) {
                throw new RuntimeException(e10);
            }
        }
        try {
            b bVarH = h(strA0, key);
            try {
                bVarH.b(dVar);
                synchronized (this.f19908l) {
                    aVarA = bVarH.a();
                    this.f19902d.add(strA0);
                    this.j.b(aVarA.f36233a.length(), 1L);
                }
                aVarA.f36233a.length();
                this.j.a();
                File file = (File) bVarH.f19880b;
                if (!(!file.exists() || file.delete())) {
                    p252u2.a.e(h.class, "Failed to delete temp file");
                }
                kVarA.b();
                return aVarA;
            } catch (Throwable th2) {
                File file2 = (File) bVarH.f19880b;
                if (!(!file2.exists() || file2.delete())) {
                    p252u2.a.e(h.class, "Failed to delete temp file");
                }
                throw th2;
            }
        } catch (IOException e11) {
            p252u2.a.i("Failed inserting a file into the cache", e11, h.class);
            throw e11;
        }
    }

    public final boolean g() {
        boolean z10;
        boolean z11;
        long j;
        this.k.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        p030c4.b bVar = this.j;
        synchronized (bVar) {
            z10 = bVar.f13983a;
        }
        boolean z12 = false;
        long jMax = -1;
        if (z10) {
            long j2 = this.f19903e;
            if (j2 != -1 && jCurrentTimeMillis - j2 <= f19899n) {
                return false;
            }
        }
        this.k.getClass();
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        long j3 = f19898m + jCurrentTimeMillis2;
        try {
            Iterator it = this.f19905g.c().iterator();
            boolean z13 = false;
            int i3 = 0;
            long j9 = 0;
            while (true) {
                z11 = z12;
                if (!it.hasNext()) {
                    break;
                }
                try {
                    a aVar = (a) it.next();
                    i3++;
                    if (aVar.c < 0) {
                        aVar.c = aVar.f19877b.f36233a.length();
                    }
                    j9 += aVar.c;
                    if (aVar.a() > j3) {
                        if (aVar.c < 0) {
                            aVar.c = aVar.f19877b.f36233a.length();
                        }
                        jMax = Math.max(aVar.a() - jCurrentTimeMillis2, jMax);
                        z13 = true;
                    }
                    z12 = z11;
                } catch (IOException e10) {
                    e = e10;
                }
                e = e10;
                p192p2.c cVar = this.f19907i;
                CacheErrorLogger$CacheErrorCategory cacheErrorLogger$CacheErrorCategory = CacheErrorLogger$CacheErrorCategory.READ_DECODE;
                e.getMessage();
                cVar.getClass();
                return z11;
            }
            if (z13) {
                p192p2.c cVar2 = this.f19907i;
                CacheErrorLogger$CacheErrorCategory cacheErrorLogger$CacheErrorCategory2 = CacheErrorLogger$CacheErrorCategory.READ_DECODE;
                cVar2.getClass();
            }
            p030c4.b bVar2 = this.j;
            synchronized (bVar2) {
                j = bVar2.c;
            }
            long j10 = i3;
            if (j != j10 || this.j.a() != j9) {
                p030c4.b bVar3 = this.j;
                synchronized (bVar3) {
                    bVar3.c = j10;
                    bVar3.f13984b = j9;
                    bVar3.f13983a = true;
                }
            }
            this.f19903e = jCurrentTimeMillis2;
            return true;
        } catch (IOException e11) {
            e = e11;
            z11 = z12;
        }
    }

    public final b h(String str, p192p2.a aVar) {
        synchronized (this.f19908l) {
            boolean zG = g();
            i();
            long jA = this.j.a();
            if (jA > this.c && !zG) {
                p030c4.b bVar = this.j;
                synchronized (bVar) {
                    bVar.f13983a = false;
                    bVar.c = -1L;
                    bVar.f13984b = -1L;
                }
                g();
            }
            long j = this.c;
            if (jA > j) {
                CacheEventListener$EvictionReason cacheEventListener$EvictionReason = CacheEventListener$EvictionReason.CACHE_FULL;
                a((j * 9) / 10);
            }
        }
        return this.f19905g.b(aVar, str);
    }

    public final void i() {
        long availableBlocksLong;
        StatFsHelper$StorageType statFsHelper$StorageType = this.f19905g.isExternal() ? StatFsHelper$StorageType.EXTERNAL : StatFsHelper$StorageType.INTERNAL;
        p288y2.a aVar = this.f19904f;
        long jA = this.f19901b - this.j.a();
        aVar.a();
        aVar.a();
        ReentrantLock reentrantLock = aVar.f39303f;
        if (reentrantLock.tryLock()) {
            try {
                if (SystemClock.uptimeMillis() - aVar.f39302e > p288y2.a.f39298i) {
                    aVar.f39299a = p288y2.a.b(aVar.f39299a, aVar.f39300b);
                    aVar.c = p288y2.a.b(aVar.c, aVar.f39301d);
                    aVar.f39302e = SystemClock.uptimeMillis();
                }
                reentrantLock.unlock();
            } catch (Throwable th) {
                reentrantLock.unlock();
                throw th;
            }
        }
        StatFs statFs = statFsHelper$StorageType == StatFsHelper$StorageType.INTERNAL ? aVar.f39299a : aVar.c;
        if (statFs != null) {
            availableBlocksLong = statFs.getAvailableBlocksLong() * statFs.getBlockSizeLong();
        } else {
            availableBlocksLong = 0;
        }
        if (availableBlocksLong <= 0 || availableBlocksLong < jA) {
            this.c = this.f19900a;
        } else {
            this.c = this.f19901b;
        }
    }
}
