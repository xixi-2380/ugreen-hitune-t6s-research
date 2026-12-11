package com.baidu.location.e;

import com.yalantis.ucrop.view.CropImageView;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class c {
    public static int a(ArrayList<ArrayList<Float>> arrayList) {
        int i3 = 0;
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            if (arrayList.get(i10).get(2).floatValue() > CropImageView.DEFAULT_ASPECT_RATIO) {
                i3++;
            }
        }
        return i3;
    }

    public static int b(ArrayList<ArrayList<Float>> arrayList) {
        int i3 = 0;
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            if (arrayList.get(i10).get(2).floatValue() >= 15.0f) {
                i3++;
            }
        }
        return i3;
    }

    public static int c(ArrayList<ArrayList<Float>> arrayList) {
        int i3 = 0;
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            if (arrayList.get(i10).get(2).floatValue() >= 20.0f) {
                i3++;
            }
        }
        return i3;
    }

    public static int d(ArrayList<ArrayList<Float>> arrayList) {
        float fFloatValue = 0.0f;
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            if (arrayList.get(i3).get(2).floatValue() > CropImageView.DEFAULT_ASPECT_RATIO) {
                fFloatValue += arrayList.get(i3).get(2).floatValue();
            }
        }
        return Math.round(fFloatValue);
    }

    public static int e(ArrayList<ArrayList<Float>> arrayList) {
        return Math.round(d(arrayList) / a(arrayList));
    }

    public static int f(ArrayList<ArrayList<Float>> arrayList) {
        float fFloatValue = 0.0f;
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            if (arrayList.get(i3).get(2).floatValue() > CropImageView.DEFAULT_ASPECT_RATIO) {
                fFloatValue += arrayList.get(i3).get(1).floatValue() * arrayList.get(i3).get(2).floatValue();
            }
        }
        return Math.round(fFloatValue);
    }

    public static int g(ArrayList<ArrayList<Float>> arrayList) {
        return Math.round(f(arrayList) / a(arrayList));
    }

    public static int h(ArrayList<ArrayList<Float>> arrayList) {
        int i3;
        int[] iArr = new int[37];
        int i10 = 0;
        int i11 = 0;
        while (true) {
            try {
                if (i11 >= arrayList.size()) {
                    break;
                }
                if (arrayList.get(i11).get(0).floatValue() < 360.0d) {
                    int iCeil = (int) Math.ceil(arrayList.get(i11).get(0).floatValue() / 10.0f);
                    iArr[iCeil] = iArr[iCeil] + 1;
                }
                i11++;
            } catch (Exception unused) {
                return 0;
            }
        }
        for (i3 = 1; i3 <= 36; i3++) {
            if (iArr[i3] > 0) {
                i10++;
            }
        }
        return Math.round((i10 / 36.0f) * 1000.0f);
    }
}
