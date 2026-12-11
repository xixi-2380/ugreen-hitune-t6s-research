package com.aliyun.alink.linksdk.alcs.lpbs.bridge.a;

import com.aliyun.alink.linksdk.alcs.api.ICAConnectListener;
import com.aliyun.alink.linksdk.alcs.api.ICAMsgListener;
import com.aliyun.alink.linksdk.alcs.data.ica.ICAAuthPairs;
import com.aliyun.alink.linksdk.alcs.data.ica.ICAAuthParams;
import com.aliyun.alink.linksdk.alcs.data.ica.ICADeviceInfo;
import com.aliyun.alink.linksdk.alcs.data.ica.ICADiscoveryDeviceInfo;
import com.aliyun.alink.linksdk.alcs.data.ica.ICARspMessage;
import com.aliyun.alink.linksdk.alcs.lpbs.component.auth.IAuthProvider;
import com.aliyun.alink.linksdk.alcs.lpbs.component.auth.IAuthProviderListener;
import com.aliyun.alink.linksdk.alcs.lpbs.data.PalDeviceInfo;
import com.aliyun.alink.linksdk.tools.ALog;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class j implements IAuthProvider {
    private static final String c = "[AlcsLPBS]ICALocalAuthProvider";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected com.aliyun.alink.linksdk.alcs.lpbs.bridge.a.b.d f15260a = new com.aliyun.alink.linksdk.alcs.lpbs.bridge.a.b.e();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected com.aliyun.alink.linksdk.alcs.lpbs.bridge.a.b.f f15261b;

    public j(com.aliyun.alink.linksdk.alcs.lpbs.bridge.a.b.f fVar) {
        this.f15261b = fVar;
    }

    @Override // com.aliyun.alink.linksdk.alcs.lpbs.component.auth.IAuthProvider
    public void queryAuthInfo(final PalDeviceInfo palDeviceInfo, String str, Object obj, final IAuthProviderListener iAuthProviderListener) {
        com.aliyun.alink.linksdk.alcs.lpbs.bridge.a.b.f fVar;
        if (iAuthProviderListener == null) {
            ALog.e(c, "queryAuthInfo listener null");
            return;
        }
        if (palDeviceInfo == null || obj == null || (fVar = this.f15261b) == null) {
            ALog.e(c, "queryAuthInfo palDeviceInfo or params or mStoragenull");
            iAuthProviderListener.onComplete(palDeviceInfo, null);
            return;
        }
        ICAAuthParams iCAAuthParamsA = fVar.a(palDeviceInfo.getDevId());
        ALog.d(c, "mStorage getAccessInfo icaAuthParams:" + iCAAuthParamsA);
        if (iCAAuthParamsA != null) {
            iAuthProviderListener.onComplete(palDeviceInfo, iCAAuthParamsA);
        } else {
            this.f15260a.a((ICADiscoveryDeviceInfo) obj, new ICAConnectListener() { // from class: com.aliyun.alink.linksdk.alcs.lpbs.bridge.a.j.1
                @Override // com.aliyun.alink.linksdk.alcs.api.ICAConnectListener
                public void onLoad(int i3, String str2, ICADeviceInfo iCADeviceInfo) {
                    if (i3 != 200) {
                        iAuthProviderListener.onComplete(palDeviceInfo, null);
                    } else {
                        final ICAAuthPairs iCAAuthPairsA = com.aliyun.alink.linksdk.alcs.lpbs.bridge.a.b.b.a("0");
                        j.this.f15260a.a(iCAAuthPairsA.authServerParams, new ICAMsgListener() { // from class: com.aliyun.alink.linksdk.alcs.lpbs.bridge.a.j.1.1
                            @Override // com.aliyun.alink.linksdk.alcs.api.ICAMsgListener
                            public void onLoad(ICARspMessage iCARspMessage) {
                                if (iCARspMessage == null || iCARspMessage.code != 0) {
                                    j.this.f15260a.a();
                                    AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                                    iAuthProviderListener.onComplete(palDeviceInfo, null);
                                    return;
                                }
                                AnonymousClass1 anonymousClass2 = AnonymousClass1.this;
                                com.aliyun.alink.linksdk.alcs.lpbs.bridge.a.b.f fVar2 = j.this.f15261b;
                                String devId = palDeviceInfo.getDevId();
                                ICAAuthParams iCAAuthParams = iCAAuthPairsA.authParams;
                                fVar2.a(devId, iCAAuthParams.accessKey, iCAAuthParams.accessToken);
                                j.this.f15260a.a();
                                AnonymousClass1 anonymousClass3 = AnonymousClass1.this;
                                iAuthProviderListener.onComplete(palDeviceInfo, iCAAuthPairsA.authParams);
                            }
                        });
                    }
                }
            });
        }
    }
}
