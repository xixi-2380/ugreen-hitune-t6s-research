package Ee;

import android.util.Log;
import com.aliyun.alink.linksdk.tmp.utils.TmpConstant;
import com.google.gson.Gson;
import com.startburst.sdk.api.IVoiceCloneCallback;
import com.startburst.sdk.req.VcSpeeker;
import okhttp3.Response;
import okhttp3.WebSocket;
import okhttp3.WebSocketListener;
import okio.ByteString;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class k extends WebSocketListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ m f1488a;

    public k(m mVar) {
        this.f1488a = mVar;
    }

    @Override // okhttp3.WebSocketListener
    public final void onClosed(WebSocket webSocket, int i3, String str) {
        com.ugreen.unisdk.h6magic.custom.ota.a.c("Connection closed: ", str, "VoiceCloneWs");
        m mVar = this.f1488a;
        mVar.f1503g = false;
        mVar.f1502f = null;
    }

    @Override // okhttp3.WebSocketListener
    public final void onClosing(WebSocket webSocket, int i3, String str) {
        p169n2.a.b("VoiceCloneWs", "onClosing..");
        this.f1488a.f1503g = false;
    }

    @Override // okhttp3.WebSocketListener
    public final void onFailure(WebSocket webSocket, Throwable th, Response response) {
        p169n2.a.b("VoiceCloneWs", "Error connecting to the server: " + th.toString());
        m mVar = this.f1488a;
        mVar.f1503g = false;
        mVar.f1502f = null;
    }

    @Override // okhttp3.WebSocketListener
    public final void onMessage(WebSocket webSocket, String str) {
        com.ugreen.unisdk.h6magic.custom.ota.a.c("Received message: ", str, "VoiceCloneWs");
        try {
            JSONObject jSONObject = new JSONObject(str);
            int i3 = jSONObject.getInt(TmpConstant.PAYLOAD_CODE);
            m mVar = this.f1488a;
            if (i3 == 200) {
                if (mVar.k) {
                    mVar.k = false;
                    Ba.b bVar = mVar.c;
                    if (bVar != null) {
                        bVar.sendEmptyMessageDelayed(101, 1000L);
                        return;
                    }
                    return;
                }
                if (jSONObject.has("statusCode")) {
                    int i10 = jSONObject.getInt("statusCode");
                    if (i10 == 2 || i10 == 4) {
                        if (mVar.f1510p != null) {
                            VcSpeeker vcSpeeker = new VcSpeeker();
                            vcSpeeker.setName("我的复刻音");
                            vcSpeeker.setId(jSONObject.getString("speakerId"));
                            vcSpeeker.setType("clone");
                            A3.a aVarU0 = A3.a.u0();
                            aVarU0.getClass();
                            aVarU0.w0("key_local_speeker", new Gson().toJson(vcSpeeker));
                            mVar.f1510p.onSuccess(vcSpeeker);
                        }
                    } else if (i10 == 1) {
                        mVar.c.sendEmptyMessageDelayed(101, 2000L);
                    } else if (i10 == 3) {
                        IVoiceCloneCallback iVoiceCloneCallback = mVar.f1510p;
                        if (iVoiceCloneCallback != null) {
                            iVoiceCloneCallback.onError(0, "声音复刻失败");
                        }
                    } else if (i10 == 5) {
                        IVoiceCloneCallback iVoiceCloneCallback2 = mVar.f1510p;
                        if (iVoiceCloneCallback2 != null) {
                            iVoiceCloneCallback2.onError(0, "复刻次数已满");
                        }
                    }
                }
                mVar.k = false;
            }
            IVoiceCloneCallback iVoiceCloneCallback3 = mVar.f1510p;
            if (iVoiceCloneCallback3 != null) {
                iVoiceCloneCallback3.onError(i3, jSONObject.getString("msg"));
            }
            mVar.f1506l = "";
            mVar.k = false;
        } catch (JSONException e10) {
            e10.printStackTrace();
            p169n2.a.b("VoiceCloneWs", "Received JSONException " + e10.getMessage());
        }
    }

    @Override // okhttp3.WebSocketListener
    public final void onOpen(WebSocket webSocket, Response response) {
        p169n2.a.b("VoiceCloneWs", "Connected to the server ");
        m mVar = this.f1488a;
        mVar.f1503g = true;
        if (mVar.j) {
            mVar.f1507m = false;
            mVar.a();
            mVar.j = false;
        }
    }

    @Override // okhttp3.WebSocketListener
    public final void onMessage(WebSocket webSocket, ByteString byteString) {
        Log.d("VoiceCloneWs", "Received message: ByteString--");
        byte[] byteArray = byteString.toByteArray();
        Me.b bVar = this.f1488a.f1504h;
        synchronized (bVar) {
            try {
                if (bVar.f3488a == null) {
                    bVar.a();
                }
                bVar.f3491e.offer(byteArray);
                if (bVar.f3495i && !bVar.c) {
                    bVar.c = true;
                    bVar.b();
                    bVar.f3490d.sendEmptyMessage(101);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
