package io.mimi.sdk.profile.cards;

import android.view.View;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.InterfaceC2084j;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a implements InterfaceC2084j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f31744a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ View f31745b;

    public /* synthetic */ a(int i3, View view) {
        this.f31744a = i3;
        this.f31745b = view;
    }

    @Override // kotlinx.coroutines.flow.InterfaceC2084j
    public final Object emit(Object obj, Continuation continuation) {
        switch (this.f31744a) {
            case 0:
                this.f31745b.setVisibility(!((Boolean) obj).booleanValue() ? 0 : 8);
                break;
            case 1:
                this.f31745b.setVisibility(((Boolean) obj).booleanValue() ? 0 : 8);
                break;
            case 2:
                this.f31745b.setVisibility(((Boolean) obj).booleanValue() ? 0 : 8);
                break;
            case 3:
                this.f31745b.setVisibility(((Boolean) obj).booleanValue() ? 0 : 8);
                break;
            case 4:
                this.f31745b.setVisibility(((Boolean) obj).booleanValue() ? 0 : 8);
                break;
            case 5:
                this.f31745b.setVisibility(((Boolean) obj).booleanValue() ? 0 : 8);
                break;
            default:
                this.f31745b.setVisibility(((Boolean) obj).booleanValue() ? 0 : 8);
                break;
        }
        return kotlin.m.f33901a;
    }
}
