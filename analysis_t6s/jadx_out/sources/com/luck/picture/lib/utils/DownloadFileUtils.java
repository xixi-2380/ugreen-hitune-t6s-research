package com.luck.picture.lib.utils;

import android.content.ContentValues;
import android.content.Context;
import android.net.Uri;
import android.os.Environment;
import android.provider.MediaStore;
import android.text.TextUtils;
import com.luck.picture.lib.basic.PictureContentResolver;
import com.luck.picture.lib.config.PictureMimeType;
import com.luck.picture.lib.interfaces.OnCallbackListener;
import com.luck.picture.lib.thread.PictureThreadUtils;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.net.URL;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class DownloadFileUtils {
    public static void saveLocalFile(final Context context, final String str, final String str2, final OnCallbackListener<String> onCallbackListener) {
        PictureThreadUtils.executeByIo(new PictureThreadUtils.SimpleTask<String>() { // from class: com.luck.picture.lib.utils.DownloadFileUtils.1
            @Override // com.luck.picture.lib.thread.PictureThreadUtils.Task
            public String doInBackground() {
                Uri uriInsert;
                InputStream inputStreamOpenInputStream;
                try {
                    ContentValues contentValues = new ContentValues();
                    String string = ValueOf.toString(Long.valueOf(System.currentTimeMillis()));
                    if (PictureMimeType.isHasAudio(str2)) {
                        contentValues.put("_display_name", DateUtils.getCreateFileName("AUD_"));
                        contentValues.put("mime_type", (TextUtils.isEmpty(str2) || str2.startsWith(PictureMimeType.MIME_TYPE_PREFIX_VIDEO) || str2.startsWith(PictureMimeType.MIME_TYPE_PREFIX_IMAGE)) ? "audio/mpeg" : str2);
                        if (SdkVersionUtils.isQ()) {
                            contentValues.put("datetaken", string);
                            contentValues.put("relative_path", Environment.DIRECTORY_MUSIC);
                        } else {
                            contentValues.put("_data", (TextUtils.equals(Environment.getExternalStorageState(), "mounted") ? Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_MUSIC) : new File(FileDirMap.getFileDirPath(context, 3))).getAbsolutePath() + File.separator + DateUtils.getCreateFileName("AUD_") + PictureMimeType.AMR);
                        }
                        uriInsert = context.getContentResolver().insert(MediaStore.Audio.Media.EXTERNAL_CONTENT_URI, contentValues);
                    } else if (PictureMimeType.isHasVideo(str2)) {
                        contentValues.put("_display_name", DateUtils.getCreateFileName("VID_"));
                        contentValues.put("mime_type", (TextUtils.isEmpty(str2) || str2.startsWith("audio") || str2.startsWith(PictureMimeType.MIME_TYPE_PREFIX_IMAGE)) ? "video/mp4" : str2);
                        if (SdkVersionUtils.isQ()) {
                            contentValues.put("datetaken", string);
                            contentValues.put("relative_path", Environment.DIRECTORY_MOVIES);
                        } else {
                            contentValues.put("_data", (TextUtils.equals(Environment.getExternalStorageState(), "mounted") ? Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_MOVIES) : new File(FileDirMap.getFileDirPath(context, 2))).getAbsolutePath() + File.separator + DateUtils.getCreateFileName("VID_") + PictureMimeType.MP4);
                        }
                        uriInsert = context.getContentResolver().insert(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, contentValues);
                    } else {
                        contentValues.put("_display_name", DateUtils.getCreateFileName("IMG_"));
                        contentValues.put("mime_type", (TextUtils.isEmpty(str2) || str2.startsWith("audio") || str2.startsWith(PictureMimeType.MIME_TYPE_PREFIX_VIDEO)) ? "image/jpeg" : str2);
                        if (SdkVersionUtils.isQ()) {
                            contentValues.put("datetaken", string);
                            contentValues.put("relative_path", PictureMimeType.DCIM);
                        } else if (PictureMimeType.isHasGif(str2) || PictureMimeType.isUrlHasGif(str)) {
                            contentValues.put("_data", (TextUtils.equals(Environment.getExternalStorageState(), "mounted") ? Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES) : new File(FileDirMap.getFileDirPath(context, 1))).getAbsolutePath() + File.separator + DateUtils.getCreateFileName("IMG_") + PictureMimeType.GIF);
                        }
                        uriInsert = context.getContentResolver().insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, contentValues);
                    }
                    if (uriInsert == null) {
                        return null;
                    }
                    if (PictureMimeType.isHasHttp(str)) {
                        inputStreamOpenInputStream = new URL(str).openStream();
                    } else {
                        inputStreamOpenInputStream = PictureMimeType.isContent(str) ? PictureContentResolver.openInputStream(context, Uri.parse(str)) : new FileInputStream(str);
                    }
                    if (PictureFileUtils.writeFileFromIS(inputStreamOpenInputStream, PictureContentResolver.openOutputStream(context, uriInsert))) {
                        return PictureFileUtils.getPath(context, uriInsert);
                    }
                    return null;
                } catch (Exception e10) {
                    e10.printStackTrace();
                    return null;
                }
            }

            @Override // com.luck.picture.lib.thread.PictureThreadUtils.Task
            public void onSuccess(String str3) {
                PictureThreadUtils.cancel(this);
                OnCallbackListener onCallbackListener2 = onCallbackListener;
                if (onCallbackListener2 != null) {
                    onCallbackListener2.onCall(str3);
                }
            }
        });
    }
}
