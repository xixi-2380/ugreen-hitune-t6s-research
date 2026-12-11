package com.aliyun.alink.linksdk.tmp.utils;

import D0.c;
import android.net.Uri;
import android.text.TextUtils;
import androidx.compose.foundation.text.o;
import androidx.media3.common.d;
import com.aliyun.alink.linksdk.tmp.devicemodel.DeviceModel;
import com.aliyun.alink.linksdk.tmp.resource.ResDescpt;
import com.aliyun.alink.linksdk.tmp.resource.e;
import com.aliyun.alink.linksdk.tools.ALog;
import java.util.List;
import java.util.Random;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class TextHelper {
    static final String RANDOM_BYTE = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz";
    protected static final String TAG = "[Tmp]TextHelper";
    protected static Random sRandom = new Random();

    /* JADX INFO: renamed from: com.aliyun.alink.linksdk.tmp.utils.TextHelper$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$aliyun$alink$linksdk$tmp$resource$ResDescpt$ResElementType;

        static {
            int[] iArr = new int[ResDescpt.ResElementType.values().length];
            $SwitchMap$com$aliyun$alink$linksdk$tmp$resource$ResDescpt$ResElementType = iArr;
            try {
                iArr[ResDescpt.ResElementType.PROPERTY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$aliyun$alink$linksdk$tmp$resource$ResDescpt$ResElementType[ResDescpt.ResElementType.SERVICE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$aliyun$alink$linksdk$tmp$resource$ResDescpt$ResElementType[ResDescpt.ResElementType.EVENT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$aliyun$alink$linksdk$tmp$resource$ResDescpt$ResElementType[ResDescpt.ResElementType.DISCOVERY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$aliyun$alink$linksdk$tmp$resource$ResDescpt$ResElementType[ResDescpt.ResElementType.ALCS.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public static String byte2hex(byte[] bArr, int i3) {
        if (bArr == null) {
            return "";
        }
        StringBuilder sb2 = new StringBuilder();
        if (bArr.length < i3) {
            i3 = bArr.length;
        }
        for (int i10 = 0; i10 < i3; i10++) {
            sb2.append(String.format("%02X", Integer.valueOf(bArr[i10] & 255)));
        }
        return sb2.toString();
    }

    public static String combineStr(String str, String str2) {
        return o.m(str, str2);
    }

    public static String foramtMethod(String str) {
        return c.k(TmpConstant.METHOD_SERVICE_PRE, str);
    }

    public static String formatDownRawId(String str, String str2) {
        return o.o(str, str2, "/raw_data_down");
    }

    public static String formatDownRawTopic(String str, String str2) {
        return d.i("/sys/", str, "/", str2, "/thing/model/down_raw");
    }

    public static String formatPostReplyTopic(String str, String str2) {
        return d.i("/sys/", str, "/", str2, "/thing/event/property/post_reply");
    }

    public static String formatReplaceTopic(String str, String str2, String str3) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return str.replace(TmpConstant.URI_PRODUCT_PRODUCT_REPLACE, str2).replace(TmpConstant.URI_PRODUCT_DEVICE_REPLACE, str3);
    }

    public static String formatResponseData(Object obj) {
        if (obj == null) {
            return null;
        }
        if (!(obj instanceof byte[])) {
            return String.valueOf(obj);
        }
        try {
            return new String((byte[]) obj, "UTF-8");
        } catch (Exception e10) {
            e10.printStackTrace();
            return null;
        }
    }

    public static String formatTopic(String str, String str2, String str3) {
        return d.i("/dev/", str, "/", str2, str3);
    }

    public static String getEventTopicStr(DeviceModel deviceModel, String str) {
        ResDescpt.ResElementType resElementType = ResDescpt.ResElementType.EVENT;
        ALog.d(TAG, "getEventTopicStr identifier:" + str + " type:" + resElementType + " deviceModel:" + deviceModel);
        if (TextUtils.isEmpty(str) || resElementType == null) {
            ALog.e(TAG, "getTopicStr null");
            return null;
        }
        if (deviceModel == null) {
            return null;
        }
        return "/sys/" + deviceModel.getProfile().getProdKey() + "/" + deviceModel.getProfile().getName() + "/thing/event/" + str + "/post";
    }

    public static int getRandomInt() {
        return sRandom.nextInt();
    }

    public static String getRandomString() {
        return getRandomString(16);
    }

    public static String getServiceTopicStr(DeviceModel deviceModel, String str) {
        ResDescpt.ResElementType resElementType = ResDescpt.ResElementType.SERVICE;
        ALog.d(TAG, "getServiceTopicStr identifier:" + str + " type:" + resElementType + " deviceModel:" + deviceModel);
        if (TextUtils.isEmpty(str) || resElementType == null) {
            ALog.e(TAG, "getTopicStr null");
            return null;
        }
        if (deviceModel == null) {
            return null;
        }
        return "/sys/" + deviceModel.getProfile().getProdKey() + "/" + deviceModel.getProfile().getName() + TmpConstant.PATH_GROUP_PRE + str;
    }

    public static String getTopicStr(DeviceModel deviceModel, String str) {
        ResDescpt.ResElementType resElementTypeA = e.a(deviceModel, str);
        ALog.d(TAG, "getTopicStr identifier:" + str + " type:" + resElementTypeA + " deviceModel:" + deviceModel);
        if (TextUtils.isEmpty(str) || resElementTypeA == null) {
            ALog.e(TAG, "getTopicStr null");
            return null;
        }
        StringBuilder sb2 = new StringBuilder();
        int i3 = AnonymousClass1.$SwitchMap$com$aliyun$alink$linksdk$tmp$resource$ResDescpt$ResElementType[resElementTypeA.ordinal()];
        if (i3 != 1) {
            if (i3 != 2) {
                if (i3 != 3) {
                    if (i3 == 4) {
                        sb2 = new StringBuilder(TmpConstant.PATH_DISCOVERY);
                    } else if (i3 == 5 && deviceModel != null) {
                        sb2 = new StringBuilder("/");
                        sb2.append("dev/");
                        sb2.append(deviceModel.getProfile().getProdKey());
                        sb2.append("/");
                        sb2.append(deviceModel.getProfile().getName());
                        sb2.append("/core/service/");
                        sb2.append(str);
                    }
                } else if (deviceModel != null) {
                    sb2 = new StringBuilder("/");
                    sb2.append("sys/");
                    sb2.append(deviceModel.getProfile().getProdKey());
                    sb2.append("/");
                    sb2.append(deviceModel.getProfile().getName());
                    if (str.equalsIgnoreCase("post")) {
                        sb2.append("/thing/event/property/");
                        sb2.append(str);
                    } else {
                        o.B(sb2, "/thing/event/", str, "/post");
                    }
                }
            } else if (deviceModel != null) {
                sb2 = new StringBuilder("/");
                sb2.append("sys/");
                sb2.append(deviceModel.getProfile().getProdKey());
                sb2.append("/");
                sb2.append(deviceModel.getProfile().getName());
                sb2.append(TmpConstant.PATH_GROUP_PRE);
                sb2.append(str);
            }
        } else if (deviceModel != null) {
            sb2 = new StringBuilder("/");
            sb2.append("sys/");
            sb2.append(deviceModel.getProfile().getProdKey());
            sb2.append("/");
            sb2.append(deviceModel.getProfile().getName());
            sb2.append("/thing/service/property/");
            sb2.append(str);
        }
        return sb2.toString();
    }

    public static String queryDeviceName(Uri uri) {
        List<String> pathSegments = uri.getPathSegments();
        if (pathSegments == null || pathSegments.size() <= 2) {
            return null;
        }
        return pathSegments.get(2);
    }

    public static String queryEventIdentifier(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (str.equalsIgnoreCase(TmpConstant.METHOD_PROPERTY_POST)) {
            return "post";
        }
        String[] strArrSplit = str.split("\\.");
        if (strArrSplit == null || strArrSplit.length <= 1) {
            return null;
        }
        return "post".equalsIgnoreCase(strArrSplit[strArrSplit.length - 1]) ? strArrSplit[strArrSplit.length - 2] : strArrSplit[strArrSplit.length - 1];
    }

    public static String queryProduct(Uri uri) {
        List<String> pathSegments = uri.getPathSegments();
        if (pathSegments == null || pathSegments.size() <= 1) {
            return null;
        }
        return pathSegments.get(1);
    }

    public static String getRandomString(int i3) {
        StringBuilder sb2 = new StringBuilder(i3);
        for (int i10 = 0; i10 < i3; i10++) {
            sb2.append(RANDOM_BYTE.charAt(sRandom.nextInt(62)));
        }
        return sb2.toString();
    }

    public static String combineStr(String str, String str2, String str3) {
        return o.o(str, str2, str3);
    }

    public static String byte2hex(byte[] bArr) {
        if (bArr == null) {
            return "";
        }
        return byte2hex(bArr, bArr.length);
    }
}
