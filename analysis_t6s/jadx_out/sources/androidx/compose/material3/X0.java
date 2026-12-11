package androidx.compose.material3;

import androidx.compose.animation.core.AbstractC0393v;
import androidx.compose.animation.core.C0373a;
import androidx.compose.animation.core.C0388p;
import com.yalantis.ucrop.view.CropImageView;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class X0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final androidx.compose.animation.core.Y f10062a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final androidx.compose.animation.core.Y f10063b;
    public static final androidx.compose.animation.core.Y c;

    static {
        C0388p c0388p = new C0388p(0.4f, CropImageView.DEFAULT_ASPECT_RATIO, 0.6f, 1.0f);
        f10062a = new androidx.compose.animation.core.Y(120, AbstractC0393v.f8273a, 2);
        f10063b = new androidx.compose.animation.core.Y(150, c0388p, 2);
        c = new androidx.compose.animation.core.Y(120, c0388p, 2);
    }

    /* JADX WARN: Code duplicated, block: B:6:0x0009 A[PHI: r1
  0x0009: PHI (r1v3 androidx.compose.animation.core.Y) = 
  (r1v0 androidx.compose.animation.core.Y)
  (r1v0 androidx.compose.animation.core.Y)
  (r1v0 androidx.compose.animation.core.Y)
  (r1v4 androidx.compose.animation.core.Y)
  (r1v4 androidx.compose.animation.core.Y)
  (r1v4 androidx.compose.animation.core.Y)
  (r1v4 androidx.compose.animation.core.Y)
 binds: [B:19:0x0022, B:22:0x0027, B:28:0x0033, B:5:0x0007, B:8:0x000d, B:11:0x0012, B:14:0x0017] A[DONT_GENERATE, DONT_INLINE]] */
    public static final Object a(C0373a c0373a, float f10, androidx.compose.foundation.interaction.k kVar, androidx.compose.foundation.interaction.k kVar2, ContinuationImpl continuationImpl) {
        androidx.compose.animation.core.Y y6;
        androidx.compose.animation.core.Y y10 = null;
        if (kVar2 != null) {
            boolean z10 = kVar2 instanceof androidx.compose.foundation.interaction.p;
            y6 = f10062a;
            if (z10 || (kVar2 instanceof androidx.compose.foundation.interaction.b) || (kVar2 instanceof androidx.compose.foundation.interaction.i) || (kVar2 instanceof androidx.compose.foundation.interaction.f)) {
                y10 = y6;
            }
        } else if (kVar != null) {
            boolean z11 = kVar instanceof androidx.compose.foundation.interaction.p;
            y6 = f10063b;
            if (z11 || (kVar instanceof androidx.compose.foundation.interaction.b)) {
                y10 = y6;
            } else if (kVar instanceof androidx.compose.foundation.interaction.i) {
                y10 = c;
            } else if (kVar instanceof androidx.compose.foundation.interaction.f) {
                y10 = y6;
            }
        }
        androidx.compose.animation.core.Y y11 = y10;
        if (y11 != null) {
            Object objB = C0373a.b(c0373a, new T.e(f10), y11, null, null, continuationImpl, 12);
            if (objB == CoroutineSingletons.COROUTINE_SUSPENDED) {
                return objB;
            }
        } else {
            Object objE = c0373a.e(new T.e(f10), continuationImpl);
            if (objE == CoroutineSingletons.COROUTINE_SUSPENDED) {
                return objE;
            }
        }
        return kotlin.m.f33901a;
    }
}
