package Z0;

import android.content.res.ColorStateList;
import android.graphics.Paint;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class i extends l {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public B5.b f6400d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f6401e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public B5.b f6402f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f6403g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f6404h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f6405i;
    public float j;
    public float k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Paint.Cap f6406l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Paint.Join f6407m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public float f6408n;

    @Override // Z0.k
    public final boolean a() {
        return this.f6402f.s() || this.f6400d.s();
    }

    /* JADX WARN: Code duplicated, block: B:13:0x003a  */
    /* JADX WARN: Code duplicated, block: B:7:0x001e  */
    @Override // Z0.k
    public final boolean b(int[] iArr) {
        boolean z10;
        B5.b bVar = this.f6402f;
        boolean z11 = true;
        if (bVar.s()) {
            ColorStateList colorStateList = (ColorStateList) bVar.c;
            int colorForState = colorStateList.getColorForState(iArr, colorStateList.getDefaultColor());
            if (colorForState != bVar.f319a) {
                bVar.f319a = colorForState;
                z10 = true;
            } else {
                z10 = false;
            }
        } else {
            z10 = false;
        }
        B5.b bVar2 = this.f6400d;
        if (bVar2.s()) {
            ColorStateList colorStateList2 = (ColorStateList) bVar2.c;
            int colorForState2 = colorStateList2.getColorForState(iArr, colorStateList2.getDefaultColor());
            if (colorForState2 != bVar2.f319a) {
                bVar2.f319a = colorForState2;
            } else {
                z11 = false;
            }
        } else {
            z11 = false;
        }
        return z10 | z11;
    }

    public float getFillAlpha() {
        return this.f6404h;
    }

    public int getFillColor() {
        return this.f6402f.f319a;
    }

    public float getStrokeAlpha() {
        return this.f6403g;
    }

    public int getStrokeColor() {
        return this.f6400d.f319a;
    }

    public float getStrokeWidth() {
        return this.f6401e;
    }

    public float getTrimPathEnd() {
        return this.j;
    }

    public float getTrimPathOffset() {
        return this.k;
    }

    public float getTrimPathStart() {
        return this.f6405i;
    }

    public void setFillAlpha(float f10) {
        this.f6404h = f10;
    }

    public void setFillColor(int i3) {
        this.f6402f.f319a = i3;
    }

    public void setStrokeAlpha(float f10) {
        this.f6403g = f10;
    }

    public void setStrokeColor(int i3) {
        this.f6400d.f319a = i3;
    }

    public void setStrokeWidth(float f10) {
        this.f6401e = f10;
    }

    public void setTrimPathEnd(float f10) {
        this.j = f10;
    }

    public void setTrimPathOffset(float f10) {
        this.k = f10;
    }

    public void setTrimPathStart(float f10) {
        this.f6405i = f10;
    }
}
