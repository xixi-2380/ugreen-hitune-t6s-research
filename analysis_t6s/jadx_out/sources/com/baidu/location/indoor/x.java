package com.baidu.location.indoor;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f17209a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f17210b;
    private int c;

    public enum a {
        UNKNOWN(0),
        NORMAL(1);

        private int c;

        a(int i3) {
            this.c = i3;
        }

        public int a() {
            return this.c;
        }
    }

    public x(JSONObject jSONObject) {
        this.f17209a = "";
        this.f17210b = 0;
        this.c = 0;
        try {
            if (jSONObject.has("rect_type")) {
                int iOptInt = jSONObject.optInt("rect_type");
                a aVar = a.NORMAL;
                if ((iOptInt & aVar.a()) == aVar.a()) {
                    this.c = 1;
                } else {
                    this.c = 0;
                }
            }
            if (jSONObject.has("is_support_poi_data")) {
                this.f17210b = jSONObject.optInt("is_support_poi_data");
            }
            if (jSONObject.has("city_code")) {
                this.f17209a = jSONObject.optString("city_code");
            }
        } catch (Exception unused) {
        }
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("OutdoorParkingArea{cityCode='");
        sb2.append(this.f17209a);
        sb2.append("', isSupportPoiData=");
        sb2.append(this.f17210b);
        sb2.append(", isOutdoorParkingRect=");
        return D0.c.m(sb2, this.c, '}');
    }
}
