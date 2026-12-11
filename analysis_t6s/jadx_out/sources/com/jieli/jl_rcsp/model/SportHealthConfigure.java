package com.jieli.jl_rcsp.model;

import com.google.android.exoplayer2.AbstractC1141j;
import com.jieli.jl_rcsp.util.CHexConver;
import com.jieli.jl_rcsp.util.RcspUtil;
import p167n.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class SportHealthConfigure {
    public static final int CONFIGURE_TYPE_ALTITUDE = 3;
    public static final int CONFIGURE_TYPE_BLOOD_OXYGEN = 2;
    public static final int CONFIGURE_TYPE_COMBINE_FUNC = 255;
    public static final int CONFIGURE_TYPE_GPS = 4;
    public static final int CONFIGURE_TYPE_GSENSOR = 0;
    public static final int CONFIGURE_TYPE_RATE = 1;
    public static final int CONFIGURE_TYPE_SPORT_MODE = 254;
    private AltitudeFunc altitudeFunc;
    private BloodOxygenFunc bloodOxygenFunc;
    private CombineFunc combineFunc;
    private GSensorFunc gSensorFunc;
    private GPSFunc gpsFunc;
    private RateFunc rateFunc;
    private SportModeFunc sportModeFunc;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class AltitudeFunc extends BaseFunc {
        private boolean isOpen;

        public AltitudeFunc(int i3, byte[] bArr) throws RuntimeException {
            super(3, i3, bArr);
        }

        public boolean isOpen() {
            return this.isOpen;
        }

        @Override // com.jieli.jl_rcsp.model.SportHealthConfigure.BaseFunc
        public void parseData(int i3, byte[] bArr) throws RuntimeException {
            if (i3 != 0) {
                throw new RuntimeException(B.b(i3, "Unsupported version :  "));
            }
            if (bArr != null) {
                if (bArr.length >= 1) {
                    this.isOpen = (bArr[0] & 1) == 1;
                    return;
                }
            }
            throw new RuntimeException(getClass().getSimpleName() + " : Data exception : " + CHexConver.byte2HexStr(bArr));
        }

        public String toString() {
            return AbstractC1141j.q(new StringBuilder("AltitudeFunc{isOpen="), this.isOpen, "} ");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static abstract class BaseFunc {
        private final int type;

        public BaseFunc(int i3, int i10, byte[] bArr) throws RuntimeException {
            this.type = i3;
            parseData(i10, bArr);
        }

        public int getType() {
            return this.type;
        }

        public abstract void parseData(int i3, byte[] bArr) throws RuntimeException;
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class BloodOxygenFunc extends BaseFunc {
        private boolean isOpen;

        public BloodOxygenFunc(int i3, byte[] bArr) throws RuntimeException {
            super(2, i3, bArr);
        }

        public boolean isOpen() {
            return this.isOpen;
        }

        @Override // com.jieli.jl_rcsp.model.SportHealthConfigure.BaseFunc
        public void parseData(int i3, byte[] bArr) throws RuntimeException {
            if (i3 != 0) {
                throw new RuntimeException(B.b(i3, "Unsupported version :  "));
            }
            if (bArr != null) {
                if (bArr.length >= 1) {
                    this.isOpen = (bArr[0] & 1) == 1;
                    return;
                }
            }
            throw new RuntimeException(getClass().getSimpleName() + " : Data exception : " + CHexConver.byte2HexStr(bArr));
        }

        public String toString() {
            return AbstractC1141j.q(new StringBuilder("BloodOxygenFunc{isOpen="), this.isOpen, "} ");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class CombineFunc extends BaseFunc {
        private boolean isSupportAutoPressureDetection;
        private boolean isSupportFallDetection;
        private boolean isSupportHealthMonitoring;
        private boolean isSupportPersonalInfo;
        private boolean isSupportSedentaryReminder;
        private boolean isSupportSensorSettings;
        private boolean isSupportSleepDetection;
        private boolean isSupportSportRateReminder;

        public CombineFunc(int i3, byte[] bArr) throws RuntimeException {
            super(255, i3, bArr);
        }

        public boolean isSupportAutoPressureDetection() {
            return this.isSupportAutoPressureDetection;
        }

        public boolean isSupportFallDetection() {
            return this.isSupportFallDetection;
        }

        public boolean isSupportHealthMonitoring() {
            return this.isSupportHealthMonitoring;
        }

        public boolean isSupportPersonalInfo() {
            return this.isSupportPersonalInfo;
        }

        public boolean isSupportSedentaryReminder() {
            return this.isSupportSedentaryReminder;
        }

        public boolean isSupportSensorSettings() {
            return this.isSupportSensorSettings;
        }

        public boolean isSupportSleepDetection() {
            return this.isSupportSleepDetection;
        }

        public boolean isSupportSportRateReminder() {
            return this.isSupportSportRateReminder;
        }

        @Override // com.jieli.jl_rcsp.model.SportHealthConfigure.BaseFunc
        public void parseData(int i3, byte[] bArr) throws RuntimeException {
            if (i3 != 0) {
                throw new RuntimeException(B.b(i3, "Unsupported version :  "));
            }
            if (bArr != null) {
                if (bArr.length >= 1) {
                    byte b10 = bArr[0];
                    this.isSupportHealthMonitoring = (b10 & 1) == 1;
                    this.isSupportPersonalInfo = ((b10 >> 1) & 1) == 1;
                    this.isSupportSleepDetection = ((b10 >> 2) & 1) == 1;
                    this.isSupportSedentaryReminder = ((b10 >> 3) & 1) == 1;
                    this.isSupportSportRateReminder = ((b10 >> 4) & 1) == 1;
                    this.isSupportAutoPressureDetection = ((b10 >> 5) & 1) == 1;
                    this.isSupportFallDetection = ((b10 >> 6) & 1) == 1;
                    this.isSupportSensorSettings = ((b10 >> 7) & 1) == 1;
                    return;
                }
            }
            throw new RuntimeException(getClass().getSimpleName() + " : Data exception : " + CHexConver.byte2HexStr(bArr));
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder("CombineFunc{isSupportHealthMonitoring=");
            sb2.append(this.isSupportHealthMonitoring);
            sb2.append(", isSupportPersonalInfo=");
            sb2.append(this.isSupportPersonalInfo);
            sb2.append(", isSupportSleepDetection=");
            sb2.append(this.isSupportSleepDetection);
            sb2.append(", isSupportSedentaryReminder=");
            sb2.append(this.isSupportSedentaryReminder);
            sb2.append(", isSupportSportRateReminder=");
            sb2.append(this.isSupportSportRateReminder);
            sb2.append(", isSupportAutoPressureDetection=");
            sb2.append(this.isSupportAutoPressureDetection);
            sb2.append(", isSupportFallDetection=");
            sb2.append(this.isSupportFallDetection);
            sb2.append(", isSupportSensorSettings=");
            return AbstractC1141j.q(sb2, this.isSupportSensorSettings, "} ");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class GPSFunc extends BaseFunc {
        private boolean isOpen;

        public GPSFunc(int i3, byte[] bArr) throws RuntimeException {
            super(4, i3, bArr);
        }

        public boolean isOpen() {
            return this.isOpen;
        }

        @Override // com.jieli.jl_rcsp.model.SportHealthConfigure.BaseFunc
        public void parseData(int i3, byte[] bArr) throws RuntimeException {
            if (i3 != 0) {
                throw new RuntimeException(B.b(i3, "Unsupported version :  "));
            }
            if (bArr != null) {
                if (bArr.length >= 1) {
                    this.isOpen = (bArr[0] & 1) == 1;
                    return;
                }
            }
            throw new RuntimeException(getClass().getSimpleName() + " : Data exception : " + CHexConver.byte2HexStr(bArr));
        }

        public String toString() {
            return AbstractC1141j.q(new StringBuilder("GPSFunc{isOpen="), this.isOpen, "} ");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class GSensorFunc extends BaseFunc {
        private boolean isEnableSportStep;
        private boolean isOpen;

        public GSensorFunc(int i3, byte[] bArr) throws RuntimeException {
            super(0, i3, bArr);
        }

        public boolean isEnableSportStep() {
            return this.isEnableSportStep;
        }

        public boolean isOpen() {
            return this.isOpen;
        }

        @Override // com.jieli.jl_rcsp.model.SportHealthConfigure.BaseFunc
        public void parseData(int i3, byte[] bArr) throws RuntimeException {
            if (i3 != 0) {
                throw new RuntimeException(B.b(i3, "Unsupported version :  "));
            }
            if (bArr != null) {
                if (bArr.length >= 1) {
                    byte b10 = bArr[0];
                    this.isOpen = (b10 & 1) == 1;
                    this.isEnableSportStep = ((b10 >> 1) & 1) == 1;
                    return;
                }
            }
            throw new RuntimeException(getClass().getSimpleName() + " : Data exception : " + CHexConver.byte2HexStr(bArr));
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder("GSensorFunc{, isOpen=");
            sb2.append(this.isOpen);
            sb2.append(", isEnableSportStep=");
            return AbstractC1141j.q(sb2, this.isEnableSportStep, "} ");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class RateFunc extends BaseFunc {
        private boolean isEnableContinuousTest;
        private boolean isOpen;

        public RateFunc(int i3, byte[] bArr) throws RuntimeException {
            super(1, i3, bArr);
        }

        public boolean isEnableContinuousTest() {
            return this.isEnableContinuousTest;
        }

        public boolean isOpen() {
            return this.isOpen;
        }

        @Override // com.jieli.jl_rcsp.model.SportHealthConfigure.BaseFunc
        public void parseData(int i3, byte[] bArr) throws RuntimeException {
            if (i3 != 0) {
                throw new RuntimeException(B.b(i3, "Unsupported version :  "));
            }
            if (bArr != null) {
                if (bArr.length >= 1) {
                    byte b10 = bArr[0];
                    this.isOpen = (b10 & 1) == 1;
                    this.isEnableContinuousTest = ((b10 >> 1) & 1) == 1;
                    return;
                }
            }
            throw new RuntimeException(getClass().getSimpleName() + " : Data exception : " + CHexConver.byte2HexStr(bArr));
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder("RateFunc{isOpen=");
            sb2.append(this.isOpen);
            sb2.append(", isEnableContinuousTest=");
            return AbstractC1141j.q(sb2, this.isEnableContinuousTest, "} ");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class SportModeFunc extends BaseFunc {
        private boolean isSupportCount;
        private boolean isSupportInDoor;
        private boolean isSupportOutDoor;
        private boolean isSupportRecord;

        public SportModeFunc(int i3, byte[] bArr) throws RuntimeException {
            super(254, i3, bArr);
        }

        public boolean isSupportCount() {
            return this.isSupportCount;
        }

        public boolean isSupportInDoor() {
            return this.isSupportInDoor;
        }

        public boolean isSupportOutDoor() {
            return this.isSupportOutDoor;
        }

        public boolean isSupportRecord() {
            return this.isSupportRecord;
        }

        @Override // com.jieli.jl_rcsp.model.SportHealthConfigure.BaseFunc
        public void parseData(int i3, byte[] bArr) throws RuntimeException {
            if (i3 != 0) {
                throw new RuntimeException(B.b(i3, "Unsupported version :  "));
            }
            if (bArr != null) {
                if (bArr.length >= 1) {
                    byte b10 = bArr[0];
                    this.isSupportRecord = (b10 & 1) == 1;
                    this.isSupportCount = ((b10 >> 1) & 1) == 1;
                    this.isSupportOutDoor = ((b10 >> 2) & 1) == 1;
                    this.isSupportInDoor = ((b10 >> 3) & 1) == 1;
                    return;
                }
            }
            throw new RuntimeException(getClass().getSimpleName() + " : Data exception : " + CHexConver.byte2HexStr(bArr));
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder("SportModeFunc{isSupportRecord=");
            sb2.append(this.isSupportRecord);
            sb2.append(", isSupportCount=");
            sb2.append(this.isSupportCount);
            sb2.append(", isSupportOutDoor=");
            sb2.append(this.isSupportOutDoor);
            sb2.append(", isSupportInDoor=");
            return AbstractC1141j.q(sb2, this.isSupportInDoor, "} ");
        }
    }

    public SportHealthConfigure(int i3, byte[] bArr) throws RuntimeException {
        parseData(i3, bArr);
    }

    private void parseData(int i3, byte[] bArr) throws RuntimeException {
        if (i3 != 0) {
            throw new RuntimeException(B.b(i3, "Unsupported version :  "));
        }
        if (bArr == null || bArr.length < 2) {
            throw new RuntimeException("Data exception : " + CHexConver.byte2HexStr(bArr));
        }
        for (LtvBean ltvBean : RcspUtil.parseLTVData(bArr)) {
            byte[] data = ltvBean.getData();
            int type = ltvBean.getType();
            if (type == 254) {
                this.sportModeFunc = new SportModeFunc(i3, data);
            } else if (type == 255) {
                this.combineFunc = new CombineFunc(i3, data);
            } else if (type == 0) {
                this.gSensorFunc = new GSensorFunc(i3, data);
            } else if (type == 1) {
                this.rateFunc = new RateFunc(i3, data);
            } else if (type == 2) {
                this.bloodOxygenFunc = new BloodOxygenFunc(i3, data);
            } else if (type == 3) {
                this.altitudeFunc = new AltitudeFunc(i3, data);
            } else if (type == 4) {
                this.gpsFunc = new GPSFunc(i3, data);
            }
        }
    }

    public AltitudeFunc getAltitudeFunc() {
        return this.altitudeFunc;
    }

    public BloodOxygenFunc getBloodOxygenFunc() {
        return this.bloodOxygenFunc;
    }

    public CombineFunc getCombineFunc() {
        return this.combineFunc;
    }

    public GSensorFunc getGSensorFunc() {
        return this.gSensorFunc;
    }

    public GPSFunc getGpsFunc() {
        return this.gpsFunc;
    }

    public RateFunc getRateFunc() {
        return this.rateFunc;
    }

    public SportModeFunc getSportModeFunc() {
        return this.sportModeFunc;
    }

    public boolean isExistAltitude() {
        return this.altitudeFunc != null;
    }

    public boolean isExistBloodOxygen() {
        return this.bloodOxygenFunc != null;
    }

    public boolean isExistGSensor() {
        return this.gSensorFunc != null;
    }

    public boolean isExistGps() {
        return this.gpsFunc != null;
    }

    public boolean isExistRate() {
        return this.rateFunc != null;
    }

    public String toString() {
        return "SportHealthConfigure{gSensorFunc=" + this.gSensorFunc + ", rateFunc=" + this.rateFunc + ",bloodOxygenFunc=" + this.bloodOxygenFunc + ",altitudeFunc=" + this.altitudeFunc + ",gpsFunc=" + this.gpsFunc + ",sportModeFunc=" + this.sportModeFunc + ",combineFunc=" + this.combineFunc + '}';
    }
}
