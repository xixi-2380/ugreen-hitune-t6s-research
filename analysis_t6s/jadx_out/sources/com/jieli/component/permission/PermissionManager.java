package com.jieli.component.permission;

import T4.c;
import android.annotation.TargetApi;
import android.app.Activity;
import android.content.ComponentName;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.provider.Settings;
import android.text.TextUtils;
import com.jieli.component.BuildConfig;
import com.jieli.component.Logcat;
import com.jieli.component.utils.SystemUtil;
import java.util.ArrayList;
import org.eclipse.paho.client.mqttv3.internal.ClientDefaults;
import p055e0.b;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class PermissionManager {
    private static final int PERMISSION_REQUEST_CODE = 4369;
    public static final String TAG = "PermissionManager";
    private Activity mActivity;
    private PermissionActivity mPermissionActivity;
    private String[] mUseDeniedPermissions;
    private OnPermissionStateCallback onPermissionStateCallback;
    private String[] permissions;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public interface OnPermissionStateCallback {
        void onError(int i3, String str);

        void onFailed(boolean z10, String str, Intent intent);

        void onSuccess();
    }

    public PermissionManager(Activity activity) {
        this.mActivity = (Activity) SystemUtil.checkNotNull(activity);
    }

    private void callbackErrorEvent(int i3, String str) {
        OnPermissionStateCallback onPermissionStateCallback = this.onPermissionStateCallback;
        if (onPermissionStateCallback != null) {
            onPermissionStateCallback.onError(i3, str);
        }
        finishPermissionActivity();
    }

    private void callbackFailedEvent(String str) {
        callbackFailedEvent(false, str);
    }

    private void callbackSuccessEvent() {
        OnPermissionStateCallback onPermissionStateCallback = this.onPermissionStateCallback;
        if (onPermissionStateCallback != null) {
            onPermissionStateCallback.onSuccess();
        }
        finishPermissionActivity();
    }

    private void checkPermissions(String[] strArr, String[] strArr2) {
        if (strArr != null && strArr.length > 0) {
            requestPermissions(strArr);
            return;
        }
        if (strArr2 == null || strArr2.length <= 0) {
            callbackSuccessEvent();
            return;
        }
        for (String str : strArr2) {
            callbackFailedEvent(str);
        }
    }

    private void finishPermissionActivity() {
        PermissionActivity permissionActivity = this.mPermissionActivity;
        if (permissionActivity != null) {
            permissionActivity.finish();
            this.mPermissionActivity = null;
        }
    }

    @TargetApi(23)
    private void getDeniedPermissions(Activity activity, String[] strArr) {
        if (activity == null || strArr == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (String str : strArr) {
            int iA = c.a(activity, str);
            if (str.equals("android.permission.WRITE_SETTINGS")) {
                if (!Settings.System.canWrite(activity)) {
                    arrayList.add(str);
                }
            } else if (iA == -1) {
                arrayList.add(str);
            } else if (iA == -2) {
                if (b.o(activity, str)) {
                    arrayList.add(str);
                } else {
                    arrayList2.add(str);
                }
            }
        }
        if (arrayList2.size() > 0) {
            this.mUseDeniedPermissions = (String[]) arrayList2.toArray(new String[0]);
        }
        this.permissions = (String[]) arrayList.toArray(new String[0]);
    }

    private Intent getIntentByBrand() {
        String str = Build.MANUFACTURER;
        Logcat.e(TAG, str);
        if (TextUtils.isEmpty(str)) {
            return new Intent("android.settings.SETTINGS");
        }
        if (str.equalsIgnoreCase("Huawei")) {
            Intent intent = new Intent();
            intent.setFlags(ClientDefaults.MAX_MSG_SIZE);
            intent.putExtra("packageName", BuildConfig.LIBRARY_PACKAGE_NAME);
            intent.setComponent(new ComponentName("com.huawei.systemmanager", "com.huawei.permissionmanager.ui.MainActivity"));
            return intent;
        }
        if (str.equalsIgnoreCase("Meizu")) {
            Intent intent2 = new Intent("com.meizu.safe.security.SHOW_APPSEC");
            intent2.setFlags(ClientDefaults.MAX_MSG_SIZE);
            intent2.addCategory("android.intent.category.DEFAULT");
            intent2.putExtra("packageName", BuildConfig.LIBRARY_PACKAGE_NAME);
            return intent2;
        }
        if (str.equalsIgnoreCase("Xiaomi")) {
            Intent intent3 = new Intent("miui.intent.action.APP_PERM_EDITOR");
            intent3.setFlags(ClientDefaults.MAX_MSG_SIZE);
            intent3.setComponent(new ComponentName("com.miui.securitycenter", "com.miui.permcenter.permissions.AppPermissionsEditorActivity"));
            intent3.putExtra("extra_pkgname", BuildConfig.LIBRARY_PACKAGE_NAME);
            return intent3;
        }
        if (str.equalsIgnoreCase("Sony")) {
            Intent intent4 = new Intent();
            intent4.setFlags(ClientDefaults.MAX_MSG_SIZE);
            intent4.putExtra("packageName", BuildConfig.LIBRARY_PACKAGE_NAME);
            intent4.setComponent(new ComponentName("com.sonymobile.cta", "com.sonymobile.cta.SomcCTAMainActivity"));
            return intent4;
        }
        if (str.equalsIgnoreCase("OPPO")) {
            Intent intent5 = new Intent();
            intent5.setFlags(ClientDefaults.MAX_MSG_SIZE);
            intent5.putExtra("packageName", BuildConfig.LIBRARY_PACKAGE_NAME);
            intent5.setComponent(new ComponentName("com.color.safecenter", "com.color.safecenter.permission.PermissionManagerActivity"));
            return intent5;
        }
        if (str.equalsIgnoreCase("LG")) {
            Intent intent6 = new Intent("android.intent.action.MAIN");
            intent6.setFlags(ClientDefaults.MAX_MSG_SIZE);
            intent6.putExtra("packageName", BuildConfig.LIBRARY_PACKAGE_NAME);
            intent6.setComponent(new ComponentName("com.android.settings", "com.android.settings.Settings$AccessLockSummaryActivity"));
            return intent6;
        }
        if (!str.equalsIgnoreCase("Letv")) {
            return new Intent("android.settings.SETTINGS");
        }
        Intent intent7 = new Intent();
        intent7.setFlags(ClientDefaults.MAX_MSG_SIZE);
        intent7.putExtra("packageName", BuildConfig.LIBRARY_PACKAGE_NAME);
        intent7.setComponent(new ComponentName("com.letv.android.letvsafe", "com.letv.android.letvsafe.PermissionAndApps"));
        return intent7;
    }

    @TargetApi(23)
    private Intent getIntentByPermission(String str) {
        if (!str.equals("android.permission.WRITE_SETTINGS")) {
            return new Intent("android.settings.SETTINGS");
        }
        Intent intent = new Intent("android.settings.action.MANAGE_WRITE_SETTINGS");
        intent.setData(Uri.parse("package:" + this.mActivity.getApplication().getPackageName()));
        return intent;
    }

    @TargetApi(23)
    private void onPermissionStatus(Activity activity, int i3, String str) {
        if (activity == null || i3 == 0) {
            return;
        }
        if (!b.o(activity, str)) {
            callbackFailedEvent(str);
            return;
        }
        Logcat.w(TAG, "shouldShowRequestPermissionRationale 1:" + str);
        callbackFailedEvent(true, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onRequestResult(Activity activity, int i3, String[] strArr, int[] iArr) {
        if (activity != null && i3 == PERMISSION_REQUEST_CODE) {
            for (int i10 = 0; i10 < iArr.length; i10++) {
                if (iArr[i10] != 0) {
                    Logcat.e(TAG, "ret=" + iArr[i10] + "\tpermission=" + strArr[i10]);
                    onPermissionStatus(activity, iArr[i10], strArr[i10]);
                    return;
                }
            }
            Logcat.e(TAG, "PERMISSIONS are granted.");
            callbackSuccessEvent();
        }
    }

    @TargetApi(23)
    private void requestPermissions(final String[] strArr) {
        PermissionActivity permissionActivity = this.mPermissionActivity;
        if (permissionActivity == null) {
            PermissionActivity.goToPermissionActivity(this.mActivity, new IPermissionActivityCallback() { // from class: com.jieli.component.permission.PermissionManager.1
                @Override // com.jieli.component.permission.IPermissionActivityCallback
                public void onCreate(Activity activity) {
                    PermissionManager.this.mPermissionActivity = (PermissionActivity) activity;
                    b.n(PermissionManager.this.mPermissionActivity, strArr, PermissionManager.PERMISSION_REQUEST_CODE);
                }

                @Override // com.jieli.component.permission.IPermissionActivityCallback
                public void onDestroy() {
                    PermissionManager.this.mPermissionActivity = null;
                }

                @Override // com.jieli.component.permission.IPermissionActivityCallback
                public void onRequestPermissionsResult(int i3, String[] strArr2, int[] iArr) {
                    PermissionManager permissionManager = PermissionManager.this;
                    permissionManager.onRequestResult(permissionManager.mPermissionActivity, i3, strArr2, iArr);
                }

                @Override // com.jieli.component.permission.IPermissionActivityCallback
                public void onResume() {
                }
            });
        } else {
            b.n(permissionActivity, strArr, PERMISSION_REQUEST_CODE);
        }
    }

    public static PermissionManager with(Activity activity) {
        return new PermissionManager(activity);
    }

    public PermissionManager callback(OnPermissionStateCallback onPermissionStateCallback) {
        this.onPermissionStateCallback = onPermissionStateCallback;
        return this;
    }

    public PermissionManager permissions(String[] strArr) {
        this.permissions = strArr;
        return this;
    }

    public void release() {
        this.onPermissionStateCallback = null;
        finishPermissionActivity();
        this.mActivity = null;
    }

    public void request() {
        getDeniedPermissions(this.mActivity, this.permissions);
        checkPermissions(this.permissions, this.mUseDeniedPermissions);
    }

    private void callbackFailedEvent(boolean z10, String str) {
        OnPermissionStateCallback onPermissionStateCallback = this.onPermissionStateCallback;
        if (onPermissionStateCallback != null) {
            onPermissionStateCallback.onFailed(z10, str, getIntentByPermission(str));
        }
        finishPermissionActivity();
    }
}
