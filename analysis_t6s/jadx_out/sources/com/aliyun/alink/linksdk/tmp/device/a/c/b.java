package com.aliyun.alink.linksdk.tmp.device.a.c;

import android.text.TextUtils;
import androidx.media3.common.d;
import com.alibaba.fastjson.JSON;
import com.aliyun.alink.linksdk.tmp.config.GroupConfig;
import com.aliyun.alink.linksdk.tmp.data.auth.AccessInfo;
import com.aliyun.alink.linksdk.tmp.device.a.e;
import com.aliyun.alink.linksdk.tmp.device.request.IGateWayRequestListener;
import com.aliyun.alink.linksdk.tmp.device.request.localgroup.GetLocalControlInfoRequest;
import com.aliyun.alink.linksdk.tmp.device.request.localgroup.QueryLocalGroupDeviceRequest;
import com.aliyun.alink.linksdk.tmp.listener.IDevListener;
import com.aliyun.alink.linksdk.tmp.storage.TmpStorage;
import com.aliyun.alink.linksdk.tmp.utils.ErrorInfo;
import com.aliyun.alink.linksdk.tools.AError;
import com.aliyun.alink.linksdk.tools.ALog;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class b extends e<b> {
    public b(com.aliyun.alink.linksdk.tmp.device.b bVar, IDevListener iDevListener) {
        super(bVar, iDevListener);
    }

    @Override // com.aliyun.alink.linksdk.tmp.device.a.a
    public synchronized boolean a() {
        com.aliyun.alink.linksdk.tmp.device.b bVar = this.c.get();
        if (bVar == null) {
            ALog.e("[Tmp]AsyncTask", "groupImpl empty");
            b((Object) null, new ErrorInfo(302, "param is invalid"));
            return false;
        }
        final GroupConfig groupConfigA = bVar.a();
        if (groupConfigA == null) {
            ALog.e("[Tmp]AsyncTask", "groupConfig empty");
            b((Object) null, new ErrorInfo(302, "param is invalid"));
            return false;
        }
        final String str = groupConfigA.groupId;
        if (TextUtils.isEmpty(groupConfigA.localGroupId)) {
            groupConfigA.localGroupId = TmpStorage.getInstance().getLocalGroupId(str);
        }
        GetLocalControlInfoRequest getLocalControlInfoRequest = new GetLocalControlInfoRequest();
        getLocalControlInfoRequest.controlGroupId = str;
        ALog.d("[Tmp]AsyncTask", "GetLocalGroupInfotTask action localGroupId:" + groupConfigA.localGroupId);
        if (TextUtils.isEmpty(groupConfigA.localGroupId)) {
            getLocalControlInfoRequest.sendRequest(getLocalControlInfoRequest, new IGateWayRequestListener<GetLocalControlInfoRequest, GetLocalControlInfoRequest.GetLocalControlInfoResponse>() { // from class: com.aliyun.alink.linksdk.tmp.device.a.c.b.1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // com.aliyun.alink.linksdk.tmp.device.request.IGateWayRequestListener
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public void onSuccess(GetLocalControlInfoRequest getLocalControlInfoRequest2, GetLocalControlInfoRequest.GetLocalControlInfoResponse getLocalControlInfoResponse) {
                    T t3;
                    if (getLocalControlInfoResponse == null || (t3 = getLocalControlInfoResponse.data) == 0) {
                        ALog.e("[Tmp]AsyncTask", "getLocalControlInfoRequest onSuccess result empty");
                        b.this.b((Object) null, new ErrorInfo(302, "param is invalid"));
                        return;
                    }
                    AccessInfo accessInfo = new AccessInfo(((GetLocalControlInfoRequest.GetLocalControlInfoResponse.GetLocalControlInfoData) t3).accessKey, ((GetLocalControlInfoRequest.GetLocalControlInfoResponse.GetLocalControlInfoData) t3).accessToken);
                    GroupConfig groupConfig = groupConfigA;
                    groupConfig.localGroupId = ((GetLocalControlInfoRequest.GetLocalControlInfoResponse.GetLocalControlInfoData) getLocalControlInfoResponse.data).localGroupId;
                    groupConfig.accessInfo = accessInfo;
                    TmpStorage.getInstance().saveLocalGroupId(str, ((GetLocalControlInfoRequest.GetLocalControlInfoResponse.GetLocalControlInfoData) getLocalControlInfoResponse.data).localGroupId);
                    TmpStorage.getInstance().saveGroupAccessInfo(str, accessInfo);
                    b.this.a(groupConfigA);
                }

                @Override // com.aliyun.alink.linksdk.tmp.device.request.IGateWayRequestListener
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public void onFail(GetLocalControlInfoRequest getLocalControlInfoRequest2, AError aError) {
                    ALog.e("[Tmp]AsyncTask", "getLocalControlInfoRequest onFail error :" + aError);
                    b.this.b((Object) null, new ErrorInfo(302, "param is invalid"));
                }
            });
        } else {
            a(groupConfigA);
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(final GroupConfig groupConfig) {
        if (groupConfig == null) {
            ALog.e("[Tmp]AsyncTask", "getLocalState call empty groupConfig empty");
            b((Object) null, new ErrorInfo(300, "param is invalid"));
            return;
        }
        if (groupConfig.localGroupDeviceData == null) {
            try {
                groupConfig.localGroupDeviceData = (QueryLocalGroupDeviceRequest.QueryLocalGroupDeviceResData) JSON.parseObject(TmpStorage.getInstance().getLocalGroupInfo(groupConfig.groupId), QueryLocalGroupDeviceRequest.QueryLocalGroupDeviceResData.class);
            } catch (Exception e10) {
                d.w(e10, new StringBuilder("parseObject error:"), "[Tmp]AsyncTask");
            }
        }
        QueryLocalGroupDeviceRequest queryLocalGroupDeviceRequest = new QueryLocalGroupDeviceRequest();
        queryLocalGroupDeviceRequest.localGroupId = groupConfig.localGroupId;
        if (groupConfig.localGroupDeviceData != null) {
            a((Object) null, (Object) null);
        } else {
            queryLocalGroupDeviceRequest.sendRequest(queryLocalGroupDeviceRequest, new IGateWayRequestListener<QueryLocalGroupDeviceRequest, QueryLocalGroupDeviceRequest.QueryLocalGroupDeviceResponse>() { // from class: com.aliyun.alink.linksdk.tmp.device.a.c.b.2
                /* JADX WARN: Multi-variable type inference failed */
                @Override // com.aliyun.alink.linksdk.tmp.device.request.IGateWayRequestListener
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public void onSuccess(QueryLocalGroupDeviceRequest queryLocalGroupDeviceRequest2, QueryLocalGroupDeviceRequest.QueryLocalGroupDeviceResponse queryLocalGroupDeviceResponse) {
                    T t3;
                    if (queryLocalGroupDeviceResponse == null || (t3 = queryLocalGroupDeviceResponse.data) == 0) {
                        ALog.e("[Tmp]AsyncTask", "QueryLocalGroupDeviceRequest result empty");
                        b.this.b((Object) null, new ErrorInfo(300, "param is invalid"));
                    } else {
                        groupConfig.localGroupDeviceData = (QueryLocalGroupDeviceRequest.QueryLocalGroupDeviceResData) t3;
                        TmpStorage.getInstance().saveLocalGroupInfo(groupConfig.groupId, JSON.toJSONString(queryLocalGroupDeviceResponse.data));
                        b.this.a((Object) null, (Object) null);
                    }
                }

                @Override // com.aliyun.alink.linksdk.tmp.device.request.IGateWayRequestListener
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public void onFail(QueryLocalGroupDeviceRequest queryLocalGroupDeviceRequest2, AError aError) {
                    ALog.e("[Tmp]AsyncTask", "queryLocalGroupDeviceRequest QueryLocalGroupDeviceRequest onFail error:" + aError);
                    b.this.b((Object) null, new ErrorInfo(300, "param is invalid"));
                }
            });
        }
    }
}
