package io.mimi.sdk.authflow.step;

import Eb.c;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import com.ugreen.iot.R;
import io.mimi.sdk.ux.flow.view.ContentSection;
import io.mimi.sdk.ux.util.e;
import kotlin.Metadata;
import kotlin.jvm.internal.h;
import p051dc.a;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b \u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lio/mimi/sdk/authflow/step/BaseContentSection;", "Lio/mimi/sdk/ux/flow/view/ContentSection;", "Landroid/view/View;", "view", "<init>", "(Landroid/view/View;)V", "libauthflow_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public abstract class BaseContentSection extends ContentSection {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public c f31226b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseContentSection(View view) {
        super(view);
        h.g(view, "view");
    }

    public void c(boolean z10, a aVar) {
        c cVarC = c.c(b());
        this.f31226b = cVarC;
        ImageView imageView = (ImageView) cVarC.c;
        int i3 = z10 ? R.drawable.mimi_ic_back : R.drawable.mimi_ic_close;
        Context context = this.f32602a.getContext();
        h.f(context, "view.context");
        Drawable drawable = context.getDrawable(i3);
        if (drawable != null) {
            drawable.setAutoMirrored(true);
        } else {
            drawable = null;
        }
        imageView.setImageDrawable(drawable);
        e.c(imageView, aVar);
    }
}
