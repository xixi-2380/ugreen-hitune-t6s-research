package B4;

import android.app.Activity;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothGatt;
import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteException;
import android.media.AudioRecord;
import android.net.Uri;
import android.os.Process;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import androidx.appcompat.widget.C0354u0;
import androidx.appcompat.widget.SearchView$SearchAutoComplete;
import androidx.appcompat.widget.Toolbar;
import androidx.p011lifecycle.AbstractC0960s;
import androidx.room.RoomDatabase;
import com.bumptech.glide.load.engine.C1034b;
import com.doubaosdk.doubaoagentsdk.AiAgentSdk;
import com.google.android.exoplayer2.AbstractC1141j;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.textfield.TextInputLayout;
import com.gyf.immersionbar.BarHide;
import com.gyf.immersionbar.OSUtils;
import com.luck.picture.lib.config.PictureMimeType;
import com.ocetnik.timer.BackgroundTimerModule;
import com.realsil.sdk.bbpro.params.Mmi;
import com.tencent.bugly.proguard.ag;
import com.tencent.bugly.proguard.au;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.lang.ref.ReferenceQueue;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.locks.Lock;
import kotlin.collections.EmptySet;
import kotlin.collections.builders.SetBuilder;
import kotlinx.coroutines.flow.U0;
import org.json.JSONException;
import org.json.JSONObject;
import p107i.J;
import p146l4.G;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class z implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f313a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f314b;

    public /* synthetic */ z(Object obj, int i3) {
        this.f313a = i3;
        this.f314b = obj;
    }

    public void a() {
        com.gyf.immersionbar.g gVar = (com.gyf.immersionbar.g) this.f314b;
        if (gVar == null || !gVar.f22287l) {
            return;
        }
        gVar.f22285h.getClass();
    }

    public Set b() throws IOException {
        androidx.room.p pVar = (androidx.room.p) this.f314b;
        SetBuilder setBuilder = new SetBuilder();
        Cursor cursorQuery$default = RoomDatabase.query$default(pVar.f13621a, new A3.a("SELECT * FROM room_table_modification_log WHERE invalidated = 1;", 26), null, 2, null);
        while (cursorQuery$default.moveToNext()) {
            try {
                setBuilder.add(Integer.valueOf(cursorQuery$default.getInt(0)));
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    R5.a.k(cursorQuery$default, th);
                    throw th2;
                }
            }
        }
        cursorQuery$default.close();
        Set setBuild = setBuilder.build();
        if (setBuild.isEmpty()) {
            return setBuild;
        }
        if (((androidx.room.p) this.f314b).f13627h == null) {
            throw new IllegalStateException("Required value was null.");
        }
        T0.e eVar = ((androidx.room.p) this.f314b).f13627h;
        if (eVar == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        eVar.k();
        return setBuild;
    }

    public void c() {
        com.gyf.immersionbar.g gVar = (com.gyf.immersionbar.g) this.f314b;
        if (gVar != null) {
            gVar.k();
            if (OSUtils.isEMUI3_x() && gVar.f22287l && !gVar.f22283f && gVar.f22285h.f22270m) {
                gVar.d();
            } else {
                gVar.c();
            }
            a();
        }
    }

    public void d() {
        com.gyf.immersionbar.g gVar;
        com.gyf.immersionbar.g gVar2 = (com.gyf.immersionbar.g) this.f314b;
        if (gVar2 != null) {
            if (gVar2.f22279a != null) {
                int i3 = com.gyf.immersionbar.d.f22274d;
                ArrayList arrayList = com.gyf.immersionbar.c.f22273a.f22275a;
                if (arrayList != null) {
                    arrayList.remove(gVar2);
                }
                int i10 = com.gyf.immersionbar.j.f22289a;
                com.gyf.immersionbar.j jVar = com.gyf.immersionbar.i.f22288a;
                gVar2.f22285h.getClass();
                jVar.getClass();
            }
            if (gVar2.f22284g && (gVar = gVar2.f22282e) != null) {
                com.gyf.immersionbar.b bVar = gVar.f22285h;
                bVar.getClass();
                if (bVar.f22263d != BarHide.FLAG_SHOW_BAR) {
                    gVar.h();
                }
            }
            gVar2.f22287l = false;
            this.f314b = null;
        }
    }

    public void e() {
        com.gyf.immersionbar.g gVar = (com.gyf.immersionbar.g) this.f314b;
        if (gVar != null) {
            gVar.k();
            if (gVar.f22283f || !gVar.f22287l || gVar.f22285h == null) {
                return;
            }
            if (OSUtils.isEMUI3_x() && gVar.f22285h.f22271n) {
                gVar.d();
            } else if (gVar.f22285h.f22263d != BarHide.FLAG_SHOW_BAR) {
                gVar.h();
            }
        }
    }

    /* JADX INFO: Infinite loop detected, blocks: 8, insns: 0 */
    @Override // java.lang.Runnable
    public final void run() {
        String str;
        Ee.l lVar;
        ArrayList arrayList;
        BluetoothDevice bluetoothDeviceP;
        View viewFindDrawerWithGravity;
        int width;
        Object obj;
        Set setB;
        Activity activity;
        int bondState = 10;
        int i3 = 0;
        switch (this.f313a) {
            case 0:
                p146l4.A a2 = (p146l4.A) ((y) this.f314b);
                G[] gArr = a2.f35498r;
                int length = gArr.length;
                while (i3 < length) {
                    G g3 = gArr[i3];
                    g3.l(true);
                    org.bouncycastle.jcajce.util.a aVar = g3.f35533i;
                    if (aVar != null) {
                        aVar.M(g3.f35529e);
                        g3.f35533i = null;
                        g3.f35532h = null;
                    }
                    i3++;
                }
                J j = a2.k;
                R3.j jVar = (R3.j) j.c;
                if (jVar != null) {
                    jVar.release();
                    j.c = null;
                }
                j.f30881d = null;
                return;
            case 1:
                ((B6.c) ((B6.a) this.f314b).f322b).l();
                return;
            case 2:
                String str2 = "StripWidthTestManage";
                long jCurrentTimeMillis = System.currentTimeMillis();
                Ba.a aVar2 = (Ba.a) this.f314b;
                if (aVar2.f367a != -1) {
                    long j2 = jCurrentTimeMillis - aVar2.f369d;
                    StringBuilder sb2 = new StringBuilder("0-");
                    aVar2.getClass();
                    sb2.append(aVar2.f367a);
                    ((LinkedHashMap) aVar2.j).put(sb2.toString(), Long.valueOf(j2));
                }
                aVar2.f369d = jCurrentTimeMillis;
                aVar2.f367a++;
                p058e3.a.c(new StringBuilder("readyNext---"), aVar2.f367a, "StripWidthTestManage");
                if (((HashMap) aVar2.f372g).containsKey(Integer.valueOf(aVar2.f367a))) {
                    aVar2.getClass();
                    p169n2.a.e("StripWidthTestManage", "readyNext--page--" + (aVar2.f367a + 1) + "/" + ((HashMap) aVar2.f372g).keySet().size());
                    byte[] bArr = (byte[]) ((HashMap) aVar2.f372g).get(Integer.valueOf(aVar2.f367a));
                    HashMap map = (HashMap) aVar2.f373h;
                    p094h1.a aVarA = p094h1.a.a();
                    int i10 = aVarA.k + 1;
                    aVarA.k = i10;
                    if (i10 > 65535) {
                        aVarA.k = 0;
                    }
                    aVar2.f370e = aVarA.k;
                    p058e3.a.c(new StringBuilder("--split send--"), bArr.length, "StripWidthTestManage");
                    StringBuffer stringBufferH = p000a.b.h(aVar2.f370e, true);
                    p169n2.a.b("StripWidthTestManage", "sendFileData----需要分包发送--" + bArr.length);
                    int iK = p094h1.a.a().k();
                    int i11 = iK + (-8);
                    int iA = AbstractC1141j.a(p094h1.c.a().c.f35456m, 1, i11, iK - 12);
                    int length2 = bArr.length / iA;
                    if (bArr.length % iA != 0) {
                        length2++;
                    }
                    new ArrayList();
                    p169n2.a.b("StripWidthTestManage", "start--frame-bytes--groupPage--" + length2);
                    int i12 = 0;
                    while (i12 < length2) {
                        byte[] bArr2 = new byte[iA];
                        if (bArr.length % iA != 0 && i12 == length2 - 1) {
                            bArr2 = new byte[bArr.length - (i12 * iA)];
                        }
                        System.arraycopy(bArr, i12 * iA, bArr2, 0, bArr2.length);
                        byte[] bArrI = p078fc.b.i(new byte[]{p078fc.b.h(127, 1)[0]}, bArr2);
                        p169n2.a.b(str2, "fram-bytes-pageall-" + bArrI.length);
                        ArrayList arrayList2 = new ArrayList();
                        int length3 = bArrI.length / i11;
                        if (bArrI.length % i11 != 0 && i12 == length2 - 1) {
                            length3++;
                        }
                        p169n2.a.b(str2, "fram-key--" + i12 + "--frameTotal--" + length3);
                        int i13 = 0;
                        int length4 = 0;
                        while (i13 < length3) {
                            int i14 = length3 - 1;
                            String str3 = str2;
                            byte[] bArr3 = bArr;
                            byte[] bArrI2 = p078fc.b.i(p078fc.b.i(p078fc.b.r(stringBufferH.toString()), p078fc.b.h(i14, 1)), p078fc.b.h(i13, 1));
                            byte[] bArr4 = new byte[i11];
                            if (bArrI.length % i11 != 0 && i13 == i14 && i12 == length2 - 1) {
                                bArr4 = new byte[bArrI.length % i11];
                            }
                            System.arraycopy(bArrI, length4, bArr4, 0, bArr4.length);
                            length4 += bArr4.length;
                            arrayList2.add(p078fc.b.i(bArrI2, bArr4));
                            i13++;
                            str2 = str3;
                            bArr = bArr3;
                        }
                        map.put(Integer.valueOf(i12), arrayList2);
                        i12++;
                        str2 = str2;
                    }
                    return;
                }
                return;
            case 3:
                String str4 = AiAgentSdk.getInstance().getSdkPath() + "cache/app_" + androidx.compose.foundation.text.o.m(new SimpleDateFormat("yyyy-MM-dd_HH-mm").format(new Date(System.currentTimeMillis())), PictureMimeType.WAV);
                p169n2.a.a("saveFile-path-" + str4);
                int minBufferSize = AudioRecord.getMinBufferSize(16000, 16, 2);
                Ee.l lVar2 = (Ee.l) this.f314b;
                long j3 = 16000;
                long j9 = 32000;
                byte[] bArr5 = new byte[minBufferSize];
                try {
                    FileInputStream fileInputStream = new FileInputStream(lVar2.f1493f);
                    FileOutputStream fileOutputStream = new FileOutputStream(str4);
                    long size = fileInputStream.getChannel().size();
                    long j10 = size + 36;
                    str = str4;
                    lVar = lVar2;
                    try {
                        fileOutputStream.write(new byte[]{82, 73, 70, 70, (byte) (j10 & 255), (byte) ((j10 >> 8) & 255), (byte) ((j10 >> 16) & 255), (byte) ((j10 >> 24) & 255), Mmi.AU_MMI_DEV_POWER_OFF_BUTTON_RELEASE, 65, Mmi.AU_MMI_DEV_POWER_OFF_BUTTON_PRESS, 69, Mmi.AU_MMI_SWITCH_NEXT_VOICE_PROMPT_LANGUAGE, Mmi.AU_MMI_LED2_SWITCH, Mmi.AU_MMI_RWS_SWITCH_CHANNEL, 32, 16, 0, 0, 0, 1, 0, (byte) 1, 0, (byte) (j3 & 255), (byte) ((j3 >> 8) & 255), (byte) ((j3 >> 16) & 255), (byte) ((j3 >> 24) & 255), (byte) (j9 & 255), (byte) ((j9 >> 8) & 255), (byte) ((j9 >> 16) & 255), (byte) ((j9 >> 24) & 255), (byte) 2, 0, 16, 0, Mmi.AU_MMI_AUDIO_EFFECT_PREVIOUS, Mmi.AU_MMI_AUDIO_EQ_PREVIOUS, Mmi.AU_MMI_RWS_SWITCH_CHANNEL, Mmi.AU_MMI_AUDIO_EQ_PREVIOUS, (byte) (size & 255), (byte) ((size >> 8) & 255), (byte) ((size >> 16) & 255), (byte) ((size >> 24) & 255)}, 0, 44);
                        while (fileInputStream.read(bArr5) != -1) {
                            fileOutputStream.write(bArr5);
                        }
                        fileInputStream.close();
                        fileOutputStream.close();
                    } catch (IOException e10) {
                        e = e10;
                        e.printStackTrace();
                    }
                    break;
                } catch (IOException e11) {
                    e = e11;
                    str = str4;
                    lVar = lVar2;
                }
                p070f1.a aVar3 = lVar.f1491d;
                if (aVar3 != null) {
                    aVar3.onFileSaved(str);
                    return;
                }
                return;
            case 4:
                synchronized (((I2.b) this.f314b).f2613a) {
                    I2.b bVar = (I2.b) this.f314b;
                    ArrayList arrayList3 = (ArrayList) bVar.f2615d;
                    arrayList = (ArrayList) bVar.c;
                    bVar.f2615d = arrayList;
                    bVar.c = arrayList3;
                    break;
                }
                int size2 = arrayList.size();
                while (i3 < size2) {
                    ((J2.c) ((I2.a) ((ArrayList) ((I2.b) this.f314b).f2615d).get(i3))).m();
                    i3++;
                }
                ((ArrayList) ((I2.b) this.f314b).f2615d).clear();
                return;
            case 5:
                int i15 = Je.c.f3008l + Je.c.f3009m + Je.c.f3014r;
                int i16 = Je.c.f3017u;
                if (i15 + i16 + Je.c.f3010n + Je.c.f3011o + Je.c.f3016t + i16 + Je.c.f3012p + Je.c.f3013q + Je.c.f3018v + Je.c.w > 0) {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("oaid", Je.c.a((Je.c) this.f314b, Je.c.f3008l, Je.c.f3009m, Je.c.f3014r, Je.c.f3015s));
                    contentValues.put("vaid", Je.c.a((Je.c) this.f314b, Je.c.f3010n, Je.c.f3011o, Je.c.f3016t, Je.c.f3017u));
                    contentValues.put("aaid", Je.c.a((Je.c) this.f314b, Je.c.f3012p, Je.c.f3013q, Je.c.f3018v, Je.c.w));
                    ContentValues[] contentValuesArr = {contentValues};
                    Je.a aVar4 = Je.c.k;
                    aVar4.getClass();
                    Uri uri = Uri.parse("content://com.vivo.vms.IdProvider/IdentifierId/STATISTICS_vivo");
                    if (uri != null) {
                        try {
                            Log.d("VMS_SDK_DB", "insert:" + aVar4.f2999a.getContentResolver().bulkInsert(uri, contentValuesArr));
                        } catch (Exception unused) {
                            Log.e("VMS_SDK_DB", "return insert is error");
                        }
                        break;
                    }
                    Je.c.f3013q = 0;
                    Je.c.f3012p = 0;
                    Je.c.f3011o = 0;
                    Je.c.f3010n = 0;
                    Je.c.f3009m = 0;
                    Je.c.f3008l = 0;
                    Je.c.w = 0;
                    Je.c.f3018v = 0;
                    Je.c.f3017u = 0;
                    Je.c.f3016t = 0;
                    Je.c.f3015s = 0;
                    Je.c.f3014r = 0;
                    return;
                }
                return;
            case 6:
                M4.d dVar = (M4.d) this.f314b;
                dVar.c = false;
                BottomSheetBehavior bottomSheetBehavior = (BottomSheetBehavior) dVar.f3369e;
                androidx.customview.widget.g gVar = bottomSheetBehavior.f21072M;
                if (gVar != null && gVar.h()) {
                    dVar.a(dVar.f3367b);
                    return;
                } else {
                    if (bottomSheetBehavior.f21071L == 2) {
                        bottomSheetBehavior.O(dVar.f3367b);
                        return;
                    }
                    return;
                }
            case 7:
                M5.d dVar2 = (M5.d) this.f314b;
                ArrayList arrayList4 = dVar2.c;
                M5.d dVar3 = (M5.d) dVar2.f3401h.f3369e;
                dVar3.getClass();
                com.bumptech.glide.load.resource.bitmap.y yVar = dVar3.f3396b;
                if (yVar != null) {
                    U0 u3 = (U0) ((com.google.common.reflect.x) yVar.f19568b).f22065b;
                    Boolean bool = Boolean.FALSE;
                    u3.getClass();
                    u3.l(null, bool);
                    return;
                }
                return;
            case 8:
                T5.o oVar = (T5.o) this.f314b;
                T5.n nVar = oVar.f4891e;
                if (oVar.c && oVar.f4890d) {
                    oVar.c = false;
                    try {
                        double dCurrentTimeMillis = System.currentTimeMillis() - T5.o.f4887g.doubleValue();
                        T5.j jVar2 = oVar.f4892f;
                        if (dCurrentTimeMillis >= jVar2.f4861m && dCurrentTimeMillis < jVar2.f4862n && nVar.f4881d.booleanValue()) {
                            double dRound = Math.round((dCurrentTimeMillis / 1000.0d) * 10.0d) / 10.0d;
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("$ae_session_length", dRound);
                            nVar.f4883f.G("$ae_total_app_sessions", 1.0d);
                            nVar.f4883f.G("$ae_total_app_session_length", dRound);
                            nVar.h("$ae_session", jSONObject, true);
                        }
                        break;
                    } catch (JSONException e12) {
                        e12.printStackTrace();
                    }
                    if (nVar.c.c) {
                        nVar.c();
                        return;
                    }
                    return;
                }
                return;
            case 9:
                BackgroundTimerModule backgroundTimerModule = (BackgroundTimerModule) this.f314b;
                backgroundTimerModule.sendEvent(backgroundTimerModule.reactContext, "backgroundTimer");
                return;
            case 10:
                Y6.f fVar = (Y6.f) this.f314b;
                if (fVar.f5337m == 513) {
                    String str5 = fVar.f5309F;
                    if (fVar.f5746a0 != null && (bluetoothDeviceP = fVar.P(str5)) != null) {
                        bondState = bluetoothDeviceP.getBondState();
                    }
                    F6.b.j(">> mBondState: " + bondState, fVar.f5328a);
                    fVar.g0();
                    return;
                }
                return;
            case 11:
                C0354u0 c0354u0 = (C0354u0) this.f314b;
                c0354u0.f7966l = null;
                c0354u0.drawableStateChanged();
                return;
            case 12:
                SearchView$SearchAutoComplete searchView$SearchAutoComplete = (SearchView$SearchAutoComplete) this.f314b;
                if (searchView$SearchAutoComplete.f7724g) {
                    ((InputMethodManager) searchView$SearchAutoComplete.getContext().getSystemService("input_method")).showSoftInput(searchView$SearchAutoComplete, 0);
                    searchView$SearchAutoComplete.f7724g = false;
                    return;
                }
                return;
            case 13:
                ((Toolbar) this.f314b).v();
                return;
            case 14:
                androidx.compose.ui.platform.r rVar = (androidx.compose.ui.platform.r) this.f314b;
                rVar.removeCallbacks(this);
                MotionEvent motionEvent = rVar.k0;
                if (motionEvent != null) {
                    i3 = motionEvent.getToolType(0) == 3 ? 1 : 0;
                    int actionMasked = motionEvent.getActionMasked();
                    if (i3 != 0) {
                        if (actionMasked == 10 || actionMasked == 1) {
                            return;
                        }
                    } else if (actionMasked == 1) {
                        return;
                    }
                    int i17 = (actionMasked == 7 || actionMasked == 9) ? 7 : 2;
                    androidx.compose.ui.platform.r rVar2 = (androidx.compose.ui.platform.r) this.f314b;
                    rVar2.D(motionEvent, i17, rVar2.f12028l0, false);
                    return;
                }
                return;
            case 15:
                ((androidx.customview.widget.g) this.f314b).q(0);
                return;
            case 16:
                androidx.drawerlayout.widget.g gVar2 = (androidx.drawerlayout.widget.g) this.f314b;
                androidx.drawerlayout.widget.h hVar = gVar2.f12869n;
                int i18 = gVar2.f12867l.f12850o;
                int i19 = gVar2.k;
                boolean z10 = i19 == 3;
                if (z10) {
                    viewFindDrawerWithGravity = hVar.findDrawerWithGravity(3);
                    width = (viewFindDrawerWithGravity != null ? -viewFindDrawerWithGravity.getWidth() : 0) + i18;
                } else {
                    viewFindDrawerWithGravity = hVar.findDrawerWithGravity(5);
                    width = hVar.getWidth() - i18;
                }
                if (viewFindDrawerWithGravity != null) {
                    if (((!z10 || viewFindDrawerWithGravity.getLeft() >= width) && (z10 || viewFindDrawerWithGravity.getLeft() <= width)) || hVar.getDrawerLockMode(viewFindDrawerWithGravity) != 0) {
                        return;
                    }
                    androidx.drawerlayout.widget.e eVar = (androidx.drawerlayout.widget.e) viewFindDrawerWithGravity.getLayoutParams();
                    gVar2.f12867l.t(viewFindDrawerWithGravity, width, viewFindDrawerWithGravity.getTop());
                    eVar.c = true;
                    hVar.invalidate();
                    View viewFindDrawerWithGravity2 = hVar.findDrawerWithGravity(i19 != 3 ? 3 : 5);
                    if (viewFindDrawerWithGravity2 != null) {
                        hVar.closeDrawer(viewFindDrawerWithGravity2);
                    }
                    hVar.cancelChildViewTouch();
                    return;
                }
                return;
            case 17:
                synchronized (((androidx.p011lifecycle.J) this.f314b).f13160a) {
                    obj = ((androidx.p011lifecycle.J) this.f314b).f13164f;
                    ((androidx.p011lifecycle.J) this.f314b).f13164f = androidx.p011lifecycle.J.k;
                    break;
                }
                ((androidx.p011lifecycle.J) this.f314b).h(obj);
                return;
            case 18:
                ((AbstractC0960s) this.f314b).c(null);
                return;
            case 19:
                Lock closeLock$room_runtime_release = ((androidx.room.p) this.f314b).f13621a.getCloseLock$room_runtime_release();
                closeLock$room_runtime_release.lock();
                try {
                    try {
                        if (((androidx.room.p) this.f314b).b() && ((androidx.room.p) this.f314b).f13625f.compareAndSet(true, false) && !((androidx.room.p) this.f314b).f13621a.inTransaction()) {
                            T0.a aVarQ = ((androidx.room.p) this.f314b).f13621a.getOpenHelper().Q();
                            aVarQ.t();
                            try {
                                setB = b();
                                aVarQ.q();
                                aVarQ.z();
                                closeLock$room_runtime_release.unlock();
                                if (setB.isEmpty()) {
                                    return;
                                }
                                androidx.room.p pVar = (androidx.room.p) this.f314b;
                                synchronized (pVar.j) {
                                    Iterator it = pVar.j.iterator();
                                    while (true) {
                                        p189p.b bVar2 = (p189p.b) it;
                                        if (bVar2.hasNext()) {
                                            ((androidx.room.o) ((Map.Entry) bVar2.next()).getValue()).a(setB);
                                        }
                                    }
                                }
                                return;
                            } catch (Throwable th) {
                                aVarQ.z();
                                throw th;
                            }
                        }
                        closeLock$room_runtime_release.unlock();
                        return;
                    } catch (Throwable th2) {
                        closeLock$room_runtime_release.unlock();
                        throw th2;
                    }
                } catch (SQLiteException e13) {
                    Log.e("ROOM", "Cannot run invalidation tracker. Is the db closed?", e13);
                    setB = EmptySet.INSTANCE;
                } catch (IllegalStateException e14) {
                    Log.e("ROOM", "Cannot run invalidation tracker. Is the db closed?", e14);
                    setB = EmptySet.INSTANCE;
                }
                break;
            case 20:
                com.bumptech.glide.l lVar3 = (com.bumptech.glide.l) this.f314b;
                lVar3.c.f(lVar3);
                return;
            case 21:
                Process.setThreadPriority(10);
                ((Runnable) this.f314b).run();
                return;
            case 22:
                D1.e eVar2 = (D1.e) this.f314b;
                eVar2.getClass();
                while (true) {
                    try {
                        eVar2.x((C1034b) ((ReferenceQueue) eVar2.f802d).remove());
                    } catch (InterruptedException unused2) {
                        Thread.currentThread().interrupt();
                    }
                }
                break;
            case 23:
                com.gyf.immersionbar.g gVar3 = (com.gyf.immersionbar.g) this.f314b;
                if (gVar3 == null || (activity = gVar3.f22279a) == null) {
                    return;
                }
                new com.gyf.immersionbar.a(activity);
                throw null;
            case 24:
                com.rnfs.b bVar3 = (com.rnfs.b) this.f314b;
                try {
                    com.rnfs.b.a(bVar3, bVar3.f25852a, bVar3.c);
                    bVar3.f25852a.f25850h.a(bVar3.c);
                    return;
                } catch (Exception e15) {
                    He.b bVar4 = bVar3.c;
                    bVar4.f2549d = e15;
                    bVar3.f25852a.f25850h.a(bVar4);
                    return;
                }
            case 25:
                com.rnfs.j jVar3 = (com.rnfs.j) this.f314b;
                try {
                    com.rnfs.j.a(jVar3, jVar3.f25874a);
                    jVar3.f25874a.f25871g.b(jVar3.f25875b);
                    return;
                } catch (Exception e16) {
                    C4.u uVar = jVar3.f25875b;
                    uVar.f640e = e16;
                    jVar3.f25874a.f25871g.b(uVar);
                    return;
                }
            case 26:
                ag.c((List) this.f314b);
                return;
            case 27:
                au.a((au) this.f314b);
                return;
            case 28:
                ((BluetoothGatt) ((p074f6.g) this.f314b).f30362b).disconnect();
                return;
            default:
                CheckableImageButton checkableImageButton = ((TextInputLayout) this.f314b).c.f30526g;
                checkableImageButton.performClick();
                checkableImageButton.jumpDrawablesToCurrentState();
                return;
        }
    }

    public z(Activity activity) {
        this.f313a = 23;
        if (activity == null || ((com.gyf.immersionbar.g) this.f314b) != null) {
            return;
        }
        this.f314b = new com.gyf.immersionbar.g(activity);
    }
}
