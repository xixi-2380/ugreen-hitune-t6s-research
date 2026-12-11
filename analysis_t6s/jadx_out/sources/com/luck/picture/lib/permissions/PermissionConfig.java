package com.luck.picture.lib.permissions;

import android.content.Context;
import com.luck.picture.lib.config.SelectMimeType;
import com.luck.picture.lib.utils.SdkVersionUtils;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class PermissionConfig {
    public static final String READ_EXTERNAL_STORAGE = "android.permission.READ_EXTERNAL_STORAGE";
    public static final String READ_MEDIA_AUDIO = "android.permission.READ_MEDIA_AUDIO";
    public static final String READ_MEDIA_IMAGES = "android.permission.READ_MEDIA_IMAGES";
    public static final String READ_MEDIA_VIDEO = "android.permission.READ_MEDIA_VIDEO";
    public static final String READ_MEDIA_VISUAL_USER_SELECTED = "android.permission.READ_MEDIA_VISUAL_USER_SELECTED";
    public static final String WRITE_EXTERNAL_STORAGE = "android.permission.WRITE_EXTERNAL_STORAGE";
    public static String[] CURRENT_REQUEST_PERMISSION = new String[0];
    public static final String[] CAMERA = {"android.permission.CAMERA"};

    public static String[] getReadPermissionArray(Context context, int i3) {
        if (!SdkVersionUtils.isUPSIDE_DOWN_CAKE()) {
            if (!SdkVersionUtils.isTIRAMISU()) {
                return new String[]{READ_EXTERNAL_STORAGE, WRITE_EXTERNAL_STORAGE};
            }
            int i10 = context.getApplicationInfo().targetSdkVersion;
            if (i3 == SelectMimeType.ofImage()) {
                return i10 >= 33 ? new String[]{READ_MEDIA_IMAGES} : new String[]{READ_EXTERNAL_STORAGE};
            }
            if (i3 == SelectMimeType.ofVideo()) {
                return i10 >= 33 ? new String[]{READ_MEDIA_VIDEO} : new String[]{READ_EXTERNAL_STORAGE};
            }
            if (i3 == SelectMimeType.ofAudio()) {
                return i10 >= 33 ? new String[]{READ_MEDIA_AUDIO} : new String[]{READ_EXTERNAL_STORAGE};
            }
            return i10 >= 33 ? new String[]{READ_MEDIA_IMAGES, READ_MEDIA_VIDEO} : new String[]{READ_EXTERNAL_STORAGE};
        }
        int i11 = context.getApplicationInfo().targetSdkVersion;
        if (i3 == SelectMimeType.ofImage()) {
            if (i11 >= 34) {
                return new String[]{READ_MEDIA_VISUAL_USER_SELECTED, READ_MEDIA_IMAGES};
            }
            return i11 == 33 ? new String[]{READ_MEDIA_IMAGES} : new String[]{READ_EXTERNAL_STORAGE};
        }
        if (i3 == SelectMimeType.ofVideo()) {
            if (i11 >= 34) {
                return new String[]{READ_MEDIA_VISUAL_USER_SELECTED, READ_MEDIA_VIDEO};
            }
            return i11 == 33 ? new String[]{READ_MEDIA_VIDEO} : new String[]{READ_EXTERNAL_STORAGE};
        }
        if (i3 == SelectMimeType.ofAudio()) {
            return i11 >= 33 ? new String[]{READ_MEDIA_AUDIO} : new String[]{READ_EXTERNAL_STORAGE};
        }
        if (i11 >= 34) {
            return new String[]{READ_MEDIA_VISUAL_USER_SELECTED, READ_MEDIA_IMAGES, READ_MEDIA_VIDEO};
        }
        return i11 == 33 ? new String[]{READ_MEDIA_IMAGES, READ_MEDIA_VIDEO} : new String[]{READ_EXTERNAL_STORAGE};
    }
}
