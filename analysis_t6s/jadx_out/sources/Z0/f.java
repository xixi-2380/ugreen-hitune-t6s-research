package Z0;

import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.animation.AnimatorSet;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.AnimatedVectorDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import java.io.IOException;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class f extends g implements Animatable {
    public final d c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Context f6394d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public J4.a f6395e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ArrayList f6396f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final c f6397g;

    public f(Context context, int i3) {
        super(0);
        this.f6395e = null;
        this.f6396f = null;
        this.f6397g = new c(this);
        this.f6394d = context;
        this.c = new d();
    }

    @Override // Z0.g, android.graphics.drawable.Drawable
    public final void applyTheme(Resources.Theme theme) {
        Drawable drawable = (Drawable) this.f6399b;
        if (drawable != null) {
            drawable.applyTheme(theme);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean canApplyTheme() {
        Drawable drawable = (Drawable) this.f6399b;
        if (drawable != null) {
            return drawable.canApplyTheme();
        }
        return false;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Drawable drawable = (Drawable) this.f6399b;
        if (drawable != null) {
            drawable.draw(canvas);
            return;
        }
        d dVar = this.c;
        dVar.f6391a.draw(canvas);
        if (dVar.f6392b.isStarted()) {
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getAlpha() {
        Drawable drawable = (Drawable) this.f6399b;
        return drawable != null ? drawable.getAlpha() : this.c.f6391a.getAlpha();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getChangingConfigurations() {
        Drawable drawable = (Drawable) this.f6399b;
        if (drawable != null) {
            return drawable.getChangingConfigurations();
        }
        int changingConfigurations = super.getChangingConfigurations();
        this.c.getClass();
        return changingConfigurations;
    }

    @Override // android.graphics.drawable.Drawable
    public final ColorFilter getColorFilter() {
        Drawable drawable = (Drawable) this.f6399b;
        return drawable != null ? drawable.getColorFilter() : this.c.f6391a.getColorFilter();
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        if (((Drawable) this.f6399b) != null) {
            return new X1.c(((Drawable) this.f6399b).getConstantState(), 1);
        }
        return null;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        Drawable drawable = (Drawable) this.f6399b;
        return drawable != null ? drawable.getIntrinsicHeight() : this.c.f6391a.getIntrinsicHeight();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        Drawable drawable = (Drawable) this.f6399b;
        return drawable != null ? drawable.getIntrinsicWidth() : this.c.f6391a.getIntrinsicWidth();
    }

    @Override // Z0.g, android.graphics.drawable.Drawable
    public final int getOpacity() {
        Drawable drawable = (Drawable) this.f6399b;
        return drawable != null ? drawable.getOpacity() : this.c.f6391a.getOpacity();
    }

    @Override // android.graphics.drawable.Drawable
    public final void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        d dVar;
        Drawable drawable = (Drawable) this.f6399b;
        if (drawable != null) {
            drawable.inflate(resources, xmlPullParser, attributeSet, theme);
            return;
        }
        int eventType = xmlPullParser.getEventType();
        int depth = xmlPullParser.getDepth() + 1;
        while (true) {
            dVar = this.c;
            if (eventType == 1 || (xmlPullParser.getDepth() < depth && eventType == 3)) {
                break;
            }
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                if ("animated-vector".equals(name)) {
                    TypedArray typedArrayF = p081g0.b.f(resources, theme, attributeSet, a.f6387e);
                    int resourceId = typedArrayF.getResourceId(0, 0);
                    if (resourceId != 0) {
                        p pVar = new p();
                        ThreadLocal threadLocal = p081g0.k.f30444a;
                        pVar.f6399b = resources.getDrawable(resourceId, theme);
                        pVar.f6445g = false;
                        pVar.setCallback(this.f6397g);
                        p pVar2 = dVar.f6391a;
                        if (pVar2 != null) {
                            pVar2.setCallback(null);
                        }
                        dVar.f6391a = pVar;
                    }
                    typedArrayF.recycle();
                } else if ("target".equals(name)) {
                    TypedArray typedArrayObtainAttributes = resources.obtainAttributes(attributeSet, a.f6388f);
                    String string = typedArrayObtainAttributes.getString(0);
                    int resourceId2 = typedArrayObtainAttributes.getResourceId(1, 0);
                    if (resourceId2 != 0) {
                        Context context = this.f6394d;
                        if (context == null) {
                            typedArrayObtainAttributes.recycle();
                            throw new IllegalStateException("Context can't be null when inflating animators");
                        }
                        Animator animatorLoadAnimator = AnimatorInflater.loadAnimator(context, resourceId2);
                        animatorLoadAnimator.setTarget(dVar.f6391a.c.f6433b.f6431o.get(string));
                        if (dVar.c == null) {
                            dVar.c = new ArrayList();
                            dVar.f6393d = new androidx.collection.f(0);
                        }
                        dVar.c.add(animatorLoadAnimator);
                        dVar.f6393d.put(animatorLoadAnimator, string);
                    }
                    typedArrayObtainAttributes.recycle();
                } else {
                    continue;
                }
            }
            eventType = xmlPullParser.next();
        }
        if (dVar.f6392b == null) {
            dVar.f6392b = new AnimatorSet();
        }
        dVar.f6392b.playTogether(dVar.c);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isAutoMirrored() {
        Drawable drawable = (Drawable) this.f6399b;
        return drawable != null ? drawable.isAutoMirrored() : this.c.f6391a.isAutoMirrored();
    }

    @Override // android.graphics.drawable.Animatable
    public final boolean isRunning() {
        Drawable drawable = (Drawable) this.f6399b;
        return drawable != null ? ((AnimatedVectorDrawable) drawable).isRunning() : this.c.f6392b.isRunning();
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean isStateful() {
        Drawable drawable = (Drawable) this.f6399b;
        return drawable != null ? drawable.isStateful() : this.c.f6391a.isStateful();
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable mutate() {
        Drawable drawable = (Drawable) this.f6399b;
        if (drawable != null) {
            drawable.mutate();
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        Drawable drawable = (Drawable) this.f6399b;
        if (drawable != null) {
            drawable.setBounds(rect);
        } else {
            this.c.f6391a.setBounds(rect);
        }
    }

    @Override // Z0.g, android.graphics.drawable.Drawable
    public final boolean onLevelChange(int i3) {
        Drawable drawable = (Drawable) this.f6399b;
        return drawable != null ? drawable.setLevel(i3) : this.c.f6391a.setLevel(i3);
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean onStateChange(int[] iArr) {
        Drawable drawable = (Drawable) this.f6399b;
        return drawable != null ? drawable.setState(iArr) : this.c.f6391a.setState(iArr);
    }

    @Override // Z0.g, android.graphics.drawable.Drawable
    public final void setAlpha(int i3) {
        Drawable drawable = (Drawable) this.f6399b;
        if (drawable != null) {
            drawable.setAlpha(i3);
        } else {
            this.c.f6391a.setAlpha(i3);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAutoMirrored(boolean z10) {
        Drawable drawable = (Drawable) this.f6399b;
        if (drawable != null) {
            drawable.setAutoMirrored(z10);
        } else {
            this.c.f6391a.setAutoMirrored(z10);
        }
    }

    @Override // Z0.g, android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        Drawable drawable = (Drawable) this.f6399b;
        if (drawable != null) {
            drawable.setColorFilter(colorFilter);
        } else {
            this.c.f6391a.setColorFilter(colorFilter);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTint(int i3) {
        Drawable drawable = (Drawable) this.f6399b;
        if (drawable != null) {
            J.c.V(drawable, i3);
        } else {
            this.c.f6391a.setTint(i3);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintList(ColorStateList colorStateList) {
        Drawable drawable = (Drawable) this.f6399b;
        if (drawable != null) {
            drawable.setTintList(colorStateList);
        } else {
            this.c.f6391a.setTintList(colorStateList);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setTintMode(PorterDuff.Mode mode) {
        Drawable drawable = (Drawable) this.f6399b;
        if (drawable != null) {
            drawable.setTintMode(mode);
        } else {
            this.c.f6391a.setTintMode(mode);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean setVisible(boolean z10, boolean z11) {
        Drawable drawable = (Drawable) this.f6399b;
        if (drawable != null) {
            return drawable.setVisible(z10, z11);
        }
        this.c.f6391a.setVisible(z10, z11);
        return super.setVisible(z10, z11);
    }

    @Override // android.graphics.drawable.Animatable
    public final void start() {
        Drawable drawable = (Drawable) this.f6399b;
        if (drawable != null) {
            ((AnimatedVectorDrawable) drawable).start();
            return;
        }
        d dVar = this.c;
        if (dVar.f6392b.isStarted()) {
            return;
        }
        dVar.f6392b.start();
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Animatable
    public final void stop() {
        Drawable drawable = (Drawable) this.f6399b;
        if (drawable != null) {
            ((AnimatedVectorDrawable) drawable).stop();
        } else {
            this.c.f6392b.end();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void inflate(Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet) throws XmlPullParserException, IOException {
        inflate(resources, xmlPullParser, attributeSet, null);
    }
}
