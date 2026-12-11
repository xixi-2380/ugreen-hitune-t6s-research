package com.facebook.react.util;

import com.baidu.platform.comapi.map.MapBundleKey;
import com.facebook.react.bridge.JavaScriptModule;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b`\u0018\u00002\u00020\u0001J#\u0010\u0006\u001a\u00020\u00052\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\u0006\u0010\u0007ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\bÀ\u0006\u0001"}, d2 = {"Lcom/facebook/react/util/RCTLog;", "Lcom/facebook/react/bridge/JavaScriptModule;", "", MapBundleKey.MapObjKey.OBJ_LEVEL, "message", "Lkotlin/m;", "logIfNoNativeHook", "(Ljava/lang/String;Ljava/lang/String;)V", "ReactAndroid_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface RCTLog extends JavaScriptModule {
    void logIfNoNativeHook(String level, String message);
}
