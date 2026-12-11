package Z0;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import com.facebook.react.uimanager.ViewProps;
import com.yalantis.ucrop.view.CropImageView;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class p extends g {
    public static final PorterDuff.Mode k = PorterDuff.Mode.SRC_IN;
    public n c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public PorterDuffColorFilter f6442d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ColorFilter f6443e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f6444f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f6445g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float[] f6446h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Matrix f6447i;
    public final Rect j;

    public p() {
        super(0);
        this.f6445g = true;
        this.f6446h = new float[9];
        this.f6447i = new Matrix();
        this.j = new Rect();
        n nVar = new n();
        nVar.c = null;
        nVar.f6434d = k;
        nVar.f6433b = new m();
        this.c = nVar;
    }

    public final PorterDuffColorFilter a(ColorStateList colorStateList, PorterDuff.Mode mode) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return new PorterDuffColorFilter(colorStateList.getColorForState(getState(), 0), mode);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean canApplyTheme() {
        Drawable drawable = (Drawable) this.f6399b;
        if (drawable == null) {
            return false;
        }
        drawable.canApplyTheme();
        return false;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Paint paint;
        Drawable drawable = (Drawable) this.f6399b;
        if (drawable != null) {
            drawable.draw(canvas);
            return;
        }
        Rect rect = this.j;
        copyBounds(rect);
        if (rect.width() <= 0 || rect.height() <= 0) {
            return;
        }
        ColorFilter colorFilter = this.f6443e;
        if (colorFilter == null) {
            colorFilter = this.f6442d;
        }
        Matrix matrix = this.f6447i;
        canvas.getMatrix(matrix);
        float[] fArr = this.f6446h;
        matrix.getValues(fArr);
        float fAbs = Math.abs(fArr[0]);
        float fAbs2 = Math.abs(fArr[4]);
        float fAbs3 = Math.abs(fArr[1]);
        float fAbs4 = Math.abs(fArr[3]);
        if (fAbs3 != CropImageView.DEFAULT_ASPECT_RATIO || fAbs4 != CropImageView.DEFAULT_ASPECT_RATIO) {
            fAbs = 1.0f;
            fAbs2 = 1.0f;
        }
        int iWidth = (int) (rect.width() * fAbs);
        int iHeight = (int) (rect.height() * fAbs2);
        int iMin = Math.min(2048, iWidth);
        int iMin2 = Math.min(2048, iHeight);
        if (iMin <= 0 || iMin2 <= 0) {
            return;
        }
        int iSave = canvas.save();
        canvas.translate(rect.left, rect.top);
        if (isAutoMirrored() && getLayoutDirection() == 1) {
            canvas.translate(rect.width(), CropImageView.DEFAULT_ASPECT_RATIO);
            canvas.scale(-1.0f, 1.0f);
        }
        rect.offsetTo(0, 0);
        n nVar = this.c;
        Bitmap bitmap = nVar.f6436f;
        if (bitmap == null || iMin != bitmap.getWidth() || iMin2 != nVar.f6436f.getHeight()) {
            nVar.f6436f = Bitmap.createBitmap(iMin, iMin2, Bitmap.Config.ARGB_8888);
            nVar.k = true;
        }
        if (this.f6445g) {
            n nVar2 = this.c;
            if (nVar2.k || nVar2.f6437g != nVar2.c || nVar2.f6438h != nVar2.f6434d || nVar2.j != nVar2.f6435e || nVar2.f6439i != nVar2.f6433b.getRootAlpha()) {
                n nVar3 = this.c;
                nVar3.f6436f.eraseColor(0);
                Canvas canvas2 = new Canvas(nVar3.f6436f);
                m mVar = nVar3.f6433b;
                mVar.a(mVar.f6425g, m.f6419p, canvas2, iMin, iMin2);
                n nVar4 = this.c;
                nVar4.f6437g = nVar4.c;
                nVar4.f6438h = nVar4.f6434d;
                nVar4.f6439i = nVar4.f6433b.getRootAlpha();
                nVar4.j = nVar4.f6435e;
                nVar4.k = false;
            }
        } else {
            n nVar5 = this.c;
            nVar5.f6436f.eraseColor(0);
            Canvas canvas3 = new Canvas(nVar5.f6436f);
            m mVar2 = nVar5.f6433b;
            mVar2.a(mVar2.f6425g, m.f6419p, canvas3, iMin, iMin2);
        }
        n nVar6 = this.c;
        if (nVar6.f6433b.getRootAlpha() >= 255 && colorFilter == null) {
            paint = null;
        } else {
            if (nVar6.f6440l == null) {
                Paint paint2 = new Paint();
                nVar6.f6440l = paint2;
                paint2.setFilterBitmap(true);
            }
            nVar6.f6440l.setAlpha(nVar6.f6433b.getRootAlpha());
            nVar6.f6440l.setColorFilter(colorFilter);
            paint = nVar6.f6440l;
        }
        canvas.drawBitmap(nVar6.f6436f, (Rect) null, rect, paint);
        canvas.restoreToCount(iSave);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        Drawable drawable = (Drawable) this.f6399b;
        return drawable != null ? drawable.getAlpha() : this.c.f6433b.getRootAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getChangingConfigurations() {
        Drawable drawable = (Drawable) this.f6399b;
        return drawable != null ? drawable.getChangingConfigurations() : super.getChangingConfigurations() | this.c.getChangingConfigurations();
    }

    @Override // android.graphics.drawable.Drawable
    public final ColorFilter getColorFilter() {
        Drawable drawable = (Drawable) this.f6399b;
        return drawable != null ? drawable.getColorFilter() : this.f6443e;
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        if (((Drawable) this.f6399b) != null) {
            return new o(((Drawable) this.f6399b).getConstantState());
        }
        this.c.f6432a = getChangingConfigurations();
        return this.c;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        Drawable drawable = (Drawable) this.f6399b;
        return drawable != null ? drawable.getIntrinsicHeight() : (int) this.c.f6433b.f6427i;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        Drawable drawable = (Drawable) this.f6399b;
        return drawable != null ? drawable.getIntrinsicWidth() : (int) this.c.f6433b.f6426h;
    }

    @Override // Z0.g, android.graphics.drawable.Drawable
    public final int getOpacity() {
        Drawable drawable = (Drawable) this.f6399b;
        if (drawable != null) {
            return drawable.getOpacity();
        }
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet) throws XmlPullParserException, IOException {
        Drawable drawable = (Drawable) this.f6399b;
        if (drawable != null) {
            drawable.inflate(resources, xmlPullParser, attributeSet);
        } else {
            inflate(resources, xmlPullParser, attributeSet, null);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void invalidateSelf() {
        Drawable drawable = (Drawable) this.f6399b;
        if (drawable != null) {
            drawable.invalidateSelf();
        } else {
            super.invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isAutoMirrored() {
        Drawable drawable = (Drawable) this.f6399b;
        return drawable != null ? drawable.isAutoMirrored() : this.c.f6435e;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        Drawable drawable = (Drawable) this.f6399b;
        if (drawable != null) {
            return drawable.isStateful();
        }
        if (super.isStateful()) {
            return true;
        }
        n nVar = this.c;
        if (nVar == null) {
            return false;
        }
        m mVar = nVar.f6433b;
        if (mVar.f6430n == null) {
            mVar.f6430n = Boolean.valueOf(mVar.f6425g.a());
        }
        if (mVar.f6430n.booleanValue()) {
            return true;
        }
        ColorStateList colorStateList = this.c.c;
        return colorStateList != null && colorStateList.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable mutate() {
        Drawable drawable = (Drawable) this.f6399b;
        if (drawable != null) {
            drawable.mutate();
            return this;
        }
        if (!this.f6444f && super.mutate() == this) {
            n nVar = this.c;
            n nVar2 = new n();
            nVar2.c = null;
            nVar2.f6434d = k;
            if (nVar != null) {
                nVar2.f6432a = nVar.f6432a;
                m mVar = new m(nVar.f6433b);
                nVar2.f6433b = mVar;
                if (nVar.f6433b.f6423e != null) {
                    mVar.f6423e = new Paint(nVar.f6433b.f6423e);
                }
                if (nVar.f6433b.f6422d != null) {
                    nVar2.f6433b.f6422d = new Paint(nVar.f6433b.f6422d);
                }
                nVar2.c = nVar.c;
                nVar2.f6434d = nVar.f6434d;
                nVar2.f6435e = nVar.f6435e;
            }
            this.c = nVar2;
            this.f6444f = true;
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        Drawable drawable = (Drawable) this.f6399b;
        if (drawable != null) {
            drawable.setBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onStateChange(int[] iArr) {
        boolean z10;
        PorterDuff.Mode mode;
        Drawable drawable = (Drawable) this.f6399b;
        if (drawable != null) {
            return drawable.setState(iArr);
        }
        n nVar = this.c;
        ColorStateList colorStateList = nVar.c;
        if (colorStateList == null || (mode = nVar.f6434d) == null) {
            z10 = false;
        } else {
            this.f6442d = a(colorStateList, mode);
            invalidateSelf();
            z10 = true;
        }
        m mVar = nVar.f6433b;
        if (mVar.f6430n == null) {
            mVar.f6430n = Boolean.valueOf(mVar.f6425g.a());
        }
        if (mVar.f6430n.booleanValue()) {
            boolean zB = nVar.f6433b.f6425g.b(iArr);
            nVar.k |= zB;
            if (zB) {
                invalidateSelf();
                return true;
            }
        }
        return z10;
    }

    @Override // android.graphics.drawable.Drawable
    public final void scheduleSelf(Runnable runnable, long j) {
        Drawable drawable = (Drawable) this.f6399b;
        if (drawable != null) {
            drawable.scheduleSelf(runnable, j);
        } else {
            super.scheduleSelf(runnable, j);
        }
    }

    @Override // Z0.g, android.graphics.drawable.Drawable
    public final void setAlpha(int i3) {
        Drawable drawable = (Drawable) this.f6399b;
        if (drawable != null) {
            drawable.setAlpha(i3);
        } else if (this.c.f6433b.getRootAlpha() != i3) {
            this.c.f6433b.setRootAlpha(i3);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAutoMirrored(boolean z10) {
        Drawable drawable = (Drawable) this.f6399b;
        if (drawable != null) {
            drawable.setAutoMirrored(z10);
        } else {
            this.c.f6435e = z10;
        }
    }

    @Override // Z0.g, android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        Drawable drawable = (Drawable) this.f6399b;
        if (drawable != null) {
            drawable.setColorFilter(colorFilter);
        } else {
            this.f6443e = colorFilter;
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTint(int i3) {
        Drawable drawable = (Drawable) this.f6399b;
        if (drawable != null) {
            J.c.V(drawable, i3);
        } else {
            setTintList(ColorStateList.valueOf(i3));
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintList(ColorStateList colorStateList) {
        Drawable drawable = (Drawable) this.f6399b;
        if (drawable != null) {
            drawable.setTintList(colorStateList);
            return;
        }
        n nVar = this.c;
        if (nVar.c != colorStateList) {
            nVar.c = colorStateList;
            this.f6442d = a(colorStateList, nVar.f6434d);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintMode(PorterDuff.Mode mode) {
        Drawable drawable = (Drawable) this.f6399b;
        if (drawable != null) {
            drawable.setTintMode(mode);
            return;
        }
        n nVar = this.c;
        if (nVar.f6434d != mode) {
            nVar.f6434d = mode;
            this.f6442d = a(nVar.c, mode);
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setVisible(boolean z10, boolean z11) {
        Drawable drawable = (Drawable) this.f6399b;
        return drawable != null ? drawable.setVisible(z10, z11) : super.setVisible(z10, z11);
    }

    @Override // android.graphics.drawable.Drawable
    public final void unscheduleSelf(Runnable runnable) {
        Drawable drawable = (Drawable) this.f6399b;
        if (drawable != null) {
            drawable.unscheduleSelf(runnable);
        } else {
            super.unscheduleSelf(runnable);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        int i3;
        char c;
        int i10;
        Paint.Cap cap;
        Paint.Join join;
        Drawable drawable = (Drawable) this.f6399b;
        if (drawable != null) {
            drawable.inflate(resources, xmlPullParser, attributeSet, theme);
            return;
        }
        n nVar = this.c;
        nVar.f6433b = new m();
        TypedArray typedArrayF = p081g0.b.f(resources, theme, attributeSet, a.f6384a);
        n nVar2 = this.c;
        m mVar = nVar2.f6433b;
        int i11 = !p081g0.b.c(xmlPullParser, "tintMode") ? -1 : typedArrayF.getInt(6, -1);
        PorterDuff.Mode mode = PorterDuff.Mode.SRC_IN;
        if (i11 == 3) {
            mode = PorterDuff.Mode.SRC_OVER;
        } else if (i11 != 5) {
            if (i11 != 9) {
                switch (i11) {
                    case 14:
                        mode = PorterDuff.Mode.MULTIPLY;
                        break;
                    case 15:
                        mode = PorterDuff.Mode.SCREEN;
                        break;
                    case 16:
                        mode = PorterDuff.Mode.ADD;
                        break;
                }
            } else {
                mode = PorterDuff.Mode.SRC_ATOP;
            }
        }
        nVar2.f6434d = mode;
        ColorStateList colorStateListA = null;
        int i12 = 1;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "tint") != null) {
            TypedValue typedValue = new TypedValue();
            typedArrayF.getValue(1, typedValue);
            int i13 = typedValue.type;
            if (i13 == 2) {
                throw new UnsupportedOperationException("Failed to resolve attribute at index 1: " + typedValue);
            }
            if (i13 >= 28 && i13 <= 31) {
                colorStateListA = ColorStateList.valueOf(typedValue.data);
            } else {
                Resources resources2 = typedArrayF.getResources();
                int resourceId = typedArrayF.getResourceId(1, 0);
                ThreadLocal threadLocal = p081g0.c.f30429a;
                try {
                    colorStateListA = p081g0.c.a(resources2, resources2.getXml(resourceId), theme);
                } catch (Exception e10) {
                    Log.e("CSLCompat", "Failed to inflate ColorStateList.", e10);
                }
            }
        }
        ColorStateList colorStateList = colorStateListA;
        if (colorStateList != null) {
            nVar2.c = colorStateList;
        }
        boolean z10 = nVar2.f6435e;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "autoMirrored") != null) {
            z10 = typedArrayF.getBoolean(5, z10);
        }
        nVar2.f6435e = z10;
        float f10 = mVar.j;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "viewportWidth") != null) {
            f10 = typedArrayF.getFloat(7, f10);
        }
        mVar.j = f10;
        float f11 = mVar.k;
        if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "viewportHeight") != null) {
            f11 = typedArrayF.getFloat(8, f11);
        }
        mVar.k = f11;
        if (mVar.j <= CropImageView.DEFAULT_ASPECT_RATIO) {
            throw new XmlPullParserException(typedArrayF.getPositionDescription() + "<vector> tag requires viewportWidth > 0");
        }
        if (f11 > CropImageView.DEFAULT_ASPECT_RATIO) {
            mVar.f6426h = typedArrayF.getDimension(3, mVar.f6426h);
            float dimension = typedArrayF.getDimension(2, mVar.f6427i);
            mVar.f6427i = dimension;
            if (mVar.f6426h <= CropImageView.DEFAULT_ASPECT_RATIO) {
                throw new XmlPullParserException(typedArrayF.getPositionDescription() + "<vector> tag requires width > 0");
            }
            if (dimension > CropImageView.DEFAULT_ASPECT_RATIO) {
                float alpha = mVar.getAlpha();
                if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "alpha") != null) {
                    alpha = typedArrayF.getFloat(4, alpha);
                }
                mVar.setAlpha(alpha);
                String string = typedArrayF.getString(0);
                if (string != null) {
                    mVar.f6429m = string;
                    mVar.f6431o.put(string, mVar);
                }
                typedArrayF.recycle();
                nVar.f6432a = getChangingConfigurations();
                nVar.k = true;
                n nVar3 = this.c;
                m mVar2 = nVar3.f6433b;
                ArrayDeque arrayDeque = new ArrayDeque();
                j jVar = mVar2.f6425g;
                androidx.collection.f fVar = mVar2.f6431o;
                arrayDeque.push(jVar);
                int eventType = xmlPullParser.getEventType();
                int depth = xmlPullParser.getDepth() + 1;
                boolean z11 = true;
                while (eventType != i12 && (xmlPullParser.getDepth() >= depth || eventType != 3)) {
                    if (eventType == 2) {
                        String name = xmlPullParser.getName();
                        j jVar2 = (j) arrayDeque.peek();
                        if (jVar2 != null) {
                            ArrayList arrayList = jVar2.f6410b;
                            i3 = depth;
                            if ("path".equals(name)) {
                                i iVar = new i();
                                iVar.f6401e = CropImageView.DEFAULT_ASPECT_RATIO;
                                iVar.f6403g = 1.0f;
                                iVar.f6404h = 1.0f;
                                iVar.f6405i = CropImageView.DEFAULT_ASPECT_RATIO;
                                iVar.j = 1.0f;
                                iVar.k = CropImageView.DEFAULT_ASPECT_RATIO;
                                Paint.Cap cap2 = Paint.Cap.BUTT;
                                iVar.f6406l = cap2;
                                Paint.Join join2 = Paint.Join.MITER;
                                iVar.f6407m = join2;
                                iVar.f6408n = 4.0f;
                                TypedArray typedArrayF2 = p081g0.b.f(resources, theme, attributeSet, a.c);
                                if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "pathData") != null) {
                                    String string2 = typedArrayF2.getString(0);
                                    if (string2 != null) {
                                        iVar.f6418b = string2;
                                    }
                                    String string3 = typedArrayF2.getString(2);
                                    if (string3 != null) {
                                        iVar.f6417a = com.bumptech.glide.e.n(string3);
                                    }
                                    iVar.f6402f = p081g0.b.b(typedArrayF2, xmlPullParser, theme, "fillColor", 1);
                                    float f12 = iVar.f6404h;
                                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "fillAlpha") != null) {
                                        f12 = typedArrayF2.getFloat(12, f12);
                                    }
                                    iVar.f6404h = f12;
                                    int i14 = xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeLineCap") != null ? typedArrayF2.getInt(8, -1) : -1;
                                    Paint.Cap cap3 = iVar.f6406l;
                                    if (i14 == 0) {
                                        cap = cap2;
                                    } else if (i14 != 1) {
                                        cap = i14 != 2 ? cap3 : Paint.Cap.SQUARE;
                                    } else {
                                        cap = Paint.Cap.ROUND;
                                    }
                                    iVar.f6406l = cap;
                                    int i15 = xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeLineJoin") != null ? typedArrayF2.getInt(9, -1) : -1;
                                    Paint.Join join3 = iVar.f6407m;
                                    if (i15 == 0) {
                                        join = join2;
                                    } else if (i15 != 1) {
                                        join = i15 != 2 ? join3 : Paint.Join.BEVEL;
                                    } else {
                                        join = Paint.Join.ROUND;
                                    }
                                    iVar.f6407m = join;
                                    float f13 = iVar.f6408n;
                                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeMiterLimit") != null) {
                                        f13 = typedArrayF2.getFloat(10, f13);
                                    }
                                    iVar.f6408n = f13;
                                    iVar.f6400d = p081g0.b.b(typedArrayF2, xmlPullParser, theme, "strokeColor", 3);
                                    float f14 = iVar.f6403g;
                                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeAlpha") != null) {
                                        f14 = typedArrayF2.getFloat(11, f14);
                                    }
                                    iVar.f6403g = f14;
                                    float f15 = iVar.f6401e;
                                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "strokeWidth") != null) {
                                        f15 = typedArrayF2.getFloat(4, f15);
                                    }
                                    iVar.f6401e = f15;
                                    float f16 = iVar.j;
                                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "trimPathEnd") != null) {
                                        f16 = typedArrayF2.getFloat(6, f16);
                                    }
                                    iVar.j = f16;
                                    float f17 = iVar.k;
                                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "trimPathOffset") != null) {
                                        f17 = typedArrayF2.getFloat(7, f17);
                                    }
                                    iVar.k = f17;
                                    float f18 = iVar.f6405i;
                                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "trimPathStart") != null) {
                                        f18 = typedArrayF2.getFloat(5, f18);
                                    }
                                    iVar.f6405i = f18;
                                    int i16 = iVar.c;
                                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "fillType") != null) {
                                        i16 = typedArrayF2.getInt(13, i16);
                                    }
                                    iVar.c = i16;
                                }
                                typedArrayF2.recycle();
                                arrayList.add(iVar);
                                if (iVar.getPathName() != null) {
                                    fVar.put(iVar.getPathName(), iVar);
                                }
                                nVar3.f6432a = nVar3.f6432a;
                                z11 = false;
                            } else {
                                c = '\b';
                                if ("clip-path".equals(name)) {
                                    h hVar = new h();
                                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "pathData") != null) {
                                        TypedArray typedArrayF3 = p081g0.b.f(resources, theme, attributeSet, a.f6386d);
                                        String string4 = typedArrayF3.getString(0);
                                        if (string4 != null) {
                                            hVar.f6418b = string4;
                                        }
                                        String string5 = typedArrayF3.getString(1);
                                        if (string5 != null) {
                                            hVar.f6417a = com.bumptech.glide.e.n(string5);
                                        }
                                        hVar.c = !p081g0.b.c(xmlPullParser, "fillType") ? 0 : typedArrayF3.getInt(2, 0);
                                        typedArrayF3.recycle();
                                    }
                                    arrayList.add(hVar);
                                    if (hVar.getPathName() != null) {
                                        fVar.put(hVar.getPathName(), hVar);
                                    }
                                    nVar3.f6432a = nVar3.f6432a;
                                } else if ("group".equals(name)) {
                                    j jVar3 = new j();
                                    TypedArray typedArrayF4 = p081g0.b.f(resources, theme, attributeSet, a.f6385b);
                                    float f19 = jVar3.c;
                                    if (p081g0.b.c(xmlPullParser, "rotation")) {
                                        f19 = typedArrayF4.getFloat(5, f19);
                                    }
                                    jVar3.c = f19;
                                    jVar3.f6411d = typedArrayF4.getFloat(1, jVar3.f6411d);
                                    jVar3.f6412e = typedArrayF4.getFloat(2, jVar3.f6412e);
                                    float f20 = jVar3.f6413f;
                                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", ViewProps.SCALE_X) != null) {
                                        f20 = typedArrayF4.getFloat(3, f20);
                                    }
                                    jVar3.f6413f = f20;
                                    float f21 = jVar3.f6414g;
                                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", ViewProps.SCALE_Y) != null) {
                                        f21 = typedArrayF4.getFloat(4, f21);
                                    }
                                    jVar3.f6414g = f21;
                                    float f22 = jVar3.f6415h;
                                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", ViewProps.TRANSLATE_X) != null) {
                                        f22 = typedArrayF4.getFloat(6, f22);
                                    }
                                    jVar3.f6415h = f22;
                                    float f23 = jVar3.f6416i;
                                    if (xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", ViewProps.TRANSLATE_Y) != null) {
                                        f23 = typedArrayF4.getFloat(7, f23);
                                    }
                                    jVar3.f6416i = f23;
                                    String string6 = typedArrayF4.getString(0);
                                    if (string6 != null) {
                                        jVar3.k = string6;
                                    }
                                    jVar3.c();
                                    typedArrayF4.recycle();
                                    arrayList.add(jVar3);
                                    arrayDeque.push(jVar3);
                                    if (jVar3.getGroupName() != null) {
                                        fVar.put(jVar3.getGroupName(), jVar3);
                                    }
                                    nVar3.f6432a = nVar3.f6432a;
                                }
                            }
                            i10 = 1;
                        } else {
                            i3 = depth;
                        }
                        c = '\b';
                        i10 = 1;
                    } else {
                        i3 = depth;
                        c = '\b';
                        i10 = 1;
                        if (eventType == 3 && "group".equals(xmlPullParser.getName())) {
                            arrayDeque.pop();
                        }
                    }
                    eventType = xmlPullParser.next();
                    i12 = i10;
                    depth = i3;
                }
                if (!z11) {
                    this.f6442d = a(nVar.c, nVar.f6434d);
                    return;
                }
                throw new XmlPullParserException("no path defined");
            }
            throw new XmlPullParserException(typedArrayF.getPositionDescription() + "<vector> tag requires height > 0");
        }
        throw new XmlPullParserException(typedArrayF.getPositionDescription() + "<vector> tag requires viewportHeight > 0");
    }

    public p(n nVar) {
        super(0);
        this.f6445g = true;
        this.f6446h = new float[9];
        this.f6447i = new Matrix();
        this.j = new Rect();
        this.c = nVar;
        this.f6442d = a(nVar.c, nVar.f6434d);
    }
}
