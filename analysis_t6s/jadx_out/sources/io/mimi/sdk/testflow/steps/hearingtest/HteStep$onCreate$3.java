package io.mimi.sdk.testflow.steps.hearingtest;

import b3.s;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.m;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
final /* synthetic */ class HteStep$onCreate$3 extends FunctionReferenceImpl implements Function1 {
    public HteStep$onCreate$3(Object obj) {
        super(1, obj, b.class, "hteSetResponding", "hteSetResponding(Z)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke(((Boolean) obj).booleanValue());
        return m.f33901a;
    }

    public final void invoke(boolean z10) {
        b bVar = (b) this.receiver;
        s sVar = b.f32274H;
        bVar.t(z10);
    }
}
