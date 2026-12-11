package com.baidu.platform.comapi.basestruct;

import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class Point implements Serializable {
    public double doubleX;
    public double doubleY;
    public int x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public int f18612y;

    public Point() {
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Point point = (Point) obj;
        return getDoubleX() == point.getDoubleX() && getIntX() == point.getIntX() && getDoubleY() == point.getDoubleY() && getIntY() == point.getIntY() && getDoubleY() == point.getDoubleY();
    }

    public double getDoubleX() {
        return this.doubleX;
    }

    public double getDoubleY() {
        return this.doubleY;
    }

    public int getIntX() {
        return this.x;
    }

    public int getIntY() {
        return this.f18612y;
    }

    public int getmPtx() {
        return this.x;
    }

    public int getmPty() {
        return this.f18612y;
    }

    public int hashCode() {
        return getIntY() + ((getIntX() + 31) * 31);
    }

    public void setDoubleX(double d10) {
        this.doubleX = d10;
    }

    public void setDoubleY(double d10) {
        this.doubleY = d10;
    }

    public void setIntX(int i3) {
        this.x = i3;
    }

    public void setIntY(int i3) {
        this.f18612y = i3;
    }

    public void setTo(double d10, double d11) {
        setDoubleX(d10);
        setDoubleY(d11);
    }

    public void setmPtx(int i3) {
        this.x = i3;
    }

    public void setmPty(int i3) {
        this.f18612y = i3;
    }

    public String toQuery() {
        return String.format("(%d,%d)", Integer.valueOf(getIntX()), Integer.valueOf(getIntY()));
    }

    public String toString() {
        return "Point [x=" + getDoubleX() + ", y=" + getDoubleY() + "]";
    }

    public Point(int i3, int i10) {
        this.x = i3;
        this.f18612y = i10;
        this.doubleX = i3;
        this.doubleY = i10;
    }

    public void setTo(Point point) {
        if (point != null) {
            setDoubleX(point.getDoubleX());
            setDoubleY(point.getDoubleY());
        }
    }

    public Point(double d10, double d11) {
        this.x = (int) d10;
        this.f18612y = (int) d11;
        this.doubleX = d10;
        this.doubleY = d11;
    }

    public Point(Point point) {
        if (point != null) {
            this.doubleX = point.getDoubleX();
            this.doubleY = point.getDoubleY();
            this.x = point.getIntX();
            this.f18612y = point.getIntY();
        }
    }
}
