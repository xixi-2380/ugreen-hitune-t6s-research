package Ba;

import Ee.n;
import Nb.A;
import Nb.x;
import android.app.Application;
import android.bluetooth.BluetoothDevice;
import android.content.Context;
import android.graphics.Typeface;
import android.os.Handler;
import android.os.Message;
import android.os.StrictMode;
import android.text.TextUtils;
import android.util.Log;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.fragment.app.D0;
import androidx.recyclerview.widget.C0980g;
import androidx.recyclerview.widget.C1003s;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.baidu.location.LocationClientOption;
import com.google.gson.Gson;
import com.jieli.bluetooth_connect.impl.BluetoothManager;
import com.jieli.bluetooth_connect.util.JL_Log;
import com.startburst.sdk.api.ISpeekerListCallback;
import com.startburst.sdk.api.IVoiceChatCallback;
import com.startburst.sdk.core.model.TtsSampleRate;
import com.startburst.sdk.core.model.VoiceChatIntent;
import com.startburst.sdk.req.VcSpeeker;
import com.tencent.bugly.BuglyStrategy;
import com.tencent.bugly.crashreport.crash.anr.TraceFileHelper;
import com.tencent.bugly.proguard.C1424s;
import com.tencent.bugly.proguard.a0;
import com.tencent.bugly.proguard.ai;
import com.tencent.bugly.proguard.al;
import com.tencent.bugly.proguard.aq;
import com.tencent.bugly.proguard.ay;
import com.ugreen.aiaudio.vendor.joygem.s;
import com.ugreen.uikit.dialog.S;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.lang.reflect.Method;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.stream.Collectors;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.reflect.jvm.internal.impl.load.java.z;
import kotlinx.coroutines.AbstractC2133w;
import kotlinx.coroutines.C2122k;
import kotlinx.coroutines.D;
import kotlinx.coroutines.Y;
import okhttp3.WebSocket;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class m implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f403a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f404b;
    public final Object c;

    public /* synthetic */ m(int i3, Object obj, Object obj2) {
        this.f403a = i3;
        this.f404b = obj2;
        this.c = obj;
    }

    private final void a() {
        IVoiceChatCallback iVoiceChatCallback;
        try {
            JSONObject jSONObject = new JSONObject((String) this.f404b);
            p169n2.a.b("VoiceChatWs", "Received JSON start ");
            int i3 = jSONObject.getInt(TmpConstant.PAYLOAD_CODE);
            if (i3 == 200 || i3 == 20000) {
                if (jSONObject.has("textResult")) {
                    String string = jSONObject.getString("textResult");
                    if (!TextUtils.isEmpty(string) && !string.equals(TmpConstant.GROUP_ROLE_UNKNOWN)) {
                        boolean z10 = jSONObject.getBoolean("definite");
                        boolean z11 = jSONObject.has("isAsrFinish") ? jSONObject.getBoolean("isAsrFinish") : false;
                        int i10 = jSONObject.getInt("dialogId");
                        IVoiceChatCallback iVoiceChatCallback2 = ((n) ((Ee.f) this.c).c).f1532y;
                        if (iVoiceChatCallback2 != null) {
                            iVoiceChatCallback2.OnAsr(i10, z10, z11, string);
                        }
                        if (z10) {
                            p094h1.a.a().f(0, z10, string, i10, jSONObject.has("definiteIndex") ? jSONObject.getInt("definiteIndex") : 0);
                        }
                    }
                    if (jSONObject.getBoolean("definite")) {
                        p094h1.a.a().h(74, p078fc.b.j(new byte[]{12, 0}, p078fc.b.q(jSONObject.getInt("dialogId"), 4)));
                    }
                }
                if (jSONObject.has("responseText")) {
                    String string2 = jSONObject.getString("responseText");
                    if (!TextUtils.isEmpty(string2) && !string2.equals(TmpConstant.GROUP_ROLE_UNKNOWN)) {
                        boolean z12 = jSONObject.getBoolean("conversationFinish");
                        int i11 = jSONObject.getInt("dialogId");
                        IVoiceChatCallback iVoiceChatCallback3 = ((n) ((Ee.f) this.c).c).f1532y;
                        if (iVoiceChatCallback3 != null) {
                            iVoiceChatCallback3.OnRespond(i11, z12, string2);
                        }
                        String strReplace = (TextUtils.isEmpty(((n) ((Ee.f) this.c).c).x) || !string2.startsWith(((n) ((Ee.f) this.c).c).x)) ? string2 : string2.replace(((n) ((Ee.f) this.c).c).x, "");
                        ((n) ((Ee.f) this.c).c).x = string2;
                        p094h1.a.a().f(1, z12, strReplace, i11, jSONObject.has("definiteIndex") ? jSONObject.getInt("definiteIndex") : 0);
                        if (z12) {
                            ((n) ((Ee.f) this.c).c).x = "";
                        }
                    }
                }
                if (jSONObject.has("tagType") && jSONObject.has("tagContent")) {
                    String string3 = jSONObject.getString("tagType");
                    String string4 = jSONObject.getString("tagContent");
                    if (string3.equals("emotion") && !TextUtils.isEmpty(string4) && ((n) ((Ee.f) this.c).c).f1518g.containsKey(string4)) {
                        p169n2.a.b("VoiceChatWs", "emotion--" + string4);
                        p094h1.a.a().h(75, p078fc.b.j(new byte[]{2, 0}, p078fc.b.q(jSONObject.getInt("dialogId"), 2), new byte[]{1, (byte) (((Integer) ((n) ((Ee.f) this.c).c).f1518g.get(string4)).intValue() & 255)}));
                    }
                }
                if (jSONObject.has("speakerList")) {
                    List<VcSpeeker> list = (List) Tb.b.a(VcSpeeker.class, jSONObject.getJSONArray("speakerList").toString()).stream().filter(new Ee.j()).collect(Collectors.toList());
                    ISpeekerListCallback iSpeekerListCallback = ((n) ((Ee.f) this.c).c).f1533z;
                    if (iSpeekerListCallback != null) {
                        iSpeekerListCallback.onResult(list);
                    }
                }
                if (jSONObject.has("intent")) {
                    String strOptString = jSONObject.optString("intent");
                    p169n2.a.b("VoiceChatWs", "text = " + ((String) this.f404b) + "intent = " + strOptString);
                    if (!TextUtils.isEmpty(strOptString) && !strOptString.equals(TmpConstant.GROUP_ROLE_UNKNOWN)) {
                        VoiceChatIntent voiceChatIntent = (VoiceChatIntent) new Gson().fromJson(strOptString, VoiceChatIntent.class);
                        if (((n) ((Ee.f) this.c).c).f1532y != null) {
                            ((n) ((Ee.f) this.c).c).f1532y.onIntent(voiceChatIntent, jSONObject.getInt("dialogId"), (String) this.f404b);
                        }
                    }
                }
            } else if (i3 == 6103) {
                p169n2.a.b("VoiceChatWs", "restart " + ((n) ((Ee.f) this.c).c).f1520i);
                if (TextUtils.isEmpty(((n) ((Ee.f) this.c).c).f1520i)) {
                    return;
                }
                n nVar = (n) ((Ee.f) this.c).c;
                nVar.f1527r = false;
                nVar.c(nVar.k, nVar.f1520i, nVar.j, nVar.f1521l, nVar.f1522m);
            } else if (i3 == 600001) {
                TtsSampleRate ttsSampleRate = (TtsSampleRate) new Gson().fromJson((String) this.f404b, TtsSampleRate.class);
                if (ttsSampleRate != null && ttsSampleRate.getPlayAudioSampleRate() > 0) {
                    int dialogId = ttsSampleRate.getDialogId();
                    int playAudioSampleRate = ttsSampleRate.getPlayAudioSampleRate();
                    synchronized (this) {
                        try {
                            if (!TextUtils.equals(((n) ((Ee.f) this.c).c).f1525p, ttsSampleRate.getRequestId())) {
                                ((n) ((Ee.f) this.c).c).f1525p = ttsSampleRate.getRequestId();
                                ((n) ((Ee.f) this.c).c).f1526q.clear();
                            }
                            ((n) ((Ee.f) this.c).c).f1526q.put(Integer.valueOf(dialogId), Integer.valueOf(playAudioSampleRate));
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    IVoiceChatCallback iVoiceChatCallback4 = ((n) ((Ee.f) this.c).c).f1532y;
                    if (iVoiceChatCallback4 != null) {
                        iVoiceChatCallback4.onTtsSampleRate(ttsSampleRate.getDialogId(), ttsSampleRate.getPlayAudioSampleRate());
                    }
                }
            } else if (i3 == 6002) {
                p169n2.a.b("VoiceChatWs", "6002 restart " + ((n) ((Ee.f) this.c).c).f1520i);
                n nVar2 = (n) ((Ee.f) this.c).c;
                nVar2.f1528s = true;
                WebSocket webSocket = nVar2.f1516e;
                if (webSocket != null) {
                    webSocket.cancel();
                }
            } else if (i3 == 6400) {
                p169n2.a.b("VoiceChatWs", "识别错误：" + jSONObject.getString("msg"));
                iVoiceChatCallback = ((n) ((Ee.f) this.c).c).f1532y;
                if (iVoiceChatCallback != null) {
                    iVoiceChatCallback.onError(i3, jSONObject.getString("msg"));
                }
            } else {
                iVoiceChatCallback = ((n) ((Ee.f) this.c).c).f1532y;
                if (iVoiceChatCallback != null) {
                    iVoiceChatCallback.onError(i3, jSONObject.getString("msg"));
                }
            }
            p169n2.a.b("VoiceChatWs", "Received JSON over ");
        } catch (JSONException e10) {
            e10.printStackTrace();
            IVoiceChatCallback iVoiceChatCallback5 = ((n) ((Ee.f) this.c).c).f1532y;
            if (iVoiceChatCallback5 != null) {
                iVoiceChatCallback5.onError(-1002, "Received JSONException");
            }
            p169n2.a.b("VoiceChatWs", "Received JSONException " + e10.getMessage());
        }
    }

    /* JADX WARN: Failed to build post-dominance tree
    java.lang.ArrayIndexOutOfBoundsException: Index 249 out of bounds for length 249
    	at jadx.core.dex.visitors.blocks.DominatorTree.build(DominatorTree.java:68)
    	at jadx.core.dex.visitors.blocks.PostDominatorTree.compute(PostDominatorTree.java:32)
    	at jadx.core.dex.visitors.blocks.BlockProcessor.processBlocksTree(BlockProcessor.java:93)
    	at jadx.core.dex.visitors.blocks.BlockProcessor.visit(BlockProcessor.java:50)
     */
    @Override // java.lang.Runnable
    public final void run() {
        String strF;
        int responseCode = -1;
        int i3 = 0;
        switch (this.f403a) {
            case 0:
                i iVar = (i) this.f404b;
                String strA = "";
                try {
                    HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(iVar.c).openConnection();
                    httpURLConnection.setConnectTimeout(LocationClientOption.MIN_AUTO_NOTIFY_INTERVAL);
                    httpURLConnection.setRequestMethod(iVar.f393b);
                    httpURLConnection.setDoInput(true);
                    httpURLConnection.setDoOutput(true);
                    httpURLConnection.setUseCaches(false);
                    if (!TextUtils.isEmpty(null)) {
                        JSONObject jSONObject = new JSONObject((String) null);
                        Iterator<String> itKeys = jSONObject.keys();
                        while (itKeys.hasNext()) {
                            String next = itKeys.next();
                            httpURLConnection.setRequestProperty(next, jSONObject.getString(next));
                        }
                    }
                    httpURLConnection.setReadTimeout(30000);
                    OutputStream outputStream = httpURLConnection.getOutputStream();
                    if (!TextUtils.isEmpty(null)) {
                        throw null;
                    }
                    responseCode = httpURLConnection.getResponseCode();
                    InputStream inputStream = httpURLConnection.getInputStream();
                    strA = k.a(inputStream);
                    Log.e("HttpUtil", "请求返回--value：" + strA);
                    inputStream.close();
                    outputStream.close();
                    break;
                } catch (MalformedURLException e10) {
                    p169n2.a.e("HttpUtil", "请求失败--MalformedURLException--" + e10.getMessage());
                    e10.printStackTrace();
                    responseCode = -1009;
                } catch (IOException e11) {
                    p169n2.a.e("HttpUtil", "请求失败--IOException--" + e11.getMessage());
                    e11.printStackTrace();
                } catch (JSONException e12) {
                    p169n2.a.e("HttpUtil", "JSON解析失败--" + e12.getMessage());
                    e12.printStackTrace();
                    responseCode = -1007;
                }
                Log.e("HttpUtil", "responseCode--" + responseCode);
                StringBuffer stringBuffer = new StringBuffer();
                stringBuffer.append(p078fc.b.f(p078fc.b.q(responseCode, 4)));
                if (responseCode == 200) {
                    byte[] bytes = strA.getBytes();
                    stringBuffer.append(p078fc.b.f(p078fc.b.q(bytes.length, 2)));
                    strF = p078fc.b.f(bytes);
                } else {
                    strF = "00";
                }
                stringBuffer.append(strF);
                p169n2.a.e("HttpUtil", "请求结果--responseCode-" + responseCode + "--data--" + strA);
                Message messageObtain = Message.obtain();
                messageObtain.what = 1001;
                messageObtain.obj = stringBuffer.toString();
                messageObtain.arg1 = iVar.f397g;
                messageObtain.arg2 = iVar.f392a;
                ((Handler) this.c).sendMessage(messageObtain);
                return;
            case 1:
                a();
                return;
            case 2:
                Q1.c cVar = (Q1.c) this.c;
                if (cVar.f4154d) {
                    StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder().detectNetwork().penaltyDeath().build());
                }
                try {
                    ((Runnable) this.f404b).run();
                    return;
                } catch (Throwable th) {
                    cVar.c.getClass();
                    if (Log.isLoggable("GlideExecutor", 6)) {
                        Log.e("GlideExecutor", "Request threw uncaught throwable", th);
                        return;
                    }
                    return;
                }
            case 3:
                D0 d10 = (D0) this.c;
                C0980g c0980g = (C0980g) d10.f12887f;
                if (c0980g.f13469g == d10.f12884b) {
                    List list = d10.f12885d;
                    C1003s c1003s = (C1003s) this.f404b;
                    Runnable runnable = (Runnable) d10.f12886e;
                    c0980g.f13467e = list;
                    c0980g.f13468f = Collections.unmodifiableList(list);
                    c1003s.a(c0980g.f13464a);
                    c0980g.a(runnable);
                    return;
                }
                return;
            case 4:
                ((com.facebook.datasource.f) this.f404b).onProgressUpdate((com.facebook.datasource.b) this.c);
                return;
            case 5:
                ((Runnable) this.f404b).run();
                synchronized (((ai) this.c).j) {
                    try {
                        ai.b((ai) this.c);
                    } catch (Throwable th2) {
                        throw th2;
                    }
                    break;
                }
                return;
            case 6:
                try {
                    al.a(aq.f26487d.getClass(), "Register broadcast receiver of Bugly.", new Object[0]);
                    synchronized (((aq) this.f404b)) {
                        try {
                            ((aq) this.c).f26489b.registerReceiver(aq.f26487d, ((aq) this.c).f26488a, "com.tencent.bugly.BuglyBroadcastReceiver.permission", null);
                        } catch (Throwable th3) {
                            throw th3;
                        }
                        break;
                    }
                    return;
                } catch (Throwable th4) {
                    th4.printStackTrace();
                    return;
                }
            case 7:
                ay ayVar = ((a0) this.c).f26364b;
                String str = (String) this.f404b;
                if (ayVar.a(true)) {
                    try {
                        al.c("read trace first dump for create time!", new Object[0]);
                        TraceFileHelper.a firstDumpInfo = TraceFileHelper.readFirstDumpInfo(str, false);
                        long jCurrentTimeMillis = firstDumpInfo != null ? firstDumpInfo.c : -1L;
                        if (jCurrentTimeMillis == -1) {
                            al.d("trace dump fail could not get time!", new Object[0]);
                            jCurrentTimeMillis = System.currentTimeMillis();
                        }
                        if (ayVar.a(jCurrentTimeMillis)) {
                            return;
                        }
                        ayVar.a(jCurrentTimeMillis, str);
                        return;
                    } catch (Throwable th5) {
                        if (!al.a(th5)) {
                            th5.printStackTrace();
                        }
                        al.e("handle anr error %s", th5.getClass().toString());
                        return;
                    }
                }
                return;
            case 8:
                C1424s.c((Context) this.f404b, (BuglyStrategy) this.c);
                return;
            case 9:
                LinearLayout linearLayout = (LinearLayout) this.f404b;
                S s10 = (S) this.c;
                int iC = s10.C();
                if (iC == -1 || linearLayout.getHeight() <= iC) {
                    return;
                }
                LinearLayout linearLayout2 = ((p049da.b) s10.n()).f30124h;
                ViewGroup.LayoutParams layoutParams = ((p049da.b) s10.n()).f30124h.getLayoutParams();
                layoutParams.height = iC;
                linearLayout2.setLayoutParams(layoutParams);
                ((p049da.b) s10.n()).f30124h.requestLayout();
                return;
            case 10:
                ((p055e0.c) this.f404b).f30147a = this.c;
                return;
            case 11:
                ((Application) this.f404b).unregisterActivityLifecycleCallbacks((p055e0.c) this.c);
                return;
            case 12:
                Object obj = this.c;
                Object obj2 = this.f404b;
                try {
                    Method method = p055e0.d.f30154d;
                    if (method != null) {
                        method.invoke(obj2, obj, Boolean.FALSE, "AppCompat recreation");
                    } else {
                        p055e0.d.f30155e.invoke(obj2, obj, Boolean.FALSE);
                    }
                    return;
                } catch (RuntimeException e13) {
                    if (e13.getClass() == RuntimeException.class && e13.getMessage() != null && e13.getMessage().startsWith("Unable to stop")) {
                        throw e13;
                    }
                    return;
                } catch (Throwable th6) {
                    Log.e("ActivityRecreator", "Exception while invoking performStopActivity", th6);
                    return;
                }
            case 13:
                break;
            case 14:
                ((A) ((p082g1.c) this.c).f30465b).onError((Throwable) this.f404b);
                return;
            case 15:
                ((A) ((p082g1.c) this.c).f30465b).onSuccess(this.f404b);
                return;
            case 16:
                com.ugreen.unisdk.h6magic.custom.ota.e eVar = (com.ugreen.unisdk.h6magic.custom.ota.e) this.f404b;
                p132k1.f fVar = (p132k1.f) eVar.f29885b;
                try {
                    if (fVar.g(((Callable) this.c).call())) {
                        return;
                    } else {
                        throw new IllegalStateException("Cannot set the result of a completed task.");
                    }
                } catch (CancellationException unused) {
                    if (!fVar.f()) {
                        throw new IllegalStateException("Cannot cancel a completed task.");
                    }
                    return;
                } catch (Exception e14) {
                    eVar.o(e14);
                    return;
                }
            case 17:
                ((C2122k) this.c).C((Y) this.f404b);
                return;
            case 18:
                ((C2122k) this.f404b).C((kotlinx.coroutines.android.d) this.c);
                return;
            case 19:
                kotlinx.coroutines.internal.h hVar = (kotlinx.coroutines.internal.h) this.c;
                AbstractC2133w abstractC2133w = hVar.c;
                while (true) {
                    try {
                        ((Runnable) this.f404b).run();
                    } catch (Throwable th7) {
                        D.u(th7, EmptyCoroutineContext.INSTANCE);
                    }
                    Runnable runnableG0 = hVar.g0();
                    if (runnableG0 == null) {
                        return;
                    }
                    this.f404b = runnableG0;
                    i3++;
                    if (i3 >= 16 && abstractC2133w.e0(hVar)) {
                        abstractC2133w.c0(hVar, this);
                        return;
                    }
                    break;
                }
                break;
            case 20:
                ((kotlinx.coroutines.selects.f) this.f404b).e((kotlinx.coroutines.selects.a) this.c, kotlin.m.f33901a);
                return;
            case 21:
                com.ugreen.unisdk.h6magic.utlis.f fVar2 = (com.ugreen.unisdk.h6magic.utlis.f) this.f404b;
                Typeface typeface = (Typeface) this.c;
                p081g0.b bVar = (p081g0.b) fVar2.f29946b;
                if (bVar != null) {
                    bVar.h(typeface);
                    return;
                }
                return;
            case 22:
                ((p143l0.e) this.f404b).accept(this.c);
                return;
            case 23:
                p199pa.d dVar = (p199pa.d) this.c;
                BluetoothManager bluetoothManager = dVar.f37156b;
                BluetoothDevice bluetoothDevice = (BluetoothDevice) this.f404b;
                if (bluetoothManager.isConnectedDevice(bluetoothDevice)) {
                    dVar.c(bluetoothDevice);
                    return;
                } else {
                    dVar.f(0, bluetoothDevice);
                    return;
                }
            case 24:
                JL_Log.d("BtEventCbManager", "is run...");
                if (((com.ugreen.unisdk.h6magic.custom.ota.a) this.f404b) == null) {
                    return;
                }
                JL_Log.d("BtEventCbManager", "is run mListeners is isEmpty: " + ((ArrayList) ((D0.d) this.c).f793b).isEmpty());
                if (!((ArrayList) ((D0.d) this.c).f793b).isEmpty()) {
                    for (p199pa.a aVar : new ArrayList((ArrayList) ((D0.d) this.c).f793b)) {
                        if (aVar != null) {
                            JL_Log.i("BtEventCbManager", "send state...");
                            ((com.ugreen.unisdk.h6magic.custom.ota.a) this.f404b).U(aVar);
                        }
                    }
                }
                ((D0.d) this.c).f792a = false;
                D0.d dVar2 = (D0.d) this.c;
                if (((HashMap) dVar2.f794d).isEmpty()) {
                    return;
                }
                int size = ((HashMap) dVar2.f794d).size();
                while (i3 < size) {
                    if (((HashMap) dVar2.f794d).containsKey("removeBluetoothEventListener")) {
                        dVar2.c((p199pa.a) ((HashMap) dVar2.f794d).get("removeBluetoothEventListener"));
                    } else if (((HashMap) dVar2.f794d).containsKey("destroy")) {
                        if (dVar2.f792a) {
                            ((HashMap) dVar2.f794d).put("destroy", null);
                        } else {
                            JL_Log.i("BtEventCbManager", "destroy...");
                            ((ArrayList) dVar2.f793b).clear();
                            ((Handler) dVar2.c).removeCallbacksAndMessages(null);
                            ((HashMap) dVar2.f794d).remove("destroy");
                        }
                    }
                    i3++;
                }
                return;
            default:
                we.i iVarK0 = ((z) this.f404b).k0();
                if (iVarK0 == null) {
                    throw new IllegalStateException("No pending post available");
                }
                ((we.d) this.c).c(iVarK0);
                return;
        }
        while (true) {
            try {
                p098h6.g gVar = (p098h6.g) ((PriorityBlockingQueue) ((p098h6.c) this.c).f30798a.f26121b).take();
                p019b6.c cVar2 = gVar.f30810b;
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                char[] cArr = e6.b.f30248a;
                if (p019b6.g.d(3)) {
                    p019b6.g.a("STARTED  %s(%d)", cVar2.getClass().getSimpleName(), Integer.valueOf(System.identityHashCode(cVar2)));
                }
                p019b6.g.c("RUNNING  %s", cVar2);
                s sVar = new s(1);
                gVar.a(sVar, (x) this.f404b);
                sVar.a();
                e6.b.h(cVar2, jCurrentTimeMillis2, System.currentTimeMillis());
            } catch (InterruptedException e15) {
                p019b6.g.b(e15, "Error while processing client operation queue", new Object[0]);
            }
        }
    }

    public /* synthetic */ m(Object obj, int i3, Object obj2, boolean z10) {
        this.f403a = i3;
        this.f404b = obj;
        this.c = obj2;
    }

    public m(we.d dVar) {
        this.f403a = 25;
        this.c = dVar;
        this.f404b = new z(25, false);
    }

    public m(D0.d dVar, com.ugreen.unisdk.h6magic.custom.ota.a aVar) {
        this.f403a = 24;
        this.c = dVar;
        JL_Log.i("BtEventCbManager", "on Start...");
        dVar.f792a = true;
        this.f404b = aVar;
    }
}
