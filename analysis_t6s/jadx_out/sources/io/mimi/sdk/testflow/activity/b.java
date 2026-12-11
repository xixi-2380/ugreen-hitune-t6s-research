package io.mimi.sdk.testflow.activity;

import androidx.p011lifecycle.A;
import io.mimi.sdk.ux.flow.g;
import kotlinx.coroutines.D;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ TestFlowActivity f32036a;

    public b(TestFlowActivity testFlowActivity) {
        this.f32036a = testFlowActivity;
    }

    @Override // io.mimi.sdk.ux.flow.g
    public final void b() {
        int i3 = TestFlowActivity.f32030g;
        c cVarG = this.f32036a.g();
        D.A(A.j(cVarG), null, null, new TestFlowViewModel$finalizeTest$1(cVarG, null), 3);
    }

    @Override // io.mimi.sdk.ux.flow.g
    public final void a() {
    }
}
