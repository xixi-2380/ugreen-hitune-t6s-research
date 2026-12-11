package com.aliyun.alink.linksdk.alcs.lpbs.data;

import com.aliyun.alink.linksdk.alcs.lpbs.api.AlcsPalConst;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class PalProbeResult {
    public static final int PAL_PROBE_ERROR_RSPERROR = 2;
    public static final int PAL_PROBE_ERROR_TIMEOUT = 1;
    public static final int PAL_PROBE_OK = 0;
    public String probePluginId;
    public int probeResult;

    public PalProbeResult(int i3) {
        this(i3, AlcsPalConst.DEFAULT_PLUGIN_ID);
    }

    public PalProbeResult(int i3, String str) {
        this.probeResult = i3;
        this.probePluginId = str;
    }
}
