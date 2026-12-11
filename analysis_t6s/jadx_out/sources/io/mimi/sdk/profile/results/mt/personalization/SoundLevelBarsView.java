package io.mimi.sdk.profile.results.mt.personalization;

import Q3.l;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.ugreen.iot.R;
import com.yalantis.ucrop.view.CropImageView;
import io.mimi.sdk.core.model.personalization.PersonalizationLevelsItem;
import io.mimi.sdk.ux.util.f;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.h;
import kotlin.reflect.full.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\b\u0000\u0018\u00002\u00020\u0001R6\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\n¨\u0006\f"}, d2 = {"Lio/mimi/sdk/profile/results/mt/personalization/SoundLevelBarsView;", "Landroid/view/View;", "", "Lio/mimi/sdk/core/model/personalization/PersonalizationLevelsItem;", TmpConstant.PROPERTY_VALUE, "f", "Ljava/util/List;", "getLevels", "()Ljava/util/List;", "setLevels", "(Ljava/util/List;)V", "levels", "libprofile_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class SoundLevelBarsView extends View {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final /* synthetic */ int f31962l = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f31963a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f31964b;
    public final Paint c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Paint f31965d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final ColorDrawable f31966e;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    public List levels;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f31968g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f31969h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final RectF f31970i;
    public boolean j;
    public float k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SoundLevelBarsView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0, 0);
        h.g(context, "context");
        int iA = f.a(R.attr.mimiTertiaryTintColorNormal, context);
        this.f31963a = getResources().getDimension(R.dimen.mimi_personalization_graph_personalized_bar_space);
        this.f31964b = getResources().getDimension(R.dimen.mimi_personalization_graph_personalized_bar_min_height);
        Paint paint = new Paint();
        paint.setFlags(1);
        Paint.Style style = Paint.Style.FILL;
        paint.setStyle(style);
        this.c = paint;
        Paint paint2 = new Paint();
        paint2.setFlags(1);
        paint2.setStyle(style);
        Drawable drawableV = a.v(R.drawable.mimi_personalized_sound_bg_wave, context);
        if (drawableV == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        Bitmap bitmapF0 = l.f0(drawableV, 0, 7);
        Shader.TileMode tileMode = Shader.TileMode.REPEAT;
        paint2.setShader(new BitmapShader(bitmapF0, tileMode, tileMode));
        this.f31965d = paint2;
        this.f31966e = new ColorDrawable(iA);
        this.levels = EmptyList.INSTANCE;
        this.f31968g = -1.0f;
        this.f31969h = -1.0f;
        this.f31970i = new RectF(CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, getWidth(), getHeight());
    }

    public final void a() {
        if (this.levels.isEmpty()) {
            this.f31968g = -1.0f;
            this.f31969h = -1.0f;
        } else {
            float fWidth = this.f31970i.width() / ((this.levels.size() * 2.0f) - 1.0f);
            this.f31968g = fWidth;
            this.f31969h = fWidth / 2.0f;
        }
    }

    public final List<PersonalizationLevelsItem> getLevels() {
        return this.levels;
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x00a1 */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onDraw(android.graphics.Canvas r17) {
        /*
            Method dump skipped, instruction units count: 285
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.mimi.sdk.profile.results.mt.personalization.SoundLevelBarsView.onDraw(android.graphics.Canvas):void");
    }

    @Override // android.view.View
    public final void onLayout(boolean z10, int i3, int i10, int i11, int i12) {
        super.onLayout(z10, i3, i10, i11, i12);
        if (z10) {
            float width = getWidth();
            RectF rectF = this.f31970i;
            rectF.right = width;
            rectF.bottom = getHeight();
            a();
        }
    }

    public final void setLevels(List<PersonalizationLevelsItem> value) {
        h.g(value, "value");
        this.levels = value;
        a();
        invalidate();
    }
}
