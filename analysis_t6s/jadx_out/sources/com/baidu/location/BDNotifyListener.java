package com.baidu.location;

import android.util.Log;
import com.baidu.location.notify.NotifyCache;
import com.yalantis.ucrop.view.CropImageView;

/* JADX INFO: loaded from: classes.dex */
public abstract class BDNotifyListener {
    public double mLatitude = Double.MIN_VALUE;
    public double mLongitude = Double.MIN_VALUE;
    public float mRadius = CropImageView.DEFAULT_ASPECT_RATIO;
    public float differDistance = CropImageView.DEFAULT_ASPECT_RATIO;
    public String mCoorType = null;
    public double mLatitudeC = Double.MIN_VALUE;
    public double mLongitudeC = Double.MIN_VALUE;
    public int Notified = 0;
    public boolean isAdded = false;
    public NotifyCache mNotifyCache = null;

    public void SetNotifyLocation(double d10, double d11, float f10, String str) {
        this.mLatitude = d10;
        this.mLongitude = d11;
        if (f10 < CropImageView.DEFAULT_ASPECT_RATIO) {
            this.mRadius = 200.0f;
        } else {
            this.mRadius = f10;
        }
        if (str.equals("gcj02") || str.equals("bd09") || str.equals("bd09ll") || str.equals("gps")) {
            this.mCoorType = str;
        } else {
            this.mCoorType = "gcj02";
        }
        if (this.mCoorType.equals("gcj02")) {
            this.mLatitudeC = this.mLatitude;
            this.mLongitudeC = this.mLongitude;
        }
        if (this.isAdded) {
            this.Notified = 0;
            this.mNotifyCache.b(this);
        }
    }

    public void onNotify(BDLocation bDLocation, float f10) {
        Log.d("baidu_location_service", "new location, not far from the destination..." + f10);
    }
}
