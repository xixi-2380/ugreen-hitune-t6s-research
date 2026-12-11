package com.baidu.location.c;

import android.database.Cursor;
import android.database.MatrixCursor;
import com.baidu.location.Address;
import com.baidu.location.BDLocation;
import com.baidu.location.Poi;
import com.quick.qt.analytics.autotrack.r;
import com.yalantis.ucrop.view.CropImageView;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String[] f16540a = {"CoorType", "Time", "LocType", "Longitude", "Latitude", "Radius", "NetworkLocationType", "Country", "CountryCode", "Province", "City", "CityCode", "District", "Street", "StreetNumber", "PoiList", "LocationDescription"};

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final String f16541a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final String f16542b;
        final boolean c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final boolean f16543d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final boolean f16544e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final int f16545f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final BDLocation f16546g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final boolean f16547h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        final LinkedHashMap<String, Integer> f16548i;

        /* JADX WARN: Multi-variable type inference failed */
        public a(String[] strArr) {
            int i3;
            boolean z10;
            String str;
            String[] strArr2 = strArr;
            int iIntValue = 8;
            int i10 = 0;
            if (strArr2 == null) {
                this.f16541a = null;
                this.f16542b = null;
                this.f16548i = null;
                this.c = false;
                this.f16543d = false;
                this.f16544e = false;
                this.f16546g = null;
                this.f16547h = false;
                this.f16545f = 8;
                return;
            }
            LinkedHashMap<String, Integer> linkedHashMap = new LinkedHashMap<>();
            String str2 = null;
            String strSubstring = null;
            BDLocation bDLocation = null;
            int i11 = 0;
            boolean z11 = false;
            boolean z12 = false;
            boolean z13 = false;
            boolean z14 = false;
            while (i11 < strArr2.length) {
                try {
                    i3 = i10;
                    if (strArr2[i11].equals("-loc")) {
                        try {
                            str2 = strArr2[i11 + 1];
                            int i12 = i3;
                            for (String[] strArrSplit = str2.split("&"); i12 < strArrSplit.length; strArrSplit = strArrSplit) {
                                if (strArrSplit[i12].startsWith("cl=")) {
                                    strSubstring = strArrSplit[i12].substring(3);
                                } else {
                                    if (strArrSplit[i12].startsWith("wf=")) {
                                        String[] strArrSplit2 = strArrSplit[i12].substring(3).split("\\|");
                                        int i13 = i3;
                                        while (i13 < strArrSplit2.length) {
                                            String[] strArrSplit3 = strArrSplit2[i13].split(";");
                                            String[] strArr3 = strArrSplit2;
                                            if (strArrSplit3.length >= 2) {
                                                linkedHashMap.put(strArrSplit3[i3], Integer.valueOf(strArrSplit3[1]));
                                            }
                                            i13++;
                                            strArrSplit2 = strArr3;
                                        }
                                    }
                                    i12++;
                                }
                                i12++;
                            }
                            i11 += 2;
                            strArr2 = strArr;
                            i10 = i3;
                        } catch (Exception unused) {
                            str = str2;
                            z10 = i3;
                            this.f16541a = str;
                            this.f16542b = strSubstring;
                            this.f16548i = linkedHashMap;
                            this.c = z10;
                            this.f16543d = z12;
                            this.f16544e = z13;
                            this.f16545f = iIntValue;
                            this.f16546g = bDLocation;
                            this.f16547h = z14;
                        }
                    } else {
                        if (strArr[i11].equals("-com")) {
                            String[] strArrSplit4 = strArr[i11 + 1].split(";");
                            if (strArrSplit4.length > 0) {
                                BDLocation bDLocation2 = new BDLocation();
                                try {
                                    bDLocation2.setLatitude(Double.valueOf(strArrSplit4[i3]).doubleValue());
                                    bDLocation2.setLongitude(Double.valueOf(strArrSplit4[1]).doubleValue());
                                    bDLocation2.setLocType(Integer.valueOf(strArrSplit4[2]).intValue());
                                    bDLocation2.setNetworkLocationType(strArrSplit4[3]);
                                    bDLocation = bDLocation2;
                                } catch (Exception unused2) {
                                    bDLocation = bDLocation2;
                                    str = str2;
                                    z10 = i3;
                                    this.f16541a = str;
                                    this.f16542b = strSubstring;
                                    this.f16548i = linkedHashMap;
                                    this.c = z10;
                                    this.f16543d = z12;
                                    this.f16544e = z13;
                                    this.f16545f = iIntValue;
                                    this.f16546g = bDLocation;
                                    this.f16547h = z14;
                                }
                            } else {
                                continue;
                            }
                        } else if (strArr[i11].equals("-log")) {
                            if (strArr[i11 + 1].equals("true")) {
                                z11 = true;
                            }
                        } else if (strArr[i11].equals("-rgc")) {
                            if (strArr[i11 + 1].equals("true")) {
                                z13 = true;
                            }
                        } else if (strArr[i11].equals("-poi")) {
                            if (strArr[i11 + 1].equals("true")) {
                                z12 = true;
                            }
                        } else if (strArr[i11].equals("-minap")) {
                            try {
                                iIntValue = Integer.valueOf(strArr[i11 + 1]).intValue();
                            } catch (Exception unused3) {
                            }
                        } else if (strArr[i11].equals("-des") && strArr[i11 + 1].equals("true")) {
                            z14 = true;
                        }
                        i11 += 2;
                        strArr2 = strArr;
                        i10 = i3;
                    }
                } catch (Exception unused4) {
                    i3 = i10;
                }
                this.f16541a = str;
                this.f16542b = strSubstring;
                this.f16548i = linkedHashMap;
                this.c = z10;
                this.f16543d = z12;
                this.f16544e = z13;
                this.f16545f = iIntValue;
                this.f16546g = bDLocation;
                this.f16547h = z14;
            }
            str = !z11 ? null : str2;
            z10 = 1;
            this.f16541a = str;
            this.f16542b = strSubstring;
            this.f16548i = linkedHashMap;
            this.c = z10;
            this.f16543d = z12;
            this.f16544e = z13;
            this.f16545f = iIntValue;
            this.f16546g = bDLocation;
            this.f16547h = z14;
        }
    }

    public static Cursor a(BDLocation bDLocation) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9 = new SimpleDateFormat(r.c, Locale.US).format(new Date(System.currentTimeMillis()));
        String[] strArr = f16540a;
        MatrixCursor matrixCursor = new MatrixCursor(strArr);
        Object[] objArr = new Object[strArr.length];
        objArr[matrixCursor.getColumnIndex("CoorType")] = "gcj02";
        objArr[matrixCursor.getColumnIndex("Time")] = str9;
        objArr[matrixCursor.getColumnIndex("LocType")] = Integer.valueOf(bDLocation.getLocType());
        objArr[matrixCursor.getColumnIndex("Longitude")] = Double.valueOf(bDLocation.getLongitude());
        objArr[matrixCursor.getColumnIndex("Latitude")] = Double.valueOf(bDLocation.getLatitude());
        objArr[matrixCursor.getColumnIndex("Radius")] = Float.valueOf(bDLocation.getRadius());
        objArr[matrixCursor.getColumnIndex("NetworkLocationType")] = bDLocation.getNetworkLocationType();
        Address address = bDLocation.getAddress();
        if (address != null) {
            str2 = address.country;
            str3 = address.countryCode;
            str4 = address.province;
            str5 = address.city;
            str6 = address.cityCode;
            str7 = address.district;
            str8 = address.street;
            str = address.streetNumber;
        } else {
            str = null;
            str2 = null;
            str3 = null;
            str4 = null;
            str5 = null;
            str6 = null;
            str7 = null;
            str8 = null;
        }
        objArr[matrixCursor.getColumnIndex("Country")] = str2;
        objArr[matrixCursor.getColumnIndex("CountryCode")] = str3;
        objArr[matrixCursor.getColumnIndex("Province")] = str4;
        objArr[matrixCursor.getColumnIndex("City")] = str5;
        objArr[matrixCursor.getColumnIndex("CityCode")] = str6;
        objArr[matrixCursor.getColumnIndex("District")] = str7;
        objArr[matrixCursor.getColumnIndex("Street")] = str8;
        objArr[matrixCursor.getColumnIndex("StreetNumber")] = str;
        List<Poi> poiList = bDLocation.getPoiList();
        if (poiList == null) {
            objArr[matrixCursor.getColumnIndex("PoiList")] = null;
        } else {
            StringBuffer stringBuffer = new StringBuffer();
            for (int i3 = 0; i3 < poiList.size(); i3++) {
                Poi poi = poiList.get(i3);
                stringBuffer.append(poi.getId());
                stringBuffer.append(";");
                stringBuffer.append(poi.getName());
                stringBuffer.append(";");
                stringBuffer.append(poi.getRank());
                stringBuffer.append(";|");
            }
            objArr[matrixCursor.getColumnIndex("PoiList")] = stringBuffer.toString();
        }
        objArr[matrixCursor.getColumnIndex("LocationDescription")] = bDLocation.getLocationDescribe();
        matrixCursor.addRow(objArr);
        return matrixCursor;
    }

    /* JADX WARN: Code duplicated, block: B:85:0x01b1  */
    public static BDLocation a(Cursor cursor) {
        ArrayList arrayList;
        BDLocation bDLocation = new BDLocation();
        if (cursor == null || cursor.getCount() <= 0 || !cursor.moveToFirst()) {
            bDLocation.setLocType(67);
            return bDLocation;
        }
        int i3 = cursor.getColumnIndex("LocType") != -1 ? cursor.getInt(cursor.getColumnIndex("LocType")) : 0;
        double d10 = cursor.getColumnIndex("Latitude") != -1 ? cursor.getDouble(cursor.getColumnIndex("Latitude")) : 0.0d;
        double d11 = cursor.getColumnIndex("Longitude") != -1 ? cursor.getDouble(cursor.getColumnIndex("Longitude")) : 0.0d;
        String string = cursor.getColumnIndex("CoorType") != -1 ? cursor.getString(cursor.getColumnIndex("CoorType")) : null;
        String string2 = cursor.getColumnIndex("NetworkLocationType") != -1 ? cursor.getString(cursor.getColumnIndex("NetworkLocationType")) : null;
        float f10 = cursor.getColumnIndex("Radius") != -1 ? cursor.getFloat(cursor.getColumnIndex("Radius")) : CropImageView.DEFAULT_ASPECT_RATIO;
        String string3 = cursor.getColumnIndex("Time") != -1 ? cursor.getString(cursor.getColumnIndex("Time")) : null;
        String string4 = cursor.getColumnIndex("Country") != -1 ? cursor.getString(cursor.getColumnIndex("Country")) : null;
        String string5 = cursor.getColumnIndex("CountryCode") != -1 ? cursor.getString(cursor.getColumnIndex("CountryCode")) : null;
        String string6 = cursor.getColumnIndex("Province") != -1 ? cursor.getString(cursor.getColumnIndex("Province")) : null;
        String str = string2;
        String string7 = cursor.getColumnIndex("City") != -1 ? cursor.getString(cursor.getColumnIndex("City")) : null;
        double d12 = d11;
        double d13 = d10;
        Address addressBuild = new Address.Builder().country(string4).countryCode(string5).province(string6).city(string7).cityCode(cursor.getColumnIndex("CityCode") != -1 ? cursor.getString(cursor.getColumnIndex("CityCode")) : null).district(cursor.getColumnIndex("District") != -1 ? cursor.getString(cursor.getColumnIndex("District")) : null).street(cursor.getColumnIndex("Street") != -1 ? cursor.getString(cursor.getColumnIndex("Street")) : null).streetNumber(cursor.getColumnIndex("StreetNumber") != -1 ? cursor.getString(cursor.getColumnIndex("StreetNumber")) : null).build();
        if (cursor.getColumnIndex("PoiList") != -1) {
            arrayList = new ArrayList();
            String string8 = cursor.getString(cursor.getColumnIndex("PoiList"));
            if (string8 != null) {
                try {
                    for (String str2 : string8.split("\\|")) {
                        String[] strArrSplit = str2.split(";");
                        if (strArrSplit.length >= 3) {
                            arrayList.add(new Poi(strArrSplit[0], strArrSplit[1], Double.valueOf(strArrSplit[2]).doubleValue(), "", ""));
                        }
                    }
                    if (arrayList.size() == 0) {
                        arrayList = null;
                    }
                } catch (Exception unused) {
                    if (arrayList.size() == 0) {
                        arrayList = null;
                    }
                } catch (Throwable th) {
                    arrayList.size();
                    throw th;
                }
            } else if (arrayList.size() == 0) {
                arrayList = null;
            }
        } else {
            arrayList = null;
        }
        String string9 = cursor.getColumnIndex("LocationDescription") != -1 ? cursor.getString(cursor.getColumnIndex("LocationDescription")) : null;
        bDLocation.setTime(string3);
        bDLocation.setRadius(f10);
        bDLocation.setLocType(i3);
        bDLocation.setCoorType(string);
        bDLocation.setLatitude(d13);
        bDLocation.setLongitude(d12);
        bDLocation.setNetworkLocationType(str);
        bDLocation.setAddr(addressBuild);
        bDLocation.setPoiList(arrayList);
        bDLocation.setLocationDescribe(string9);
        return bDLocation;
    }

    public static String a(BDLocation bDLocation, int i3) {
        if (bDLocation == null || bDLocation.getLocType() == 67) {
            return String.format(Locale.CHINA, "&ofl=%s|%d", "1", Integer.valueOf(i3));
        }
        String string = String.format(Locale.CHINA, "&ofl=%s|%d|%f|%f|%d", "1", Integer.valueOf(i3), Double.valueOf(bDLocation.getLongitude()), Double.valueOf(bDLocation.getLatitude()), Integer.valueOf((int) bDLocation.getRadius()));
        if (bDLocation.getAddress() != null) {
            StringBuilder sbR = D0.c.r(string, "&ofaddr=");
            sbR.append(bDLocation.getAddress().address);
            string = sbR.toString();
        }
        if (bDLocation.getPoiList() != null && bDLocation.getPoiList().size() > 0) {
            Poi poi = bDLocation.getPoiList().get(0);
            StringBuilder sbW = androidx.compose.foundation.text.o.w(string);
            Locale locale = Locale.US;
            sbW.append("&ofpoi=" + poi.getId() + "|" + poi.getName());
            string = sbW.toString();
        }
        if (com.baidu.location.e.b.f16805e == null) {
            return string;
        }
        StringBuilder sbW2 = androidx.compose.foundation.text.o.w(string);
        sbW2.append(String.format(Locale.US, "&pack=%s&sdk=%.3f", com.baidu.location.e.b.f16805e, Float.valueOf(9.401f)));
        return sbW2.toString();
    }

    public static String a(BDLocation bDLocation, BDLocation bDLocation2, a aVar) {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(bDLocation2 == null ? "&ofcl=0" : String.format(Locale.US, "&ofcl=1|%f|%f|%d", Double.valueOf(bDLocation2.getLongitude()), Double.valueOf(bDLocation2.getLatitude()), Integer.valueOf((int) bDLocation2.getRadius())));
        stringBuffer.append(bDLocation == null ? "&ofwf=0" : String.format(Locale.US, "&ofwf=1|%f|%f|%d", Double.valueOf(bDLocation.getLongitude()), Double.valueOf(bDLocation.getLatitude()), Integer.valueOf((int) bDLocation.getRadius())));
        stringBuffer.append((aVar == null || !aVar.f16544e) ? "&rgcn=0" : "&rgcn=1");
        stringBuffer.append((aVar == null || !aVar.f16543d) ? "&poin=0" : "&poin=1");
        stringBuffer.append((aVar == null || !aVar.f16547h) ? "&desc=0" : "&desc=1");
        if (aVar != null) {
            Locale locale = Locale.US;
            stringBuffer.append("&aps=" + aVar.f16545f);
        }
        return stringBuffer.toString();
    }

    public static String[] a(com.baidu.location.d.a aVar, com.baidu.location.d.l lVar, BDLocation bDLocation, String str, boolean z10, int i3) {
        ArrayList arrayList = new ArrayList();
        StringBuffer stringBuffer = new StringBuffer();
        if (aVar != null) {
            stringBuffer.append(com.baidu.location.d.b.a().c(aVar));
        }
        if (lVar != null) {
            stringBuffer.append(lVar.a(30));
        }
        if (stringBuffer.length() > 0) {
            if (str != null) {
                stringBuffer.append(str);
            }
            arrayList.add("-loc");
            arrayList.add(stringBuffer.toString());
        }
        if (bDLocation != null) {
            String str2 = String.format(Locale.US, "%f;%f;%d;%s", Double.valueOf(bDLocation.getLatitude()), Double.valueOf(bDLocation.getLongitude()), Integer.valueOf(bDLocation.getLocType()), bDLocation.getNetworkLocationType());
            arrayList.add("-com");
            arrayList.add(str2);
        }
        if (z10) {
            arrayList.add("-log");
            arrayList.add("true");
        }
        if (com.baidu.location.e.o.f16894e.equals("all")) {
            arrayList.add("-rgc");
            arrayList.add("true");
        }
        if (com.baidu.location.e.o.f16898i) {
            arrayList.add("-poi");
            arrayList.add("true");
        }
        if (com.baidu.location.e.o.f16896g) {
            arrayList.add("-des");
            arrayList.add("true");
        }
        arrayList.add("-minap");
        arrayList.add(Integer.toString(i3));
        String[] strArr = new String[arrayList.size()];
        arrayList.toArray(strArr);
        return strArr;
    }
}
