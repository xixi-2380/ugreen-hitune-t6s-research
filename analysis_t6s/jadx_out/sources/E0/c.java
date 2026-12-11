package E0;

import androidx.appcompat.widget.d1;
import androidx.collection.E;
import androidx.p011lifecycle.i0;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class c extends i0 {
    public static final b c = new b(0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final E f1167b = new E(0);

    @Override // androidx.p011lifecycle.i0
    public final void f() {
        E e10 = this.f1167b;
        int i3 = e10.c;
        if (i3 > 0) {
            throw d1.h(e10.f8034b[0]);
        }
        Object[] objArr = e10.f8034b;
        for (int i10 = 0; i10 < i3; i10++) {
            objArr[i10] = null;
        }
        e10.c = 0;
    }
}
