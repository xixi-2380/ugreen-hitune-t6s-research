package W4;

import android.animation.TimeInterpolator;
import android.content.Context;
import android.view.View;
import android.view.animation.PathInterpolator;
import androidx.activity.C0299b;
import com.ugreen.iot.R;
import com.yalantis.ucrop.view.CropImageView;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TimeInterpolator f5552a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final View f5553b;
    public final int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f5554d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f5555e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public C0299b f5556f;

    public a(View view) {
        this.f5553b = view;
        Context context = view.getContext();
        this.f5552a = p000a.a.p0(context, R.attr.motionEasingStandardDecelerateInterpolator, new PathInterpolator(CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, CropImageView.DEFAULT_ASPECT_RATIO, 1.0f));
        this.c = p000a.a.o0(context, R.attr.motionDurationMedium2, 300);
        this.f5554d = p000a.a.o0(context, R.attr.motionDurationShort3, 150);
        this.f5555e = p000a.a.o0(context, R.attr.motionDurationShort2, 100);
    }
}
