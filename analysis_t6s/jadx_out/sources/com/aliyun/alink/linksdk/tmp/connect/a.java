package com.aliyun.alink.linksdk.tmp.connect;

import com.aliyun.alink.linksdk.alcs.lpbs.api.AlcsPalConst;
import com.aliyun.alink.linksdk.cmp.api.ConnectSDK;
import com.aliyun.alink.linksdk.cmp.connect.alcs.AlcsConnectConfig;
import com.aliyun.alink.linksdk.cmp.connect.alcs.AlcsServerConnectConfig;
import com.aliyun.alink.linksdk.cmp.connect.alcs.AlcsServerConnectOption;
import com.aliyun.alink.linksdk.cmp.core.base.ConnectState;
import com.aliyun.alink.linksdk.lpbs.lpbstgmesh.data.TgMeshExtraConnectParams;
import com.aliyun.alink.linksdk.tmp.TmpSdk;
import com.aliyun.alink.linksdk.tmp.api.DeviceBasicData;
import com.aliyun.alink.linksdk.tmp.api.OutputParams;
import com.aliyun.alink.linksdk.tmp.config.DefaultClientConfig;
import com.aliyun.alink.linksdk.tmp.config.DefaultServerConfig;
import com.aliyun.alink.linksdk.tmp.config.DeviceConfig;
import com.aliyun.alink.linksdk.tmp.device.payload.ValueWrapper;
import com.aliyun.alink.linksdk.tmp.listener.IDevListener;
import com.aliyun.alink.linksdk.tmp.storage.TmpStorage;
import com.aliyun.alink.linksdk.tools.ALog;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected static final String f15423a = "[Tmp]ConnectFactory";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f15424b = "Alcs_Connect_ID";
    protected static volatile com.aliyun.alink.linksdk.tmp.connect.b.a.a c;

    public static b a(String str, String str2, String str3) {
        return new com.aliyun.alink.linksdk.tmp.connect.b.a.a(str, str2, str3);
    }

    /* JADX WARN: Type inference failed for: r3v22, types: [ExtraConnectParams, com.aliyun.alink.linksdk.lpbs.lpbstgmesh.data.TgMeshExtraConnectParams] */
    public static String b(DeviceBasicData deviceBasicData, DeviceConfig deviceConfig, IDevListener iDevListener) {
        ALog.d(f15423a, "createConnectId local client");
        DefaultClientConfig defaultClientConfig = (DefaultClientConfig) deviceConfig;
        String str = f15424b + deviceConfig.getBasicData().getProductKey() + deviceConfig.getBasicData().getDeviceName();
        com.aliyun.alink.linksdk.tmp.connect.b.a.d dVar = new com.aliyun.alink.linksdk.tmp.connect.b.a.d(str, iDevListener);
        if (ConnectSDK.getInstance().isConnectRegisted(str) && (ConnectState.DISCONNECTED == ConnectSDK.getInstance().getConnectState(str) || ConnectState.CONNECTFAIL == ConnectSDK.getInstance().getConnectState(str))) {
            ALog.w(f15423a, "createConnectId isConnectRegisted true but DISCONNECTED local connectId:" + str);
            ConnectSDK.getInstance().unregisterConnect(str);
        }
        if (ConnectSDK.getInstance().isConnectRegisted(str) && ConnectState.CONNECTED == ConnectSDK.getInstance().getConnectState(str)) {
            ALog.w(f15423a, "CONNECTED createConnectId isConnectRegisted true local connectId:" + str);
            dVar.onSuccess();
            return str;
        }
        if (ConnectSDK.getInstance().isConnectRegisted(str) && ConnectState.CONNECTING == ConnectSDK.getInstance().getConnectState(str)) {
            ALog.w(f15423a, "CONNECTING createConnectId isConnectRegisted true local connectId:" + str);
            dVar.onSuccess();
            return str;
        }
        AlcsConnectConfig alcsConnectConfig = new AlcsConnectConfig();
        alcsConnectConfig.setDstAddr(deviceBasicData.getAddr());
        alcsConnectConfig.setDstPort(deviceBasicData.getPort());
        alcsConnectConfig.setProductKey(defaultClientConfig.getBasicData().getProductKey());
        alcsConnectConfig.setDeviceName(defaultClientConfig.getBasicData().getDeviceName());
        alcsConnectConfig.setAccessKey(defaultClientConfig.getAccessKey());
        alcsConnectConfig.setAccessToken(defaultClientConfig.getAccessToken());
        alcsConnectConfig.setIotId(defaultClientConfig.getBasicData().getIotId());
        alcsConnectConfig.setSecurity(true);
        alcsConnectConfig.mDataFormat = defaultClientConfig.mDateFormat;
        alcsConnectConfig.mConnectKeepType = defaultClientConfig.mConnectKeepType;
        if (deviceBasicData.isBleMeshDevice()) {
            try {
                alcsConnectConfig.mPluginId = AlcsPalConst.LPBS_TGMESH_PLUGIN_ID;
                ?? tgMeshExtraConnectParams = new TgMeshExtraConnectParams();
                ((TgMeshExtraConnectParams) tgMeshExtraConnectParams).unicastAddresses = new ArrayList();
                alcsConnectConfig.mExtraConnectParams = tgMeshExtraConnectParams;
            } catch (Exception e10) {
                androidx.media3.common.d.w(e10, new StringBuilder("createClientConnectId mesh error:"), f15423a);
            } catch (Throwable th) {
                ALog.e(f15423a, "createClientConnectId mesh Throwable:" + th.toString());
            }
        }
        StringBuilder sbS = D0.c.s("createConnectId local client connectId:", str, " ip:");
        sbS.append(deviceBasicData.getAddr());
        sbS.append(" port:");
        sbS.append(deviceBasicData.getPort());
        sbS.append(" pk:");
        sbS.append(defaultClientConfig.getBasicData().getProductKey());
        sbS.append(" dn:");
        sbS.append(defaultClientConfig.getBasicData().getDeviceName());
        sbS.append(" iotid:");
        sbS.append(defaultClientConfig.getBasicData().getIotId());
        ALog.d(f15423a, sbS.toString());
        ConnectSDK.getInstance().registerAlcsConnect(TmpSdk.getContext(), str, alcsConnectConfig, dVar);
        return str;
    }

    public static String c(DeviceBasicData deviceBasicData, DeviceConfig deviceConfig, IDevListener iDevListener) {
        ALog.d(f15423a, "createConnectId local server");
        DefaultServerConfig defaultServerConfig = (DefaultServerConfig) deviceConfig;
        AlcsServerConnectConfig alcsServerConnectConfig = new AlcsServerConnectConfig();
        alcsServerConnectConfig.setPrefix(defaultServerConfig.getPrefix());
        alcsServerConnectConfig.setSecret(defaultServerConfig.getSecret());
        alcsServerConnectConfig.setProductKey(deviceBasicData.getProductKey());
        alcsServerConnectConfig.setDeviceName(deviceBasicData.getDeviceName());
        alcsServerConnectConfig.setBlackClients(TmpStorage.getInstance().getBlackList(deviceBasicData.getDevId()));
        if (ConnectSDK.getInstance().isConnectRegisted(ConnectSDK.getInstance().getAlcsServerConnectId())) {
            if (!"Xtau@iot".equalsIgnoreCase(alcsServerConnectConfig.getPrefix()) && !"Yx3DdsyetbSezlvc".equalsIgnoreCase(alcsServerConnectConfig.getSecret())) {
                b(defaultServerConfig.getPrefix(), defaultServerConfig.getSecret());
            }
            new com.aliyun.alink.linksdk.tmp.connect.b.a.d(ConnectSDK.getInstance().getAlcsServerConnectId(), iDevListener).onSuccess();
        } else {
            ConnectSDK.getInstance().registerAlcsServerConnect(TmpSdk.getContext(), alcsServerConnectConfig, new com.aliyun.alink.linksdk.tmp.connect.b.a.d(ConnectSDK.getInstance().getAlcsServerConnectId(), iDevListener));
        }
        return ConnectSDK.getInstance().getAlcsServerConnectId();
    }

    public static b a(String str, String str2) {
        return new com.aliyun.alink.linksdk.tmp.connect.b.a.a(str, str2);
    }

    public static b a() {
        if (c == null) {
            synchronized (f15424b) {
                try {
                    if (c == null) {
                        c = new com.aliyun.alink.linksdk.tmp.connect.b.a.a(ConnectSDK.getInstance().getAlcsDiscoveryConnectId(), null, null);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return c;
    }

    public static String a(DeviceBasicData deviceBasicData, DeviceConfig deviceConfig, IDevListener iDevListener) {
        if (deviceBasicData.isLocal()) {
            if (deviceConfig.getDeviceType() != DeviceConfig.DeviceType.CLIENT && deviceConfig.getDeviceType() != DeviceConfig.DeviceType.PROVISION) {
                if (deviceConfig.getDeviceType() != DeviceConfig.DeviceType.SERVER && deviceConfig.getDeviceType() != DeviceConfig.DeviceType.PROVISION_RECEIVER) {
                    ALog.e(f15423a, "createConnectId local error");
                    return f15424b;
                }
                return c(deviceBasicData, deviceConfig, iDevListener);
            }
            return b(deviceBasicData, deviceConfig, iDevListener);
        }
        ALog.d(f15423a, "createConnectId api");
        iDevListener.onSuccess(null, new OutputParams(f15424b, new ValueWrapper.StringValueWrapper(ConnectSDK.getInstance().getApiGatewayConnectId())));
        return ConnectSDK.getInstance().getApiGatewayConnectId();
    }

    public static void a(String str) {
        if (androidx.media3.common.d.D("destroyConnect local connectId:", str, f15423a, str)) {
            ALog.e(f15423a, "destroyConnect local connectId empty");
        } else {
            ConnectSDK.getInstance().unregisterConnect(str);
        }
    }

    public static void b(String str, String str2) {
        StringBuilder sbS = D0.c.s("updateAlcsServerConnectOption authcode:", str, " ConnectId:");
        sbS.append(ConnectSDK.getInstance().getAlcsServerConnectId());
        ALog.d(f15423a, sbS.toString());
        if (ConnectSDK.getInstance().isConnectRegisted(ConnectSDK.getInstance().getAlcsServerConnectId())) {
            AlcsServerConnectOption alcsServerConnectOption = new AlcsServerConnectOption();
            alcsServerConnectOption.setOptionFlag(AlcsServerConnectOption.OptionFlag.ADD_PREFIX_SECRET);
            alcsServerConnectOption.setPrefix(str);
            alcsServerConnectOption.setSecrect(str2);
            ConnectSDK.getInstance().updateConnectOption(ConnectSDK.getInstance().getAlcsServerConnectId(), alcsServerConnectOption);
        }
    }

    public static void b(String str) {
        StringBuilder sbS = D0.c.s("removeAlcsServerAuthInfo authcode:", str, " ConnectId:");
        sbS.append(ConnectSDK.getInstance().getAlcsServerConnectId());
        ALog.d(f15423a, sbS.toString());
        if (ConnectSDK.getInstance().isConnectRegisted(ConnectSDK.getInstance().getAlcsServerConnectId())) {
            AlcsServerConnectOption alcsServerConnectOption = new AlcsServerConnectOption();
            alcsServerConnectOption.setOptionFlag(AlcsServerConnectOption.OptionFlag.DELETE_PREFIX);
            alcsServerConnectOption.setPrefix(str);
            ConnectSDK.getInstance().updateConnectOption(ConnectSDK.getInstance().getAlcsServerConnectId(), alcsServerConnectOption);
        }
    }
}
