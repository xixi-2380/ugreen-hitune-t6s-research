package p031c5;

import F4.a;
import J.c;
import Q3.l;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import com.yalantis.ucrop.view.CropImageView;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public c f14108a = new i();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public c f14109b = new i();
    public c c = new i();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public c f14110d = new i();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public c f14111e = new a(CropImageView.DEFAULT_ASPECT_RATIO);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public c f14112f = new a(CropImageView.DEFAULT_ASPECT_RATIO);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public c f14113g = new a(CropImageView.DEFAULT_ASPECT_RATIO);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public c f14114h = new a(CropImageView.DEFAULT_ASPECT_RATIO);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public e f14115i = new e();
    public e j = new e();
    public e k = new e();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public e f14116l = new e();

    public static j a(Context context, int i3, int i10, a aVar) {
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, i3);
        if (i10 != 0) {
            contextThemeWrapper = new ContextThemeWrapper(contextThemeWrapper, i10);
        }
        TypedArray typedArrayObtainStyledAttributes = contextThemeWrapper.obtainStyledAttributes(a.f1687F);
        try {
            int i11 = typedArrayObtainStyledAttributes.getInt(0, 0);
            int i12 = typedArrayObtainStyledAttributes.getInt(3, i11);
            int i13 = typedArrayObtainStyledAttributes.getInt(4, i11);
            int i14 = typedArrayObtainStyledAttributes.getInt(2, i11);
            int i15 = typedArrayObtainStyledAttributes.getInt(1, i11);
            c cVarC = c(typedArrayObtainStyledAttributes, 5, aVar);
            c cVarC2 = c(typedArrayObtainStyledAttributes, 8, cVarC);
            c cVarC3 = c(typedArrayObtainStyledAttributes, 9, cVarC);
            c cVarC4 = c(typedArrayObtainStyledAttributes, 7, cVarC);
            c cVarC5 = c(typedArrayObtainStyledAttributes, 6, cVarC);
            j jVar = new j();
            jVar.f14099a = l.q(i12);
            jVar.f14102e = cVarC2;
            jVar.f14100b = l.q(i13);
            jVar.f14103f = cVarC3;
            jVar.c = l.q(i14);
            jVar.f14104g = cVarC4;
            jVar.f14101d = l.q(i15);
            jVar.f14105h = cVarC5;
            return jVar;
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public static j b(Context context, AttributeSet attributeSet, int i3, int i10) {
        a aVar = new a(0);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a.x, i3, i10);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(1, 0);
        typedArrayObtainStyledAttributes.recycle();
        return a(context, resourceId, resourceId2, aVar);
    }

    public static c c(TypedArray typedArray, int i3, c cVar) {
        TypedValue typedValuePeekValue = typedArray.peekValue(i3);
        if (typedValuePeekValue != null) {
            int i10 = typedValuePeekValue.type;
            if (i10 == 5) {
                return new a(TypedValue.complexToDimensionPixelSize(typedValuePeekValue.data, typedArray.getResources().getDisplayMetrics()));
            }
            if (i10 == 6) {
                return new h(typedValuePeekValue.getFraction(1.0f, 1.0f));
            }
        }
        return cVar;
    }

    public final boolean d(RectF rectF) {
        boolean z10 = this.f14116l.getClass().equals(e.class) && this.j.getClass().equals(e.class) && this.f14115i.getClass().equals(e.class) && this.k.getClass().equals(e.class);
        float fA = this.f14111e.a(rectF);
        return z10 && ((this.f14112f.a(rectF) > fA ? 1 : (this.f14112f.a(rectF) == fA ? 0 : -1)) == 0 && (this.f14114h.a(rectF) > fA ? 1 : (this.f14114h.a(rectF) == fA ? 0 : -1)) == 0 && (this.f14113g.a(rectF) > fA ? 1 : (this.f14113g.a(rectF) == fA ? 0 : -1)) == 0) && ((this.f14109b instanceof i) && (this.f14108a instanceof i) && (this.c instanceof i) && (this.f14110d instanceof i));
    }

    public final j e() {
        j jVar = new j();
        jVar.f14099a = this.f14108a;
        jVar.f14100b = this.f14109b;
        jVar.c = this.c;
        jVar.f14101d = this.f14110d;
        jVar.f14102e = this.f14111e;
        jVar.f14103f = this.f14112f;
        jVar.f14104g = this.f14113g;
        jVar.f14105h = this.f14114h;
        jVar.f14106i = this.f14115i;
        jVar.j = this.j;
        jVar.k = this.k;
        jVar.f14107l = this.f14116l;
        return jVar;
    }
}
