package com.ugreen.iot.ui.user;

import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.ugreen.iot.R;
import com.ugreen.iot.adapter.C1539c;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, d2 = {"Lcom/ugreen/iot/ui/user/PermissionActivity;", "Lcom/ugreen/iot/base/k;", "LF9/r;", "<init>", "()V", "app_domesticProd"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class PermissionActivity extends com.ugreen.iot.base.k {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final /* synthetic */ int f28923o = 0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final C1539c f28924n;

    public PermissionActivity() {
        super(1);
        this.f28924n = new C1539c(3);
    }

    @Override // com.ugreen.iot.base.o
    public final void D(Bundle bundle) {
        setTitle(getString(R.string.permission_title));
        RecyclerView recyclerView = ((F9.r) B()).f2009b;
        recyclerView.setLayoutManager(new LinearLayoutManager(1, false));
        recyclerView.setAdapter(this.f28924n);
    }

    public final com.ugreen.iot.adapter.H H(String str, String str2, boolean z10) {
        String string = getString(z10 ? R.string.permission_status_enabled : R.string.permission_status_disabled);
        kotlin.jvm.internal.h.f(string, "getString(...)");
        return new com.ugreen.iot.adapter.H(str, str2, string, z10 ? R.color.color_font_secondary : R.color.color_font_success, new PermissionActivity$createPermissionItem$1(this));
    }

    @Override // androidx.fragment.app.M, android.app.Activity
    public final void onResume() {
        super.onResume();
        String string = Build.VERSION.SDK_INT >= 31 ? getString(R.string.permission_rationale_map_location) : getString(R.string.permission_rationale_location);
        kotlin.jvm.internal.h.d(string);
        String string2 = getString(R.string.bluetooth);
        kotlin.jvm.internal.h.f(string2, "getString(...)");
        String string3 = getString(R.string.bluetooth_permission_tip);
        kotlin.jvm.internal.h.f(string3, "getString(...)");
        com.ugreen.iot.adapter.H H2 = H(string2, string3, com.ugreen.common.utils.n.d(this));
        String string4 = getString(R.string.location_access_title);
        kotlin.jvm.internal.h.f(string4, "getString(...)");
        com.ugreen.iot.adapter.H H10 = H(string4, string, com.ugreen.common.utils.n.b(this));
        String string5 = getString(R.string.microphone);
        kotlin.jvm.internal.h.f(string5, "getString(...)");
        String string6 = getString(R.string.microphone_permission_tip);
        kotlin.jvm.internal.h.f(string6, "getString(...)");
        com.ugreen.iot.adapter.H H11 = H(string5, string6, com.ugreen.common.utils.n.c(this));
        String string7 = getString(R.string.camera);
        kotlin.jvm.internal.h.f(string7, "getString(...)");
        String string8 = getString(R.string.camera_permission_tip);
        kotlin.jvm.internal.h.f(string8, "getString(...)");
        this.f28924n.a(kotlin.collections.t.b0(H2, H10, H11, H(string7, string8, checkSelfPermission("android.permission.CAMERA") == 0)), null);
    }

    @Override // com.ugreen.iot.base.o
    public final p015b1.a x() {
        View viewInflate = getLayoutInflater().inflate(R.layout.activity_permission, (ViewGroup) null, false);
        if (viewInflate == null) {
            throw new NullPointerException("rootView");
        }
        RecyclerView recyclerView = (RecyclerView) viewInflate;
        return new F9.r(recyclerView, recyclerView);
    }

    @Override // com.ugreen.iot.base.o
    public final void C() {
    }
}
