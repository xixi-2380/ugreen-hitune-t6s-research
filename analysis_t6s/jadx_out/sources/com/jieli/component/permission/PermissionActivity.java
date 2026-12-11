package com.jieli.component.permission;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import org.eclipse.paho.client.mqttv3.internal.ClientDefaults;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class PermissionActivity extends Activity {
    private static final String TAG = "PermissionActivity";
    private static IPermissionActivityCallback mCallback;

    public static void goToPermissionActivity(Context context, IPermissionActivityCallback iPermissionActivityCallback) {
        mCallback = iPermissionActivityCallback;
        Intent intent = new Intent(context, (Class<?>) PermissionActivity.class);
        intent.addFlags(ClientDefaults.MAX_MSG_SIZE);
        context.startActivity(intent);
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        IPermissionActivityCallback iPermissionActivityCallback = mCallback;
        if (iPermissionActivityCallback != null) {
            iPermissionActivityCallback.onCreate(this);
        }
    }

    @Override // android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        IPermissionActivityCallback iPermissionActivityCallback = mCallback;
        if (iPermissionActivityCallback != null) {
            iPermissionActivityCallback.onDestroy();
        }
    }

    @Override // android.app.Activity
    public void onRequestPermissionsResult(int i3, String[] strArr, int[] iArr) {
        super.onRequestPermissionsResult(i3, strArr, iArr);
        IPermissionActivityCallback iPermissionActivityCallback = mCallback;
        if (iPermissionActivityCallback != null) {
            iPermissionActivityCallback.onRequestPermissionsResult(i3, strArr, iArr);
        }
    }

    @Override // android.app.Activity
    public void onResume() {
        super.onResume();
        IPermissionActivityCallback iPermissionActivityCallback = mCallback;
        if (iPermissionActivityCallback != null) {
            iPermissionActivityCallback.onResume();
        }
    }
}
