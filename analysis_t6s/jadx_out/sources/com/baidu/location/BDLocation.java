package com.baidu.location;

import android.location.Location;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.compose.foundation.text.o;
import com.aliyun.alink.linksdk.alcs.coap.resources.LinkFormat;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.quick.qt.analytics.pro.az;
import com.quick.qt.analytics.pro.j;
import com.yalantis.ucrop.view.CropImageView;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class BDLocation implements Parcelable {
    public static final String BDLOCATION_BD09LL_TO_GCJ02 = "bd09ll2gcj";
    public static final String BDLOCATION_BD09_TO_GCJ02 = "bd092gcj";
    public static final String BDLOCATION_COOR_TYPE_BD09LL = "bd09";
    public static final String BDLOCATION_COOR_TYPE_BD09MC = "bd09mc";
    public static final String BDLOCATION_COOR_TYPE_GCJ02 = "gcj02";
    public static final String BDLOCATION_COOR_TYPE_GCJ03 = "gcj03";
    public static final String BDLOCATION_COOR_TYPE_WGS84 = "wgs84";
    public static final String BDLOCATION_GCJ02_TO_BD09 = "bd09";
    public static final String BDLOCATION_GCJ02_TO_BD09LL = "bd09ll";
    public static final String BDLOCATION_GNSS_PROVIDER_FROM_BAIDU_BEIDOU = "bd_beidou";
    public static final String BDLOCATION_GNSS_PROVIDER_FROM_SYSTEM = "system";
    public static final String BDLOCATION_WGS84_TO_GCJ02 = "gps2gcj";
    public static final Parcelable.Creator<BDLocation> CREATOR = new a();
    public static final int GNSS_ACCURACY_BAD = 3;
    public static final int GNSS_ACCURACY_GOOD = 1;
    public static final int GNSS_ACCURACY_MID = 2;
    public static final int GNSS_ACCURACY_UNKNOWN = 0;
    public static final int GPS_ACCURACY_BAD = 3;
    public static final int GPS_ACCURACY_GOOD = 1;
    public static final int GPS_ACCURACY_MID = 2;
    public static final int GPS_ACCURACY_UNKNOWN = 0;
    public static final int GPS_RECTIFY_INDOOR = 1;
    public static final int GPS_RECTIFY_NONE = 0;
    public static final int GPS_RECTIFY_OUTDOOR = 2;
    public static final int INDOOR_LOCATION_NEARBY_SURPPORT_TRUE = 2;
    public static final int INDOOR_LOCATION_SOURCE_BLUETOOTH = 4;
    public static final int INDOOR_LOCATION_SOURCE_MAGNETIC = 2;
    public static final int INDOOR_LOCATION_SOURCE_SMALLCELLSTATION = 8;
    public static final int INDOOR_LOCATION_SOURCE_UNKNOWN = 0;
    public static final int INDOOR_LOCATION_SOURCE_WIFI = 1;
    public static final int INDOOR_LOCATION_SURPPORT_FALSE = 0;
    public static final int INDOOR_LOCATION_SURPPORT_TRUE = 1;
    public static final int INDOOR_NETWORK_STATE_HIGH = 2;
    public static final int INDOOR_NETWORK_STATE_LOW = 0;
    public static final int INDOOR_NETWORK_STATE_MIDDLE = 1;
    public static final int LOCATION_WHERE_IN_CN = 1;
    public static final int LOCATION_WHERE_OUT_CN = 0;
    public static final int LOCATION_WHERE_UNKNOW = 2;
    public static final int MOCK_GNSS_PROBABILITY_HIGH = 3;
    public static final int MOCK_GNSS_PROBABILITY_LOW = 1;
    public static final int MOCK_GNSS_PROBABILITY_MIDDLE = 2;
    public static final int MOCK_GNSS_PROBABILITY_UNKNOW = -1;
    public static final int MOCK_GNSS_PROBABILITY_ZERO = 0;
    public static final int MOCK_GPS_PROBABILITY_HIGH = 3;
    public static final int MOCK_GPS_PROBABILITY_LOW = 1;
    public static final int MOCK_GPS_PROBABILITY_MIDDLE = 2;
    public static final int MOCK_GPS_PROBABILITY_UNKNOW = -1;
    public static final int MOCK_GPS_PROBABILITY_ZERO = 0;
    public static final int OPERATORS_TYPE_MOBILE = 1;
    public static final int OPERATORS_TYPE_TELECOMU = 3;
    public static final int OPERATORS_TYPE_UNICOM = 2;
    public static final int OPERATORS_TYPE_UNKONW = 0;
    public static final int TYPE_BMS_HD_LOCATION = 602;
    public static final int TYPE_CLOSE_LOCATION_SERVICE_SWITCH_FAIL = 69;
    public static final int TYPE_HD_LOCATION = 601;
    public static final int TYPE_NO_PERMISSION_AND_CLOSE_SWITCH_FAIL = 71;
    public static final int TYPE_NO_PERMISSION_LOCATION_FAIL = 70;
    public static final int TypeCacheLocation = 65;
    public static final int TypeCoarseLocation = 160;
    public static final int TypeCriteriaException = 62;
    public static final int TypeGnssLocation = 61;
    public static final int TypeGpsLocation = 61;
    public static final int TypeNetWorkException = 63;
    public static final int TypeNetWorkLocation = 161;
    public static final int TypeNone = 0;
    public static final int TypeOffLineLocation = 66;
    public static final int TypeOffLineLocationFail = 67;
    public static final int TypeOffLineLocationNetworkFail = 68;
    public static final int TypeServerCheckKeyError = 505;
    public static final int TypeServerDecryptError = 162;
    public static final int TypeServerError = 167;
    public static final int USER_INDDOR_TRUE = 1;
    public static final int USER_INDOOR_FALSE = 0;
    public static final int USER_INDOOR_UNKNOW = -1;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    private String f16026A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    private String f16027B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    private double f16028C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    private boolean f16029D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    private int f16030E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    private int f16031F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    private String f16032G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    private int f16033H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    private String f16034I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    private int f16035J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    private int f16036K;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    private int f16037L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    private int f16038M;

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    private String f16039N;

    /* JADX INFO: renamed from: O, reason: collision with root package name */
    private String f16040O;

    /* JADX INFO: renamed from: P, reason: collision with root package name */
    private String f16041P;

    /* JADX INFO: renamed from: Q, reason: collision with root package name */
    private int f16042Q;

    /* JADX INFO: renamed from: R, reason: collision with root package name */
    private List<Poi> f16043R;

    /* JADX INFO: renamed from: S, reason: collision with root package name */
    private String f16044S;

    /* JADX INFO: renamed from: T, reason: collision with root package name */
    private String f16045T;

    /* JADX INFO: renamed from: U, reason: collision with root package name */
    private String f16046U;
    private Bundle V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    private int f16047W;

    /* JADX INFO: renamed from: X, reason: collision with root package name */
    private int f16048X;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    private long f16049Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    private String f16050Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f16051a;
    private String aa;

    /* JADX INFO: renamed from: ab, reason: collision with root package name */
    private double f16052ab;
    private double ac;

    /* JADX INFO: renamed from: ad, reason: collision with root package name */
    private boolean f16053ad;

    /* JADX INFO: renamed from: ae, reason: collision with root package name */
    private PoiRegion f16054ae;
    private float af;
    private double ag;
    private int ah;
    private int ai;
    private BDLocation aj;
    private Bundle ak;
    private String al;
    private long am;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f16055b;
    private double c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private double f16056d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f16057e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private double f16058f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f16059g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private float f16060h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f16061i;
    private float j;
    private String k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private float f16062l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f16063m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private float f16064n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f16065o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f16066p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private float f16067q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private String f16068r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f16069s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private String f16070t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private String f16071u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private String f16072v;
    private String w;
    private boolean x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private Address f16073y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private String f16074z;

    public BDLocation() {
        this.f16051a = 0;
        this.f16055b = null;
        this.c = Double.MIN_VALUE;
        this.f16056d = Double.MIN_VALUE;
        this.f16057e = false;
        this.f16058f = Double.MIN_VALUE;
        this.f16059g = false;
        this.f16060h = CropImageView.DEFAULT_ASPECT_RATIO;
        this.f16061i = false;
        this.j = CropImageView.DEFAULT_ASPECT_RATIO;
        this.f16062l = CropImageView.DEFAULT_ASPECT_RATIO;
        this.f16063m = -1;
        this.f16064n = CropImageView.DEFAULT_ASPECT_RATIO;
        this.f16065o = false;
        this.f16066p = -1;
        this.f16067q = -1.0f;
        this.f16068r = null;
        this.f16069s = false;
        this.f16070t = null;
        this.f16071u = null;
        this.f16072v = null;
        this.w = null;
        this.x = false;
        this.f16073y = new Address.Builder().build();
        this.f16074z = null;
        this.f16026A = null;
        this.f16027B = null;
        this.f16029D = false;
        this.f16030E = 0;
        this.f16031F = 1;
        this.f16032G = null;
        this.f16034I = "";
        this.f16035J = -1;
        this.f16036K = 0;
        this.f16037L = 2;
        this.f16038M = 0;
        this.f16039N = null;
        this.f16040O = null;
        this.f16041P = null;
        this.f16042Q = -1;
        this.f16043R = null;
        this.f16044S = null;
        this.f16045T = null;
        this.f16046U = null;
        this.V = new Bundle();
        this.f16047W = 0;
        this.f16048X = 0;
        this.f16049Y = 0L;
        this.f16050Z = null;
        this.aa = null;
        this.f16052ab = Double.MIN_VALUE;
        this.ac = Double.MIN_VALUE;
        this.f16053ad = false;
        this.f16054ae = null;
        this.af = -1.0f;
        this.ag = -1.0d;
        this.ah = 0;
        this.ai = -1;
        this.ak = null;
        this.al = null;
        this.am = -1L;
    }

    private void a(Boolean bool) {
        this.x = bool.booleanValue();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public double getAcc() {
        return this.f16028C;
    }

    public String getAdCode() {
        return this.f16073y.adcode;
    }

    public String getAddrStr() {
        return this.f16073y.address;
    }

    public Address getAddress() {
        return this.f16073y;
    }

    public double getAltitude() {
        return this.f16058f;
    }

    public String getBuildingID() {
        return this.f16026A;
    }

    public String getBuildingName() {
        return this.f16027B;
    }

    public String getCity() {
        return this.f16073y.city;
    }

    public String getCityCode() {
        return this.f16073y.cityCode;
    }

    public String getCoorType() {
        return this.f16068r;
    }

    public String getCountry() {
        return this.f16073y.country;
    }

    public String getCountryCode() {
        return this.f16073y.countryCode;
    }

    public long getDelayTime() {
        return this.f16049Y;
    }

    @Deprecated
    public float getDerect() {
        return this.f16067q;
    }

    public float getDirection() {
        return this.f16067q;
    }

    public double getDisToRealLocation() {
        return this.ag;
    }

    public String getDistrict() {
        return this.f16073y.district;
    }

    public Bundle getExtraInfo() {
        return this.ak;
    }

    public Location getExtraLocation(String str) {
        Bundle bundle = this.V;
        if (bundle == null) {
            return null;
        }
        Parcelable parcelable = bundle.getParcelable(str);
        if (parcelable instanceof Location) {
            return (Location) parcelable;
        }
        return null;
    }

    public String getFloor() {
        return this.f16074z;
    }

    public double[] getFusionLocInfo(String str) {
        return this.V.getDoubleArray(str);
    }

    public int getGnssAccuracyStatus() {
        return this.f16047W;
    }

    public float getGnssBiasProb() {
        return this.af;
    }

    public int getGnssCheckStatus() {
        return this.f16048X;
    }

    public String getGnssProvider() {
        return this.al;
    }

    @Deprecated
    public int getGpsAccuracyStatus() {
        return this.f16047W;
    }

    @Deprecated
    public float getGpsBiasProb() {
        return this.af;
    }

    @Deprecated
    public int getGpsCheckStatus() {
        return this.f16048X;
    }

    public int getInOutStatus() {
        return this.f16042Q;
    }

    public int getIndoorLocationSource() {
        return this.f16038M;
    }

    public int getIndoorLocationSurpport() {
        return this.f16036K;
    }

    public String getIndoorLocationSurpportBuidlingID() {
        return this.f16040O;
    }

    public String getIndoorLocationSurpportBuidlingName() {
        return this.f16039N;
    }

    public int getIndoorNetworkState() {
        return this.f16037L;
    }

    public String getIndoorSurpportPolygon() {
        return this.f16041P;
    }

    public double getLatitude() {
        return this.c;
    }

    public int getLocType() {
        return this.f16051a;
    }

    public String getLocTypeDescription() {
        return this.f16044S;
    }

    public String getLocationDescribe() {
        return this.f16071u;
    }

    public String getLocationID() {
        return this.f16045T;
    }

    public int getLocationWhere() {
        return this.f16031F;
    }

    public double getLongitude() {
        return this.f16056d;
    }

    public int getMockGnssProbability() {
        return this.ai;
    }

    public int getMockGnssStrategy() {
        return this.ah;
    }

    @Deprecated
    public int getMockGpsProbability() {
        return this.ai;
    }

    @Deprecated
    public int getMockGpsStrategy() {
        return this.ah;
    }

    public String getNetworkLocationType() {
        return this.f16032G;
    }

    public double getNrlLat() {
        return this.f16052ab;
    }

    public double getNrlLon() {
        return this.ac;
    }

    public String getNrlResult() {
        return this.f16050Z;
    }

    public int getOperators() {
        return this.f16033H;
    }

    public List<Poi> getPoiList() {
        return this.f16043R;
    }

    public PoiRegion getPoiRegion() {
        return this.f16054ae;
    }

    public String getProvince() {
        return this.f16073y.province;
    }

    public float getRadius() {
        return this.j;
    }

    public BDLocation getReallLocation() {
        if (getMockGpsStrategy() > 0) {
            return this.aj;
        }
        return null;
    }

    public String getRetFields(String str) {
        return this.V.getString(str);
    }

    public String getRoadLocString() {
        return this.f16046U;
    }

    public int getSatelliteNumber() {
        this.f16065o = true;
        return this.f16066p;
    }

    @Deprecated
    public String getSemaAptag() {
        return this.f16071u;
    }

    public float getSpeed() {
        return this.f16060h;
    }

    public String getStreet() {
        return this.f16073y.street;
    }

    public String getStreetNumber() {
        return this.f16073y.streetNumber;
    }

    public String getTime() {
        return this.f16055b;
    }

    public long getTimeStamp() {
        return this.am;
    }

    public String getTown() {
        return this.f16073y.town;
    }

    public String getTraffic() {
        return this.k;
    }

    public float getTrafficConfidence() {
        return this.f16062l;
    }

    public float getTrafficSkipProb() {
        return this.f16064n;
    }

    public int getUserIndoorState() {
        return this.f16035J;
    }

    public String getVdrJsonString() {
        Bundle bundle = this.V;
        if (bundle == null || !bundle.containsKey("vdr")) {
            return null;
        }
        return this.V.getString("vdr");
    }

    public String getViaductResult() {
        return this.aa;
    }

    public boolean hasAddr() {
        return this.f16069s;
    }

    public boolean hasAltitude() {
        return this.f16057e;
    }

    public boolean hasRadius() {
        return this.f16061i;
    }

    public boolean hasSateNumber() {
        return this.f16065o;
    }

    public boolean hasSpeed() {
        return this.f16059g;
    }

    public boolean isCellChangeFlag() {
        return this.x;
    }

    public boolean isInIndoorPark() {
        return this.f16053ad;
    }

    public boolean isIndoorLocMode() {
        return this.f16029D;
    }

    public boolean isNrlAvailable() {
        return (this.ac == Double.MIN_VALUE || this.f16052ab == Double.MIN_VALUE) ? false : true;
    }

    public int isParkAvailable() {
        return this.f16030E;
    }

    public int isTrafficStation() {
        return this.f16063m;
    }

    public void setAcc(double d10) {
        this.f16028C = d10;
    }

    public void setAddr(Address address) {
        if (address != null) {
            this.f16073y = address;
            this.f16069s = true;
        }
    }

    public void setAddrStr(String str) {
        this.f16070t = str;
        this.f16069s = str != null;
    }

    public void setAltitude(double d10) {
        if (d10 < 9999.0d) {
            this.f16058f = d10;
            this.f16057e = true;
        }
    }

    public void setBuildingID(String str) {
        this.f16026A = str;
    }

    public void setBuildingName(String str) {
        this.f16027B = str;
    }

    public void setCoorType(String str) {
        this.f16068r = str;
    }

    public void setDelayTime(long j) {
        this.f16049Y = j;
    }

    public void setDirection(float f10) {
        this.f16067q = f10;
    }

    public void setDisToRealLocation(double d10) {
        this.ag = d10;
    }

    public void setExtraLocation(String str, Location location) {
        if (this.V == null) {
            this.V = new Bundle();
        }
        this.V.putParcelable(str, location);
    }

    public void setExtrainfo(Bundle bundle) {
        this.ak = bundle == null ? null : new Bundle(bundle);
    }

    public void setFloor(String str) {
        this.f16074z = str;
    }

    public void setFusionLocInfo(String str, double[] dArr) {
        if (this.V == null) {
            this.V = new Bundle();
        }
        this.V.putDoubleArray(str, dArr);
    }

    public void setGnssAccuracyStatus(int i3) {
        this.f16047W = i3;
    }

    public void setGnssBiasProb(float f10) {
        this.af = f10;
    }

    public void setGnssCheckStatus(int i3) {
        this.f16048X = i3;
    }

    public void setGnssProvider(String str) {
        this.al = str;
    }

    @Deprecated
    public void setGpsAccuracyStatus(int i3) {
        this.f16047W = i3;
    }

    @Deprecated
    public void setGpsBiasProb(float f10) {
        this.af = f10;
    }

    @Deprecated
    public void setGpsCheckStatus(int i3) {
        this.f16048X = i3;
    }

    public void setInOutStatus(int i3) {
        this.f16042Q = i3;
    }

    public void setIndoorLocMode(boolean z10) {
        this.f16029D = z10;
    }

    public void setIndoorLocationSource(int i3) {
        this.f16038M = i3;
    }

    public void setIndoorLocationSurpport(int i3) {
        this.f16036K = i3;
    }

    public void setIndoorNetworkState(int i3) {
        this.f16037L = i3;
    }

    public void setIndoorSurpportPolygon(String str) {
        this.f16041P = str;
    }

    public void setIsInIndoorPark(boolean z10) {
        this.f16053ad = z10;
    }

    public void setIsTrafficStation(int i3) {
        this.f16063m = i3;
    }

    public void setLatitude(double d10) {
        this.c = d10;
    }

    public void setLocType(int i3) {
        this.f16051a = i3;
        if (i3 == 66) {
            setLocTypeDescription("Offline location successful!");
            return;
        }
        if (i3 != 67) {
            if (i3 == 167) {
                setLocTypeDescription("NetWork location failed because baidu location service can not caculate the location!");
                return;
            }
            if (i3 == 505) {
                setLocTypeDescription("NetWork location failed because baidu location service check the key is unlegal, please check the key in AndroidManifest.xml !");
                return;
            }
            switch (i3) {
                case 61:
                    setLocTypeDescription("GPS location successful!");
                    setUserIndoorState(0);
                    setGnssProvider(BDLOCATION_GNSS_PROVIDER_FROM_SYSTEM);
                    break;
                case 62:
                    setLocTypeDescription("Location failed beacuse we can not get any loc information!");
                    break;
                case 63:
                    break;
                default:
                    switch (i3) {
                        case 69:
                            setLocTypeDescription("Location failed because the location service switch is not on");
                            break;
                        case 70:
                            setLocTypeDescription("Location failed because the location permission is not enabled");
                            break;
                        case 71:
                            setLocTypeDescription("Location failed because the location service switch is not on and the location permission is not enabled");
                            break;
                        default:
                            switch (i3) {
                                case 160:
                                    setLocTypeDescription("Coarse location successful");
                                    break;
                                case 161:
                                    setLocTypeDescription("NetWork location successful!");
                                    break;
                                case 162:
                                    setLocTypeDescription("NetWork location failed because baidu location service can not decrypt the request query, please check the so file !");
                                    break;
                                default:
                                    setLocTypeDescription("UnKnown!");
                                    break;
                            }
                            break;
                    }
                    break;
            }
            return;
        }
        setLocTypeDescription("Offline location failed, please check the net (wifi/cell)!");
    }

    public void setLocTypeDescription(String str) {
        this.f16044S = str;
    }

    public void setLocationDescribe(String str) {
        this.f16071u = str;
    }

    public void setLocationID(String str) {
        this.f16045T = str;
    }

    public void setLocationWhere(int i3) {
        this.f16031F = i3;
    }

    public void setLongitude(double d10) {
        this.f16056d = d10;
    }

    public void setMockGnssProbability(int i3) {
        this.ai = i3;
    }

    public void setMockGnssStrategy(int i3) {
        this.ah = i3;
    }

    @Deprecated
    public void setMockGpsProbability(int i3) {
        this.ai = i3;
    }

    @Deprecated
    public void setMockGpsStrategy(int i3) {
        this.ah = i3;
    }

    public void setNetworkLocationType(String str) {
        this.f16032G = str;
    }

    public void setNrlData(String str) {
        this.f16050Z = str;
    }

    public void setOperators(int i3) {
        this.f16033H = i3;
    }

    public void setParkAvailable(int i3) {
        this.f16030E = i3;
    }

    public void setPoiList(List<Poi> list) {
        this.f16043R = list;
    }

    public void setPoiRegion(PoiRegion poiRegion) {
        this.f16054ae = poiRegion;
    }

    public void setRadius(float f10) {
        this.j = f10;
        this.f16061i = true;
    }

    public void setReallLocation(BDLocation bDLocation) {
        if (getMockGpsStrategy() > 0) {
            this.aj = bDLocation;
        }
    }

    public void setRetFields(String str, String str2) {
        if (this.V == null) {
            this.V = new Bundle();
        }
        this.V.putString(str, str2);
    }

    public void setRoadLocString(float f10, float f11, String str, String str2) {
        String str3 = ((double) f10) > 0.001d ? String.format("%.2f", Float.valueOf(f10)) : "";
        String str4 = ((double) f11) > 0.001d ? String.format("%.2f", Float.valueOf(f11)) : "";
        String str5 = this.f16050Z;
        if (str5 != null) {
            Locale locale = Locale.US;
            String str6 = str5 + "|" + str3 + "," + str4;
            this.f16046U = str6;
            String str7 = this.aa;
            if (str7 != null) {
                this.f16046U = o.o(str6, "|", str7);
            }
        }
        if (str != null) {
            Locale locale2 = Locale.US;
            this.f16046U = o.o(this.f16046U, "|", str);
        }
        if (str2 != null) {
            Locale locale3 = Locale.US;
            this.f16046U = o.o(this.f16046U, "|", str2);
        }
    }

    public void setSatelliteNumber(int i3) {
        this.f16066p = i3;
    }

    public void setSpeed(float f10) {
        this.f16060h = f10;
        this.f16059g = true;
    }

    public void setTime(String str) {
        this.f16055b = str;
        setLocationID(com.baidu.location.e.o.a(str));
    }

    public void setTimeStamp(long j) {
        this.am = j;
    }

    public void setTraffic(String str) {
        this.k = str;
    }

    public void setTrafficConfidence(float f10) {
        this.f16062l = f10;
    }

    public void setTrafficSkipProb(float f10) {
        this.f16064n = f10;
    }

    public void setUserIndoorState(int i3) {
        this.f16035J = i3;
    }

    public void setVdrJsonValue(String str) {
        if (this.V == null) {
            this.V = new Bundle();
        }
        this.V.putString("vdr", str);
    }

    public void setViaductData(String str) {
        this.aa = str;
    }

    public String toString() {
        return "&loctype=" + getLocType() + "&lat=" + getLatitude() + "&lon=" + getLongitude() + "&radius=" + getRadius() + "&biasprob=" + getGpsBiasProb() + "&extrainfo=" + getExtraInfo();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        parcel.writeInt(this.f16051a);
        parcel.writeString(this.f16055b);
        parcel.writeLong(this.am);
        parcel.writeDouble(this.c);
        parcel.writeDouble(this.f16056d);
        parcel.writeDouble(this.f16058f);
        parcel.writeFloat(this.f16060h);
        parcel.writeFloat(this.j);
        parcel.writeString(this.k);
        parcel.writeFloat(this.f16062l);
        parcel.writeInt(this.f16063m);
        parcel.writeFloat(this.f16064n);
        parcel.writeInt(this.f16066p);
        parcel.writeFloat(this.f16067q);
        parcel.writeString(this.f16074z);
        parcel.writeInt(this.f16030E);
        parcel.writeString(this.f16026A);
        parcel.writeString(this.f16027B);
        parcel.writeDouble(this.f16028C);
        parcel.writeString(this.f16032G);
        parcel.writeString(this.f16073y.province);
        parcel.writeString(this.f16073y.city);
        parcel.writeString(this.f16073y.district);
        parcel.writeString(this.f16073y.street);
        parcel.writeString(this.f16073y.streetNumber);
        parcel.writeString(this.f16073y.cityCode);
        parcel.writeString(this.f16073y.address);
        parcel.writeString(this.f16073y.country);
        parcel.writeString(this.f16073y.countryCode);
        parcel.writeString(this.f16073y.adcode);
        parcel.writeString(this.f16073y.town);
        parcel.writeInt(this.f16033H);
        parcel.writeString(this.f16034I);
        parcel.writeString(this.f16071u);
        parcel.writeString(this.f16072v);
        parcel.writeString(this.w);
        parcel.writeInt(this.f16031F);
        parcel.writeString(this.f16044S);
        parcel.writeInt(this.f16035J);
        parcel.writeInt(this.f16036K);
        parcel.writeInt(this.f16037L);
        parcel.writeInt(this.f16038M);
        parcel.writeString(this.f16039N);
        parcel.writeString(this.f16040O);
        parcel.writeString(this.f16041P);
        parcel.writeInt(this.f16042Q);
        parcel.writeInt(this.f16047W);
        parcel.writeString(this.f16045T);
        parcel.writeInt(this.f16048X);
        parcel.writeString(this.f16046U);
        parcel.writeString(this.f16050Z);
        parcel.writeString(this.aa);
        parcel.writeLong(this.f16049Y);
        parcel.writeDouble(this.f16052ab);
        parcel.writeDouble(this.ac);
        parcel.writeFloat(this.af);
        parcel.writeDouble(this.ag);
        parcel.writeInt(this.ah);
        parcel.writeInt(this.ai);
        parcel.writeString(this.f16068r);
        parcel.writeString(this.al);
        parcel.writeParcelable(this.aj, i3);
        parcel.writeBooleanArray(new boolean[]{this.f16057e, this.f16059g, this.f16061i, this.f16065o, this.f16069s, this.x, this.f16029D, this.f16053ad});
        parcel.writeList(this.f16043R);
        parcel.writeBundle(this.V);
        parcel.writeBundle(this.ak);
        parcel.writeParcelable(this.f16054ae, i3);
    }

    private BDLocation(Parcel parcel) {
        this.f16051a = 0;
        this.f16055b = null;
        this.c = Double.MIN_VALUE;
        this.f16056d = Double.MIN_VALUE;
        this.f16057e = false;
        this.f16058f = Double.MIN_VALUE;
        this.f16059g = false;
        this.f16060h = CropImageView.DEFAULT_ASPECT_RATIO;
        this.f16061i = false;
        this.j = CropImageView.DEFAULT_ASPECT_RATIO;
        this.f16062l = CropImageView.DEFAULT_ASPECT_RATIO;
        this.f16063m = -1;
        this.f16064n = CropImageView.DEFAULT_ASPECT_RATIO;
        this.f16065o = false;
        this.f16066p = -1;
        this.f16067q = -1.0f;
        this.f16068r = null;
        this.f16069s = false;
        this.f16070t = null;
        this.f16071u = null;
        this.f16072v = null;
        this.w = null;
        this.x = false;
        this.f16073y = new Address.Builder().build();
        this.f16074z = null;
        this.f16026A = null;
        this.f16027B = null;
        this.f16029D = false;
        this.f16030E = 0;
        this.f16031F = 1;
        this.f16032G = null;
        this.f16034I = "";
        this.f16035J = -1;
        this.f16036K = 0;
        this.f16037L = 2;
        this.f16038M = 0;
        this.f16039N = null;
        this.f16040O = null;
        this.f16041P = null;
        this.f16042Q = -1;
        this.f16043R = null;
        this.f16044S = null;
        this.f16045T = null;
        this.f16046U = null;
        this.V = new Bundle();
        this.f16047W = 0;
        this.f16048X = 0;
        this.f16049Y = 0L;
        this.f16050Z = null;
        this.aa = null;
        this.f16052ab = Double.MIN_VALUE;
        this.ac = Double.MIN_VALUE;
        this.f16053ad = false;
        this.f16054ae = null;
        this.af = -1.0f;
        this.ag = -1.0d;
        this.ah = 0;
        this.ai = -1;
        this.ak = null;
        this.al = null;
        this.am = -1L;
        this.f16051a = parcel.readInt();
        this.f16055b = parcel.readString();
        this.am = parcel.readLong();
        this.c = parcel.readDouble();
        this.f16056d = parcel.readDouble();
        this.f16058f = parcel.readDouble();
        this.f16060h = parcel.readFloat();
        this.j = parcel.readFloat();
        this.k = parcel.readString();
        this.f16062l = parcel.readFloat();
        this.f16063m = parcel.readInt();
        this.f16064n = parcel.readFloat();
        this.f16066p = parcel.readInt();
        this.f16067q = parcel.readFloat();
        this.f16074z = parcel.readString();
        this.f16030E = parcel.readInt();
        this.f16026A = parcel.readString();
        this.f16027B = parcel.readString();
        this.f16028C = parcel.readDouble();
        this.f16032G = parcel.readString();
        String string = parcel.readString();
        String string2 = parcel.readString();
        String string3 = parcel.readString();
        String string4 = parcel.readString();
        String string5 = parcel.readString();
        String string6 = parcel.readString();
        parcel.readString();
        String string7 = parcel.readString();
        String string8 = parcel.readString();
        String string9 = parcel.readString();
        this.f16073y = new Address.Builder().country(string7).countryCode(string8).province(string).city(string2).cityCode(string6).district(string3).street(string4).streetNumber(string5).adcode(string9).town(parcel.readString()).build();
        boolean[] zArr = new boolean[8];
        this.f16033H = parcel.readInt();
        this.f16034I = parcel.readString();
        this.f16071u = parcel.readString();
        this.f16072v = parcel.readString();
        this.w = parcel.readString();
        this.f16031F = parcel.readInt();
        this.f16044S = parcel.readString();
        this.f16035J = parcel.readInt();
        this.f16036K = parcel.readInt();
        this.f16037L = parcel.readInt();
        this.f16038M = parcel.readInt();
        this.f16039N = parcel.readString();
        this.f16040O = parcel.readString();
        this.f16041P = parcel.readString();
        this.f16042Q = parcel.readInt();
        this.f16047W = parcel.readInt();
        this.f16045T = parcel.readString();
        this.f16048X = parcel.readInt();
        this.f16046U = parcel.readString();
        this.f16050Z = parcel.readString();
        this.aa = parcel.readString();
        this.f16049Y = parcel.readLong();
        this.f16052ab = parcel.readDouble();
        this.ac = parcel.readDouble();
        this.af = parcel.readFloat();
        this.ag = parcel.readDouble();
        this.ah = parcel.readInt();
        this.ai = parcel.readInt();
        this.f16068r = parcel.readString();
        this.al = parcel.readString();
        try {
            this.aj = (BDLocation) parcel.readParcelable(BDLocation.class.getClassLoader());
        } catch (Exception e10) {
            this.aj = null;
            e10.printStackTrace();
        }
        try {
            parcel.readBooleanArray(zArr);
            this.f16057e = zArr[0];
            this.f16059g = zArr[1];
            this.f16061i = zArr[2];
            this.f16065o = zArr[3];
            this.f16069s = zArr[4];
            this.x = zArr[5];
            this.f16029D = zArr[6];
            this.f16053ad = zArr[7];
        } catch (Exception unused) {
        }
        ArrayList arrayList = new ArrayList();
        try {
            parcel.readList(arrayList, Poi.class.getClassLoader());
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        if (arrayList.size() == 0) {
            this.f16043R = null;
        } else {
            this.f16043R = arrayList;
        }
        try {
            this.V = parcel.readBundle();
        } catch (Exception e12) {
            e12.printStackTrace();
            this.V = new Bundle();
        }
        try {
            this.ak = parcel.readBundle();
        } catch (Exception e13) {
            e13.printStackTrace();
            this.ak = new Bundle();
        }
        try {
            this.f16054ae = (PoiRegion) parcel.readParcelable(PoiRegion.class.getClassLoader());
        } catch (Exception e14) {
            this.f16054ae = null;
            e14.printStackTrace();
        }
    }

    public /* synthetic */ BDLocation(Parcel parcel, a aVar) {
        this(parcel);
    }

    public BDLocation(BDLocation bDLocation) {
        this.f16051a = 0;
        ArrayList arrayList = null;
        this.f16055b = null;
        this.c = Double.MIN_VALUE;
        this.f16056d = Double.MIN_VALUE;
        this.f16057e = false;
        this.f16058f = Double.MIN_VALUE;
        this.f16059g = false;
        this.f16060h = CropImageView.DEFAULT_ASPECT_RATIO;
        this.f16061i = false;
        this.j = CropImageView.DEFAULT_ASPECT_RATIO;
        this.f16062l = CropImageView.DEFAULT_ASPECT_RATIO;
        this.f16063m = -1;
        this.f16064n = CropImageView.DEFAULT_ASPECT_RATIO;
        this.f16065o = false;
        this.f16066p = -1;
        this.f16067q = -1.0f;
        this.f16068r = null;
        this.f16069s = false;
        this.f16070t = null;
        this.f16071u = null;
        this.f16072v = null;
        this.w = null;
        this.x = false;
        this.f16073y = new Address.Builder().build();
        this.f16074z = null;
        this.f16026A = null;
        this.f16027B = null;
        this.f16029D = false;
        this.f16030E = 0;
        this.f16031F = 1;
        this.f16032G = null;
        this.f16034I = "";
        this.f16035J = -1;
        this.f16036K = 0;
        this.f16037L = 2;
        this.f16038M = 0;
        this.f16039N = null;
        this.f16040O = null;
        this.f16041P = null;
        this.f16042Q = -1;
        this.f16043R = null;
        this.f16044S = null;
        this.f16045T = null;
        this.f16046U = null;
        this.V = new Bundle();
        this.f16047W = 0;
        this.f16048X = 0;
        this.f16049Y = 0L;
        this.f16050Z = null;
        this.aa = null;
        this.f16052ab = Double.MIN_VALUE;
        this.ac = Double.MIN_VALUE;
        this.f16053ad = false;
        this.f16054ae = null;
        this.af = -1.0f;
        this.ag = -1.0d;
        this.ah = 0;
        this.ai = -1;
        this.ak = null;
        this.al = null;
        this.am = -1L;
        this.f16051a = bDLocation.f16051a;
        this.f16055b = bDLocation.f16055b;
        this.am = bDLocation.am;
        this.c = bDLocation.c;
        this.f16056d = bDLocation.f16056d;
        this.f16057e = bDLocation.f16057e;
        this.f16058f = bDLocation.f16058f;
        this.f16059g = bDLocation.f16059g;
        this.f16060h = bDLocation.f16060h;
        this.f16061i = bDLocation.f16061i;
        this.j = bDLocation.j;
        this.k = bDLocation.k;
        this.f16062l = bDLocation.f16062l;
        this.f16063m = bDLocation.f16063m;
        this.f16064n = bDLocation.f16064n;
        this.f16065o = bDLocation.f16065o;
        this.f16066p = bDLocation.f16066p;
        this.f16067q = bDLocation.f16067q;
        this.f16068r = bDLocation.f16068r;
        this.f16069s = bDLocation.f16069s;
        this.f16070t = bDLocation.f16070t;
        this.x = bDLocation.x;
        this.f16073y = new Address.Builder().country(bDLocation.f16073y.country).countryCode(bDLocation.f16073y.countryCode).province(bDLocation.f16073y.province).city(bDLocation.f16073y.city).cityCode(bDLocation.f16073y.cityCode).district(bDLocation.f16073y.district).street(bDLocation.f16073y.street).streetNumber(bDLocation.f16073y.streetNumber).adcode(bDLocation.f16073y.adcode).town(bDLocation.f16073y.town).build();
        this.f16074z = bDLocation.f16074z;
        this.f16026A = bDLocation.f16026A;
        this.f16027B = bDLocation.f16027B;
        this.f16028C = bDLocation.f16028C;
        this.f16031F = bDLocation.f16031F;
        this.f16030E = bDLocation.f16030E;
        this.f16029D = bDLocation.f16029D;
        this.f16032G = bDLocation.f16032G;
        this.f16033H = bDLocation.f16033H;
        this.f16034I = bDLocation.f16034I;
        this.f16071u = bDLocation.f16071u;
        this.f16072v = bDLocation.f16072v;
        this.w = bDLocation.w;
        this.f16035J = bDLocation.f16035J;
        this.f16036K = bDLocation.f16036K;
        this.f16037L = bDLocation.f16036K;
        this.f16038M = bDLocation.f16038M;
        this.f16039N = bDLocation.f16039N;
        this.f16040O = bDLocation.f16040O;
        this.f16041P = bDLocation.f16041P;
        this.f16042Q = bDLocation.f16042Q;
        this.f16047W = bDLocation.f16047W;
        this.f16046U = bDLocation.f16046U;
        this.f16050Z = bDLocation.f16050Z;
        this.aa = bDLocation.aa;
        this.f16052ab = bDLocation.f16052ab;
        this.ac = bDLocation.ac;
        this.f16049Y = bDLocation.f16049Y;
        this.ag = bDLocation.ag;
        this.ah = bDLocation.ah;
        this.ai = bDLocation.ai;
        this.aj = bDLocation.aj;
        this.f16045T = bDLocation.f16045T;
        if (bDLocation.f16043R != null) {
            arrayList = new ArrayList();
            for (int i3 = 0; i3 < bDLocation.f16043R.size(); i3++) {
                Poi poi = bDLocation.f16043R.get(i3);
                arrayList.add(new Poi(poi.getId(), poi.getName(), poi.getRank(), poi.getTags(), poi.getAddr()));
            }
        }
        this.f16043R = arrayList;
        this.f16044S = bDLocation.f16044S;
        this.V = bDLocation.V;
        this.f16048X = bDLocation.f16048X;
        this.f16053ad = bDLocation.f16053ad;
        this.f16054ae = bDLocation.f16054ae;
        this.af = bDLocation.af;
        this.ak = bDLocation.ak;
        this.al = bDLocation.al;
    }

    /* JADX WARN: Code duplicated, block: B:218:0x0480 A[Catch: Error -> 0x0146, Exception -> 0x0149, TRY_LEAVE, TryCatch #5 {Exception -> 0x0149, blocks: (B:11:0x00e8, B:13:0x013e, B:18:0x014e, B:25:0x0171, B:27:0x0175, B:28:0x017a, B:34:0x01b2, B:37:0x01c1, B:40:0x01d6, B:43:0x01e7, B:47:0x01fe, B:49:0x020c, B:51:0x0218, B:52:0x021b, B:53:0x021d, B:55:0x0225, B:56:0x0238, B:58:0x023e, B:60:0x025c, B:62:0x0267, B:64:0x026d, B:66:0x0276, B:67:0x0283, B:68:0x0285, B:70:0x028d, B:72:0x0299, B:73:0x029b, B:75:0x02a3, B:77:0x02b1, B:79:0x02b9, B:81:0x02c1, B:83:0x02c9, B:85:0x02d1, B:87:0x02d9, B:88:0x02e0, B:90:0x02e8, B:92:0x02f4, B:100:0x0309, B:102:0x0311, B:104:0x0319, B:106:0x0321, B:108:0x0329, B:110:0x0331, B:112:0x0339, B:114:0x0341, B:116:0x0349, B:118:0x0351, B:121:0x035c, B:123:0x0364, B:125:0x036f, B:127:0x0377, B:129:0x0382, B:131:0x038a, B:133:0x0395, B:135:0x039d, B:136:0x03a3, B:138:0x03ab, B:218:0x0480, B:216:0x046d), top: B:377:0x00e6 }] */
    /* JADX WARN: Code duplicated, block: B:220:0x04b9  */
    /* JADX WARN: Code duplicated, block: B:225:0x04d2 A[Catch: Error -> 0x0146, Exception -> 0x04e4, TryCatch #10 {Error -> 0x0146, blocks: (B:7:0x00b1, B:8:0x00b3, B:11:0x00e8, B:13:0x013e, B:18:0x014e, B:20:0x0154, B:21:0x015b, B:23:0x0161, B:24:0x016d, B:25:0x0171, B:27:0x0175, B:28:0x017a, B:32:0x0183, B:34:0x01b2, B:35:0x01b9, B:37:0x01c1, B:38:0x01ce, B:40:0x01d6, B:41:0x01df, B:43:0x01e7, B:44:0x01f4, B:47:0x01fe, B:49:0x020c, B:51:0x0218, B:52:0x021b, B:53:0x021d, B:55:0x0225, B:56:0x0238, B:58:0x023e, B:60:0x025c, B:62:0x0267, B:64:0x026d, B:66:0x0276, B:67:0x0283, B:68:0x0285, B:70:0x028d, B:72:0x0299, B:73:0x029b, B:75:0x02a3, B:77:0x02b1, B:79:0x02b9, B:81:0x02c1, B:83:0x02c9, B:85:0x02d1, B:87:0x02d9, B:88:0x02e0, B:90:0x02e8, B:92:0x02f4, B:93:0x02f6, B:96:0x02fe, B:100:0x0309, B:102:0x0311, B:104:0x0319, B:106:0x0321, B:108:0x0329, B:110:0x0331, B:112:0x0339, B:114:0x0341, B:116:0x0349, B:118:0x0351, B:121:0x035c, B:123:0x0364, B:125:0x036f, B:127:0x0377, B:129:0x0382, B:131:0x038a, B:133:0x0395, B:135:0x039d, B:136:0x03a3, B:138:0x03ab, B:218:0x0480, B:223:0x04ca, B:225:0x04d2, B:227:0x04e0, B:230:0x04e8, B:232:0x04f0, B:234:0x04fc, B:235:0x0507, B:237:0x050f, B:239:0x051d, B:240:0x0520, B:242:0x0528, B:244:0x0536, B:245:0x0539, B:247:0x0541, B:249:0x054f, B:250:0x0552, B:252:0x055a, B:253:0x0562, B:255:0x056a, B:260:0x057f, B:258:0x0577, B:261:0x0583, B:262:0x058d, B:264:0x0595, B:266:0x05a3, B:268:0x05b3, B:273:0x05be, B:274:0x05c1, B:276:0x05c9, B:277:0x05da, B:279:0x05e2, B:280:0x05ea, B:282:0x05f2, B:283:0x05fa, B:285:0x0602, B:286:0x060b, B:288:0x0613, B:290:0x0623, B:292:0x062d, B:294:0x0631, B:296:0x0641, B:298:0x0649, B:300:0x0655, B:301:0x0659, B:302:0x065e, B:305:0x0666, B:307:0x066e, B:309:0x067c, B:311:0x0682, B:312:0x068e, B:313:0x0692, B:315:0x0696, B:317:0x069d, B:319:0x06a5, B:320:0x06ad, B:322:0x06b5, B:336:0x06eb, B:337:0x06ee, B:346:0x0724, B:316:0x069a, B:308:0x0678, B:304:0x0663, B:142:0x03de, B:144:0x03e9, B:156:0x03fe, B:162:0x0408, B:170:0x0413, B:178:0x041e, B:186:0x0428, B:194:0x0435, B:202:0x0444, B:210:0x0455, B:216:0x046d, B:222:0x04c4, B:354:0x0738, B:355:0x073d), top: B:385:0x00b1 }] */
    /* JADX WARN: Code duplicated, block: B:227:0x04e0 A[Catch: Error -> 0x0146, Exception -> 0x04e4, TryCatch #10 {Error -> 0x0146, blocks: (B:7:0x00b1, B:8:0x00b3, B:11:0x00e8, B:13:0x013e, B:18:0x014e, B:20:0x0154, B:21:0x015b, B:23:0x0161, B:24:0x016d, B:25:0x0171, B:27:0x0175, B:28:0x017a, B:32:0x0183, B:34:0x01b2, B:35:0x01b9, B:37:0x01c1, B:38:0x01ce, B:40:0x01d6, B:41:0x01df, B:43:0x01e7, B:44:0x01f4, B:47:0x01fe, B:49:0x020c, B:51:0x0218, B:52:0x021b, B:53:0x021d, B:55:0x0225, B:56:0x0238, B:58:0x023e, B:60:0x025c, B:62:0x0267, B:64:0x026d, B:66:0x0276, B:67:0x0283, B:68:0x0285, B:70:0x028d, B:72:0x0299, B:73:0x029b, B:75:0x02a3, B:77:0x02b1, B:79:0x02b9, B:81:0x02c1, B:83:0x02c9, B:85:0x02d1, B:87:0x02d9, B:88:0x02e0, B:90:0x02e8, B:92:0x02f4, B:93:0x02f6, B:96:0x02fe, B:100:0x0309, B:102:0x0311, B:104:0x0319, B:106:0x0321, B:108:0x0329, B:110:0x0331, B:112:0x0339, B:114:0x0341, B:116:0x0349, B:118:0x0351, B:121:0x035c, B:123:0x0364, B:125:0x036f, B:127:0x0377, B:129:0x0382, B:131:0x038a, B:133:0x0395, B:135:0x039d, B:136:0x03a3, B:138:0x03ab, B:218:0x0480, B:223:0x04ca, B:225:0x04d2, B:227:0x04e0, B:230:0x04e8, B:232:0x04f0, B:234:0x04fc, B:235:0x0507, B:237:0x050f, B:239:0x051d, B:240:0x0520, B:242:0x0528, B:244:0x0536, B:245:0x0539, B:247:0x0541, B:249:0x054f, B:250:0x0552, B:252:0x055a, B:253:0x0562, B:255:0x056a, B:260:0x057f, B:258:0x0577, B:261:0x0583, B:262:0x058d, B:264:0x0595, B:266:0x05a3, B:268:0x05b3, B:273:0x05be, B:274:0x05c1, B:276:0x05c9, B:277:0x05da, B:279:0x05e2, B:280:0x05ea, B:282:0x05f2, B:283:0x05fa, B:285:0x0602, B:286:0x060b, B:288:0x0613, B:290:0x0623, B:292:0x062d, B:294:0x0631, B:296:0x0641, B:298:0x0649, B:300:0x0655, B:301:0x0659, B:302:0x065e, B:305:0x0666, B:307:0x066e, B:309:0x067c, B:311:0x0682, B:312:0x068e, B:313:0x0692, B:315:0x0696, B:317:0x069d, B:319:0x06a5, B:320:0x06ad, B:322:0x06b5, B:336:0x06eb, B:337:0x06ee, B:346:0x0724, B:316:0x069a, B:308:0x0678, B:304:0x0663, B:142:0x03de, B:144:0x03e9, B:156:0x03fe, B:162:0x0408, B:170:0x0413, B:178:0x041e, B:186:0x0428, B:194:0x0435, B:202:0x0444, B:210:0x0455, B:216:0x046d, B:222:0x04c4, B:354:0x0738, B:355:0x073d), top: B:385:0x00b1 }] */
    /* JADX WARN: Code duplicated, block: B:232:0x04f0 A[Catch: Error -> 0x0146, Exception -> 0x04e4, TryCatch #10 {Error -> 0x0146, blocks: (B:7:0x00b1, B:8:0x00b3, B:11:0x00e8, B:13:0x013e, B:18:0x014e, B:20:0x0154, B:21:0x015b, B:23:0x0161, B:24:0x016d, B:25:0x0171, B:27:0x0175, B:28:0x017a, B:32:0x0183, B:34:0x01b2, B:35:0x01b9, B:37:0x01c1, B:38:0x01ce, B:40:0x01d6, B:41:0x01df, B:43:0x01e7, B:44:0x01f4, B:47:0x01fe, B:49:0x020c, B:51:0x0218, B:52:0x021b, B:53:0x021d, B:55:0x0225, B:56:0x0238, B:58:0x023e, B:60:0x025c, B:62:0x0267, B:64:0x026d, B:66:0x0276, B:67:0x0283, B:68:0x0285, B:70:0x028d, B:72:0x0299, B:73:0x029b, B:75:0x02a3, B:77:0x02b1, B:79:0x02b9, B:81:0x02c1, B:83:0x02c9, B:85:0x02d1, B:87:0x02d9, B:88:0x02e0, B:90:0x02e8, B:92:0x02f4, B:93:0x02f6, B:96:0x02fe, B:100:0x0309, B:102:0x0311, B:104:0x0319, B:106:0x0321, B:108:0x0329, B:110:0x0331, B:112:0x0339, B:114:0x0341, B:116:0x0349, B:118:0x0351, B:121:0x035c, B:123:0x0364, B:125:0x036f, B:127:0x0377, B:129:0x0382, B:131:0x038a, B:133:0x0395, B:135:0x039d, B:136:0x03a3, B:138:0x03ab, B:218:0x0480, B:223:0x04ca, B:225:0x04d2, B:227:0x04e0, B:230:0x04e8, B:232:0x04f0, B:234:0x04fc, B:235:0x0507, B:237:0x050f, B:239:0x051d, B:240:0x0520, B:242:0x0528, B:244:0x0536, B:245:0x0539, B:247:0x0541, B:249:0x054f, B:250:0x0552, B:252:0x055a, B:253:0x0562, B:255:0x056a, B:260:0x057f, B:258:0x0577, B:261:0x0583, B:262:0x058d, B:264:0x0595, B:266:0x05a3, B:268:0x05b3, B:273:0x05be, B:274:0x05c1, B:276:0x05c9, B:277:0x05da, B:279:0x05e2, B:280:0x05ea, B:282:0x05f2, B:283:0x05fa, B:285:0x0602, B:286:0x060b, B:288:0x0613, B:290:0x0623, B:292:0x062d, B:294:0x0631, B:296:0x0641, B:298:0x0649, B:300:0x0655, B:301:0x0659, B:302:0x065e, B:305:0x0666, B:307:0x066e, B:309:0x067c, B:311:0x0682, B:312:0x068e, B:313:0x0692, B:315:0x0696, B:317:0x069d, B:319:0x06a5, B:320:0x06ad, B:322:0x06b5, B:336:0x06eb, B:337:0x06ee, B:346:0x0724, B:316:0x069a, B:308:0x0678, B:304:0x0663, B:142:0x03de, B:144:0x03e9, B:156:0x03fe, B:162:0x0408, B:170:0x0413, B:178:0x041e, B:186:0x0428, B:194:0x0435, B:202:0x0444, B:210:0x0455, B:216:0x046d, B:222:0x04c4, B:354:0x0738, B:355:0x073d), top: B:385:0x00b1 }] */
    /* JADX WARN: Code duplicated, block: B:234:0x04fc A[Catch: Error -> 0x0146, Exception -> 0x04e4, TryCatch #10 {Error -> 0x0146, blocks: (B:7:0x00b1, B:8:0x00b3, B:11:0x00e8, B:13:0x013e, B:18:0x014e, B:20:0x0154, B:21:0x015b, B:23:0x0161, B:24:0x016d, B:25:0x0171, B:27:0x0175, B:28:0x017a, B:32:0x0183, B:34:0x01b2, B:35:0x01b9, B:37:0x01c1, B:38:0x01ce, B:40:0x01d6, B:41:0x01df, B:43:0x01e7, B:44:0x01f4, B:47:0x01fe, B:49:0x020c, B:51:0x0218, B:52:0x021b, B:53:0x021d, B:55:0x0225, B:56:0x0238, B:58:0x023e, B:60:0x025c, B:62:0x0267, B:64:0x026d, B:66:0x0276, B:67:0x0283, B:68:0x0285, B:70:0x028d, B:72:0x0299, B:73:0x029b, B:75:0x02a3, B:77:0x02b1, B:79:0x02b9, B:81:0x02c1, B:83:0x02c9, B:85:0x02d1, B:87:0x02d9, B:88:0x02e0, B:90:0x02e8, B:92:0x02f4, B:93:0x02f6, B:96:0x02fe, B:100:0x0309, B:102:0x0311, B:104:0x0319, B:106:0x0321, B:108:0x0329, B:110:0x0331, B:112:0x0339, B:114:0x0341, B:116:0x0349, B:118:0x0351, B:121:0x035c, B:123:0x0364, B:125:0x036f, B:127:0x0377, B:129:0x0382, B:131:0x038a, B:133:0x0395, B:135:0x039d, B:136:0x03a3, B:138:0x03ab, B:218:0x0480, B:223:0x04ca, B:225:0x04d2, B:227:0x04e0, B:230:0x04e8, B:232:0x04f0, B:234:0x04fc, B:235:0x0507, B:237:0x050f, B:239:0x051d, B:240:0x0520, B:242:0x0528, B:244:0x0536, B:245:0x0539, B:247:0x0541, B:249:0x054f, B:250:0x0552, B:252:0x055a, B:253:0x0562, B:255:0x056a, B:260:0x057f, B:258:0x0577, B:261:0x0583, B:262:0x058d, B:264:0x0595, B:266:0x05a3, B:268:0x05b3, B:273:0x05be, B:274:0x05c1, B:276:0x05c9, B:277:0x05da, B:279:0x05e2, B:280:0x05ea, B:282:0x05f2, B:283:0x05fa, B:285:0x0602, B:286:0x060b, B:288:0x0613, B:290:0x0623, B:292:0x062d, B:294:0x0631, B:296:0x0641, B:298:0x0649, B:300:0x0655, B:301:0x0659, B:302:0x065e, B:305:0x0666, B:307:0x066e, B:309:0x067c, B:311:0x0682, B:312:0x068e, B:313:0x0692, B:315:0x0696, B:317:0x069d, B:319:0x06a5, B:320:0x06ad, B:322:0x06b5, B:336:0x06eb, B:337:0x06ee, B:346:0x0724, B:316:0x069a, B:308:0x0678, B:304:0x0663, B:142:0x03de, B:144:0x03e9, B:156:0x03fe, B:162:0x0408, B:170:0x0413, B:178:0x041e, B:186:0x0428, B:194:0x0435, B:202:0x0444, B:210:0x0455, B:216:0x046d, B:222:0x04c4, B:354:0x0738, B:355:0x073d), top: B:385:0x00b1 }] */
    /* JADX WARN: Code duplicated, block: B:237:0x050f A[Catch: Error -> 0x0146, Exception -> 0x04e4, TryCatch #10 {Error -> 0x0146, blocks: (B:7:0x00b1, B:8:0x00b3, B:11:0x00e8, B:13:0x013e, B:18:0x014e, B:20:0x0154, B:21:0x015b, B:23:0x0161, B:24:0x016d, B:25:0x0171, B:27:0x0175, B:28:0x017a, B:32:0x0183, B:34:0x01b2, B:35:0x01b9, B:37:0x01c1, B:38:0x01ce, B:40:0x01d6, B:41:0x01df, B:43:0x01e7, B:44:0x01f4, B:47:0x01fe, B:49:0x020c, B:51:0x0218, B:52:0x021b, B:53:0x021d, B:55:0x0225, B:56:0x0238, B:58:0x023e, B:60:0x025c, B:62:0x0267, B:64:0x026d, B:66:0x0276, B:67:0x0283, B:68:0x0285, B:70:0x028d, B:72:0x0299, B:73:0x029b, B:75:0x02a3, B:77:0x02b1, B:79:0x02b9, B:81:0x02c1, B:83:0x02c9, B:85:0x02d1, B:87:0x02d9, B:88:0x02e0, B:90:0x02e8, B:92:0x02f4, B:93:0x02f6, B:96:0x02fe, B:100:0x0309, B:102:0x0311, B:104:0x0319, B:106:0x0321, B:108:0x0329, B:110:0x0331, B:112:0x0339, B:114:0x0341, B:116:0x0349, B:118:0x0351, B:121:0x035c, B:123:0x0364, B:125:0x036f, B:127:0x0377, B:129:0x0382, B:131:0x038a, B:133:0x0395, B:135:0x039d, B:136:0x03a3, B:138:0x03ab, B:218:0x0480, B:223:0x04ca, B:225:0x04d2, B:227:0x04e0, B:230:0x04e8, B:232:0x04f0, B:234:0x04fc, B:235:0x0507, B:237:0x050f, B:239:0x051d, B:240:0x0520, B:242:0x0528, B:244:0x0536, B:245:0x0539, B:247:0x0541, B:249:0x054f, B:250:0x0552, B:252:0x055a, B:253:0x0562, B:255:0x056a, B:260:0x057f, B:258:0x0577, B:261:0x0583, B:262:0x058d, B:264:0x0595, B:266:0x05a3, B:268:0x05b3, B:273:0x05be, B:274:0x05c1, B:276:0x05c9, B:277:0x05da, B:279:0x05e2, B:280:0x05ea, B:282:0x05f2, B:283:0x05fa, B:285:0x0602, B:286:0x060b, B:288:0x0613, B:290:0x0623, B:292:0x062d, B:294:0x0631, B:296:0x0641, B:298:0x0649, B:300:0x0655, B:301:0x0659, B:302:0x065e, B:305:0x0666, B:307:0x066e, B:309:0x067c, B:311:0x0682, B:312:0x068e, B:313:0x0692, B:315:0x0696, B:317:0x069d, B:319:0x06a5, B:320:0x06ad, B:322:0x06b5, B:336:0x06eb, B:337:0x06ee, B:346:0x0724, B:316:0x069a, B:308:0x0678, B:304:0x0663, B:142:0x03de, B:144:0x03e9, B:156:0x03fe, B:162:0x0408, B:170:0x0413, B:178:0x041e, B:186:0x0428, B:194:0x0435, B:202:0x0444, B:210:0x0455, B:216:0x046d, B:222:0x04c4, B:354:0x0738, B:355:0x073d), top: B:385:0x00b1 }] */
    /* JADX WARN: Code duplicated, block: B:239:0x051d A[Catch: Error -> 0x0146, Exception -> 0x04e4, TryCatch #10 {Error -> 0x0146, blocks: (B:7:0x00b1, B:8:0x00b3, B:11:0x00e8, B:13:0x013e, B:18:0x014e, B:20:0x0154, B:21:0x015b, B:23:0x0161, B:24:0x016d, B:25:0x0171, B:27:0x0175, B:28:0x017a, B:32:0x0183, B:34:0x01b2, B:35:0x01b9, B:37:0x01c1, B:38:0x01ce, B:40:0x01d6, B:41:0x01df, B:43:0x01e7, B:44:0x01f4, B:47:0x01fe, B:49:0x020c, B:51:0x0218, B:52:0x021b, B:53:0x021d, B:55:0x0225, B:56:0x0238, B:58:0x023e, B:60:0x025c, B:62:0x0267, B:64:0x026d, B:66:0x0276, B:67:0x0283, B:68:0x0285, B:70:0x028d, B:72:0x0299, B:73:0x029b, B:75:0x02a3, B:77:0x02b1, B:79:0x02b9, B:81:0x02c1, B:83:0x02c9, B:85:0x02d1, B:87:0x02d9, B:88:0x02e0, B:90:0x02e8, B:92:0x02f4, B:93:0x02f6, B:96:0x02fe, B:100:0x0309, B:102:0x0311, B:104:0x0319, B:106:0x0321, B:108:0x0329, B:110:0x0331, B:112:0x0339, B:114:0x0341, B:116:0x0349, B:118:0x0351, B:121:0x035c, B:123:0x0364, B:125:0x036f, B:127:0x0377, B:129:0x0382, B:131:0x038a, B:133:0x0395, B:135:0x039d, B:136:0x03a3, B:138:0x03ab, B:218:0x0480, B:223:0x04ca, B:225:0x04d2, B:227:0x04e0, B:230:0x04e8, B:232:0x04f0, B:234:0x04fc, B:235:0x0507, B:237:0x050f, B:239:0x051d, B:240:0x0520, B:242:0x0528, B:244:0x0536, B:245:0x0539, B:247:0x0541, B:249:0x054f, B:250:0x0552, B:252:0x055a, B:253:0x0562, B:255:0x056a, B:260:0x057f, B:258:0x0577, B:261:0x0583, B:262:0x058d, B:264:0x0595, B:266:0x05a3, B:268:0x05b3, B:273:0x05be, B:274:0x05c1, B:276:0x05c9, B:277:0x05da, B:279:0x05e2, B:280:0x05ea, B:282:0x05f2, B:283:0x05fa, B:285:0x0602, B:286:0x060b, B:288:0x0613, B:290:0x0623, B:292:0x062d, B:294:0x0631, B:296:0x0641, B:298:0x0649, B:300:0x0655, B:301:0x0659, B:302:0x065e, B:305:0x0666, B:307:0x066e, B:309:0x067c, B:311:0x0682, B:312:0x068e, B:313:0x0692, B:315:0x0696, B:317:0x069d, B:319:0x06a5, B:320:0x06ad, B:322:0x06b5, B:336:0x06eb, B:337:0x06ee, B:346:0x0724, B:316:0x069a, B:308:0x0678, B:304:0x0663, B:142:0x03de, B:144:0x03e9, B:156:0x03fe, B:162:0x0408, B:170:0x0413, B:178:0x041e, B:186:0x0428, B:194:0x0435, B:202:0x0444, B:210:0x0455, B:216:0x046d, B:222:0x04c4, B:354:0x0738, B:355:0x073d), top: B:385:0x00b1 }] */
    /* JADX WARN: Code duplicated, block: B:242:0x0528 A[Catch: Error -> 0x0146, Exception -> 0x04e4, TryCatch #10 {Error -> 0x0146, blocks: (B:7:0x00b1, B:8:0x00b3, B:11:0x00e8, B:13:0x013e, B:18:0x014e, B:20:0x0154, B:21:0x015b, B:23:0x0161, B:24:0x016d, B:25:0x0171, B:27:0x0175, B:28:0x017a, B:32:0x0183, B:34:0x01b2, B:35:0x01b9, B:37:0x01c1, B:38:0x01ce, B:40:0x01d6, B:41:0x01df, B:43:0x01e7, B:44:0x01f4, B:47:0x01fe, B:49:0x020c, B:51:0x0218, B:52:0x021b, B:53:0x021d, B:55:0x0225, B:56:0x0238, B:58:0x023e, B:60:0x025c, B:62:0x0267, B:64:0x026d, B:66:0x0276, B:67:0x0283, B:68:0x0285, B:70:0x028d, B:72:0x0299, B:73:0x029b, B:75:0x02a3, B:77:0x02b1, B:79:0x02b9, B:81:0x02c1, B:83:0x02c9, B:85:0x02d1, B:87:0x02d9, B:88:0x02e0, B:90:0x02e8, B:92:0x02f4, B:93:0x02f6, B:96:0x02fe, B:100:0x0309, B:102:0x0311, B:104:0x0319, B:106:0x0321, B:108:0x0329, B:110:0x0331, B:112:0x0339, B:114:0x0341, B:116:0x0349, B:118:0x0351, B:121:0x035c, B:123:0x0364, B:125:0x036f, B:127:0x0377, B:129:0x0382, B:131:0x038a, B:133:0x0395, B:135:0x039d, B:136:0x03a3, B:138:0x03ab, B:218:0x0480, B:223:0x04ca, B:225:0x04d2, B:227:0x04e0, B:230:0x04e8, B:232:0x04f0, B:234:0x04fc, B:235:0x0507, B:237:0x050f, B:239:0x051d, B:240:0x0520, B:242:0x0528, B:244:0x0536, B:245:0x0539, B:247:0x0541, B:249:0x054f, B:250:0x0552, B:252:0x055a, B:253:0x0562, B:255:0x056a, B:260:0x057f, B:258:0x0577, B:261:0x0583, B:262:0x058d, B:264:0x0595, B:266:0x05a3, B:268:0x05b3, B:273:0x05be, B:274:0x05c1, B:276:0x05c9, B:277:0x05da, B:279:0x05e2, B:280:0x05ea, B:282:0x05f2, B:283:0x05fa, B:285:0x0602, B:286:0x060b, B:288:0x0613, B:290:0x0623, B:292:0x062d, B:294:0x0631, B:296:0x0641, B:298:0x0649, B:300:0x0655, B:301:0x0659, B:302:0x065e, B:305:0x0666, B:307:0x066e, B:309:0x067c, B:311:0x0682, B:312:0x068e, B:313:0x0692, B:315:0x0696, B:317:0x069d, B:319:0x06a5, B:320:0x06ad, B:322:0x06b5, B:336:0x06eb, B:337:0x06ee, B:346:0x0724, B:316:0x069a, B:308:0x0678, B:304:0x0663, B:142:0x03de, B:144:0x03e9, B:156:0x03fe, B:162:0x0408, B:170:0x0413, B:178:0x041e, B:186:0x0428, B:194:0x0435, B:202:0x0444, B:210:0x0455, B:216:0x046d, B:222:0x04c4, B:354:0x0738, B:355:0x073d), top: B:385:0x00b1 }] */
    /* JADX WARN: Code duplicated, block: B:244:0x0536 A[Catch: Error -> 0x0146, Exception -> 0x04e4, TryCatch #10 {Error -> 0x0146, blocks: (B:7:0x00b1, B:8:0x00b3, B:11:0x00e8, B:13:0x013e, B:18:0x014e, B:20:0x0154, B:21:0x015b, B:23:0x0161, B:24:0x016d, B:25:0x0171, B:27:0x0175, B:28:0x017a, B:32:0x0183, B:34:0x01b2, B:35:0x01b9, B:37:0x01c1, B:38:0x01ce, B:40:0x01d6, B:41:0x01df, B:43:0x01e7, B:44:0x01f4, B:47:0x01fe, B:49:0x020c, B:51:0x0218, B:52:0x021b, B:53:0x021d, B:55:0x0225, B:56:0x0238, B:58:0x023e, B:60:0x025c, B:62:0x0267, B:64:0x026d, B:66:0x0276, B:67:0x0283, B:68:0x0285, B:70:0x028d, B:72:0x0299, B:73:0x029b, B:75:0x02a3, B:77:0x02b1, B:79:0x02b9, B:81:0x02c1, B:83:0x02c9, B:85:0x02d1, B:87:0x02d9, B:88:0x02e0, B:90:0x02e8, B:92:0x02f4, B:93:0x02f6, B:96:0x02fe, B:100:0x0309, B:102:0x0311, B:104:0x0319, B:106:0x0321, B:108:0x0329, B:110:0x0331, B:112:0x0339, B:114:0x0341, B:116:0x0349, B:118:0x0351, B:121:0x035c, B:123:0x0364, B:125:0x036f, B:127:0x0377, B:129:0x0382, B:131:0x038a, B:133:0x0395, B:135:0x039d, B:136:0x03a3, B:138:0x03ab, B:218:0x0480, B:223:0x04ca, B:225:0x04d2, B:227:0x04e0, B:230:0x04e8, B:232:0x04f0, B:234:0x04fc, B:235:0x0507, B:237:0x050f, B:239:0x051d, B:240:0x0520, B:242:0x0528, B:244:0x0536, B:245:0x0539, B:247:0x0541, B:249:0x054f, B:250:0x0552, B:252:0x055a, B:253:0x0562, B:255:0x056a, B:260:0x057f, B:258:0x0577, B:261:0x0583, B:262:0x058d, B:264:0x0595, B:266:0x05a3, B:268:0x05b3, B:273:0x05be, B:274:0x05c1, B:276:0x05c9, B:277:0x05da, B:279:0x05e2, B:280:0x05ea, B:282:0x05f2, B:283:0x05fa, B:285:0x0602, B:286:0x060b, B:288:0x0613, B:290:0x0623, B:292:0x062d, B:294:0x0631, B:296:0x0641, B:298:0x0649, B:300:0x0655, B:301:0x0659, B:302:0x065e, B:305:0x0666, B:307:0x066e, B:309:0x067c, B:311:0x0682, B:312:0x068e, B:313:0x0692, B:315:0x0696, B:317:0x069d, B:319:0x06a5, B:320:0x06ad, B:322:0x06b5, B:336:0x06eb, B:337:0x06ee, B:346:0x0724, B:316:0x069a, B:308:0x0678, B:304:0x0663, B:142:0x03de, B:144:0x03e9, B:156:0x03fe, B:162:0x0408, B:170:0x0413, B:178:0x041e, B:186:0x0428, B:194:0x0435, B:202:0x0444, B:210:0x0455, B:216:0x046d, B:222:0x04c4, B:354:0x0738, B:355:0x073d), top: B:385:0x00b1 }] */
    /* JADX WARN: Code duplicated, block: B:247:0x0541 A[Catch: Error -> 0x0146, Exception -> 0x04e4, TryCatch #10 {Error -> 0x0146, blocks: (B:7:0x00b1, B:8:0x00b3, B:11:0x00e8, B:13:0x013e, B:18:0x014e, B:20:0x0154, B:21:0x015b, B:23:0x0161, B:24:0x016d, B:25:0x0171, B:27:0x0175, B:28:0x017a, B:32:0x0183, B:34:0x01b2, B:35:0x01b9, B:37:0x01c1, B:38:0x01ce, B:40:0x01d6, B:41:0x01df, B:43:0x01e7, B:44:0x01f4, B:47:0x01fe, B:49:0x020c, B:51:0x0218, B:52:0x021b, B:53:0x021d, B:55:0x0225, B:56:0x0238, B:58:0x023e, B:60:0x025c, B:62:0x0267, B:64:0x026d, B:66:0x0276, B:67:0x0283, B:68:0x0285, B:70:0x028d, B:72:0x0299, B:73:0x029b, B:75:0x02a3, B:77:0x02b1, B:79:0x02b9, B:81:0x02c1, B:83:0x02c9, B:85:0x02d1, B:87:0x02d9, B:88:0x02e0, B:90:0x02e8, B:92:0x02f4, B:93:0x02f6, B:96:0x02fe, B:100:0x0309, B:102:0x0311, B:104:0x0319, B:106:0x0321, B:108:0x0329, B:110:0x0331, B:112:0x0339, B:114:0x0341, B:116:0x0349, B:118:0x0351, B:121:0x035c, B:123:0x0364, B:125:0x036f, B:127:0x0377, B:129:0x0382, B:131:0x038a, B:133:0x0395, B:135:0x039d, B:136:0x03a3, B:138:0x03ab, B:218:0x0480, B:223:0x04ca, B:225:0x04d2, B:227:0x04e0, B:230:0x04e8, B:232:0x04f0, B:234:0x04fc, B:235:0x0507, B:237:0x050f, B:239:0x051d, B:240:0x0520, B:242:0x0528, B:244:0x0536, B:245:0x0539, B:247:0x0541, B:249:0x054f, B:250:0x0552, B:252:0x055a, B:253:0x0562, B:255:0x056a, B:260:0x057f, B:258:0x0577, B:261:0x0583, B:262:0x058d, B:264:0x0595, B:266:0x05a3, B:268:0x05b3, B:273:0x05be, B:274:0x05c1, B:276:0x05c9, B:277:0x05da, B:279:0x05e2, B:280:0x05ea, B:282:0x05f2, B:283:0x05fa, B:285:0x0602, B:286:0x060b, B:288:0x0613, B:290:0x0623, B:292:0x062d, B:294:0x0631, B:296:0x0641, B:298:0x0649, B:300:0x0655, B:301:0x0659, B:302:0x065e, B:305:0x0666, B:307:0x066e, B:309:0x067c, B:311:0x0682, B:312:0x068e, B:313:0x0692, B:315:0x0696, B:317:0x069d, B:319:0x06a5, B:320:0x06ad, B:322:0x06b5, B:336:0x06eb, B:337:0x06ee, B:346:0x0724, B:316:0x069a, B:308:0x0678, B:304:0x0663, B:142:0x03de, B:144:0x03e9, B:156:0x03fe, B:162:0x0408, B:170:0x0413, B:178:0x041e, B:186:0x0428, B:194:0x0435, B:202:0x0444, B:210:0x0455, B:216:0x046d, B:222:0x04c4, B:354:0x0738, B:355:0x073d), top: B:385:0x00b1 }] */
    /* JADX WARN: Code duplicated, block: B:249:0x054f A[Catch: Error -> 0x0146, Exception -> 0x04e4, TryCatch #10 {Error -> 0x0146, blocks: (B:7:0x00b1, B:8:0x00b3, B:11:0x00e8, B:13:0x013e, B:18:0x014e, B:20:0x0154, B:21:0x015b, B:23:0x0161, B:24:0x016d, B:25:0x0171, B:27:0x0175, B:28:0x017a, B:32:0x0183, B:34:0x01b2, B:35:0x01b9, B:37:0x01c1, B:38:0x01ce, B:40:0x01d6, B:41:0x01df, B:43:0x01e7, B:44:0x01f4, B:47:0x01fe, B:49:0x020c, B:51:0x0218, B:52:0x021b, B:53:0x021d, B:55:0x0225, B:56:0x0238, B:58:0x023e, B:60:0x025c, B:62:0x0267, B:64:0x026d, B:66:0x0276, B:67:0x0283, B:68:0x0285, B:70:0x028d, B:72:0x0299, B:73:0x029b, B:75:0x02a3, B:77:0x02b1, B:79:0x02b9, B:81:0x02c1, B:83:0x02c9, B:85:0x02d1, B:87:0x02d9, B:88:0x02e0, B:90:0x02e8, B:92:0x02f4, B:93:0x02f6, B:96:0x02fe, B:100:0x0309, B:102:0x0311, B:104:0x0319, B:106:0x0321, B:108:0x0329, B:110:0x0331, B:112:0x0339, B:114:0x0341, B:116:0x0349, B:118:0x0351, B:121:0x035c, B:123:0x0364, B:125:0x036f, B:127:0x0377, B:129:0x0382, B:131:0x038a, B:133:0x0395, B:135:0x039d, B:136:0x03a3, B:138:0x03ab, B:218:0x0480, B:223:0x04ca, B:225:0x04d2, B:227:0x04e0, B:230:0x04e8, B:232:0x04f0, B:234:0x04fc, B:235:0x0507, B:237:0x050f, B:239:0x051d, B:240:0x0520, B:242:0x0528, B:244:0x0536, B:245:0x0539, B:247:0x0541, B:249:0x054f, B:250:0x0552, B:252:0x055a, B:253:0x0562, B:255:0x056a, B:260:0x057f, B:258:0x0577, B:261:0x0583, B:262:0x058d, B:264:0x0595, B:266:0x05a3, B:268:0x05b3, B:273:0x05be, B:274:0x05c1, B:276:0x05c9, B:277:0x05da, B:279:0x05e2, B:280:0x05ea, B:282:0x05f2, B:283:0x05fa, B:285:0x0602, B:286:0x060b, B:288:0x0613, B:290:0x0623, B:292:0x062d, B:294:0x0631, B:296:0x0641, B:298:0x0649, B:300:0x0655, B:301:0x0659, B:302:0x065e, B:305:0x0666, B:307:0x066e, B:309:0x067c, B:311:0x0682, B:312:0x068e, B:313:0x0692, B:315:0x0696, B:317:0x069d, B:319:0x06a5, B:320:0x06ad, B:322:0x06b5, B:336:0x06eb, B:337:0x06ee, B:346:0x0724, B:316:0x069a, B:308:0x0678, B:304:0x0663, B:142:0x03de, B:144:0x03e9, B:156:0x03fe, B:162:0x0408, B:170:0x0413, B:178:0x041e, B:186:0x0428, B:194:0x0435, B:202:0x0444, B:210:0x0455, B:216:0x046d, B:222:0x04c4, B:354:0x0738, B:355:0x073d), top: B:385:0x00b1 }] */
    /* JADX WARN: Code duplicated, block: B:252:0x055a A[Catch: Error -> 0x0146, Exception -> 0x04e4, TryCatch #10 {Error -> 0x0146, blocks: (B:7:0x00b1, B:8:0x00b3, B:11:0x00e8, B:13:0x013e, B:18:0x014e, B:20:0x0154, B:21:0x015b, B:23:0x0161, B:24:0x016d, B:25:0x0171, B:27:0x0175, B:28:0x017a, B:32:0x0183, B:34:0x01b2, B:35:0x01b9, B:37:0x01c1, B:38:0x01ce, B:40:0x01d6, B:41:0x01df, B:43:0x01e7, B:44:0x01f4, B:47:0x01fe, B:49:0x020c, B:51:0x0218, B:52:0x021b, B:53:0x021d, B:55:0x0225, B:56:0x0238, B:58:0x023e, B:60:0x025c, B:62:0x0267, B:64:0x026d, B:66:0x0276, B:67:0x0283, B:68:0x0285, B:70:0x028d, B:72:0x0299, B:73:0x029b, B:75:0x02a3, B:77:0x02b1, B:79:0x02b9, B:81:0x02c1, B:83:0x02c9, B:85:0x02d1, B:87:0x02d9, B:88:0x02e0, B:90:0x02e8, B:92:0x02f4, B:93:0x02f6, B:96:0x02fe, B:100:0x0309, B:102:0x0311, B:104:0x0319, B:106:0x0321, B:108:0x0329, B:110:0x0331, B:112:0x0339, B:114:0x0341, B:116:0x0349, B:118:0x0351, B:121:0x035c, B:123:0x0364, B:125:0x036f, B:127:0x0377, B:129:0x0382, B:131:0x038a, B:133:0x0395, B:135:0x039d, B:136:0x03a3, B:138:0x03ab, B:218:0x0480, B:223:0x04ca, B:225:0x04d2, B:227:0x04e0, B:230:0x04e8, B:232:0x04f0, B:234:0x04fc, B:235:0x0507, B:237:0x050f, B:239:0x051d, B:240:0x0520, B:242:0x0528, B:244:0x0536, B:245:0x0539, B:247:0x0541, B:249:0x054f, B:250:0x0552, B:252:0x055a, B:253:0x0562, B:255:0x056a, B:260:0x057f, B:258:0x0577, B:261:0x0583, B:262:0x058d, B:264:0x0595, B:266:0x05a3, B:268:0x05b3, B:273:0x05be, B:274:0x05c1, B:276:0x05c9, B:277:0x05da, B:279:0x05e2, B:280:0x05ea, B:282:0x05f2, B:283:0x05fa, B:285:0x0602, B:286:0x060b, B:288:0x0613, B:290:0x0623, B:292:0x062d, B:294:0x0631, B:296:0x0641, B:298:0x0649, B:300:0x0655, B:301:0x0659, B:302:0x065e, B:305:0x0666, B:307:0x066e, B:309:0x067c, B:311:0x0682, B:312:0x068e, B:313:0x0692, B:315:0x0696, B:317:0x069d, B:319:0x06a5, B:320:0x06ad, B:322:0x06b5, B:336:0x06eb, B:337:0x06ee, B:346:0x0724, B:316:0x069a, B:308:0x0678, B:304:0x0663, B:142:0x03de, B:144:0x03e9, B:156:0x03fe, B:162:0x0408, B:170:0x0413, B:178:0x041e, B:186:0x0428, B:194:0x0435, B:202:0x0444, B:210:0x0455, B:216:0x046d, B:222:0x04c4, B:354:0x0738, B:355:0x073d), top: B:385:0x00b1 }] */
    /* JADX WARN: Code duplicated, block: B:255:0x056a A[Catch: Error -> 0x0146, Exception -> 0x04e4, TryCatch #10 {Error -> 0x0146, blocks: (B:7:0x00b1, B:8:0x00b3, B:11:0x00e8, B:13:0x013e, B:18:0x014e, B:20:0x0154, B:21:0x015b, B:23:0x0161, B:24:0x016d, B:25:0x0171, B:27:0x0175, B:28:0x017a, B:32:0x0183, B:34:0x01b2, B:35:0x01b9, B:37:0x01c1, B:38:0x01ce, B:40:0x01d6, B:41:0x01df, B:43:0x01e7, B:44:0x01f4, B:47:0x01fe, B:49:0x020c, B:51:0x0218, B:52:0x021b, B:53:0x021d, B:55:0x0225, B:56:0x0238, B:58:0x023e, B:60:0x025c, B:62:0x0267, B:64:0x026d, B:66:0x0276, B:67:0x0283, B:68:0x0285, B:70:0x028d, B:72:0x0299, B:73:0x029b, B:75:0x02a3, B:77:0x02b1, B:79:0x02b9, B:81:0x02c1, B:83:0x02c9, B:85:0x02d1, B:87:0x02d9, B:88:0x02e0, B:90:0x02e8, B:92:0x02f4, B:93:0x02f6, B:96:0x02fe, B:100:0x0309, B:102:0x0311, B:104:0x0319, B:106:0x0321, B:108:0x0329, B:110:0x0331, B:112:0x0339, B:114:0x0341, B:116:0x0349, B:118:0x0351, B:121:0x035c, B:123:0x0364, B:125:0x036f, B:127:0x0377, B:129:0x0382, B:131:0x038a, B:133:0x0395, B:135:0x039d, B:136:0x03a3, B:138:0x03ab, B:218:0x0480, B:223:0x04ca, B:225:0x04d2, B:227:0x04e0, B:230:0x04e8, B:232:0x04f0, B:234:0x04fc, B:235:0x0507, B:237:0x050f, B:239:0x051d, B:240:0x0520, B:242:0x0528, B:244:0x0536, B:245:0x0539, B:247:0x0541, B:249:0x054f, B:250:0x0552, B:252:0x055a, B:253:0x0562, B:255:0x056a, B:260:0x057f, B:258:0x0577, B:261:0x0583, B:262:0x058d, B:264:0x0595, B:266:0x05a3, B:268:0x05b3, B:273:0x05be, B:274:0x05c1, B:276:0x05c9, B:277:0x05da, B:279:0x05e2, B:280:0x05ea, B:282:0x05f2, B:283:0x05fa, B:285:0x0602, B:286:0x060b, B:288:0x0613, B:290:0x0623, B:292:0x062d, B:294:0x0631, B:296:0x0641, B:298:0x0649, B:300:0x0655, B:301:0x0659, B:302:0x065e, B:305:0x0666, B:307:0x066e, B:309:0x067c, B:311:0x0682, B:312:0x068e, B:313:0x0692, B:315:0x0696, B:317:0x069d, B:319:0x06a5, B:320:0x06ad, B:322:0x06b5, B:336:0x06eb, B:337:0x06ee, B:346:0x0724, B:316:0x069a, B:308:0x0678, B:304:0x0663, B:142:0x03de, B:144:0x03e9, B:156:0x03fe, B:162:0x0408, B:170:0x0413, B:178:0x041e, B:186:0x0428, B:194:0x0435, B:202:0x0444, B:210:0x0455, B:216:0x046d, B:222:0x04c4, B:354:0x0738, B:355:0x073d), top: B:385:0x00b1 }] */
    /* JADX WARN: Code duplicated, block: B:257:0x0576 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:258:0x0577 A[Catch: Error -> 0x0146, Exception -> 0x04e4, TryCatch #10 {Error -> 0x0146, blocks: (B:7:0x00b1, B:8:0x00b3, B:11:0x00e8, B:13:0x013e, B:18:0x014e, B:20:0x0154, B:21:0x015b, B:23:0x0161, B:24:0x016d, B:25:0x0171, B:27:0x0175, B:28:0x017a, B:32:0x0183, B:34:0x01b2, B:35:0x01b9, B:37:0x01c1, B:38:0x01ce, B:40:0x01d6, B:41:0x01df, B:43:0x01e7, B:44:0x01f4, B:47:0x01fe, B:49:0x020c, B:51:0x0218, B:52:0x021b, B:53:0x021d, B:55:0x0225, B:56:0x0238, B:58:0x023e, B:60:0x025c, B:62:0x0267, B:64:0x026d, B:66:0x0276, B:67:0x0283, B:68:0x0285, B:70:0x028d, B:72:0x0299, B:73:0x029b, B:75:0x02a3, B:77:0x02b1, B:79:0x02b9, B:81:0x02c1, B:83:0x02c9, B:85:0x02d1, B:87:0x02d9, B:88:0x02e0, B:90:0x02e8, B:92:0x02f4, B:93:0x02f6, B:96:0x02fe, B:100:0x0309, B:102:0x0311, B:104:0x0319, B:106:0x0321, B:108:0x0329, B:110:0x0331, B:112:0x0339, B:114:0x0341, B:116:0x0349, B:118:0x0351, B:121:0x035c, B:123:0x0364, B:125:0x036f, B:127:0x0377, B:129:0x0382, B:131:0x038a, B:133:0x0395, B:135:0x039d, B:136:0x03a3, B:138:0x03ab, B:218:0x0480, B:223:0x04ca, B:225:0x04d2, B:227:0x04e0, B:230:0x04e8, B:232:0x04f0, B:234:0x04fc, B:235:0x0507, B:237:0x050f, B:239:0x051d, B:240:0x0520, B:242:0x0528, B:244:0x0536, B:245:0x0539, B:247:0x0541, B:249:0x054f, B:250:0x0552, B:252:0x055a, B:253:0x0562, B:255:0x056a, B:260:0x057f, B:258:0x0577, B:261:0x0583, B:262:0x058d, B:264:0x0595, B:266:0x05a3, B:268:0x05b3, B:273:0x05be, B:274:0x05c1, B:276:0x05c9, B:277:0x05da, B:279:0x05e2, B:280:0x05ea, B:282:0x05f2, B:283:0x05fa, B:285:0x0602, B:286:0x060b, B:288:0x0613, B:290:0x0623, B:292:0x062d, B:294:0x0631, B:296:0x0641, B:298:0x0649, B:300:0x0655, B:301:0x0659, B:302:0x065e, B:305:0x0666, B:307:0x066e, B:309:0x067c, B:311:0x0682, B:312:0x068e, B:313:0x0692, B:315:0x0696, B:317:0x069d, B:319:0x06a5, B:320:0x06ad, B:322:0x06b5, B:336:0x06eb, B:337:0x06ee, B:346:0x0724, B:316:0x069a, B:308:0x0678, B:304:0x0663, B:142:0x03de, B:144:0x03e9, B:156:0x03fe, B:162:0x0408, B:170:0x0413, B:178:0x041e, B:186:0x0428, B:194:0x0435, B:202:0x0444, B:210:0x0455, B:216:0x046d, B:222:0x04c4, B:354:0x0738, B:355:0x073d), top: B:385:0x00b1 }] */
    /* JADX WARN: Code duplicated, block: B:266:0x05a3 A[Catch: Error -> 0x0146, Exception -> 0x05b8, TryCatch #7 {Exception -> 0x05b8, blocks: (B:264:0x0595, B:266:0x05a3, B:268:0x05b3, B:273:0x05be, B:274:0x05c1, B:276:0x05c9, B:277:0x05da, B:279:0x05e2, B:280:0x05ea, B:282:0x05f2, B:283:0x05fa, B:285:0x0602, B:286:0x060b, B:296:0x0641, B:298:0x0649, B:300:0x0655, B:301:0x0659, B:302:0x065e), top: B:380:0x0595 }] */
    /* JADX WARN: Code duplicated, block: B:268:0x05b3 A[Catch: Error -> 0x0146, Exception -> 0x05b8, TryCatch #7 {Exception -> 0x05b8, blocks: (B:264:0x0595, B:266:0x05a3, B:268:0x05b3, B:273:0x05be, B:274:0x05c1, B:276:0x05c9, B:277:0x05da, B:279:0x05e2, B:280:0x05ea, B:282:0x05f2, B:283:0x05fa, B:285:0x0602, B:286:0x060b, B:296:0x0641, B:298:0x0649, B:300:0x0655, B:301:0x0659, B:302:0x065e), top: B:380:0x0595 }] */
    /* JADX WARN: Code duplicated, block: B:271:0x05bb  */
    /* JADX WARN: Code duplicated, block: B:273:0x05be A[Catch: Error -> 0x0146, Exception -> 0x05b8, TryCatch #7 {Exception -> 0x05b8, blocks: (B:264:0x0595, B:266:0x05a3, B:268:0x05b3, B:273:0x05be, B:274:0x05c1, B:276:0x05c9, B:277:0x05da, B:279:0x05e2, B:280:0x05ea, B:282:0x05f2, B:283:0x05fa, B:285:0x0602, B:286:0x060b, B:296:0x0641, B:298:0x0649, B:300:0x0655, B:301:0x0659, B:302:0x065e), top: B:380:0x0595 }] */
    /* JADX WARN: Code duplicated, block: B:276:0x05c9 A[Catch: Error -> 0x0146, Exception -> 0x05b8, TryCatch #7 {Exception -> 0x05b8, blocks: (B:264:0x0595, B:266:0x05a3, B:268:0x05b3, B:273:0x05be, B:274:0x05c1, B:276:0x05c9, B:277:0x05da, B:279:0x05e2, B:280:0x05ea, B:282:0x05f2, B:283:0x05fa, B:285:0x0602, B:286:0x060b, B:296:0x0641, B:298:0x0649, B:300:0x0655, B:301:0x0659, B:302:0x065e), top: B:380:0x0595 }] */
    /* JADX WARN: Code duplicated, block: B:279:0x05e2 A[Catch: Error -> 0x0146, Exception -> 0x05b8, TryCatch #7 {Exception -> 0x05b8, blocks: (B:264:0x0595, B:266:0x05a3, B:268:0x05b3, B:273:0x05be, B:274:0x05c1, B:276:0x05c9, B:277:0x05da, B:279:0x05e2, B:280:0x05ea, B:282:0x05f2, B:283:0x05fa, B:285:0x0602, B:286:0x060b, B:296:0x0641, B:298:0x0649, B:300:0x0655, B:301:0x0659, B:302:0x065e), top: B:380:0x0595 }] */
    /* JADX WARN: Code duplicated, block: B:282:0x05f2 A[Catch: Error -> 0x0146, Exception -> 0x05b8, TryCatch #7 {Exception -> 0x05b8, blocks: (B:264:0x0595, B:266:0x05a3, B:268:0x05b3, B:273:0x05be, B:274:0x05c1, B:276:0x05c9, B:277:0x05da, B:279:0x05e2, B:280:0x05ea, B:282:0x05f2, B:283:0x05fa, B:285:0x0602, B:286:0x060b, B:296:0x0641, B:298:0x0649, B:300:0x0655, B:301:0x0659, B:302:0x065e), top: B:380:0x0595 }] */
    /* JADX WARN: Code duplicated, block: B:285:0x0602 A[Catch: Error -> 0x0146, Exception -> 0x05b8, TryCatch #7 {Exception -> 0x05b8, blocks: (B:264:0x0595, B:266:0x05a3, B:268:0x05b3, B:273:0x05be, B:274:0x05c1, B:276:0x05c9, B:277:0x05da, B:279:0x05e2, B:280:0x05ea, B:282:0x05f2, B:283:0x05fa, B:285:0x0602, B:286:0x060b, B:296:0x0641, B:298:0x0649, B:300:0x0655, B:301:0x0659, B:302:0x065e), top: B:380:0x0595 }] */
    /* JADX WARN: Code duplicated, block: B:290:0x0623 A[Catch: Error -> 0x0146, Exception -> 0x0641, TryCatch #10 {Error -> 0x0146, blocks: (B:7:0x00b1, B:8:0x00b3, B:11:0x00e8, B:13:0x013e, B:18:0x014e, B:20:0x0154, B:21:0x015b, B:23:0x0161, B:24:0x016d, B:25:0x0171, B:27:0x0175, B:28:0x017a, B:32:0x0183, B:34:0x01b2, B:35:0x01b9, B:37:0x01c1, B:38:0x01ce, B:40:0x01d6, B:41:0x01df, B:43:0x01e7, B:44:0x01f4, B:47:0x01fe, B:49:0x020c, B:51:0x0218, B:52:0x021b, B:53:0x021d, B:55:0x0225, B:56:0x0238, B:58:0x023e, B:60:0x025c, B:62:0x0267, B:64:0x026d, B:66:0x0276, B:67:0x0283, B:68:0x0285, B:70:0x028d, B:72:0x0299, B:73:0x029b, B:75:0x02a3, B:77:0x02b1, B:79:0x02b9, B:81:0x02c1, B:83:0x02c9, B:85:0x02d1, B:87:0x02d9, B:88:0x02e0, B:90:0x02e8, B:92:0x02f4, B:93:0x02f6, B:96:0x02fe, B:100:0x0309, B:102:0x0311, B:104:0x0319, B:106:0x0321, B:108:0x0329, B:110:0x0331, B:112:0x0339, B:114:0x0341, B:116:0x0349, B:118:0x0351, B:121:0x035c, B:123:0x0364, B:125:0x036f, B:127:0x0377, B:129:0x0382, B:131:0x038a, B:133:0x0395, B:135:0x039d, B:136:0x03a3, B:138:0x03ab, B:218:0x0480, B:223:0x04ca, B:225:0x04d2, B:227:0x04e0, B:230:0x04e8, B:232:0x04f0, B:234:0x04fc, B:235:0x0507, B:237:0x050f, B:239:0x051d, B:240:0x0520, B:242:0x0528, B:244:0x0536, B:245:0x0539, B:247:0x0541, B:249:0x054f, B:250:0x0552, B:252:0x055a, B:253:0x0562, B:255:0x056a, B:260:0x057f, B:258:0x0577, B:261:0x0583, B:262:0x058d, B:264:0x0595, B:266:0x05a3, B:268:0x05b3, B:273:0x05be, B:274:0x05c1, B:276:0x05c9, B:277:0x05da, B:279:0x05e2, B:280:0x05ea, B:282:0x05f2, B:283:0x05fa, B:285:0x0602, B:286:0x060b, B:288:0x0613, B:290:0x0623, B:292:0x062d, B:294:0x0631, B:296:0x0641, B:298:0x0649, B:300:0x0655, B:301:0x0659, B:302:0x065e, B:305:0x0666, B:307:0x066e, B:309:0x067c, B:311:0x0682, B:312:0x068e, B:313:0x0692, B:315:0x0696, B:317:0x069d, B:319:0x06a5, B:320:0x06ad, B:322:0x06b5, B:336:0x06eb, B:337:0x06ee, B:346:0x0724, B:316:0x069a, B:308:0x0678, B:304:0x0663, B:142:0x03de, B:144:0x03e9, B:156:0x03fe, B:162:0x0408, B:170:0x0413, B:178:0x041e, B:186:0x0428, B:194:0x0435, B:202:0x0444, B:210:0x0455, B:216:0x046d, B:222:0x04c4, B:354:0x0738, B:355:0x073d), top: B:385:0x00b1 }] */
    /* JADX WARN: Code duplicated, block: B:292:0x062d A[Catch: Error -> 0x0146, Exception -> 0x0641, TryCatch #10 {Error -> 0x0146, blocks: (B:7:0x00b1, B:8:0x00b3, B:11:0x00e8, B:13:0x013e, B:18:0x014e, B:20:0x0154, B:21:0x015b, B:23:0x0161, B:24:0x016d, B:25:0x0171, B:27:0x0175, B:28:0x017a, B:32:0x0183, B:34:0x01b2, B:35:0x01b9, B:37:0x01c1, B:38:0x01ce, B:40:0x01d6, B:41:0x01df, B:43:0x01e7, B:44:0x01f4, B:47:0x01fe, B:49:0x020c, B:51:0x0218, B:52:0x021b, B:53:0x021d, B:55:0x0225, B:56:0x0238, B:58:0x023e, B:60:0x025c, B:62:0x0267, B:64:0x026d, B:66:0x0276, B:67:0x0283, B:68:0x0285, B:70:0x028d, B:72:0x0299, B:73:0x029b, B:75:0x02a3, B:77:0x02b1, B:79:0x02b9, B:81:0x02c1, B:83:0x02c9, B:85:0x02d1, B:87:0x02d9, B:88:0x02e0, B:90:0x02e8, B:92:0x02f4, B:93:0x02f6, B:96:0x02fe, B:100:0x0309, B:102:0x0311, B:104:0x0319, B:106:0x0321, B:108:0x0329, B:110:0x0331, B:112:0x0339, B:114:0x0341, B:116:0x0349, B:118:0x0351, B:121:0x035c, B:123:0x0364, B:125:0x036f, B:127:0x0377, B:129:0x0382, B:131:0x038a, B:133:0x0395, B:135:0x039d, B:136:0x03a3, B:138:0x03ab, B:218:0x0480, B:223:0x04ca, B:225:0x04d2, B:227:0x04e0, B:230:0x04e8, B:232:0x04f0, B:234:0x04fc, B:235:0x0507, B:237:0x050f, B:239:0x051d, B:240:0x0520, B:242:0x0528, B:244:0x0536, B:245:0x0539, B:247:0x0541, B:249:0x054f, B:250:0x0552, B:252:0x055a, B:253:0x0562, B:255:0x056a, B:260:0x057f, B:258:0x0577, B:261:0x0583, B:262:0x058d, B:264:0x0595, B:266:0x05a3, B:268:0x05b3, B:273:0x05be, B:274:0x05c1, B:276:0x05c9, B:277:0x05da, B:279:0x05e2, B:280:0x05ea, B:282:0x05f2, B:283:0x05fa, B:285:0x0602, B:286:0x060b, B:288:0x0613, B:290:0x0623, B:292:0x062d, B:294:0x0631, B:296:0x0641, B:298:0x0649, B:300:0x0655, B:301:0x0659, B:302:0x065e, B:305:0x0666, B:307:0x066e, B:309:0x067c, B:311:0x0682, B:312:0x068e, B:313:0x0692, B:315:0x0696, B:317:0x069d, B:319:0x06a5, B:320:0x06ad, B:322:0x06b5, B:336:0x06eb, B:337:0x06ee, B:346:0x0724, B:316:0x069a, B:308:0x0678, B:304:0x0663, B:142:0x03de, B:144:0x03e9, B:156:0x03fe, B:162:0x0408, B:170:0x0413, B:178:0x041e, B:186:0x0428, B:194:0x0435, B:202:0x0444, B:210:0x0455, B:216:0x046d, B:222:0x04c4, B:354:0x0738, B:355:0x073d), top: B:385:0x00b1 }] */
    /* JADX WARN: Code duplicated, block: B:298:0x0649 A[Catch: Error -> 0x0146, Exception -> 0x05b8, TryCatch #7 {Exception -> 0x05b8, blocks: (B:264:0x0595, B:266:0x05a3, B:268:0x05b3, B:273:0x05be, B:274:0x05c1, B:276:0x05c9, B:277:0x05da, B:279:0x05e2, B:280:0x05ea, B:282:0x05f2, B:283:0x05fa, B:285:0x0602, B:286:0x060b, B:296:0x0641, B:298:0x0649, B:300:0x0655, B:301:0x0659, B:302:0x065e), top: B:380:0x0595 }] */
    /* JADX WARN: Code duplicated, block: B:300:0x0655 A[Catch: Error -> 0x0146, Exception -> 0x05b8, TryCatch #7 {Exception -> 0x05b8, blocks: (B:264:0x0595, B:266:0x05a3, B:268:0x05b3, B:273:0x05be, B:274:0x05c1, B:276:0x05c9, B:277:0x05da, B:279:0x05e2, B:280:0x05ea, B:282:0x05f2, B:283:0x05fa, B:285:0x0602, B:286:0x060b, B:296:0x0641, B:298:0x0649, B:300:0x0655, B:301:0x0659, B:302:0x065e), top: B:380:0x0595 }] */
    /* JADX WARN: Code duplicated, block: B:301:0x0659 A[Catch: Error -> 0x0146, Exception -> 0x05b8, TryCatch #7 {Exception -> 0x05b8, blocks: (B:264:0x0595, B:266:0x05a3, B:268:0x05b3, B:273:0x05be, B:274:0x05c1, B:276:0x05c9, B:277:0x05da, B:279:0x05e2, B:280:0x05ea, B:282:0x05f2, B:283:0x05fa, B:285:0x0602, B:286:0x060b, B:296:0x0641, B:298:0x0649, B:300:0x0655, B:301:0x0659, B:302:0x065e), top: B:380:0x0595 }] */
    /* JADX WARN: Code duplicated, block: B:302:0x065e A[Catch: Error -> 0x0146, Exception -> 0x05b8, TRY_LEAVE, TryCatch #7 {Exception -> 0x05b8, blocks: (B:264:0x0595, B:266:0x05a3, B:268:0x05b3, B:273:0x05be, B:274:0x05c1, B:276:0x05c9, B:277:0x05da, B:279:0x05e2, B:280:0x05ea, B:282:0x05f2, B:283:0x05fa, B:285:0x0602, B:286:0x060b, B:296:0x0641, B:298:0x0649, B:300:0x0655, B:301:0x0659, B:302:0x065e), top: B:380:0x0595 }] */
    /* JADX WARN: Code duplicated, block: B:307:0x066e A[Catch: Error -> 0x0146, Exception -> 0x04e4, TryCatch #10 {Error -> 0x0146, blocks: (B:7:0x00b1, B:8:0x00b3, B:11:0x00e8, B:13:0x013e, B:18:0x014e, B:20:0x0154, B:21:0x015b, B:23:0x0161, B:24:0x016d, B:25:0x0171, B:27:0x0175, B:28:0x017a, B:32:0x0183, B:34:0x01b2, B:35:0x01b9, B:37:0x01c1, B:38:0x01ce, B:40:0x01d6, B:41:0x01df, B:43:0x01e7, B:44:0x01f4, B:47:0x01fe, B:49:0x020c, B:51:0x0218, B:52:0x021b, B:53:0x021d, B:55:0x0225, B:56:0x0238, B:58:0x023e, B:60:0x025c, B:62:0x0267, B:64:0x026d, B:66:0x0276, B:67:0x0283, B:68:0x0285, B:70:0x028d, B:72:0x0299, B:73:0x029b, B:75:0x02a3, B:77:0x02b1, B:79:0x02b9, B:81:0x02c1, B:83:0x02c9, B:85:0x02d1, B:87:0x02d9, B:88:0x02e0, B:90:0x02e8, B:92:0x02f4, B:93:0x02f6, B:96:0x02fe, B:100:0x0309, B:102:0x0311, B:104:0x0319, B:106:0x0321, B:108:0x0329, B:110:0x0331, B:112:0x0339, B:114:0x0341, B:116:0x0349, B:118:0x0351, B:121:0x035c, B:123:0x0364, B:125:0x036f, B:127:0x0377, B:129:0x0382, B:131:0x038a, B:133:0x0395, B:135:0x039d, B:136:0x03a3, B:138:0x03ab, B:218:0x0480, B:223:0x04ca, B:225:0x04d2, B:227:0x04e0, B:230:0x04e8, B:232:0x04f0, B:234:0x04fc, B:235:0x0507, B:237:0x050f, B:239:0x051d, B:240:0x0520, B:242:0x0528, B:244:0x0536, B:245:0x0539, B:247:0x0541, B:249:0x054f, B:250:0x0552, B:252:0x055a, B:253:0x0562, B:255:0x056a, B:260:0x057f, B:258:0x0577, B:261:0x0583, B:262:0x058d, B:264:0x0595, B:266:0x05a3, B:268:0x05b3, B:273:0x05be, B:274:0x05c1, B:276:0x05c9, B:277:0x05da, B:279:0x05e2, B:280:0x05ea, B:282:0x05f2, B:283:0x05fa, B:285:0x0602, B:286:0x060b, B:288:0x0613, B:290:0x0623, B:292:0x062d, B:294:0x0631, B:296:0x0641, B:298:0x0649, B:300:0x0655, B:301:0x0659, B:302:0x065e, B:305:0x0666, B:307:0x066e, B:309:0x067c, B:311:0x0682, B:312:0x068e, B:313:0x0692, B:315:0x0696, B:317:0x069d, B:319:0x06a5, B:320:0x06ad, B:322:0x06b5, B:336:0x06eb, B:337:0x06ee, B:346:0x0724, B:316:0x069a, B:308:0x0678, B:304:0x0663, B:142:0x03de, B:144:0x03e9, B:156:0x03fe, B:162:0x0408, B:170:0x0413, B:178:0x041e, B:186:0x0428, B:194:0x0435, B:202:0x0444, B:210:0x0455, B:216:0x046d, B:222:0x04c4, B:354:0x0738, B:355:0x073d), top: B:385:0x00b1 }] */
    /* JADX WARN: Code duplicated, block: B:308:0x0678 A[Catch: Error -> 0x0146, Exception -> 0x04e4, TRY_LEAVE, TryCatch #10 {Error -> 0x0146, blocks: (B:7:0x00b1, B:8:0x00b3, B:11:0x00e8, B:13:0x013e, B:18:0x014e, B:20:0x0154, B:21:0x015b, B:23:0x0161, B:24:0x016d, B:25:0x0171, B:27:0x0175, B:28:0x017a, B:32:0x0183, B:34:0x01b2, B:35:0x01b9, B:37:0x01c1, B:38:0x01ce, B:40:0x01d6, B:41:0x01df, B:43:0x01e7, B:44:0x01f4, B:47:0x01fe, B:49:0x020c, B:51:0x0218, B:52:0x021b, B:53:0x021d, B:55:0x0225, B:56:0x0238, B:58:0x023e, B:60:0x025c, B:62:0x0267, B:64:0x026d, B:66:0x0276, B:67:0x0283, B:68:0x0285, B:70:0x028d, B:72:0x0299, B:73:0x029b, B:75:0x02a3, B:77:0x02b1, B:79:0x02b9, B:81:0x02c1, B:83:0x02c9, B:85:0x02d1, B:87:0x02d9, B:88:0x02e0, B:90:0x02e8, B:92:0x02f4, B:93:0x02f6, B:96:0x02fe, B:100:0x0309, B:102:0x0311, B:104:0x0319, B:106:0x0321, B:108:0x0329, B:110:0x0331, B:112:0x0339, B:114:0x0341, B:116:0x0349, B:118:0x0351, B:121:0x035c, B:123:0x0364, B:125:0x036f, B:127:0x0377, B:129:0x0382, B:131:0x038a, B:133:0x0395, B:135:0x039d, B:136:0x03a3, B:138:0x03ab, B:218:0x0480, B:223:0x04ca, B:225:0x04d2, B:227:0x04e0, B:230:0x04e8, B:232:0x04f0, B:234:0x04fc, B:235:0x0507, B:237:0x050f, B:239:0x051d, B:240:0x0520, B:242:0x0528, B:244:0x0536, B:245:0x0539, B:247:0x0541, B:249:0x054f, B:250:0x0552, B:252:0x055a, B:253:0x0562, B:255:0x056a, B:260:0x057f, B:258:0x0577, B:261:0x0583, B:262:0x058d, B:264:0x0595, B:266:0x05a3, B:268:0x05b3, B:273:0x05be, B:274:0x05c1, B:276:0x05c9, B:277:0x05da, B:279:0x05e2, B:280:0x05ea, B:282:0x05f2, B:283:0x05fa, B:285:0x0602, B:286:0x060b, B:288:0x0613, B:290:0x0623, B:292:0x062d, B:294:0x0631, B:296:0x0641, B:298:0x0649, B:300:0x0655, B:301:0x0659, B:302:0x065e, B:305:0x0666, B:307:0x066e, B:309:0x067c, B:311:0x0682, B:312:0x068e, B:313:0x0692, B:315:0x0696, B:317:0x069d, B:319:0x06a5, B:320:0x06ad, B:322:0x06b5, B:336:0x06eb, B:337:0x06ee, B:346:0x0724, B:316:0x069a, B:308:0x0678, B:304:0x0663, B:142:0x03de, B:144:0x03e9, B:156:0x03fe, B:162:0x0408, B:170:0x0413, B:178:0x041e, B:186:0x0428, B:194:0x0435, B:202:0x0444, B:210:0x0455, B:216:0x046d, B:222:0x04c4, B:354:0x0738, B:355:0x073d), top: B:385:0x00b1 }] */
    /* JADX WARN: Code duplicated, block: B:311:0x0682 A[Catch: Error -> 0x0146, Exception -> 0x0692, TryCatch #10 {Error -> 0x0146, blocks: (B:7:0x00b1, B:8:0x00b3, B:11:0x00e8, B:13:0x013e, B:18:0x014e, B:20:0x0154, B:21:0x015b, B:23:0x0161, B:24:0x016d, B:25:0x0171, B:27:0x0175, B:28:0x017a, B:32:0x0183, B:34:0x01b2, B:35:0x01b9, B:37:0x01c1, B:38:0x01ce, B:40:0x01d6, B:41:0x01df, B:43:0x01e7, B:44:0x01f4, B:47:0x01fe, B:49:0x020c, B:51:0x0218, B:52:0x021b, B:53:0x021d, B:55:0x0225, B:56:0x0238, B:58:0x023e, B:60:0x025c, B:62:0x0267, B:64:0x026d, B:66:0x0276, B:67:0x0283, B:68:0x0285, B:70:0x028d, B:72:0x0299, B:73:0x029b, B:75:0x02a3, B:77:0x02b1, B:79:0x02b9, B:81:0x02c1, B:83:0x02c9, B:85:0x02d1, B:87:0x02d9, B:88:0x02e0, B:90:0x02e8, B:92:0x02f4, B:93:0x02f6, B:96:0x02fe, B:100:0x0309, B:102:0x0311, B:104:0x0319, B:106:0x0321, B:108:0x0329, B:110:0x0331, B:112:0x0339, B:114:0x0341, B:116:0x0349, B:118:0x0351, B:121:0x035c, B:123:0x0364, B:125:0x036f, B:127:0x0377, B:129:0x0382, B:131:0x038a, B:133:0x0395, B:135:0x039d, B:136:0x03a3, B:138:0x03ab, B:218:0x0480, B:223:0x04ca, B:225:0x04d2, B:227:0x04e0, B:230:0x04e8, B:232:0x04f0, B:234:0x04fc, B:235:0x0507, B:237:0x050f, B:239:0x051d, B:240:0x0520, B:242:0x0528, B:244:0x0536, B:245:0x0539, B:247:0x0541, B:249:0x054f, B:250:0x0552, B:252:0x055a, B:253:0x0562, B:255:0x056a, B:260:0x057f, B:258:0x0577, B:261:0x0583, B:262:0x058d, B:264:0x0595, B:266:0x05a3, B:268:0x05b3, B:273:0x05be, B:274:0x05c1, B:276:0x05c9, B:277:0x05da, B:279:0x05e2, B:280:0x05ea, B:282:0x05f2, B:283:0x05fa, B:285:0x0602, B:286:0x060b, B:288:0x0613, B:290:0x0623, B:292:0x062d, B:294:0x0631, B:296:0x0641, B:298:0x0649, B:300:0x0655, B:301:0x0659, B:302:0x065e, B:305:0x0666, B:307:0x066e, B:309:0x067c, B:311:0x0682, B:312:0x068e, B:313:0x0692, B:315:0x0696, B:317:0x069d, B:319:0x06a5, B:320:0x06ad, B:322:0x06b5, B:336:0x06eb, B:337:0x06ee, B:346:0x0724, B:316:0x069a, B:308:0x0678, B:304:0x0663, B:142:0x03de, B:144:0x03e9, B:156:0x03fe, B:162:0x0408, B:170:0x0413, B:178:0x041e, B:186:0x0428, B:194:0x0435, B:202:0x0444, B:210:0x0455, B:216:0x046d, B:222:0x04c4, B:354:0x0738, B:355:0x073d), top: B:385:0x00b1 }] */
    /* JADX WARN: Code duplicated, block: B:312:0x068e A[Catch: Error -> 0x0146, Exception -> 0x0692, TRY_LEAVE, TryCatch #10 {Error -> 0x0146, blocks: (B:7:0x00b1, B:8:0x00b3, B:11:0x00e8, B:13:0x013e, B:18:0x014e, B:20:0x0154, B:21:0x015b, B:23:0x0161, B:24:0x016d, B:25:0x0171, B:27:0x0175, B:28:0x017a, B:32:0x0183, B:34:0x01b2, B:35:0x01b9, B:37:0x01c1, B:38:0x01ce, B:40:0x01d6, B:41:0x01df, B:43:0x01e7, B:44:0x01f4, B:47:0x01fe, B:49:0x020c, B:51:0x0218, B:52:0x021b, B:53:0x021d, B:55:0x0225, B:56:0x0238, B:58:0x023e, B:60:0x025c, B:62:0x0267, B:64:0x026d, B:66:0x0276, B:67:0x0283, B:68:0x0285, B:70:0x028d, B:72:0x0299, B:73:0x029b, B:75:0x02a3, B:77:0x02b1, B:79:0x02b9, B:81:0x02c1, B:83:0x02c9, B:85:0x02d1, B:87:0x02d9, B:88:0x02e0, B:90:0x02e8, B:92:0x02f4, B:93:0x02f6, B:96:0x02fe, B:100:0x0309, B:102:0x0311, B:104:0x0319, B:106:0x0321, B:108:0x0329, B:110:0x0331, B:112:0x0339, B:114:0x0341, B:116:0x0349, B:118:0x0351, B:121:0x035c, B:123:0x0364, B:125:0x036f, B:127:0x0377, B:129:0x0382, B:131:0x038a, B:133:0x0395, B:135:0x039d, B:136:0x03a3, B:138:0x03ab, B:218:0x0480, B:223:0x04ca, B:225:0x04d2, B:227:0x04e0, B:230:0x04e8, B:232:0x04f0, B:234:0x04fc, B:235:0x0507, B:237:0x050f, B:239:0x051d, B:240:0x0520, B:242:0x0528, B:244:0x0536, B:245:0x0539, B:247:0x0541, B:249:0x054f, B:250:0x0552, B:252:0x055a, B:253:0x0562, B:255:0x056a, B:260:0x057f, B:258:0x0577, B:261:0x0583, B:262:0x058d, B:264:0x0595, B:266:0x05a3, B:268:0x05b3, B:273:0x05be, B:274:0x05c1, B:276:0x05c9, B:277:0x05da, B:279:0x05e2, B:280:0x05ea, B:282:0x05f2, B:283:0x05fa, B:285:0x0602, B:286:0x060b, B:288:0x0613, B:290:0x0623, B:292:0x062d, B:294:0x0631, B:296:0x0641, B:298:0x0649, B:300:0x0655, B:301:0x0659, B:302:0x065e, B:305:0x0666, B:307:0x066e, B:309:0x067c, B:311:0x0682, B:312:0x068e, B:313:0x0692, B:315:0x0696, B:317:0x069d, B:319:0x06a5, B:320:0x06ad, B:322:0x06b5, B:336:0x06eb, B:337:0x06ee, B:346:0x0724, B:316:0x069a, B:308:0x0678, B:304:0x0663, B:142:0x03de, B:144:0x03e9, B:156:0x03fe, B:162:0x0408, B:170:0x0413, B:178:0x041e, B:186:0x0428, B:194:0x0435, B:202:0x0444, B:210:0x0455, B:216:0x046d, B:222:0x04c4, B:354:0x0738, B:355:0x073d), top: B:385:0x00b1 }] */
    /* JADX WARN: Code duplicated, block: B:315:0x0696 A[Catch: Error -> 0x0146, Exception -> 0x04e4, TryCatch #10 {Error -> 0x0146, blocks: (B:7:0x00b1, B:8:0x00b3, B:11:0x00e8, B:13:0x013e, B:18:0x014e, B:20:0x0154, B:21:0x015b, B:23:0x0161, B:24:0x016d, B:25:0x0171, B:27:0x0175, B:28:0x017a, B:32:0x0183, B:34:0x01b2, B:35:0x01b9, B:37:0x01c1, B:38:0x01ce, B:40:0x01d6, B:41:0x01df, B:43:0x01e7, B:44:0x01f4, B:47:0x01fe, B:49:0x020c, B:51:0x0218, B:52:0x021b, B:53:0x021d, B:55:0x0225, B:56:0x0238, B:58:0x023e, B:60:0x025c, B:62:0x0267, B:64:0x026d, B:66:0x0276, B:67:0x0283, B:68:0x0285, B:70:0x028d, B:72:0x0299, B:73:0x029b, B:75:0x02a3, B:77:0x02b1, B:79:0x02b9, B:81:0x02c1, B:83:0x02c9, B:85:0x02d1, B:87:0x02d9, B:88:0x02e0, B:90:0x02e8, B:92:0x02f4, B:93:0x02f6, B:96:0x02fe, B:100:0x0309, B:102:0x0311, B:104:0x0319, B:106:0x0321, B:108:0x0329, B:110:0x0331, B:112:0x0339, B:114:0x0341, B:116:0x0349, B:118:0x0351, B:121:0x035c, B:123:0x0364, B:125:0x036f, B:127:0x0377, B:129:0x0382, B:131:0x038a, B:133:0x0395, B:135:0x039d, B:136:0x03a3, B:138:0x03ab, B:218:0x0480, B:223:0x04ca, B:225:0x04d2, B:227:0x04e0, B:230:0x04e8, B:232:0x04f0, B:234:0x04fc, B:235:0x0507, B:237:0x050f, B:239:0x051d, B:240:0x0520, B:242:0x0528, B:244:0x0536, B:245:0x0539, B:247:0x0541, B:249:0x054f, B:250:0x0552, B:252:0x055a, B:253:0x0562, B:255:0x056a, B:260:0x057f, B:258:0x0577, B:261:0x0583, B:262:0x058d, B:264:0x0595, B:266:0x05a3, B:268:0x05b3, B:273:0x05be, B:274:0x05c1, B:276:0x05c9, B:277:0x05da, B:279:0x05e2, B:280:0x05ea, B:282:0x05f2, B:283:0x05fa, B:285:0x0602, B:286:0x060b, B:288:0x0613, B:290:0x0623, B:292:0x062d, B:294:0x0631, B:296:0x0641, B:298:0x0649, B:300:0x0655, B:301:0x0659, B:302:0x065e, B:305:0x0666, B:307:0x066e, B:309:0x067c, B:311:0x0682, B:312:0x068e, B:313:0x0692, B:315:0x0696, B:317:0x069d, B:319:0x06a5, B:320:0x06ad, B:322:0x06b5, B:336:0x06eb, B:337:0x06ee, B:346:0x0724, B:316:0x069a, B:308:0x0678, B:304:0x0663, B:142:0x03de, B:144:0x03e9, B:156:0x03fe, B:162:0x0408, B:170:0x0413, B:178:0x041e, B:186:0x0428, B:194:0x0435, B:202:0x0444, B:210:0x0455, B:216:0x046d, B:222:0x04c4, B:354:0x0738, B:355:0x073d), top: B:385:0x00b1 }] */
    /* JADX WARN: Code duplicated, block: B:316:0x069a A[Catch: Error -> 0x0146, Exception -> 0x04e4, TryCatch #10 {Error -> 0x0146, blocks: (B:7:0x00b1, B:8:0x00b3, B:11:0x00e8, B:13:0x013e, B:18:0x014e, B:20:0x0154, B:21:0x015b, B:23:0x0161, B:24:0x016d, B:25:0x0171, B:27:0x0175, B:28:0x017a, B:32:0x0183, B:34:0x01b2, B:35:0x01b9, B:37:0x01c1, B:38:0x01ce, B:40:0x01d6, B:41:0x01df, B:43:0x01e7, B:44:0x01f4, B:47:0x01fe, B:49:0x020c, B:51:0x0218, B:52:0x021b, B:53:0x021d, B:55:0x0225, B:56:0x0238, B:58:0x023e, B:60:0x025c, B:62:0x0267, B:64:0x026d, B:66:0x0276, B:67:0x0283, B:68:0x0285, B:70:0x028d, B:72:0x0299, B:73:0x029b, B:75:0x02a3, B:77:0x02b1, B:79:0x02b9, B:81:0x02c1, B:83:0x02c9, B:85:0x02d1, B:87:0x02d9, B:88:0x02e0, B:90:0x02e8, B:92:0x02f4, B:93:0x02f6, B:96:0x02fe, B:100:0x0309, B:102:0x0311, B:104:0x0319, B:106:0x0321, B:108:0x0329, B:110:0x0331, B:112:0x0339, B:114:0x0341, B:116:0x0349, B:118:0x0351, B:121:0x035c, B:123:0x0364, B:125:0x036f, B:127:0x0377, B:129:0x0382, B:131:0x038a, B:133:0x0395, B:135:0x039d, B:136:0x03a3, B:138:0x03ab, B:218:0x0480, B:223:0x04ca, B:225:0x04d2, B:227:0x04e0, B:230:0x04e8, B:232:0x04f0, B:234:0x04fc, B:235:0x0507, B:237:0x050f, B:239:0x051d, B:240:0x0520, B:242:0x0528, B:244:0x0536, B:245:0x0539, B:247:0x0541, B:249:0x054f, B:250:0x0552, B:252:0x055a, B:253:0x0562, B:255:0x056a, B:260:0x057f, B:258:0x0577, B:261:0x0583, B:262:0x058d, B:264:0x0595, B:266:0x05a3, B:268:0x05b3, B:273:0x05be, B:274:0x05c1, B:276:0x05c9, B:277:0x05da, B:279:0x05e2, B:280:0x05ea, B:282:0x05f2, B:283:0x05fa, B:285:0x0602, B:286:0x060b, B:288:0x0613, B:290:0x0623, B:292:0x062d, B:294:0x0631, B:296:0x0641, B:298:0x0649, B:300:0x0655, B:301:0x0659, B:302:0x065e, B:305:0x0666, B:307:0x066e, B:309:0x067c, B:311:0x0682, B:312:0x068e, B:313:0x0692, B:315:0x0696, B:317:0x069d, B:319:0x06a5, B:320:0x06ad, B:322:0x06b5, B:336:0x06eb, B:337:0x06ee, B:346:0x0724, B:316:0x069a, B:308:0x0678, B:304:0x0663, B:142:0x03de, B:144:0x03e9, B:156:0x03fe, B:162:0x0408, B:170:0x0413, B:178:0x041e, B:186:0x0428, B:194:0x0435, B:202:0x0444, B:210:0x0455, B:216:0x046d, B:222:0x04c4, B:354:0x0738, B:355:0x073d), top: B:385:0x00b1 }] */
    /* JADX WARN: Code duplicated, block: B:319:0x06a5 A[Catch: Error -> 0x0146, Exception -> 0x04e4, TryCatch #10 {Error -> 0x0146, blocks: (B:7:0x00b1, B:8:0x00b3, B:11:0x00e8, B:13:0x013e, B:18:0x014e, B:20:0x0154, B:21:0x015b, B:23:0x0161, B:24:0x016d, B:25:0x0171, B:27:0x0175, B:28:0x017a, B:32:0x0183, B:34:0x01b2, B:35:0x01b9, B:37:0x01c1, B:38:0x01ce, B:40:0x01d6, B:41:0x01df, B:43:0x01e7, B:44:0x01f4, B:47:0x01fe, B:49:0x020c, B:51:0x0218, B:52:0x021b, B:53:0x021d, B:55:0x0225, B:56:0x0238, B:58:0x023e, B:60:0x025c, B:62:0x0267, B:64:0x026d, B:66:0x0276, B:67:0x0283, B:68:0x0285, B:70:0x028d, B:72:0x0299, B:73:0x029b, B:75:0x02a3, B:77:0x02b1, B:79:0x02b9, B:81:0x02c1, B:83:0x02c9, B:85:0x02d1, B:87:0x02d9, B:88:0x02e0, B:90:0x02e8, B:92:0x02f4, B:93:0x02f6, B:96:0x02fe, B:100:0x0309, B:102:0x0311, B:104:0x0319, B:106:0x0321, B:108:0x0329, B:110:0x0331, B:112:0x0339, B:114:0x0341, B:116:0x0349, B:118:0x0351, B:121:0x035c, B:123:0x0364, B:125:0x036f, B:127:0x0377, B:129:0x0382, B:131:0x038a, B:133:0x0395, B:135:0x039d, B:136:0x03a3, B:138:0x03ab, B:218:0x0480, B:223:0x04ca, B:225:0x04d2, B:227:0x04e0, B:230:0x04e8, B:232:0x04f0, B:234:0x04fc, B:235:0x0507, B:237:0x050f, B:239:0x051d, B:240:0x0520, B:242:0x0528, B:244:0x0536, B:245:0x0539, B:247:0x0541, B:249:0x054f, B:250:0x0552, B:252:0x055a, B:253:0x0562, B:255:0x056a, B:260:0x057f, B:258:0x0577, B:261:0x0583, B:262:0x058d, B:264:0x0595, B:266:0x05a3, B:268:0x05b3, B:273:0x05be, B:274:0x05c1, B:276:0x05c9, B:277:0x05da, B:279:0x05e2, B:280:0x05ea, B:282:0x05f2, B:283:0x05fa, B:285:0x0602, B:286:0x060b, B:288:0x0613, B:290:0x0623, B:292:0x062d, B:294:0x0631, B:296:0x0641, B:298:0x0649, B:300:0x0655, B:301:0x0659, B:302:0x065e, B:305:0x0666, B:307:0x066e, B:309:0x067c, B:311:0x0682, B:312:0x068e, B:313:0x0692, B:315:0x0696, B:317:0x069d, B:319:0x06a5, B:320:0x06ad, B:322:0x06b5, B:336:0x06eb, B:337:0x06ee, B:346:0x0724, B:316:0x069a, B:308:0x0678, B:304:0x0663, B:142:0x03de, B:144:0x03e9, B:156:0x03fe, B:162:0x0408, B:170:0x0413, B:178:0x041e, B:186:0x0428, B:194:0x0435, B:202:0x0444, B:210:0x0455, B:216:0x046d, B:222:0x04c4, B:354:0x0738, B:355:0x073d), top: B:385:0x00b1 }] */
    /* JADX WARN: Code duplicated, block: B:322:0x06b5 A[Catch: Error -> 0x0146, Exception -> 0x04e4, TRY_LEAVE, TryCatch #10 {Error -> 0x0146, blocks: (B:7:0x00b1, B:8:0x00b3, B:11:0x00e8, B:13:0x013e, B:18:0x014e, B:20:0x0154, B:21:0x015b, B:23:0x0161, B:24:0x016d, B:25:0x0171, B:27:0x0175, B:28:0x017a, B:32:0x0183, B:34:0x01b2, B:35:0x01b9, B:37:0x01c1, B:38:0x01ce, B:40:0x01d6, B:41:0x01df, B:43:0x01e7, B:44:0x01f4, B:47:0x01fe, B:49:0x020c, B:51:0x0218, B:52:0x021b, B:53:0x021d, B:55:0x0225, B:56:0x0238, B:58:0x023e, B:60:0x025c, B:62:0x0267, B:64:0x026d, B:66:0x0276, B:67:0x0283, B:68:0x0285, B:70:0x028d, B:72:0x0299, B:73:0x029b, B:75:0x02a3, B:77:0x02b1, B:79:0x02b9, B:81:0x02c1, B:83:0x02c9, B:85:0x02d1, B:87:0x02d9, B:88:0x02e0, B:90:0x02e8, B:92:0x02f4, B:93:0x02f6, B:96:0x02fe, B:100:0x0309, B:102:0x0311, B:104:0x0319, B:106:0x0321, B:108:0x0329, B:110:0x0331, B:112:0x0339, B:114:0x0341, B:116:0x0349, B:118:0x0351, B:121:0x035c, B:123:0x0364, B:125:0x036f, B:127:0x0377, B:129:0x0382, B:131:0x038a, B:133:0x0395, B:135:0x039d, B:136:0x03a3, B:138:0x03ab, B:218:0x0480, B:223:0x04ca, B:225:0x04d2, B:227:0x04e0, B:230:0x04e8, B:232:0x04f0, B:234:0x04fc, B:235:0x0507, B:237:0x050f, B:239:0x051d, B:240:0x0520, B:242:0x0528, B:244:0x0536, B:245:0x0539, B:247:0x0541, B:249:0x054f, B:250:0x0552, B:252:0x055a, B:253:0x0562, B:255:0x056a, B:260:0x057f, B:258:0x0577, B:261:0x0583, B:262:0x058d, B:264:0x0595, B:266:0x05a3, B:268:0x05b3, B:273:0x05be, B:274:0x05c1, B:276:0x05c9, B:277:0x05da, B:279:0x05e2, B:280:0x05ea, B:282:0x05f2, B:283:0x05fa, B:285:0x0602, B:286:0x060b, B:288:0x0613, B:290:0x0623, B:292:0x062d, B:294:0x0631, B:296:0x0641, B:298:0x0649, B:300:0x0655, B:301:0x0659, B:302:0x065e, B:305:0x0666, B:307:0x066e, B:309:0x067c, B:311:0x0682, B:312:0x068e, B:313:0x0692, B:315:0x0696, B:317:0x069d, B:319:0x06a5, B:320:0x06ad, B:322:0x06b5, B:336:0x06eb, B:337:0x06ee, B:346:0x0724, B:316:0x069a, B:308:0x0678, B:304:0x0663, B:142:0x03de, B:144:0x03e9, B:156:0x03fe, B:162:0x0408, B:170:0x0413, B:178:0x041e, B:186:0x0428, B:194:0x0435, B:202:0x0444, B:210:0x0455, B:216:0x046d, B:222:0x04c4, B:354:0x0738, B:355:0x073d), top: B:385:0x00b1 }] */
    /* JADX WARN: Code duplicated, block: B:327:0x06c5 A[Catch: all -> 0x06ea, TryCatch #9 {all -> 0x06ea, blocks: (B:325:0x06bf, B:327:0x06c5, B:329:0x06cb, B:331:0x06cf, B:333:0x06e7), top: B:383:0x06bf }] */
    /* JADX WARN: Code duplicated, block: B:333:0x06e7 A[Catch: all -> 0x06ea, TRY_LEAVE, TryCatch #9 {all -> 0x06ea, blocks: (B:325:0x06bf, B:327:0x06c5, B:329:0x06cb, B:331:0x06cf, B:333:0x06e7), top: B:383:0x06bf }] */
    /* JADX WARN: Code duplicated, block: B:341:0x0704 A[Catch: all -> 0x0722, TryCatch #0 {all -> 0x0722, blocks: (B:339:0x06f6, B:341:0x0704, B:343:0x070c), top: B:367:0x06f6 }] */
    /* JADX WARN: Code duplicated, block: B:343:0x070c A[Catch: all -> 0x0722, TRY_LEAVE, TryCatch #0 {all -> 0x0722, blocks: (B:339:0x06f6, B:341:0x0704, B:343:0x070c), top: B:367:0x06f6 }] */
    /* JADX WARN: Code duplicated, block: B:367:0x06f6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:380:0x0595 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:400:0x0613 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:407:0x063e A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:410:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:411:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:412:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r2v124 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3, types: [boolean, int] */
    public BDLocation(String str) throws JSONException {
        boolean z10;
        ?? r3;
        boolean z11;
        JSONObject jSONObject;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        String string;
        String str11;
        String str12;
        boolean z12;
        String str13;
        String string2;
        JSONObject jSONObject2;
        int i3;
        String[] strArrSplit;
        int iOptInt;
        int iIntValue;
        JSONObject jSONObject3;
        String str14;
        String str15;
        String string3;
        String[] strArrSplit2;
        int iIntValue2;
        String string4;
        String string5;
        String string6;
        String string7;
        String string8;
        String string9;
        this.f16051a = 0;
        this.f16055b = null;
        this.c = Double.MIN_VALUE;
        this.f16056d = Double.MIN_VALUE;
        this.f16057e = false;
        this.f16058f = Double.MIN_VALUE;
        this.f16059g = false;
        this.f16060h = CropImageView.DEFAULT_ASPECT_RATIO;
        this.f16061i = false;
        this.j = CropImageView.DEFAULT_ASPECT_RATIO;
        this.f16062l = CropImageView.DEFAULT_ASPECT_RATIO;
        this.f16063m = -1;
        this.f16064n = CropImageView.DEFAULT_ASPECT_RATIO;
        this.f16065o = false;
        this.f16066p = -1;
        this.f16067q = -1.0f;
        this.f16068r = null;
        this.f16069s = false;
        this.f16070t = null;
        this.f16071u = null;
        this.f16072v = null;
        this.w = null;
        this.x = false;
        this.f16073y = new Address.Builder().build();
        this.f16074z = null;
        this.f16026A = null;
        this.f16027B = null;
        this.f16029D = false;
        this.f16030E = 0;
        this.f16031F = 1;
        this.f16032G = null;
        this.f16034I = "";
        this.f16035J = -1;
        this.f16036K = 0;
        this.f16037L = 2;
        this.f16038M = 0;
        this.f16039N = null;
        this.f16040O = null;
        this.f16041P = null;
        this.f16042Q = -1;
        this.f16043R = null;
        this.f16044S = null;
        this.f16045T = null;
        this.f16046U = null;
        this.V = new Bundle();
        this.f16047W = 0;
        this.f16048X = 0;
        this.f16049Y = 0L;
        this.f16050Z = null;
        this.aa = null;
        this.f16052ab = Double.MIN_VALUE;
        this.ac = Double.MIN_VALUE;
        this.f16053ad = false;
        this.f16054ae = null;
        this.af = -1.0f;
        this.ag = -1.0d;
        this.ah = 0;
        this.ai = -1;
        this.ak = null;
        this.al = null;
        this.am = -1L;
        if (str == null || str.equals("")) {
            return;
        }
        try {
            try {
                try {
                    JSONObject jSONObject4 = new JSONObject(str);
                    JSONObject jSONObject5 = jSONObject4.getJSONObject("result");
                    int i10 = Integer.parseInt(jSONObject5.getString(j.ai));
                    setLocType(i10);
                    setTime(jSONObject5.getString("time"));
                    String str16 = "x";
                    String str17 = "y";
                    try {
                        if (i10 == 61) {
                            JSONObject jSONObject6 = jSONObject4.getJSONObject("content");
                            JSONObject jSONObject7 = jSONObject6.getJSONObject("point");
                            setLatitude(Double.parseDouble(jSONObject7.getString("y")));
                            setLongitude(Double.parseDouble(jSONObject7.getString("x")));
                            setRadius(Float.parseFloat(jSONObject6.getString("radius")));
                            setSpeed(Float.parseFloat(jSONObject6.getString("s")));
                            setDirection(Float.parseFloat(jSONObject6.getString(LinkFormat.DOMAIN)));
                            setSatelliteNumber(Integer.parseInt(jSONObject6.getString("n")));
                            if (jSONObject6.has("is_mock")) {
                                setMockGpsStrategy(jSONObject6.getInt("is_mock"));
                            }
                            if (jSONObject6.has(LinkFormat.HOST)) {
                                try {
                                    setAltitude(jSONObject6.getDouble(LinkFormat.HOST));
                                } catch (Exception unused) {
                                }
                            }
                            try {
                                if (jSONObject6.has("in_cn")) {
                                    setLocationWhere(Integer.parseInt(jSONObject6.getString("in_cn")));
                                } else {
                                    setLocationWhere(1);
                                }
                            } catch (Exception unused2) {
                            }
                            if (this.f16031F == 0) {
                                setCoorType("wgs84");
                                return;
                            } else {
                                setCoorType("gcj02");
                                return;
                            }
                        }
                        if (i10 == 161) {
                            JSONObject jSONObject8 = jSONObject4.getJSONObject("content");
                            JSONObject jSONObject9 = jSONObject8.getJSONObject("point");
                            setLatitude(Double.parseDouble(jSONObject9.getString("y")));
                            setLongitude(Double.parseDouble(jSONObject9.getString("x")));
                            setRadius(Float.parseFloat(jSONObject8.getString("radius")));
                            if (jSONObject8.has(j.f24309Z)) {
                                setTraffic(jSONObject8.getString(j.f24309Z));
                            }
                            if (jSONObject8.has("traffic_prop")) {
                                setTrafficConfidence(Float.parseFloat(jSONObject8.optString("traffic_prop")));
                            }
                            if (jSONObject8.has("is_station")) {
                                setIsTrafficStation(jSONObject8.optInt("is_station"));
                            }
                            if (jSONObject8.has("traffic_skip_prop")) {
                                setTrafficSkipProb(Float.parseFloat(jSONObject8.optString("traffic_skip_prop")));
                            }
                            if (jSONObject8.has("sema")) {
                                JSONObject jSONObject10 = jSONObject8.getJSONObject("sema");
                                if (jSONObject10.has("aptag")) {
                                    String string10 = jSONObject10.getString("aptag");
                                    if (!TextUtils.isEmpty(string10)) {
                                        this.f16071u = string10;
                                    } else {
                                        this.f16071u = "";
                                    }
                                }
                                if (jSONObject10.has("aptagd")) {
                                    JSONArray jSONArray = jSONObject10.getJSONObject("aptagd").getJSONArray("pois");
                                    ArrayList arrayList = new ArrayList();
                                    for (int i11 = 0; i11 < jSONArray.length(); i11++) {
                                        JSONObject jSONObject11 = jSONArray.getJSONObject(i11);
                                        arrayList.add(new Poi(jSONObject11.getString(MapBundleKey.MapObjKey.OBJ_SS_ARROW_PANOID), jSONObject11.getString("pname"), jSONObject11.getDouble(az.ay), jSONObject11.has("tags") ? jSONObject11.getString("tags") : "", jSONObject11.has("addr") ? jSONObject11.getString("addr") : ""));
                                    }
                                    this.f16043R = arrayList;
                                }
                                if (jSONObject10.has("poiregion")) {
                                    String string11 = jSONObject10.getString("poiregion");
                                    if (!TextUtils.isEmpty(string11)) {
                                        this.f16072v = string11;
                                    }
                                }
                                if (jSONObject10.has("poi_regions")) {
                                    JSONObject jSONObject12 = jSONObject10.getJSONObject("poi_regions");
                                    this.f16054ae = new PoiRegion(jSONObject12.has("direction_desc") ? jSONObject12.getString("direction_desc") : "", jSONObject12.has("name") ? jSONObject12.getString("name") : "", jSONObject12.has("tag") ? jSONObject12.getString("tag") : "");
                                }
                                if (jSONObject10.has("regular")) {
                                    String string12 = jSONObject10.getString("regular");
                                    if (!TextUtils.isEmpty(string12)) {
                                        this.w = string12;
                                    }
                                }
                            }
                            if (jSONObject8.has("addr")) {
                                try {
                                    jSONObject = jSONObject8.getJSONObject("addr");
                                    z11 = true;
                                } catch (Exception unused3) {
                                    z11 = false;
                                    jSONObject = null;
                                }
                                if (jSONObject != null) {
                                    String string13 = jSONObject.has("city") ? jSONObject.getString("city") : "";
                                    String string14 = jSONObject.has("city_code") ? jSONObject.getString("city_code") : "";
                                    string = jSONObject.has(az.f24035O) ? jSONObject.getString(az.f24035O) : "";
                                    String string15 = jSONObject.has("country_code") ? jSONObject.getString("country_code") : "";
                                    String string16 = jSONObject.has("province") ? jSONObject.getString("province") : "";
                                    String str18 = string13;
                                    String string17 = jSONObject.has("district") ? jSONObject.getString("district") : "";
                                    String string18 = jSONObject.has("street") ? jSONObject.getString("street") : "";
                                    String string19 = jSONObject.has("street_number") ? jSONObject.getString("street_number") : "";
                                    String string20 = jSONObject.has("adcode") ? jSONObject.getString("adcode") : "";
                                    if (jSONObject.has("town")) {
                                        string2 = jSONObject.getString("town");
                                        str11 = string15;
                                        str5 = string17;
                                        str16 = "x";
                                        String str19 = string18;
                                        z12 = z11;
                                        str2 = string16;
                                        str7 = string14;
                                        str3 = str19;
                                        str10 = str18;
                                        str17 = "y";
                                        str12 = string20;
                                        str6 = string19;
                                    } else {
                                        String str20 = string18;
                                        z12 = z11;
                                        str2 = string16;
                                        str7 = string14;
                                        str3 = str20;
                                        str10 = str18;
                                        str11 = string15;
                                        str12 = string20;
                                        str5 = string17;
                                        str6 = string19;
                                        string2 = null;
                                    }
                                } else {
                                    try {
                                        String[] strArrSplit3 = jSONObject8.getString("addr").split(",");
                                        int length = strArrSplit3.length;
                                        str2 = length > 0 ? strArrSplit3[0] : null;
                                        if (length > 1) {
                                            try {
                                                str4 = strArrSplit3[1];
                                            } catch (Exception e10) {
                                                e = e10;
                                                str3 = null;
                                                str4 = null;
                                                str5 = null;
                                                str6 = null;
                                                str7 = null;
                                                str8 = null;
                                                str9 = null;
                                                e.printStackTrace();
                                                str10 = str4;
                                                string = str8;
                                                str11 = str9;
                                                str12 = null;
                                                z12 = false;
                                                string2 = null;
                                                if (z12) {
                                                    this.f16073y = new Address.Builder().country(string).countryCode(str11).province(str2).city(str10).cityCode(str7).district(str5).street(str3).streetNumber(str6).adcode(str12).town(string2).build();
                                                    this.f16069s = true;
                                                }
                                                if (jSONObject8.has("floor")) {
                                                    string9 = jSONObject8.getString("floor");
                                                    this.f16074z = string9;
                                                    if (TextUtils.isEmpty(string9)) {
                                                        this.f16074z = null;
                                                    }
                                                }
                                                if (jSONObject8.has("indoor")) {
                                                    string8 = jSONObject8.getString("indoor");
                                                    if (!TextUtils.isEmpty(string8)) {
                                                        setUserIndoorState(Integer.valueOf(string8).intValue());
                                                    }
                                                }
                                                if (jSONObject8.has("loctp")) {
                                                    string7 = jSONObject8.getString("loctp");
                                                    this.f16032G = string7;
                                                    if (TextUtils.isEmpty(string7)) {
                                                        this.f16032G = null;
                                                    }
                                                }
                                                if (jSONObject8.has("bldgid")) {
                                                    string6 = jSONObject8.getString("bldgid");
                                                    this.f16026A = string6;
                                                    if (TextUtils.isEmpty(string6)) {
                                                        this.f16026A = null;
                                                    }
                                                }
                                                if (jSONObject8.has("bldg")) {
                                                    string5 = jSONObject8.getString("bldg");
                                                    this.f16027B = string5;
                                                    if (TextUtils.isEmpty(string5)) {
                                                        this.f16027B = null;
                                                    }
                                                }
                                                if (jSONObject8.has("acc")) {
                                                    this.f16028C = jSONObject8.getDouble("acc");
                                                }
                                                if (jSONObject8.has("ibav")) {
                                                    string4 = jSONObject8.getString("ibav");
                                                    if (!TextUtils.isEmpty(string4)) {
                                                        this.f16030E = Integer.valueOf(string4).intValue();
                                                    }
                                                    this.f16030E = 0;
                                                }
                                                if (jSONObject8.has("indoorflags")) {
                                                    try {
                                                        jSONObject2 = jSONObject8.getJSONObject("indoorflags");
                                                        if (jSONObject2.has("area")) {
                                                            iIntValue = Integer.valueOf(jSONObject2.getString("area")).intValue();
                                                            if (iIntValue == 0) {
                                                                setIndoorLocationSurpport(2);
                                                            } else if (iIntValue == 1) {
                                                                setIndoorLocationSurpport(1);
                                                            }
                                                        }
                                                        if (jSONObject2.has("support")) {
                                                            setIndoorLocationSource(Integer.valueOf(jSONObject2.getString("support")).intValue());
                                                        }
                                                        if (jSONObject2.has("inbldg")) {
                                                            this.f16039N = jSONObject2.getString("inbldg");
                                                        }
                                                        if (jSONObject2.has("inbldgid")) {
                                                            this.f16040O = jSONObject2.getString("inbldgid");
                                                        }
                                                        if (jSONObject2.has("polygon")) {
                                                            setIndoorSurpportPolygon(jSONObject2.getString("polygon"));
                                                        }
                                                        if (jSONObject2.has("ret_fields")) {
                                                            try {
                                                                for (String str21 : jSONObject2.getString("ret_fields").split("\\|")) {
                                                                    strArrSplit = str21.split("=");
                                                                    if (strArrSplit == null) {
                                                                    }
                                                                }
                                                            } catch (Exception unused4) {
                                                            }
                                                        }
                                                        if (jSONObject2.has("inout_ble")) {
                                                            iOptInt = jSONObject2.optInt("inout_ble");
                                                            setInOutStatus(iOptInt);
                                                            if (iOptInt == 1) {
                                                                setIsInIndoorPark(true);
                                                            } else {
                                                                setIsInIndoorPark(false);
                                                            }
                                                        } else {
                                                            setInOutStatus(-1);
                                                        }
                                                    } catch (Exception e11) {
                                                        e11.printStackTrace();
                                                    }
                                                }
                                                if (jSONObject8.has("gpscs")) {
                                                    setGpsCheckStatus(jSONObject8.getInt("gpscs"));
                                                } else {
                                                    setGpsCheckStatus(0);
                                                }
                                                if (jSONObject8.has("in_cn")) {
                                                    setLocationWhere(Integer.parseInt(jSONObject8.getString("in_cn")));
                                                } else {
                                                    setLocationWhere(1);
                                                }
                                                if (this.f16031F == 0) {
                                                    setCoorType("wgs84");
                                                } else {
                                                    setCoorType("gcj02");
                                                }
                                                if (jSONObject8.has("navi")) {
                                                    this.f16050Z = jSONObject8.getString("navi");
                                                }
                                                if (jSONObject8.has("navi_client")) {
                                                    try {
                                                        if (string3.contains(",")) {
                                                            iIntValue2 = Integer.valueOf(strArrSplit2[0]).intValue();
                                                            Integer.valueOf(strArrSplit2[1]).getClass();
                                                            if (iIntValue2 > 0) {
                                                                this.f16053ad = true;
                                                            }
                                                        }
                                                    } catch (Throwable th) {
                                                        th.printStackTrace();
                                                    }
                                                }
                                                if (jSONObject8.has("nrl_point")) {
                                                    try {
                                                        jSONObject3 = jSONObject8.getJSONObject("nrl_point");
                                                        str14 = str16;
                                                        if (jSONObject3.has(str14)) {
                                                            str15 = str17;
                                                            if (jSONObject3.has(str15)) {
                                                                this.f16052ab = Double.parseDouble(jSONObject3.getString(str15));
                                                                this.ac = Double.parseDouble(jSONObject3.getString(str14));
                                                                return;
                                                            }
                                                            return;
                                                        }
                                                        return;
                                                    } catch (Throwable unused5) {
                                                        this.f16052ab = Double.MIN_VALUE;
                                                        this.ac = Double.MIN_VALUE;
                                                        return;
                                                    }
                                                }
                                                return;
                                            }
                                        } else {
                                            str4 = null;
                                        }
                                        if (length > 2) {
                                            try {
                                                str5 = strArrSplit3[2];
                                            } catch (Exception e12) {
                                                e = e12;
                                                str3 = null;
                                                str5 = null;
                                                str6 = null;
                                                str7 = null;
                                                str8 = null;
                                                str9 = null;
                                                e.printStackTrace();
                                                str10 = str4;
                                                string = str8;
                                                str11 = str9;
                                                str12 = null;
                                                z12 = false;
                                                string2 = null;
                                                if (z12) {
                                                    this.f16073y = new Address.Builder().country(string).countryCode(str11).province(str2).city(str10).cityCode(str7).district(str5).street(str3).streetNumber(str6).adcode(str12).town(string2).build();
                                                    this.f16069s = true;
                                                }
                                                if (jSONObject8.has("floor")) {
                                                    string9 = jSONObject8.getString("floor");
                                                    this.f16074z = string9;
                                                    if (TextUtils.isEmpty(string9)) {
                                                        this.f16074z = null;
                                                    }
                                                }
                                                if (jSONObject8.has("indoor")) {
                                                    string8 = jSONObject8.getString("indoor");
                                                    if (!TextUtils.isEmpty(string8)) {
                                                        setUserIndoorState(Integer.valueOf(string8).intValue());
                                                    }
                                                }
                                                if (jSONObject8.has("loctp")) {
                                                    string7 = jSONObject8.getString("loctp");
                                                    this.f16032G = string7;
                                                    if (TextUtils.isEmpty(string7)) {
                                                        this.f16032G = null;
                                                    }
                                                }
                                                if (jSONObject8.has("bldgid")) {
                                                    string6 = jSONObject8.getString("bldgid");
                                                    this.f16026A = string6;
                                                    if (TextUtils.isEmpty(string6)) {
                                                        this.f16026A = null;
                                                    }
                                                }
                                                if (jSONObject8.has("bldg")) {
                                                    string5 = jSONObject8.getString("bldg");
                                                    this.f16027B = string5;
                                                    if (TextUtils.isEmpty(string5)) {
                                                        this.f16027B = null;
                                                    }
                                                }
                                                if (jSONObject8.has("acc")) {
                                                    this.f16028C = jSONObject8.getDouble("acc");
                                                }
                                                if (jSONObject8.has("ibav")) {
                                                    string4 = jSONObject8.getString("ibav");
                                                    if (!TextUtils.isEmpty(string4)) {
                                                        this.f16030E = Integer.valueOf(string4).intValue();
                                                    }
                                                    this.f16030E = 0;
                                                }
                                                if (jSONObject8.has("indoorflags")) {
                                                    jSONObject2 = jSONObject8.getJSONObject("indoorflags");
                                                    if (jSONObject2.has("area")) {
                                                        iIntValue = Integer.valueOf(jSONObject2.getString("area")).intValue();
                                                        if (iIntValue == 0) {
                                                            setIndoorLocationSurpport(2);
                                                        } else if (iIntValue == 1) {
                                                            setIndoorLocationSurpport(1);
                                                        }
                                                    }
                                                    if (jSONObject2.has("support")) {
                                                        setIndoorLocationSource(Integer.valueOf(jSONObject2.getString("support")).intValue());
                                                    }
                                                    if (jSONObject2.has("inbldg")) {
                                                        this.f16039N = jSONObject2.getString("inbldg");
                                                    }
                                                    if (jSONObject2.has("inbldgid")) {
                                                        this.f16040O = jSONObject2.getString("inbldgid");
                                                    }
                                                    if (jSONObject2.has("polygon")) {
                                                        setIndoorSurpportPolygon(jSONObject2.getString("polygon"));
                                                    }
                                                    if (jSONObject2.has("ret_fields")) {
                                                        while (i3 < r4) {
                                                            strArrSplit = str21.split("=");
                                                            if (strArrSplit == null) {
                                                            }
                                                        }
                                                    }
                                                    if (jSONObject2.has("inout_ble")) {
                                                        iOptInt = jSONObject2.optInt("inout_ble");
                                                        setInOutStatus(iOptInt);
                                                        if (iOptInt == 1) {
                                                            setIsInIndoorPark(true);
                                                        } else {
                                                            setIsInIndoorPark(false);
                                                        }
                                                    } else {
                                                        setInOutStatus(-1);
                                                    }
                                                }
                                                if (jSONObject8.has("gpscs")) {
                                                    setGpsCheckStatus(jSONObject8.getInt("gpscs"));
                                                } else {
                                                    setGpsCheckStatus(0);
                                                }
                                                if (jSONObject8.has("in_cn")) {
                                                    setLocationWhere(Integer.parseInt(jSONObject8.getString("in_cn")));
                                                } else {
                                                    setLocationWhere(1);
                                                }
                                                if (this.f16031F == 0) {
                                                    setCoorType("wgs84");
                                                } else {
                                                    setCoorType("gcj02");
                                                }
                                                if (jSONObject8.has("navi")) {
                                                    this.f16050Z = jSONObject8.getString("navi");
                                                }
                                                if (jSONObject8.has("navi_client")) {
                                                    if (string3.contains(",")) {
                                                        iIntValue2 = Integer.valueOf(strArrSplit2[0]).intValue();
                                                        Integer.valueOf(strArrSplit2[1]).getClass();
                                                        if (iIntValue2 > 0) {
                                                            this.f16053ad = true;
                                                        }
                                                    }
                                                }
                                                if (jSONObject8.has("nrl_point")) {
                                                    jSONObject3 = jSONObject8.getJSONObject("nrl_point");
                                                    str14 = str16;
                                                    if (jSONObject3.has(str14)) {
                                                        str15 = str17;
                                                        if (jSONObject3.has(str15)) {
                                                            this.f16052ab = Double.parseDouble(jSONObject3.getString(str15));
                                                            this.ac = Double.parseDouble(jSONObject3.getString(str14));
                                                            return;
                                                        }
                                                        return;
                                                    }
                                                    return;
                                                }
                                                return;
                                            }
                                        } else {
                                            str5 = null;
                                        }
                                        if (length > 3) {
                                            try {
                                                str3 = strArrSplit3[3];
                                            } catch (Exception e13) {
                                                e = e13;
                                                str3 = null;
                                                str6 = null;
                                                str7 = null;
                                                str8 = null;
                                                str9 = null;
                                                e.printStackTrace();
                                                str10 = str4;
                                                string = str8;
                                                str11 = str9;
                                                str12 = null;
                                                z12 = false;
                                                string2 = null;
                                                if (z12) {
                                                    this.f16073y = new Address.Builder().country(string).countryCode(str11).province(str2).city(str10).cityCode(str7).district(str5).street(str3).streetNumber(str6).adcode(str12).town(string2).build();
                                                    this.f16069s = true;
                                                }
                                                if (jSONObject8.has("floor")) {
                                                    string9 = jSONObject8.getString("floor");
                                                    this.f16074z = string9;
                                                    if (TextUtils.isEmpty(string9)) {
                                                        this.f16074z = null;
                                                    }
                                                }
                                                if (jSONObject8.has("indoor")) {
                                                    string8 = jSONObject8.getString("indoor");
                                                    if (!TextUtils.isEmpty(string8)) {
                                                        setUserIndoorState(Integer.valueOf(string8).intValue());
                                                    }
                                                }
                                                if (jSONObject8.has("loctp")) {
                                                    string7 = jSONObject8.getString("loctp");
                                                    this.f16032G = string7;
                                                    if (TextUtils.isEmpty(string7)) {
                                                        this.f16032G = null;
                                                    }
                                                }
                                                if (jSONObject8.has("bldgid")) {
                                                    string6 = jSONObject8.getString("bldgid");
                                                    this.f16026A = string6;
                                                    if (TextUtils.isEmpty(string6)) {
                                                        this.f16026A = null;
                                                    }
                                                }
                                                if (jSONObject8.has("bldg")) {
                                                    string5 = jSONObject8.getString("bldg");
                                                    this.f16027B = string5;
                                                    if (TextUtils.isEmpty(string5)) {
                                                        this.f16027B = null;
                                                    }
                                                }
                                                if (jSONObject8.has("acc")) {
                                                    this.f16028C = jSONObject8.getDouble("acc");
                                                }
                                                if (jSONObject8.has("ibav")) {
                                                    string4 = jSONObject8.getString("ibav");
                                                    if (!TextUtils.isEmpty(string4)) {
                                                        this.f16030E = Integer.valueOf(string4).intValue();
                                                    }
                                                    this.f16030E = 0;
                                                }
                                                if (jSONObject8.has("indoorflags")) {
                                                    jSONObject2 = jSONObject8.getJSONObject("indoorflags");
                                                    if (jSONObject2.has("area")) {
                                                        iIntValue = Integer.valueOf(jSONObject2.getString("area")).intValue();
                                                        if (iIntValue == 0) {
                                                            setIndoorLocationSurpport(2);
                                                        } else if (iIntValue == 1) {
                                                            setIndoorLocationSurpport(1);
                                                        }
                                                    }
                                                    if (jSONObject2.has("support")) {
                                                        setIndoorLocationSource(Integer.valueOf(jSONObject2.getString("support")).intValue());
                                                    }
                                                    if (jSONObject2.has("inbldg")) {
                                                        this.f16039N = jSONObject2.getString("inbldg");
                                                    }
                                                    if (jSONObject2.has("inbldgid")) {
                                                        this.f16040O = jSONObject2.getString("inbldgid");
                                                    }
                                                    if (jSONObject2.has("polygon")) {
                                                        setIndoorSurpportPolygon(jSONObject2.getString("polygon"));
                                                    }
                                                    if (jSONObject2.has("ret_fields")) {
                                                        while (i3 < r4) {
                                                            strArrSplit = str21.split("=");
                                                            if (strArrSplit == null) {
                                                            }
                                                        }
                                                    }
                                                    if (jSONObject2.has("inout_ble")) {
                                                        iOptInt = jSONObject2.optInt("inout_ble");
                                                        setInOutStatus(iOptInt);
                                                        if (iOptInt == 1) {
                                                            setIsInIndoorPark(true);
                                                        } else {
                                                            setIsInIndoorPark(false);
                                                        }
                                                    } else {
                                                        setInOutStatus(-1);
                                                    }
                                                }
                                                if (jSONObject8.has("gpscs")) {
                                                    setGpsCheckStatus(jSONObject8.getInt("gpscs"));
                                                } else {
                                                    setGpsCheckStatus(0);
                                                }
                                                if (jSONObject8.has("in_cn")) {
                                                    setLocationWhere(Integer.parseInt(jSONObject8.getString("in_cn")));
                                                } else {
                                                    setLocationWhere(1);
                                                }
                                                if (this.f16031F == 0) {
                                                    setCoorType("wgs84");
                                                } else {
                                                    setCoorType("gcj02");
                                                }
                                                if (jSONObject8.has("navi")) {
                                                    this.f16050Z = jSONObject8.getString("navi");
                                                }
                                                if (jSONObject8.has("navi_client")) {
                                                    if (string3.contains(",")) {
                                                        iIntValue2 = Integer.valueOf(strArrSplit2[0]).intValue();
                                                        Integer.valueOf(strArrSplit2[1]).getClass();
                                                        if (iIntValue2 > 0) {
                                                            this.f16053ad = true;
                                                        }
                                                    }
                                                }
                                                if (jSONObject8.has("nrl_point")) {
                                                    jSONObject3 = jSONObject8.getJSONObject("nrl_point");
                                                    str14 = str16;
                                                    if (jSONObject3.has(str14)) {
                                                        str15 = str17;
                                                        if (jSONObject3.has(str15)) {
                                                            this.f16052ab = Double.parseDouble(jSONObject3.getString(str15));
                                                            this.ac = Double.parseDouble(jSONObject3.getString(str14));
                                                            return;
                                                        }
                                                        return;
                                                    }
                                                    return;
                                                }
                                                return;
                                            }
                                        } else {
                                            str3 = null;
                                        }
                                        if (length > 4) {
                                            try {
                                                str6 = strArrSplit3[4];
                                            } catch (Exception e14) {
                                                e = e14;
                                                str6 = null;
                                                str7 = null;
                                                str8 = null;
                                                str9 = null;
                                                e.printStackTrace();
                                                str10 = str4;
                                                string = str8;
                                                str11 = str9;
                                                str12 = null;
                                                z12 = false;
                                                string2 = null;
                                                if (z12) {
                                                    this.f16073y = new Address.Builder().country(string).countryCode(str11).province(str2).city(str10).cityCode(str7).district(str5).street(str3).streetNumber(str6).adcode(str12).town(string2).build();
                                                    this.f16069s = true;
                                                }
                                                if (jSONObject8.has("floor")) {
                                                    string9 = jSONObject8.getString("floor");
                                                    this.f16074z = string9;
                                                    if (TextUtils.isEmpty(string9)) {
                                                        this.f16074z = null;
                                                    }
                                                }
                                                if (jSONObject8.has("indoor")) {
                                                    string8 = jSONObject8.getString("indoor");
                                                    if (!TextUtils.isEmpty(string8)) {
                                                        setUserIndoorState(Integer.valueOf(string8).intValue());
                                                    }
                                                }
                                                if (jSONObject8.has("loctp")) {
                                                    string7 = jSONObject8.getString("loctp");
                                                    this.f16032G = string7;
                                                    if (TextUtils.isEmpty(string7)) {
                                                        this.f16032G = null;
                                                    }
                                                }
                                                if (jSONObject8.has("bldgid")) {
                                                    string6 = jSONObject8.getString("bldgid");
                                                    this.f16026A = string6;
                                                    if (TextUtils.isEmpty(string6)) {
                                                        this.f16026A = null;
                                                    }
                                                }
                                                if (jSONObject8.has("bldg")) {
                                                    string5 = jSONObject8.getString("bldg");
                                                    this.f16027B = string5;
                                                    if (TextUtils.isEmpty(string5)) {
                                                        this.f16027B = null;
                                                    }
                                                }
                                                if (jSONObject8.has("acc")) {
                                                    this.f16028C = jSONObject8.getDouble("acc");
                                                }
                                                if (jSONObject8.has("ibav")) {
                                                    string4 = jSONObject8.getString("ibav");
                                                    if (!TextUtils.isEmpty(string4)) {
                                                        this.f16030E = Integer.valueOf(string4).intValue();
                                                    }
                                                    this.f16030E = 0;
                                                }
                                                if (jSONObject8.has("indoorflags")) {
                                                    jSONObject2 = jSONObject8.getJSONObject("indoorflags");
                                                    if (jSONObject2.has("area")) {
                                                        iIntValue = Integer.valueOf(jSONObject2.getString("area")).intValue();
                                                        if (iIntValue == 0) {
                                                            setIndoorLocationSurpport(2);
                                                        } else if (iIntValue == 1) {
                                                            setIndoorLocationSurpport(1);
                                                        }
                                                    }
                                                    if (jSONObject2.has("support")) {
                                                        setIndoorLocationSource(Integer.valueOf(jSONObject2.getString("support")).intValue());
                                                    }
                                                    if (jSONObject2.has("inbldg")) {
                                                        this.f16039N = jSONObject2.getString("inbldg");
                                                    }
                                                    if (jSONObject2.has("inbldgid")) {
                                                        this.f16040O = jSONObject2.getString("inbldgid");
                                                    }
                                                    if (jSONObject2.has("polygon")) {
                                                        setIndoorSurpportPolygon(jSONObject2.getString("polygon"));
                                                    }
                                                    if (jSONObject2.has("ret_fields")) {
                                                        while (i3 < r4) {
                                                            strArrSplit = str21.split("=");
                                                            if (strArrSplit == null) {
                                                            }
                                                        }
                                                    }
                                                    if (jSONObject2.has("inout_ble")) {
                                                        iOptInt = jSONObject2.optInt("inout_ble");
                                                        setInOutStatus(iOptInt);
                                                        if (iOptInt == 1) {
                                                            setIsInIndoorPark(true);
                                                        } else {
                                                            setIsInIndoorPark(false);
                                                        }
                                                    } else {
                                                        setInOutStatus(-1);
                                                    }
                                                }
                                                if (jSONObject8.has("gpscs")) {
                                                    setGpsCheckStatus(jSONObject8.getInt("gpscs"));
                                                } else {
                                                    setGpsCheckStatus(0);
                                                }
                                                if (jSONObject8.has("in_cn")) {
                                                    setLocationWhere(Integer.parseInt(jSONObject8.getString("in_cn")));
                                                } else {
                                                    setLocationWhere(1);
                                                }
                                                if (this.f16031F == 0) {
                                                    setCoorType("wgs84");
                                                } else {
                                                    setCoorType("gcj02");
                                                }
                                                if (jSONObject8.has("navi")) {
                                                    this.f16050Z = jSONObject8.getString("navi");
                                                }
                                                if (jSONObject8.has("navi_client")) {
                                                    if (string3.contains(",")) {
                                                        iIntValue2 = Integer.valueOf(strArrSplit2[0]).intValue();
                                                        Integer.valueOf(strArrSplit2[1]).getClass();
                                                        if (iIntValue2 > 0) {
                                                            this.f16053ad = true;
                                                        }
                                                    }
                                                }
                                                if (jSONObject8.has("nrl_point")) {
                                                    jSONObject3 = jSONObject8.getJSONObject("nrl_point");
                                                    str14 = str16;
                                                    if (jSONObject3.has(str14)) {
                                                        str15 = str17;
                                                        if (jSONObject3.has(str15)) {
                                                            this.f16052ab = Double.parseDouble(jSONObject3.getString(str15));
                                                            this.ac = Double.parseDouble(jSONObject3.getString(str14));
                                                            return;
                                                        }
                                                        return;
                                                    }
                                                    return;
                                                }
                                                return;
                                            }
                                        } else {
                                            str6 = null;
                                        }
                                        if (length > 5) {
                                            try {
                                                str7 = strArrSplit3[5];
                                            } catch (Exception e15) {
                                                e = e15;
                                                str7 = null;
                                                str8 = null;
                                                str9 = null;
                                                e.printStackTrace();
                                                str10 = str4;
                                                string = str8;
                                                str11 = str9;
                                                str12 = null;
                                                z12 = false;
                                                string2 = null;
                                                if (z12) {
                                                    this.f16073y = new Address.Builder().country(string).countryCode(str11).province(str2).city(str10).cityCode(str7).district(str5).street(str3).streetNumber(str6).adcode(str12).town(string2).build();
                                                    this.f16069s = true;
                                                }
                                                if (jSONObject8.has("floor")) {
                                                    string9 = jSONObject8.getString("floor");
                                                    this.f16074z = string9;
                                                    if (TextUtils.isEmpty(string9)) {
                                                        this.f16074z = null;
                                                    }
                                                }
                                                if (jSONObject8.has("indoor")) {
                                                    string8 = jSONObject8.getString("indoor");
                                                    if (!TextUtils.isEmpty(string8)) {
                                                        setUserIndoorState(Integer.valueOf(string8).intValue());
                                                    }
                                                }
                                                if (jSONObject8.has("loctp")) {
                                                    string7 = jSONObject8.getString("loctp");
                                                    this.f16032G = string7;
                                                    if (TextUtils.isEmpty(string7)) {
                                                        this.f16032G = null;
                                                    }
                                                }
                                                if (jSONObject8.has("bldgid")) {
                                                    string6 = jSONObject8.getString("bldgid");
                                                    this.f16026A = string6;
                                                    if (TextUtils.isEmpty(string6)) {
                                                        this.f16026A = null;
                                                    }
                                                }
                                                if (jSONObject8.has("bldg")) {
                                                    string5 = jSONObject8.getString("bldg");
                                                    this.f16027B = string5;
                                                    if (TextUtils.isEmpty(string5)) {
                                                        this.f16027B = null;
                                                    }
                                                }
                                                if (jSONObject8.has("acc")) {
                                                    this.f16028C = jSONObject8.getDouble("acc");
                                                }
                                                if (jSONObject8.has("ibav")) {
                                                    string4 = jSONObject8.getString("ibav");
                                                    if (!TextUtils.isEmpty(string4)) {
                                                        this.f16030E = Integer.valueOf(string4).intValue();
                                                    }
                                                    this.f16030E = 0;
                                                }
                                                if (jSONObject8.has("indoorflags")) {
                                                    jSONObject2 = jSONObject8.getJSONObject("indoorflags");
                                                    if (jSONObject2.has("area")) {
                                                        iIntValue = Integer.valueOf(jSONObject2.getString("area")).intValue();
                                                        if (iIntValue == 0) {
                                                            setIndoorLocationSurpport(2);
                                                        } else if (iIntValue == 1) {
                                                            setIndoorLocationSurpport(1);
                                                        }
                                                    }
                                                    if (jSONObject2.has("support")) {
                                                        setIndoorLocationSource(Integer.valueOf(jSONObject2.getString("support")).intValue());
                                                    }
                                                    if (jSONObject2.has("inbldg")) {
                                                        this.f16039N = jSONObject2.getString("inbldg");
                                                    }
                                                    if (jSONObject2.has("inbldgid")) {
                                                        this.f16040O = jSONObject2.getString("inbldgid");
                                                    }
                                                    if (jSONObject2.has("polygon")) {
                                                        setIndoorSurpportPolygon(jSONObject2.getString("polygon"));
                                                    }
                                                    if (jSONObject2.has("ret_fields")) {
                                                        while (i3 < r4) {
                                                            strArrSplit = str21.split("=");
                                                            if (strArrSplit == null) {
                                                            }
                                                        }
                                                    }
                                                    if (jSONObject2.has("inout_ble")) {
                                                        iOptInt = jSONObject2.optInt("inout_ble");
                                                        setInOutStatus(iOptInt);
                                                        if (iOptInt == 1) {
                                                            setIsInIndoorPark(true);
                                                        } else {
                                                            setIsInIndoorPark(false);
                                                        }
                                                    } else {
                                                        setInOutStatus(-1);
                                                    }
                                                }
                                                if (jSONObject8.has("gpscs")) {
                                                    setGpsCheckStatus(jSONObject8.getInt("gpscs"));
                                                } else {
                                                    setGpsCheckStatus(0);
                                                }
                                                if (jSONObject8.has("in_cn")) {
                                                    setLocationWhere(Integer.parseInt(jSONObject8.getString("in_cn")));
                                                } else {
                                                    setLocationWhere(1);
                                                }
                                                if (this.f16031F == 0) {
                                                    setCoorType("wgs84");
                                                } else {
                                                    setCoorType("gcj02");
                                                }
                                                if (jSONObject8.has("navi")) {
                                                    this.f16050Z = jSONObject8.getString("navi");
                                                }
                                                if (jSONObject8.has("navi_client")) {
                                                    if (string3.contains(",")) {
                                                        iIntValue2 = Integer.valueOf(strArrSplit2[0]).intValue();
                                                        Integer.valueOf(strArrSplit2[1]).getClass();
                                                        if (iIntValue2 > 0) {
                                                            this.f16053ad = true;
                                                        }
                                                    }
                                                }
                                                if (jSONObject8.has("nrl_point")) {
                                                    jSONObject3 = jSONObject8.getJSONObject("nrl_point");
                                                    str14 = str16;
                                                    if (jSONObject3.has(str14)) {
                                                        str15 = str17;
                                                        if (jSONObject3.has(str15)) {
                                                            this.f16052ab = Double.parseDouble(jSONObject3.getString(str15));
                                                            this.ac = Double.parseDouble(jSONObject3.getString(str14));
                                                            return;
                                                        }
                                                        return;
                                                    }
                                                    return;
                                                }
                                                return;
                                            }
                                        } else {
                                            str7 = null;
                                        }
                                        String str22 = str2;
                                        if (length > 6) {
                                            try {
                                                str8 = strArrSplit3[6];
                                            } catch (Exception e16) {
                                                e = e16;
                                                str2 = str22;
                                                str8 = null;
                                                str9 = null;
                                                e.printStackTrace();
                                                str10 = str4;
                                                string = str8;
                                                str11 = str9;
                                                str12 = null;
                                                z12 = false;
                                                string2 = null;
                                                if (z12) {
                                                    this.f16073y = new Address.Builder().country(string).countryCode(str11).province(str2).city(str10).cityCode(str7).district(str5).street(str3).streetNumber(str6).adcode(str12).town(string2).build();
                                                    this.f16069s = true;
                                                }
                                                if (jSONObject8.has("floor")) {
                                                    string9 = jSONObject8.getString("floor");
                                                    this.f16074z = string9;
                                                    if (TextUtils.isEmpty(string9)) {
                                                        this.f16074z = null;
                                                    }
                                                }
                                                if (jSONObject8.has("indoor")) {
                                                    string8 = jSONObject8.getString("indoor");
                                                    if (!TextUtils.isEmpty(string8)) {
                                                        setUserIndoorState(Integer.valueOf(string8).intValue());
                                                    }
                                                }
                                                if (jSONObject8.has("loctp")) {
                                                    string7 = jSONObject8.getString("loctp");
                                                    this.f16032G = string7;
                                                    if (TextUtils.isEmpty(string7)) {
                                                        this.f16032G = null;
                                                    }
                                                }
                                                if (jSONObject8.has("bldgid")) {
                                                    string6 = jSONObject8.getString("bldgid");
                                                    this.f16026A = string6;
                                                    if (TextUtils.isEmpty(string6)) {
                                                        this.f16026A = null;
                                                    }
                                                }
                                                if (jSONObject8.has("bldg")) {
                                                    string5 = jSONObject8.getString("bldg");
                                                    this.f16027B = string5;
                                                    if (TextUtils.isEmpty(string5)) {
                                                        this.f16027B = null;
                                                    }
                                                }
                                                if (jSONObject8.has("acc")) {
                                                    this.f16028C = jSONObject8.getDouble("acc");
                                                }
                                                if (jSONObject8.has("ibav")) {
                                                    string4 = jSONObject8.getString("ibav");
                                                    if (!TextUtils.isEmpty(string4)) {
                                                        this.f16030E = Integer.valueOf(string4).intValue();
                                                    }
                                                    this.f16030E = 0;
                                                }
                                                if (jSONObject8.has("indoorflags")) {
                                                    jSONObject2 = jSONObject8.getJSONObject("indoorflags");
                                                    if (jSONObject2.has("area")) {
                                                        iIntValue = Integer.valueOf(jSONObject2.getString("area")).intValue();
                                                        if (iIntValue == 0) {
                                                            setIndoorLocationSurpport(2);
                                                        } else if (iIntValue == 1) {
                                                            setIndoorLocationSurpport(1);
                                                        }
                                                    }
                                                    if (jSONObject2.has("support")) {
                                                        setIndoorLocationSource(Integer.valueOf(jSONObject2.getString("support")).intValue());
                                                    }
                                                    if (jSONObject2.has("inbldg")) {
                                                        this.f16039N = jSONObject2.getString("inbldg");
                                                    }
                                                    if (jSONObject2.has("inbldgid")) {
                                                        this.f16040O = jSONObject2.getString("inbldgid");
                                                    }
                                                    if (jSONObject2.has("polygon")) {
                                                        setIndoorSurpportPolygon(jSONObject2.getString("polygon"));
                                                    }
                                                    if (jSONObject2.has("ret_fields")) {
                                                        while (i3 < r4) {
                                                            strArrSplit = str21.split("=");
                                                            if (strArrSplit == null) {
                                                            }
                                                        }
                                                    }
                                                    if (jSONObject2.has("inout_ble")) {
                                                        iOptInt = jSONObject2.optInt("inout_ble");
                                                        setInOutStatus(iOptInt);
                                                        if (iOptInt == 1) {
                                                            setIsInIndoorPark(true);
                                                        } else {
                                                            setIsInIndoorPark(false);
                                                        }
                                                    } else {
                                                        setInOutStatus(-1);
                                                    }
                                                }
                                                if (jSONObject8.has("gpscs")) {
                                                    setGpsCheckStatus(jSONObject8.getInt("gpscs"));
                                                } else {
                                                    setGpsCheckStatus(0);
                                                }
                                                if (jSONObject8.has("in_cn")) {
                                                    setLocationWhere(Integer.parseInt(jSONObject8.getString("in_cn")));
                                                } else {
                                                    setLocationWhere(1);
                                                }
                                                if (this.f16031F == 0) {
                                                    setCoorType("wgs84");
                                                } else {
                                                    setCoorType("gcj02");
                                                }
                                                if (jSONObject8.has("navi")) {
                                                    this.f16050Z = jSONObject8.getString("navi");
                                                }
                                                if (jSONObject8.has("navi_client")) {
                                                    if (string3.contains(",")) {
                                                        iIntValue2 = Integer.valueOf(strArrSplit2[0]).intValue();
                                                        Integer.valueOf(strArrSplit2[1]).getClass();
                                                        if (iIntValue2 > 0) {
                                                            this.f16053ad = true;
                                                        }
                                                    }
                                                }
                                                if (jSONObject8.has("nrl_point")) {
                                                    jSONObject3 = jSONObject8.getJSONObject("nrl_point");
                                                    str14 = str16;
                                                    if (jSONObject3.has(str14)) {
                                                        str15 = str17;
                                                        if (jSONObject3.has(str15)) {
                                                            this.f16052ab = Double.parseDouble(jSONObject3.getString(str15));
                                                            this.ac = Double.parseDouble(jSONObject3.getString(str14));
                                                            return;
                                                        }
                                                        return;
                                                    }
                                                    return;
                                                }
                                                return;
                                            }
                                        } else {
                                            str8 = null;
                                        }
                                        if (length > 7) {
                                            try {
                                                str9 = strArrSplit3[7];
                                            } catch (Exception e17) {
                                                e = e17;
                                                str2 = str22;
                                                str9 = null;
                                                e.printStackTrace();
                                                str10 = str4;
                                                string = str8;
                                                str11 = str9;
                                                str12 = null;
                                                z12 = false;
                                                string2 = null;
                                                if (z12) {
                                                    this.f16073y = new Address.Builder().country(string).countryCode(str11).province(str2).city(str10).cityCode(str7).district(str5).street(str3).streetNumber(str6).adcode(str12).town(string2).build();
                                                    this.f16069s = true;
                                                }
                                                if (jSONObject8.has("floor")) {
                                                    string9 = jSONObject8.getString("floor");
                                                    this.f16074z = string9;
                                                    if (TextUtils.isEmpty(string9)) {
                                                        this.f16074z = null;
                                                    }
                                                }
                                                if (jSONObject8.has("indoor")) {
                                                    string8 = jSONObject8.getString("indoor");
                                                    if (!TextUtils.isEmpty(string8)) {
                                                        setUserIndoorState(Integer.valueOf(string8).intValue());
                                                    }
                                                }
                                                if (jSONObject8.has("loctp")) {
                                                    string7 = jSONObject8.getString("loctp");
                                                    this.f16032G = string7;
                                                    if (TextUtils.isEmpty(string7)) {
                                                        this.f16032G = null;
                                                    }
                                                }
                                                if (jSONObject8.has("bldgid")) {
                                                    string6 = jSONObject8.getString("bldgid");
                                                    this.f16026A = string6;
                                                    if (TextUtils.isEmpty(string6)) {
                                                        this.f16026A = null;
                                                    }
                                                }
                                                if (jSONObject8.has("bldg")) {
                                                    string5 = jSONObject8.getString("bldg");
                                                    this.f16027B = string5;
                                                    if (TextUtils.isEmpty(string5)) {
                                                        this.f16027B = null;
                                                    }
                                                }
                                                if (jSONObject8.has("acc")) {
                                                    this.f16028C = jSONObject8.getDouble("acc");
                                                }
                                                if (jSONObject8.has("ibav")) {
                                                    string4 = jSONObject8.getString("ibav");
                                                    if (!TextUtils.isEmpty(string4)) {
                                                        this.f16030E = Integer.valueOf(string4).intValue();
                                                    }
                                                    this.f16030E = 0;
                                                }
                                                if (jSONObject8.has("indoorflags")) {
                                                    jSONObject2 = jSONObject8.getJSONObject("indoorflags");
                                                    if (jSONObject2.has("area")) {
                                                        iIntValue = Integer.valueOf(jSONObject2.getString("area")).intValue();
                                                        if (iIntValue == 0) {
                                                            setIndoorLocationSurpport(2);
                                                        } else if (iIntValue == 1) {
                                                            setIndoorLocationSurpport(1);
                                                        }
                                                    }
                                                    if (jSONObject2.has("support")) {
                                                        setIndoorLocationSource(Integer.valueOf(jSONObject2.getString("support")).intValue());
                                                    }
                                                    if (jSONObject2.has("inbldg")) {
                                                        this.f16039N = jSONObject2.getString("inbldg");
                                                    }
                                                    if (jSONObject2.has("inbldgid")) {
                                                        this.f16040O = jSONObject2.getString("inbldgid");
                                                    }
                                                    if (jSONObject2.has("polygon")) {
                                                        setIndoorSurpportPolygon(jSONObject2.getString("polygon"));
                                                    }
                                                    if (jSONObject2.has("ret_fields")) {
                                                        while (i3 < r4) {
                                                            strArrSplit = str21.split("=");
                                                            if (strArrSplit == null) {
                                                            }
                                                        }
                                                    }
                                                    if (jSONObject2.has("inout_ble")) {
                                                        iOptInt = jSONObject2.optInt("inout_ble");
                                                        setInOutStatus(iOptInt);
                                                        if (iOptInt == 1) {
                                                            setIsInIndoorPark(true);
                                                        } else {
                                                            setIsInIndoorPark(false);
                                                        }
                                                    } else {
                                                        setInOutStatus(-1);
                                                    }
                                                }
                                                if (jSONObject8.has("gpscs")) {
                                                    setGpsCheckStatus(jSONObject8.getInt("gpscs"));
                                                } else {
                                                    setGpsCheckStatus(0);
                                                }
                                                if (jSONObject8.has("in_cn")) {
                                                    setLocationWhere(Integer.parseInt(jSONObject8.getString("in_cn")));
                                                } else {
                                                    setLocationWhere(1);
                                                }
                                                if (this.f16031F == 0) {
                                                    setCoorType("wgs84");
                                                } else {
                                                    setCoorType("gcj02");
                                                }
                                                if (jSONObject8.has("navi")) {
                                                    this.f16050Z = jSONObject8.getString("navi");
                                                }
                                                if (jSONObject8.has("navi_client")) {
                                                    if (string3.contains(",")) {
                                                        iIntValue2 = Integer.valueOf(strArrSplit2[0]).intValue();
                                                        Integer.valueOf(strArrSplit2[1]).getClass();
                                                        if (iIntValue2 > 0) {
                                                            this.f16053ad = true;
                                                        }
                                                    }
                                                }
                                                if (jSONObject8.has("nrl_point")) {
                                                    jSONObject3 = jSONObject8.getJSONObject("nrl_point");
                                                    str14 = str16;
                                                    if (jSONObject3.has(str14)) {
                                                        str15 = str17;
                                                        if (jSONObject3.has(str15)) {
                                                            this.f16052ab = Double.parseDouble(jSONObject3.getString(str15));
                                                            this.ac = Double.parseDouble(jSONObject3.getString(str14));
                                                            return;
                                                        }
                                                        return;
                                                    }
                                                    return;
                                                }
                                                return;
                                            }
                                        } else {
                                            str9 = null;
                                        }
                                        if (length > 8) {
                                            try {
                                                str13 = strArrSplit3[8];
                                            } catch (Exception e18) {
                                                e = e18;
                                                str2 = str22;
                                                e.printStackTrace();
                                                str10 = str4;
                                                string = str8;
                                                str11 = str9;
                                                str12 = null;
                                                z12 = false;
                                                string2 = null;
                                            }
                                        } else {
                                            str13 = null;
                                        }
                                        str2 = str22;
                                        str10 = str4;
                                        str17 = "y";
                                        string = str8;
                                        str12 = str13;
                                        str16 = "x";
                                        str11 = str9;
                                        string2 = null;
                                        z12 = true;
                                    } catch (Exception e19) {
                                        e = e19;
                                        str2 = null;
                                    }
                                }
                                if (z12) {
                                    this.f16073y = new Address.Builder().country(string).countryCode(str11).province(str2).city(str10).cityCode(str7).district(str5).street(str3).streetNumber(str6).adcode(str12).town(string2).build();
                                    this.f16069s = true;
                                }
                            } else {
                                str17 = "y";
                                str16 = "x";
                                this.f16069s = false;
                                setAddrStr(null);
                            }
                            if (jSONObject8.has("floor")) {
                                string9 = jSONObject8.getString("floor");
                                this.f16074z = string9;
                                if (TextUtils.isEmpty(string9)) {
                                    this.f16074z = null;
                                }
                            }
                            if (jSONObject8.has("indoor")) {
                                string8 = jSONObject8.getString("indoor");
                                if (!TextUtils.isEmpty(string8)) {
                                    setUserIndoorState(Integer.valueOf(string8).intValue());
                                }
                            }
                            if (jSONObject8.has("loctp")) {
                                string7 = jSONObject8.getString("loctp");
                                this.f16032G = string7;
                                if (TextUtils.isEmpty(string7)) {
                                    this.f16032G = null;
                                }
                            }
                            if (jSONObject8.has("bldgid")) {
                                string6 = jSONObject8.getString("bldgid");
                                this.f16026A = string6;
                                if (TextUtils.isEmpty(string6)) {
                                    this.f16026A = null;
                                }
                            }
                            if (jSONObject8.has("bldg")) {
                                string5 = jSONObject8.getString("bldg");
                                this.f16027B = string5;
                                if (TextUtils.isEmpty(string5)) {
                                    this.f16027B = null;
                                }
                            }
                            if (jSONObject8.has("acc")) {
                                this.f16028C = jSONObject8.getDouble("acc");
                            }
                            if (jSONObject8.has("ibav")) {
                                string4 = jSONObject8.getString("ibav");
                                if (!TextUtils.isEmpty(string4) && !string4.equals("0")) {
                                    this.f16030E = Integer.valueOf(string4).intValue();
                                } else {
                                    this.f16030E = 0;
                                }
                            }
                            if (jSONObject8.has("indoorflags")) {
                                jSONObject2 = jSONObject8.getJSONObject("indoorflags");
                                if (jSONObject2.has("area")) {
                                    iIntValue = Integer.valueOf(jSONObject2.getString("area")).intValue();
                                    if (iIntValue == 0) {
                                        setIndoorLocationSurpport(2);
                                    } else if (iIntValue == 1) {
                                        setIndoorLocationSurpport(1);
                                    }
                                }
                                if (jSONObject2.has("support")) {
                                    setIndoorLocationSource(Integer.valueOf(jSONObject2.getString("support")).intValue());
                                }
                                if (jSONObject2.has("inbldg")) {
                                    this.f16039N = jSONObject2.getString("inbldg");
                                }
                                if (jSONObject2.has("inbldgid")) {
                                    this.f16040O = jSONObject2.getString("inbldgid");
                                }
                                if (jSONObject2.has("polygon")) {
                                    setIndoorSurpportPolygon(jSONObject2.getString("polygon"));
                                }
                                if (jSONObject2.has("ret_fields")) {
                                    while (i3 < r4) {
                                        strArrSplit = str21.split("=");
                                        if (strArrSplit == null && strArrSplit.length >= 2) {
                                            this.V.putString(strArrSplit[0], strArrSplit[1]);
                                        }
                                    }
                                }
                                if (jSONObject2.has("inout_ble")) {
                                    iOptInt = jSONObject2.optInt("inout_ble");
                                    setInOutStatus(iOptInt);
                                    if (iOptInt == 1) {
                                        setIsInIndoorPark(true);
                                    } else {
                                        setIsInIndoorPark(false);
                                    }
                                } else {
                                    setInOutStatus(-1);
                                }
                            }
                            if (jSONObject8.has("gpscs")) {
                                setGpsCheckStatus(jSONObject8.getInt("gpscs"));
                            } else {
                                setGpsCheckStatus(0);
                            }
                            try {
                                if (jSONObject8.has("in_cn")) {
                                    setLocationWhere(Integer.parseInt(jSONObject8.getString("in_cn")));
                                } else {
                                    setLocationWhere(1);
                                }
                            } catch (Exception unused6) {
                            }
                            if (this.f16031F == 0) {
                                setCoorType("wgs84");
                            } else {
                                setCoorType("gcj02");
                            }
                            if (jSONObject8.has("navi")) {
                                this.f16050Z = jSONObject8.getString("navi");
                            }
                            if (jSONObject8.has("navi_client") && (string3 = jSONObject8.getString("navi_client")) != null) {
                                if (string3.contains(",") && (strArrSplit2 = string3.split(",")) != null && strArrSplit2.length >= 2) {
                                    iIntValue2 = Integer.valueOf(strArrSplit2[0]).intValue();
                                    Integer.valueOf(strArrSplit2[1]).getClass();
                                    if (iIntValue2 > 0) {
                                        this.f16053ad = true;
                                    }
                                }
                            }
                            if (jSONObject8.has("nrl_point")) {
                                jSONObject3 = jSONObject8.getJSONObject("nrl_point");
                                str14 = str16;
                                if (jSONObject3.has(str14)) {
                                    str15 = str17;
                                    if (jSONObject3.has(str15)) {
                                        this.f16052ab = Double.parseDouble(jSONObject3.getString(str15));
                                        this.ac = Double.parseDouble(jSONObject3.getString(str14));
                                        return;
                                    }
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        if (i10 != 66 && i10 != 68) {
                            if (i10 == 167) {
                                setLocationWhere(2);
                                return;
                            }
                            return;
                        }
                        JSONObject jSONObject13 = jSONObject4.getJSONObject("content");
                        JSONObject jSONObject14 = jSONObject13.getJSONObject("point");
                        setLatitude(Double.parseDouble(jSONObject14.getString("y")));
                        setLongitude(Double.parseDouble(jSONObject14.getString("x")));
                        setRadius(Float.parseFloat(jSONObject13.getString("radius")));
                        a(Boolean.valueOf(Boolean.parseBoolean(jSONObject13.getString("isCellChanged"))));
                        setCoorType("gcj02");
                    } catch (Exception e20) {
                        e = e20;
                        z10 = false;
                        e.printStackTrace();
                        r3 = z10;
                        this.f16051a = r3;
                        this.f16069s = r3;
                    }
                } catch (Exception e21) {
                    e = e21;
                    z10 = false;
                }
            } catch (Error e22) {
                e22.printStackTrace();
                r3 = 0;
                this.f16051a = r3;
                this.f16069s = r3;
            }
        } catch (Exception e23) {
            e = e23;
            z10 = false;
        }
    }
}
