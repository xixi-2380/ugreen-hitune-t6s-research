package com.ugreen.iot.viewModel;

import java.util.List;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.InterfaceC2084j;
import kotlinx.coroutines.flow.U0;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class D0 implements InterfaceC2084j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f29112a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ E0 f29113b;

    public /* synthetic */ D0(E0 e10, int i3) {
        this.f29112a = i3;
        this.f29113b = e10;
    }

    @Override // kotlinx.coroutines.flow.InterfaceC2084j
    public final Object emit(Object obj, Continuation continuation) {
        Object value;
        C0 setState;
        Object value2;
        C0 setState2;
        switch (this.f29112a) {
            case 0:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                E0 e10 = this.f29113b;
                if (!e10.f29205i) {
                    U0 u3 = e10.f29201e;
                    do {
                        value = u3.getValue();
                        setState = (C0) ((InterfaceC1618g) value);
                        kotlin.jvm.internal.h.g(setState, "$this$setState");
                    } while (!u3.j(value, C0.a(setState, false, false, false, false, false, false, zBooleanValue, null, null, null, 959)));
                }
                break;
            case 1:
                List list = (List) obj;
                E0 e11 = this.f29113b;
                if (!e11.f29205i) {
                    U0 u5 = e11.f29201e;
                    do {
                        value2 = u5.getValue();
                        setState2 = (C0) ((InterfaceC1618g) value2);
                        kotlin.jvm.internal.h.g(setState2, "$this$setState");
                    } while (!u5.j(value2, C0.a(setState2, false, false, false, false, false, false, false, list, null, null, 895)));
                }
                break;
            default:
                E0.n(this.f29113b, (List) obj);
                break;
        }
        return kotlin.m.f33901a;
    }
}
