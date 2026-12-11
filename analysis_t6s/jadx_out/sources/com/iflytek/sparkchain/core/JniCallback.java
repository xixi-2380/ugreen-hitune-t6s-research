package com.iflytek.sparkchain.core;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.Log;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.google.android.exoplayer2.AbstractC1141j;
import com.iflytek.sparkchain.utils.ByteUtil;
import com.iflytek.sparkchain.utils.DeviceIdUtil;
import com.jieli.jl_rcsp.util.CHexConver;
import dalvik.system.PathClassLoader;
import java.io.File;
import java.lang.reflect.Field;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class JniCallback extends DeviceIdUtil {
    private static final String license_dir = "dir_empty";
    private static final String license_extension = "extension";
    private static final String license_sp_key = "protocol_sp";
    private static final String license_version = "d";

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public class JniAuthTimer {
        public int code;
        public long expireTime;
        public long leftTime;

        public JniAuthTimer() {
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public class JniOutput {
        public int code;
        public byte[] data;

        public JniOutput() {
        }

        public List<AiResponse> formatData() {
            return JniCallback.collectData(this.data, false);
        }
    }

    public static void authFormatFilt(String str) {
        String string;
        String string2;
        if (DeviceIdUtil.getContext() == null) {
            return;
        }
        SharedPreferences sharedPreferences = DeviceIdUtil.getContext().getSharedPreferences(str, 0);
        String strEncodeAuthInfo = "";
        if (sharedPreferences.getString(license_extension, "").isEmpty()) {
            if (!sharedPreferences.getString(MapBundleKey.MapObjKey.OBJ_LEVEL, "").isEmpty()) {
                String string3 = sharedPreferences.getString(MapBundleKey.MapObjKey.OBJ_LEVEL, "");
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put(MapBundleKey.MapObjKey.OBJ_LEVEL, string3);
                } catch (JSONException e10) {
                    e10.printStackTrace();
                }
                String strEncodeAuthInfo2 = encodeAuthInfo(jSONObject.toString());
                SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                editorEdit.putString(license_extension, strEncodeAuthInfo2);
                editorEdit.remove(MapBundleKey.MapObjKey.OBJ_LEVEL);
                editorEdit.apply();
            }
            if (sharedPreferences.getString(license_sp_key, "").isEmpty()) {
                return;
            }
            String strDecodeAuthInfoMd5 = decodeAuthInfoMd5(sharedPreferences.getString(license_sp_key, ""));
            if (strDecodeAuthInfoMd5.isEmpty()) {
                return;
            }
            try {
                JSONObject jSONObject2 = new JSONObject(strDecodeAuthInfoMd5);
                string = jSONObject2.getString("license");
                try {
                    string2 = jSONObject2.getString("device");
                    try {
                        String string4 = jSONObject2.getString(MapBundleKey.MapObjKey.OBJ_LEVEL);
                        if (!string4.isEmpty()) {
                            try {
                                new JSONObject().put(MapBundleKey.MapObjKey.OBJ_LEVEL, string4);
                            } catch (JSONException e11) {
                                e11.printStackTrace();
                            }
                            strEncodeAuthInfo = encodeAuthInfo(jSONObject2.toString());
                        }
                    } catch (JSONException unused) {
                        Log.w("Auth", "authFormatFilt rawStr imperfect");
                    }
                } catch (JSONException unused2) {
                    string2 = "";
                }
            } catch (JSONException unused3) {
                string = "";
                string2 = string;
            }
            SharedPreferences.Editor editorEdit2 = sharedPreferences.edit();
            if (!string.isEmpty()) {
                editorEdit2.putString("license", string);
            }
            if (!string2.isEmpty()) {
                editorEdit2.putString("device", string2);
            }
            if (!strEncodeAuthInfo.isEmpty()) {
                editorEdit2.putString(license_extension, strEncodeAuthInfo);
            }
            editorEdit2.remove(license_sp_key);
            editorEdit2.apply();
        }
    }

    private static byte charToByte(char c) {
        return (byte) CHexConver.f23459b.indexOf(c);
    }

    public static boolean chatOnError(int i3, String str, int i10, int i11, String str2) {
        ChatListener chatListener = AiHelper.getInst().getChatListener();
        if (chatListener == null) {
            return false;
        }
        chatListener.onChatError(new AIChatHandle(AiHelper.getInst().getUsrContext(i3), str, i10), i11, str2);
        return true;
    }

    public static boolean chatOnOutput(int i3, String str, int i10, String str2, String str3, String str4, int i11) {
        ChatListener chatListener = AiHelper.getInst().getChatListener();
        if (chatListener == null) {
            return false;
        }
        chatListener.onChatOutput(new AIChatHandle(AiHelper.getInst().getUsrContext(i3), str, i10), str2, str3, str4, i11);
        return true;
    }

    public static boolean chatTokenCount(int i3, String str, int i10, int i11, int i12, int i13) {
        ChatListener chatListener = AiHelper.getInst().getChatListener();
        if (chatListener == null) {
            return false;
        }
        AIChatHandle aIChatHandle = new AIChatHandle(AiHelper.getInst().getUsrContext(i3), str, i10);
        aIChatHandle.setUsrContextIndex(i3);
        chatListener.onChatToken(aIChatHandle, i11, i12, i13);
        return true;
    }

    public static void clearKey(String str, String str2) {
        if (!str2.equals(license_dir)) {
            doReflex(str2);
        }
        if (DeviceIdUtil.getContext() == null) {
            return;
        }
        SharedPreferences.Editor editorEdit = DeviceIdUtil.getContext().getSharedPreferences(str.replace('/', '.'), 0).edit();
        editorEdit.clear();
        editorEdit.apply();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:15:0x002c  */
    /* JADX WARN: Code duplicated, block: B:17:0x0032  */
    /* JADX WARN: Code duplicated, block: B:20:0x0037  */
    /* JADX WARN: Code duplicated, block: B:21:0x003a A[PHI: r4
  0x003a: PHI (r4v2 int) = (r4v1 int), (r4v5 int) binds: [B:16:0x0030, B:20:0x0037] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:24:0x003f  */
    /* JADX WARN: Code duplicated, block: B:26:0x0045  */
    /* JADX WARN: Code duplicated, block: B:29:0x004a  */
    /* JADX WARN: Code duplicated, block: B:33:0x0049 A[EDGE_INSN: B:33:0x0049->B:28:0x0049 BREAK  A[LOOP:0: B:3:0x0007->B:30:0x0050], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:34:0x0049 A[EDGE_INSN: B:34:0x0049->B:28:0x0049 BREAK  A[LOOP:0: B:3:0x0007->B:30:0x0050], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:35:0x0049 A[EDGE_INSN: B:35:0x0049->B:28:0x0049 BREAK  A[LOOP:0: B:3:0x0007->B:30:0x0050], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x0049 A[EDGE_INSN: B:36:0x0049->B:28:0x0049 BREAK  A[LOOP:0: B:3:0x0007->B:30:0x0050], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:38:0x0050 A[SYNTHETIC] */
    public static List<AiResponse> collectData(byte[] bArr, boolean z10) {
        int i3;
        int iByteArrayToInt;
        int i10;
        int iByteArrayToInt2;
        ArrayList arrayList = new ArrayList();
        int length = bArr.length;
        int i11 = 0;
        while (true) {
            AiResponse aiResponse = new AiResponse();
            int i12 = i11 + 4;
            if (i12 <= length) {
                aiResponse.setType(ByteUtil.byteArrayToInt(bArr, i11));
                if (!z10) {
                    int i13 = i11 + 8;
                    if (i13 <= length) {
                        aiResponse.setStatus(ByteUtil.byteArrayToInt(bArr, i12));
                        i12 = i13;
                        i3 = i12 + 4;
                        if (i3 <= length) {
                            break;
                            break;
                        }
                        iByteArrayToInt = ByteUtil.byteArrayToInt(bArr, i12);
                        if (iByteArrayToInt <= 0) {
                            i12 = i3 + iByteArrayToInt;
                            if (i12 > length) {
                                aiResponse.setKey(bArr, i3, iByteArrayToInt);
                                i10 = i12 + 4;
                                if (i10 <= length) {
                                    break;
                                    break;
                                }
                                iByteArrayToInt2 = ByteUtil.byteArrayToInt(bArr, i12);
                                if (iByteArrayToInt2 <= 0) {
                                    i12 = i10 + iByteArrayToInt2;
                                    if (i12 > length) {
                                        break;
                                        break;
                                    }
                                    aiResponse.setValue(bArr, i10, iByteArrayToInt2);
                                    aiResponse.setLen(iByteArrayToInt2);
                                }
                                i11 = i12;
                                arrayList.add(aiResponse);
                            } else {
                                break;
                                break;
                            }
                        } else {
                            i10 = i12 + 4;
                            if (i10 <= length) {
                                break;
                                break;
                            }
                            iByteArrayToInt2 = ByteUtil.byteArrayToInt(bArr, i12);
                            if (iByteArrayToInt2 <= 0) {
                                i12 = i10 + iByteArrayToInt2;
                                if (i12 > length) {
                                    break;
                                    break;
                                }
                                aiResponse.setValue(bArr, i10, iByteArrayToInt2);
                                aiResponse.setLen(iByteArrayToInt2);
                            }
                            i11 = i12;
                            arrayList.add(aiResponse);
                        }
                    } else {
                        break;
                    }
                } else {
                    i3 = i12 + 4;
                    if (i3 <= length) {
                        break;
                    }
                    iByteArrayToInt = ByteUtil.byteArrayToInt(bArr, i12);
                    if (iByteArrayToInt <= 0) {
                        i12 = i3 + iByteArrayToInt;
                        if (i12 > length) {
                            aiResponse.setKey(bArr, i3, iByteArrayToInt);
                            i10 = i12 + 4;
                            if (i10 <= length) {
                                break;
                                break;
                            }
                            iByteArrayToInt2 = ByteUtil.byteArrayToInt(bArr, i12);
                            if (iByteArrayToInt2 <= 0) {
                                i12 = i10 + iByteArrayToInt2;
                                if (i12 > length) {
                                    break;
                                    break;
                                }
                                aiResponse.setValue(bArr, i10, iByteArrayToInt2);
                                aiResponse.setLen(iByteArrayToInt2);
                            }
                            i11 = i12;
                            arrayList.add(aiResponse);
                        } else {
                            break;
                        }
                    } else {
                        i10 = i12 + 4;
                        if (i10 <= length) {
                            break;
                        }
                        iByteArrayToInt2 = ByteUtil.byteArrayToInt(bArr, i12);
                        if (iByteArrayToInt2 <= 0) {
                            i12 = i10 + iByteArrayToInt2;
                            if (i12 > length) {
                                break;
                            }
                            aiResponse.setValue(bArr, i10, iByteArrayToInt2);
                            aiResponse.setLen(iByteArrayToInt2);
                        }
                        i11 = i12;
                        arrayList.add(aiResponse);
                    }
                }
            } else {
                break;
            }
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0030  */
    /* JADX WARN: Code duplicated, block: B:20:0x0036  */
    /* JADX WARN: Code duplicated, block: B:23:0x003b  */
    /* JADX WARN: Code duplicated, block: B:28:0x003a A[EDGE_INSN: B:28:0x003a->B:22:0x003a BREAK  A[LOOP:0: B:3:0x0007->B:24:0x0041], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:29:0x003a A[EDGE_INSN: B:29:0x003a->B:22:0x003a BREAK  A[LOOP:0: B:3:0x0007->B:24:0x0041], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:31:0x0041 A[SYNTHETIC] */
    private static List<AiResponse> collectDataEvent(byte[] bArr) {
        int i3;
        int iByteArrayToInt;
        ArrayList arrayList = new ArrayList();
        int length = bArr.length;
        int i10 = 0;
        while (true) {
            AiResponse aiResponse = new AiResponse();
            int i11 = i10 + 4;
            if (i11 <= length) {
                aiResponse.setType(ByteUtil.byteArrayToInt(bArr, i10));
                int i12 = i10 + 8;
                if (i12 > length) {
                    break;
                }
                int iByteArrayToInt2 = ByteUtil.byteArrayToInt(bArr, i11);
                if (iByteArrayToInt2 > 0) {
                    i11 = i12 + iByteArrayToInt2;
                    if (i11 <= length) {
                        aiResponse.setKey(bArr, i12, iByteArrayToInt2);
                        i3 = i11 + 4;
                        if (i3 <= length) {
                            break;
                            break;
                        }
                        iByteArrayToInt = ByteUtil.byteArrayToInt(bArr, i11);
                        if (iByteArrayToInt <= 0) {
                            i11 = i3 + iByteArrayToInt;
                            if (i11 > length) {
                                break;
                                break;
                            }
                            aiResponse.setValue(bArr, i3, iByteArrayToInt);
                            aiResponse.setLen(iByteArrayToInt);
                        }
                        i10 = i11;
                        arrayList.add(aiResponse);
                    } else {
                        break;
                    }
                } else {
                    i3 = i11 + 4;
                    if (i3 <= length) {
                        break;
                    }
                    iByteArrayToInt = ByteUtil.byteArrayToInt(bArr, i11);
                    if (iByteArrayToInt <= 0) {
                        i11 = i3 + iByteArrayToInt;
                        if (i11 > length) {
                            break;
                        }
                        aiResponse.setValue(bArr, i3, iByteArrayToInt);
                        aiResponse.setLen(iByteArrayToInt);
                    }
                    i10 = i11;
                    arrayList.add(aiResponse);
                }
            } else {
                break;
            }
        }
        return arrayList;
    }

    public static String decodeAuthInfo(String str) {
        if (str.isEmpty()) {
            return "";
        }
        String strHexStringToString = hexStringToString(str);
        return !strHexStringToString.substring(0, 1).equals("d") ? "" : strHexStringToString.substring(1);
    }

    public static String decodeAuthInfoMd5(String str) {
        if (str.isEmpty()) {
            return "";
        }
        String strHexStringToString = hexStringToString(str);
        return (strHexStringToString.substring(0, 1).equals("d") && getEnMD5String(strHexStringToString.substring(33)).equals(strHexStringToString.substring(1, 33))) ? strHexStringToString.substring(33) : "";
    }

    private static String delExtValueFromStr(String str, String str2) {
        JSONObject jSONObject;
        if (str.isEmpty()) {
            return "";
        }
        String strDecodeAuthInfo = decodeAuthInfo(str);
        if (strDecodeAuthInfo.isEmpty()) {
            return "";
        }
        try {
            jSONObject = new JSONObject(strDecodeAuthInfo);
            try {
                jSONObject.remove(str2);
            } catch (JSONException e10) {
                e = e10;
                e.printStackTrace();
            }
        } catch (JSONException e11) {
            e = e11;
            jSONObject = null;
        }
        return jSONObject == null ? "" : encodeAuthInfo(jSONObject.toString());
    }

    public static void delKey(String str, String str2, String str3) {
        SharedPreferences.Editor editorEdit;
        if (!str2.equals(license_dir)) {
            doReflex(str2);
        }
        if (DeviceIdUtil.getContext() == null) {
            return;
        }
        SharedPreferences sharedPreferences = DeviceIdUtil.getContext().getSharedPreferences(str.replace('/', '.'), 0);
        if (isExtensionKey(str3)) {
            String strDelExtValueFromStr = delExtValueFromStr(sharedPreferences.getString(license_extension, ""), str3);
            if (strDelExtValueFromStr.isEmpty()) {
                return;
            }
            editorEdit = sharedPreferences.edit();
            editorEdit.putString(license_extension, strDelExtValueFromStr);
        } else {
            editorEdit = sharedPreferences.edit();
            editorEdit.remove(str3);
        }
        editorEdit.apply();
    }

    private static void doReflex(String str) {
        try {
            Field declaredField = ContextWrapper.class.getDeclaredField("mBase");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(DeviceIdUtil.getContext().getApplicationContext());
            Field declaredField2 = obj.getClass().getDeclaredField("mPreferencesDir");
            declaredField2.setAccessible(true);
            declaredField2.set(obj, new File(str));
        } catch (Exception e10) {
            e10.printStackTrace();
        }
    }

    public static String encodeAuthInfo(String str) {
        StringBuffer stringBuffer = new StringBuffer("d");
        stringBuffer.append(str);
        return stringToHexString(stringBuffer.toString());
    }

    public static String encodeAuthInfoMd5(String str) {
        StringBuffer stringBuffer = new StringBuffer("d");
        stringBuffer.append(getEnMD5String(str));
        stringBuffer.append(str);
        return stringToHexString(stringBuffer.toString());
    }

    private static String findNativeLibraryPath(Context context, String str) {
        if (context == null || TextUtils.isEmpty(str)) {
            return null;
        }
        return ((PathClassLoader) context.getClassLoader()).findLibrary(str);
    }

    public static String getEnMD5String(String str) {
        try {
            byte[] bytes = str.getBytes();
            MessageDigest messageDigest = MessageDigest.getInstance("md5");
            messageDigest.reset();
            messageDigest.update(bytes);
            byte[] bArrDigest = messageDigest.digest();
            StringBuffer stringBuffer = new StringBuffer();
            for (byte b10 : bArrDigest) {
                String hexString = Integer.toHexString(b10 & 255);
                if (hexString.length() == 1) {
                    hexString = "0" + hexString;
                }
                stringBuffer.append(hexString);
            }
            return stringBuffer.toString();
        } catch (NoSuchAlgorithmException e10) {
            e10.printStackTrace();
            return null;
        }
    }

    private static String getExtValueFromStr(String str, String str2) {
        String strDecodeAuthInfo = decodeAuthInfo(str);
        if (strDecodeAuthInfo.isEmpty()) {
            return "";
        }
        try {
            return new JSONObject(strDecodeAuthInfo).getString(str2);
        } catch (JSONException unused) {
            return "";
        }
    }

    public static String getKey(String str, String str2, String str3) {
        if (!str2.equals(license_dir)) {
            doReflex(str2);
        }
        if (DeviceIdUtil.getContext() == null) {
            return "";
        }
        String strReplace = str.replace('/', '.');
        authFormatFilt(strReplace);
        SharedPreferences sharedPreferences = DeviceIdUtil.getContext().getSharedPreferences(strReplace, 0);
        return isExtensionKey(str3) ? getExtValueFromStr(sharedPreferences.getString(license_extension, ""), str3) : sharedPreferences.getString(str3, "");
    }

    public static String gp(String str) {
        if (str.startsWith("lib")) {
            str = str.substring(3);
        }
        if (str.endsWith(".so")) {
            str = AbstractC1141j.l(3, 0, str);
        }
        return findNativeLibraryPath(Auth.c().a().getApplicationContext(), str);
    }

    private static byte[] hexStrToBytes(String str) {
        if (TextUtils.isEmpty(str) || str.length() == 0) {
            return null;
        }
        if (str.length() % 2 == 1) {
            str = "0".concat(str);
        }
        int length = str.length() / 2;
        byte[] bArr = new byte[length];
        char[] charArray = str.toCharArray();
        int i3 = 0;
        while (i3 < length) {
            int i10 = i3 + 1;
            bArr[i3] = (byte) ((charToByte(charArray[i3]) << 4) | charToByte(charArray[i10]));
            i3 = i10;
        }
        return bArr;
    }

    public static byte[] hexStringToByteArray(String str) {
        int length = str.length();
        byte[] bArr = new byte[length / 2];
        for (int i3 = 0; i3 < length; i3 += 2) {
            bArr[i3 / 2] = (byte) (Character.digit(str.charAt(i3 + 1), 16) + (Character.digit(str.charAt(i3), 16) << 4));
        }
        return bArr;
    }

    public static String hexStringToString(String str) {
        if (str == null || str.equals("")) {
            return null;
        }
        String strReplace = str.replace(" ", "");
        int length = strReplace.length() / 2;
        byte[] bArr = new byte[length];
        for (int i3 = 0; i3 < length; i3++) {
            int i10 = i3 * 2;
            try {
                bArr[i3] = (byte) (Integer.parseInt(strReplace.substring(i10, i10 + 2), 16) & 255);
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        }
        try {
            return new String(bArr, "gbk");
        } catch (Exception e11) {
            e11.printStackTrace();
            return strReplace;
        }
    }

    public static boolean isExtensionKey(String str) {
        return (str.isEmpty() || str.equals("device") || str.equals("license")) ? false : true;
    }

    public static void onError(String str, int i3, int i10, int i11, String str2) {
        AiResponseListener listener = AiHelper.getInst().getListener();
        if (listener != null) {
            listener.onError(str, i3, i11, str2, AiHelper.getInst().getUsrContext(i10));
        }
    }

    public static boolean onEvent(String str, int i3, int i10, int i11, byte[] bArr) {
        AiResponseListener listener = AiHelper.getInst().getListener();
        if (listener == null) {
            return false;
        }
        listener.onEvent(str, i3, i11, collectData(bArr, true), AiHelper.getInst().getUsrContext(i10));
        return true;
    }

    public static boolean onResult(String str, int i3, int i10, byte[] bArr) {
        AiResponseListener listener = AiHelper.getInst().getListener();
        if (listener == null) {
            Log.w("AEELog", "onResult：listener == null");
            return false;
        }
        List<AiResponse> listCollectData = collectData(bArr, false);
        if (listCollectData.isEmpty()) {
            Log.e("AEELog", "outputs null in jni!");
            return true;
        }
        listener.onResult(str, i3, listCollectData, AiHelper.getInst().getUsrContext(i10));
        return true;
    }

    public static void sdkStateChange(int i3, int i10) {
        Auth.c().a(i3, i10);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001a  */
    private static String setExtValueToStr(String str, String str2, String str3) {
        JSONObject jSONObject;
        if (str.isEmpty()) {
            jSONObject = null;
        } else {
            String strDecodeAuthInfo = decodeAuthInfo(str);
            if (strDecodeAuthInfo.isEmpty()) {
                jSONObject = null;
            } else {
                try {
                    jSONObject = new JSONObject(strDecodeAuthInfo);
                } catch (JSONException e10) {
                    e10.printStackTrace();
                    jSONObject = null;
                }
            }
        }
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        try {
            jSONObject.put(str2, str3);
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
        return encodeAuthInfo(jSONObject.toString());
    }

    public static void setKey(String str, String str2, String str3, String str4) {
        SharedPreferences.Editor editorEdit;
        if (!str2.equals(license_dir)) {
            doReflex(str2);
        }
        if (DeviceIdUtil.getContext() == null) {
            return;
        }
        SharedPreferences sharedPreferences = DeviceIdUtil.getContext().getSharedPreferences(str, 0);
        if (isExtensionKey(str3)) {
            String extValueToStr = setExtValueToStr(sharedPreferences.getString(license_extension, ""), str3, str4);
            editorEdit = sharedPreferences.edit();
            editorEdit.putString(license_extension, extValueToStr);
        } else {
            editorEdit = sharedPreferences.edit();
            editorEdit.putString(str3, str4);
        }
        editorEdit.apply();
    }

    public static String stringToHexString(String str) {
        StringBuffer stringBuffer = new StringBuffer();
        for (int i3 = 0; i3 < str.length(); i3++) {
            stringBuffer.append(Integer.toHexString(str.charAt(i3)));
        }
        return stringBuffer.toString();
    }
}
