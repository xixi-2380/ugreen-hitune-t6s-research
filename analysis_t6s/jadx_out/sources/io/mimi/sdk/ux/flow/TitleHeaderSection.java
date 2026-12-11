package io.mimi.sdk.ux.flow;

import android.view.View;
import android.widget.TextView;
import com.ugreen.iot.R;
import io.mimi.sdk.ux.flow.view.HeaderSection;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lio/mimi/sdk/ux/flow/TitleHeaderSection;", "Lio/mimi/sdk/ux/flow/view/HeaderSection;", "Landroid/view/View;", "view", "<init>", "(Landroid/view/View;)V", "libux_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class TitleHeaderSection extends HeaderSection {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f32561b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TitleHeaderSection(View view) {
        super(view);
        kotlin.jvm.internal.h.g(view, "view");
        this.f32561b = R.layout.mimi_view_header_title;
    }

    @Override // io.mimi.sdk.ux.flow.view.a
    /* JADX INFO: renamed from: a, reason: from getter */
    public final int getF32561b() {
        return this.f32561b;
    }

    @Override // io.mimi.sdk.ux.flow.view.HeaderSection
    public final void b(boolean z10) {
        View viewFindViewById = this.f32602a.findViewById(R.id.headerTitleLayout);
        kotlin.jvm.internal.h.f(viewFindViewById, "view.findViewById<FrameL…>(R.id.headerTitleLayout)");
        viewFindViewById.setVisibility(z10 ? 0 : 8);
    }

    @Override // io.mimi.sdk.ux.flow.view.HeaderSection
    public final void c(String title) {
        kotlin.jvm.internal.h.g(title, "title");
        ((TextView) this.f32602a.findViewById(R.id.titleTextView)).setText(title);
    }
}
