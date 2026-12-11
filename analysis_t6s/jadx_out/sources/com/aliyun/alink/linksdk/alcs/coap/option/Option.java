package com.aliyun.alink.linksdk.alcs.coap.option;

import com.aliyun.alink.linksdk.alcs.coap.AlcsCoAPConstant;
import com.aliyun.alink.linksdk.alcs.coap.MediaTypeRegistry;
import com.aliyun.alink.linksdk.tools.ALog;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class Option implements Comparable<Option> {
    private static final String TAG = "Option";
    private int number;
    private byte[] value;

    /* JADX INFO: renamed from: com.aliyun.alink.linksdk.alcs.coap.option.Option$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$aliyun$alink$linksdk$alcs$coap$option$OptionNumberRegistry$optionFormats;

        static {
            int[] iArr = new int[OptionNumberRegistry.optionFormats.values().length];
            $SwitchMap$com$aliyun$alink$linksdk$alcs$coap$option$OptionNumberRegistry$optionFormats = iArr;
            try {
                iArr[OptionNumberRegistry.optionFormats.INTEGER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$aliyun$alink$linksdk$alcs$coap$option$OptionNumberRegistry$optionFormats[OptionNumberRegistry.optionFormats.STRING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public Option() {
        this.value = new byte[0];
    }

    private String toHexString(byte[] bArr) {
        StringBuilder sb2 = new StringBuilder("0x");
        for (byte b10 : bArr) {
            sb2.append(String.format("%02x", Integer.valueOf(b10 & 255)));
        }
        return sb2.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Option)) {
            return false;
        }
        Option option = (Option) obj;
        return this.number == option.number && Arrays.equals(this.value, option.value);
    }

    public int getIntegerValue() {
        int i3 = 0;
        int i10 = 0;
        while (true) {
            byte[] bArr = this.value;
            if (i3 >= bArr.length) {
                return i10;
            }
            i10 += (bArr[(bArr.length - i3) - 1] & 255) << (i3 * 8);
            i3++;
        }
    }

    public int getLength() {
        return this.value.length;
    }

    public long getLongValue() {
        long j = 0;
        int i3 = 0;
        while (true) {
            byte[] bArr = this.value;
            if (i3 >= bArr.length) {
                return j;
            }
            j += ((long) (bArr[(bArr.length - i3) - 1] & 255)) << (i3 * 8);
            i3++;
        }
    }

    public int getNumber() {
        return this.number;
    }

    public String getStringValue() {
        return new String(this.value, AlcsCoAPConstant.UTF8_CHARSET);
    }

    public byte[] getValue() {
        return this.value;
    }

    public int hashCode() {
        return this.value.hashCode() + (this.number * 31);
    }

    public boolean isCritical() {
        return (this.number & 1) != 0;
    }

    public boolean isNoCacheKey() {
        return (this.number & 30) == 28;
    }

    public boolean isUnSafe() {
        return (this.number & 2) != 0;
    }

    public void setIntegerValue(int i3) {
        int i10 = 0;
        for (int i11 = 0; i11 < 4 && (i3 >= (1 << (i11 * 8)) || i3 < 0); i11++) {
            i10++;
        }
        this.value = new byte[i10];
        for (int i12 = 0; i12 < i10; i12++) {
            this.value[(i10 - i12) - 1] = (byte) (i3 >> (i12 * 8));
        }
    }

    public void setLongValue(long j) {
        int i3 = 0;
        for (int i10 = 0; i10 < 8 && (j >= (1 << (i10 * 8)) || j < 0); i10++) {
            i3++;
        }
        this.value = new byte[i3];
        for (int i11 = 0; i11 < i3; i11++) {
            this.value[(i3 - i11) - 1] = (byte) (j >> (i11 * 8));
        }
    }

    public void setNumber(int i3) {
        this.number = i3;
    }

    public void setStringValue(String str) {
        if (str == null) {
            ALog.e(TAG, "str null");
        } else {
            this.value = str.getBytes(AlcsCoAPConstant.UTF8_CHARSET);
        }
    }

    public void setValue(byte[] bArr) {
        if (bArr == null) {
            ALog.e(TAG, "value empty");
        } else {
            this.value = bArr;
        }
    }

    public String toString() {
        return OptionNumberRegistry.toString(this.number) + ": " + toValueString();
    }

    public String toValueString() {
        int i3 = AnonymousClass1.$SwitchMap$com$aliyun$alink$linksdk$alcs$coap$option$OptionNumberRegistry$optionFormats[OptionNumberRegistry.getFormatByNr(this.number).ordinal()];
        if (i3 != 1) {
            if (i3 != 2) {
                return toHexString(getValue());
            }
            return "\"" + getStringValue() + "\"";
        }
        int i10 = this.number;
        if (i10 == 17 || i10 == 12) {
            return "\"" + MediaTypeRegistry.toString(getIntegerValue()) + "\"";
        }
        if (i10 != 27 && i10 != 23) {
            return Integer.toString(getIntegerValue());
        }
        return "\"" + new BlockOption(this.value) + "\"";
    }

    @Override // java.lang.Comparable
    public int compareTo(Option option) {
        return this.number - option.number;
    }

    public Option(int i3) {
        this.number = i3;
        this.value = new byte[0];
    }

    public Option(int i3, String str) {
        this.number = i3;
        setStringValue(str);
    }

    public Option(int i3, int i10) {
        this.number = i3;
        setIntegerValue(i10);
    }

    public Option(int i3, long j) {
        this.number = i3;
        setLongValue(j);
    }

    public Option(int i3, byte[] bArr) {
        this.number = i3;
        setValue(bArr);
    }
}
