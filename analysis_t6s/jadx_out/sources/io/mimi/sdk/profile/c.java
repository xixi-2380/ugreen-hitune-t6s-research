package io.mimi.sdk.profile;

import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.InterfaceC2084j;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class c implements InterfaceC2084j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f31694a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ MimiProfileFragment f31695b;

    public /* synthetic */ c(MimiProfileFragment mimiProfileFragment, int i3) {
        this.f31694a = i3;
        this.f31695b = mimiProfileFragment;
    }

    @Override // kotlinx.coroutines.flow.InterfaceC2084j
    public final Object emit(Object obj, Continuation continuation) {
        switch (this.f31694a) {
            case 0:
                this.f31695b.handleProfileRootScreenEvent((g) obj);
                break;
            default:
                this.f31695b.handleTestFlowNavigationEvent();
                break;
        }
        return kotlin.m.f33901a;
    }
}
