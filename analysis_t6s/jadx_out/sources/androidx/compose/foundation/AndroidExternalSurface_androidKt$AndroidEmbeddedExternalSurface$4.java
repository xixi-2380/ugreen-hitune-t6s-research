package androidx.compose.foundation;

import android.content.Context;
import android.graphics.Matrix;
import android.graphics.SurfaceTexture;
import android.view.TextureView;
import androidx.appcompat.widget.d1;
import androidx.compose.runtime.C0663c;
import androidx.compose.runtime.C0681i;
import androidx.compose.runtime.C0691n;
import androidx.compose.runtime.C0699r0;
import androidx.compose.runtime.C0713x;
import androidx.compose.runtime.InterfaceC0683j;
import kotlin.Metadata;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
final class AndroidExternalSurface_androidKt$AndroidEmbeddedExternalSurface$4 extends Lambda implements Function2 {
    final /* synthetic */ int $$changed;
    final /* synthetic */ int $$default;
    final /* synthetic */ boolean $isOpaque;
    final /* synthetic */ androidx.compose.ui.p $modifier;
    final /* synthetic */ Function1 $onInit;
    final /* synthetic */ long $surfaceSize;
    final /* synthetic */ float[] $transform;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AndroidExternalSurface_androidKt$AndroidEmbeddedExternalSurface$4(androidx.compose.ui.p pVar, boolean z10, long j, float[] fArr, Function1 function1, int i3, int i10) {
        super(2);
        this.$modifier = pVar;
        this.$isOpaque = z10;
        this.$surfaceSize = j;
        this.$transform = fArr;
        this.$onInit = function1;
        this.$$changed = i3;
        this.$$default = i10;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) throws Throwable {
        invoke((InterfaceC0683j) obj, ((Number) obj2).intValue());
        return kotlin.m.f33901a;
    }

    public final void invoke(InterfaceC0683j interfaceC0683j, int i3) throws Throwable {
        int i10;
        C0691n c0691n;
        boolean z10;
        androidx.compose.ui.p pVar;
        androidx.compose.ui.p pVar2 = this.$modifier;
        boolean z11 = this.$isOpaque;
        final long j = this.$surfaceSize;
        float[] fArr = this.$transform;
        final Function1 function1 = this.$onInit;
        int iV = C0663c.V(this.$$changed | 1);
        int i11 = this.$$default;
        C0691n c0691n2 = (C0691n) interfaceC0683j;
        c0691n2.V(217541314);
        int i12 = i11 & 1;
        if (i12 != 0) {
            i10 = iV | 6;
        } else if ((iV & 14) == 0) {
            i10 = (c0691n2.f(pVar2) ? 4 : 2) | iV;
        } else {
            i10 = iV;
        }
        int i13 = i11 & 2;
        if (i13 != 0) {
            i10 |= 48;
        } else if ((iV & 112) == 0) {
            i10 |= c0691n2.g(z11) ? 32 : 16;
        }
        if ((iV & 896) == 0) {
            i10 |= ((i11 & 4) == 0 && c0691n2.e(j)) ? 256 : 128;
        }
        int i14 = i11 & 8;
        if (i14 != 0) {
            i10 |= 1024;
        }
        if ((i11 & 16) != 0) {
            i10 |= 24576;
        } else if ((57344 & iV) == 0) {
            i10 |= c0691n2.h(function1) ? 16384 : 8192;
        }
        if (i14 == 8 && (46811 & i10) == 9362 && c0691n2.z()) {
            c0691n2.N();
            pVar = pVar2;
            z10 = z11;
            c0691n = c0691n2;
        } else {
            c0691n2.P();
            if ((iV & 1) == 0 || c0691n2.y()) {
                if (i12 != 0) {
                    pVar2 = androidx.compose.ui.m.f11532a;
                }
                if (i13 != 0) {
                    z11 = true;
                }
                if ((i11 & 4) != 0) {
                    i10 &= -897;
                    j = 0;
                }
                if (i14 != 0) {
                    fArr = null;
                }
            } else {
                c0691n2.N();
                if ((i11 & 4) != 0) {
                    i10 &= -897;
                }
            }
            androidx.compose.ui.p pVar3 = pVar2;
            final boolean z12 = z11;
            final float[] fArr2 = fArr;
            c0691n2.r();
            c0691n2.U(-1057437053);
            c0691n2.U(773894976);
            c0691n2.U(-492369756);
            Object objJ = c0691n2.J();
            androidx.compose.runtime.T t3 = C0681i.f10754a;
            if (objJ == t3) {
                objJ = D0.c.f(C0663c.w(EmptyCoroutineContext.INSTANCE, c0691n2), c0691n2);
            }
            c0691n2.q(false);
            kotlinx.coroutines.internal.e eVar = ((C0713x) objJ).f10992a;
            Object objI = d1.i(-492369756, c0691n2, false);
            if (objI == t3) {
                objI = new TextureViewSurfaceTextureListenerC0417e(eVar);
                c0691n2.d0(objI);
            }
            c0691n2.q(false);
            final TextureViewSurfaceTextureListenerC0417e textureViewSurfaceTextureListenerC0417e = (TextureViewSurfaceTextureListenerC0417e) objI;
            c0691n2.q(false);
            final long j2 = j;
            fArr = fArr2;
            c0691n = c0691n2;
            androidx.compose.ui.viewinterop.g.a(new Function1() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidEmbeddedExternalSurface$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public final TextureView invoke(Context context) {
                    TextureView textureView = new TextureView(context);
                    TextureViewSurfaceTextureListenerC0417e textureViewSurfaceTextureListenerC0417e2 = textureViewSurfaceTextureListenerC0417e;
                    long j3 = j;
                    Function1 function2 = function1;
                    textureViewSurfaceTextureListenerC0417e2.f8422a = j3;
                    function2.invoke(textureViewSurfaceTextureListenerC0417e2);
                    textureView.setSurfaceTextureListener(textureViewSurfaceTextureListenerC0417e2);
                    return textureView;
                }
            }, pVar3, new Function1() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidEmbeddedExternalSurface$2
                public final void invoke(TextureView textureView) {
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((TextureView) obj);
                    return kotlin.m.f33901a;
                }
            }, null, new Function1() { // from class: androidx.compose.foundation.AndroidExternalSurface_androidKt$AndroidEmbeddedExternalSurface$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((TextureView) obj);
                    return kotlin.m.f33901a;
                }

                public final void invoke(TextureView textureView) {
                    Matrix matrix;
                    SurfaceTexture surfaceTexture;
                    if (!T.k.a(j2, 0L) && (surfaceTexture = textureView.getSurfaceTexture()) != null) {
                        long j3 = j2;
                        surfaceTexture.setDefaultBufferSize((int) (j3 >> 32), (int) (j3 & 4294967295L));
                    }
                    textureViewSurfaceTextureListenerC0417e.f8422a = j2;
                    textureView.setOpaque(z12);
                    float[] fArr3 = fArr2;
                    if (fArr3 != null) {
                        matrix = textureViewSurfaceTextureListenerC0417e.f8423b;
                        androidx.compose.ui.graphics.C.p(matrix, fArr3);
                    } else {
                        matrix = null;
                    }
                    textureView.setTransform(matrix);
                }
            }, c0691n, ((i10 << 3) & 112) | 384, 8);
            z10 = z12;
            pVar = pVar3;
        }
        long j3 = j;
        float[] fArr3 = fArr;
        C0699r0 c0699r0S = c0691n.s();
        if (c0699r0S != null) {
            c0699r0S.f10839d = new AndroidExternalSurface_androidKt$AndroidEmbeddedExternalSurface$4(pVar, z10, j3, fArr3, function1, iV, i11);
        }
    }
}
