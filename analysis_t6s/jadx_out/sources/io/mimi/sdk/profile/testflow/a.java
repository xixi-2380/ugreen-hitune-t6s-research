package io.mimi.sdk.profile.testflow;

import android.content.Context;
import android.content.Intent;
import androidx.fragment.app.M;
import io.mimi.sdk.testflow.activity.TestFlowActivity;
import io.mimi.sdk.testflow.internal.debug.DebugOptions;
import kotlin.jvm.internal.h;
import kotlin.jvm.internal.k;
import kotlin.m;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a extends p068f.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final M f32011a;

    public a(M m2) {
        this.f32011a = m2;
    }

    @Override // p068f.b
    public final Intent createIntent(Context context, Object obj) {
        m input = (m) obj;
        h.g(input, "input");
        int i3 = TestFlowActivity.f32030g;
        DebugOptions debugOptions = new DebugOptions(false, false, false, false, false, null, null, 127, null);
        Class clsC = ve.a.C(k.f33897a.b(TestFlowActivity.class));
        M m2 = this.f32011a;
        Intent intent = new Intent(m2, (Class<?>) clsC);
        intent.putExtra("theme_id", m2.getIntent().getIntExtra("theme_id", -1));
        intent.putExtra("debug_options", debugOptions);
        return intent;
    }

    @Override // p068f.b
    public final Object parseResult(int i3, Intent intent) {
        if (i3 == -1 && intent != null) {
            return intent.getStringExtra("hearing_test_results");
        }
        return null;
    }
}
