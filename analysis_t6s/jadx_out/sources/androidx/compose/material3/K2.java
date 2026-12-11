package androidx.compose.material3;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.runtime.C0674e0;
import com.yalantis.ucrop.view.CropImageView;
import java.util.Collection;
import java.util.Iterator;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class K2 implements androidx.compose.ui.input.nestedscroll.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ M2 f9928a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Function1 f9929b;
    public final /* synthetic */ Orientation c;

    public K2(M2 m2, Function1 function1, Orientation orientation) {
        this.f9928a = m2;
        this.f9929b = function1;
        this.c = orientation;
    }

    @Override // androidx.compose.ui.input.nestedscroll.a
    public final long A(int i3, long j) {
        Orientation orientation = Orientation.Horizontal;
        Orientation orientation2 = this.c;
        float fD = orientation2 == orientation ? F.c.d(j) : F.c.e(j);
        float f10 = CropImageView.DEFAULT_ASPECT_RATIO;
        if (fD >= CropImageView.DEFAULT_ASPECT_RATIO || i3 != 1) {
            return F.c.f1550b;
        }
        C0601n c0601n = this.f9928a.c;
        float fE = c0601n.e(fD);
        C0674e0 c0674e0 = c0601n.j;
        float fK = Float.isNaN(c0674e0.k()) ? 0.0f : c0674e0.k();
        c0674e0.l(fE);
        float f11 = fE - fK;
        float f12 = orientation2 == orientation ? f11 : 0.0f;
        if (orientation2 == Orientation.Vertical) {
            f10 = f11;
        }
        return p000a.a.b(f12, f10);
    }

    @Override // androidx.compose.ui.input.nestedscroll.a
    public final long K(int i3, long j, long j2) {
        if (i3 != 1) {
            return F.c.f1550b;
        }
        C0601n c0601n = this.f9928a.c;
        Orientation orientation = Orientation.Horizontal;
        Orientation orientation2 = this.c;
        float fE = c0601n.e(orientation2 == orientation ? F.c.d(j2) : F.c.e(j2));
        C0674e0 c0674e0 = c0601n.j;
        boolean zIsNaN = Float.isNaN(c0674e0.k());
        float f10 = CropImageView.DEFAULT_ASPECT_RATIO;
        float fK = zIsNaN ? 0.0f : c0674e0.k();
        c0674e0.l(fE);
        float f11 = fE - fK;
        float f12 = orientation2 == orientation ? f11 : 0.0f;
        if (orientation2 == Orientation.Vertical) {
            f10 = f11;
        }
        return p000a.a.b(f12, f10);
    }

    @Override // androidx.compose.ui.input.nestedscroll.a
    public final Object i(long j, long j2, Continuation continuation) {
        this.f9929b.invoke(new Float(this.c == Orientation.Horizontal ? T.o.b(j2) : T.o.c(j2)));
        return new T.o(j2);
    }

    @Override // androidx.compose.ui.input.nestedscroll.a
    public final Object o0(long j, Continuation continuation) {
        Float fValueOf;
        float fB = this.c == Orientation.Horizontal ? T.o.b(j) : T.o.c(j);
        M2 m2 = this.f9928a;
        float f10 = m2.c.f();
        Collection collectionValues = ((D1) m2.c.d()).f9840a.values();
        kotlin.jvm.internal.h.g(collectionValues, "<this>");
        Iterator it = collectionValues.iterator();
        if (it.hasNext()) {
            float fFloatValue = ((Number) it.next()).floatValue();
            while (it.hasNext()) {
                fFloatValue = Math.min(fFloatValue, ((Number) it.next()).floatValue());
            }
            fValueOf = Float.valueOf(fFloatValue);
        } else {
            fValueOf = null;
        }
        float fFloatValue2 = fValueOf != null ? fValueOf.floatValue() : Float.NaN;
        if (fB >= CropImageView.DEFAULT_ASPECT_RATIO || f10 <= fFloatValue2) {
            j = T.o.f4801b;
        } else {
            this.f9929b.invoke(new Float(fB));
        }
        return new T.o(j);
    }
}
