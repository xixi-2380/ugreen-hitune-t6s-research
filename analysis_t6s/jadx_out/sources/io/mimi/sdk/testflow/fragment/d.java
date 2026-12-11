package io.mimi.sdk.testflow.fragment;

import io.mimi.sdk.testflow.activity.usecase.n;
import io.mimi.sdk.ux.util.ActivityIndicator$State;
import kotlin.coroutines.Continuation;
import kotlin.m;
import kotlinx.coroutines.flow.InterfaceC2084j;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class d implements InterfaceC2084j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f32086a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ TestFlowInitializationFragment f32087b;

    public /* synthetic */ d(TestFlowInitializationFragment testFlowInitializationFragment, int i3) {
        this.f32086a = i3;
        this.f32087b = testFlowInitializationFragment;
    }

    @Override // kotlinx.coroutines.flow.InterfaceC2084j
    public final Object emit(Object obj, Continuation continuation) {
        switch (this.f32086a) {
            case 0:
                c cVar = (c) obj;
                boolean z10 = cVar instanceof b;
                TestFlowInitializationFragment testFlowInitializationFragment = this.f32087b;
                if (z10) {
                    TestFlowInitializationFragment.i(testFlowInitializationFragment, ActivityIndicator$State.RUNNING);
                } else if (cVar instanceof a) {
                    TestFlowInitializationFragment.i(testFlowInitializationFragment, ActivityIndicator$State.FAILURE);
                }
                break;
            default:
                ((io.mimi.sdk.testflow.activity.c) this.f32087b.c.getValue()).l((n) obj);
                break;
        }
        return m.f33901a;
    }
}
