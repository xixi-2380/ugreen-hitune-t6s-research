package com.baidu.platform.comapi.map;

import androidx.appcompat.widget.d1;
import com.yalantis.ucrop.view.CropImageView;
import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class MapStatus implements Serializable {
    public int animationTime;
    public int animationType;
    public boolean bOverlookSpringback;
    public boolean bfpp;
    public double centerPtX;
    public double centerPtY;
    public double centerPtZ;
    public GeoBound geoRound;
    public int hasAnimation;
    public boolean isBirdEye;
    public float level;
    public int minOverlooking;
    public int overlooking;
    public String panoId;
    public float roadOffsetX;
    public float roadOffsetY;
    public int rotation;
    public int streetExt;
    public float streetIndicateAngle;
    public WinRound winRound;
    public float xOffset;
    public float xScreenOffset;
    public float yOffset;
    public float yScreenOffset;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class GeoBound implements Serializable {
        public long left = 0;
        public long right = 0;
        public long top = 0;
        public long bottom = 0;

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || !(obj instanceof GeoBound)) {
                return false;
            }
            GeoBound geoBound = (GeoBound) obj;
            return this.bottom == geoBound.bottom && this.left == geoBound.left && this.right == geoBound.right && this.top == geoBound.top;
        }

        public int hashCode() {
            long j = this.bottom;
            long j2 = this.left;
            int i3 = (((((int) (j ^ (j >>> 32))) + 31) * 31) + ((int) (j2 ^ (j2 >>> 32)))) * 31;
            long j3 = this.right;
            int i10 = (i3 + ((int) (j3 ^ (j3 >>> 32)))) * 31;
            long j9 = this.top;
            return i10 + ((int) ((j9 >>> 32) ^ j9));
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class WinRound implements Serializable {
        public int left = 0;
        public int right = 0;
        public int top = 0;
        public int bottom = 0;

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || !(obj instanceof WinRound)) {
                return false;
            }
            WinRound winRound = (WinRound) obj;
            return this.bottom == winRound.bottom && this.left == winRound.left && this.right == winRound.right && this.top == winRound.top;
        }

        public int hashCode() {
            return ((((((this.bottom + 31) * 31) + this.left) * 31) + this.right) * 31) + this.top;
        }
    }

    public MapStatus() {
        this.animationType = 0;
        this.level = -1.0f;
        this.rotation = -1;
        this.overlooking = -1;
        this.centerPtX = -1.0d;
        this.centerPtY = -1.0d;
        this.centerPtZ = 0.0d;
        this.xOffset = CropImageView.DEFAULT_ASPECT_RATIO;
        this.yOffset = CropImageView.DEFAULT_ASPECT_RATIO;
        this.winRound = new WinRound();
        this.geoRound = new GeoBound();
        this.bfpp = false;
        this.panoId = "";
        this.streetIndicateAngle = CropImageView.DEFAULT_ASPECT_RATIO;
        this.isBirdEye = false;
        this.streetExt = 0;
        this.roadOffsetX = CropImageView.DEFAULT_ASPECT_RATIO;
        this.roadOffsetY = CropImageView.DEFAULT_ASPECT_RATIO;
        this.bOverlookSpringback = false;
        this.minOverlooking = -1;
        this.xScreenOffset = CropImageView.DEFAULT_ASPECT_RATIO;
        this.yScreenOffset = CropImageView.DEFAULT_ASPECT_RATIO;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof MapStatus)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        MapStatus mapStatus = (MapStatus) obj;
        if (this.centerPtX != mapStatus.centerPtX || this.centerPtY != mapStatus.centerPtY || this.centerPtZ != mapStatus.centerPtZ || this.bfpp != mapStatus.bfpp) {
            return false;
        }
        GeoBound geoBound = this.geoRound;
        if (geoBound == null) {
            if (mapStatus.geoRound != null) {
                return false;
            }
        } else if (!geoBound.equals(mapStatus.geoRound)) {
            return false;
        }
        if (Float.floatToIntBits(this.level) != Float.floatToIntBits(mapStatus.level) || this.overlooking != mapStatus.overlooking || this.rotation != mapStatus.rotation || this.yOffset != mapStatus.yOffset || this.xOffset != mapStatus.xOffset || this.xScreenOffset != mapStatus.xScreenOffset || this.yScreenOffset != mapStatus.yScreenOffset) {
            return false;
        }
        WinRound winRound = this.winRound;
        if (winRound == null) {
            if (mapStatus.winRound != null) {
                return false;
            }
        } else if (!winRound.equals(mapStatus.winRound)) {
            return false;
        }
        return true;
    }

    public int hashCode() {
        double d10 = (((((((this.centerPtX + 31.0d) * 31.0d) + this.centerPtY) * 31.0d) + this.centerPtZ) * 31.0d) + (this.bfpp ? 1.0d : 0.0d)) * 31.0d;
        GeoBound geoBound = this.geoRound;
        double dHashCode = (((((((d10 + ((double) (geoBound == null ? 0 : geoBound.hashCode()))) * 31.0d) + ((double) Float.floatToIntBits(this.level))) * 31.0d) + ((double) this.overlooking)) * 31.0d) + ((double) this.rotation)) * 31.0d;
        WinRound winRound = this.winRound;
        return (int) (dHashCode + ((double) (winRound != null ? winRound.hashCode() : 0)));
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("MapStatus{level=");
        sb2.append(this.level);
        sb2.append(", rotation=");
        sb2.append(this.rotation);
        sb2.append(", overlooking=");
        sb2.append(this.overlooking);
        sb2.append(", centerPtX=");
        sb2.append(this.centerPtX);
        sb2.append(", centerPtY=");
        sb2.append(this.centerPtY);
        sb2.append(", centerPtZ=");
        sb2.append(this.centerPtZ);
        sb2.append(", winRound=");
        sb2.append(this.winRound);
        sb2.append(", geoRound=");
        sb2.append(this.geoRound);
        sb2.append(", xOffset=");
        sb2.append(this.xOffset);
        sb2.append(", yOffset=");
        sb2.append(this.yOffset);
        sb2.append(", bfpp=");
        sb2.append(this.bfpp);
        sb2.append(", panoId='");
        sb2.append(this.panoId);
        sb2.append("', streetIndicateAngle=");
        sb2.append(this.streetIndicateAngle);
        sb2.append(", isBirdEye=");
        sb2.append(this.isBirdEye);
        sb2.append(", streetExt=");
        sb2.append(this.streetExt);
        sb2.append(", roadOffsetX=");
        sb2.append(this.roadOffsetX);
        sb2.append(", roadOffsetY=");
        sb2.append(this.roadOffsetY);
        sb2.append(", xScreenOffset=");
        sb2.append(this.xScreenOffset);
        sb2.append(", yScreenOffset=");
        return d1.q(sb2, this.yScreenOffset, '}');
    }

    public MapStatus(MapStatus mapStatus) {
        this.animationType = 0;
        this.level = mapStatus.level;
        this.rotation = mapStatus.rotation;
        this.overlooking = mapStatus.overlooking;
        this.centerPtX = mapStatus.centerPtX;
        this.centerPtY = mapStatus.centerPtY;
        this.centerPtZ = mapStatus.centerPtZ;
        this.xOffset = mapStatus.xOffset;
        this.yOffset = mapStatus.yOffset;
        this.winRound = mapStatus.winRound;
        this.geoRound = mapStatus.geoRound;
        this.bfpp = mapStatus.bfpp;
        this.panoId = mapStatus.panoId;
        this.streetIndicateAngle = mapStatus.streetIndicateAngle;
        this.isBirdEye = mapStatus.isBirdEye;
        this.streetExt = mapStatus.streetExt;
        this.roadOffsetX = mapStatus.roadOffsetX;
        this.roadOffsetY = mapStatus.roadOffsetY;
        this.bOverlookSpringback = mapStatus.bOverlookSpringback;
        this.minOverlooking = mapStatus.minOverlooking;
        this.xScreenOffset = mapStatus.xScreenOffset;
        this.yScreenOffset = mapStatus.yScreenOffset;
    }
}
