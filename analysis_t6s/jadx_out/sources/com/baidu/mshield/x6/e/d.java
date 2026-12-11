package com.baidu.mshield.x6.e;

import android.text.TextUtils;
import org.json.JSONArray;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public class d {
    public static int a(int i3, String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return -1;
            }
            JSONArray jSONArray = new JSONArray(str);
            if (jSONArray.length() <= 0) {
                return -1;
            }
            if (jSONArray.length() == 1) {
                return jSONArray.optInt(0);
            }
            if (i3 == 1) {
                return a(jSONArray);
            }
            if (i3 == 2) {
                return b(jSONArray);
            }
            if (i3 == 3) {
                return c(jSONArray);
            }
            if (i3 == 4) {
                return d(jSONArray);
            }
            if (i3 != 5) {
                return -1;
            }
            return e(jSONArray);
        } catch (Throwable th) {
            f.a(th);
            return -1;
        }
    }

    public static int b(JSONArray jSONArray) {
        if (jSONArray != null) {
            try {
                if (jSONArray.length() > 0) {
                    if (jSONArray.length() == 1) {
                        return jSONArray.optInt(0);
                    }
                    int iOptInt = jSONArray.optInt(0);
                    for (int i3 = 1; i3 < jSONArray.length(); i3++) {
                        iOptInt |= jSONArray.optInt(i3);
                    }
                    return iOptInt;
                }
            } catch (Throwable th) {
                f.a(th);
            }
        }
        return 0;
    }

    public static int c(JSONArray jSONArray) {
        if (jSONArray != null) {
            try {
                if (jSONArray.length() > 0) {
                    if (jSONArray.length() == 1) {
                        return jSONArray.optInt(0);
                    }
                    int iOptInt = jSONArray.optInt(0);
                    for (int i3 = 1; i3 < jSONArray.length(); i3++) {
                        iOptInt ^= jSONArray.optInt(i3);
                    }
                    return iOptInt;
                }
            } catch (Throwable th) {
                f.a(th);
            }
        }
        return 0;
    }

    public static int d(JSONArray jSONArray) {
        if (jSONArray != null) {
            try {
                if (jSONArray.length() > 0) {
                    if (jSONArray.length() == 1) {
                        return jSONArray.optInt(0);
                    }
                    int iOptInt = jSONArray.optInt(0);
                    for (int i3 = 1; i3 < jSONArray.length(); i3++) {
                        iOptInt <<= jSONArray.optInt(i3);
                    }
                    return iOptInt;
                }
            } catch (Throwable th) {
                f.a(th);
            }
        }
        return 0;
    }

    public static int e(JSONArray jSONArray) {
        if (jSONArray != null) {
            try {
                if (jSONArray.length() > 0) {
                    if (jSONArray.length() == 1) {
                        return jSONArray.optInt(0);
                    }
                    int iOptInt = jSONArray.optInt(0);
                    for (int i3 = 1; i3 < jSONArray.length(); i3++) {
                        iOptInt >>= jSONArray.optInt(i3);
                    }
                    return iOptInt;
                }
            } catch (Throwable th) {
                f.a(th);
            }
        }
        return 0;
    }

    public static int a(JSONArray jSONArray) {
        if (jSONArray != null) {
            try {
                if (jSONArray.length() > 0) {
                    if (jSONArray.length() == 1) {
                        return jSONArray.optInt(0);
                    }
                    int iOptInt = jSONArray.optInt(0);
                    for (int i3 = 1; i3 < jSONArray.length(); i3++) {
                        iOptInt &= jSONArray.optInt(i3);
                    }
                    return iOptInt;
                }
            } catch (Throwable th) {
                f.a(th);
            }
        }
        return 0;
    }
}
