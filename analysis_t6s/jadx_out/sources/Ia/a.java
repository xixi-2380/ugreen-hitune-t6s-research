package Ia;

import android.os.Bundle;
import androidx.fragment.app.M;
import io.mimi.sdk.authflow.fragment.c;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class a {
    public static void a(M m2) {
        c cVar = new c();
        Bundle bundle = new Bundle();
        bundle.putString("user_name", null);
        bundle.putString("pass", null);
        bundle.putBoolean("opened_from_sign_up", false);
        cVar.setArguments(bundle);
        cVar.show(m2.getSupportFragmentManager(), "auth_flow_login");
    }
}
