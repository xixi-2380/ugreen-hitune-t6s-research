package kotlinx.coroutines.internal;

import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class l {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f35296e = AtomicReferenceFieldUpdater.newUpdater(l.class, Object.class, "_next$volatile");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ AtomicLongFieldUpdater f35297f = AtomicLongFieldUpdater.newUpdater(l.class, "_state$volatile");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final com.ugreen.unisdk.h6magic.custom.ota.e f35298g = new com.ugreen.unisdk.h6magic.custom.ota.e("REMOVE_FROZEN", 17);
    private volatile /* synthetic */ Object _next$volatile;
    private volatile /* synthetic */ long _state$volatile;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f35299a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f35300b;
    public final int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AtomicReferenceArray f35301d;

    public l(int i3, boolean z10) {
        this.f35299a = i3;
        this.f35300b = z10;
        int i10 = i3 - 1;
        this.c = i10;
        this.f35301d = new AtomicReferenceArray(i3);
        if (i10 > 1073741823) {
            throw new IllegalStateException("Check failed.");
        }
        if ((i3 & i10) != 0) {
            throw new IllegalStateException("Check failed.");
        }
    }

    public final int a(Object obj) {
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f35297f;
            long j = atomicLongFieldUpdater.get(this);
            if ((3458764513820540928L & j) != 0) {
                return (2305843009213693952L & j) != 0 ? 2 : 1;
            }
            int i3 = (int) (1073741823 & j);
            int i10 = (int) ((1152921503533105152L & j) >> 30);
            int i11 = this.c;
            if (((i10 + 2) & i11) == (i3 & i11)) {
                return 1;
            }
            boolean z10 = this.f35300b;
            AtomicReferenceArray atomicReferenceArray = this.f35301d;
            if (z10 || atomicReferenceArray.get(i10 & i11) == null) {
                if (f35297f.compareAndSet(this, j, ((-1152921503533105153L) & j) | (((long) ((i10 + 1) & 1073741823)) << 30))) {
                    atomicReferenceArray.set(i10 & i11, obj);
                    l lVarC = this;
                    while ((atomicLongFieldUpdater.get(lVarC) & 1152921504606846976L) != 0) {
                        lVarC = lVarC.c();
                        AtomicReferenceArray atomicReferenceArray2 = lVarC.f35301d;
                        int i12 = lVarC.c & i10;
                        Object obj2 = atomicReferenceArray2.get(i12);
                        if ((obj2 instanceof k) && ((k) obj2).f35295a == i10) {
                            atomicReferenceArray2.set(i12, obj);
                        } else {
                            lVarC = null;
                        }
                        if (lVarC == null) {
                            return 0;
                        }
                    }
                    return 0;
                }
            } else {
                int i13 = this.f35299a;
                if (i13 < 1024 || ((i10 - i3) & 1073741823) > (i13 >> 1)) {
                    return 1;
                }
            }
        }
    }

    public final boolean b() {
        AtomicLongFieldUpdater atomicLongFieldUpdater;
        long j;
        do {
            atomicLongFieldUpdater = f35297f;
            j = atomicLongFieldUpdater.get(this);
            if ((j & 2305843009213693952L) != 0) {
                return true;
            }
            if ((1152921504606846976L & j) != 0) {
                return false;
            }
        } while (!atomicLongFieldUpdater.compareAndSet(this, j, 2305843009213693952L | j));
        return true;
    }

    public final l c() {
        AtomicLongFieldUpdater atomicLongFieldUpdater;
        long j;
        l lVar;
        while (true) {
            atomicLongFieldUpdater = f35297f;
            j = atomicLongFieldUpdater.get(this);
            if ((j & 1152921504606846976L) != 0) {
                lVar = this;
                break;
            }
            long j2 = 1152921504606846976L | j;
            lVar = this;
            if (atomicLongFieldUpdater.compareAndSet(lVar, j, j2)) {
                j = j2;
                break;
            }
        }
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f35296e;
            l lVar2 = (l) atomicReferenceFieldUpdater.get(this);
            if (lVar2 != null) {
                return lVar2;
            }
            l lVar3 = new l(lVar.f35299a * 2, lVar.f35300b);
            int i3 = (int) (1073741823 & j);
            int i10 = (int) ((1152921503533105152L & j) >> 30);
            while (true) {
                int i11 = lVar.c;
                int i12 = i3 & i11;
                if (i12 == (i11 & i10)) {
                    break;
                }
                Object kVar = lVar.f35301d.get(i12);
                if (kVar == null) {
                    kVar = new k(i3);
                }
                lVar3.f35301d.set(lVar3.c & i3, kVar);
                i3++;
            }
            atomicLongFieldUpdater.set(lVar3, (-1152921504606846977L) & j);
            while (!atomicReferenceFieldUpdater.compareAndSet(this, null, lVar3) && atomicReferenceFieldUpdater.get(this) == null) {
            }
        }
    }

    public final Object d() {
        l lVarC = this;
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f35297f;
            long j = atomicLongFieldUpdater.get(lVarC);
            if ((j & 1152921504606846976L) != 0) {
                return f35298g;
            }
            int i3 = (int) (j & 1073741823);
            int i10 = lVarC.c;
            int i11 = i3 & i10;
            if ((((int) ((1152921503533105152L & j) >> 30)) & i10) != i11) {
                AtomicReferenceArray atomicReferenceArray = lVarC.f35301d;
                Object obj = atomicReferenceArray.get(i11);
                boolean z10 = lVarC.f35300b;
                if (obj == null) {
                    if (z10) {
                    }
                } else if (!(obj instanceof k)) {
                    long j2 = (i3 + 1) & 1073741823;
                    if (f35297f.compareAndSet(lVarC, j, (j & (-1073741824)) | j2)) {
                        atomicReferenceArray.set(i11, null);
                        return obj;
                    }
                    lVarC = this;
                    if (z10) {
                        while (true) {
                            long j3 = atomicLongFieldUpdater.get(lVarC);
                            int i12 = (int) (j3 & 1073741823);
                            if ((j3 & 1152921504606846976L) != 0) {
                                lVarC = lVarC.c();
                            } else {
                                l lVar = lVarC;
                                if (f35297f.compareAndSet(lVar, j3, (j3 & (-1073741824)) | j2)) {
                                    lVar.f35301d.set(i12 & lVar.c, null);
                                    lVarC = null;
                                } else {
                                    lVarC = lVar;
                                }
                            }
                            if (lVarC == null) {
                                return obj;
                            }
                        }
                    }
                }
            }
            return null;
        }
    }
}
