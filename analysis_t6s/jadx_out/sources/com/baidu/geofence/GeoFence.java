package com.baidu.geofence;

import android.os.Parcel;
import android.os.Parcelable;
import com.baidu.geofence.model.DPoint;
import com.baidu.geofence.model.DistrictItem;
import com.baidu.location.BDLocation;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class GeoFence implements Parcelable {
    public static final int ADDGEOFENCE_SUCCESS = 7;
    public static final String BUNDLE_KEY_CUSTOMID = "2";
    public static final String BUNDLE_KEY_FENCE = "5";
    public static final String BUNDLE_KEY_FENCEID = "1";
    public static final String BUNDLE_KEY_FENCESTATUS = "3";
    public static final String BUNDLE_KEY_LOCERRORCODE = "4";
    public static final Parcelable.Creator<GeoFence> CREATOR = new a();
    public static final int ERROR_CODE_EXISTS = 14;
    public static final int ERROR_CODE_FAILURE_AUTH = 11;
    public static final int ERROR_CODE_FAILURE_CONNECTION = 9;
    public static final int ERROR_CODE_FAILURE_PARSER = 10;
    public static final int ERROR_CODE_INVALID_PARAMETER = 8;
    public static final int ERROR_CODE_UNKNOWN = 12;
    public static final int ERROR_NO_VALIDFENCE = 13;
    public static final int INIT_STATUS_IN = 24;
    public static final int INIT_STATUS_OUT = 25;
    public static final int STATUS_IN = 15;
    public static final int STATUS_LOCFAIL = 18;
    public static final int STATUS_OUT = 16;
    public static final int STATUS_STAYED = 17;
    public static final int STATUS_UNKNOWN = 19;
    public static final int TYPE_BDMAPPOI = 22;
    public static final int TYPE_DISTRICT = 23;
    public static final int TYPE_POLYGON = 21;
    public static final int TYPE_ROUND = 20;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f15902a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f15903b;
    private int c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private DistrictItem f15904d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private PoiItem f15905e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f15906f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f15907g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private DPoint f15908h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f15909i;
    private BDLocation j;
    private String k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private float f15910l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private String f15911m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private String f15912n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private long f15913o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private long f15914p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f15915q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f15916r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f15917s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private ArrayList<DPoint> f15918t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f15919u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f15920v;
    private int w;
    private int x;

    public GeoFence() {
        this.f15906f = 19;
        this.f15907g = false;
        this.f15909i = true;
        this.f15915q = false;
        this.f15916r = false;
        this.f15917s = false;
        this.f15918t = null;
        this.f15919u = 1;
        this.f15920v = 1;
        this.w = 1;
        this.x = 600;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String getActivatesAction() {
        return this.k;
    }

    public DPoint getCenter() {
        return this.f15908h;
    }

    public BDLocation getCurrentLocation() {
        return this.j;
    }

    public String getCustomId() {
        return this.f15903b;
    }

    public long getEndTimeMillis() {
        return this.f15914p;
    }

    public String getFenceId() {
        return this.f15902a;
    }

    public int getInTriggerCount() {
        return this.f15919u;
    }

    public String getKeyWord() {
        return this.f15911m;
    }

    public int getOutTriggerCount() {
        return this.f15920v;
    }

    public PoiItem getPoiItem() {
        if (this.c == 22) {
            return this.f15905e;
        }
        return null;
    }

    public ArrayList<DPoint> getPoints() {
        return this.f15918t;
    }

    public float getRadius() {
        return this.f15910l;
    }

    public String getRegion() {
        return this.f15912n;
    }

    public long getStartTimeMillis() {
        return this.f15913o;
    }

    public int getStatus() {
        return this.f15906f;
    }

    public int getStayTime() {
        return this.x;
    }

    public int getStayTriggerCount() {
        return this.w;
    }

    public int getType() {
        return this.c;
    }

    public boolean isAble() {
        return this.f15909i;
    }

    public boolean isIn() {
        return this.f15915q;
    }

    public boolean isOneSecond() {
        return this.f15917s;
    }

    public boolean isOut() {
        return this.f15916r;
    }

    public boolean isSend() {
        return this.f15907g;
    }

    public void setAble(boolean z10) {
        this.f15909i = z10;
    }

    public void setActivatesAction(String str) {
        this.k = str;
    }

    public void setCenter(DPoint dPoint) {
        this.f15908h = dPoint;
    }

    public void setCurrentLoc(BDLocation bDLocation) {
        this.j = bDLocation;
    }

    public void setCustomId(String str) {
        this.f15903b = str;
    }

    public void setEndTimeMillis(long j) {
        this.f15914p = j;
    }

    public void setFenceId(String str) {
        this.f15902a = str;
    }

    public void setFenceType(int i3) {
        this.c = i3;
    }

    public void setIn(boolean z10) {
        this.f15915q = z10;
    }

    public void setInTriggerCount(int i3) {
        this.f15919u = i3;
    }

    public void setKeyWord(String str) {
        this.f15911m = str;
    }

    public void setOneSecond(boolean z10) {
        this.f15917s = z10;
    }

    public void setOut(boolean z10) {
        this.f15916r = z10;
    }

    public void setOutTriggerCount(int i3) {
        this.f15920v = i3;
    }

    public void setPoiItem(PoiItem poiItem) {
        this.f15905e = poiItem;
    }

    public void setPoints(ArrayList<DPoint> arrayList) {
        this.f15918t = arrayList;
    }

    public void setRadius(float f10) {
        this.f15910l = f10;
    }

    public void setRegion(String str) {
        this.f15912n = str;
    }

    public void setSend(boolean z10) {
        this.f15907g = z10;
    }

    public void setStartTimeMillis(long j) {
        this.f15913o = j;
    }

    public void setStatus(int i3) {
        this.f15906f = i3;
    }

    public void setStayTime(int i3) {
        this.x = i3;
    }

    public void setStayTriggerCount(int i3) {
        this.w = i3;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i3) {
        parcel.writeString(this.f15902a);
        parcel.writeString(this.f15903b);
        parcel.writeString(this.f15911m);
        parcel.writeInt(this.c);
        parcel.writeInt(this.f15906f);
        parcel.writeString(this.k);
        parcel.writeFloat(this.f15910l);
        parcel.writeString(this.f15912n);
        parcel.writeLong(this.f15913o);
        parcel.writeLong(this.f15914p);
        parcel.writeList(this.f15918t);
        parcel.writeParcelable(this.j, i3);
        parcel.writeParcelable(this.f15908h, i3);
        parcel.writeParcelable(this.f15905e, i3);
        parcel.writeParcelable(this.f15904d, i3);
        parcel.writeInt(this.f15919u);
        parcel.writeInt(this.f15920v);
        parcel.writeInt(this.w);
        parcel.writeBooleanArray(new boolean[]{this.f15909i, this.f15907g, this.f15915q, this.f15916r, this.f15917s});
    }

    private GeoFence(Parcel parcel) {
        this.f15906f = 19;
        this.f15907g = false;
        this.f15909i = true;
        this.f15915q = false;
        this.f15916r = false;
        this.f15917s = false;
        this.f15918t = null;
        this.f15919u = 1;
        this.f15920v = 1;
        this.w = 1;
        this.x = 600;
        this.f15902a = parcel.readString();
        this.f15903b = parcel.readString();
        this.f15911m = parcel.readString();
        this.c = parcel.readInt();
        this.f15906f = parcel.readInt();
        this.k = parcel.readString();
        this.f15910l = parcel.readFloat();
        this.f15912n = parcel.readString();
        this.f15913o = parcel.readLong();
        this.f15914p = parcel.readLong();
        ArrayList<DPoint> arrayList = new ArrayList<>();
        try {
            parcel.readList(arrayList, DPoint.class.getClassLoader());
        } catch (Exception e10) {
            e10.printStackTrace();
        }
        if (arrayList.size() == 0) {
            this.f15918t = null;
        } else {
            this.f15918t = arrayList;
        }
        try {
            this.j = (BDLocation) parcel.readParcelable(BDLocation.class.getClassLoader());
        } catch (Exception e11) {
            this.j = null;
            e11.printStackTrace();
        }
        try {
            this.f15908h = (DPoint) parcel.readParcelable(DPoint.class.getClassLoader());
        } catch (Exception e12) {
            this.f15908h = null;
            e12.printStackTrace();
        }
        try {
            this.f15905e = (PoiItem) parcel.readParcelable(PoiItem.class.getClassLoader());
        } catch (Exception e13) {
            this.f15905e = null;
            e13.printStackTrace();
        }
        try {
            this.f15904d = (DistrictItem) parcel.readParcelable(DistrictItem.class.getClassLoader());
        } catch (Exception e14) {
            this.f15904d = null;
            e14.printStackTrace();
        }
        this.f15919u = parcel.readInt();
        this.f15920v = parcel.readInt();
        this.w = parcel.readInt();
        boolean[] zArr = new boolean[5];
        try {
            parcel.readBooleanArray(zArr);
            this.f15909i = zArr[0];
            this.f15907g = zArr[1];
            this.f15915q = zArr[2];
            this.f15916r = zArr[3];
            this.f15917s = zArr[4];
        } catch (Exception unused) {
        }
    }

    public /* synthetic */ GeoFence(Parcel parcel, a aVar) {
        this(parcel);
    }
}
