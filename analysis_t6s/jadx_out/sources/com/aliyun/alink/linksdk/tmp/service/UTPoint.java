package com.aliyun.alink.linksdk.tmp.service;

import android.text.TextUtils;
import com.alibaba.fastjson.JSON;
import com.aliyun.alink.linksdk.tmp.data.ut.PerformancePointData;
import com.aliyun.alink.linksdk.tmp.device.panel.data.PanelMethodExtraData;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.aliyun.alink.linksdk.tools.ALog;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class UTPoint {
    private static final String PerformanceTag = "PerformanceTag";
    private static final String TAG = "[Tmp]UTPoint";
    private PerformancePointData mPerformancePointData;

    public UTPoint(String str, String str2, String str3, String str4) {
        this.mPerformancePointData = new PerformancePointData(str, str2, str3, str4);
    }

    public static UTPoint createUTPoint(PanelMethodExtraData panelMethodExtraData, String str) {
        if (panelMethodExtraData == null) {
            return null;
        }
        String str2 = panelMethodExtraData.performanceId;
        if (TextUtils.isEmpty(str2)) {
            return null;
        }
        PerformancePointData performancePointData = new PerformancePointData();
        performancePointData.method = str;
        performancePointData.event = TmpConstant.KEY_IOT_PERFORMANCE_EVENT_REQ;
        performancePointData.mod = "tmp";
        performancePointData.f15516id = str2;
        return new UTPoint(performancePointData);
    }

    public static String getPerformanceLog(PerformancePointData performancePointData) {
        if (performancePointData == null) {
            return null;
        }
        HashMap map = new HashMap();
        map.put("id", performancePointData.f15516id);
        map.put("mod", performancePointData.mod);
        map.put("method", performancePointData.method);
        map.put("event", performancePointData.event);
        return JSON.toJSONString(map);
    }

    public String getPerformanceId() {
        PerformancePointData performancePointData = this.mPerformancePointData;
        if (performancePointData != null) {
            return performancePointData.f15516id;
        }
        return null;
    }

    public void trackEnd() {
        PerformancePointData performancePointData = this.mPerformancePointData;
        if (performancePointData == null || TextUtils.isEmpty(performancePointData.f15516id)) {
            return;
        }
        this.mPerformancePointData.event = TmpConstant.KEY_IOT_PERFORMANCE_EVENT_RES;
        ALog.d(TAG, "trackEnd toJSONString start");
        ALog.i("PerformanceTag", getPerformanceLog(this.mPerformancePointData));
    }

    public void trackStart() {
        PerformancePointData performancePointData = this.mPerformancePointData;
        if (performancePointData == null || TextUtils.isEmpty(performancePointData.f15516id)) {
            return;
        }
        this.mPerformancePointData.event = TmpConstant.KEY_IOT_PERFORMANCE_EVENT_REQ;
        ALog.d(TAG, "trackStart toJSONString start");
        ALog.i("PerformanceTag", getPerformanceLog(this.mPerformancePointData));
    }

    public UTPoint(PerformancePointData performancePointData) {
        this.mPerformancePointData = performancePointData;
    }

    public static UTPoint createUTPoint(Map<String, Object> map, String str) {
        String strValueOf;
        if (map == null) {
            return null;
        }
        try {
            Object obj = map.get(TmpConstant.KEY_IOT_PERFORMANCE_ID);
            strValueOf = obj != null ? String.valueOf(obj) : null;
        } catch (Exception unused) {
        }
        if (TextUtils.isEmpty(strValueOf)) {
            return null;
        }
        PerformancePointData performancePointData = new PerformancePointData();
        performancePointData.method = str;
        performancePointData.event = TmpConstant.KEY_IOT_PERFORMANCE_EVENT_REQ;
        performancePointData.mod = "tmp";
        performancePointData.f15516id = strValueOf;
        return new UTPoint(performancePointData);
    }
}
