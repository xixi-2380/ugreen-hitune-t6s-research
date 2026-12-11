package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.drawable.Drawable;
import com.ugreen.iot.R;

/* JADX INFO: renamed from: androidx.appcompat.widget.k, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0334k extends AppCompatImageView implements InterfaceC0340n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ C0338m f7884a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0334k(C0338m c0338m, Context context) {
        super(context, null, R.attr.actionOverflowButtonStyle);
        this.f7884a = c0338m;
        setClickable(true);
        setFocusable(true);
        setVisibility(0);
        setEnabled(true);
        p000a.a.t0(this, getContentDescription());
        setOnTouchListener(new C0332j(this, this));
    }

    @Override // androidx.appcompat.widget.InterfaceC0340n
    public final boolean a() {
        return false;
    }

    @Override // androidx.appcompat.widget.InterfaceC0340n
    public final boolean b() {
        return false;
    }

    @Override // android.view.View
    public final boolean performClick() {
        if (super.performClick()) {
            return true;
        }
        playSoundEffect(0);
        this.f7884a.n();
        return true;
    }

    @Override // android.widget.ImageView
    public final boolean setFrame(int i3, int i10, int i11, int i12) {
        boolean frame = super.setFrame(i3, i10, i11, i12);
        Drawable drawable = getDrawable();
        Drawable background = getBackground();
        if (drawable != null && background != null) {
            int width = getWidth();
            int height = getHeight();
            int iMax = Math.max(width, height) / 2;
            int paddingLeft = (width + (getPaddingLeft() - getPaddingRight())) / 2;
            int paddingTop = (height + (getPaddingTop() - getPaddingBottom())) / 2;
            background.setHotspotBounds(paddingLeft - iMax, paddingTop - iMax, paddingLeft + iMax, paddingTop + iMax);
        }
        return frame;
    }
}
