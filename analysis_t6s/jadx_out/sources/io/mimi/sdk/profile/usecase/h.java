package io.mimi.sdk.profile.usecase;

import com.ugreen.uikit.dialog.C1708g;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlinx.coroutines.flow.InterfaceC2082i;
import kotlinx.coroutines.flow.InterfaceC2084j;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class h implements InterfaceC2082i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f32019a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ C1708g f32020b;

    public /* synthetic */ h(C1708g c1708g, int i3) {
        this.f32019a = i3;
        this.f32020b = c1708g;
    }

    @Override // kotlinx.coroutines.flow.InterfaceC2082i
    public final Object c(InterfaceC2084j interfaceC2084j, Continuation continuation) {
        switch (this.f32019a) {
            case 0:
                Object objC = this.f32020b.c(new g(interfaceC2084j), continuation);
                return objC == CoroutineSingletons.COROUTINE_SUSPENDED ? objC : kotlin.m.f33901a;
            default:
                Object objC2 = this.f32020b.c(new i(interfaceC2084j), continuation);
                return objC2 == CoroutineSingletons.COROUTINE_SUSPENDED ? objC2 : kotlin.m.f33901a;
        }
    }
}
