package N3;

import android.media.AudioTimestamp;
import android.media.AudioTrack;
import java.security.SecureRandom;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f3599a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long f3600b;
    public long c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f3601d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f3602e;

    public k() {
        b();
        this.f3602e = new SecureRandom();
    }

    public JSONObject a(boolean z10) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("$mp_event_id", Long.toHexString(((SecureRandom) this.f3602e).nextLong()));
            jSONObject.put("$mp_session_id", (String) this.f3601d);
            jSONObject.put("$mp_session_seq_id", z10 ? this.f3599a : this.f3600b);
            jSONObject.put("$mp_session_start_sec", this.c);
            if (z10) {
                this.f3599a++;
                return jSONObject;
            }
            this.f3600b++;
            return jSONObject;
        } catch (JSONException e10) {
            com.th3rdwave.safeareacontext.g.x("MixpanelAPI.ConfigurationChecker", "Cannot create session metadata JSON object", e10);
            return jSONObject;
        }
    }

    public void b() {
        this.f3599a = 0L;
        this.f3600b = 0L;
        this.f3601d = Long.toHexString(new SecureRandom().nextLong());
        this.c = System.currentTimeMillis() / 1000;
    }

    public k(AudioTrack audioTrack) {
        this.f3601d = audioTrack;
        this.f3602e = new AudioTimestamp();
    }
}
