package io.mimi.sdk.profile.results.mt.personalization;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.ugreen.iot.R;
import com.yalantis.ucrop.view.CropImageView;
import io.mimi.sdk.core.model.personalization.PersonalizationLevelsItem;
import io.mimi.sdk.ux.util.f;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.A;
import kotlin.collections.B;
import kotlin.collections.EmptyList;
import kotlin.collections.r;
import kotlin.collections.s;
import kotlin.collections.u;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\b\u0000\u0018\u00002\u00020\u0001R6\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\n¨\u0006\f"}, d2 = {"Lio/mimi/sdk/profile/results/mt/personalization/OptimalSoundLineView;", "Landroid/view/View;", "", "Lio/mimi/sdk/core/model/personalization/PersonalizationLevelsItem;", TmpConstant.PROPERTY_VALUE, "g", "Ljava/util/List;", "getLevels", "()Ljava/util/List;", "setLevels", "(Ljava/util/List;)V", "levels", "libprofile_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class OptimalSoundLineView extends View {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f31955a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f31956b;
    public final float c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f31957d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Paint f31958e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Path f31959f;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    public List levels;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final RectF f31961h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OptimalSoundLineView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0, 0);
        h.g(context, "context");
        int iA = f.a(R.attr.mimiSecondaryTextColorNormal, context);
        float dimension = getResources().getDimension(R.dimen.mimi_personalization_graph_optimal_sound_line_stroke_width);
        float dimension2 = getResources().getDimension(R.dimen.mimi_personalization_graph_optimal_sound_line_dash_length);
        float dimension3 = getResources().getDimension(R.dimen.mimi_personalization_graph_optimal_sound_line_dash_space);
        this.f31955a = 0.25f;
        this.f31956b = 0.11111111f;
        this.c = 0.75f;
        this.f31957d = 0.6111111f;
        Paint paint = new Paint();
        paint.setFlags(1);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(dimension);
        paint.setColor(iA);
        paint.setPathEffect(new DashPathEffect(new float[]{dimension2, dimension3}, CropImageView.DEFAULT_ASPECT_RATIO));
        this.f31958e = paint;
        this.f31959f = new Path();
        this.levels = EmptyList.INSTANCE;
        this.f31961h = new RectF(CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, getWidth(), getHeight());
    }

    public final List<PersonalizationLevelsItem> getLevels() {
        return this.levels;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        h.g(canvas, "canvas");
        if (this.levels.isEmpty()) {
            return;
        }
        List list = this.levels;
        ArrayList arrayList = new ArrayList(u.h0(list));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(Float.valueOf(((PersonalizationLevelsItem) it.next()).getOptimal()));
        }
        RectF rectF = this.f31961h;
        float fWidth = rectF.width() / (arrayList.size() - 1);
        r rVarK1 = s.k1(arrayList);
        ArrayList arrayList2 = new ArrayList(u.h0(rVarK1));
        Iterator it2 = rVarK1.iterator();
        while (true) {
            B b10 = (B) it2;
            if (!b10.f33829b.hasNext()) {
                break;
            }
            A a2 = (A) b10.next();
            arrayList2.add(new PointF(rectF.left + (a2.f33826a * fWidth), rectF.bottom - (rectF.height() * ((Number) a2.f33827b).floatValue())));
        }
        Path path = this.f31959f;
        path.reset();
        path.moveTo(((PointF) arrayList2.get(0)).x, ((PointF) arrayList2.get(0)).y);
        for (Pair pair : s.m1(arrayList2)) {
            PointF pointF = (PointF) pair.component1();
            PointF pointF2 = (PointF) pair.component2();
            PointF pointF3 = new PointF(pointF2.x, pointF2.y);
            pointF3.offset(-pointF.x, -pointF.y);
            float f10 = pointF.x;
            float f11 = pointF3.x;
            float f12 = (this.f31955a * f11) + f10;
            float f13 = (this.c * f11) + f10;
            float f14 = pointF.y;
            float f15 = pointF3.y;
            path.cubicTo(f12, (this.f31956b * f15) + f14, f13, (this.f31957d * f15) + f14, pointF2.x, pointF2.y);
        }
        canvas.drawPath(path, this.f31958e);
    }

    @Override // android.view.View
    public final void onLayout(boolean z10, int i3, int i10, int i11, int i12) {
        super.onLayout(z10, i3, i10, i11, i12);
        if (z10) {
            float width = getWidth();
            RectF rectF = this.f31961h;
            rectF.right = width;
            rectF.bottom = getHeight();
        }
    }

    public final void setLevels(List<PersonalizationLevelsItem> value) {
        h.g(value, "value");
        this.levels = value;
        invalidate();
    }
}
