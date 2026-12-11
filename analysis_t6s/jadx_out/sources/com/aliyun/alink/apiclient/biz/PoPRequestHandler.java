package com.aliyun.alink.apiclient.biz;

import androidx.media3.common.d;
import com.alibaba.sdk.android.oss.common.RequestParameters;
import com.aliyun.alink.apiclient.CommonPoPRequest;
import com.aliyun.alink.apiclient.CommonRequest;
import com.aliyun.alink.apiclient.CommonResponse;
import com.aliyun.alink.apiclient.IoTCallback;
import com.aliyun.alink.apiclient.LocalData;
import com.aliyun.alink.apiclient.model.DeviceAuthInfo;
import com.aliyun.alink.apiclient.utils.AcsURLEncoder;
import com.aliyun.alink.apiclient.utils.DatatypeConverter;
import com.aliyun.alink.apiclient.utils.LogUtils;
import com.http.helper.HttpCallback;
import com.http.okhttp.OkHttpManager;
import io.netty.handler.codec.rtsp.RtspHeaders;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import java.util.Map;
import java.util.TreeMap;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class PoPRequestHandler implements IHandler {
    private static final String ALGORITHM_NAME = "HmacSHA1";
    public static final String ENCODING = "UTF-8";
    private static final String SEPARATOR = "&";
    private static final String TAG = "PoPRequestHandler";

    private Map<String, String> getQueryMap(CommonPoPRequest commonPoPRequest, Map<String, String> map) {
        TreeMap treeMap = new TreeMap();
        DeviceAuthInfo deviceData = LocalData.getInstance().getDeviceData();
        treeMap.put("AccessKeyId", deviceData.accessKeyId);
        treeMap.put("Format", commonPoPRequest.getFormat());
        treeMap.put("RegionId", commonPoPRequest.getRegionId());
        treeMap.put("SignatureMethod", commonPoPRequest.getSignatureMethod());
        treeMap.put("SignatureNonce", commonPoPRequest.getSignatureNonce());
        treeMap.put("SignatureVersion", commonPoPRequest.getSignatureVersion());
        treeMap.put(RtspHeaders.Names.TIMESTAMP, commonPoPRequest.getTimestamp());
        treeMap.put("Version", commonPoPRequest.getVersion());
        treeMap.putAll(map);
        String strComposeStringToSign = composeStringToSign("POST", treeMap);
        LogUtils.print(TAG, "strToSign=" + strComposeStringToSign);
        treeMap.put(RequestParameters.SIGNATURE, signString(strComposeStringToSign, deviceData.accessSecret + SEPARATOR));
        return treeMap;
    }

    private void requestPop(final CommonPoPRequest commonPoPRequest, final IoTCallback ioTCallback) {
        LogUtils.print(TAG, "requestPop() called with: queryParams = [" + commonPoPRequest.getQueryParams() + "]");
        try {
            OkHttpManager.getInstance().postAsync(RequestHelper.getBaseUrl(commonPoPRequest, null) + "/?", null, RequestHelper.getFormMapString(getQueryMap(commonPoPRequest, RequestHelper.convert(commonPoPRequest.getQueryParams()))), new HttpCallback<IOException, String>() { // from class: com.aliyun.alink.apiclient.biz.PoPRequestHandler.1
                @Override // com.http.helper.HttpCallback
                public void onFail(String str, IOException iOException) {
                    LogUtils.error(PoPRequestHandler.TAG, "onFail() called with: s = [" + str + "], e = [" + iOException + "]");
                    ioTCallback.onFailure(commonPoPRequest, iOException);
                }

                @Override // com.http.helper.HttpCallback
                public void onSuccess(String str, String str2) {
                    LogUtils.print(PoPRequestHandler.TAG, d.i("onSuccess() called with: s = [", str, "], s2 = [", str2, "]"));
                    CommonResponse commonResponse = new CommonResponse();
                    commonResponse.setData(str2);
                    ioTCallback.onResponse(commonPoPRequest, commonResponse);
                }
            });
        } catch (IOException e10) {
            LogUtils.error(TAG, "onFail() called with: e = [" + e10 + "]");
            e10.printStackTrace();
            ioTCallback.onFailure(commonPoPRequest, e10);
        } catch (Exception e11) {
            LogUtils.error(TAG, "onFail() called with: e = [" + e11 + "]");
            e11.printStackTrace();
            ioTCallback.onFailure(commonPoPRequest, e11);
        }
    }

    public String composeStringToSign(String str, Map<String, String> map) {
        String[] strArr = (String[]) map.keySet().toArray(new String[0]);
        Arrays.sort(strArr);
        StringBuilder sb2 = new StringBuilder();
        try {
            for (String str2 : strArr) {
                sb2.append(SEPARATOR);
                sb2.append(AcsURLEncoder.percentEncode(str2));
                sb2.append("=");
                sb2.append(AcsURLEncoder.percentEncode(map.get(str2)));
            }
            return str + SEPARATOR + AcsURLEncoder.percentEncode("/") + SEPARATOR + AcsURLEncoder.percentEncode(sb2.toString().substring(1));
        } catch (UnsupportedEncodingException unused) {
            throw new RuntimeException("UTF-8 encoding is not supported.");
        }
    }

    @Override // com.aliyun.alink.apiclient.biz.IHandler
    public void handle(CommonRequest commonRequest, IoTCallback ioTCallback) {
        if (ioTCallback == null || commonRequest == null) {
            return;
        }
        if (commonRequest instanceof CommonPoPRequest) {
            requestPop((CommonPoPRequest) commonRequest, ioTCallback);
        } else {
            ioTCallback.onFailure(commonRequest, new IllegalArgumentException("requestNotPopRequest"));
        }
    }

    public String signString(String str, String str2) {
        try {
            Mac mac = Mac.getInstance(ALGORITHM_NAME);
            mac.init(new SecretKeySpec(str2.getBytes("UTF-8"), ALGORITHM_NAME));
            return DatatypeConverter.printBase64Binary(mac.doFinal(str.getBytes("UTF-8")));
        } catch (UnsupportedEncodingException e10) {
            throw new IllegalArgumentException(e10.toString());
        } catch (InvalidKeyException e11) {
            throw new IllegalArgumentException(e11.toString());
        } catch (NoSuchAlgorithmException e12) {
            throw new IllegalArgumentException(e12.toString());
        }
    }
}
