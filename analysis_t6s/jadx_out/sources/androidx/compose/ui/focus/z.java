package androidx.compose.ui.focus;

import androidx.compose.ui.node.E;
import java.util.Arrays;
import java.util.Comparator;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class z implements Comparator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final z f11103a = new z();

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        w wVar = (w) obj;
        w wVar2 = (w) obj2;
        if (wVar == null) {
            throw new IllegalArgumentException("compare requires non-null focus targets");
        }
        if (wVar2 == null) {
            throw new IllegalArgumentException("compare requires non-null focus targets");
        }
        int i3 = 0;
        if (AbstractC0716a.t(wVar) && AbstractC0716a.t(wVar2)) {
            androidx.compose.ui.node.B bZ = E.z(wVar);
            androidx.compose.ui.node.B bZ2 = E.z(wVar2);
            if (!kotlin.jvm.internal.h.b(bZ, bZ2)) {
                Object[] objArrCopyOf = new androidx.compose.ui.node.B[16];
                int i10 = 0;
                while (bZ != null) {
                    int i11 = i10 + 1;
                    if (objArrCopyOf.length < i11) {
                        objArrCopyOf = Arrays.copyOf(objArrCopyOf, Math.max(i11, objArrCopyOf.length * 2));
                        kotlin.jvm.internal.h.f(objArrCopyOf, "copyOf(this, newSize)");
                    }
                    if (i10 != 0) {
                        kotlin.collections.p.i0(objArrCopyOf, 0 + 1, objArrCopyOf, 0, i10);
                    }
                    objArrCopyOf[0] = bZ;
                    i10++;
                    bZ = bZ.p();
                }
                Object[] objArrCopyOf2 = new androidx.compose.ui.node.B[16];
                int i12 = 0;
                while (bZ2 != null) {
                    int i13 = i12 + 1;
                    if (objArrCopyOf2.length < i13) {
                        objArrCopyOf2 = Arrays.copyOf(objArrCopyOf2, Math.max(i13, objArrCopyOf2.length * 2));
                        kotlin.jvm.internal.h.f(objArrCopyOf2, "copyOf(this, newSize)");
                    }
                    if (i12 != 0) {
                        kotlin.collections.p.i0(objArrCopyOf2, 0 + 1, objArrCopyOf2, 0, i12);
                    }
                    objArrCopyOf2[0] = bZ2;
                    i12++;
                    bZ2 = bZ2.p();
                }
                int iMin = Math.min(i10 - 1, i12 - 1);
                if (iMin >= 0) {
                    while (kotlin.jvm.internal.h.b(objArrCopyOf[i3], objArrCopyOf2[i3])) {
                        if (i3 != iMin) {
                            i3++;
                        }
                    }
                    return kotlin.jvm.internal.h.i(((androidx.compose.ui.node.B) objArrCopyOf[i3]).q(), ((androidx.compose.ui.node.B) objArrCopyOf2[i3]).q());
                }
                throw new IllegalStateException("Could not find a common ancestor between the two FocusModifiers.");
            }
        } else {
            if (AbstractC0716a.t(wVar)) {
                return -1;
            }
            if (AbstractC0716a.t(wVar2)) {
                return 1;
            }
        }
        return 0;
    }
}
