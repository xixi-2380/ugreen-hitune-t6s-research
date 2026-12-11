package com.baidu.location.c;

import android.database.sqlite.SQLiteDatabase;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.baidu.location.LocationClientOption;
import io.netty.util.internal.StringUtil;
import java.util.Iterator;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
class e extends Thread {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ c.C0087c f16493a;

    public e(c.C0087c c0087c) {
        this.f16493a = c0087c;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        JSONObject jSONObject;
        JSONObject jSONObject2;
        JSONObject jSONObject3;
        SQLiteDatabase sQLiteDatabase;
        String str;
        String str2;
        char c;
        double d10;
        String str3;
        String str4 = "CL";
        String str5 = "AP";
        super.run();
        if (c.this.f16466h == null || c.this.f16467i == null || !c.this.f16466h.isOpen() || !c.this.f16467i.isOpen()) {
            this.f16493a.f16486f = false;
            return;
        }
        try {
            String str6 = this.f16493a.j;
            if (str6 != null) {
                jSONObject2 = new JSONObject(str6);
                try {
                    jSONObject = jSONObject2.has("model") ? jSONObject2.getJSONObject("model") : null;
                    try {
                        jSONObject3 = jSONObject2.has("rgc") ? jSONObject2.getJSONObject("rgc") : null;
                    } catch (Exception e10) {
                        e = e10;
                        e.printStackTrace();
                    }
                } catch (Exception e11) {
                    e = e11;
                    jSONObject = null;
                }
            } else {
                jSONObject3 = null;
                jSONObject = null;
                jSONObject2 = null;
            }
        } catch (Exception e12) {
            e = e12;
            jSONObject = null;
            jSONObject2 = null;
        }
        try {
            c.this.f16466h.beginTransaction();
            c.this.f16467i.beginTransaction();
        } catch (Exception unused) {
        }
        try {
            try {
                if (jSONObject3 != null) {
                    c.this.f16460a.k().a(jSONObject3);
                }
                if (jSONObject2 != null && jSONObject2.has("type") && jSONObject2.getString("type").equals("0")) {
                    this.f16493a.f16489t = System.currentTimeMillis();
                }
                if (jSONObject2 != null && jSONObject2.has("bdlist")) {
                    this.f16493a.f16485e.a(jSONObject2.getString("bdlist").split(";"));
                }
                if (jSONObject2 != null && jSONObject2.has("loadurl")) {
                    this.f16493a.f16485e.a(jSONObject2.getJSONObject("loadurl").getString("host"), jSONObject2.getJSONObject("loadurl").getString("module"), jSONObject2.getJSONObject("loadurl").getString(TmpConstant.KEY_IOT_PERFORMANCE_EVENT_REQ));
                }
                char c10 = StringUtil.COMMA;
                if (jSONObject == null || !jSONObject.has("cell")) {
                    str = "CL";
                    str2 = "AP";
                    c = 3;
                    d10 = 0.0d;
                } else {
                    c = 3;
                    JSONObject jSONObject4 = jSONObject.getJSONObject("cell");
                    Iterator<String> itKeys = jSONObject4.keys();
                    d10 = 0.0d;
                    StringBuffer stringBuffer = new StringBuffer();
                    StringBuffer stringBuffer2 = new StringBuffer();
                    StringBuffer stringBuffer3 = new StringBuffer();
                    boolean z10 = true;
                    boolean z11 = true;
                    boolean z12 = true;
                    int i3 = 0;
                    int i10 = 0;
                    int i11 = 0;
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        String string = jSONObject4.getString(next);
                        Double dValueOf = Double.valueOf(string.split(",")[3]);
                        if (z10) {
                            z10 = false;
                        } else {
                            stringBuffer2.append(c10);
                        }
                        stringBuffer2.append(next);
                        int i12 = i3 + 1;
                        if (dValueOf.doubleValue() > 0.0d) {
                            if (z12) {
                                z12 = false;
                            } else {
                                stringBuffer3.append(StringUtil.COMMA);
                            }
                            stringBuffer3.append('(');
                            stringBuffer3.append(next);
                            stringBuffer3.append(StringUtil.COMMA);
                            stringBuffer3.append(string);
                            stringBuffer3.append("," + (System.currentTimeMillis() / 1000));
                            stringBuffer3.append(')');
                            i10++;
                        } else {
                            jSONObject4 = jSONObject4;
                            if (z11) {
                                z11 = false;
                            } else {
                                stringBuffer.append(StringUtil.COMMA);
                            }
                            stringBuffer.append(next);
                            i11++;
                        }
                        int i13 = i10;
                        int i14 = i11;
                        int i15 = 100;
                        if (i12 >= 100) {
                            c.this.f16467i.execSQL("DELETE FROM CL WHERE id IN (" + stringBuffer2.toString() + ");");
                            stringBuffer2.setLength(0);
                            i3 += -99;
                            z10 = true;
                            i15 = 100;
                        } else {
                            i3 = i12;
                        }
                        if (i13 >= i15) {
                            c.this.f16466h.execSQL("INSERT OR REPLACE INTO CL (id,x,y,r,cl,timestamp) VALUES " + stringBuffer3.toString() + ";");
                            stringBuffer3.setLength(0);
                            i13 += -100;
                            z12 = true;
                            i15 = 100;
                        }
                        i10 = i13;
                        if (i14 >= i15) {
                            c.this.f16466h.execSQL("DELETE FROM CL WHERE id IN (" + stringBuffer.toString() + ");");
                            stringBuffer.setLength(0);
                            i14 += -100;
                            z11 = true;
                        }
                        i11 = i14;
                        str4 = str4;
                        jSONObject4 = jSONObject4;
                        str5 = str5;
                        c10 = StringUtil.COMMA;
                    }
                    str = str4;
                    str2 = str5;
                    if (i3 > 0) {
                        c.this.f16467i.execSQL("DELETE FROM CL WHERE id IN (" + stringBuffer2.toString() + ");");
                    }
                    if (i10 > 0) {
                        c.this.f16466h.execSQL("INSERT OR REPLACE INTO CL (id,x,y,r,cl,timestamp) VALUES " + stringBuffer3.toString() + ";");
                    }
                    if (i11 > 0) {
                        c.this.f16466h.execSQL("DELETE FROM CL WHERE id IN (" + stringBuffer.toString() + ");");
                    }
                }
                if (jSONObject == null || !jSONObject.has(com.quick.qt.analytics.pro.j.aq)) {
                    str3 = str;
                } else {
                    JSONObject jSONObject5 = jSONObject.getJSONObject(com.quick.qt.analytics.pro.j.aq);
                    Iterator<String> itKeys2 = jSONObject5.keys();
                    StringBuffer stringBuffer4 = new StringBuffer();
                    StringBuffer stringBuffer5 = new StringBuffer();
                    StringBuffer stringBuffer6 = new StringBuffer();
                    boolean z13 = true;
                    boolean z14 = true;
                    boolean z15 = true;
                    int i16 = 0;
                    int i17 = 0;
                    int i18 = 0;
                    while (true) {
                        str3 = str;
                        if (!itKeys2.hasNext()) {
                            break;
                        }
                        Iterator<String> it = itKeys2;
                        String next2 = itKeys2.next();
                        int i19 = i16;
                        String string2 = jSONObject5.getString(next2);
                        Double dValueOf2 = Double.valueOf(string2.split(",")[c]);
                        if (z13) {
                            z13 = false;
                        } else {
                            stringBuffer5.append(StringUtil.COMMA);
                        }
                        stringBuffer5.append(next2);
                        int i20 = i19 + 1;
                        if (dValueOf2.doubleValue() > d10) {
                            if (z15) {
                                z15 = false;
                            } else {
                                stringBuffer6.append(StringUtil.COMMA);
                            }
                            stringBuffer6.append('(');
                            stringBuffer6.append(next2);
                            stringBuffer6.append(StringUtil.COMMA);
                            stringBuffer6.append(string2);
                            stringBuffer6.append("," + (System.currentTimeMillis() / 1000));
                            stringBuffer6.append(')');
                            i17++;
                        } else {
                            z13 = z13;
                            int i21 = i17;
                            if (z14) {
                                z14 = false;
                            } else {
                                stringBuffer4.append(StringUtil.COMMA);
                            }
                            stringBuffer4.append(next2);
                            i18++;
                            i17 = i21;
                        }
                        int i22 = 100;
                        if (i20 >= 100) {
                            c.this.f16467i.execSQL("DELETE FROM AP WHERE id IN (" + stringBuffer5.toString() + ");");
                            stringBuffer5.setLength(0);
                            i16 = i19 + (-99);
                            z13 = true;
                            i22 = 100;
                        } else {
                            i16 = i20;
                        }
                        if (i17 >= i22) {
                            c.this.f16466h.execSQL("INSERT OR REPLACE INTO AP (id,x,y,r,cl,timestamp) VALUES " + stringBuffer6.toString() + ";");
                            stringBuffer6.setLength(0);
                            i17 += -100;
                            z15 = true;
                        }
                        if (i18 > 0) {
                            c.this.f16466h.execSQL("DELETE FROM AP WHERE id IN (" + stringBuffer4.toString() + ");");
                        }
                        str = str3;
                        itKeys2 = it;
                        z13 = z13;
                        jSONObject5 = jSONObject5;
                        stringBuffer4 = stringBuffer4;
                    }
                    StringBuffer stringBuffer7 = stringBuffer4;
                    int i23 = i16;
                    int i24 = i17;
                    if (i23 > 0) {
                        c.this.f16467i.execSQL("DELETE FROM AP WHERE id IN (" + stringBuffer5.toString() + ");");
                    }
                    if (i24 > 0) {
                        c.this.f16466h.execSQL("INSERT OR REPLACE INTO AP (id,x,y,r,cl,timestamp) VALUES " + stringBuffer6.toString() + ";");
                    }
                    if (i18 > 0) {
                        c.this.f16466h.execSQL("DELETE FROM AP WHERE id IN (" + stringBuffer7.toString() + ");");
                    }
                }
                String str7 = str2;
                c.this.f16466h.execSQL(String.format("DELETE FROM %s WHERE id NOT IN (SELECT id FROM %s ORDER BY timestamp DESC, frequency DESC LIMIT %d);", str7, str7, 200000));
                String str8 = str3;
                c.this.f16466h.execSQL(String.format("DELETE FROM %s WHERE id NOT IN (SELECT id FROM %s ORDER BY timestamp DESC, frequency DESC LIMIT %d);", str8, str8, 200000));
                c.this.f16467i.execSQL(String.format("DELETE FROM %s WHERE id NOT IN (SELECT id FROM %s ORDER BY frequency DESC LIMIT %d);", str7, str7, Integer.valueOf(LocationClientOption.MIN_AUTO_NOTIFY_INTERVAL)));
                c.this.f16467i.execSQL(String.format("DELETE FROM %s WHERE id NOT IN (SELECT id FROM %s ORDER BY frequency DESC LIMIT %d);", str8, str8, Integer.valueOf(LocationClientOption.MIN_AUTO_NOTIFY_INTERVAL)));
                if (jSONObject != null && !jSONObject.has(com.quick.qt.analytics.pro.j.aq) && !jSONObject.has("cell")) {
                    this.f16493a.c();
                }
                c.this.f16466h.setTransactionSuccessful();
                c.this.f16467i.setTransactionSuccessful();
                if (c.this.f16466h != null && c.this.f16466h.isOpen()) {
                    c.this.f16466h.endTransaction();
                }
                if (c.this.f16467i != null && c.this.f16467i.isOpen()) {
                    sQLiteDatabase = c.this.f16467i;
                    sQLiteDatabase.endTransaction();
                }
            } catch (Exception unused2) {
                this.f16493a.c();
                if (c.this.f16466h != null && c.this.f16466h.isOpen()) {
                    c.this.f16466h.endTransaction();
                }
                if (c.this.f16467i != null && c.this.f16467i.isOpen()) {
                    sQLiteDatabase = c.this.f16467i;
                }
            } finally {
                try {
                    if (c.this.f16466h != null && c.this.f16466h.isOpen()) {
                        c.this.f16466h.endTransaction();
                    }
                    if (c.this.f16467i != null && c.this.f16467i.isOpen()) {
                        c.this.f16467i.endTransaction();
                    }
                } catch (Exception unused3) {
                }
                c.C0087c c0087c = this.f16493a;
                c0087c.j = null;
                c0087c.f16486f = false;
            }
        } catch (Exception unused4) {
        }
    }
}
