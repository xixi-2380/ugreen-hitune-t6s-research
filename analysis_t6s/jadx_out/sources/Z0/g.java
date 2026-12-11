package Z0;

import android.content.res.Resources;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.Region;
import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class g extends Drawable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6398a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f6399b;

    public g(int i3) {
        this.f6398a = i3;
        switch (i3) {
            case 1:
                Paint paint = new Paint();
                this.f6399b = paint;
                paint.setStyle(Paint.Style.FILL);
                paint.setAntiAlias(true);
                paint.setColor(-5592406);
                break;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void applyTheme(Resources.Theme theme) {
        switch (this.f6398a) {
            case 0:
                Drawable drawable = (Drawable) this.f6399b;
                if (drawable != null) {
                    drawable.applyTheme(theme);
                }
                break;
            default:
                super.applyTheme(theme);
                break;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void clearColorFilter() {
        switch (this.f6398a) {
            case 0:
                Drawable drawable = (Drawable) this.f6399b;
                if (drawable == null) {
                    super.clearColorFilter();
                } else {
                    drawable.clearColorFilter();
                }
                break;
            default:
                super.clearColorFilter();
                break;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable getCurrent() {
        switch (this.f6398a) {
            case 0:
                Drawable drawable = (Drawable) this.f6399b;
                return drawable != null ? drawable.getCurrent() : super.getCurrent();
            default:
                return super.getCurrent();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getMinimumHeight() {
        switch (this.f6398a) {
            case 0:
                Drawable drawable = (Drawable) this.f6399b;
                return drawable != null ? drawable.getMinimumHeight() : super.getMinimumHeight();
            default:
                return super.getMinimumHeight();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getMinimumWidth() {
        switch (this.f6398a) {
            case 0:
                Drawable drawable = (Drawable) this.f6399b;
                return drawable != null ? drawable.getMinimumWidth() : super.getMinimumWidth();
            default:
                return super.getMinimumWidth();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean getPadding(Rect rect) {
        switch (this.f6398a) {
            case 0:
                Drawable drawable = (Drawable) this.f6399b;
                return drawable != null ? drawable.getPadding(rect) : super.getPadding(rect);
            default:
                return super.getPadding(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int[] getState() {
        switch (this.f6398a) {
            case 0:
                Drawable drawable = (Drawable) this.f6399b;
                return drawable != null ? drawable.getState() : super.getState();
            default:
                return super.getState();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public Region getTransparentRegion() {
        switch (this.f6398a) {
            case 0:
                Drawable drawable = (Drawable) this.f6399b;
                return drawable != null ? drawable.getTransparentRegion() : super.getTransparentRegion();
            default:
                return super.getTransparentRegion();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void jumpToCurrentState() {
        switch (this.f6398a) {
            case 0:
                Drawable drawable = (Drawable) this.f6399b;
                if (drawable != null) {
                    drawable.jumpToCurrentState();
                }
                break;
            default:
                super.jumpToCurrentState();
                break;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onLevelChange(int i3) {
        switch (this.f6398a) {
            case 0:
                Drawable drawable = (Drawable) this.f6399b;
                return drawable != null ? drawable.setLevel(i3) : super.onLevelChange(i3);
            default:
                return super.onLevelChange(i3);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i3) {
        ((Paint) this.f6399b).setAlpha(i3);
    }

    @Override // android.graphics.drawable.Drawable
    public void setChangingConfigurations(int i3) {
        switch (this.f6398a) {
            case 0:
                Drawable drawable = (Drawable) this.f6399b;
                if (drawable == null) {
                    super.setChangingConfigurations(i3);
                } else {
                    drawable.setChangingConfigurations(i3);
                }
                break;
            default:
                super.setChangingConfigurations(i3);
                break;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        ((Paint) this.f6399b).setColorFilter(colorFilter);
    }

    @Override // android.graphics.drawable.Drawable
    public void setFilterBitmap(boolean z10) {
        switch (this.f6398a) {
            case 0:
                Drawable drawable = (Drawable) this.f6399b;
                if (drawable != null) {
                    drawable.setFilterBitmap(z10);
                }
                break;
            default:
                super.setFilterBitmap(z10);
                break;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setHotspot(float f10, float f11) {
        switch (this.f6398a) {
            case 0:
                Drawable drawable = (Drawable) this.f6399b;
                if (drawable != null) {
                    drawable.setHotspot(f10, f11);
                }
                break;
            default:
                super.setHotspot(f10, f11);
                break;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setHotspotBounds(int i3, int i10, int i11, int i12) {
        switch (this.f6398a) {
            case 0:
                Drawable drawable = (Drawable) this.f6399b;
                if (drawable != null) {
                    drawable.setHotspotBounds(i3, i10, i11, i12);
                }
                break;
            default:
                super.setHotspotBounds(i3, i10, i11, i12);
                break;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setState(int[] iArr) {
        switch (this.f6398a) {
            case 0:
                Drawable drawable = (Drawable) this.f6399b;
                return drawable != null ? drawable.setState(iArr) : super.setState(iArr);
            default:
                return super.setState(iArr);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(int i3, PorterDuff.Mode mode) {
        switch (this.f6398a) {
            case 0:
                Drawable drawable = (Drawable) this.f6399b;
                if (drawable == null) {
                    super.setColorFilter(i3, mode);
                } else {
                    drawable.setColorFilter(i3, mode);
                }
                break;
            default:
                super.setColorFilter(i3, mode);
                break;
        }
    }
}
