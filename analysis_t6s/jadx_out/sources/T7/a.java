package T7;

import Sc.g;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.collections.t;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a extends g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f4920b;

    public a(int i3) {
        this.f4920b = i3;
    }

    @Override // Sc.g
    public final void a(ArrayList drawingOperations) {
        h.g(drawingOperations, "drawingOperations");
        if (this.f4715a) {
            int i3 = this.f4920b;
            for (int iA0 = t.a0(drawingOperations); i3 < iA0; iA0--) {
                Collections.swap(drawingOperations, i3, iA0);
                i3++;
            }
        }
    }
}
