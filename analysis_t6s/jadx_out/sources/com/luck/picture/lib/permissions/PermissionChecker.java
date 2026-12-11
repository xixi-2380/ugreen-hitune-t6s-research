package com.luck.picture.lib.permissions;

import T4.c;
import android.app.Activity;
import android.content.Context;
import androidx.fragment.app.H;
import androidx.fragment.app.M;
import com.luck.picture.lib.basic.PictureCommonFragment;
import com.luck.picture.lib.config.SelectMimeType;
import com.luck.picture.lib.utils.ActivityCompatHelper;
import com.luck.picture.lib.utils.SdkVersionUtils;
import com.luck.picture.lib.utils.SpUtils;
import java.util.ArrayList;
import java.util.List;
import p055e0.b;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class PermissionChecker {
    private static final int REQUEST_CODE = 10086;
    private static PermissionChecker mInstance;

    private PermissionChecker() {
    }

    public static boolean checkSelfPermission(Context context, String[] strArr) {
        if (strArr == null) {
            return true;
        }
        for (String str : strArr) {
            if (c.a(context.getApplicationContext(), str) != 0) {
                return false;
            }
        }
        return true;
    }

    public static PermissionChecker getInstance() {
        if (mInstance == null) {
            synchronized (PermissionChecker.class) {
                try {
                    if (mInstance == null) {
                        mInstance = new PermissionChecker();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return mInstance;
    }

    public static boolean isCheckCamera(Context context) {
        return checkSelfPermission(context, new String[]{"android.permission.CAMERA"});
    }

    public static boolean isCheckReadAudio(Context context) {
        return checkSelfPermission(context, new String[]{PermissionConfig.READ_MEDIA_AUDIO});
    }

    public static boolean isCheckReadExternalStorage(Context context) {
        return checkSelfPermission(context, new String[]{PermissionConfig.READ_EXTERNAL_STORAGE});
    }

    public static boolean isCheckReadImages(Context context) {
        return checkSelfPermission(context, new String[]{PermissionConfig.READ_MEDIA_IMAGES});
    }

    public static boolean isCheckReadStorage(int i3, Context context) {
        if (!SdkVersionUtils.isTIRAMISU()) {
            return isCheckReadExternalStorage(context);
        }
        if (i3 == SelectMimeType.ofImage()) {
            return isCheckReadImages(context);
        }
        if (i3 == SelectMimeType.ofVideo()) {
            return isCheckReadVideo(context);
        }
        if (i3 == SelectMimeType.ofAudio()) {
            return isCheckReadAudio(context);
        }
        return isCheckReadImages(context) && isCheckReadVideo(context);
    }

    public static boolean isCheckReadVideo(Context context) {
        return checkSelfPermission(context, new String[]{PermissionConfig.READ_MEDIA_VIDEO});
    }

    public static boolean isCheckSelfPermission(Context context, String[] strArr) {
        return checkSelfPermission(context, strArr);
    }

    public static boolean isCheckWriteExternalStorage(Context context) {
        return checkSelfPermission(context, new String[]{PermissionConfig.WRITE_EXTERNAL_STORAGE});
    }

    public void onRequestPermissionsResult(Context context, String[] strArr, int[] iArr, PermissionResultCallback permissionResultCallback) {
        Activity activity = (Activity) context;
        for (String str : strArr) {
            SpUtils.putBoolean(context, str, b.o(activity, str));
        }
        if (PermissionUtil.isAllGranted(context, strArr, iArr)) {
            permissionResultCallback.onGranted();
        } else {
            permissionResultCallback.onDenied();
        }
    }

    public void requestPermissions(H h10, String[] strArr, PermissionResultCallback permissionResultCallback) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(strArr);
        requestPermissions(h10, arrayList, REQUEST_CODE, permissionResultCallback);
    }

    public void requestPermissions(H h10, List<String[]> list, PermissionResultCallback permissionResultCallback) {
        requestPermissions(h10, list, REQUEST_CODE, permissionResultCallback);
    }

    private void requestPermissions(H h10, List<String[]> list, int i3, PermissionResultCallback permissionResultCallback) {
        if (!ActivityCompatHelper.isDestroy(h10.getActivity()) && (h10 instanceof PictureCommonFragment)) {
            M activity = h10.getActivity();
            ArrayList arrayList = new ArrayList();
            for (String[] strArr : list) {
                for (String str : strArr) {
                    if (c.a(activity, str) != 0) {
                        arrayList.add(str);
                    }
                }
            }
            if (arrayList.size() <= 0) {
                if (permissionResultCallback != null) {
                    permissionResultCallback.onGranted();
                }
            } else {
                ((PictureCommonFragment) h10).setPermissionsResultAction(permissionResultCallback);
                String[] strArr2 = new String[arrayList.size()];
                arrayList.toArray(strArr2);
                h10.requestPermissions(strArr2, i3);
                b.n(activity, strArr2, i3);
            }
        }
    }
}
