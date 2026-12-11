package androidx.compose.ui.input.pointer;

import android.content.res.Resources;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import android.util.TypedValue;
import androidx.compose.ui.node.B;
import androidx.compose.ui.node.C0784p;
import androidx.compose.ui.node.C0792y;
import com.ugreen.common.utils.DrawableBuilder$ShapeType;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f11431a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f11432b;
    public Object c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f11433d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f11434e;

    public StateListDrawable a() {
        DrawableBuilder$ShapeType drawableBuilder$ShapeType = (DrawableBuilder$ShapeType) this.f11432b;
        StateListDrawable stateListDrawable = new StateListDrawable();
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.f11433d;
        if (!linkedHashMap.isEmpty()) {
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                int[] iArr = (int[]) entry.getKey();
                int iIntValue = ((Number) entry.getValue()).intValue();
                GradientDrawable gradientDrawable = new GradientDrawable();
                int i3 = com.ugreen.common.utils.e.f27685a[drawableBuilder$ShapeType.ordinal()];
                int i10 = 1;
                if (i3 == 1) {
                    i10 = 0;
                } else if (i3 != 2) {
                    i10 = 3;
                    if (i3 == 3) {
                        i10 = 2;
                    } else if (i3 != 4) {
                        throw new NoWhenBranchMatchedException();
                    }
                }
                gradientDrawable.setShape(i10);
                gradientDrawable.setColor(iIntValue);
                if (drawableBuilder$ShapeType == DrawableBuilder$ShapeType.RECTANGLE) {
                    gradientDrawable.setCornerRadii(b());
                }
                stateListDrawable.addState(iArr, gradientDrawable);
            }
        }
        return stateListDrawable;
    }

    public float[] b() {
        Resources resources;
        com.ugreen.common.utils.d dVar = (com.ugreen.common.utils.d) this.c;
        float f10 = dVar.f27682a;
        float f11 = dVar.f27683b;
        float f12 = dVar.c;
        float f13 = dVar.f27684d;
        float[] fArr = {f10, f10, f11, f11, f12, f12, f13, f13};
        if (!this.f11431a || ((Resources) this.f11434e) == null) {
            return fArr;
        }
        float[] fArr2 = new float[8];
        for (int i3 = 0; i3 < 8; i3++) {
            float fApplyDimension = fArr[i3];
            if (this.f11431a && (resources = (Resources) this.f11434e) != null) {
                fApplyDimension = TypedValue.applyDimension(1, fApplyDimension, resources.getDisplayMetrics());
            }
            fArr2[i3] = fApplyDimension;
        }
        return fArr2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int c(X1.b bVar, androidx.compose.ui.platform.r rVar, boolean z10) {
        int i3;
        Object[] objArr;
        int i10;
        X1.b bVar2 = (X1.b) this.c;
        C0784p c0784p = (C0784p) this.f11434e;
        if (this.f11431a) {
            return 0;
        }
        try {
            this.f11431a = true;
            Z1.p pVarL = ((org.bouncycastle.jcajce.util.a) this.f11433d).L(bVar, rVar);
            androidx.collection.k kVar = (androidx.collection.k) pVarL.c;
            int i11 = kVar.i();
            while (true) {
                if (i3 >= i11) {
                    objArr = true;
                    break;
                }
                o oVar = (o) kVar.j(i3);
                i3 = (oVar.f11413d || oVar.f11417h) ? 0 : i3 + 1;
                objArr = false;
                break;
            }
            int i12 = kVar.i();
            for (int i13 = 0; i13 < i12; i13++) {
                o oVar2 = (o) kVar.j(i13);
                if (objArr != false || m.a(oVar2)) {
                    boolean z11 = oVar2.f11418i == 1;
                    B b10 = (B) this.f11432b;
                    long j = oVar2.c;
                    C0784p c0784p2 = (C0784p) this.f11434e;
                    C0792y c0792y = B.f11544J;
                    b10.t(j, c0784p2, z11, true);
                    if (!c0784p.isEmpty()) {
                        bVar2.q(oVar2.f11411a, c0784p);
                        c0784p.clear();
                    }
                }
            }
            ((androidx.compose.foundation.lazy.layout.k) bVar2.c).c();
            boolean zU = bVar2.u(pVarL, z10);
            if (!pVarL.f6472b) {
                int i14 = kVar.i();
                for (int i15 = 0; i15 < i14; i15++) {
                    o oVar3 = (o) kVar.j(i15);
                    if (!F.c.b(m.g(oVar3, true), F.c.f1550b) && oVar3.b()) {
                        i10 = 2;
                        int i16 = (zU ? 1 : 0) | i10;
                        this.f11431a = false;
                        return i16;
                    }
                }
            }
            i10 = 0;
            int i17 = (zU ? 1 : 0) | i10;
            this.f11431a = false;
            return i17;
        } catch (Throwable th) {
            this.f11431a = false;
            throw th;
        }
    }

    public void d() {
        if (this.f11431a) {
            return;
        }
        ((androidx.collection.k) ((org.bouncycastle.jcajce.util.a) this.f11433d).f36565b).b();
        androidx.compose.foundation.lazy.layout.k kVar = (androidx.compose.foundation.lazy.layout.k) ((X1.b) this.c).c;
        androidx.compose.runtime.collection.d dVar = kVar.f8948a;
        int i3 = dVar.c;
        if (i3 > 0) {
            Object[] objArr = dVar.f10719a;
            int i10 = 0;
            do {
                ((g) objArr[i10]).d();
                i10++;
            } while (i10 < i3);
        }
        kVar.f8948a.f();
    }
}
