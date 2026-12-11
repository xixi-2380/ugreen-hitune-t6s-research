package com.quick.qt.commonsdk.statistics.idtracking;

import android.content.Context;
import android.content.SharedPreferences;
import com.facebook.react.views.textinput.ReactEditTextInputConnectionWrapper;
import com.quick.qt.analytics.pro.ak;
import com.quick.qt.analytics.pro.az;
import com.quick.qt.analytics.pro.ba;
import com.quick.qt.analytics.pro.bt;
import com.quick.qt.commonsdk.framework.UMEnvelopeBuild;
import com.quick.qt.commonsdk.internal.crash.UMCrashManager;
import com.quick.qt.commonsdk.statistics.common.DataHelper;
import com.quick.qt.commonsdk.statistics.common.HelperUtils;
import com.quick.qt.commonsdk.statistics.internal.PreferenceWrapper;
import com.quick.qt.commonsdk.utils.UMUtils;
import java.io.File;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class Envelope {
    private static final String dummyID1 = "1234567890987654321";
    private static final String dummyID2 = "02:00:00:00:00:00";
    private byte[] identity;
    private String mAddress;
    private byte[] mEntity;
    private int mLength;
    private int mTimestamp;
    private final byte[] SEED = {0, 0, 0, 0, 0, 0, 0, 0};
    private final int CODEX_ENCRYPT = 1;
    private final int CODEX_NORMAL = 0;
    private String mVersion = "1.0";
    private byte[] mSignature = null;
    private byte[] mGuid = null;
    private byte[] mChecksum = null;
    private int mSerialNo = 0;
    private boolean encrypt = false;

    private Envelope(byte[] bArr, String str, byte[] bArr2) throws Exception {
        this.mAddress = null;
        this.mTimestamp = 0;
        this.mLength = 0;
        this.mEntity = null;
        this.identity = null;
        if (bArr == null || bArr.length == 0) {
            throw new Exception("entity is null or empty");
        }
        this.mAddress = str;
        this.mLength = bArr.length;
        this.mEntity = com.quick.qt.commonsdk.statistics.common.b.a(bArr);
        this.mTimestamp = (int) (System.currentTimeMillis() / 1000);
        this.identity = bArr2;
    }

    private byte[] genCheckSum() {
        return DataHelper.hash((DataHelper.toHexString(this.mSignature) + this.mSerialNo + this.mTimestamp + this.mLength + DataHelper.toHexString(this.mGuid)).getBytes());
    }

    public static Envelope genEncryptEnvelope(Context context, String str, byte[] bArr) {
        try {
            SharedPreferences sharedPreferences = PreferenceWrapper.getDefault(context);
            String string = sharedPreferences.getString("signature", null);
            int i3 = sharedPreferences.getInt("serial", 1);
            Envelope envelope = new Envelope(bArr, str, "123456789098765432102:00:00:00:00:00".getBytes());
            envelope.setEncrypt(true);
            envelope.setSignature(string);
            envelope.setSerialNumber(i3);
            envelope.seal();
            sharedPreferences.edit().putInt("serial", i3 + 1).putString("signature", envelope.getSignature()).commit();
            envelope.export(context);
            return envelope;
        } catch (Exception e10) {
            UMCrashManager.reportCrash(context, e10);
            return null;
        }
    }

    public static Envelope genEnvelope(Context context, String str, byte[] bArr) {
        try {
            SharedPreferences sharedPreferences = PreferenceWrapper.getDefault(context);
            String string = sharedPreferences.getString("signature", null);
            int i3 = sharedPreferences.getInt("serial", 1);
            Envelope envelope = new Envelope(bArr, str, "123456789098765432102:00:00:00:00:00".getBytes());
            envelope.setSignature(string);
            envelope.setSerialNumber(i3);
            envelope.seal();
            sharedPreferences.edit().putInt("serial", i3 + 1).putString("signature", envelope.getSignature()).commit();
            envelope.export(context);
            return envelope;
        } catch (Exception e10) {
            UMCrashManager.reportCrash(context, e10);
            return null;
        }
    }

    private byte[] genGuid(byte[] bArr, int i3) {
        byte[] bArrHash = DataHelper.hash(this.identity);
        byte[] bArrHash2 = DataHelper.hash(this.mEntity);
        int length = bArrHash.length;
        int i10 = length * 2;
        byte[] bArr2 = new byte[i10];
        for (int i11 = 0; i11 < length; i11++) {
            int i12 = i11 * 2;
            bArr2[i12] = bArrHash2[i11];
            bArr2[i12 + 1] = bArrHash[i11];
        }
        for (int i13 = 0; i13 < 2; i13++) {
            bArr2[i13] = bArr[i13];
            bArr2[(i10 - i13) - 1] = bArr[(bArr.length - i13) - 1];
        }
        byte[] bArr3 = {(byte) (i3 & 255), (byte) ((i3 >> 8) & 255), (byte) ((i3 >> 16) & 255), (byte) (i3 >>> 24)};
        for (int i14 = 0; i14 < i10; i14++) {
            bArr2[i14] = (byte) (bArr2[i14] ^ bArr3[i14 % 4]);
        }
        return bArr2;
    }

    private byte[] genSignature() {
        return genGuid(this.SEED, (int) (System.currentTimeMillis() / 1000));
    }

    public static String getSignature(Context context) {
        SharedPreferences sharedPreferences = PreferenceWrapper.getDefault(context);
        if (sharedPreferences == null) {
            return null;
        }
        return sharedPreferences.getString("signature", null);
    }

    public void export(Context context) {
        String str = this.mAddress;
        String strImprintProperty = UMEnvelopeBuild.imprintProperty(context, az.f24057g, null);
        String hexString = DataHelper.toHexString(this.mSignature);
        byte[] bArr = new byte[16];
        System.arraycopy(this.mSignature, 2, bArr, 0, 16);
        String hexString2 = DataHelper.toHexString(DataHelper.hash(bArr));
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("appkey", str);
            if (strImprintProperty != null) {
                jSONObject.put(az.f24057g, strImprintProperty);
            }
            jSONObject.put("signature", hexString);
            jSONObject.put("checksum", hexString2);
            File file = new File(context.getFilesDir(), ak.b().b(ak.f23977b));
            if (!file.exists()) {
                file.mkdir();
            }
            HelperUtils.writeFile(new File(file, "exchangeIdentity.json"), jSONObject.toString());
        } catch (Throwable th) {
            th.printStackTrace();
        }
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("appkey", str);
            jSONObject2.put("channel", UMUtils.getChannel(context));
            if (strImprintProperty != null) {
                jSONObject2.put(az.f24057g, HelperUtils.getUmengMD5(strImprintProperty));
            }
            HelperUtils.writeFile(new File(context.getFilesDir(), ak.b().b(ak.f23983i)), jSONObject2.toString());
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    public void seal() {
        if (this.mSignature == null) {
            this.mSignature = genSignature();
        }
        if (this.encrypt) {
            byte[] bArr = new byte[16];
            try {
                System.arraycopy(this.mSignature, 1, bArr, 0, 16);
                this.mEntity = DataHelper.encrypt(this.mEntity, bArr);
            } catch (Exception unused) {
            }
        }
        this.mGuid = genGuid(this.mSignature, this.mTimestamp);
        this.mChecksum = genCheckSum();
    }

    public void setEncrypt(boolean z10) {
        this.encrypt = z10;
    }

    public void setSerialNumber(int i3) {
        this.mSerialNo = i3;
    }

    public void setSignature(String str) {
        this.mSignature = DataHelper.reverseHexString(str);
    }

    public byte[] toBinary() {
        ba baVar = new ba();
        baVar.a(this.mVersion);
        baVar.b(this.mAddress);
        baVar.c(DataHelper.toHexString(this.mSignature));
        baVar.a(this.mSerialNo);
        baVar.b(this.mTimestamp);
        baVar.c(this.mLength);
        baVar.a(this.mEntity);
        baVar.d(this.encrypt ? 1 : 0);
        baVar.d(DataHelper.toHexString(this.mGuid));
        baVar.e(DataHelper.toHexString(this.mChecksum));
        try {
            return new bt().a(baVar);
        } catch (Exception e10) {
            e10.printStackTrace();
            return null;
        }
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("version : " + this.mVersion + ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE);
        sb2.append("address : " + this.mAddress + ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE);
        sb2.append("signature : " + DataHelper.toHexString(this.mSignature) + ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE);
        sb2.append("serial : " + this.mSerialNo + ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE);
        sb2.append(String.format("timestamp : %d\n", Integer.valueOf(this.mTimestamp)));
        sb2.append(String.format("length : %d\n", Integer.valueOf(this.mLength)));
        sb2.append("guid : " + DataHelper.toHexString(this.mGuid) + ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE);
        sb2.append("checksum : " + DataHelper.toHexString(this.mChecksum) + " ");
        sb2.append(String.format("codex : %d", Integer.valueOf(this.encrypt ? 1 : 0)));
        return sb2.toString();
    }

    public String getSignature() {
        return DataHelper.toHexString(this.mSignature);
    }
}
