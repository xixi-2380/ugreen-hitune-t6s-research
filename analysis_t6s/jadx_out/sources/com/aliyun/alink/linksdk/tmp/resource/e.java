package com.aliyun.alink.linksdk.tmp.resource;

import android.text.TextUtils;
import com.aliyun.alink.linksdk.tmp.api.OutputParams;
import com.aliyun.alink.linksdk.tmp.devicemodel.DeviceModel;
import com.aliyun.alink.linksdk.tmp.listener.IPublishResourceListener;
import com.aliyun.alink.linksdk.tmp.utils.TextHelper;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected static final String f15716a = "[Tmp]TResManager";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected Map<String, b> f15717b;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        protected static e f15718a = new e();
    }

    public static e a() {
        return a.f15718a;
    }

    public String b(com.aliyun.alink.linksdk.tmp.connect.b bVar, String str, DeviceModel deviceModel, String str2, boolean z10, b bVar2) {
        String topicStr = TextHelper.getTopicStr(deviceModel, str2);
        if (a(bVar, str, str2, topicStr, z10, bVar2)) {
            return topicStr;
        }
        return null;
    }

    private e() {
        this.f15717b = new HashMap();
    }

    public String a(com.aliyun.alink.linksdk.tmp.connect.b bVar, String str, DeviceModel deviceModel, String str2, boolean z10, b bVar2) {
        String serviceTopicStr = TextHelper.getServiceTopicStr(deviceModel, str2);
        if (a(bVar, str, str2, serviceTopicStr, z10, bVar2)) {
            return serviceTopicStr;
        }
        return null;
    }

    public String b(com.aliyun.alink.linksdk.tmp.connect.b bVar, DeviceModel deviceModel, String str, boolean z10, b bVar2) {
        return b(bVar, null, deviceModel, str, z10, bVar2);
    }

    public String a(com.aliyun.alink.linksdk.tmp.connect.b bVar, DeviceModel deviceModel, String str, boolean z10, b bVar2) {
        return a(bVar, (String) null, deviceModel, str, z10, bVar2);
    }

    public boolean b(com.aliyun.alink.linksdk.tmp.connect.b bVar, DeviceModel deviceModel, String str) {
        return a(bVar, str, TextHelper.getTopicStr(deviceModel, str));
    }

    public boolean a(com.aliyun.alink.linksdk.tmp.connect.b bVar, DeviceModel deviceModel, String str) {
        return a(bVar, str, TextHelper.getServiceTopicStr(deviceModel, str));
    }

    public boolean b(com.aliyun.alink.linksdk.tmp.connect.b bVar, DeviceModel deviceModel, String str, OutputParams outputParams, IPublishResourceListener iPublishResourceListener) {
        return a(bVar, str, "", TextHelper.getEventTopicStr(deviceModel, str), outputParams, iPublishResourceListener);
    }

    public boolean a(com.aliyun.alink.linksdk.tmp.connect.b bVar, DeviceModel deviceModel, String str, OutputParams outputParams, IPublishResourceListener iPublishResourceListener) {
        return a(bVar, str, deviceModel.getEventMethod(str), TextHelper.getTopicStr(deviceModel, str), outputParams, iPublishResourceListener);
    }

    public boolean a(com.aliyun.alink.linksdk.tmp.connect.b bVar, String str, String str2, String str3, boolean z10, b bVar2) {
        return bVar.a(str, str2, str3, z10, bVar2);
    }

    public boolean a(com.aliyun.alink.linksdk.tmp.connect.b bVar, String str, String str2, boolean z10, b bVar2) {
        return a(bVar, (String) null, str, str2, z10, bVar2);
    }

    public boolean a(com.aliyun.alink.linksdk.tmp.connect.b bVar, String str, String str2) {
        return bVar.a(str, str2);
    }

    public boolean a(com.aliyun.alink.linksdk.tmp.connect.b bVar, String str, String str2, String str3, OutputParams outputParams, IPublishResourceListener iPublishResourceListener) {
        return bVar.a(str, str2, str3, outputParams, iPublishResourceListener);
    }

    public boolean a(com.aliyun.alink.linksdk.tmp.connect.b bVar, String str, String str2, byte[] bArr, IPublishResourceListener iPublishResourceListener) {
        return bVar.a(str, str2, bArr, iPublishResourceListener);
    }

    public static ResDescpt.ResElementType a(DeviceModel deviceModel, String str) {
        if (TextUtils.isEmpty(str)) {
            return ResDescpt.ResElementType.SERVICE;
        }
        if (str.equalsIgnoreCase("dev")) {
            return ResDescpt.ResElementType.DISCOVERY;
        }
        if (!str.equalsIgnoreCase(TmpConstant.PROPERTY_IDENTIFIER_GET) && !str.equalsIgnoreCase(TmpConstant.PROPERTY_IDENTIFIER_SET)) {
            if (deviceModel != null && !TextUtils.isEmpty(deviceModel.getEventMethod(str))) {
                return ResDescpt.ResElementType.EVENT;
            }
            if (deviceModel != null && !TextUtils.isEmpty(deviceModel.getServiceMethod(str))) {
                return ResDescpt.ResElementType.SERVICE;
            }
            return ResDescpt.ResElementType.ALCS;
        }
        return ResDescpt.ResElementType.PROPERTY;
    }
}
