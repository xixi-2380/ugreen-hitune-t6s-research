package io.mimi.sdk.authflow.fragment;

import android.os.Bundle;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lio/mimi/sdk/authflow/fragment/c;", "Lio/mimi/sdk/authflow/fragment/b;", "<init>", "()V", "libauthflow_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
public final class c extends b {
    @Override // io.mimi.sdk.authflow.fragment.b
    public final io.mimi.sdk.ux.flow.d m() {
        Bundle arguments = getArguments();
        String string = arguments != null ? arguments.getString("user_name") : null;
        Bundle arguments2 = getArguments();
        String string2 = arguments2 != null ? arguments2.getString("pass") : null;
        Bundle arguments3 = getArguments();
        boolean z10 = false;
        if (arguments3 != null && arguments3.getBoolean("opened_from_sign_up")) {
            z10 = true;
        }
        return p000a.b.M(string, string2, z10);
    }
}
