package com.baidu.mapapi.map;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class MyLocationData {
    public final float accuracy;
    public final float direction;
    public final double latitude;
    public final double longitude;
    public final int satellitesNum;
    public final float speed;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private double f17641a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private double f17642b;
        private float c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private float f17643d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private float f17644e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f17645f;

        public Builder accuracy(float f10) {
            this.f17644e = f10;
            return this;
        }

        public MyLocationData build() {
            return new MyLocationData(this.f17641a, this.f17642b, this.c, this.f17643d, this.f17644e, this.f17645f);
        }

        public Builder direction(float f10) {
            this.f17643d = f10;
            return this;
        }

        public Builder latitude(double d10) {
            this.f17641a = d10;
            return this;
        }

        public Builder longitude(double d10) {
            this.f17642b = d10;
            return this;
        }

        public Builder satellitesNum(int i3) {
            this.f17645f = i3;
            return this;
        }

        public Builder speed(float f10) {
            this.c = f10;
            return this;
        }
    }

    public MyLocationData(double d10, double d11, float f10, float f11, float f12, int i3) {
        this.latitude = d10;
        this.longitude = d11;
        this.speed = f10;
        this.direction = f11;
        this.accuracy = f12;
        this.satellitesNum = i3;
    }
}
