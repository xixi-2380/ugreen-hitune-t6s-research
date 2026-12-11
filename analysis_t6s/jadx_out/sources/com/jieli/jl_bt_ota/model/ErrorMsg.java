package com.jieli.jl_bt_ota.model;

import android.text.TextUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class ErrorMsg {
    private static final String KEY_CODE = "code";
    private static final String KEY_DESC = "desc";
    private static final String KEY_MESSAGE = "message";
    private static final String KEY_SUB_CODE = "sub_code";
    private final int code;
    private final String codeDesc;
    private final int subCode;
    private String subMessage;

    public ErrorMsg(int i3, String str, int i10, String str2) {
        this.code = i3;
        this.codeDesc = str;
        this.subCode = i10;
        this.subMessage = str2;
    }

    public static ErrorMsg parseJson(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.has("code") && jSONObject.has(KEY_SUB_CODE)) {
                return new ErrorMsg(jSONObject.getInt("code"), jSONObject.has("desc") ? jSONObject.getString("desc") : null, jSONObject.getInt(KEY_SUB_CODE), jSONObject.has("message") ? jSONObject.getString("message") : null);
            }
        } catch (JSONException e10) {
            e10.printStackTrace();
        }
        return null;
    }

    private String toJsonString() {
        StringBuilder sb2 = new StringBuilder("{\"code\":");
        sb2.append(this.code);
        if (!TextUtils.isEmpty(this.codeDesc)) {
            sb2.append(", \"desc\":\"");
            sb2.append(this.codeDesc);
            sb2.append("\"");
        }
        sb2.append(", \"sub_code\":");
        sb2.append(this.subCode);
        if (!TextUtils.isEmpty(this.subMessage)) {
            sb2.append(", \"message\":\"");
            sb2.append(this.subMessage);
            sb2.append("\"");
        }
        sb2.append("}");
        return sb2.toString();
    }

    public Integer getCode() {
        return Integer.valueOf(this.code);
    }

    public String getCodeDesc() {
        return this.codeDesc;
    }

    public int getSubCode() {
        return this.subCode;
    }

    public String getSubMessage() {
        return this.subMessage;
    }

    public void setSubMessage(String str) {
        this.subMessage = str;
    }

    public String toString() {
        return toJsonString();
    }
}
