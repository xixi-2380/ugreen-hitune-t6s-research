package io.reactivex.rxjava3.operators;

import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReferenceArray;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class h implements f {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f33087i = Integer.getInteger("jctools.spsc.max.lookahead.step", 4096).intValue();
    public static final Object j = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicLong f33088a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f33089b;
    public long c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f33090d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public AtomicReferenceArray f33091e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f33092f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public AtomicReferenceArray f33093g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final AtomicLong f33094h;

    public h(int i3) {
        AtomicLong atomicLong = new AtomicLong();
        this.f33088a = atomicLong;
        this.f33094h = new AtomicLong();
        int iNumberOfLeadingZeros = 1 << (32 - Integer.numberOfLeadingZeros(Math.max(8, i3) - 1));
        int i10 = iNumberOfLeadingZeros - 1;
        AtomicReferenceArray atomicReferenceArray = new AtomicReferenceArray(iNumberOfLeadingZeros + 1);
        this.f33091e = atomicReferenceArray;
        this.f33090d = i10;
        this.f33089b = Math.min(iNumberOfLeadingZeros / 4, f33087i);
        this.f33093g = atomicReferenceArray;
        this.f33092f = i10;
        this.c = iNumberOfLeadingZeros - 2;
        atomicLong.lazySet(0L);
    }

    public final boolean a(Object obj, Object obj2) {
        AtomicReferenceArray atomicReferenceArray = this.f33091e;
        AtomicLong atomicLong = this.f33088a;
        long j2 = atomicLong.get();
        long j3 = 2 + j2;
        int i3 = this.f33090d;
        if (atomicReferenceArray.get(((int) j3) & i3) == null) {
            int i10 = ((int) j2) & i3;
            atomicReferenceArray.lazySet(i10 + 1, obj2);
            atomicReferenceArray.lazySet(i10, obj);
            atomicLong.lazySet(j3);
            return true;
        }
        AtomicReferenceArray atomicReferenceArray2 = new AtomicReferenceArray(atomicReferenceArray.length());
        this.f33091e = atomicReferenceArray2;
        int i11 = ((int) j2) & i3;
        atomicReferenceArray2.lazySet(i11 + 1, obj2);
        atomicReferenceArray2.lazySet(i11, obj);
        atomicReferenceArray.lazySet(atomicReferenceArray.length() - 1, atomicReferenceArray2);
        atomicReferenceArray.lazySet(i11, j);
        atomicLong.lazySet(j3);
        return true;
    }

    @Override // io.reactivex.rxjava3.operators.g
    public final void clear() {
        while (true) {
            if (poll() == null && isEmpty()) {
                return;
            }
        }
    }

    @Override // io.reactivex.rxjava3.operators.g
    public final boolean isEmpty() {
        return this.f33088a.get() == this.f33094h.get();
    }

    @Override // io.reactivex.rxjava3.operators.g
    public final boolean offer(Object obj) {
        if (obj == null) {
            throw new NullPointerException("Null is not a valid element");
        }
        AtomicReferenceArray atomicReferenceArray = this.f33091e;
        AtomicLong atomicLong = this.f33088a;
        long j2 = atomicLong.get();
        int i3 = this.f33090d;
        int i10 = ((int) j2) & i3;
        if (j2 < this.c) {
            atomicReferenceArray.lazySet(i10, obj);
            atomicLong.lazySet(j2 + 1);
            return true;
        }
        long j3 = ((long) this.f33089b) + j2;
        if (atomicReferenceArray.get(((int) j3) & i3) == null) {
            this.c = j3 - 1;
            atomicReferenceArray.lazySet(i10, obj);
            atomicLong.lazySet(j2 + 1);
            return true;
        }
        long j9 = j2 + 1;
        if (atomicReferenceArray.get(((int) j9) & i3) == null) {
            atomicReferenceArray.lazySet(i10, obj);
            atomicLong.lazySet(j9);
            return true;
        }
        AtomicReferenceArray atomicReferenceArray2 = new AtomicReferenceArray(atomicReferenceArray.length());
        this.f33091e = atomicReferenceArray2;
        this.c = (j2 + ((long) i3)) - 1;
        atomicReferenceArray2.lazySet(i10, obj);
        atomicReferenceArray.lazySet(atomicReferenceArray.length() - 1, atomicReferenceArray2);
        atomicReferenceArray.lazySet(i10, j);
        atomicLong.lazySet(j9);
        return true;
    }

    public final Object peek() {
        AtomicReferenceArray atomicReferenceArray = this.f33093g;
        int i3 = (int) this.f33094h.get();
        int i10 = this.f33092f;
        int i11 = i3 & i10;
        Object obj = atomicReferenceArray.get(i11);
        if (obj != j) {
            return obj;
        }
        int i12 = i10 + 1;
        AtomicReferenceArray atomicReferenceArray2 = (AtomicReferenceArray) atomicReferenceArray.get(i12);
        atomicReferenceArray.lazySet(i12, null);
        this.f33093g = atomicReferenceArray2;
        return atomicReferenceArray2.get(i11);
    }

    @Override // io.reactivex.rxjava3.operators.g
    public final Object poll() {
        AtomicReferenceArray atomicReferenceArray = this.f33093g;
        AtomicLong atomicLong = this.f33094h;
        long j2 = atomicLong.get();
        int i3 = this.f33092f;
        int i10 = ((int) j2) & i3;
        Object obj = atomicReferenceArray.get(i10);
        boolean z10 = obj == j;
        if (obj != null && !z10) {
            atomicReferenceArray.lazySet(i10, null);
            atomicLong.lazySet(j2 + 1);
            return obj;
        }
        if (!z10) {
            return null;
        }
        int i11 = i3 + 1;
        AtomicReferenceArray atomicReferenceArray2 = (AtomicReferenceArray) atomicReferenceArray.get(i11);
        atomicReferenceArray.lazySet(i11, null);
        this.f33093g = atomicReferenceArray2;
        Object obj2 = atomicReferenceArray2.get(i10);
        if (obj2 != null) {
            atomicReferenceArray2.lazySet(i10, null);
            atomicLong.lazySet(j2 + 1);
        }
        return obj2;
    }
}
