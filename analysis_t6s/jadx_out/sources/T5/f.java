package T5;

import android.bluetooth.BluetoothAdapter;
import android.content.Context;
import android.database.sqlite.SQLiteException;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.telephony.TelephonyManager;
import android.util.DisplayMetrics;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.mixpanel.android.mpmetrics.MPDbAdapter$Table;
import com.mixpanel.android.util.RemoteService$ServiceUnavailableException;
import com.quick.qt.commonsdk.statistics.AnalyticsConstants;
import java.io.File;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.MalformedURLException;
import java.net.SocketTimeoutException;
import java.util.HashMap;
import java.util.Iterator;
import javax.net.ssl.SSLSocketFactory;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class f extends Handler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public m f4836a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f4837b;
    public long c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f4838d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ g f4839e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(g gVar, Looper looper) {
        super(looper);
        this.f4839e = gVar;
        this.f4836a = null;
        Context context = gVar.f4845g.f4848b;
        synchronized (s.f4914h) {
            try {
                if (s.f4913g == null) {
                    s.f4913g = new s(context.getApplicationContext());
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        gVar.f4844f = s.f4913g;
        this.f4837b = gVar.f4845g.c.f4853b;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00f9  */
    public final JSONObject a(a aVar) throws JSONException {
        Boolean boolValueOf;
        String str;
        BluetoothAdapter defaultAdapter;
        boolean z10;
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = aVar.f4834b;
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put("mp_lib", "android");
        jSONObject3.put("$lib_version", "7.5.2");
        jSONObject3.put("$os", AnalyticsConstants.SDK_TYPE);
        String str2 = Build.VERSION.RELEASE;
        if (str2 == null) {
            str2 = "UNKNOWN";
        }
        jSONObject3.put("$os_version", str2);
        String str3 = Build.MANUFACTURER;
        if (str3 == null) {
            str3 = "UNKNOWN";
        }
        jSONObject3.put("$manufacturer", str3);
        String str4 = Build.BRAND;
        if (str4 == null) {
            str4 = "UNKNOWN";
        }
        jSONObject3.put("$brand", str4);
        String str5 = Build.MODEL;
        jSONObject3.put("$model", str5 != null ? str5 : "UNKNOWN");
        g gVar = this.f4839e;
        DisplayMetrics displayMetrics = gVar.f4844f.f4917d;
        jSONObject3.put("$screen_dpi", displayMetrics.densityDpi);
        jSONObject3.put("$screen_height", displayMetrics.heightPixels);
        jSONObject3.put("$screen_width", displayMetrics.widthPixels);
        String str6 = gVar.f4844f.f4918e;
        if (str6 != null) {
            jSONObject3.put("$app_version", str6);
            jSONObject3.put("$app_version_string", str6);
        }
        Integer num = gVar.f4844f.f4919f;
        if (num != null) {
            String strValueOf = String.valueOf(num);
            jSONObject3.put("$app_release", strValueOf);
            jSONObject3.put("$app_build_number", strValueOf);
        }
        Boolean bool = gVar.f4844f.f4916b;
        bool.booleanValue();
        jSONObject3.put("$has_nfc", bool.booleanValue());
        Boolean bool2 = gVar.f4844f.c;
        bool2.booleanValue();
        jSONObject3.put("$has_telephone", bool2.booleanValue());
        TelephonyManager telephonyManager = (TelephonyManager) gVar.f4844f.f4915a.getSystemService("phone");
        Boolean boolValueOf2 = null;
        String networkOperatorName = telephonyManager != null ? telephonyManager.getNetworkOperatorName() : null;
        if (networkOperatorName != null && !networkOperatorName.trim().isEmpty()) {
            jSONObject3.put("$carrier", networkOperatorName);
        }
        Context context = gVar.f4844f.f4915a;
        if (context.checkCallingOrSelfPermission("android.permission.ACCESS_NETWORK_STATE") == 0) {
            NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
            if (activeNetworkInfo != null) {
                z10 = activeNetworkInfo.getType() == 1 && activeNetworkInfo.isConnected();
            }
            boolValueOf = Boolean.valueOf(z10);
        } else {
            boolValueOf = null;
        }
        if (boolValueOf != null) {
            jSONObject3.put("$wifi", boolValueOf.booleanValue());
        }
        Context context2 = gVar.f4844f.f4915a;
        try {
            if (context2.getPackageManager().checkPermission("android.permission.BLUETOOTH", context2.getPackageName()) == 0 && (defaultAdapter = BluetoothAdapter.getDefaultAdapter()) != null) {
                boolValueOf2 = Boolean.valueOf(defaultAdapter.isEnabled());
            }
        } catch (Exception unused) {
        }
        if (boolValueOf2 != null) {
            jSONObject3.put("$bluetooth_enabled", boolValueOf2);
        }
        Context context3 = gVar.f4844f.f4915a;
        if (context3.getPackageManager().hasSystemFeature("android.hardware.bluetooth_le")) {
            str = "ble";
        } else {
            str = context3.getPackageManager().hasSystemFeature("android.hardware.bluetooth") ? "classic" : "none";
        }
        jSONObject3.put("$bluetooth_version", str);
        jSONObject3.put("token", aVar.f4833a);
        if (jSONObject2 != null) {
            Iterator<String> itKeys = jSONObject2.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                jSONObject3.put(next, jSONObject2.get(next));
            }
        }
        jSONObject.put("event", aVar.c);
        jSONObject.put(TmpConstant.DEVICE_MODEL_PROPERTIES, jSONObject3);
        jSONObject.put("$mp_metadata", aVar.f4832d);
        return jSONObject;
    }

    public final void b(m mVar, String str) throws Throwable {
        boolean z10;
        this.f4839e.f4845g.getClass();
        h hVar = this.f4839e.f4845g;
        Context context = hVar.f4848b;
        synchronized (hVar.c) {
        }
        if (com.bumptech.glide.e.f19271b) {
            z10 = false;
        } else {
            boolean z11 = true;
            try {
                NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
                if (activeNetworkInfo == null) {
                    com.th3rdwave.safeareacontext.g.c0("MixpanelAPI.Message", "A default network has not been set so we cannot be certain whether we are offline");
                } else {
                    boolean zIsConnectedOrConnecting = activeNetworkInfo.isConnectedOrConnecting();
                    StringBuilder sb2 = new StringBuilder("ConnectivityManager says we ");
                    sb2.append(zIsConnectedOrConnecting ? "are" : "are not");
                    sb2.append(" online");
                    com.th3rdwave.safeareacontext.g.c0("MixpanelAPI.Message", sb2.toString());
                    z11 = zIsConnectedOrConnecting;
                }
            } catch (SecurityException unused) {
                com.th3rdwave.safeareacontext.g.c0("MixpanelAPI.Message", "Don't have permission to check connectivity, will assume we are online");
            }
            z10 = z11;
        }
        if (!z10) {
            h.a(this.f4839e.f4845g, "Not flushing data to Mixpanel because the device is not connected to the internet.");
            return;
        }
        c(mVar, str, MPDbAdapter$Table.EVENTS, this.f4839e.f4845g.c.f4859i);
        c(mVar, str, MPDbAdapter$Table.PEOPLE, this.f4839e.f4845g.c.j);
        c(mVar, str, MPDbAdapter$Table.GROUPS, this.f4839e.f4845g.c.k);
    }

    public final void c(m mVar, String str, MPDbAdapter$Table mPDbAdapter$Table, String str2) throws Throwable {
        boolean z10;
        boolean z11;
        String str3;
        int i3;
        int i10;
        int i11;
        int i12;
        String str4 = "MixpanelAPI.Messages";
        h hVar = this.f4839e.f4845g;
        String[] strArrE = mVar.e(mPDbAdapter$Table, str);
        char c = 0;
        int i13 = 2;
        Integer numValueOf = strArrE != null ? Integer.valueOf(strArrE[2]) : 0;
        while (strArrE != null && numValueOf.intValue() > 0) {
            String str5 = strArrE[c];
            String str6 = strArrE[1];
            char[] cArr = U5.a.f5212a;
            byte[] bytes = str6.getBytes();
            int i14 = i13;
            int length = bytes.length;
            int i15 = ((length * 4) + 2) / 3;
            Integer num = numValueOf;
            char[] cArr2 = new char[((length + 2) / 3) * 4];
            int i16 = 0;
            int i17 = 0;
            while (i16 < length) {
                int i18 = i16;
                int i19 = i18 + 1;
                byte b10 = bytes[i18];
                String str7 = str5;
                int i20 = b10 & 255;
                if (i19 < length) {
                    i10 = bytes[i19] & 255;
                    i3 = i18 + 2;
                } else {
                    i3 = i19;
                    i10 = 0;
                }
                if (i3 < length) {
                    i11 = i3 + 1;
                    i12 = bytes[i3] & 255;
                } else {
                    i11 = i3;
                    i12 = 0;
                }
                int i21 = ((b10 & 3) << 4) | (i10 >>> 4);
                int i22 = ((i10 & 15) << 2) | (i12 >>> 6);
                int i23 = i12 & 63;
                char[] cArr3 = U5.a.f5212a;
                cArr2[i17] = cArr3[i20 >>> 2];
                int i24 = i17 + 2;
                cArr2[i17 + 1] = cArr3[i21];
                char c10 = '=';
                cArr2[i24] = i24 < i15 ? cArr3[i22] : '=';
                int i25 = i17 + 3;
                if (i25 < i15) {
                    c10 = cArr3[i23];
                }
                cArr2[i25] = c10;
                i17 += 4;
                str5 = str7;
                i16 = i11;
            }
            String str8 = str5;
            String str9 = new String(cArr2);
            HashMap map = new HashMap();
            map.put("data", str9);
            if (j.f4851r) {
                map.put("verbose", "1");
            }
            try {
                try {
                    SSLSocketFactory sSLSocketFactoryB = hVar.c.b();
                    hVar.c.getClass();
                    byte[] bArrE = com.bumptech.glide.e.E(str2, map, sSLSocketFactoryB);
                    if (bArrE == null) {
                        try {
                            h.a(hVar, "Response was null, unexpected failure posting to " + str2 + ".");
                            z11 = false;
                        } catch (OutOfMemoryError e10) {
                            e = e10;
                            z11 = false;
                            com.th3rdwave.safeareacontext.g.x(str4, "Out of memory when posting to " + str2 + ".", e);
                        } catch (MalformedURLException e11) {
                            e = e11;
                            z11 = false;
                            com.th3rdwave.safeareacontext.g.x(str4, "Cannot interpret " + str2 + " as a URL.", e);
                        }
                    } else {
                        try {
                            String str10 = new String(bArrE, "UTF-8");
                            if (this.f4838d > 0) {
                                z10 = false;
                                try {
                                    this.f4838d = 0;
                                    removeMessages(i14, str);
                                } catch (RemoteService$ServiceUnavailableException e12) {
                                    e = e12;
                                    h.b(hVar, "Cannot post message to " + str2 + ".", e);
                                    this.c = (long) (e.getRetryAfter() * 1000);
                                    z11 = z10;
                                } catch (IOException e13) {
                                    e = e13;
                                    h.b(hVar, "Cannot post message to " + str2 + ".", e);
                                    z11 = z10;
                                } catch (OutOfMemoryError e14) {
                                    e = e14;
                                    z11 = true;
                                    com.th3rdwave.safeareacontext.g.x(str4, "Out of memory when posting to " + str2 + ".", e);
                                } catch (MalformedURLException e15) {
                                    e = e15;
                                    z11 = true;
                                    com.th3rdwave.safeareacontext.g.x(str4, "Cannot interpret " + str2 + " as a URL.", e);
                                } catch (SocketTimeoutException e16) {
                                    e = e16;
                                    h.b(hVar, "Cannot post message to " + str2 + ".", e);
                                    z11 = z10;
                                }
                            }
                            h.a(hVar, "Successfully posted to " + str2 + ": \n" + str6);
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append("Response was ");
                            sb2.append(str10);
                            h.a(hVar, sb2.toString());
                            z11 = true;
                        } catch (UnsupportedEncodingException e17) {
                            z10 = false;
                            throw new RuntimeException("UTF not supported on this platform?", e17);
                        }
                    }
                } catch (OutOfMemoryError e18) {
                    e = e18;
                } catch (MalformedURLException e19) {
                    e = e19;
                }
            } catch (RemoteService$ServiceUnavailableException e20) {
                e = e20;
                z10 = false;
            } catch (SocketTimeoutException e21) {
                e = e21;
                z10 = false;
            } catch (IOException e22) {
                e = e22;
                z10 = false;
            }
            if (!z11) {
                removeMessages(2, str);
                long jMax = Math.max(((long) Math.pow(2.0d, this.f4838d)) * 60000, this.c);
                this.c = jMax;
                this.c = Math.min(jMax, 600000L);
                Message messageObtain = Message.obtain();
                messageObtain.what = 2;
                messageObtain.obj = str;
                sendMessageDelayed(messageObtain, this.c);
                this.f4838d++;
                h.a(hVar, "Retrying this batch of events in " + this.c + " ms");
                return;
            }
            h.a(hVar, "Not retrying this batch of events, deleting them from DB.");
            l lVar = mVar.f4876a;
            String name = mPDbAdapter$Table.getName();
            try {
                try {
                    str3 = str4;
                    try {
                        lVar.getWritableDatabase().delete(name, new StringBuffer("_id <= " + str8 + " AND token = '" + str + "'").toString(), null);
                    } catch (SQLiteException e23) {
                        e = e23;
                        com.th3rdwave.safeareacontext.g.x("MixpanelAPI.Database", "Could not clean sent Mixpanel records from " + name + ". Re-initializing database.", e);
                        lVar.a();
                    } catch (Exception e24) {
                        e = e24;
                        com.th3rdwave.safeareacontext.g.x("MixpanelAPI.Database", "Unknown exception. Could not clean sent Mixpanel records from " + name + ".Re-initializing database.", e);
                        lVar.a();
                    }
                } catch (Throwable th) {
                    lVar.close();
                    throw th;
                }
            } catch (SQLiteException e25) {
                e = e25;
                str3 = str4;
            } catch (Exception e26) {
                e = e26;
                str3 = str4;
            }
            lVar.close();
            strArrE = mVar.e(mPDbAdapter$Table, str);
            numValueOf = strArrE != null ? Integer.valueOf(strArrE[2]) : num;
            str4 = str3;
            c = 0;
            i13 = 2;
        }
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) throws Throwable {
        int iG;
        String str;
        if (this.f4836a == null) {
            h hVar = this.f4839e.f4845g;
            m mVarF = m.f(hVar.f4848b, hVar.c);
            this.f4836a = mVarF;
            mVarF.d(System.currentTimeMillis() - this.f4839e.f4845g.c.f4854d, MPDbAdapter$Table.EVENTS);
            this.f4836a.d(System.currentTimeMillis() - this.f4839e.f4845g.c.f4854d, MPDbAdapter$Table.PEOPLE);
        }
        try {
            int i3 = message.what;
            if (i3 == 0) {
                d dVar = (d) message.obj;
                MPDbAdapter$Table mPDbAdapter$Table = !dVar.f4834b.has("$distinct_id") ? MPDbAdapter$Table.ANONYMOUS_PEOPLE : MPDbAdapter$Table.PEOPLE;
                h.a(this.f4839e.f4845g, "Queuing people record for sending later");
                h.a(this.f4839e.f4845g, "    " + dVar.f4834b.toString());
                str = dVar.f4833a;
                iG = this.f4836a.b(dVar.f4834b, str, mPDbAdapter$Table);
                if (!dVar.f4834b.has("$distinct_id")) {
                    iG = 0;
                }
            } else {
                if (i3 == 3) {
                    if (message.obj != null) {
                        throw new ClassCastException();
                    }
                    h.a(this.f4839e.f4845g, "Queuing group record for sending later");
                    throw null;
                }
                if (i3 == 1) {
                    a aVar = (a) message.obj;
                    try {
                        JSONObject jSONObjectA = a(aVar);
                        h.a(this.f4839e.f4845g, "Queuing event for sending later");
                        h.a(this.f4839e.f4845g, "    " + jSONObjectA.toString());
                        str = aVar.f4833a;
                        try {
                            iG = this.f4836a.b(jSONObjectA, str, MPDbAdapter$Table.EVENTS);
                        } catch (JSONException e10) {
                            e = e10;
                            com.th3rdwave.safeareacontext.g.x("MixpanelAPI.Messages", "Exception tracking event " + aVar.c, e);
                            iG = -3;
                        }
                    } catch (JSONException e11) {
                        e = e11;
                        str = null;
                    }
                } else if (i3 == 4) {
                    e eVar = (e) message.obj;
                    String str2 = eVar.f4835b;
                    str = eVar.f4833a;
                    iG = this.f4836a.g(str, str2);
                } else {
                    if (i3 == 7) {
                        str = ((b) message.obj).f4833a;
                        this.f4836a.c(MPDbAdapter$Table.ANONYMOUS_PEOPLE, str);
                    } else {
                        if (i3 == 8) {
                            if (message.obj != null) {
                                throw new ClassCastException();
                            }
                            throw null;
                        }
                        if (i3 == 2) {
                            h.a(this.f4839e.f4845g, "Flushing queue due to scheduled or forced flush");
                            g.a(this.f4839e);
                            str = (String) message.obj;
                            b(this.f4836a, str);
                        } else if (i3 == 6) {
                            str = ((b) message.obj).f4833a;
                            this.f4836a.c(MPDbAdapter$Table.EVENTS, str);
                            this.f4836a.c(MPDbAdapter$Table.PEOPLE, str);
                            this.f4836a.c(MPDbAdapter$Table.GROUPS, str);
                            this.f4836a.c(MPDbAdapter$Table.ANONYMOUS_PEOPLE, str);
                        } else {
                            if (i3 == 5) {
                                com.th3rdwave.safeareacontext.g.d0("MixpanelAPI.Messages", "Worker received a hard kill. Dumping all events and force-killing. Thread id " + Thread.currentThread().getId());
                                synchronized (this.f4839e.f4840a) {
                                    this.f4836a.f4876a.a();
                                    this.f4839e.f4841b = null;
                                    Looper.myLooper().quit();
                                }
                            } else if (i3 == 9) {
                                com.facebook.imagepipeline.nativecode.b.X((File) message.obj);
                            } else {
                                com.th3rdwave.safeareacontext.g.w("MixpanelAPI.Messages", "Unexpected message received by Mixpanel worker: " + message);
                            }
                            iG = -3;
                            str = null;
                        }
                    }
                    iG = -3;
                }
            }
            h hVar2 = this.f4839e.f4845g;
            if ((iG >= hVar2.c.f4852a || iG == -2) && this.f4838d <= 0 && str != null) {
                h.a(hVar2, "Flushing queue due to bulk upload limit (" + iG + ") for project " + str);
                g.a(this.f4839e);
                b(this.f4836a, str);
                return;
            }
            if (iG <= 0 || hasMessages(2, str)) {
                return;
            }
            h.a(this.f4839e.f4845g, "Queue depth " + iG + " - Adding flush in " + this.f4837b);
            if (this.f4837b >= 0) {
                Message messageObtain = Message.obtain();
                messageObtain.what = 2;
                messageObtain.obj = str;
                messageObtain.arg1 = 1;
                sendMessageDelayed(messageObtain, this.f4837b);
            }
        } catch (RuntimeException e12) {
            com.th3rdwave.safeareacontext.g.x("MixpanelAPI.Messages", "Worker threw an unhandled exception", e12);
            synchronized (this.f4839e.f4840a) {
                this.f4839e.f4841b = null;
                try {
                    Looper.myLooper().quit();
                    com.th3rdwave.safeareacontext.g.x("MixpanelAPI.Messages", "Mixpanel will not process any more analytics messages", e12);
                } catch (Exception e13) {
                    com.th3rdwave.safeareacontext.g.x("MixpanelAPI.Messages", "Could not halt looper", e13);
                }
            }
        }
    }
}
