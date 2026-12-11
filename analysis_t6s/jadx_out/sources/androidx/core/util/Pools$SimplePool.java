package androidx.core.util;

import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class Pools$SimplePool implements d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object[] f12682a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f12683b;

    public Pools$SimplePool(int i3) {
        if (i3 <= 0) {
            throw new IllegalArgumentException("The max pool size must be > 0");
        }
        this.f12682a = new Object[i3];
    }

    @Override // androidx.core.util.d
    public Object acquire() {
        int i3 = this.f12683b;
        if (i3 <= 0) {
            return null;
        }
        int i10 = i3 - 1;
        Object[] objArr = this.f12682a;
        Object obj = objArr[i10];
        h.e(obj, "null cannot be cast to non-null type T of androidx.core.util.Pools.SimplePool");
        objArr[i10] = null;
        this.f12683b--;
        return obj;
    }

    @Override // androidx.core.util.d
    public boolean release(Object instance) {
        Object[] objArr;
        boolean z10;
        h.g(instance, "instance");
        int i3 = this.f12683b;
        int i10 = 0;
        while (true) {
            objArr = this.f12682a;
            if (i10 >= i3) {
                z10 = false;
                break;
            }
            if (objArr[i10] == instance) {
                z10 = true;
                break;
            }
            i10++;
        }
        if (z10) {
            throw new IllegalStateException("Already in the pool!");
        }
        int i11 = this.f12683b;
        if (i11 >= objArr.length) {
            return false;
        }
        objArr[i11] = instance;
        this.f12683b = i11 + 1;
        return true;
    }
}
