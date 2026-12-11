package com.aliyun.alink.linksdk.tmp;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.aliyun.alink.linksdk.alcs.api.AlcsCoAPSdk;
import com.aliyun.alink.linksdk.alcs.jsengine.RhinoJsEngine;
import com.aliyun.alink.linksdk.alcs.lpbs.api.AlcsPalSdk;
import com.aliyun.alink.linksdk.alcs.lpbs.api.PluginMgrConfig;
import com.aliyun.alink.linksdk.alcs.lpbs.data.PalInitData;
import com.aliyun.alink.linksdk.alcs.lpbs.plugin.IPlugin;
import com.aliyun.alink.linksdk.cmp.api.ConnectSDK;
import com.aliyun.alink.linksdk.tmp.api.DeviceManager;
import com.aliyun.alink.linksdk.tmp.api.TmpInitConfig;
import com.aliyun.alink.linksdk.tmp.component.cloud.DefaultCloudProxyImpl;
import com.aliyun.alink.linksdk.tmp.component.cloud.ICloudProxy;
import com.aliyun.alink.linksdk.tmp.component.cloud.LpbsCloudProxyImpl;
import com.aliyun.alink.linksdk.tmp.component.pkdnconvert.DefaultDevInfoTrans;
import com.aliyun.alink.linksdk.tmp.connect.f;
import com.aliyun.alink.linksdk.tmp.device.c.b;
import com.aliyun.alink.linksdk.tmp.network.BluetoothStateMgr;
import com.aliyun.alink.linksdk.tmp.network.NetConnected;
import com.aliyun.alink.linksdk.tmp.service.CloudChannelFactoryImpl;
import com.aliyun.alink.linksdk.tmp.service.auth.CommonAuthProvider;
import com.aliyun.alink.linksdk.tmp.service.wifiprovision.ComboReProvision;
import com.aliyun.alink.linksdk.tmp.storage.JSQueryApiGateProvider;
import com.aliyun.alink.linksdk.tmp.storage.TmpStorage;
import com.aliyun.alink.linksdk.tools.ALog;
import com.aliyun.iot.breeze.api.Config;
import com.aliyun.iot.breeze.api.Factory;
import com.aliyun.iot.breeze.api.IBreeze;
import com.aliyun.iot.breeze.lpbs.Plugin;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class TmpSdk {
    public static IBreeze BREEZE = null;
    private static final String TAG = "[Tmp]TmpSdk";
    private static ICloudProxy mCloudProxy;
    private static TmpInitConfig mConfig;
    private static Context mContext;
    public static Handler mHandler;

    public static ICloudProxy getCloudProxy() {
        return mCloudProxy;
    }

    public static TmpInitConfig getConfig() {
        return mConfig;
    }

    public static Context getContext() {
        return mContext;
    }

    public static DeviceManager getDeviceManager() {
        return DeviceManager.getInstance();
    }

    public static void init(Context context, TmpInitConfig tmpInitConfig) {
        ICloudProxy iCloudProxy;
        mContext = context;
        mConfig = tmpInitConfig;
        if (tmpInitConfig == null || (iCloudProxy = tmpInitConfig.mCloudProxy) == null) {
            mCloudProxy = new DefaultCloudProxyImpl();
        } else {
            mCloudProxy = iCloudProxy;
        }
        AlcsCoAPSdk.init();
        initLpbs(tmpInitConfig);
        ConnectSDK.getInstance().init(mContext);
        TmpStorage.getInstance().init(context);
        f.a();
        mHandler = new Handler(Looper.getMainLooper());
        b.a(null);
        com.aliyun.alink.linksdk.tmp.device.c.a.a().b();
        NetConnected.init(context);
        BluetoothStateMgr.init(context);
        new com.aliyun.alink.linksdk.tmp.device.b.b().a();
        new ComboReProvision().start();
        ALog.d(TAG, "init context: " + context + " mConfig:" + mConfig + " mCloudProxy:" + mCloudProxy);
        try {
            DeviceManager.getInstance().startNotifyMonitor();
        } catch (Throwable unused) {
            ALog.e(TAG, "");
        }
    }

    public static void initLpbs(TmpInitConfig tmpInitConfig) {
        try {
            PluginMgrConfig pluginMgrConfig = new PluginMgrConfig();
            pluginMgrConfig.context = mContext;
            pluginMgrConfig.devInfoTrans = DefaultDevInfoTrans.getInstance();
            pluginMgrConfig.jsProvider = new JSQueryApiGateProvider();
            pluginMgrConfig.jsEngine = RhinoJsEngine.getInstance();
            pluginMgrConfig.cloudChannelFactory = new CloudChannelFactoryImpl();
            pluginMgrConfig.initData = new PalInitData(3);
            pluginMgrConfig.lpbsCloudProxy = new LpbsCloudProxyImpl();
            pluginMgrConfig.authProvider = new CommonAuthProvider();
            if (tmpInitConfig != null) {
                pluginMgrConfig.initData.deviceInfo = tmpInitConfig.mIcaPalDeviceInfo;
            }
            List<IPlugin> arrayList = tmpInitConfig == null ? null : tmpInitConfig.mLpbsPluginList;
            if (arrayList == null) {
                arrayList = new ArrayList<>();
            }
            try {
                try {
                    try {
                        try {
                            Plugin plugin = (Plugin) Class.forName("com.aliyun.iot.breeze.lpbs.Plugin").newInstance();
                            if (plugin != null) {
                                arrayList.add(plugin);
                                Config configBuild = new Config.Builder().debug(true).log(true).logLevel(2).build();
                                IBreeze iBreezeCreateBreeze = Factory.createBreeze(mContext);
                                BREEZE = iBreezeCreateBreeze;
                                iBreezeCreateBreeze.configure(configBuild);
                            } else {
                                ALog.w(TAG, "(Plugin)pluginClass.newInstance() null");
                            }
                        } catch (Exception e10) {
                            ALog.w(TAG, "breezePlugin Exception:" + e10.toString());
                        }
                    } catch (Throwable th) {
                        ALog.w(TAG, "breezePlugin throwable:" + th.toString());
                    }
                } catch (NoClassDefFoundError e11) {
                    ALog.w(TAG, "breezePlugin noClassDefFoundError:" + e11.toString());
                }
            } catch (ClassNotFoundException e12) {
                ALog.w(TAG, "breezePlugin ClassNotFoundException:" + e12.toString());
            }
            try {
                try {
                    com.aliyun.alink.linksdk.lpbs.lpbstgmesh.Plugin plugin2 = (com.aliyun.alink.linksdk.lpbs.lpbstgmesh.Plugin) Class.forName("com.aliyun.alink.linksdk.lpbs.lpbstgmesh.Plugin").newInstance();
                    if (plugin2 != null) {
                        arrayList.add(plugin2);
                    } else {
                        ALog.w(TAG, "(Plugin)pluginClass.newInstance() null");
                    }
                } catch (Throwable th2) {
                    ALog.w(TAG, "tgMeshPlugin throwable:" + th2.toString());
                }
            } catch (Exception e13) {
                ALog.w(TAG, "tgMeshPlugin Exception:" + e13.toString());
            }
            AlcsPalSdk.init(mContext, pluginMgrConfig, arrayList);
        } catch (Throwable th3) {
            ALog.w(TAG, "throwable2:" + th3.toString());
        }
    }
}
