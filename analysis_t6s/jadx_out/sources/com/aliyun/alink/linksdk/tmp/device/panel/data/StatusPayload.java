package com.aliyun.alink.linksdk.tmp.device.panel.data;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class StatusPayload {
    public int code;
    public StatusData data = new StatusData();

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    public String f15694id;
    public String message;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class StatusData {
        public int status;
        public long time;
    }
}
