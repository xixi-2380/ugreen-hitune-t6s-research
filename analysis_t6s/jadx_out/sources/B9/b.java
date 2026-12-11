package B9;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import com.ugreen.filemanager.share.ShareContentType;
import io.netty.handler.codec.http.multipart.HttpPostBodyUtil;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.jvm.internal.h;
import org.eclipse.paho.client.mqttv3.internal.ClientDefaults;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static b f359h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f360a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f361b;
    public final Object c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Serializable f362d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f363e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Object f364f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Object f365g;

    public b() {
        this.c = new HashMap();
        this.f362d = new ArrayList();
        this.f363e = new Object();
        this.f360a = 0;
        this.f361b = false;
    }

    public void a() {
        Activity activity = (Activity) this.c;
        if (ShareContentType.TEXT == ((ShareContentType) this.f362d)) {
            if (TextUtils.isEmpty((String) this.f364f)) {
                Log.e("Share", "Share text context is empty.");
                return;
            }
        } else if (((Uri) this.f365g) == null) {
            Log.e("Share", "Share file path is null.");
            return;
        }
        Intent intent = new Intent();
        intent.setAction("android.intent.action.SEND");
        intent.addFlags(ClientDefaults.MAX_MSG_SIZE);
        intent.addCategory("android.intent.category.DEFAULT");
        if (!TextUtils.isEmpty(null) && !TextUtils.isEmpty(null)) {
            h.d(null);
            h.d(null);
            intent.setComponent(new ComponentName((String) null, (String) null));
        }
        int i3 = a.f358a[((ShareContentType) this.f362d).ordinal()];
        if (i3 == 1) {
            intent.putExtra("android.intent.extra.TEXT", (String) this.f364f);
            intent.setType(HttpPostBodyUtil.DEFAULT_TEXT_CONTENT_TYPE);
        } else if (i3 == 2 || i3 == 3 || i3 == 4 || i3 == 5) {
            intent.setAction("android.intent.action.SEND");
            intent.addCategory("android.intent.category.DEFAULT");
            intent.setType(((ShareContentType) this.f362d).getType());
            intent.putExtra("android.intent.extra.STREAM", (Uri) this.f365g);
            intent.addFlags(ClientDefaults.MAX_MSG_SIZE);
            intent.addFlags(1);
            Log.d("Share", "Share uri: " + ((Uri) this.f365g));
        } else {
            Log.e("Share", ((ShareContentType) this.f362d) + " is not support share type.");
            intent = null;
        }
        if (intent == null) {
            Log.e("Share", "shareBySystem cancel.");
            return;
        }
        if (((String) this.f363e) == null) {
            this.f363e = "";
        }
        if (this.f361b) {
            intent = Intent.createChooser(intent, (String) this.f363e);
        }
        if ((intent != null ? intent.resolveActivity(activity.getPackageManager()) : null) != null) {
            try {
                int i10 = this.f360a;
                if (i10 != -1) {
                    activity.startActivityForResult(intent, i10);
                } else {
                    activity.startActivity(intent);
                }
            } catch (Exception e10) {
                Log.e("Share", Log.getStackTraceString(e10));
            }
        }
    }

    public b(Activity activity) {
        h.g(activity, "activity");
        this.c = activity;
        this.f362d = ShareContentType.FILE;
        this.f360a = -1;
        this.f361b = true;
    }
}
