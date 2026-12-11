package com.aliyun.alink.linksdk.tmp.connect.a.a;

import android.text.TextUtils;
import com.aliyun.alink.linksdk.alcs.coap.AlcsCoAPConstant;
import com.aliyun.alink.linksdk.alcs.data.ica.ICAAuthParams;
import com.aliyun.alink.linksdk.alcs.data.ica.ICAOptions;
import com.aliyun.alink.linksdk.alcs.lpbs.data.PalDeviceInfo;
import com.aliyun.alink.linksdk.alcs.lpbs.data.group.PalGroupInfo;
import com.aliyun.alink.linksdk.alcs.lpbs.data.group.PalGroupReqMessage;
import com.aliyun.alink.linksdk.alcs.lpbs.data.ica.group.ICAGroupOption;
import com.aliyun.alink.linksdk.tmp.api.DeviceBasicData;
import com.aliyun.alink.linksdk.tmp.api.DeviceManager;
import com.aliyun.alink.linksdk.tmp.connect.CommonRequestBuilder;
import com.aliyun.alink.linksdk.tmp.connect.d;
import com.aliyun.alink.linksdk.tmp.data.device.Option;
import com.aliyun.alink.linksdk.tmp.device.payload.service.ServiceRequestPayload;
import com.aliyun.alink.linksdk.tmp.device.request.localgroup.QueryLocalGroupDeviceRequest;
import com.aliyun.alink.linksdk.tmp.utils.GsonUtils;
import com.aliyun.alink.linksdk.tmp.utils.TmpEnum;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class b extends a<b, ServiceRequestPayload> {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private String f15425m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private String f15426n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private String f15427o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private String f15428p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private Option f15429q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private List<DeviceBasicData> f15430r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private QueryLocalGroupDeviceRequest.QueryLocalGroupDeviceResData f15431s;

    public b(String str, String str2) {
        this.f15425m = str;
        this.f15426n = str2;
    }

    public static b a(String str, String str2) {
        return new b(str, str2);
    }

    public b b(String str, String str2) {
        this.f15427o = str;
        this.f15428p = str2;
        return this;
    }

    @Override // com.aliyun.alink.linksdk.tmp.connect.a.a.a, com.aliyun.alink.linksdk.tmp.connect.CommonRequestBuilder
    public d c() {
        PalGroupReqMessage palGroupReqMessage = new PalGroupReqMessage();
        palGroupReqMessage.topic = CommonRequestBuilder.d(this.f15425m);
        palGroupReqMessage.payload = (TextUtils.isEmpty(this.f15418g) ? GsonUtils.toJson(this.f15421l) : this.f15418g).getBytes();
        PalGroupInfo palGroupInfo = new PalGroupInfo();
        palGroupReqMessage.groupInfo = palGroupInfo;
        palGroupInfo.groupId = this.f15426n;
        QueryLocalGroupDeviceRequest.QueryLocalGroupDeviceResData queryLocalGroupDeviceResData = this.f15431s;
        if (queryLocalGroupDeviceResData != null) {
            palGroupInfo.deviceArray = new PalDeviceInfo[queryLocalGroupDeviceResData.totalNum];
            int i3 = 0;
            while (true) {
                QueryLocalGroupDeviceRequest.QueryLocalGroupDeviceResData queryLocalGroupDeviceResData2 = this.f15431s;
                if (i3 >= queryLocalGroupDeviceResData2.totalNum) {
                    break;
                }
                QueryLocalGroupDeviceRequest.QueryLocalGroupDeviceResDataInner queryLocalGroupDeviceResDataInner = queryLocalGroupDeviceResData2.items.get(i3);
                DeviceBasicData deviceBasicData = DeviceManager.getInstance().getDeviceBasicData(queryLocalGroupDeviceResDataInner.getDeviceId());
                if (deviceBasicData == null) {
                    palGroupReqMessage.groupInfo.deviceArray[i3] = new PalDeviceInfo(queryLocalGroupDeviceResDataInner.productKey, queryLocalGroupDeviceResDataInner.deviceName);
                } else {
                    palGroupReqMessage.groupInfo.deviceArray[i3] = new PalDeviceInfo(queryLocalGroupDeviceResDataInner.productKey, queryLocalGroupDeviceResDataInner.deviceName, deviceBasicData.getAddr());
                }
                i3++;
            }
        }
        ICAOptions iCAOptions = new ICAOptions();
        iCAOptions.code = AlcsCoAPConstant.Code.GET.value;
        Option option = this.f15429q;
        iCAOptions.type = (option == null ? TmpEnum.QoSLevel.QoS_CON : option.getQoSLevel()).getValue();
        ICAAuthParams iCAAuthParams = new ICAAuthParams();
        iCAAuthParams.accessKey = this.f15427o;
        iCAAuthParams.accessToken = this.f15428p;
        ICAGroupOption iCAGroupOption = new ICAGroupOption();
        iCAGroupOption.icaOptions = iCAOptions;
        iCAGroupOption.icaAuthParams = iCAAuthParams;
        palGroupReqMessage.palOptions = iCAGroupOption;
        return new d(palGroupReqMessage);
    }

    public b a(Option option) {
        this.f15429q = option;
        return this;
    }

    public b a(QueryLocalGroupDeviceRequest.QueryLocalGroupDeviceResData queryLocalGroupDeviceResData) {
        this.f15431s = queryLocalGroupDeviceResData;
        return this;
    }
}
