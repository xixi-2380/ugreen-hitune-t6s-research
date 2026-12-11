package io.mimi.sdk.testflow.steps;

import android.view.View;
import android.widget.TextView;
import com.ugreen.iot.R;
import io.mimi.sdk.ux.flow.view.HeaderSection;
import kotlin.Metadata;
import kotlin.jvm.internal.h;
import kotlin.text.q;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lio/mimi/sdk/testflow/steps/TitleSubtitleHeaderSection;", "Lio/mimi/sdk/ux/flow/view/HeaderSection;", "Landroid/view/View;", "view", "<init>", "(Landroid/view/View;)V", "libtestflow_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class TitleSubtitleHeaderSection extends HeaderSection {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f32231b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TitleSubtitleHeaderSection(View view) {
        super(view);
        h.g(view, "view");
        this.f32231b = R.layout.mimi_content_header_title_subtitle;
    }

    @Override // io.mimi.sdk.ux.flow.view.a
    /* JADX INFO: renamed from: a, reason: from getter */
    public final int getF32231b() {
        return this.f32231b;
    }

    @Override // io.mimi.sdk.ux.flow.view.HeaderSection
    public final void b(boolean z10) {
        View viewFindViewById = this.f32602a.findViewById(R.id.subtitleLayout);
        h.f(viewFindViewById, "view.findViewById<ViewGroup>(R.id.subtitleLayout)");
        viewFindViewById.setVisibility(z10 ? 0 : 8);
    }

    @Override // io.mimi.sdk.ux.flow.view.HeaderSection
    public final void c(String title) {
        h.g(title, "title");
        ((TextView) this.f32602a.findViewById(R.id.titleTextView)).setText(title);
    }

    public final void d(String txt) {
        h.g(txt, "txt");
        TextView setSubtitle$lambda$0 = (TextView) this.f32602a.findViewById(R.id.subtitleTextView);
        h.f(setSubtitle$lambda$0, "setSubtitle$lambda$0");
        setSubtitle$lambda$0.setVisibility(q.N0(txt) ? 8 : 0);
        setSubtitle$lambda$0.setText(txt);
    }
}
