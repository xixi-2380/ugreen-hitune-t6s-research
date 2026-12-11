package com.baidu.location.indoor.mapversion;

import android.util.Log;

/* JADX INFO: loaded from: classes.dex */
public class IndoorJni {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static boolean f17030a = false;

    static {
        try {
            System.loadLibrary("indoor");
            f17030a = true;
            System.err.println("load vdr indoor lib success.");
            Log.i("indoorJNI", "indoor lib loadJniSuccess:" + f17030a);
        } catch (Throwable th) {
            Log.i("indoorJNI", "indoor lib annot load indoor lib:" + th.toString());
            System.err.println("Cannot load indoor lib");
            th.printStackTrace();
            f17030a = false;
        }
    }

    public static native void destroyHeavyVdrPf();

    public static native void destroyPaddleSpeedPredict();

    public static native void destroyVdrPf();

    public static native float gameToOritation(float f10, float f11, float f12, float f13);

    public static native String getAndroidRawToObs();

    public static native double[] getAzG();

    public static native double[] getAzGEC();

    public static native double[] getBleRes();

    public static native String getBuildingId(long j);

    public static native double[] getElG();

    public static native double[] getElGEC();

    public static native String getFloor(long j, int i3);

    public static native String getIndoorArea();

    public static native String getIndoorLocName();

    public static native String getIndoorParkUid();

    public static native String getIndoorParkingLotName();

    public static native String getIndoorParkingLotUid();

    public static native int getIndoorUserStatus(long j);

    public static native int getInout(long j, int i3);

    public static native int getMotionState();

    public static native String getOffLineLoc(String str);

    public static native String getParkArea();

    public static native String getParkLocName();

    public static native String getParkParkUid();

    public static native String getParkParkingLotName();

    public static native String getParkParkingLotUid();

    public static native int[] getPrnG();

    public static native int[] getPrnGEC();

    public static native String getStartPreInfoStr();

    public static native String getSubwayStatus(String str);

    public static native String getSubwayTrace();

    public static native String getTrafficStatus(String str, String str2);

    public static native double[] getVdrNaviRes(long j);

    public static native double[] getVdrPfRes(long j);

    public static native double getVdrSpeed();

    public static native double[] getWalkNaviPdrRes(long j);

    public static native void init(String str, String str2, String str3);

    public static native void initBle();

    public static native void initHeavyVdrPf();

    public static native int initOfflineLoc(int i3, String str, String str2);

    public static native void initPaddleSpeedPredict();

    public static native void initPf();

    public static native int initSubwayRecognition(String str, String str2);

    public static native int initTrafficRecognition(String str, String str2);

    public static native void initVdrPf();

    public static native boolean isNearBorderPoint(long j);

    public static native void loadNav(long j, double d10, double d11, double d12);

    public static native void parkManagerInit();

    public static native void parkManagerReset();

    public static native void parkManagerSetParkDataDir(String str);

    public static native float pgo();

    public static native String phs(int i3, float f10, float f11, float f12, long j);

    public static native int removeRoadnet();

    public static native void reset();

    public static native void resetPf();

    public static native void resetVdrPfIndoor();

    public static native void setAlgoRect(String str);

    public static native int setAndroidRawToObs(int i3, boolean z10, int i10, long j, long j2, double d10, long j3, float f10, double d11, double d12, int i11, int i12, double d13);

    public static native void setBarometers(float f10, long j);

    public static native void setBatteryStatus(boolean z10);

    public static native void setBleLoc(double d10, double d11, long j);

    public static native void setBleLoc4Scenario(double d10, double d11, String str, int i3, long j, int i10);

    public static native void setBleParams(int i3, float f10, float f11, float f12, float f13, int i10);

    public static native void setBleReckon(long j);

    public static native void setBleRoadData(String str);

    public static native void setEndPoint(float f10, float f11);

    public static native void setGameRotation(float f10, float f11, float f12, float f13, long j);

    public static native void setGps(double d10, double d11, float f10, float f11, float f12, double d12, int i3, long j);

    public static native void setGpsPark(double d10, double d11, float f10, float f11, float f12, double d12, int i3, long j);

    public static native void setIsVdrHighWay(int i3);

    public static native void setLastHighGpsSpeedTimestamp(long j);

    public static native void setLogFilePath(String str);

    public static native void setNavPath(String str);

    public static native void setOutsideMotionState(int i3);

    public static native void setPaddleModelPath(String str, int i3, int i10, int i11, int i12, String str2, int i13);

    public static native void setParklotDataDir(String str);

    public static native void setPdrUsingStatus(int i3);

    public static native double[] setPfBle(double d10, double d11, double d12, double d13, String str, String str2, long j, int i3, String str3);

    public static native double[] setPfCfgs(float[] fArr);

    public static native double[] setPfDr(double d10, double d11, String str, long j);

    public static native void setPfGeoMap(double[][] dArr, String str, int i3, int i10);

    public static native void setPfGeoMapAll(String str, double[][] dArr, double d10, double d11, int i3, int i10, double d12, double d13);

    public static native void setPfGeomag(double d10);

    public static native double[] setPfGps(double d10, double d11, double d12, double d13, double d14, int i3, long j);

    public static native void setPfRdnt(String str, short[][] sArr, double d10, double d11, int i3, int i10, double d12, double d13, String str2);

    public static native double[] setPfWf(double d10, double d11, double d12, long j);

    public static native void setSensorData(float f10, float f11, float f12, long j, long j2);

    public static native void setTunnelInfo(float f10, float f11, float f12, int i3, int i10, float f13, float f14, float f15, float f16, int i11, float f17, float f18, float f19, float f20, float f21, float f22, int i12, float f23, float f24, float f25);

    public static native void setVdrBleLoc(double d10, double d11, double d12, double d13, int i3, String str, int i10, long j);

    public static native void setVdrGnssLoc(double d10, double d11, double d12, long j);

    public static native void setVdrGps(double d10, double d11, double d12, double d13, double d14, double d15, double d16, double d17, float f10, int i3, double d18, long j, int i10, double d19, double d20, int i11, long j2);

    public static native void setVdrIndoorFloor(String str, long j);

    public static native void setVdrNaviCurStartPoint(double d10, double d11, double d12, long j);

    public static native void setVdrNaviFinalEndPoint(double d10, double d11, long j, String str);

    public static native void setVdrNaviMm(double d10, double d11, double d12, long j);

    public static native void setVdrNaviYaw();

    public static native void setVdrOrientation(float f10, float f11, long j);

    public static native void setVdrParams(float f10, float f11, float f12, float f13, float f14, float f15, float f16, float f17, float f18, int i3, int i10, int i11, float f19, float f20, float f21, float f22, float f23, float f24, float f25, float f26, float f27, int i12, float f28, float f29, float f30, float f31, float f32, float f33, float f34, float f35, float f36, int i13, int i14, int i15, float f37, int i16, int i17, int i18, int i19, int i20, float f38, int i21, int i22, int i23, int i24, int i25, int i26, float f39, float[] fArr, int i27, int i28, int i29, int i30);

    public static native void setVdrRoadData(String str, int i3, String str2, long j);

    public static native void setVdrRoadDataBorderPoint(double d10, double d11, String str);

    public static native void setVdrRoadLinkInfo(int i3, int i10, String str, long j);

    public static native void setVdrWfLoc(double d10, double d11, double d12, double d13, int i3, long j);

    public static native void setVdrWfLocWithMm(double d10, double d11, double d12, double d13, int i3, long j, double d14);

    public static native void setWalkNaviBindingPoint(double d10, double d11);

    public static native void setWalkNaviPdrGps(double d10, double d11, double d12, double d13, double d14, double d15, double d16, double d17, int i3, long j);

    public static native void setWalkNaviPdrRoadData(String str, long j);

    public static native void startAndStopControl(boolean z10);

    public static native void startPdr();

    public static native void startWalkNaviPdr(int i3);

    public static native int stopAndroidRawToObs();

    public static native int stopOfflineLoc();

    public static native void stopPdr();

    public static native boolean stopSubwayRecognition();

    public static native boolean stopTrafficRecognition();

    public static native void stopWalkNaviPdr();

    public static native void triggerStepCount(double d10, long j);

    public static native void updateStartControl(String str);

    public static native void updateStartLocationInfo(double d10, double d11, double d12, float f10, float f11, float f12, int i3, int i10, int i11);

    public static native void updateStartSensorInfo(double d10, double d11, double d12, int i3);

    public static native void updateWalkNaviPdrConfig(double[] dArr);

    public static native void updateWalkNaviPdrSensor(int i3, double d10, double d11, double d12, long j);

    public static native void updateYaw(int i3);

    public static native float[] vdrPgo();

    public static native void vdrPhs(int i3, float[] fArr, int i10, long j, long j2);
}
