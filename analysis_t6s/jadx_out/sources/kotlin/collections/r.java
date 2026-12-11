package kotlin.collections;

import androidx.core.view.C0896t;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class r implements Iterable, p065ec.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f33860a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f33861b;

    public /* synthetic */ r(Object obj, int i3) {
        this.f33860a = i3;
        this.f33861b = obj;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        switch (this.f33860a) {
            case 0:
                return kotlin.jvm.internal.h.k((Object[]) this.f33861b);
            case 1:
                return new kotlin.i((byte[]) this.f33861b, 1);
            case 2:
                int[] array = (int[]) this.f33861b;
                kotlin.jvm.internal.h.g(array, "array");
                return new kotlin.jvm.internal.a(array);
            case 3:
                long[] array2 = (long[]) this.f33861b;
                kotlin.jvm.internal.h.g(array2, "array");
                return new kotlin.jvm.internal.b(array2);
            case 4:
                float[] array3 = (float[]) this.f33861b;
                kotlin.jvm.internal.h.g(array3, "array");
                return new C0896t(array3);
            case 5:
                double[] array4 = (double[]) this.f33861b;
                kotlin.jvm.internal.h.g(array4, "array");
                return new C0896t(array4);
            case 6:
                return new B((Iterator) ((p051dc.a) this.f33861b).invoke());
            default:
                return ((kotlin.sequences.j) this.f33861b).iterator();
        }
    }
}
