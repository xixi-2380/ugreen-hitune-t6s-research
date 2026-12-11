package androidx.compose.foundation.lazy.grid;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.runtime.C0681i;
import androidx.compose.runtime.C0691n;
import androidx.compose.runtime.InterfaceC0683j;
import com.yalantis.ucrop.view.CropImageView;
import kotlin.collections.EmptyList;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class B {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final q f8822a = new q(null, 0, false, CropImageView.DEFAULT_ASPECT_RATIO, new androidx.compose.foundation.lazy.s(1), false, EmptyList.INSTANCE, 0, 0, 0, Orientation.Vertical, 0);

    public static final A a(final int i3, InterfaceC0683j interfaceC0683j, int i10) {
        C0691n c0691n = (C0691n) interfaceC0683j;
        c0691n.U(29186956);
        int i11 = i10 & 1;
        final int i12 = 0;
        if (i11 != 0) {
            i3 = 0;
        }
        Object[] objArr = new Object[0];
        X1.b bVar = A.w;
        c0691n.U(-707393359);
        boolean zD = c0691n.d(i3) | c0691n.d(0);
        Object objJ = c0691n.J();
        if (zD || objJ == C0681i.f10754a) {
            objJ = new p051dc.a() { // from class: androidx.compose.foundation.lazy.grid.LazyGridStateKt$rememberLazyGridState$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // p051dc.a
                public final A invoke() {
                    return new A(i3, i12);
                }
            };
            c0691n.d0(objJ);
        }
        c0691n.q(false);
        A a2 = (A) androidx.compose.runtime.saveable.a.d(objArr, bVar, (p051dc.a) objJ, c0691n, 72, 4);
        c0691n.q(false);
        return a2;
    }
}
