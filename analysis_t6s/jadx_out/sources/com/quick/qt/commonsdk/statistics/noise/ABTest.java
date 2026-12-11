package com.quick.qt.commonsdk.statistics.noise;

import android.content.Context;
import android.text.TextUtils;
import com.quick.qt.analytics.pro.j;
import com.quick.qt.commonsdk.framework.UMEnvelopeBuild;
import com.quick.qt.commonsdk.statistics.common.MLog;
import com.quick.qt.commonsdk.statistics.idtracking.Envelope;
import com.quick.qt.commonsdk.statistics.idtracking.ImprintHandler;
import com.quick.qt.commonsdk.statistics.internal.d;
import com.yalantis.ucrop.view.CropImageView;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public class ABTest implements d {
    private static ABTest instance;
    private Context context;
    private boolean isInTest = false;
    private int mPolicy = -1;
    private int mInterval = -1;
    private int mGroup = -1;
    private float mProb13 = CropImageView.DEFAULT_ASPECT_RATIO;
    private float mProb07 = CropImageView.DEFAULT_ASPECT_RATIO;
    private String mPoli = null;

    private ABTest(Context context, String str, int i3) {
        this.context = context;
        onExperimentChanged(str, i3);
    }

    public static synchronized ABTest getService(Context context) {
        try {
            if (instance == null) {
                instance = new ABTest(context, UMEnvelopeBuild.imprintProperty(context, "client_test", null), Integer.valueOf(UMEnvelopeBuild.imprintProperty(context, "test_report_interval", "0")).intValue());
            }
        } catch (Throwable th) {
            throw th;
        }
        return instance;
    }

    private void parseFIXED(String str) {
        int[] iArr;
        if (str == null) {
            return;
        }
        String[] strArrSplit = str.split("\\|");
        if (this.mProb13 > (strArrSplit[2].equals("SIG13") ? Float.valueOf(strArrSplit[3]).floatValue() : CropImageView.DEFAULT_ASPECT_RATIO)) {
            this.isInTest = false;
            return;
        }
        int iIntValue = strArrSplit[0].equals("FIXED") ? Integer.valueOf(strArrSplit[1]).intValue() : -1;
        if (strArrSplit[4].equals("RPT")) {
            this.mPoli = "RPT";
            String[] strArrSplit2 = strArrSplit[5].split(",");
            iArr = new int[strArrSplit2.length];
            for (int i3 = 0; i3 < strArrSplit2.length; i3++) {
                iArr[i3] = Integer.valueOf(strArrSplit2[i3]).intValue();
            }
        } else if (strArrSplit[4].equals("DOM")) {
            this.mPoli = "DOM";
            this.isInTest = true;
            try {
                String[] strArrSplit3 = strArrSplit[5].split(",");
                iArr = new int[strArrSplit3.length];
                for (int i10 = 0; i10 < strArrSplit3.length; i10++) {
                    try {
                        iArr[i10] = Integer.valueOf(strArrSplit3[i10]).intValue();
                    } catch (Exception unused) {
                    }
                }
            } catch (Exception unused2) {
                iArr = null;
            }
        } else {
            iArr = null;
        }
        if (iIntValue == -1) {
            this.isInTest = false;
            return;
        }
        this.isInTest = true;
        this.mGroup = iIntValue;
        if (iArr != null) {
            this.mPolicy = iArr[iIntValue - 1];
        }
    }

    private void parseSig7(String str) {
        float[] fArr;
        if (str == null) {
            return;
        }
        String[] strArrSplit = str.split("\\|");
        boolean zEquals = strArrSplit[2].equals("SIG13");
        float f10 = CropImageView.DEFAULT_ASPECT_RATIO;
        if (this.mProb13 > (zEquals ? Float.valueOf(strArrSplit[3]).floatValue() : 0.0f)) {
            this.isInTest = false;
            return;
        }
        int[] iArr = null;
        if (strArrSplit[0].equals("SIG7")) {
            String[] strArrSplit2 = strArrSplit[1].split(",");
            fArr = new float[strArrSplit2.length];
            for (int i3 = 0; i3 < strArrSplit2.length; i3++) {
                fArr[i3] = Float.valueOf(strArrSplit2[i3]).floatValue();
            }
        } else {
            fArr = null;
        }
        if (strArrSplit[4].equals("RPT")) {
            this.mPoli = "RPT";
            String[] strArrSplit3 = strArrSplit[5].split(",");
            iArr = new int[strArrSplit3.length];
            for (int i10 = 0; i10 < strArrSplit3.length; i10++) {
                iArr[i10] = Integer.valueOf(strArrSplit3[i10]).intValue();
            }
        } else if (strArrSplit[4].equals("DOM")) {
            this.isInTest = true;
            this.mPoli = "DOM";
            try {
                String[] strArrSplit4 = strArrSplit[5].split(",");
                iArr = new int[strArrSplit4.length];
                for (int i11 = 0; i11 < strArrSplit4.length; i11++) {
                    iArr[i11] = Integer.valueOf(strArrSplit4[i11]).intValue();
                }
            } catch (Exception unused) {
            }
        }
        int i12 = 0;
        while (true) {
            if (i12 >= fArr.length) {
                i12 = -1;
                break;
            }
            f10 += fArr[i12];
            if (this.mProb07 < f10) {
                break;
            } else {
                i12++;
            }
        }
        if (i12 == -1) {
            this.isInTest = false;
            return;
        }
        this.isInTest = true;
        this.mGroup = i12 + 1;
        if (iArr != null) {
            this.mPolicy = iArr[i12];
        }
    }

    private float prob(String str, int i3) {
        int i10 = i3 * 2;
        return str == null ? CropImageView.DEFAULT_ASPECT_RATIO : Integer.valueOf(str.substring(i10, i10 + 5), 16).intValue() / 1048576.0f;
    }

    public static boolean validate(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        String[] strArrSplit = str.split("\\|");
        if (strArrSplit.length != 6) {
            return false;
        }
        if (strArrSplit[0].startsWith("SIG7") && strArrSplit[1].split(",").length == strArrSplit[5].split(",").length) {
            return true;
        }
        if (strArrSplit[0].startsWith("FIXED")) {
            int length = strArrSplit[5].split(",").length;
            int i3 = Integer.parseInt(strArrSplit[1]);
            if (length >= i3 && i3 >= 1) {
                return true;
            }
        }
        return false;
    }

    public int getGroup() {
        return this.mGroup;
    }

    public String getGroupInfo() {
        return !this.isInTest ? j.ai : String.valueOf(this.mGroup);
    }

    public int getTestInterval() {
        return this.mInterval;
    }

    public String getTestName() {
        return this.mPoli;
    }

    public int getTestPolicy() {
        return this.mPolicy;
    }

    public boolean isInTest() {
        return this.isInTest;
    }

    public void onExperimentChanged(String str, int i3) {
        this.mInterval = i3;
        String signature = Envelope.getSignature(this.context);
        if (TextUtils.isEmpty(signature) || TextUtils.isEmpty(str)) {
            this.isInTest = false;
            return;
        }
        try {
            this.mProb13 = prob(signature, 12);
            this.mProb07 = prob(signature, 6);
            if (str.startsWith("SIG7")) {
                parseSig7(str);
            } else if (str.startsWith("FIXED")) {
                parseFIXED(str);
            }
        } catch (Exception e10) {
            this.isInTest = false;
            MLog.e("v:" + str, e10);
        }
    }

    @Override // com.quick.qt.commonsdk.statistics.internal.d
    public void onImprintChanged(ImprintHandler.a aVar) {
        onExperimentChanged(aVar.a("client_test", null), Integer.valueOf(aVar.a("test_report_interval", "0")).intValue());
    }

    public String toString() {
        return " p13:" + this.mProb13 + " p07:" + this.mProb07 + " policy:" + this.mPolicy + " interval:" + this.mInterval;
    }
}
