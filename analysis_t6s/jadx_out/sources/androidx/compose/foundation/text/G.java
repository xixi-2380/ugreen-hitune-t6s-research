package androidx.compose.foundation.text;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0674e0;
import androidx.compose.runtime.C0682i0;
import androidx.compose.runtime.T;
import com.yalantis.ucrop.view.CropImageView;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class G {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final X1.b f9188f = androidx.compose.runtime.saveable.a.b(new Function1() { // from class: androidx.compose.foundation.text.TextFieldScrollerPosition$Companion$Saver$2
        @Override // kotlin.jvm.functions.Function1
        public final G invoke(List<? extends Object> list) {
            Object obj = list.get(1);
            kotlin.jvm.internal.h.e(obj, "null cannot be cast to non-null type kotlin.Boolean");
            Orientation orientation = ((Boolean) obj).booleanValue() ? Orientation.Vertical : Orientation.Horizontal;
            Object obj2 = list.get(0);
            kotlin.jvm.internal.h.e(obj2, "null cannot be cast to non-null type kotlin.Float");
            return new G(orientation, ((Float) obj2).floatValue());
        }
    }, new Function2() { // from class: androidx.compose.foundation.text.TextFieldScrollerPosition$Companion$Saver$1
        @Override // kotlin.jvm.functions.Function2
        public final List<Object> invoke(androidx.compose.runtime.saveable.l lVar, G g3) {
            return kotlin.collections.t.b0(Float.valueOf(g3.f9189a.k()), Boolean.valueOf(((Orientation) g3.f9192e.getValue()) == Orientation.Vertical));
        }
    });

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0674e0 f9189a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C0674e0 f9190b = C0663c.H(CropImageView.DEFAULT_ASPECT_RATIO);
    public F.d c = F.d.f1554e;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f9191d = androidx.compose.ui.text.A.f12167b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C0682i0 f9192e;

    public G(Orientation orientation, float f10) {
        this.f9189a = C0663c.H(f10);
        this.f9192e = C0663c.J(orientation, T.f10671f);
    }

    public final void a(Orientation orientation, F.d dVar, int i3, int i10) {
        float f10;
        float f11 = i10 - i3;
        this.f9190b.l(f11);
        float f12 = dVar.f1555a;
        float f13 = dVar.f1556b;
        F.d dVar2 = this.c;
        float f14 = dVar2.f1555a;
        C0674e0 c0674e0 = this.f9189a;
        if (f12 != f14 || f13 != dVar2.f1556b) {
            boolean z10 = orientation == Orientation.Vertical;
            if (z10) {
                f12 = f13;
            }
            float f15 = z10 ? dVar.f1557d : dVar.c;
            float fK = c0674e0.k();
            float f16 = i3;
            float f17 = fK + f16;
            if (f15 <= f17 && (f12 >= fK || f15 - f12 <= f16)) {
                f10 = (f12 >= fK || f15 - f12 > f16) ? 0.0f : f12 - fK;
            } else {
                f10 = f15 - f17;
            }
            c0674e0.l(c0674e0.k() + f10);
            this.c = dVar;
        }
        c0674e0.l(p000a.a.o(c0674e0.k(), CropImageView.DEFAULT_ASPECT_RATIO, f11));
    }
}
