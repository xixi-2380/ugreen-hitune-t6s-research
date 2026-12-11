package com.baidu.mshield.x6.b;

import android.os.Build;
import android.view.InputDevice;
import com.baidu.mshield.x6.e.f;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class b {
    public static boolean a() {
        try {
            return Build.VERSION.SDK_INT >= 26;
        } catch (Throwable th) {
            f.a(th);
            return false;
        }
    }

    public static String b() {
        try {
            int[] deviceIds = InputDevice.getDeviceIds();
            JSONArray jSONArray = new JSONArray();
            for (int i3 : deviceIds) {
                InputDevice device = InputDevice.getDevice(i3);
                if (device != null) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("0", device.getName());
                    jSONObject.put("1", device.isVirtual() ? 1 : 0);
                    jSONObject.put("2", device.getVendorId());
                    jSONObject.put("3", device.getSources());
                    String string = device.toString();
                    jSONObject.put("4", string.indexOf("Location: built-in") > 0 ? 1 : string.indexOf("Location: external") > 0 ? 2 : 0);
                    jSONArray.put(jSONObject);
                }
            }
            return jSONArray.toString().replace("   ", "");
        } catch (Exception e10) {
            f.a(e10);
            return "";
        }
    }
}
