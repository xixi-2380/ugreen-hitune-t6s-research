package com.ugreen.common.base;

import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.h;
import kotlinx.coroutines.flow.InterfaceC2084j;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class d implements InterfaceC2084j, kotlin.jvm.internal.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f27557a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Function2 f27558b;

    public d(Function2 function, int i3) {
        this.f27557a = i3;
        switch (i3) {
            case 1:
                h.g(function, "function");
                this.f27558b = function;
                break;
            case 2:
                h.g(function, "function");
                this.f27558b = function;
                break;
            case 3:
                h.g(function, "function");
                this.f27558b = function;
                break;
            default:
                h.g(function, "function");
                this.f27558b = function;
                break;
        }
    }

    @Override // kotlinx.coroutines.flow.InterfaceC2084j
    public final /* synthetic */ Object emit(Object obj, Continuation continuation) {
        switch (this.f27557a) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
        }
        return this.f27558b.invoke(obj, continuation);
    }

    public final boolean equals(Object obj) {
        switch (this.f27557a) {
            case 0:
                if (!(obj instanceof InterfaceC2084j) || !(obj instanceof kotlin.jvm.internal.e)) {
                    return false;
                }
                return h.b(this.f27558b, ((kotlin.jvm.internal.e) obj).getFunctionDelegate());
            case 1:
                if (!(obj instanceof InterfaceC2084j) || !(obj instanceof kotlin.jvm.internal.e)) {
                    return false;
                }
                return h.b(this.f27558b, ((kotlin.jvm.internal.e) obj).getFunctionDelegate());
            case 2:
                if (!(obj instanceof InterfaceC2084j) || !(obj instanceof kotlin.jvm.internal.e)) {
                    return false;
                }
                return h.b(this.f27558b, ((kotlin.jvm.internal.e) obj).getFunctionDelegate());
            default:
                if (!(obj instanceof InterfaceC2084j) || !(obj instanceof kotlin.jvm.internal.e)) {
                    return false;
                }
                return h.b(this.f27558b, ((kotlin.jvm.internal.e) obj).getFunctionDelegate());
        }
    }

    @Override // kotlin.jvm.internal.e
    public final kotlin.a getFunctionDelegate() {
        switch (this.f27557a) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
        }
        return this.f27558b;
    }

    public final int hashCode() {
        switch (this.f27557a) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
        }
        return this.f27558b.hashCode();
    }
}
