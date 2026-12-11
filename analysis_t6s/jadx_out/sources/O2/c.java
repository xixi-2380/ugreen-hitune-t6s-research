package O2;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.facebook.drawee.components.DraweeEventTracker$Event;
import com.yalantis.ucrop.view.CropImageView;
import io.netty.util.internal.shaded.org.jctools.util.Pow2;
import p107i.J;
import p242t2.g;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class c extends ImageView {
    private static boolean sGlobalLegacyVisibilityHandlingEnabled = false;
    private float mAspectRatio;
    private b mDraweeHolder;
    private Object mExtraData;
    private boolean mInitialised;
    private boolean mLegacyVisibilityHandlingEnabled;
    private final a mMeasureSpec;

    public c(Context context) {
        super(context);
        this.mMeasureSpec = new a();
        this.mAspectRatio = CropImageView.DEFAULT_ASPECT_RATIO;
        this.mInitialised = false;
        this.mLegacyVisibilityHandlingEnabled = false;
        this.mExtraData = null;
        a(context);
    }

    public static void setGlobalLegacyVisibilityHandlingEnabled(boolean z10) {
        sGlobalLegacyVisibilityHandlingEnabled = z10;
    }

    public final void a(Context context) {
        try {
            p058e3.a.s();
            if (this.mInitialised) {
                return;
            }
            boolean z10 = true;
            this.mInitialised = true;
            this.mDraweeHolder = new b(null);
            ColorStateList imageTintList = getImageTintList();
            if (imageTintList == null) {
                return;
            }
            setColorFilter(imageTintList.getDefaultColor());
            if (!sGlobalLegacyVisibilityHandlingEnabled || context.getApplicationInfo().targetSdkVersion < 24) {
                z10 = false;
            }
            this.mLegacyVisibilityHandlingEnabled = z10;
        } finally {
            p058e3.a.s();
        }
    }

    public final void b() {
        Drawable drawable;
        if (!this.mLegacyVisibilityHandlingEnabled || (drawable = getDrawable()) == null) {
            return;
        }
        drawable.setVisible(getVisibility() == 0, false);
    }

    public void doAttach() {
        b bVar = this.mDraweeHolder;
        bVar.f3871f.a(DraweeEventTracker$Event.ON_HOLDER_ATTACH);
        bVar.f3868b = true;
        bVar.b();
    }

    public void doDetach() {
        b bVar = this.mDraweeHolder;
        bVar.f3871f.a(DraweeEventTracker$Event.ON_HOLDER_DETACH);
        bVar.f3868b = false;
        bVar.b();
    }

    public float getAspectRatio() {
        return this.mAspectRatio;
    }

    public N2.a getController() {
        return this.mDraweeHolder.f3870e;
    }

    public Object getExtraData() {
        return this.mExtraData;
    }

    public N2.b getHierarchy() {
        N2.b bVar = this.mDraweeHolder.f3869d;
        bVar.getClass();
        return bVar;
    }

    public Drawable getTopLevelDrawable() {
        N2.b bVar = this.mDraweeHolder.f3869d;
        if (bVar == null) {
            return null;
        }
        return ((M2.a) bVar).f3317d;
    }

    public boolean hasController() {
        return this.mDraweeHolder.f3870e != null;
    }

    public boolean hasHierarchy() {
        return this.mDraweeHolder.f3869d != null;
    }

    public void onAttach() {
        doAttach();
    }

    @Override // android.widget.ImageView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        b();
        onAttach();
    }

    public void onDetach() {
        doDetach();
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        b();
        onDetach();
    }

    @Override // android.view.View
    public void onFinishTemporaryDetach() {
        super.onFinishTemporaryDetach();
        b();
        onAttach();
    }

    @Override // android.widget.ImageView, android.view.View
    public void onMeasure(int i3, int i10) {
        a aVar = this.mMeasureSpec;
        aVar.f3865a = i3;
        aVar.f3866b = i10;
        float f10 = this.mAspectRatio;
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        int paddingRight = getPaddingRight() + getPaddingLeft();
        int paddingBottom = getPaddingBottom() + getPaddingTop();
        if (f10 > CropImageView.DEFAULT_ASPECT_RATIO && layoutParams != null) {
            int i11 = layoutParams.height;
            if (i11 == 0 || i11 == -2) {
                aVar.f3866b = View.MeasureSpec.makeMeasureSpec(View.resolveSize((int) (((View.MeasureSpec.getSize(aVar.f3865a) - paddingRight) / f10) + paddingBottom), aVar.f3866b), Pow2.MAX_POW2);
            } else {
                int i12 = layoutParams.width;
                if (i12 == 0 || i12 == -2) {
                    aVar.f3865a = View.MeasureSpec.makeMeasureSpec(View.resolveSize((int) (((View.MeasureSpec.getSize(aVar.f3866b) - paddingBottom) * f10) + paddingRight), aVar.f3865a), Pow2.MAX_POW2);
                }
            }
        }
        a aVar2 = this.mMeasureSpec;
        super.onMeasure(aVar2.f3865a, aVar2.f3866b);
    }

    @Override // android.view.View
    public void onStartTemporaryDetach() {
        super.onStartTemporaryDetach();
        b();
        onDetach();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        b bVar = this.mDraweeHolder;
        if (bVar.d()) {
            J2.c cVar = (J2.c) bVar.f3870e;
            cVar.getClass();
            Class cls = J2.c.f2871s;
            if (p252u2.a.f37781a.a(2)) {
                p252u2.a.o(cls, "controller %x %s: onTouchEvent %s", Integer.valueOf(System.identityHashCode(cVar)), cVar.f2878h, motionEvent);
            }
        }
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public void onVisibilityChanged(View view, int i3) {
        super.onVisibilityChanged(view, i3);
        b();
    }

    public void resetActualImage() {
        setController(null);
    }

    public void setAspectRatio(float f10) {
        if (f10 == this.mAspectRatio) {
            return;
        }
        this.mAspectRatio = f10;
        requestLayout();
    }

    public void setController(N2.a aVar) {
        this.mDraweeHolder.f(aVar);
        N2.b bVar = this.mDraweeHolder.f3869d;
        super.setImageDrawable(bVar == null ? null : ((M2.a) bVar).f3317d);
    }

    public void setExtraData(Object obj) {
        this.mExtraData = obj;
    }

    public void setHierarchy(N2.b bVar) {
        this.mDraweeHolder.g(bVar);
        N2.b bVar2 = this.mDraweeHolder.f3869d;
        super.setImageDrawable(bVar2 == null ? null : ((M2.a) bVar2).f3317d);
    }

    @Override // android.widget.ImageView
    @Deprecated
    public void setImageBitmap(Bitmap bitmap) {
        a(getContext());
        this.mDraweeHolder.f(null);
        super.setImageBitmap(bitmap);
    }

    @Override // android.widget.ImageView
    @Deprecated
    public void setImageDrawable(Drawable drawable) {
        a(getContext());
        this.mDraweeHolder.f(null);
        super.setImageDrawable(drawable);
    }

    @Override // android.widget.ImageView
    @Deprecated
    public void setImageResource(int i3) {
        a(getContext());
        this.mDraweeHolder.f(null);
        super.setImageResource(i3);
    }

    @Override // android.widget.ImageView
    @Deprecated
    public void setImageURI(Uri uri) {
        a(getContext());
        this.mDraweeHolder.f(null);
        super.setImageURI(uri);
    }

    public void setLegacyVisibilityHandlingEnabled(boolean z10) {
        this.mLegacyVisibilityHandlingEnabled = z10;
    }

    @Override // android.view.View
    public String toString() {
        J j = g.j(this);
        b bVar = this.mDraweeHolder;
        j.f(bVar != null ? bVar.toString() : "<no holder set>", "holder");
        return j.toString();
    }
}
