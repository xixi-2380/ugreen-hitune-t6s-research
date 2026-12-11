package com.aliyun.alink.linksdk.tmp.network;

import android.content.Context;
import android.widget.Toast;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class NoNetworkException extends BaseException {
    public static final String NETWORK_UNCONNECTED = "未连接网络，请检查网络设置";
    public static NoNetworkHanler mNoNetworkHanler;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public interface NoNetworkHanler {
        boolean handle(Context context);
    }

    public NoNetworkException() {
    }

    public static void setNoNetworkHanler(NoNetworkHanler noNetworkHanler) {
        mNoNetworkHanler = noNetworkHanler;
    }

    @Override // com.aliyun.alink.linksdk.tmp.network.BaseException
    public boolean handle(Context context) {
        NoNetworkHanler noNetworkHanler = mNoNetworkHanler;
        if (noNetworkHanler != null) {
            return noNetworkHanler.handle(context);
        }
        Toast.makeText(context, NETWORK_UNCONNECTED, 0).show();
        return true;
    }

    public NoNetworkException(String str) {
        super(str);
    }

    public NoNetworkException(Throwable th) {
        super(th);
    }

    public NoNetworkException(int i3, String str, Throwable th) {
        super(i3, str, th);
    }

    public NoNetworkException(int i3, String str) {
        super(i3, str);
    }

    public NoNetworkException(String str, Throwable th) {
        super(str, th);
    }
}
