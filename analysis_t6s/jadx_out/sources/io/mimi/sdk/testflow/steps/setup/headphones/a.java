package io.mimi.sdk.testflow.steps.setup.headphones;

import Eb.k;
import android.content.Context;
import android.content.res.Resources;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.M0;
import com.bumptech.glide.i;
import com.bumptech.glide.load.resource.bitmap.m;
import com.bumptech.glide.load.resource.bitmap.x;
import com.ugreen.iot.R;
import io.mimi.sdk.core.model.headphones.Headphone;
import kotlin.jvm.internal.h;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a extends M0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final k f32392a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final TextView f32393b;
    public final TextView c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final ImageView f32394d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final RadioButton f32395e;

    public a(k kVar) {
        super((ConstraintLayout) kVar.f1398b);
        this.f32392a = kVar;
        this.f32393b = kVar.c;
        this.c = (TextView) kVar.f1399d;
        this.f32394d = (ImageView) kVar.f1401f;
        this.f32395e = (RadioButton) kVar.f1402g;
    }

    public final void a(Headphone headphone) {
        String string;
        String string2;
        k kVar = this.f32392a;
        if (headphone == null || (string = headphone.getManufacturer()) == null) {
            string = ((ConstraintLayout) kVar.f1398b).getContext().getString(R.string.mimi_flow_setup_headphone_selection_item_error_title);
        }
        this.f32393b.setText(string);
        if (headphone == null || (string2 = headphone.getDisplayName()) == null) {
            string2 = ((ConstraintLayout) kVar.f1398b).getContext().getString(R.string.mimi_flow_setup_headphone_selection_item_error_subtitle);
        }
        this.c.setText(string2);
        String displayIcon = headphone != null ? headphone.getDisplayIcon() : null;
        ImageView imageView = this.f32394d;
        h.g(imageView, "<this>");
        Context context = imageView.getContext();
        i iVarI = com.bumptech.glide.b.b(context).f(context).i(displayIcon);
        com.bumptech.glide.request.f fVar = (com.bumptech.glide.request.f) ((com.bumptech.glide.request.f) new com.bumptech.glide.request.f().q(m.f19534d, new com.bumptech.glide.load.resource.bitmap.h())).j(R.drawable.mimi_ic_failed_load_headphones);
        Context context2 = imageView.getContext();
        h.f(context2, "context");
        Resources resources = context2.getResources();
        h.f(resources, "resources");
        iVarI.b(fVar.p(new x((int) ((resources.getDisplayMetrics().densityDpi / 160) * 8)), true)).x(imageView);
        this.f32395e.setButtonDrawable(((ConstraintLayout) kVar.f1398b).getContext().getDrawable(headphone == null ? R.drawable.mimi_ic_reload : R.drawable.mimi_circular_checkbox));
    }
}
