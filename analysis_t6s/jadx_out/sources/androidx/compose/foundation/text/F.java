package androidx.compose.foundation.text;

import androidx.compose.foundation.MutatePriority;
import androidx.compose.foundation.gestures.Z;
import androidx.compose.runtime.C0663c;
import com.yalantis.ucrop.view.CropImageView;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class F implements Z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Z f9186a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final androidx.compose.runtime.D f9187b;
    public final androidx.compose.runtime.D c;

    public F(Z z10, final G g3) {
        this.f9186a = z10;
        this.f9187b = C0663c.A(new p051dc.a() { // from class: androidx.compose.foundation.text.TextFieldScrollKt$textFieldScrollable$2$wrappedScrollableState$1$1$canScrollForward$2
            {
                super(0);
            }

            @Override // p051dc.a
            public final Boolean invoke() {
                return Boolean.valueOf(g3.f9189a.k() < g3.f9190b.k());
            }
        });
        this.c = C0663c.A(new p051dc.a() { // from class: androidx.compose.foundation.text.TextFieldScrollKt$textFieldScrollable$2$wrappedScrollableState$1$1$canScrollBackward$2
            {
                super(0);
            }

            @Override // p051dc.a
            public final Boolean invoke() {
                return Boolean.valueOf(g3.f9189a.k() > CropImageView.DEFAULT_ASPECT_RATIO);
            }
        });
    }

    @Override // androidx.compose.foundation.gestures.Z
    public final boolean a() {
        return ((Boolean) this.f9187b.getValue()).booleanValue();
    }

    @Override // androidx.compose.foundation.gestures.Z
    public final boolean b() {
        return this.f9186a.b();
    }

    @Override // androidx.compose.foundation.gestures.Z
    public final boolean c() {
        return ((Boolean) this.c.getValue()).booleanValue();
    }

    @Override // androidx.compose.foundation.gestures.Z
    public final Object d(MutatePriority mutatePriority, Function2 function2, Continuation continuation) {
        return this.f9186a.d(mutatePriority, function2, continuation);
    }

    @Override // androidx.compose.foundation.gestures.Z
    public final float e(float f10) {
        return this.f9186a.e(f10);
    }
}
