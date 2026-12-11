package p031c5;

import android.graphics.Canvas;
import android.graphics.Matrix;
import java.util.ArrayList;
import java.util.Iterator;
import p018b5.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class n extends t {
    public final /* synthetic */ ArrayList c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Matrix f14127d;

    public n(ArrayList arrayList, Matrix matrix) {
        this.c = arrayList;
        this.f14127d = matrix;
    }

    @Override // p031c5.t
    public final void a(Matrix matrix, a aVar, int i3, Canvas canvas) {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            ((t) it.next()).a(this.f14127d, aVar, i3, canvas);
        }
    }
}
