package androidx.constraintlayout.utils.widget;

import Z.b;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.ColorMatrix;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.util.AttributeSet;
import android.view.ViewOutlineProvider;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import com.yalantis.ucrop.view.CropImageView;
import kotlin.reflect.full.a;
import p001a0.q;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class ImageFilterView extends AppCompatImageView {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b f12614a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f12615b;
    public Drawable c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Drawable f12616d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f12617e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f12618f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f12619g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Path f12620h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ViewOutlineProvider f12621i;
    public RectF j;
    public final Drawable[] k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public LayerDrawable f12622l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public float f12623m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f12624n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public float f12625o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public float f12626p;

    public ImageFilterView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        b bVar = new b();
        bVar.f6378a = new float[20];
        bVar.f6379b = new ColorMatrix();
        bVar.c = new ColorMatrix();
        bVar.f6380d = 1.0f;
        bVar.f6381e = 1.0f;
        bVar.f6382f = 1.0f;
        bVar.f6383g = 1.0f;
        this.f12614a = bVar;
        this.f12615b = true;
        this.c = null;
        this.f12616d = null;
        this.f12617e = CropImageView.DEFAULT_ASPECT_RATIO;
        this.f12618f = CropImageView.DEFAULT_ASPECT_RATIO;
        this.f12619g = Float.NaN;
        Drawable[] drawableArr = new Drawable[2];
        this.k = drawableArr;
        this.f12623m = Float.NaN;
        this.f12624n = Float.NaN;
        this.f12625o = Float.NaN;
        this.f12626p = Float.NaN;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, q.f7093e);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            this.c = typedArrayObtainStyledAttributes.getDrawable(0);
            for (int i3 = 0; i3 < indexCount; i3++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i3);
                if (index == 4) {
                    this.f12617e = typedArrayObtainStyledAttributes.getFloat(index, CropImageView.DEFAULT_ASPECT_RATIO);
                } else if (index == 13) {
                    setWarmth(typedArrayObtainStyledAttributes.getFloat(index, CropImageView.DEFAULT_ASPECT_RATIO));
                } else if (index == 12) {
                    setSaturation(typedArrayObtainStyledAttributes.getFloat(index, CropImageView.DEFAULT_ASPECT_RATIO));
                } else if (index == 3) {
                    setContrast(typedArrayObtainStyledAttributes.getFloat(index, CropImageView.DEFAULT_ASPECT_RATIO));
                } else if (index == 2) {
                    setBrightness(typedArrayObtainStyledAttributes.getFloat(index, CropImageView.DEFAULT_ASPECT_RATIO));
                } else if (index == 10) {
                    setRound(typedArrayObtainStyledAttributes.getDimension(index, CropImageView.DEFAULT_ASPECT_RATIO));
                } else if (index == 11) {
                    setRoundPercent(typedArrayObtainStyledAttributes.getFloat(index, CropImageView.DEFAULT_ASPECT_RATIO));
                } else if (index == 9) {
                    setOverlay(typedArrayObtainStyledAttributes.getBoolean(index, this.f12615b));
                } else if (index == 5) {
                    setImagePanX(typedArrayObtainStyledAttributes.getFloat(index, this.f12623m));
                } else if (index == 6) {
                    setImagePanY(typedArrayObtainStyledAttributes.getFloat(index, this.f12624n));
                } else if (index == 7) {
                    setImageRotate(typedArrayObtainStyledAttributes.getFloat(index, this.f12626p));
                } else if (index == 8) {
                    setImageZoom(typedArrayObtainStyledAttributes.getFloat(index, this.f12625o));
                }
            }
            typedArrayObtainStyledAttributes.recycle();
            Drawable drawable = getDrawable();
            this.f12616d = drawable;
            if (this.c == null || drawable == null) {
                Drawable drawable2 = getDrawable();
                this.f12616d = drawable2;
                if (drawable2 != null) {
                    Drawable drawableMutate = drawable2.mutate();
                    this.f12616d = drawableMutate;
                    drawableArr[0] = drawableMutate;
                    return;
                }
                return;
            }
            Drawable drawableMutate2 = getDrawable().mutate();
            this.f12616d = drawableMutate2;
            drawableArr[0] = drawableMutate2;
            drawableArr[1] = this.c.mutate();
            LayerDrawable layerDrawable = new LayerDrawable(drawableArr);
            this.f12622l = layerDrawable;
            layerDrawable.getDrawable(1).setAlpha((int) (this.f12617e * 255.0f));
            if (!this.f12615b) {
                this.f12622l.getDrawable(0).setAlpha((int) ((1.0f - this.f12617e) * 255.0f));
            }
            super.setImageDrawable(this.f12622l);
        }
    }

    private void setOverlay(boolean z10) {
        this.f12615b = z10;
    }

    public final void c() {
        if (Float.isNaN(this.f12623m) && Float.isNaN(this.f12624n) && Float.isNaN(this.f12625o) && Float.isNaN(this.f12626p)) {
            return;
        }
        boolean zIsNaN = Float.isNaN(this.f12623m);
        float f10 = CropImageView.DEFAULT_ASPECT_RATIO;
        float f11 = zIsNaN ? 0.0f : this.f12623m;
        float f12 = Float.isNaN(this.f12624n) ? 0.0f : this.f12624n;
        float f13 = Float.isNaN(this.f12625o) ? 1.0f : this.f12625o;
        if (!Float.isNaN(this.f12626p)) {
            f10 = this.f12626p;
        }
        Matrix matrix = new Matrix();
        matrix.reset();
        float intrinsicWidth = getDrawable().getIntrinsicWidth();
        float intrinsicHeight = getDrawable().getIntrinsicHeight();
        float width = getWidth();
        float height = getHeight();
        float f14 = f13 * (intrinsicWidth * height < intrinsicHeight * width ? width / intrinsicWidth : height / intrinsicHeight);
        matrix.postScale(f14, f14);
        float f15 = intrinsicWidth * f14;
        float f16 = f14 * intrinsicHeight;
        matrix.postTranslate(((((width - f15) * f11) + width) - f15) * 0.5f, ((((height - f16) * f12) + height) - f16) * 0.5f);
        matrix.postRotate(f10, width / 2.0f, height / 2.0f);
        setImageMatrix(matrix);
        setScaleType(ImageView.ScaleType.MATRIX);
    }

    public final void d() {
        if (Float.isNaN(this.f12623m) && Float.isNaN(this.f12624n) && Float.isNaN(this.f12625o) && Float.isNaN(this.f12626p)) {
            setScaleType(ImageView.ScaleType.FIT_CENTER);
        } else {
            c();
        }
    }

    public float getBrightness() {
        return this.f12614a.f6380d;
    }

    public float getContrast() {
        return this.f12614a.f6382f;
    }

    public float getCrossfade() {
        return this.f12617e;
    }

    public float getImagePanX() {
        return this.f12623m;
    }

    public float getImagePanY() {
        return this.f12624n;
    }

    public float getImageRotate() {
        return this.f12626p;
    }

    public float getImageZoom() {
        return this.f12625o;
    }

    public float getRound() {
        return this.f12619g;
    }

    public float getRoundPercent() {
        return this.f12618f;
    }

    public float getSaturation() {
        return this.f12614a.f6381e;
    }

    public float getWarmth() {
        return this.f12614a.f6383g;
    }

    @Override // android.view.View
    public final void layout(int i3, int i10, int i11, int i12) {
        super.layout(i3, i10, i11, i12);
        c();
    }

    public void setAltImageDrawable(Drawable drawable) {
        Drawable drawableMutate = drawable.mutate();
        this.c = drawableMutate;
        Drawable drawable2 = this.f12616d;
        Drawable[] drawableArr = this.k;
        drawableArr[0] = drawable2;
        drawableArr[1] = drawableMutate;
        LayerDrawable layerDrawable = new LayerDrawable(drawableArr);
        this.f12622l = layerDrawable;
        super.setImageDrawable(layerDrawable);
        setCrossfade(this.f12617e);
    }

    public void setAltImageResource(int i3) {
        Drawable drawableV = a.v(i3, getContext());
        this.c = drawableV;
        setAltImageDrawable(drawableV);
    }

    public void setBrightness(float f10) {
        b bVar = this.f12614a;
        bVar.f6380d = f10;
        bVar.a(this);
    }

    public void setContrast(float f10) {
        b bVar = this.f12614a;
        bVar.f6382f = f10;
        bVar.a(this);
    }

    public void setCrossfade(float f10) {
        this.f12617e = f10;
        if (this.k != null) {
            if (!this.f12615b) {
                this.f12622l.getDrawable(0).setAlpha((int) ((1.0f - this.f12617e) * 255.0f));
            }
            this.f12622l.getDrawable(1).setAlpha((int) (this.f12617e * 255.0f));
            super.setImageDrawable(this.f12622l);
        }
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        if (this.c == null || drawable == null) {
            super.setImageDrawable(drawable);
            return;
        }
        Drawable drawableMutate = drawable.mutate();
        this.f12616d = drawableMutate;
        Drawable[] drawableArr = this.k;
        drawableArr[0] = drawableMutate;
        drawableArr[1] = this.c;
        LayerDrawable layerDrawable = new LayerDrawable(drawableArr);
        this.f12622l = layerDrawable;
        super.setImageDrawable(layerDrawable);
        setCrossfade(this.f12617e);
    }

    public void setImagePanX(float f10) {
        this.f12623m = f10;
        d();
    }

    public void setImagePanY(float f10) {
        this.f12624n = f10;
        d();
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageResource(int i3) {
        if (this.c == null) {
            super.setImageResource(i3);
            return;
        }
        Drawable drawableMutate = a.v(i3, getContext()).mutate();
        this.f12616d = drawableMutate;
        Drawable[] drawableArr = this.k;
        drawableArr[0] = drawableMutate;
        drawableArr[1] = this.c;
        LayerDrawable layerDrawable = new LayerDrawable(drawableArr);
        this.f12622l = layerDrawable;
        super.setImageDrawable(layerDrawable);
        setCrossfade(this.f12617e);
    }

    public void setImageRotate(float f10) {
        this.f12626p = f10;
        d();
    }

    public void setImageZoom(float f10) {
        this.f12625o = f10;
        d();
    }

    public void setRound(float f10) {
        if (Float.isNaN(f10)) {
            this.f12619g = f10;
            float f11 = this.f12618f;
            this.f12618f = -1.0f;
            setRoundPercent(f11);
            return;
        }
        boolean z10 = this.f12619g != f10;
        this.f12619g = f10;
        if (f10 != CropImageView.DEFAULT_ASPECT_RATIO) {
            if (this.f12620h == null) {
                this.f12620h = new Path();
            }
            if (this.j == null) {
                this.j = new RectF();
            }
            if (this.f12621i == null) {
                Z.a aVar = new Z.a(1, this);
                this.f12621i = aVar;
                setOutlineProvider(aVar);
            }
            setClipToOutline(true);
            this.j.set(CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, getWidth(), getHeight());
            this.f12620h.reset();
            Path path = this.f12620h;
            RectF rectF = this.j;
            float f12 = this.f12619g;
            path.addRoundRect(rectF, f12, f12, Path.Direction.CW);
        } else {
            setClipToOutline(false);
        }
        if (z10) {
            invalidateOutline();
        }
    }

    public void setRoundPercent(float f10) {
        boolean z10 = this.f12618f != f10;
        this.f12618f = f10;
        if (f10 != CropImageView.DEFAULT_ASPECT_RATIO) {
            if (this.f12620h == null) {
                this.f12620h = new Path();
            }
            if (this.j == null) {
                this.j = new RectF();
            }
            if (this.f12621i == null) {
                Z.a aVar = new Z.a(0, this);
                this.f12621i = aVar;
                setOutlineProvider(aVar);
            }
            setClipToOutline(true);
            int width = getWidth();
            int height = getHeight();
            float fMin = (Math.min(width, height) * this.f12618f) / 2.0f;
            this.j.set(CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, width, height);
            this.f12620h.reset();
            this.f12620h.addRoundRect(this.j, fMin, fMin, Path.Direction.CW);
        } else {
            setClipToOutline(false);
        }
        if (z10) {
            invalidateOutline();
        }
    }

    public void setSaturation(float f10) {
        b bVar = this.f12614a;
        bVar.f6381e = f10;
        bVar.a(this);
    }

    public void setWarmth(float f10) {
        b bVar = this.f12614a;
        bVar.f6383g = f10;
        bVar.a(this);
    }
}
