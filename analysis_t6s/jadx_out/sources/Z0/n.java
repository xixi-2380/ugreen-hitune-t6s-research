package Z0;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class n extends Drawable.ConstantState {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f6432a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public m f6433b;
    public ColorStateList c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public PorterDuff.Mode f6434d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f6435e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Bitmap f6436f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public ColorStateList f6437g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public PorterDuff.Mode f6438h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f6439i;
    public boolean j;
    public boolean k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Paint f6440l;

    @Override // android.graphics.drawable.Drawable.ConstantState
    public int getChangingConfigurations() {
        return this.f6432a;
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable() {
        return new p(this);
    }

    @Override // android.graphics.drawable.Drawable.ConstantState
    public final Drawable newDrawable(Resources resources) {
        return new p(this);
    }
}
