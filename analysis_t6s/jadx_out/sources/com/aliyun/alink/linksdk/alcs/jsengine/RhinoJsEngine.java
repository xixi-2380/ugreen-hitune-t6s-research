package com.aliyun.alink.linksdk.alcs.jsengine;

import androidx.media3.common.d;
import com.aliyun.alink.linksdk.alcs.lpbs.component.jsengine.IJSEngine;
import com.aliyun.alink.linksdk.alcs.lpbs.utils.TextHelper;
import com.aliyun.alink.linksdk.tools.ALog;
import java.util.Arrays;
import java.util.Map;
import org.json.JSONObject;
import org.mozilla.javascript.Context;
import org.mozilla.javascript.Function;
import org.mozilla.javascript.NativeArray;
import org.mozilla.javascript.NativeJavaArray;
import org.mozilla.javascript.NativeObject;
import org.mozilla.javascript.ScriptableObject;
import org.mozilla.javascript.json.JsonParser;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class RhinoJsEngine implements IJSEngine {
    private static final String TAG = "[AlcsLPBS]RhinoJsEngine";

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class InstanceHolder {
        private static RhinoJsEngine mInstance = new RhinoJsEngine();

        private InstanceHolder() {
        }
    }

    public static RhinoJsEngine getInstance() {
        return InstanceHolder.mInstance;
    }

    public Object callJsFunction(Context context, ScriptableObject scriptableObject, String str, String str2, Object[] objArr) {
        context.evaluateString(scriptableObject, str, (String) null, 1, (Object) null);
        return ((Function) scriptableObject.get(str2, scriptableObject)).call(context, scriptableObject, scriptableObject, objArr);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x003d A[Catch: Exception -> 0x005a, TRY_LEAVE, TryCatch #0 {Exception -> 0x005a, blocks: (B:8:0x0024, B:10:0x003d), top: B:21:0x0024 }] */
    /* JADX WARN: Code duplicated, block: B:13:0x004a A[Catch: Exception -> 0x0021, TRY_LEAVE, TryCatch #1 {Exception -> 0x0021, blocks: (B:4:0x001b, B:11:0x0043, B:13:0x004a), top: B:23:0x001b }] */
    @Override // com.aliyun.alink.linksdk.alcs.lpbs.component.jsengine.IJSEngine
    public byte[] protocolToRawData(String str, String str2) {
        byte[] bArr;
        Exception exc;
        NativeArray nativeArray;
        int size;
        int i3;
        d.y("protocolToRawData  params:", str2, TAG);
        Context contextEnter = Context.enter();
        contextEnter.setOptimizationLevel(-1);
        contextEnter.setLanguageVersion(200);
        ScriptableObject scriptableObjectInitStandardObjects = contextEnter.initStandardObjects();
        byte[] bytes = null;
        if (str2 != null) {
            try {
                bytes = str2.getBytes();
                bArr = bytes;
                try {
                    nativeArray = (NativeArray) callJsFunction(contextEnter, scriptableObjectInitStandardObjects, str, IJSEngine.PROTOCAL_TO_RAWDATA_FUNCNAME, new Object[]{new JsonParser(contextEnter, scriptableObjectInitStandardObjects).parseValue(str2)});
                    if (nativeArray != null) {
                        bytes = new byte[nativeArray.size()];
                        size = nativeArray.size();
                        for (i3 = 0; i3 < size; i3++) {
                            bytes[i3] = (byte) ((Integer) nativeArray.get(i3)).intValue();
                        }
                        bArr = bytes;
                    }
                } catch (Exception e10) {
                    exc = e10;
                    bytes = bArr;
                    ALog.e(TAG, exc.toString());
                }
            } catch (Exception e11) {
                exc = e11;
                ALog.e(TAG, exc.toString());
                bArr = bytes;
                Context.exit();
                return bArr;
            }
        } else {
            bArr = bytes;
            nativeArray = (NativeArray) callJsFunction(contextEnter, scriptableObjectInitStandardObjects, str, IJSEngine.PROTOCAL_TO_RAWDATA_FUNCNAME, new Object[]{new JsonParser(contextEnter, scriptableObjectInitStandardObjects).parseValue(str2)});
            if (nativeArray != null) {
                bytes = new byte[nativeArray.size()];
                size = nativeArray.size();
                while (i3 < size) {
                    bytes[i3] = (byte) ((Integer) nativeArray.get(i3)).intValue();
                }
                bArr = bytes;
            }
        }
        Context.exit();
        return bArr;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x005f A[Catch: Exception -> 0x0047, TRY_LEAVE, TryCatch #0 {Exception -> 0x0047, blocks: (B:4:0x003e, B:7:0x004a, B:9:0x005f), top: B:14:0x003e }] */
    @Override // com.aliyun.alink.linksdk.alcs.lpbs.component.jsengine.IJSEngine
    public String rawDataToProtocol(String str, byte[] bArr) {
        NativeObject nativeObject;
        ALog.d(TAG, "rawDataToProtocol  params:" + TextHelper.byte2hex(bArr));
        ALog.d(TAG, "rawDataToProtocol  params:" + Arrays.toString(bArr));
        Context contextEnter = Context.enter();
        contextEnter.setOptimizationLevel(-1);
        contextEnter.setLanguageVersion(200);
        ScriptableObject scriptableObjectInitStandardObjects = contextEnter.initStandardObjects();
        String str2 = null;
        if (bArr != null) {
            try {
                str2 = new String(bArr, "UTF-8");
                nativeObject = (NativeObject) callJsFunction(contextEnter, scriptableObjectInitStandardObjects, str, IJSEngine.RAWDATA_TO_PROTOCAL_FUNCNAME, new Object[]{new NativeJavaArray(scriptableObjectInitStandardObjects, bArr)});
                if (nativeObject != null) {
                    str2 = new JSONObject((Map) nativeObject).toString();
                }
            } catch (Exception e10) {
                ALog.e(TAG, e10.toString());
            }
        } else {
            nativeObject = (NativeObject) callJsFunction(contextEnter, scriptableObjectInitStandardObjects, str, IJSEngine.RAWDATA_TO_PROTOCAL_FUNCNAME, new Object[]{new NativeJavaArray(scriptableObjectInitStandardObjects, bArr)});
            if (nativeObject != null) {
                str2 = new JSONObject((Map) nativeObject).toString();
            }
        }
        d.y("rawDataToProtocol  result:", str2, TAG);
        Context.exit();
        return str2;
    }

    private RhinoJsEngine() {
    }
}
