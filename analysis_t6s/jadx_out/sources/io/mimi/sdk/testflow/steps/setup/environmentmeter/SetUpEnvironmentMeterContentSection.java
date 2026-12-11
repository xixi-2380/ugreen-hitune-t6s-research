package io.mimi.sdk.testflow.steps.setup.environmentmeter;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.Group;
import com.google.android.material.progressindicator.LinearProgressIndicator;
import com.ugreen.iot.R;
import io.mimi.hte.AmbientLoudnessRating;
import io.mimi.sdk.ux.flow.view.ContentSection;
import kotlin.Lazy;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lio/mimi/sdk/testflow/steps/setup/environmentmeter/SetUpEnvironmentMeterContentSection;", "Lio/mimi/sdk/ux/flow/view/ContentSection;", "Landroid/view/View;", "view", "<init>", "(Landroid/view/View;)V", "libtestflow_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class SetUpEnvironmentMeterContentSection extends ContentSection {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f32353b;
    public AmbientLoudnessRating c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Context f32354d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Lazy f32355e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Lazy f32356f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Lazy f32357g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Lazy f32358h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Lazy f32359i;
    public final Lazy j;
    public Eb.e k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SetUpEnvironmentMeterContentSection(View view) {
        super(view);
        kotlin.jvm.internal.h.g(view, "view");
        this.f32353b = R.layout.mimi_content_setup_environment_meter;
        this.c = AmbientLoudnessRating.QUIET;
        this.f32354d = view.getContext();
        this.f32355e = kotlin.d.b(new p051dc.a() { // from class: io.mimi.sdk.testflow.steps.setup.environmentmeter.SetUpEnvironmentMeterContentSection$tvLevelQuiet$2
            {
                super(0);
            }

            @Override // p051dc.a
            public final TextView invoke() {
                Eb.e eVar = this.this$0.k;
                if (eVar != null) {
                    return (TextView) eVar.f1375g;
                }
                kotlin.jvm.internal.h.n("binding");
                throw null;
            }
        });
        this.f32356f = kotlin.d.b(new p051dc.a() { // from class: io.mimi.sdk.testflow.steps.setup.environmentmeter.SetUpEnvironmentMeterContentSection$tvLevelOk$2
            {
                super(0);
            }

            @Override // p051dc.a
            public final TextView invoke() {
                Eb.e eVar = this.this$0.k;
                if (eVar != null) {
                    return eVar.f1374f;
                }
                kotlin.jvm.internal.h.n("binding");
                throw null;
            }
        });
        this.f32357g = kotlin.d.b(new p051dc.a() { // from class: io.mimi.sdk.testflow.steps.setup.environmentmeter.SetUpEnvironmentMeterContentSection$tvLevelLoud$2
            {
                super(0);
            }

            @Override // p051dc.a
            public final TextView invoke() {
                Eb.e eVar = this.this$0.k;
                if (eVar != null) {
                    return (TextView) eVar.f1373e;
                }
                kotlin.jvm.internal.h.n("binding");
                throw null;
            }
        });
        this.f32358h = kotlin.d.b(new p051dc.a() { // from class: io.mimi.sdk.testflow.steps.setup.environmentmeter.SetUpEnvironmentMeterContentSection$seekBar$2
            {
                super(0);
            }

            @Override // p051dc.a
            public final LinearProgressIndicator invoke() {
                Eb.e eVar = this.this$0.k;
                if (eVar != null) {
                    return (LinearProgressIndicator) eVar.f1372d;
                }
                kotlin.jvm.internal.h.n("binding");
                throw null;
            }
        });
        this.f32359i = kotlin.d.b(new p051dc.a() { // from class: io.mimi.sdk.testflow.steps.setup.environmentmeter.SetUpEnvironmentMeterContentSection$groupNoiseMeter$2
            {
                super(0);
            }

            @Override // p051dc.a
            public final Group invoke() {
                Eb.e eVar = this.this$0.k;
                if (eVar != null) {
                    return (Group) eVar.f1377i;
                }
                kotlin.jvm.internal.h.n("binding");
                throw null;
            }
        });
        this.j = kotlin.d.b(new p051dc.a() { // from class: io.mimi.sdk.testflow.steps.setup.environmentmeter.SetUpEnvironmentMeterContentSection$groupMicPermission$2
            {
                super(0);
            }

            @Override // p051dc.a
            public final Group invoke() {
                Eb.e eVar = this.this$0.k;
                if (eVar != null) {
                    return (Group) eVar.f1376h;
                }
                kotlin.jvm.internal.h.n("binding");
                throw null;
            }
        });
    }

    @Override // io.mimi.sdk.ux.flow.view.a
    /* JADX INFO: renamed from: a, reason: from getter */
    public final int getF32353b() {
        return this.f32353b;
    }
}
