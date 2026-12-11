package com.joygem.opus.manager;

import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.facebook.react.views.progressbar.ReactProgressBarViewManager;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\n\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0002H&¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\fH&¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/joygem/opus/manager/OpusSwitchFileCallback;", "", "", "filePath", "Lkotlin/m;", "onSuccess", "(Ljava/lang/String;)V", "", TmpConstant.PAYLOAD_CODE, "message", "onFailed", "(ILjava/lang/String;)V", "", ReactProgressBarViewManager.PROP_PROGRESS, "onProgress", "(F)V", "JoygemOpus_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
public interface OpusSwitchFileCallback {
    void onFailed(int code, String message);

    void onProgress(float progress);

    void onSuccess(String filePath);
}
