package com.jieli.jl_rcsp.model.command.watch;

import androidx.appcompat.widget.d1;
import com.jieli.jl_rcsp.exception.ParseDataException;
import com.jieli.jl_rcsp.interfaces.cmd.IDataOp;
import com.jieli.jl_rcsp.model.base.BaseParameter;
import com.jieli.jl_rcsp.model.base.CommandWithParamAndResponse;
import com.jieli.jl_rcsp.model.base.CommonResponse;
import com.jieli.jl_rcsp.util.CHexConver;
import com.jieli.jl_rcsp.util.RcspUtil;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import p167n.B;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class PushInfoDataToDeviceCmd extends CommandWithParamAndResponse<Param, Response> {

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class MessageData extends BaseInfo {
        private byte[] data;
        private int seq;

        public MessageData(int i3, byte[] bArr) {
            super((byte) 2, (byte) 0);
            this.seq = i3;
            this.data = bArr;
            setMessageData(beanToData());
        }

        private byte[] beanToData() {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                byteArrayOutputStream.write(this.seq);
                byte[] bArr = this.data;
                if (bArr != null) {
                    byteArrayOutputStream.write(bArr);
                }
            } catch (IOException e10) {
                e10.printStackTrace();
            }
            return byteArrayOutputStream.toByteArray();
        }

        public byte[] getData() {
            return this.data;
        }

        @Override // com.jieli.jl_rcsp.model.command.watch.PushInfoDataToDeviceCmd.BaseInfo
        public int getMessageType() {
            return 2;
        }

        public int getSeq() {
            return this.seq;
        }

        @Override // com.jieli.jl_rcsp.model.command.watch.PushInfoDataToDeviceCmd.BaseInfo, com.jieli.jl_rcsp.interfaces.cmd.IDataOp
        public int parse(byte[] bArr) {
            byte[] messageData;
            this.seq = -1;
            this.data = new byte[0];
            int i3 = super.parse(bArr);
            if (i3 > 0 && (messageData = getMessageData()) != null && messageData.length != 0) {
                this.seq = CHexConver.byteToInt(messageData[0]);
                if (messageData.length > 1) {
                    int length = messageData.length - 1;
                    byte[] bArr2 = new byte[length];
                    this.data = bArr2;
                    System.arraycopy(messageData, 1, bArr2, 0, length);
                }
            }
            return i3;
        }

        public String toString() {
            return "MessageData{seq=" + this.seq + ", data=" + CHexConver.byte2HexStr(this.data) + '}';
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class Param<T extends BaseInfo> extends BaseParameter {
        private final T baseInfo;

        public Param(T t3) {
            this.baseInfo = t3;
        }

        public T getBaseInfo() {
            return this.baseInfo;
        }

        @Override // com.jieli.jl_rcsp.model.base.BaseParameter, com.jieli.jl_rcsp.interfaces.cmd.IParamBase
        public byte[] getParamData() {
            T t3 = this.baseInfo;
            return t3 == null ? new byte[0] : t3.toData();
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class RemoveMsg extends BaseInfo {
        private byte[] appPackageName;
        private byte[] timestamp;

        public RemoveMsg(String str, long j) {
            super((byte) 3, (byte) 0);
            this.appPackageName = RcspUtil.getData(str, 31);
            this.timestamp = CHexConver.intToBigBytes(RcspUtil.time2Int(j));
            setMessageData(beanToData());
        }

        private byte[] beanToData() {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                byteArrayOutputStream.write(RcspUtil.packLTVPacket2(0, this.timestamp));
                byteArrayOutputStream.write(RcspUtil.packLTVPacket2(1, this.appPackageName));
            } catch (IOException e10) {
                e10.printStackTrace();
            }
            return byteArrayOutputStream.toByteArray();
        }

        public byte[] getAppPackageName() {
            return this.appPackageName;
        }

        @Override // com.jieli.jl_rcsp.model.command.watch.PushInfoDataToDeviceCmd.BaseInfo
        public int getMessageType() {
            return 3;
        }

        public byte[] getTimestamp() {
            return this.timestamp;
        }

        @Override // com.jieli.jl_rcsp.model.command.watch.PushInfoDataToDeviceCmd.BaseInfo, com.jieli.jl_rcsp.interfaces.cmd.IDataOp
        public int parse(byte[] bArr) {
            byte[] messageData;
            this.appPackageName = new byte[0];
            this.timestamp = new byte[0];
            int i3 = super.parse(bArr);
            if (i3 > 0 && (messageData = getMessageData()) != null && messageData.length != 0) {
                if (messageData.length < 4) {
                    return -1;
                }
                byte[] bArr2 = new byte[4];
                this.timestamp = bArr2;
                System.arraycopy(messageData, 0, bArr2, 0, 4);
                if (messageData.length > 4) {
                    int length = messageData.length - 4;
                    byte[] bArr3 = new byte[length];
                    this.appPackageName = bArr3;
                    System.arraycopy(messageData, 4, bArr3, 0, length);
                }
            }
            return i3;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class Weather extends BaseInfo {
        private String city;
        private byte humidity;
        private String province;
        private byte temperature;
        private long time;
        private byte weather;
        private byte windDirection;
        private byte windPower;

        public Weather(byte[] bArr) throws ParseDataException {
            super(bArr);
        }

        private byte[] beanToData() {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                String str = this.province;
                int length = 0;
                int length2 = str == null ? 0 : str.getBytes().length;
                byteArrayOutputStream.write(length2);
                if (length2 > 0) {
                    byteArrayOutputStream.write(this.province.getBytes());
                }
                String str2 = this.city;
                if (str2 != null) {
                    length = str2.getBytes().length;
                }
                byteArrayOutputStream.write(length);
                if (length > 0) {
                    byteArrayOutputStream.write(this.city.getBytes());
                }
                byteArrayOutputStream.write(this.weather);
                byteArrayOutputStream.write(this.temperature);
                byteArrayOutputStream.write(this.humidity);
                byteArrayOutputStream.write(this.windDirection);
                byteArrayOutputStream.write(this.windPower);
                byteArrayOutputStream.write(CHexConver.intToBigBytes(RcspUtil.time2Int(this.time)));
            } catch (IOException e10) {
                e10.printStackTrace();
            }
            return byteArrayOutputStream.toByteArray();
        }

        public String getCity() {
            return this.city;
        }

        public byte getHumidity() {
            return this.humidity;
        }

        @Override // com.jieli.jl_rcsp.model.command.watch.PushInfoDataToDeviceCmd.BaseInfo
        public int getMessageType() {
            return 1;
        }

        public String getProvince() {
            return this.province;
        }

        public byte getTemperature() {
            return this.temperature;
        }

        public long getTime() {
            return this.time;
        }

        public byte getWeather() {
            return this.weather;
        }

        public byte getWindDirection() {
            return this.windDirection;
        }

        public byte getWindPower() {
            return this.windPower;
        }

        @Override // com.jieli.jl_rcsp.model.command.watch.PushInfoDataToDeviceCmd.BaseInfo, com.jieli.jl_rcsp.interfaces.cmd.IDataOp
        public int parse(byte[] bArr) {
            byte[] messageData;
            int i3 = super.parse(bArr);
            if (i3 > 0 && (messageData = getMessageData()) != null && messageData.length != 0) {
                if (messageData.length < 11) {
                    return -1;
                }
                int iByteToInt = CHexConver.byteToInt(messageData[0]);
                int i10 = iByteToInt + 1;
                if (i10 <= messageData.length) {
                    try {
                        this.province = new String(messageData, 1, iByteToInt);
                        int iByteToInt2 = CHexConver.byteToInt(messageData[i10]);
                        int i11 = i10 + iByteToInt2;
                        if (i11 <= messageData.length) {
                            this.city = new String(messageData, i10, iByteToInt2);
                            int i12 = i11 + 1;
                            if (i12 <= messageData.length) {
                                this.weather = messageData[i11];
                                int i13 = i11 + 2;
                                if (i13 <= messageData.length) {
                                    this.temperature = messageData[i12];
                                    int i14 = i11 + 3;
                                    if (i14 <= messageData.length) {
                                        this.humidity = messageData[i13];
                                        int i15 = i11 + 4;
                                        if (i15 <= messageData.length) {
                                            this.windDirection = messageData[i14];
                                            int i16 = i11 + 5;
                                            if (i16 <= messageData.length) {
                                                this.windPower = messageData[i15];
                                                if (i11 + 9 <= messageData.length) {
                                                    this.time = RcspUtil.intToTime(CHexConver.bytesToInt(messageData, i16, 4));
                                                    return i3;
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    } catch (Exception e10) {
                        e10.printStackTrace();
                    }
                }
            }
            return i3;
        }

        public String toString() {
            return "Weather{province=" + this.province + ", city=" + this.city + ", weather=" + ((int) this.weather) + ", temperature=" + ((int) this.temperature) + ", humidity=" + ((int) this.humidity) + ", windDirection=" + ((int) this.windDirection) + ", windPower=" + ((int) this.windPower) + ", time=" + new SimpleDateFormat("yyyy-MM-dd hh:mm:ss", Locale.ENGLISH).format(new Date(this.time)) + '}';
        }

        public Weather(String str, String str2, byte b10, byte b11, byte b12, byte b13, byte b14, long j) {
            super((byte) 1, (byte) 0);
            this.province = str;
            this.city = str2;
            this.weather = b10;
            this.temperature = b11;
            this.humidity = b12;
            this.windDirection = b13;
            this.windPower = b14;
            this.time = j;
            setMessageData(beanToData());
        }
    }

    public PushInfoDataToDeviceCmd(Param param) {
        super(161, "PushInfoDataToDeviceCmd", param);
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static class Response extends CommonResponse implements IDataOp {
        public int reason;
        public byte type;

        public Response(byte[] bArr) throws ParseDataException {
            int i3 = parse(bArr);
            if (i3 < 0) {
                throw new ParseDataException(1, B.b(i3, "Failed to parse data. size = "), bArr);
            }
            setRawData(bArr);
        }

        public int getReason() {
            return this.reason;
        }

        public byte getType() {
            return this.type;
        }

        @Override // com.jieli.jl_rcsp.interfaces.cmd.IDataOp
        public int parse(byte[] bArr) {
            if (bArr == null || bArr.length == 0) {
                return 0;
            }
            if (bArr.length < 2) {
                return -1;
            }
            this.type = bArr[0];
            this.reason = CHexConver.byteToInt(bArr[1]);
            return 2;
        }

        @Override // com.jieli.jl_rcsp.interfaces.cmd.IDataOp
        public byte[] toData() {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byteArrayOutputStream.write(this.type);
            byteArrayOutputStream.write(this.reason);
            return byteArrayOutputStream.toByteArray();
        }

        public Response(byte b10, int i3) {
            this.reason = i3;
            this.type = b10;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static abstract class BaseInfo implements IDataOp {
        private byte[] messageData;
        private byte type;
        private byte version;

        public BaseInfo(byte[] bArr) throws ParseDataException {
            int messageType;
            int i3 = parse(bArr);
            if (i3 < 0) {
                throw new ParseDataException(1, B.b(i3, "Failed to parse data. size = "), bArr);
            }
            if (i3 <= 0 || (messageType = getMessageType()) == -1 || this.type == messageType) {
                return;
            }
            Locale locale = Locale.ENGLISH;
            throw new ParseDataException(2, d1.l(this.type, messageType, "Data type[", "] does not match the target type[", "]."));
        }

        private byte[] toParamData() {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                byteArrayOutputStream.write(this.type);
                byteArrayOutputStream.write(this.version);
                byte[] bArr = this.messageData;
                if (bArr != null) {
                    byteArrayOutputStream.write(bArr);
                }
            } catch (IOException e10) {
                e10.printStackTrace();
            }
            return byteArrayOutputStream.toByteArray();
        }

        public byte[] getMessageData() {
            return this.messageData;
        }

        public abstract int getMessageType();

        public byte getType() {
            return this.type;
        }

        public byte getVersion() {
            return this.version;
        }

        @Override // com.jieli.jl_rcsp.interfaces.cmd.IDataOp
        public int parse(byte[] bArr) {
            this.messageData = new byte[0];
            if (bArr == null || bArr.length == 0) {
                return 0;
            }
            if (bArr.length < 2) {
                return -1;
            }
            this.type = bArr[0];
            this.version = bArr[1];
            if (bArr.length > 2) {
                int length = bArr.length - 2;
                byte[] bArr2 = new byte[length];
                this.messageData = bArr2;
                System.arraycopy(bArr, 2, bArr2, 0, length);
            }
            return bArr.length;
        }

        public void setMessageData(byte[] bArr) {
            this.messageData = bArr;
        }

        @Override // com.jieli.jl_rcsp.interfaces.cmd.IDataOp
        public byte[] toData() {
            return toParamData();
        }

        public BaseInfo(byte b10, byte b11) {
            this.type = b10;
            this.version = b11;
        }
    }
}
