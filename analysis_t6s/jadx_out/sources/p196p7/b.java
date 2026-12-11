package p196p7;

import android.graphics.Paint;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.BitmapDrawable;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.scwang.smart.refresh.layout.SmartRefreshLayout;
import com.ugreen.unisdk.h6magic.utlis.g;
import p245t7.d;
import x7.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class b extends a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public TextView f37128d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ImageView f37129e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ImageView f37130f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public g f37131g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public a f37132h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public p184o7.a f37133i;
    public boolean j;
    public boolean k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f37134l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f37135m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f37136n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f37137o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f37138p;

    @Override // x7.a, p245t7.a
    public final void a(d dVar, int i3, int i10) {
        ImageView imageView = this.f37130f;
        if (imageView.getVisibility() != 0) {
            imageView.setVisibility(0);
            Object drawable = this.f37130f.getDrawable();
            if (drawable instanceof Animatable) {
                ((Animatable) drawable).start();
            } else {
                imageView.animate().rotation(36000.0f).setDuration(100000L);
            }
        }
    }

    @Override // x7.a, p245t7.a
    public final void b(SmartRefreshLayout smartRefreshLayout, int i3, int i10) {
        a(smartRefreshLayout, i3, i10);
    }

    @Override // x7.a, p245t7.a
    public final void e(g gVar, int i3, int i10) {
        this.f37131g = gVar;
        gVar.f(this, this.f37134l);
    }

    public final void j(int i3) {
        this.j = true;
        this.f37128d.setTextColor(i3);
        a aVar = this.f37132h;
        if (aVar != null) {
            ((Paint) aVar.f6399b).setColor(i3);
            this.f37129e.invalidateDrawable(this.f37132h);
        }
        p184o7.a aVar2 = this.f37133i;
        if (aVar2 != null) {
            ((Paint) aVar2.f6399b).setColor(i3);
            this.f37130f.invalidateDrawable(this.f37133i);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ImageView imageView = this.f37129e;
        ImageView imageView2 = this.f37130f;
        imageView.animate().cancel();
        imageView2.animate().cancel();
        Object drawable = this.f37130f.getDrawable();
        if (drawable instanceof Animatable) {
            Animatable animatable = (Animatable) drawable;
            if (animatable.isRunning()) {
                animatable.stop();
            }
        }
    }

    @Override // android.widget.RelativeLayout, android.view.View
    public final void onMeasure(int i3, int i10) {
        if (this.f37138p == 0) {
            this.f37136n = getPaddingTop();
            int paddingBottom = getPaddingBottom();
            this.f37137o = paddingBottom;
            if (this.f37136n == 0 || paddingBottom == 0) {
                int paddingLeft = getPaddingLeft();
                int paddingRight = getPaddingRight();
                int iC = this.f37136n;
                if (iC == 0) {
                    iC = y7.a.c(20.0f);
                }
                this.f37136n = iC;
                int iC2 = this.f37137o;
                if (iC2 == 0) {
                    iC2 = y7.a.c(20.0f);
                }
                this.f37137o = iC2;
                setPadding(paddingLeft, this.f37136n, paddingRight, iC2);
            }
            setClipToPadding(false);
        }
        if (View.MeasureSpec.getMode(i10) == 1073741824) {
            int size = View.MeasureSpec.getSize(i10);
            int i11 = this.f37138p;
            if (size < i11) {
                int i12 = (size - i11) / 2;
                setPadding(getPaddingLeft(), i12, getPaddingRight(), i12);
            } else {
                setPadding(getPaddingLeft(), 0, getPaddingRight(), 0);
            }
        } else {
            setPadding(getPaddingLeft(), this.f37136n, getPaddingRight(), this.f37137o);
        }
        super.onMeasure(i3, i10);
        if (this.f37138p == 0) {
            for (int i13 = 0; i13 < getChildCount(); i13++) {
                int measuredHeight = getChildAt(i13).getMeasuredHeight();
                if (this.f37138p < measuredHeight) {
                    this.f37138p = measuredHeight;
                }
            }
        }
    }

    @Override // x7.a, p245t7.a
    public void setPrimaryColors(int... iArr) {
        if (iArr.length > 0) {
            if (!(getBackground() instanceof BitmapDrawable) && !this.k) {
                int i3 = iArr[0];
                this.k = true;
                this.f37134l = i3;
                g gVar = this.f37131g;
                if (gVar != null) {
                    gVar.f(this, i3);
                }
                this.k = false;
            }
            if (this.j) {
                return;
            }
            if (iArr.length > 1) {
                j(iArr[1]);
            }
            this.j = false;
        }
    }
}
