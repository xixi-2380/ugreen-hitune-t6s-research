package com.joygem.ai.cmd.callback;

import com.aliyun.alink.linksdk.tools.ut.AUserTrack;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J/\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H&¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/joygem/ai/cmd/callback/GetDeviceDNCallback;", "", "", "isSuccess", "", AUserTrack.UTKEY_ERROR_CODE, "", "errorMsg", "dn", "Lkotlin/m;", "onGetDeviceDNCallback", "(ZILjava/lang/String;Ljava/lang/String;)V", "JoyGem_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public interface GetDeviceDNCallback {
    void onGetDeviceDNCallback(boolean isSuccess, int errorCode, String errorMsg, String dn);
}
