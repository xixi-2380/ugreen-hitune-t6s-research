package androidx.compose.material3;

import androidx.compose.material3.tokens.ShapeKeyTokens;
import androidx.compose.runtime.C0691n;
import androidx.compose.runtime.InterfaceC0683j;
import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class J2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final androidx.compose.runtime.R0 f9912a = new androidx.compose.runtime.R0(new p051dc.a() { // from class: androidx.compose.material3.ShapesKt$LocalShapes$1
        @Override // p051dc.a
        public final H2 invoke() {
            return new H2();
        }
    });

    public static final androidx.compose.ui.graphics.W a(ShapeKeyTokens shapeKeyTokens, InterfaceC0683j interfaceC0683j) {
        H2 h10 = (H2) ((C0691n) interfaceC0683j).k(f9912a);
        switch (I2.f9903a[shapeKeyTokens.ordinal()]) {
            case 1:
                return h10.f9896e;
            case 2:
                return b(h10.f9896e);
            case 3:
                return h10.f9893a;
            case 4:
                return b(h10.f9893a);
            case 5:
                return p249u.f.f37768a;
            case 6:
                return h10.f9895d;
            case 7:
                float f10 = (float) 0.0d;
                return p249u.e.b(h10.f9895d, new p249u.b(f10), null, null, new p249u.b(f10), 6);
            case 8:
                return b(h10.f9895d);
            case 9:
                return h10.c;
            case 10:
                return androidx.compose.ui.graphics.C.f11108a;
            case 11:
                return h10.f9894b;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public static final p249u.e b(p249u.e eVar) {
        float f10 = (float) 0.0d;
        return p249u.e.b(eVar, null, null, new p249u.b(f10), new p249u.b(f10), 3);
    }
}
