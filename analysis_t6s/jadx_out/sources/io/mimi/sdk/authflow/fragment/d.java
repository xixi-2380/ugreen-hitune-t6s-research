package io.mimi.sdk.authflow.fragment;

import io.mimi.sdk.ux.flow.p;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.collections.t;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lio/mimi/sdk/authflow/fragment/d;", "Lio/mimi/sdk/authflow/fragment/b;", "<init>", "()V", "libauthflow_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class d extends b {
    @Override // io.mimi.sdk.authflow.fragment.b
    public final io.mimi.sdk.ux.flow.d m() {
        return new io.mimi.sdk.ux.flow.d(t.b0(Arrays.copyOf(new p[]{new io.mimi.sdk.authflow.step.signup.welcome.a(), new io.mimi.sdk.authflow.step.signup.details.a(), new io.mimi.sdk.authflow.step.signup.password.a(), new io.mimi.sdk.authflow.step.signup.terms.b(), new io.mimi.sdk.authflow.step.signup.result.a()}, 5)));
    }
}
