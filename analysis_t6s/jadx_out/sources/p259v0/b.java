package p259v0;

import Y4.f;
import android.view.View;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class b extends p000a.b {
    public final /* synthetic */ int c;

    public /* synthetic */ b(int i3) {
        this.c = i3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000a.b
    public final float H(f fVar) {
        switch (this.c) {
            case 0:
                return ((View) fVar).getAlpha();
            case 1:
                return ((View) fVar).getScaleX();
            case 2:
                return ((View) fVar).getScaleY();
            case 3:
                return ((View) fVar).getRotation();
            case 4:
                return ((View) fVar).getRotationX();
            default:
                return ((View) fVar).getRotationY();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p000a.b
    public final void Q(f fVar, float f10) {
        switch (this.c) {
            case 0:
                ((View) fVar).setAlpha(f10);
                break;
            case 1:
                ((View) fVar).setScaleX(f10);
                break;
            case 2:
                ((View) fVar).setScaleY(f10);
                break;
            case 3:
                ((View) fVar).setRotation(f10);
                break;
            case 4:
                ((View) fVar).setRotationX(f10);
                break;
            default:
                ((View) fVar).setRotationY(f10);
                break;
        }
    }
}
