package com.jieli.bluetooth_connect.bean;

import android.bluetooth.BluetoothDevice;
import android.text.TextUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class ErrorInfo {
    private int code;
    private BluetoothDevice device;
    private String message;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class ErrorMsg {
        static final String KEY_CODE = "code";
        static final String KEY_DESC = "desc";
        static final String KEY_MESSAGE = "message";
        static final String KEY_SUB_CODE = "sub_code";
        private final int code;
        private final String desc;
        private final String message;
        private final int subCode;

        public ErrorMsg(int i3) {
            this(i3, ErrorInfo.getErrDesc(i3), 0, null);
        }

        public static ErrorMsg parseJson(String str) {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            try {
                JSONObject jSONObject = new JSONObject(str);
                if (jSONObject.has("code") && jSONObject.has(KEY_SUB_CODE)) {
                    return new ErrorMsg(jSONObject.getInt("code"), jSONObject.has("desc") ? jSONObject.getString("desc") : "", jSONObject.getInt(KEY_SUB_CODE), jSONObject.has("message") ? jSONObject.getString("message") : null);
                }
            } catch (JSONException e10) {
                e10.printStackTrace();
            }
            return null;
        }

        public int getCode() {
            return this.code;
        }

        public String getDesc() {
            return this.desc;
        }

        public String getMessage() {
            return this.message;
        }

        public int getSubCode() {
            return this.subCode;
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder("{\"code\":");
            sb2.append(this.code);
            if (!TextUtils.isEmpty(this.desc)) {
                sb2.append(", \"desc\":\"");
                sb2.append(this.desc);
                sb2.append("\"");
            }
            sb2.append(", \"sub_code\":");
            sb2.append(this.subCode);
            if (!TextUtils.isEmpty(this.message)) {
                sb2.append(", \"message\":\"");
                sb2.append(this.message);
                sb2.append("\"");
            }
            sb2.append("}");
            return sb2.toString();
        }

        public ErrorMsg(int i3, int i10, String str) {
            this(i3, ErrorInfo.getErrDesc(i3), i10, str);
        }

        public ErrorMsg(int i3, String str, int i10, String str2) {
            this.code = i3;
            this.subCode = i10;
            this.desc = str;
            this.message = str2;
        }
    }

    public ErrorInfo() {
    }

    public static ErrorInfo buildError(int i3) {
        return new ErrorInfo(i3, new ErrorMsg(i3).toString());
    }

    public static String getErrDesc(int i3) {
        switch (i3) {
            case 0:
                return "Success.";
            case 1:
                return "Parameter Error.";
            case 2:
                return "Bluetooth is not on.";
            case 3:
                return "Bluetooth pairing/unpairing operation failed.";
            case 4:
                return "Bluetooth pairing/unpairing timeout.";
            case 5:
                return "Bluetooth pairing/unpairing in progress.";
            case 6:
                return "Call reflection method exception.";
            case 7:
                return "Operation in progress.";
            case 8:
                return "A scan error occurred.";
            case 9:
                return "Timeout Exception.";
            case 10:
                return "The remote device is not connected.";
            default:
                return "";
        }
    }

    public int getCode() {
        return this.code;
    }

    public BluetoothDevice getDevice() {
        return this.device;
    }

    public String getMessage() {
        return this.message;
    }

    public void setCode(int i3) {
        this.code = i3;
    }

    public void setDevice(BluetoothDevice bluetoothDevice) {
        this.device = bluetoothDevice;
    }

    public void setMessage(String str) {
        this.message = str;
    }

    public String toString() {
        return "ErrorInfo{code=" + this.code + ", message='" + this.message + "', device=" + this.device + '}';
    }

    public ErrorInfo(int i3, String str) {
        setCode(i3);
        setMessage(str);
    }

    public static ErrorInfo buildError(int i3, int i10, String str) {
        return new ErrorInfo(i3, new ErrorMsg(i3, i10, str).toString());
    }
}
