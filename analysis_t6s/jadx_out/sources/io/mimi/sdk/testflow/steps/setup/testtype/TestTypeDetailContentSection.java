package io.mimi.sdk.testflow.steps.setup.testtype;

import Db.j0;
import android.view.View;
import com.ugreen.iot.R;
import io.mimi.sdk.ux.flow.view.ContentSection;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lio/mimi/sdk/testflow/steps/setup/testtype/TestTypeDetailContentSection;", "Lio/mimi/sdk/ux/flow/view/ContentSection;", "Landroid/view/View;", "view", "<init>", "(Landroid/view/View;)V", "libtestflow_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class TestTypeDetailContentSection extends ContentSection {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f32447b;
    public final j0 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TestTypeDetailContentSection(View view) {
        super(view);
        kotlin.jvm.internal.h.g(view, "view");
        this.f32447b = R.layout.mimi_content_test_type_detail;
        this.c = new j0(1);
    }

    @Override // io.mimi.sdk.ux.flow.view.a
    /* JADX INFO: renamed from: a, reason: from getter */
    public final int getF32447b() {
        return this.f32447b;
    }
}
