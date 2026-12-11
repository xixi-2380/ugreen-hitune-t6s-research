package androidx.appcompat.widget;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.drawable.Drawable;

/* JADX INFO: renamed from: androidx.appcompat.widget.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0314b extends Drawable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7790a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f7791b;

    public C0314b() {
        this.f7790a = 1;
        this.f7791b = null;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        switch (this.f7790a) {
            case 0:
                ActionBarContainer actionBarContainer = (ActionBarContainer) this.f7791b;
                if (actionBarContainer.f7546g) {
                    Drawable drawable = actionBarContainer.f7545f;
                    if (drawable != null) {
                        drawable.draw(canvas);
                    }
                    break;
                } else {
                    Drawable drawable2 = actionBarContainer.f7543d;
                    if (drawable2 != null) {
                        drawable2.draw(canvas);
                    }
                    Drawable drawable3 = actionBarContainer.f7544e;
                    if (drawable3 != null && actionBarContainer.f7547h) {
                        drawable3.draw(canvas);
                        break;
                    }
                }
                break;
            default:
                kotlin.jvm.internal.h.g(canvas, "canvas");
                p272wb.e eVar = (p272wb.e) this.f7791b;
                if (eVar != null) {
                    eVar.c(canvas);
                }
                break;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        switch (this.f7790a) {
            case 0:
                return 0;
            default:
                return -3;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void getOutline(Outline outline) {
        switch (this.f7790a) {
            case 0:
                ActionBarContainer actionBarContainer = (ActionBarContainer) this.f7791b;
                if (!actionBarContainer.f7546g) {
                    Drawable drawable = actionBarContainer.f7543d;
                    if (drawable != null) {
                        drawable.getOutline(outline);
                    }
                } else if (actionBarContainer.f7545f != null) {
                    actionBarContainer.f7543d.getOutline(outline);
                }
                break;
            default:
                super.getOutline(outline);
                break;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i3) {
        int i10 = this.f7790a;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        int i3 = this.f7790a;
    }

    public C0314b(ActionBarContainer actionBarContainer) {
        this.f7790a = 0;
        this.f7791b = actionBarContainer;
    }

    private final void a(int i3) {
    }

    private final void b(int i3) {
    }

    private final void c(ColorFilter colorFilter) {
    }

    private final void d(ColorFilter colorFilter) {
    }
}
