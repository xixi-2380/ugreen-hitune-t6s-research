package com.aliyun.alink.dm.api;

import java.io.File;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public interface IOta {
    public static final int ERROR_HTTP_EXCEPTION = 2;
    public static final int ERROR_MQTT_EXCEPTION = 1;
    public static final int ERROR_SAVE_OTA_EXCEPTION = 3;
    public static final int NO_ERROR = 0;
    public static final int STEP_DOWNLOAD = 4;
    public static final int STEP_RCVD_OTA = 3;
    public static final int STEP_REPORT_VERSION = 1;
    public static final int STEP_SUBSCRIBE = 2;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class OtaConfig {
        public String deviceVersion;
        public File otaFile;
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public interface OtaListener {
        boolean onOtaProgress(int i3, OtaResult otaResult);
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public interface OtaResult {
        Object getData();

        int getErrorCode();

        Map getExtData();
    }

    void activeRetry();

    void enableContinuousDownload(Boolean bool);

    void reportModuleProgress(int i3, String str, String str2, ResultCallback<String> resultCallback);

    void reportModuleVersion(String str, String str2, ResultCallback<String> resultCallback);

    void reportProgress(int i3, String str, ResultCallback<String> resultCallback);

    void reportVersion(String str, ResultCallback<String> resultCallback);

    int setHttpRecvTimeoutInS(int i3);

    int setRetryParams(int i3, int i10);

    void subOtaTopics();

    void tryGetOtaFirmware(String str);

    void tryStartOta(OtaConfig otaConfig, OtaListener otaListener);

    void tryStopOta();
}
