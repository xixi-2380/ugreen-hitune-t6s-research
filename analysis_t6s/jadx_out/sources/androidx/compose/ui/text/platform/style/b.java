package androidx.compose.ui.text.platform.style;

import F.f;
import android.graphics.Shader;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.UpdateAppearance;
import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0682i0;
import androidx.compose.runtime.D;
import androidx.compose.runtime.T;
import androidx.compose.ui.graphics.U;
import com.yalantis.ucrop.view.CropImageView;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class b extends CharacterStyle implements UpdateAppearance {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final U f12395a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f12396b;
    public final C0682i0 c = C0663c.J(new f(f.c), T.f10671f);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final D f12397d = C0663c.A(new p051dc.a() { // from class: androidx.compose.ui.text.platform.style.ShaderBrushSpan$shaderState$1
        {
            super(0);
        }

        @Override // p051dc.a
        public final Shader invoke() {
            if (((f) this.this$0.c.getValue()).f1567a == f.c || f.e(((f) this.this$0.c.getValue()).f1567a)) {
                return null;
            }
            b bVar = this.this$0;
            return bVar.f12395a.b(((f) bVar.c.getValue()).f1567a);
        }
    });

    public b(U u3, float f10) {
        this.f12395a = u3;
        this.f12396b = f10;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        float f10 = this.f12396b;
        if (!Float.isNaN(f10)) {
            textPaint.setAlpha(p078fc.b.X(p000a.a.o(f10, CropImageView.DEFAULT_ASPECT_RATIO, 1.0f) * 255));
        }
        textPaint.setShader((Shader) this.f12397d.getValue());
    }
}
