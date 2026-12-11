package androidx.compose.ui.draw;

import androidx.compose.ui.graphics.AbstractC0738v;
import androidx.compose.ui.graphics.C;
import androidx.compose.ui.graphics.D;
import androidx.compose.ui.graphics.E;
import androidx.compose.ui.graphics.T;
import androidx.compose.ui.graphics.W;
import androidx.compose.ui.layout.InterfaceC0751h;
import androidx.compose.ui.m;
import androidx.compose.ui.p;
import androidx.compose.ui.platform.AbstractC0825p0;
import com.yalantis.ucrop.view.CropImageView;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class f {
    public static final p a(p pVar, float f10) {
        return f10 == 1.0f ? pVar : C.m(pVar, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, f10, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, null, true, 126971);
    }

    public static final p b(p pVar, W w) {
        return C.m(pVar, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, w, true, 124927);
    }

    public static final p c(p pVar) {
        return C.m(pVar, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, null, true, 126975);
    }

    public static final p d(p pVar, Function1 function1) {
        return pVar.f0(new DrawBehindElement(function1));
    }

    public static final p e(p pVar, Function1 function1) {
        return pVar.f0(new DrawWithCacheElement(function1));
    }

    public static final p f(p pVar, Function1 function1) {
        return pVar.f0(new DrawWithContentElement(function1));
    }

    public static p g(p pVar, androidx.compose.ui.graphics.painter.b bVar, androidx.compose.ui.e eVar, InterfaceC0751h interfaceC0751h, float f10, AbstractC0738v abstractC0738v, int i3) {
        if ((i3 & 4) != 0) {
            eVar = androidx.compose.ui.b.f11019d;
        }
        androidx.compose.ui.e eVar2 = eVar;
        if ((i3 & 16) != 0) {
            f10 = 1.0f;
        }
        return pVar.f0(new PainterElement(bVar, eVar2, interfaceC0751h, f10, abstractC0738v));
    }

    public static p h(p pVar, final float f10, final W w, final boolean z10) {
        final long j = E.f11111a;
        if (Float.compare(f10, 0) <= 0 && !z10) {
            return pVar;
        }
        return AbstractC0825p0.a(pVar, AbstractC0825p0.f11982a, C.l(m.f11532a, new Function1() { // from class: androidx.compose.ui.draw.ShadowKt$shadow$2$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((D) obj);
                return kotlin.m.f33901a;
            }

            public final void invoke(D d10) {
                T t3 = (T) d10;
                t3.k(t3.b() * f10);
                t3.m(w);
                t3.e(z10);
                t3.d(j);
                t3.p(j);
            }
        }));
    }
}
