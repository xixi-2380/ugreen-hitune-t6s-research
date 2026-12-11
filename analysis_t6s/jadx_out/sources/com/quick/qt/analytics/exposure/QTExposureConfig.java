package com.quick.qt.analytics.exposure;

import android.view.View;
import com.quick.qt.commonsdk.statistics.common.MLog;
import com.yalantis.ucrop.view.CropImageView;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class QTExposureConfig {
    private static final long DEFAULT_DELAY_TIME = 0;
    private static final long DEFAULT_MIN_DURATION = 300;
    private static final float DEFAULT_MIN_VISIBLE_RATIO = 0.5f;
    private ExposureCallback callback;
    private long delayTime;
    private long minDuration;
    private float minVisibleRatio;
    private boolean repeated;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class Builder {
        private ExposureCallback callback;
        private float minVisibleRatio = 0.5f;
        private long minDuration = QTExposureConfig.DEFAULT_MIN_DURATION;
        private long delayTime = 0;
        private boolean repeated = true;

        public QTExposureConfig build() {
            return new QTExposureConfig(this);
        }

        public Builder setCallback(ExposureCallback exposureCallback) {
            this.callback = exposureCallback;
            return this;
        }

        public Builder setDelayTime(long j) {
            this.delayTime = j;
            return this;
        }

        public Builder setMinDuration(long j) {
            if (j >= QTExposureConfig.DEFAULT_MIN_DURATION) {
                this.minDuration = j;
                return this;
            }
            MLog.w("minDuration must be greater than or equal to 300");
            this.minDuration = QTExposureConfig.DEFAULT_MIN_DURATION;
            return this;
        }

        public Builder setMinVisibleRatio(float f10) {
            if (f10 >= CropImageView.DEFAULT_ASPECT_RATIO && f10 <= 1.0f) {
                this.minVisibleRatio = f10;
                return this;
            }
            MLog.w("minVisibleRatio must be greater than or equal to 0 and less than or equal to 1");
            this.minDuration = QTExposureConfig.DEFAULT_MIN_DURATION;
            return this;
        }

        public Builder setRepeated(boolean z10) {
            this.repeated = z10;
            return this;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public interface ExposureCallback {
        void onExposure(View view);
    }

    public QTExposureConfig(Builder builder) {
        this.minVisibleRatio = builder.minVisibleRatio;
        this.minDuration = builder.minDuration;
        this.callback = builder.callback;
        this.repeated = builder.repeated;
        this.delayTime = builder.delayTime;
    }

    public ExposureCallback getCallback() {
        return this.callback;
    }

    public long getDelayTime() {
        return this.delayTime;
    }

    public long getMinDuration() {
        return this.minDuration;
    }

    public float getMinVisibleRatio() {
        return this.minVisibleRatio;
    }

    public boolean isRepeated() {
        return this.repeated;
    }

    public void setCallback(ExposureCallback exposureCallback) {
        this.callback = exposureCallback;
    }

    public void setDelayTime(long j) {
        this.delayTime = j;
    }

    public void setMinDuration(long j) {
        this.minDuration = j;
    }

    public void setMinVisibleRatio(float f10) {
        this.minVisibleRatio = f10;
    }

    public void setRepeated(boolean z10) {
        this.repeated = z10;
    }
}
