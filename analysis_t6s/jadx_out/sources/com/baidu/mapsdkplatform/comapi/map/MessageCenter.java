package com.baidu.mapsdkplatform.comapi.map;

import android.os.Handler;
import com.baidu.platform.comjni.engine.MessageProxy;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class MessageCenter {
    public static void registMessage(int i3, Handler handler) {
        MessageProxy.registerMessageHandler(i3, handler);
    }

    public static void unregistMessage(int i3, Handler handler) {
        MessageProxy.unRegisterMessageHandler(i3, handler);
    }
}
