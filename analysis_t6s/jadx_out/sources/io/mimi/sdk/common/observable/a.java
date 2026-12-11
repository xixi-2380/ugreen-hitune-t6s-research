package io.mimi.sdk.common.observable;

import io.mimi.sdk.profile.results.issues.TestResultIssuesDialogFragment;
import io.mimi.sdk.ux.flow.NavigationEvent;
import io.mimi.sdk.ux.flow.l;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.internal.h;
import kotlin.m;
import kotlinx.coroutines.flow.InterfaceC2084j;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a implements InterfaceC2084j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f31317a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f31318b;
    public final /* synthetic */ Object c;

    public /* synthetic */ a(int i3, Object obj, Object obj2) {
        this.f31317a = i3;
        this.f31318b = obj;
        this.c = obj2;
    }

    @Override // kotlinx.coroutines.flow.InterfaceC2084j
    public final Object emit(Object obj, Continuation continuation) {
        switch (this.f31317a) {
            case 0:
                Object objA = c.a((c) this.f31318b, (b) this.c, obj, continuation);
                return objA == CoroutineSingletons.COROUTINE_SUSPENDED ? objA : m.f33901a;
            default:
                io.mimi.sdk.profile.results.issues.e eVar = (io.mimi.sdk.profile.results.issues.e) obj;
                TestResultIssuesDialogFragment testResultIssuesDialogFragment = (TestResultIssuesDialogFragment) this.f31318b;
                if (eVar instanceof io.mimi.sdk.profile.results.issues.d) {
                    ((l) testResultIssuesDialogFragment.f31936d.getValue()).i(NavigationEvent.TEST_FLOW);
                } else if (h.b(eVar, io.mimi.sdk.profile.results.issues.c.f31940a)) {
                    ((p186ob.c) this.c).f36322b.setEnabled(((Boolean) testResultIssuesDialogFragment.m().f31948i.f35163a.getValue()).booleanValue());
                }
                return m.f33901a;
        }
    }
}
