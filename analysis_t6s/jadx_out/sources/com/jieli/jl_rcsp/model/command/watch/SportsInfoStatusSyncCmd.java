package com.jieli.jl_rcsp.model.command.watch;

import D0.c;
import androidx.appcompat.widget.d1;
import com.jieli.jl_rcsp.exception.ParseDataException;
import com.jieli.jl_rcsp.interfaces.cmd.IDataOp;
import com.jieli.jl_rcsp.model.base.BaseParameter;
import com.jieli.jl_rcsp.model.base.CommandBase;
import com.jieli.jl_rcsp.model.base.CommonResponse;
import com.jieli.jl_rcsp.util.CHexConver;
import com.jieli.jl_rcsp.util.RcspUtil;
import com.yalantis.ucrop.view.CropImageView;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.Locale;
import p167n.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class SportsInfoStatusSyncCmd extends CommandBase<Param, Response> {
    public static final byte OP_APP_STOP_SPORTS = 2;
    public static final byte OP_FIRMWARE_STOP_SPORTS = 3;
    public static final byte OP_PAUSE_SPORTS = 4;
    public static final byte OP_READ_REAL_DATA = 6;
    public static final byte OP_READ_SPORTS_INFO = 0;
    public static final byte OP_RESUME_SPORTS = 5;
    public static final byte OP_SET_REAL_DATA_READ_INTERVAL = 7;
    public static final byte OP_START_SPORTS = 1;
    public static final byte SPORTS_STATUS_RUNNING = 1;
    public static final byte SPORTS_STATUS_STOP = 0;
    public static final byte SPORTS_TYPE_INDOOR = 2;
    public static final byte SPORTS_TYPE_OUTDOOR = 1;

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class AppStopSportsParam extends Param {
        public AppStopSportsParam(byte[] bArr) throws ParseDataException {
            super(bArr);
        }

        @Override // com.jieli.jl_rcsp.model.command.watch.SportsInfoStatusSyncCmd.Param
        public int getParamType() {
            return 2;
        }

        public AppStopSportsParam() {
            super((byte) 2, new byte[0]);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class AppStopSportsResponse extends Response {
        public short fileId;
        public int fileSize;
        public int restoreTime;
        public int stopTime;
        public byte[] strengthIntervalTimer;

        public AppStopSportsResponse(byte[] bArr) throws ParseDataException {
            super(bArr);
        }

        private static byte[] convertResponseData(int i3, int i10, short s10, int i11, byte[] bArr) {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                byteArrayOutputStream.write(CHexConver.intToBigBytes(i3));
                byteArrayOutputStream.write(CHexConver.intToBigBytes(i10));
                byteArrayOutputStream.write(CHexConver.shortToBigBytes(s10));
                byteArrayOutputStream.write(CHexConver.int2byte2(i11));
                if (bArr != null && bArr.length > 0) {
                    byteArrayOutputStream.write(bArr);
                }
            } catch (IOException e10) {
                e10.printStackTrace();
            }
            return byteArrayOutputStream.toByteArray();
        }

        @Override // com.jieli.jl_rcsp.model.command.watch.SportsInfoStatusSyncCmd.Response
        public int getResponseType() {
            return 2;
        }

        @Override // com.jieli.jl_rcsp.model.command.watch.SportsInfoStatusSyncCmd.Response, com.jieli.jl_rcsp.interfaces.cmd.IDataOp
        public int parse(byte[] bArr) {
            this.strengthIntervalTimer = new byte[0];
            int i3 = super.parse(bArr);
            if (i3 <= 0) {
                return 0;
            }
            byte[] responseData = getResponseData();
            if (responseData != null && responseData.length != 0) {
                if (responseData.length < 12) {
                    return -1;
                }
                this.stopTime = CHexConver.bytesToInt(responseData, 0, 4);
                this.restoreTime = CHexConver.bytesToInt(responseData, 4, 4);
                this.fileId = CHexConver.bytesToShort(responseData, 8);
                this.fileSize = CHexConver.bytesToInt(responseData, 10, 2);
                if (12 < responseData.length) {
                    int length = responseData.length - 12;
                    byte[] bArr2 = new byte[length];
                    this.strengthIntervalTimer = bArr2;
                    System.arraycopy(responseData, 12, bArr2, 0, length);
                }
            }
            return i3;
        }

        @Override // com.jieli.jl_rcsp.model.base.CommonResponse
        public String toString() {
            return "AppStopExerciseResponse{stopTime=" + this.stopTime + ", restoreTime=" + this.restoreTime + ", strengthIntervalTimer=" + Arrays.toString(this.strengthIntervalTimer) + '}';
        }

        public AppStopSportsResponse(int i3, int i10, short s10, int i11, byte[] bArr) {
            super(2, convertResponseData(i3, i10, s10, i11, bArr));
            this.stopTime = i3;
            this.restoreTime = i10;
            this.fileId = s10;
            this.fileSize = i11;
            this.strengthIntervalTimer = bArr;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class PauseSportsParam extends Param {
        public PauseSportsParam(byte[] bArr) throws ParseDataException {
            super(bArr);
        }

        @Override // com.jieli.jl_rcsp.model.command.watch.SportsInfoStatusSyncCmd.Param
        public int getParamType() {
            return 4;
        }

        public PauseSportsParam() {
            super((byte) 4, new byte[0]);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class ReadRealDataParam extends Param {
        public ReadRealDataParam(byte[] bArr) throws ParseDataException {
            super(bArr);
        }

        @Override // com.jieli.jl_rcsp.model.command.watch.SportsInfoStatusSyncCmd.Param
        public int getParamType() {
            return 6;
        }

        public ReadRealDataParam() {
            super((byte) 6, new byte[0]);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class ReadRealDataResponse extends Response {
        public float distance;
        public int duration;
        public int exerciseStatus;
        public int heartRate;
        public int kcal;
        public float pace;
        public float speed;
        public int step;
        public int stepFreq;
        public int stride;
        public byte version;

        public ReadRealDataResponse(byte[] bArr) throws ParseDataException {
            super(bArr);
        }

        private static byte[] convertResponseData(byte b10, int i3, float f10, int i10, float f11, int i11, int i12, int i13, int i14, int i15) {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                byteArrayOutputStream.write(b10);
                byteArrayOutputStream.write(CHexConver.intToBigBytes(i3));
                byteArrayOutputStream.write(CHexConver.int2byte2((int) f10));
                byteArrayOutputStream.write(CHexConver.intToBigBytes(i10));
                byteArrayOutputStream.write(CHexConver.int2byte2((int) f11));
                byteArrayOutputStream.write(CHexConver.int2byte2(i11));
                byteArrayOutputStream.write(CHexConver.int2byte2(i12));
                byteArrayOutputStream.write(CHexConver.int2byte2(i13));
                byteArrayOutputStream.write(i14);
                byteArrayOutputStream.write(i15);
            } catch (IOException e10) {
                e10.printStackTrace();
            }
            return byteArrayOutputStream.toByteArray();
        }

        @Override // com.jieli.jl_rcsp.model.command.watch.SportsInfoStatusSyncCmd.Response
        public int getResponseType() {
            return 6;
        }

        @Override // com.jieli.jl_rcsp.model.command.watch.SportsInfoStatusSyncCmd.Response, com.jieli.jl_rcsp.interfaces.cmd.IDataOp
        public int parse(byte[] bArr) {
            int i3 = super.parse(bArr);
            if (i3 <= 0) {
                return 0;
            }
            byte[] responseData = getResponseData();
            if (responseData != null && responseData.length != 0) {
                if (responseData.length < 21) {
                    return -1;
                }
                ByteBuffer byteBufferWrap = ByteBuffer.wrap(responseData);
                this.version = byteBufferWrap.get();
                this.step = byteBufferWrap.getInt();
                this.distance = SportsInfoStatusSyncCmd.getFormatValue(byteBufferWrap.getShort() * 0.01f);
                this.duration = byteBufferWrap.getInt();
                float formatValue = SportsInfoStatusSyncCmd.getFormatValue(byteBufferWrap.getShort() * 0.01f);
                this.speed = formatValue;
                float formatValue2 = CropImageView.DEFAULT_ASPECT_RATIO;
                if (formatValue != CropImageView.DEFAULT_ASPECT_RATIO) {
                    formatValue2 = SportsInfoStatusSyncCmd.getFormatValue((1.0f / formatValue) * 3600.0f);
                }
                this.pace = formatValue2;
                this.kcal = byteBufferWrap.getShort();
                this.stepFreq = byteBufferWrap.getShort();
                this.stride = byteBufferWrap.getShort();
                this.exerciseStatus = CHexConver.byteToInt(byteBufferWrap.get());
                this.heartRate = CHexConver.byteToInt(byteBufferWrap.get());
            }
            return i3;
        }

        @Override // com.jieli.jl_rcsp.model.base.CommonResponse
        public String toString() {
            StringBuilder sb2 = new StringBuilder("UpdateRealDataParam{version=");
            sb2.append((int) this.version);
            sb2.append(", step=");
            sb2.append(this.step);
            sb2.append(", distance=");
            sb2.append(this.distance);
            sb2.append(", duration=");
            sb2.append(this.duration);
            sb2.append(", speed=");
            sb2.append(this.speed);
            sb2.append(", pace=");
            sb2.append(this.pace);
            sb2.append(", kcal=");
            sb2.append(this.kcal);
            sb2.append(", stepFreq=");
            sb2.append(this.stepFreq);
            sb2.append(", stride=");
            sb2.append(this.stride);
            sb2.append(", exerciseStatus=");
            sb2.append(this.exerciseStatus);
            sb2.append(", heartRate=");
            return c.m(sb2, this.heartRate, '}');
        }

        public ReadRealDataResponse(byte b10, int i3, float f10, int i10, float f11, int i11, int i12, int i13, int i14, int i15) {
            super(6, convertResponseData(b10, i3, f10, i10, f11, i11, i12, i13, i14, i15));
            this.version = b10;
            this.step = i3;
            this.distance = f10;
            this.duration = i10;
            this.speed = f11;
            this.pace = f11 != CropImageView.DEFAULT_ASPECT_RATIO ? SportsInfoStatusSyncCmd.getFormatValue((1.0f / f11) * 3600.0f) : CropImageView.DEFAULT_ASPECT_RATIO;
            this.kcal = i11;
            this.stepFreq = i12;
            this.stride = i13;
            this.exerciseStatus = i14;
            this.heartRate = i15;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class ReadSportsInfoParam extends Param {
        public ReadSportsInfoParam(byte[] bArr) throws ParseDataException {
            super(bArr);
        }

        @Override // com.jieli.jl_rcsp.model.command.watch.SportsInfoStatusSyncCmd.Param
        public int getParamType() {
            return 0;
        }

        public ReadSportsInfoParam() {
            super((byte) 0, new byte[0]);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class ResumeSportsParam extends Param {
        public ResumeSportsParam(byte[] bArr) throws ParseDataException {
            super(bArr);
        }

        @Override // com.jieli.jl_rcsp.model.command.watch.SportsInfoStatusSyncCmd.Param
        public int getParamType() {
            return 5;
        }

        public ResumeSportsParam() {
            super((byte) 5, new byte[0]);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class SetReadRealDataIntervalParam extends Param {
        public short interval;

        public SetReadRealDataIntervalParam(byte[] bArr) throws ParseDataException {
            super(bArr);
        }

        public short getInterval() {
            return this.interval;
        }

        @Override // com.jieli.jl_rcsp.model.command.watch.SportsInfoStatusSyncCmd.Param
        public int getParamType() {
            return 7;
        }

        @Override // com.jieli.jl_rcsp.model.command.watch.SportsInfoStatusSyncCmd.Param, com.jieli.jl_rcsp.interfaces.cmd.IDataOp
        public int parse(byte[] bArr) {
            byte[] data;
            int i3 = super.parse(bArr);
            if (i3 > 0 && (data = getData()) != null && data.length != 0) {
                if (data.length < 2) {
                    return -1;
                }
                this.interval = CHexConver.bytesToShort(data, 0);
            }
            return i3;
        }

        public SetReadRealDataIntervalParam(short s10) {
            super((byte) 7, CHexConver.shortToBigBytes(s10));
            this.interval = s10;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class StartSportsParam extends Param {
        public byte type;

        public StartSportsParam(byte[] bArr) throws ParseDataException {
            super(bArr);
        }

        @Override // com.jieli.jl_rcsp.model.command.watch.SportsInfoStatusSyncCmd.Param
        public int getParamType() {
            return 1;
        }

        public byte getType() {
            return this.type;
        }

        @Override // com.jieli.jl_rcsp.model.command.watch.SportsInfoStatusSyncCmd.Param, com.jieli.jl_rcsp.interfaces.cmd.IDataOp
        public int parse(byte[] bArr) {
            byte[] data;
            int i3 = super.parse(bArr);
            if (i3 > 0 && (data = getData()) != null && data.length != 0) {
                this.type = data[0];
            }
            return i3;
        }

        public StartSportsParam(byte b10) {
            super((byte) 1, new byte[]{b10});
            this.type = b10;
        }
    }

    public SportsInfoStatusSyncCmd(Param param) {
        this(2, param);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static float getFormatValue(float f10) {
        try {
            return Float.parseFloat(RcspUtil.formatString("%.2f", Float.valueOf(f10)));
        } catch (Exception e10) {
            e10.printStackTrace();
            return f10;
        }
    }

    public SportsInfoStatusSyncCmd(int i3, Param param) {
        super(166, "SportsInfoStatusSyncCmd", i3);
        setParam(param);
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class FirmwareStopSportsParam extends Param {
        public short fileId;
        public int fileSize;
        public int restoreTime;
        public int stopTime;
        public byte[] strengthIntervalTimer;

        public FirmwareStopSportsParam(int i3, int i10, short s10, int i11, byte[] bArr) {
            super((byte) 3, convertData(i3, i10, s10, i11, bArr));
            this.stopTime = i3;
            this.restoreTime = i10;
            this.fileId = s10;
            this.fileSize = i11;
            this.strengthIntervalTimer = bArr;
        }

        private static byte[] convertData(int i3, int i10, short s10, int i11, byte[] bArr) {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                byteArrayOutputStream.write(CHexConver.intToBigBytes(i3));
                byteArrayOutputStream.write(CHexConver.intToBigBytes(i10));
                byteArrayOutputStream.write(CHexConver.shortToBigBytes(s10));
                byteArrayOutputStream.write(CHexConver.int2byte2(i11));
                if (bArr != null && bArr.length > 0) {
                    byteArrayOutputStream.write(bArr);
                }
            } catch (IOException e10) {
                e10.printStackTrace();
            }
            return byteArrayOutputStream.toByteArray();
        }

        public short getFileId() {
            return this.fileId;
        }

        public int getFileSize() {
            return this.fileSize;
        }

        @Override // com.jieli.jl_rcsp.model.command.watch.SportsInfoStatusSyncCmd.Param
        public int getParamType() {
            return 3;
        }

        public int getRestoreTime() {
            return this.restoreTime;
        }

        public int getStopTime() {
            return this.stopTime;
        }

        public byte[] getStrengthIntervalTimer() {
            return this.strengthIntervalTimer;
        }

        @Override // com.jieli.jl_rcsp.model.command.watch.SportsInfoStatusSyncCmd.Param, com.jieli.jl_rcsp.interfaces.cmd.IDataOp
        public int parse(byte[] bArr) {
            byte[] data;
            this.strengthIntervalTimer = new byte[0];
            int i3 = super.parse(bArr);
            if (i3 > 0 && (data = getData()) != null && data.length != 0) {
                if (data.length < 12) {
                    return -1;
                }
                this.stopTime = CHexConver.bytesToInt(data, 0, 4);
                this.restoreTime = CHexConver.bytesToInt(data, 4, 4);
                this.fileId = CHexConver.bytesToShort(data, 8);
                this.fileSize = CHexConver.bytesToInt(data, 10, 2);
                if (12 < data.length) {
                    int length = data.length - 12;
                    byte[] bArr2 = new byte[length];
                    this.strengthIntervalTimer = bArr2;
                    System.arraycopy(data, 12, bArr2, 0, length);
                }
            }
            return i3;
        }

        public FirmwareStopSportsParam(byte[] bArr) throws ParseDataException {
            super(bArr);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class ReadSportsInfoResponse extends Response {
        public boolean hasGps;
        public byte heartRateMode;

        /* JADX INFO: renamed from: id, reason: collision with root package name */
        public int f23145id;
        public int readReadDataInterval;
        public byte status;
        public byte type;

        public ReadSportsInfoResponse(byte b10, byte b11, int i3, boolean z10, byte b12, int i10) {
            super(0, convertResponseData(b10, b11, i3, z10, b12, i10));
            this.type = b10;
            this.status = b11;
            this.f23145id = i3;
            this.hasGps = z10;
            this.heartRateMode = b12;
            this.readReadDataInterval = i10;
        }

        private static byte[] convertResponseData(byte b10, byte b11, int i3, boolean z10, byte b12, int i10) {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                byteArrayOutputStream.write(b10);
                byteArrayOutputStream.write(b11);
                byteArrayOutputStream.write(CHexConver.intToBigBytes(i3));
                byteArrayOutputStream.write(z10 ? 1 : 0);
                byteArrayOutputStream.write(b12);
                byteArrayOutputStream.write(CHexConver.int2byte2(i10));
            } catch (IOException e10) {
                e10.printStackTrace();
            }
            return byteArrayOutputStream.toByteArray();
        }

        @Override // com.jieli.jl_rcsp.model.command.watch.SportsInfoStatusSyncCmd.Response
        public int getResponseType() {
            return 0;
        }

        @Override // com.jieli.jl_rcsp.model.command.watch.SportsInfoStatusSyncCmd.Response, com.jieli.jl_rcsp.interfaces.cmd.IDataOp
        public int parse(byte[] bArr) {
            byte[] responseData;
            int i3 = super.parse(bArr);
            if (i3 > 0 && (responseData = getResponseData()) != null && responseData.length != 0) {
                if (responseData.length < 10) {
                    return -1;
                }
                ByteBuffer byteBufferWrap = ByteBuffer.wrap(responseData);
                this.type = byteBufferWrap.get();
                this.status = byteBufferWrap.get();
                this.f23145id = byteBufferWrap.getInt();
                this.hasGps = byteBufferWrap.get() == 1;
                this.heartRateMode = byteBufferWrap.get();
                this.readReadDataInterval = byteBufferWrap.getShort();
            }
            return i3;
        }

        @Override // com.jieli.jl_rcsp.model.base.CommonResponse
        public String toString() {
            StringBuilder sb2 = new StringBuilder("ReadExerciseInfoResponse{mode=");
            sb2.append((int) this.type);
            sb2.append(", status=");
            sb2.append((int) this.status);
            sb2.append(", id=");
            sb2.append(this.f23145id);
            sb2.append(", hasGps=");
            sb2.append(this.hasGps);
            sb2.append(", heartRateMode=");
            return c.m(sb2, this.heartRateMode, '}');
        }

        public ReadSportsInfoResponse(byte[] bArr) throws ParseDataException {
            super(bArr);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class Param extends BaseParameter implements IDataOp {
        private byte[] data;
        private byte op;

        public Param(byte[] bArr) throws ParseDataException {
            int paramType;
            int i3 = parse(bArr);
            if (i3 < 0) {
                throw new ParseDataException(1, B.b(i3, "Failure to parse data. size = "), this.data);
            }
            if (i3 <= 0 || (paramType = getParamType()) == -1 || getOp() == paramType) {
                return;
            }
            Locale locale = Locale.ENGLISH;
            throw new ParseDataException(2, d1.l(getOp(), paramType, "Operation[", "] does not match the target operation[", "]."));
        }

        public byte[] getData() {
            return this.data;
        }

        public byte getOp() {
            return this.op;
        }

        @Override // com.jieli.jl_rcsp.model.base.BaseParameter, com.jieli.jl_rcsp.interfaces.cmd.IParamBase
        public byte[] getParamData() {
            return toData();
        }

        public int getParamType() {
            return -1;
        }

        public int parse(byte[] bArr) {
            this.data = new byte[0];
            if (bArr == null || bArr.length == 0) {
                return 0;
            }
            this.op = bArr[0];
            if (bArr.length > 1) {
                int length = bArr.length - 1;
                byte[] bArr2 = new byte[length];
                this.data = bArr2;
                System.arraycopy(bArr, 1, bArr2, 0, length);
            }
            return bArr.length;
        }

        @Override // com.jieli.jl_rcsp.interfaces.cmd.IDataOp
        public byte[] toData() {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byteArrayOutputStream.write(this.op);
            byte[] bArr = this.data;
            if (bArr != null && bArr.length > 0) {
                try {
                    byteArrayOutputStream.write(bArr);
                } catch (IOException e10) {
                    throw new RuntimeException(e10);
                }
            }
            return byteArrayOutputStream.toByteArray();
        }

        public Param(byte b10, byte[] bArr) {
            this.op = b10;
            this.data = bArr == null ? new byte[0] : bArr;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class Response extends CommonResponse implements IDataOp {
        public int op;
        public byte[] responseData;

        public Response(byte[] bArr) throws ParseDataException {
            int responseType;
            int i3 = parse(bArr);
            if (i3 < 0) {
                throw new ParseDataException(1, B.b(i3, "Failure to parse data. size = "), bArr);
            }
            if (i3 <= 0 || (responseType = getResponseType()) == -1 || responseType == getOp()) {
                setRawData(bArr);
            } else {
                Locale locale = Locale.ENGLISH;
                throw new ParseDataException(2, d1.l(getOp(), responseType, "Operation[", "] does not match the target operation[", "]."));
            }
        }

        public int getOp() {
            return this.op;
        }

        public byte[] getResponseData() {
            return this.responseData;
        }

        public int getResponseType() {
            return -1;
        }

        public int parse(byte[] bArr) {
            this.responseData = new byte[0];
            if (bArr == null || bArr.length == 0) {
                return 0;
            }
            this.op = CHexConver.byteToInt(bArr[0]);
            if (bArr.length > 1) {
                int length = bArr.length - 1;
                byte[] bArr2 = new byte[length];
                this.responseData = bArr2;
                System.arraycopy(bArr, 1, bArr2, 0, length);
            }
            return bArr.length;
        }

        @Override // com.jieli.jl_rcsp.interfaces.cmd.IDataOp
        public byte[] toData() {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byteArrayOutputStream.write(this.op);
            byte[] bArr = this.responseData;
            if (bArr != null && bArr.length > 0) {
                try {
                    byteArrayOutputStream.write(bArr);
                } catch (IOException e10) {
                    e10.printStackTrace();
                }
            }
            return byteArrayOutputStream.toByteArray();
        }

        public Response(int i3, byte[] bArr) {
            this.op = i3;
            this.responseData = bArr;
        }
    }
}
