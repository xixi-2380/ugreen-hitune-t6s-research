package com.ugreen.iot.ui.user;

import android.content.Intent;
import android.net.Uri;
import kotlin.Metadata;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
final /* synthetic */ class PermissionActivity$createPermissionItem$1 extends FunctionReferenceImpl implements p051dc.a {
    public PermissionActivity$createPermissionItem$1(Object obj) {
        super(0, obj, PermissionActivity.class, "gotoDetailsSettings", "gotoDetailsSettings()V", 0);
    }

    @Override // p051dc.a
    public /* bridge */ /* synthetic */ Object invoke() {
        m498invoke();
        return kotlin.m.f33901a;
    }

    /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
    public final void m498invoke() {
        PermissionActivity permissionActivity = (PermissionActivity) this.receiver;
        int i3 = PermissionActivity.f28923o;
        permissionActivity.getClass();
        Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
        intent.setData(Uri.fromParts("package", permissionActivity.getPackageName(), null));
        permissionActivity.startActivity(intent);
    }
}
