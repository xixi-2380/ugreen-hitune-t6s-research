package Y0;

import android.graphics.PointF;
import android.graphics.Rect;
import android.util.Property;
import android.view.View;
import android.view.animation.Interpolator;
import com.yalantis.ucrop.view.CropImageView;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: renamed from: Y0.b, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0276b extends Property {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5978a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0276b(String str, int i3, Class cls) {
        super(cls, str);
        this.f5978a = i3;
    }

    @Override // android.util.Property
    public final Object get(Object obj) {
        switch (this.f5978a) {
            case 0:
                return null;
            case 1:
                return null;
            case 2:
                return null;
            case 3:
                return null;
            case 4:
                return null;
            case 5:
                return Float.valueOf(I.f5958a.D((View) obj));
            case 6:
                return ((View) obj).getClipBounds();
            case 7:
                return Float.valueOf(((Y4.h) obj).b());
            case 8:
                return Float.valueOf(((Y4.m) obj).f6223h);
            default:
                return Float.valueOf(((Y4.o) obj).f6233i);
        }
    }

    @Override // android.util.Property
    public final void set(Object obj, Object obj2) {
        switch (this.f5978a) {
            case 0:
                C0279e c0279e = (C0279e) obj;
                PointF pointF = (PointF) obj2;
                c0279e.getClass();
                c0279e.f5981a = Math.round(pointF.x);
                int iRound = Math.round(pointF.y);
                c0279e.f5982b = iRound;
                int i3 = c0279e.f5985f + 1;
                c0279e.f5985f = i3;
                if (i3 == c0279e.f5986g) {
                    I.a(c0279e.f5984e, c0279e.f5981a, iRound, c0279e.c, c0279e.f5983d);
                    c0279e.f5985f = 0;
                    c0279e.f5986g = 0;
                }
                break;
            case 1:
                C0279e c0279e2 = (C0279e) obj;
                PointF pointF2 = (PointF) obj2;
                c0279e2.getClass();
                c0279e2.c = Math.round(pointF2.x);
                int iRound2 = Math.round(pointF2.y);
                c0279e2.f5983d = iRound2;
                int i10 = c0279e2.f5986g + 1;
                c0279e2.f5986g = i10;
                if (c0279e2.f5985f == i10) {
                    I.a(c0279e2.f5984e, c0279e2.f5981a, c0279e2.f5982b, c0279e2.c, iRound2);
                    c0279e2.f5985f = 0;
                    c0279e2.f5986g = 0;
                }
                break;
            case 2:
                View view = (View) obj;
                PointF pointF3 = (PointF) obj2;
                I.a(view, view.getLeft(), view.getTop(), Math.round(pointF3.x), Math.round(pointF3.y));
                break;
            case 3:
                View view2 = (View) obj;
                PointF pointF4 = (PointF) obj2;
                I.a(view2, Math.round(pointF4.x), Math.round(pointF4.y), view2.getRight(), view2.getBottom());
                break;
            case 4:
                View view3 = (View) obj;
                PointF pointF5 = (PointF) obj2;
                int iRound3 = Math.round(pointF5.x);
                int iRound4 = Math.round(pointF5.y);
                I.a(view3, iRound3, iRound4, view3.getWidth() + iRound3, view3.getHeight() + iRound4);
                break;
            case 5:
                I.f5958a.T((View) obj, ((Float) obj2).floatValue());
                break;
            case 6:
                ((View) obj).setClipBounds((Rect) obj2);
                break;
            case 7:
                Y4.h hVar = (Y4.h) obj;
                float fFloatValue = ((Float) obj2).floatValue();
                if (hVar.f6206h != fFloatValue) {
                    hVar.f6206h = fFloatValue;
                    hVar.invalidateSelf();
                }
                break;
            case 8:
                Y4.m mVar = (Y4.m) obj;
                float fFloatValue2 = ((Float) obj2).floatValue();
                mVar.f6223h = fFloatValue2;
                ArrayList arrayList = (ArrayList) mVar.f4634b;
                ((Y4.i) arrayList.get(0)).f6208a = CropImageView.DEFAULT_ASPECT_RATIO;
                float f10 = ((int) (fFloatValue2 * 333.0f)) / 667;
                Y4.i iVar = (Y4.i) arrayList.get(0);
                Y4.i iVar2 = (Y4.i) arrayList.get(1);
                B0.a aVar = mVar.f6219d;
                float interpolation = aVar.getInterpolation(f10);
                iVar2.f6208a = interpolation;
                iVar.f6209b = interpolation;
                Y4.i iVar3 = (Y4.i) arrayList.get(1);
                Y4.i iVar4 = (Y4.i) arrayList.get(2);
                float interpolation2 = aVar.getInterpolation(f10 + 0.49925038f);
                iVar4.f6208a = interpolation2;
                iVar3.f6209b = interpolation2;
                ((Y4.i) arrayList.get(2)).f6209b = 1.0f;
                if (mVar.f6222g && ((Y4.i) arrayList.get(1)).f6209b < 1.0f) {
                    ((Y4.i) arrayList.get(2)).c = ((Y4.i) arrayList.get(1)).c;
                    ((Y4.i) arrayList.get(1)).c = ((Y4.i) arrayList.get(0)).c;
                    ((Y4.i) arrayList.get(0)).c = mVar.f6220e.c[mVar.f6221f];
                    mVar.f6222g = false;
                }
                ((Y4.k) mVar.f4633a).invalidateSelf();
                break;
            default:
                Y4.o oVar = (Y4.o) obj;
                float fFloatValue3 = ((Float) obj2).floatValue();
                oVar.f6233i = fFloatValue3;
                int i11 = (int) (fFloatValue3 * 1800.0f);
                Interpolator[] interpolatorArr = oVar.f6229e;
                ArrayList arrayList2 = (ArrayList) oVar.f4634b;
                for (int i12 = 0; i12 < arrayList2.size(); i12++) {
                    Y4.i iVar5 = (Y4.i) arrayList2.get(i12);
                    int[] iArr = Y4.o.f6226l;
                    int i13 = i12 * 2;
                    int i14 = iArr[i13];
                    int[] iArr2 = Y4.o.k;
                    iVar5.f6208a = com.facebook.imagepipeline.nativecode.b.m(interpolatorArr[i13].getInterpolation((i11 - i14) / iArr2[i13]), CropImageView.DEFAULT_ASPECT_RATIO, 1.0f);
                    int i15 = i13 + 1;
                    iVar5.f6209b = com.facebook.imagepipeline.nativecode.b.m(interpolatorArr[i15].getInterpolation((i11 - iArr[i15]) / iArr2[i15]), CropImageView.DEFAULT_ASPECT_RATIO, 1.0f);
                }
                if (oVar.f6232h) {
                    Iterator it = arrayList2.iterator();
                    while (it.hasNext()) {
                        ((Y4.i) it.next()).c = oVar.f6230f.c[oVar.f6231g];
                    }
                    oVar.f6232h = false;
                }
                ((Y4.k) oVar.f4633a).invalidateSelf();
                break;
        }
    }
}
