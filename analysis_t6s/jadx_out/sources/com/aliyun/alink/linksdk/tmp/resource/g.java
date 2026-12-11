package com.aliyun.alink.linksdk.tmp.resource;

import android.text.TextUtils;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.aliyun.alink.linksdk.cmp.api.ResourceRequest;
import com.aliyun.alink.linksdk.cmp.connect.alcs.CoAPResource;
import com.aliyun.alink.linksdk.cmp.core.base.AResource;
import com.aliyun.alink.linksdk.cmp.core.listener.IResourceRequestListener;
import com.aliyun.alink.linksdk.cmp.core.listener.IResourceResponseListener;
import com.aliyun.alink.linksdk.tmp.utils.ErrorInfo;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.aliyun.alink.linksdk.tools.AError;
import com.aliyun.alink.linksdk.tools.ALog;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class g implements IResourceRequestListener {
    private static final String c = "[Tmp]TResRequestListener";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected b f15721a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected String f15722b;

    public g(String str, b bVar) {
        this.f15721a = bVar;
        this.f15722b = str;
    }

    @Override // com.aliyun.alink.linksdk.cmp.core.listener.IBaseListener
    public void onFailure(AError aError) {
        androidx.media3.common.d.C(new StringBuilder("onFailure mIdentifer:"), this.f15722b, c);
        b bVar = this.f15721a;
        if (bVar != null) {
            bVar.onFail(null, new ErrorInfo(aError));
        }
    }

    @Override // com.aliyun.alink.linksdk.cmp.core.listener.IResourceRequestListener
    public void onHandleRequest(AResource aResource, ResourceRequest resourceRequest, IResourceResponseListener iResourceResponseListener) {
        ALog.d(c, "onHandleRequest identifier:" + this.f15722b + " aResource:" + aResource + " request:" + resourceRequest + " mHandler:" + this.f15721a);
        String str = null;
        String str2 = (aResource == null || !(aResource instanceof CoAPResource)) ? null : ((CoAPResource) aResource).topic;
        if (resourceRequest != null && !TextUtils.isEmpty(this.f15722b) && this.f15722b.contains(TmpConstant.IDENTIFIER_RAW_DATA_DOWN)) {
            this.f15721a.onProcess(this.f15722b, str2, resourceRequest, new d(resourceRequest, aResource, iResourceResponseListener));
            return;
        }
        if (resourceRequest == null) {
            ALog.w(c, "onHandleRequest request error" + resourceRequest);
            return;
        }
        Object obj = resourceRequest.payloadObj;
        if (obj instanceof byte[]) {
            try {
                str = new String((byte[]) obj, "UTF-8");
            } catch (Exception e10) {
                e10.printStackTrace();
            }
        } else {
            str = String.valueOf(obj);
        }
        androidx.media3.common.d.y("onHandleRequest payload:", str, c);
        String string = "0";
        try {
            JSONObject object = JSON.parseObject(str);
            if (object != null) {
                string = object.getString("id");
            }
        } catch (Exception e11) {
            ALog.w(c, "onHandleRequest:" + e11.toString());
        }
        this.f15721a.onProcess(this.f15722b, resourceRequest.topic, str, new i(resourceRequest, aResource, string, iResourceResponseListener));
    }

    @Override // com.aliyun.alink.linksdk.cmp.core.listener.IBaseListener
    public void onSuccess() {
        androidx.media3.common.d.C(new StringBuilder("onSuccess mIdentifer:"), this.f15722b, c);
        b bVar = this.f15721a;
        if (bVar != null) {
            bVar.onSuccess(null, null);
        }
    }
}
