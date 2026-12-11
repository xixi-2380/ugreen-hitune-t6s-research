package io.mimi.sdk.common.observable;

import androidx.p011lifecycle.N;
import io.mimi.sdk.processing.j;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.m;
import kotlinx.coroutines.channels.p;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class d implements f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f31325a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f31326b;

    public /* synthetic */ d(Object obj, int i3) {
        this.f31325a = i3;
        this.f31326b = obj;
    }

    @Override // io.mimi.sdk.common.observable.f
    public final Object emit(Object obj, Continuation continuation) {
        switch (this.f31325a) {
            case 0:
                ((p) this.f31326b).g(obj);
                break;
            case 1:
                ((Function1) this.f31326b).invoke((j) obj);
                break;
            default:
                ((N) this.f31326b).i(obj);
                break;
        }
        return m.f33901a;
    }
}
