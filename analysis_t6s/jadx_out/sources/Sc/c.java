package Sc;

import java.util.Arrays;
import java.util.Iterator;
import kotlin.reflect.jvm.internal.impl.types.C2023h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class c extends a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Object[] f4711a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f4712b;

    @Override // Sc.a
    public final int a() {
        return this.f4712b;
    }

    @Override // Sc.a
    public final void b(int i3, C2023h c2023h) {
        Object[] objArr = this.f4711a;
        if (objArr.length <= i3) {
            int length = objArr.length;
            do {
                length *= 2;
            } while (length <= i3);
            Object[] objArrCopyOf = Arrays.copyOf(this.f4711a, length);
            kotlin.jvm.internal.h.f(objArrCopyOf, "copyOf(...)");
            this.f4711a = objArrCopyOf;
        }
        Object[] objArr2 = this.f4711a;
        if (objArr2[i3] == null) {
            this.f4712b++;
        }
        objArr2[i3] = c2023h;
    }

    @Override // Sc.a
    public final Object get(int i3) {
        return kotlin.collections.p.y0(this.f4711a, i3);
    }

    @Override // Sc.a, java.lang.Iterable
    public final Iterator iterator() {
        return new b(this);
    }
}
