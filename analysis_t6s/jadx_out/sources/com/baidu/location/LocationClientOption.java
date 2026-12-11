package com.baidu.location;

import android.text.TextUtils;
import androidx.appcompat.widget.d1;
import com.iflytek.sparkchain.utils.constants.ErrorCode;
import p167n.B;

/* JADX INFO: loaded from: classes.dex */
public final class LocationClientOption {
    public static final int FUZZY_MODE = 4;
    public static final int GPS_FIRST = 1;
    public static final int GPS_ONLY = 2;
    public static final int LOC_SENSITIVITY_HIGHT = 1;
    public static final int LOC_SENSITIVITY_LOW = 3;
    public static final int LOC_SENSITIVITY_MIDDLE = 2;
    public static final int MIN_AUTO_NOTIFY_INTERVAL = 10000;
    public static final int MIN_SCAN_SPAN = 1000;
    public static final int NETWORK_FIRST = 3;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected LocationMode f16120a;
    public String addrType;
    public float autoNotifyLocSensitivity;
    public int autoNotifyMaxInterval;
    public int autoNotifyMinDistance;
    public int autoNotifyMinTimeInterval;
    public String coorType;
    public boolean disableLocCache;
    public boolean enableSimulateGps;
    public FirstLocType firstLocType;
    public boolean isEnableBeidouMode;
    public boolean isIgnoreCacheException;
    public boolean isIgnoreKillProcess;
    public boolean isNeedAltitude;
    public boolean isNeedAptag;
    public boolean isNeedAptagd;
    public boolean isNeedNewVersionRgc;
    public boolean isNeedPoiRegion;
    public boolean isNeedRegular;
    public boolean isOnceLocation;
    public int locLegalStatus;
    public boolean location_change_notify;
    public boolean mIsNeedDeviceDirect;
    public boolean openGps;
    public int priority;
    public String prodName;
    public int scanSpan;
    public String serviceName;
    public int timeOut;
    public int wifiCacheTimeOut;

    /* JADX INFO: renamed from: com.baidu.location.LocationClientOption$1, reason: invalid class name */
    /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f16121a;

        static {
            int[] iArr = new int[LocationMode.values().length];
            f16121a = iArr;
            try {
                iArr[LocationMode.Hight_Accuracy.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f16121a[LocationMode.Battery_Saving.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f16121a[LocationMode.Device_Sensors.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f16121a[LocationMode.Fuzzy_Locating.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public enum BDLocationPurpose {
        SignIn,
        Sport,
        Transport
    }

    public enum FirstLocType {
        SPEED_IN_FIRST_LOC,
        ACCURACY_IN_FIRST_LOC
    }

    public enum LocationMode {
        Hight_Accuracy,
        Battery_Saving,
        Device_Sensors,
        Fuzzy_Locating
    }

    public LocationClientOption() {
        this.coorType = "gcj02";
        this.addrType = "noaddr";
        this.openGps = false;
        this.scanSpan = 0;
        this.timeOut = ErrorCode.MSP_ERROR_HTTP_BASE;
        this.prodName = "SDK6.0";
        this.priority = 1;
        this.location_change_notify = false;
        this.disableLocCache = true;
        this.enableSimulateGps = false;
        this.serviceName = "com.baidu.location.service_v2.9";
        this.isIgnoreCacheException = true;
        this.isIgnoreKillProcess = true;
        this.mIsNeedDeviceDirect = false;
        this.isNeedAptag = false;
        this.isNeedAptagd = false;
        this.isNeedPoiRegion = false;
        this.isNeedRegular = false;
        this.isNeedAltitude = false;
        this.isNeedNewVersionRgc = true;
        this.isOnceLocation = false;
        this.autoNotifyMaxInterval = 0;
        this.autoNotifyLocSensitivity = 0.5f;
        this.autoNotifyMinTimeInterval = 0;
        this.autoNotifyMinDistance = 0;
        this.wifiCacheTimeOut = Integer.MAX_VALUE;
        this.locLegalStatus = 1;
        this.isEnableBeidouMode = false;
        this.firstLocType = FirstLocType.SPEED_IN_FIRST_LOC;
    }

    public void SetIgnoreCacheException(boolean z10) {
        this.isIgnoreCacheException = z10;
    }

    public int a() {
        return this.autoNotifyMaxInterval;
    }

    public float b() {
        return this.autoNotifyLocSensitivity;
    }

    public void disableCache(boolean z10) {
        this.disableLocCache = z10;
    }

    public String getAddrType() {
        return this.addrType;
    }

    public int getAutoNotifyMinDistance() {
        return this.autoNotifyMinDistance;
    }

    public int getAutoNotifyMinTimeInterval() {
        return this.autoNotifyMinTimeInterval;
    }

    public String getCoorType() {
        return this.coorType;
    }

    public LocationMode getLocationMode() {
        return this.f16120a;
    }

    public int getPriority() {
        return this.priority;
    }

    public String getProdName() {
        return this.prodName;
    }

    public int getScanSpan() {
        return this.scanSpan;
    }

    public String getServiceName() {
        return this.serviceName;
    }

    public int getTimeOut() {
        return this.timeOut;
    }

    public boolean isDisableCache() {
        return this.disableLocCache;
    }

    public boolean isLocationNotify() {
        return this.location_change_notify;
    }

    public boolean isOnceLocation() {
        return this.isOnceLocation;
    }

    public boolean isOpenGnss() {
        return this.openGps;
    }

    @Deprecated
    public boolean isOpenGps() {
        return this.openGps;
    }

    public boolean optionEquals(LocationClientOption locationClientOption) {
        return this.coorType.equals(locationClientOption.coorType) && this.addrType.equals(locationClientOption.addrType) && this.openGps == locationClientOption.openGps && this.scanSpan == locationClientOption.scanSpan && this.timeOut == locationClientOption.timeOut && this.prodName.equals(locationClientOption.prodName) && this.location_change_notify == locationClientOption.location_change_notify && this.priority == locationClientOption.priority && this.disableLocCache == locationClientOption.disableLocCache && this.isIgnoreCacheException == locationClientOption.isIgnoreCacheException && this.isNeedNewVersionRgc == locationClientOption.isNeedNewVersionRgc && this.isIgnoreKillProcess == locationClientOption.isIgnoreKillProcess && this.isNeedAptag == locationClientOption.isNeedAptag && this.isNeedAptagd == locationClientOption.isNeedAptagd && this.isNeedPoiRegion == locationClientOption.isNeedPoiRegion && this.isNeedRegular == locationClientOption.isNeedRegular && this.mIsNeedDeviceDirect == locationClientOption.mIsNeedDeviceDirect && this.autoNotifyMaxInterval == locationClientOption.autoNotifyMaxInterval && this.autoNotifyLocSensitivity == locationClientOption.autoNotifyLocSensitivity && this.autoNotifyMinTimeInterval == locationClientOption.autoNotifyMinTimeInterval && this.autoNotifyMinDistance == locationClientOption.autoNotifyMinDistance && this.wifiCacheTimeOut == locationClientOption.wifiCacheTimeOut && this.isOnceLocation == locationClientOption.isOnceLocation && this.locLegalStatus == locationClientOption.locLegalStatus && this.isEnableBeidouMode == locationClientOption.isEnableBeidouMode && this.isNeedAltitude == locationClientOption.isNeedAltitude && this.f16120a == locationClientOption.f16120a && this.enableSimulateGps == locationClientOption.enableSimulateGps && this.firstLocType == locationClientOption.firstLocType;
    }

    @Deprecated
    public void setAddrType(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        setIsNeedAddress("all".equals(str));
    }

    public void setCoorType(String str) {
        String lowerCase = str.toLowerCase();
        if (lowerCase.equals("gcj02") || lowerCase.equals("bd09") || lowerCase.equals("bd09ll")) {
            this.coorType = lowerCase;
        }
    }

    public void setEnableSimulateGnss(boolean z10) {
        this.enableSimulateGps = z10;
    }

    @Deprecated
    public void setEnableSimulateGps(boolean z10) {
        this.enableSimulateGps = z10;
    }

    public void setFirstLocType(FirstLocType firstLocType) {
        this.firstLocType = firstLocType;
    }

    public void setIgnoreKillProcess(boolean z10) {
        this.isIgnoreKillProcess = z10;
    }

    public void setIsEnableBeidouMode(boolean z10) {
        this.isEnableBeidouMode = z10;
    }

    public void setIsNeedAddress(boolean z10) {
        this.addrType = z10 ? "all" : "noaddr";
    }

    public void setIsNeedAltitude(boolean z10) {
        this.isNeedAltitude = z10;
    }

    public void setIsNeedLocationDescribe(boolean z10) {
        this.isNeedAptag = z10;
    }

    public void setIsNeedLocationPoiList(boolean z10) {
        this.isNeedAptagd = z10;
    }

    public void setLocStatus(boolean z10) {
        int i3;
        if (z10) {
            i3 = 1;
        } else {
            i3 = !z10 ? -2 : 0;
        }
        this.locLegalStatus = i3;
    }

    public void setLocationMode(LocationMode locationMode) {
        int i3 = AnonymousClass1.f16121a[locationMode.ordinal()];
        if (i3 == 1) {
            this.openGps = true;
            this.priority = 1;
        } else if (i3 == 2) {
            this.openGps = false;
            this.priority = 3;
        } else if (i3 == 3) {
            this.priority = 2;
            this.openGps = true;
        } else {
            if (i3 != 4) {
                throw new IllegalArgumentException("Illegal this mode : " + locationMode);
            }
            this.priority = 4;
            this.openGps = false;
        }
        this.f16120a = locationMode;
    }

    public void setLocationNotify(boolean z10) {
        this.location_change_notify = z10;
    }

    public void setLocationPurpose(BDLocationPurpose bDLocationPurpose) {
        if (bDLocationPurpose != null) {
            if (bDLocationPurpose == BDLocationPurpose.SignIn) {
                setLocationMode(LocationMode.Hight_Accuracy);
                setLocationNotify(false);
                setScanSpan(0);
                setNeedNewVersionRgc(true);
                setIsNeedAddress(true);
                setIsNeedLocationPoiList(true);
                setIsNeedAltitude(true);
                setIsNeedLocationDescribe(true);
                setWifiCacheTimeOut(MIN_AUTO_NOTIFY_INTERVAL);
                return;
            }
            if (bDLocationPurpose == BDLocationPurpose.Sport) {
                setLocationMode(LocationMode.Hight_Accuracy);
                setLocationNotify(true);
                setScanSpan(3000);
                setNeedNewVersionRgc(true);
                setIsNeedAddress(true);
                setIsNeedLocationPoiList(false);
                setIsNeedAltitude(true);
                setIsNeedLocationDescribe(false);
                setWifiCacheTimeOut(1000);
                return;
            }
            if (bDLocationPurpose == BDLocationPurpose.Transport) {
                setLocationMode(LocationMode.Hight_Accuracy);
                setLocationNotify(true);
                setScanSpan(1000);
                setNeedNewVersionRgc(true);
                setIsNeedAddress(true);
                setIsNeedLocationPoiList(false);
                setIsNeedAltitude(true);
                setIsNeedLocationDescribe(false);
                setWifiCacheTimeOut(1000);
            }
        }
    }

    public void setNeedDeviceDirect(boolean z10) {
        this.mIsNeedDeviceDirect = z10;
    }

    public void setNeedNewVersionRgc(boolean z10) {
        this.isNeedNewVersionRgc = z10;
    }

    public void setOnceLocation(boolean z10) {
        this.isOnceLocation = z10;
    }

    public void setOpenAutoNotifyMode() {
        setOpenAutoNotifyMode(0, 0, 1);
    }

    public void setOpenGnss(boolean z10) {
        this.openGps = z10;
    }

    @Deprecated
    public void setOpenGps(boolean z10) {
        this.openGps = z10;
    }

    @Deprecated
    public void setPriority(int i3) {
        if (i3 == 1 || i3 == 3) {
            this.priority = i3;
        }
    }

    public void setProdName(String str) {
        if (str.length() > 64) {
            str = str.substring(0, 64);
        }
        this.prodName = str;
    }

    public void setScanSpan(int i3) {
        if (i3 >= 0) {
            this.scanSpan = i3;
        }
    }

    @Deprecated
    public void setSema(boolean z10, boolean z11, boolean z12) {
        this.isNeedAptag = z10;
        this.isNeedPoiRegion = z11;
        this.isNeedRegular = z12;
    }

    public void setServiceName(String str) {
        this.serviceName = str;
    }

    public void setTimeOut(int i3) {
        this.timeOut = i3;
    }

    public void setWifiCacheTimeOut(int i3) {
        if (i3 >= 10000) {
            this.wifiCacheTimeOut = i3;
        }
    }

    public LocationClientOption(LocationClientOption locationClientOption) {
        this.coorType = "gcj02";
        this.addrType = "noaddr";
        this.openGps = false;
        this.scanSpan = 0;
        this.timeOut = ErrorCode.MSP_ERROR_HTTP_BASE;
        this.prodName = "SDK6.0";
        this.priority = 1;
        this.location_change_notify = false;
        this.disableLocCache = true;
        this.enableSimulateGps = false;
        this.serviceName = "com.baidu.location.service_v2.9";
        this.isIgnoreCacheException = true;
        this.isIgnoreKillProcess = true;
        this.mIsNeedDeviceDirect = false;
        this.isNeedAptag = false;
        this.isNeedAptagd = false;
        this.isNeedPoiRegion = false;
        this.isNeedRegular = false;
        this.isNeedAltitude = false;
        this.isNeedNewVersionRgc = true;
        this.isOnceLocation = false;
        this.autoNotifyMaxInterval = 0;
        this.autoNotifyLocSensitivity = 0.5f;
        this.autoNotifyMinTimeInterval = 0;
        this.autoNotifyMinDistance = 0;
        this.wifiCacheTimeOut = Integer.MAX_VALUE;
        this.locLegalStatus = 1;
        this.isEnableBeidouMode = false;
        this.firstLocType = FirstLocType.SPEED_IN_FIRST_LOC;
        this.coorType = locationClientOption.coorType;
        this.addrType = locationClientOption.addrType;
        this.openGps = locationClientOption.openGps;
        this.scanSpan = locationClientOption.scanSpan;
        this.timeOut = locationClientOption.timeOut;
        this.prodName = locationClientOption.prodName;
        this.priority = locationClientOption.priority;
        this.location_change_notify = locationClientOption.location_change_notify;
        this.serviceName = locationClientOption.serviceName;
        this.disableLocCache = locationClientOption.disableLocCache;
        this.isIgnoreCacheException = locationClientOption.isIgnoreCacheException;
        this.isIgnoreKillProcess = locationClientOption.isIgnoreKillProcess;
        this.enableSimulateGps = locationClientOption.enableSimulateGps;
        this.f16120a = locationClientOption.f16120a;
        this.isNeedAptag = locationClientOption.isNeedAptag;
        this.isNeedAptagd = locationClientOption.isNeedAptagd;
        this.isNeedPoiRegion = locationClientOption.isNeedPoiRegion;
        this.isNeedRegular = locationClientOption.isNeedRegular;
        this.mIsNeedDeviceDirect = locationClientOption.mIsNeedDeviceDirect;
        this.isNeedAltitude = locationClientOption.isNeedAltitude;
        this.autoNotifyMaxInterval = locationClientOption.autoNotifyMaxInterval;
        this.autoNotifyLocSensitivity = locationClientOption.autoNotifyLocSensitivity;
        this.autoNotifyMinTimeInterval = locationClientOption.autoNotifyMinTimeInterval;
        this.autoNotifyMinDistance = locationClientOption.autoNotifyMinDistance;
        this.wifiCacheTimeOut = locationClientOption.wifiCacheTimeOut;
        this.isNeedNewVersionRgc = locationClientOption.isNeedNewVersionRgc;
        this.isOnceLocation = locationClientOption.isOnceLocation;
        this.locLegalStatus = locationClientOption.locLegalStatus;
        this.isEnableBeidouMode = locationClientOption.isEnableBeidouMode;
        this.firstLocType = locationClientOption.firstLocType;
    }

    public void setOpenAutoNotifyMode(int i3, int i10, int i11) {
        float f10;
        int i12 = i3 > 180000 ? i3 + 1000 : 180000;
        if (i12 < 10000) {
            throw new IllegalArgumentException(d1.m(i12, "Illegal this maxLocInterval : ", " , maxLocInterval must >= 10000"));
        }
        if (i11 != 1) {
            if (i11 == 2) {
                f10 = 0.3f;
            } else {
                if (i11 != 3) {
                    throw new IllegalArgumentException(B.b(i11, "Illegal this locSensitivity : "));
                }
                this.autoNotifyLocSensitivity = 0.1f;
            }
            this.autoNotifyMaxInterval = i12;
            this.autoNotifyMinTimeInterval = i3;
            this.autoNotifyMinDistance = i10;
        }
        f10 = 0.5f;
        this.autoNotifyLocSensitivity = f10;
        this.autoNotifyMaxInterval = i12;
        this.autoNotifyMinTimeInterval = i3;
        this.autoNotifyMinDistance = i10;
    }
}
