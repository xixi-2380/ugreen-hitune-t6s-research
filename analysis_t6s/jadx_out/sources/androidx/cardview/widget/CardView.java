package androidx.cardview.widget;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import com.yalantis.ucrop.view.CropImageView;
import kotlin.reflect.jvm.internal.impl.load.java.z;
import p031c5.e;
import p216r.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class CardView extends FrameLayout {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int[] f8020f = {R.attr.colorBackground};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final e f8021g = new e();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f8022a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f8023b;
    public final Rect c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Rect f8024d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final z f8025e;

    public CardView(Context context, AttributeSet attributeSet) {
        ColorStateList colorStateListValueOf;
        super(context, attributeSet, com.ugreen.iot.R.attr.cardViewStyle);
        Rect rect = new Rect();
        this.c = rect;
        this.f8024d = new Rect();
        z zVar = new z(this);
        this.f8025e = zVar;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a.f37493a, com.ugreen.iot.R.attr.cardViewStyle, com.ugreen.iot.R.style.CardView);
        if (typedArrayObtainStyledAttributes.hasValue(2)) {
            colorStateListValueOf = typedArrayObtainStyledAttributes.getColorStateList(2);
        } else {
            TypedArray typedArrayObtainStyledAttributes2 = getContext().obtainStyledAttributes(f8020f);
            int color = typedArrayObtainStyledAttributes2.getColor(0, 0);
            typedArrayObtainStyledAttributes2.recycle();
            float[] fArr = new float[3];
            Color.colorToHSV(color, fArr);
            colorStateListValueOf = ColorStateList.valueOf(fArr[2] > 0.5f ? getResources().getColor(com.ugreen.iot.R.color.cardview_light_background) : getResources().getColor(com.ugreen.iot.R.color.cardview_dark_background));
        }
        float dimension = typedArrayObtainStyledAttributes.getDimension(3, CropImageView.DEFAULT_ASPECT_RATIO);
        float dimension2 = typedArrayObtainStyledAttributes.getDimension(4, CropImageView.DEFAULT_ASPECT_RATIO);
        float dimension3 = typedArrayObtainStyledAttributes.getDimension(5, CropImageView.DEFAULT_ASPECT_RATIO);
        this.f8022a = typedArrayObtainStyledAttributes.getBoolean(7, false);
        this.f8023b = typedArrayObtainStyledAttributes.getBoolean(6, true);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(8, 0);
        rect.left = typedArrayObtainStyledAttributes.getDimensionPixelSize(10, dimensionPixelSize);
        rect.top = typedArrayObtainStyledAttributes.getDimensionPixelSize(12, dimensionPixelSize);
        rect.right = typedArrayObtainStyledAttributes.getDimensionPixelSize(11, dimensionPixelSize);
        rect.bottom = typedArrayObtainStyledAttributes.getDimensionPixelSize(9, dimensionPixelSize);
        dimension3 = dimension2 > dimension3 ? dimension2 : dimension3;
        typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0);
        typedArrayObtainStyledAttributes.getDimensionPixelSize(1, 0);
        typedArrayObtainStyledAttributes.recycle();
        p226s.a aVar = new p226s.a(colorStateListValueOf, dimension);
        zVar.f34331b = aVar;
        setBackgroundDrawable(aVar);
        setClipToOutline(true);
        setElevation(dimension2);
        f8021g.z(zVar, dimension3);
    }

    public ColorStateList getCardBackgroundColor() {
        return ((p226s.a) ((Drawable) this.f8025e.f34331b)).f37568h;
    }

    public float getCardElevation() {
        return ((CardView) this.f8025e.c).getElevation();
    }

    public int getContentPaddingBottom() {
        return this.c.bottom;
    }

    public int getContentPaddingLeft() {
        return this.c.left;
    }

    public int getContentPaddingRight() {
        return this.c.right;
    }

    public int getContentPaddingTop() {
        return this.c.top;
    }

    public float getMaxCardElevation() {
        return ((p226s.a) ((Drawable) this.f8025e.f34331b)).f37565e;
    }

    public boolean getPreventCornerOverlap() {
        return this.f8023b;
    }

    public float getRadius() {
        return ((p226s.a) ((Drawable) this.f8025e.f34331b)).f37562a;
    }

    public boolean getUseCompatPadding() {
        return this.f8022a;
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i3, int i10) {
        super.onMeasure(i3, i10);
    }

    public void setCardBackgroundColor(int i3) {
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(i3);
        p226s.a aVar = (p226s.a) ((Drawable) this.f8025e.f34331b);
        if (colorStateListValueOf == null) {
            aVar.getClass();
            colorStateListValueOf = ColorStateList.valueOf(0);
        }
        aVar.f37568h = colorStateListValueOf;
        aVar.f37563b.setColor(colorStateListValueOf.getColorForState(aVar.getState(), aVar.f37568h.getDefaultColor()));
        aVar.invalidateSelf();
    }

    public void setCardElevation(float f10) {
        ((CardView) this.f8025e.c).setElevation(f10);
    }

    public void setMaxCardElevation(float f10) {
        f8021g.z(this.f8025e, f10);
    }

    @Override // android.view.View
    public void setMinimumHeight(int i3) {
        super.setMinimumHeight(i3);
    }

    @Override // android.view.View
    public void setMinimumWidth(int i3) {
        super.setMinimumWidth(i3);
    }

    public void setPreventCornerOverlap(boolean z10) {
        if (z10 != this.f8023b) {
            this.f8023b = z10;
            z zVar = this.f8025e;
            f8021g.z(zVar, ((p226s.a) ((Drawable) zVar.f34331b)).f37565e);
        }
    }

    public void setRadius(float f10) {
        p226s.a aVar = (p226s.a) ((Drawable) this.f8025e.f34331b);
        if (f10 == aVar.f37562a) {
            return;
        }
        aVar.f37562a = f10;
        aVar.b(null);
        aVar.invalidateSelf();
    }

    public void setUseCompatPadding(boolean z10) {
        if (this.f8022a != z10) {
            this.f8022a = z10;
            z zVar = this.f8025e;
            f8021g.z(zVar, ((p226s.a) ((Drawable) zVar.f34331b)).f37565e);
        }
    }

    public void setCardBackgroundColor(ColorStateList colorStateList) {
        p226s.a aVar = (p226s.a) ((Drawable) this.f8025e.f34331b);
        if (colorStateList == null) {
            aVar.getClass();
            colorStateList = ColorStateList.valueOf(0);
        }
        aVar.f37568h = colorStateList;
        aVar.f37563b.setColor(colorStateList.getColorForState(aVar.getState(), aVar.f37568h.getDefaultColor()));
        aVar.invalidateSelf();
    }

    @Override // android.view.View
    public final void setPadding(int i3, int i10, int i11, int i12) {
    }

    @Override // android.view.View
    public final void setPaddingRelative(int i3, int i10, int i11, int i12) {
    }
}
