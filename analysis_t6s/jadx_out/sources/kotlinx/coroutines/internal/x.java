package kotlinx.coroutines.internal;

import java.util.Arrays;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlinx.coroutines.T;
import kotlinx.coroutines.U;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public class x {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f35314b = AtomicIntegerFieldUpdater.newUpdater(x.class, "_size$volatile");
    private volatile /* synthetic */ int _size$volatile;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public T[] f35315a;

    public final void a(T t3) {
        t3.c((U) this);
        T[] tArr = this.f35315a;
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f35314b;
        if (tArr == null) {
            tArr = new T[4];
            this.f35315a = tArr;
        } else if (atomicIntegerFieldUpdater.get(this) >= tArr.length) {
            Object[] objArrCopyOf = Arrays.copyOf(tArr, atomicIntegerFieldUpdater.get(this) * 2);
            kotlin.jvm.internal.h.f(objArrCopyOf, "copyOf(...)");
            tArr = (T[]) objArrCopyOf;
            this.f35315a = tArr;
        }
        int i3 = atomicIntegerFieldUpdater.get(this);
        atomicIntegerFieldUpdater.set(this, i3 + 1);
        tArr[i3] = t3;
        t3.f35062b = i3;
        c(i3);
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0045  */
    /* JADX WARN: Code duplicated, block: B:14:0x0052  */
    /* JADX WARN: Code duplicated, block: B:17:0x0063  */
    /* JADX WARN: Code duplicated, block: B:21:0x0075 A[LOOP:0: B:9:0x003a->B:21:0x0075, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:24:0x007a A[EDGE_INSN: B:24:0x007a->B:22:0x007a BREAK  A[LOOP:0: B:9:0x003a->B:21:0x0075], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:25:0x007a A[EDGE_INSN: B:25:0x007a->B:22:0x007a BREAK  A[LOOP:0: B:9:0x003a->B:21:0x0075], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:? A[SYNTHETIC] */
    public final T b(int i3) {
        int i10;
        int i11;
        Object[] objArr;
        int i12;
        Comparable comparable;
        Comparable comparable2;
        Comparable comparable3;
        Object obj;
        Object[] objArr2 = this.f35315a;
        kotlin.jvm.internal.h.d(objArr2);
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f35314b;
        atomicIntegerFieldUpdater.set(this, atomicIntegerFieldUpdater.get(this) - 1);
        if (i3 < atomicIntegerFieldUpdater.get(this)) {
            d(i3, atomicIntegerFieldUpdater.get(this));
            int i13 = (i3 - 1) / 2;
            if (i3 > 0) {
                T t3 = objArr2[i3];
                kotlin.jvm.internal.h.d(t3);
                Object obj2 = objArr2[i13];
                kotlin.jvm.internal.h.d(obj2);
                if (t3.compareTo(obj2) < 0) {
                    d(i3, i13);
                    c(i13);
                } else {
                    while (true) {
                        i10 = i3 * 2;
                        i11 = i10 + 1;
                        if (i11 >= atomicIntegerFieldUpdater.get(this)) {
                            break;
                        }
                        objArr = this.f35315a;
                        kotlin.jvm.internal.h.d(objArr);
                        i12 = i10 + 2;
                        if (i12 < atomicIntegerFieldUpdater.get(this)) {
                            comparable3 = objArr[i12];
                            kotlin.jvm.internal.h.d(comparable3);
                            obj = objArr[i11];
                            kotlin.jvm.internal.h.d(obj);
                            if (comparable3.compareTo(obj) >= 0) {
                                i12 = i11;
                            }
                        } else {
                            i12 = i11;
                        }
                        comparable = objArr[i3];
                        kotlin.jvm.internal.h.d(comparable);
                        comparable2 = objArr[i12];
                        kotlin.jvm.internal.h.d(comparable2);
                        if (comparable.compareTo(comparable2) <= 0) {
                            break;
                        }
                        d(i3, i12);
                        i3 = i12;
                    }
                }
            } else {
                while (true) {
                    i10 = i3 * 2;
                    i11 = i10 + 1;
                    if (i11 >= atomicIntegerFieldUpdater.get(this)) {
                        break;
                        break;
                    }
                    objArr = this.f35315a;
                    kotlin.jvm.internal.h.d(objArr);
                    i12 = i10 + 2;
                    if (i12 < atomicIntegerFieldUpdater.get(this)) {
                        comparable3 = objArr[i12];
                        kotlin.jvm.internal.h.d(comparable3);
                        obj = objArr[i11];
                        kotlin.jvm.internal.h.d(obj);
                        if (comparable3.compareTo(obj) >= 0) {
                            i12 = i11;
                        }
                    } else {
                        i12 = i11;
                    }
                    comparable = objArr[i3];
                    kotlin.jvm.internal.h.d(comparable);
                    comparable2 = objArr[i12];
                    kotlin.jvm.internal.h.d(comparable2);
                    if (comparable.compareTo(comparable2) <= 0) {
                        break;
                        break;
                    }
                    d(i3, i12);
                    i3 = i12;
                }
            }
        }
        T t8 = objArr2[atomicIntegerFieldUpdater.get(this)];
        kotlin.jvm.internal.h.d(t8);
        t8.c(null);
        t8.f35062b = -1;
        objArr2[atomicIntegerFieldUpdater.get(this)] = null;
        return t8;
    }

    public final void c(int i3) {
        while (i3 > 0) {
            T[] tArr = this.f35315a;
            kotlin.jvm.internal.h.d(tArr);
            int i10 = (i3 - 1) / 2;
            T t3 = tArr[i10];
            kotlin.jvm.internal.h.d(t3);
            T t8 = tArr[i3];
            kotlin.jvm.internal.h.d(t8);
            if (t3.compareTo(t8) <= 0) {
                return;
            }
            d(i3, i10);
            i3 = i10;
        }
    }

    public final void d(int i3, int i10) {
        T[] tArr = this.f35315a;
        kotlin.jvm.internal.h.d(tArr);
        T t3 = tArr[i10];
        kotlin.jvm.internal.h.d(t3);
        T t8 = tArr[i3];
        kotlin.jvm.internal.h.d(t8);
        tArr[i3] = t3;
        tArr[i10] = t8;
        t3.f35062b = i3;
        t8.f35062b = i10;
    }
}
