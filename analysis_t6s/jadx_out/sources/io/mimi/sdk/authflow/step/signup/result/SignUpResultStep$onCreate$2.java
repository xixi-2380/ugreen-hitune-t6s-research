package io.mimi.sdk.authflow.step.signup.result;

import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.m;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
final /* synthetic */ class SignUpResultStep$onCreate$2 extends FunctionReferenceImpl implements Function1 {
    public SignUpResultStep$onCreate$2(Object obj) {
        super(1, obj, a.class, "close", "close(Ljava/lang/Integer;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((Integer) obj);
        return m.f33901a;
    }

    public final void invoke(Integer num) {
        a.p((a) this.receiver, num);
    }
}
