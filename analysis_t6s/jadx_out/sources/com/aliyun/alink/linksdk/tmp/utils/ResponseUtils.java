package com.aliyun.alink.linksdk.tmp.utils;

import com.aliyun.alink.linksdk.tools.ALog;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class ResponseUtils {
    protected static final String TAG = "[Tmp]ResponseUtils";

    public static String getRspJson(int i3, String str, JSONObject jSONObject) {
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put(TmpConstant.PAYLOAD_CODE, i3);
            jSONObject2.put("message", str);
            jSONObject2.put("data", jSONObject);
            ALog.d(TAG, "rsp bone json = " + jSONObject2.toString());
            return jSONObject2.toString();
        } catch (Exception e10) {
            ALog.d(TAG, "getRspJson, e = " + e10.toString());
            return null;
        }
    }

    public static JSONObject getSuccessRspJson(JSONArray jSONArray) {
        return getRspJson(200, "success", jSONArray);
    }

    public static String getSuccessRspJson(JSONObject jSONObject) {
        return getRspJson(200, "success", jSONObject);
    }

    public static String getSuccessRspJson(com.alibaba.fastjson.JSONObject jSONObject) {
        return getRspJson(200, "success", jSONObject);
    }

    public static JSONObject getRspJson(int i3, String str, JSONArray jSONArray) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(TmpConstant.PAYLOAD_CODE, i3);
            jSONObject.put("message", str);
            jSONObject.put("data", jSONArray);
            return jSONObject;
        } catch (Exception e10) {
            ALog.d(TAG, "getRspJson, e = " + e10.toString());
            return null;
        }
    }

    public static String getRspJson(int i3, String str, com.alibaba.fastjson.JSONObject jSONObject) {
        try {
            com.alibaba.fastjson.JSONObject jSONObject2 = new com.alibaba.fastjson.JSONObject();
            jSONObject2.put(TmpConstant.PAYLOAD_CODE, (Object) Integer.valueOf(i3));
            jSONObject2.put("message", (Object) str);
            jSONObject2.put("data", (Object) jSONObject);
            ALog.d(TAG, "rsp bone json = " + jSONObject2.toString());
            return jSONObject2.toString();
        } catch (Exception e10) {
            ALog.d(TAG, "getRspJson, e = " + e10.toString());
            return null;
        }
    }
}
