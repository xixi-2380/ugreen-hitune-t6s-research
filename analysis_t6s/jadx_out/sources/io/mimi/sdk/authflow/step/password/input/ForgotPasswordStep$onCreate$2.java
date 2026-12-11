package io.mimi.sdk.authflow.step.password.input;

import kotlin.Metadata;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
final /* synthetic */ class ForgotPasswordStep$onCreate$2 extends FunctionReferenceImpl implements p051dc.a {
    public ForgotPasswordStep$onCreate$2(Object obj) {
        super(0, obj, a.class, "goBack", "goBack()Z", 0);
    }

    @Override // p051dc.a
    public final Boolean invoke() {
        a aVar = (a) this.receiver;
        int i3 = a.f31256p;
        return Boolean.valueOf(aVar.d().h());
    }
}
