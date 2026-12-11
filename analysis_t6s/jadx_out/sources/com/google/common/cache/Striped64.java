package com.google.common.cache;

import com.facebook.hermes.intl.Constants;
import java.security.AccessController;
import java.security.PrivilegedActionException;
import java.util.Random;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
abstract class Striped64 extends Number {
    private static final Unsafe UNSAFE;
    private static final long baseOffset;
    private static final long busyOffset;
    volatile transient long base;
    volatile transient int busy;
    volatile transient V[] cells;
    static final ThreadLocal<int[]> threadHashCode = new ThreadLocal<>();
    static final Random rng = new Random();
    static final int NCPU = Runtime.getRuntime().availableProcessors();

    static {
        try {
            Unsafe unsafe = getUnsafe();
            UNSAFE = unsafe;
            baseOffset = unsafe.objectFieldOffset(Striped64.class.getDeclaredField(Constants.SENSITIVITY_BASE));
            busyOffset = unsafe.objectFieldOffset(Striped64.class.getDeclaredField("busy"));
        } catch (Exception e10) {
            throw new Error(e10);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Unsafe getUnsafe() {
        try {
            try {
                return Unsafe.getUnsafe();
            } catch (PrivilegedActionException e10) {
                throw new RuntimeException("Could not initialize intrinsics", e10.getCause());
            }
        } catch (SecurityException unused) {
            return (Unsafe) AccessController.doPrivileged(new U());
        }
    }

    public final boolean casBase(long j, long j2) {
        return UNSAFE.compareAndSwapLong(this, baseOffset, j, j2);
    }

    public final boolean casBusy() {
        return UNSAFE.compareAndSwapInt(this, busyOffset, 0, 1);
    }

    public abstract long fn(long j, long j2);

    public final void internalReset(long j) {
        V[] vArr = this.cells;
        this.base = j;
        if (vArr != null) {
            for (V v3 : vArr) {
                if (v3 != null) {
                    v3.f21576a = j;
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0058  */
    public final void retryUpdate(long j, int[] iArr, boolean z10) {
        int iNextInt;
        int[] iArr2;
        boolean z11;
        int length;
        boolean z12;
        int length2;
        if (iArr == null) {
            iArr2 = new int[1];
            threadHashCode.set(iArr2);
            iNextInt = rng.nextInt();
            if (iNextInt == 0) {
                iNextInt = 1;
            }
            iArr2[0] = iNextInt;
        } else {
            iNextInt = iArr[0];
            iArr2 = iArr;
        }
        boolean z13 = false;
        int i3 = iNextInt;
        boolean z14 = z10;
        while (true) {
            V[] vArr = this.cells;
            if (vArr != null && (length = vArr.length) > 0) {
                V v3 = vArr[(length - 1) & i3];
                if (v3 == null) {
                    if (this.busy == 0) {
                        V v8 = new V(j);
                        if (this.busy == 0 && casBusy()) {
                            try {
                                V[] vArr2 = this.cells;
                                if (vArr2 == null || (length2 = vArr2.length) <= 0) {
                                    z12 = false;
                                } else {
                                    int i10 = (length2 - 1) & i3;
                                    if (vArr2[i10] == null) {
                                        vArr2[i10] = v8;
                                        z12 = true;
                                    } else {
                                        z12 = false;
                                    }
                                }
                                this.busy = 0;
                                if (z12) {
                                    return;
                                }
                            } catch (Throwable th) {
                                this.busy = 0;
                                throw th;
                            }
                        }
                    }
                    z13 = false;
                    int i11 = i3 ^ (i3 << 13);
                    int i12 = i11 ^ (i11 >>> 17);
                    i3 = i12 ^ (i12 << 5);
                    iArr2[0] = i3;
                } else {
                    if (z14) {
                        long j2 = v3.f21576a;
                        if (v3.a(j2, fn(j2, j))) {
                            return;
                        }
                        if (length >= NCPU || this.cells != vArr) {
                            z13 = false;
                        } else if (!z13) {
                            z13 = true;
                        } else if (this.busy == 0 && casBusy()) {
                            try {
                                if (this.cells == vArr) {
                                    V[] vArr3 = new V[length << 1];
                                    for (int i13 = 0; i13 < length; i13++) {
                                        vArr3[i13] = vArr[i13];
                                    }
                                    this.cells = vArr3;
                                }
                                this.busy = 0;
                                z13 = false;
                            } catch (Throwable th2) {
                                this.busy = 0;
                                throw th2;
                            }
                        }
                    } else {
                        z14 = true;
                    }
                    int i14 = i3 ^ (i3 << 13);
                    int i15 = i14 ^ (i14 >>> 17);
                    i3 = i15 ^ (i15 << 5);
                    iArr2[0] = i3;
                }
            } else if (this.busy == 0 && this.cells == vArr && casBusy()) {
                try {
                    if (this.cells == vArr) {
                        V[] vArr4 = new V[2];
                        vArr4[i3 & 1] = new V(j);
                        this.cells = vArr4;
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    this.busy = 0;
                    if (z11) {
                        return;
                    }
                } catch (Throwable th3) {
                    this.busy = 0;
                    throw th3;
                }
            } else {
                long j3 = this.base;
                if (casBase(j3, fn(j3, j))) {
                    return;
                }
            }
        }
    }
}
