package com.reactnativecommunity.webview;

import android.app.Activity;
import android.app.DownloadManager;
import android.content.Intent;
import android.net.Uri;
import android.os.Environment;
import android.util.Log;
import android.webkit.MimeTypeMap;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.widget.Toast;
import androidx.core.content.FileProvider;
import com.facebook.react.bridge.ActivityEventListener;
import com.facebook.react.bridge.ReactApplicationContext;
import com.luck.picture.lib.config.PictureMimeType;
import java.io.File;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes4.dex */
public final class q implements ActivityEventListener {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final p f25198g = new p();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ReactApplicationContext f25199a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public DownloadManager.Request f25200b;
    public ValueCallback c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ValueCallback f25201d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public File f25202e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public File f25203f;

    public q(ReactApplicationContext reactApplicationContext) {
        this.f25199a = reactApplicationContext;
        reactApplicationContext.addActivityEventListener(this);
    }

    public static Boolean a(String str, String[] strArr) {
        for (String str2 : strArr) {
            if (str2.contains(str)) {
                return Boolean.TRUE;
            }
        }
        return Boolean.FALSE;
    }

    public static String[] c(String[] strArr) {
        String str;
        if (strArr.length != 0) {
            if (strArr.length != 1 || (str = strArr[0]) == null || str.length() != 0) {
                String[] strArr2 = new String[strArr.length];
                for (int i3 = 0; i3 < strArr.length; i3++) {
                    String str2 = strArr[i3];
                    if (str2.matches("\\.\\w+")) {
                        String strReplace = str2.replace(".", "");
                        String mimeTypeFromExtension = strReplace != null ? MimeTypeMap.getSingleton().getMimeTypeFromExtension(strReplace) : null;
                        if (mimeTypeFromExtension != null) {
                            strArr2[i3] = mimeTypeFromExtension;
                        } else {
                            strArr2[i3] = str2;
                        }
                    } else {
                        strArr2[i3] = str2;
                    }
                }
                return strArr2;
            }
        }
        return new String[]{RNCWebViewModuleImpl$MimeType.DEFAULT.value};
    }

    public final void b(String str) {
        ReactApplicationContext reactApplicationContext = this.f25199a;
        try {
            ((DownloadManager) reactApplicationContext.getSystemService("download")).enqueue(this.f25200b);
            Toast.makeText(reactApplicationContext, str, 1).show();
        } catch (IllegalArgumentException | SecurityException e10) {
            Log.w(NativeRNCWebViewModuleSpec.NAME, "Unsupported URI, aborting download", e10);
        }
    }

    public final File d(RNCWebViewModuleImpl$MimeType rNCWebViewModuleImpl$MimeType) {
        String str;
        String str2;
        int i3 = o.f25195a[rNCWebViewModuleImpl$MimeType.ordinal()];
        if (i3 == 1) {
            String str3 = Environment.DIRECTORY_PICTURES;
            str = "image-";
            str2 = PictureMimeType.JPG;
        } else if (i3 != 2) {
            str = "";
            str2 = "";
        } else {
            String str4 = Environment.DIRECTORY_MOVIES;
            str = "video-";
            str2 = PictureMimeType.MP4;
        }
        StringBuilder sbW = androidx.compose.foundation.text.o.w(str);
        sbW.append(String.valueOf(System.currentTimeMillis()));
        sbW.append(str2);
        return File.createTempFile(str, str2, this.f25199a.getExternalFilesDir(null));
    }

    public final Uri e(File file) {
        ReactApplicationContext reactApplicationContext = this.f25199a;
        return FileProvider.getUriForFile(reactApplicationContext, reactApplicationContext.getPackageName() + ".fileprovider", file);
    }

    public final Intent f() {
        Intent intent;
        Throwable e10;
        try {
            File fileD = d(RNCWebViewModuleImpl$MimeType.IMAGE);
            this.f25202e = fileD;
            Uri uriE = e(fileD);
            intent = new Intent("android.media.action.IMAGE_CAPTURE");
            try {
                intent.putExtra("output", uriE);
                return intent;
            } catch (IOException e11) {
                e10 = e11;
                Log.e("CREATE FILE", "Error occurred while creating the File", e10);
                e10.printStackTrace();
                return intent;
            } catch (IllegalArgumentException e12) {
                e10 = e12;
                Log.e("CREATE FILE", "Error occurred while creating the File", e10);
                e10.printStackTrace();
                return intent;
            }
        } catch (IOException | IllegalArgumentException e13) {
            intent = null;
            e10 = e13;
        }
    }

    public final Intent g() {
        Intent intent;
        Throwable e10;
        try {
            File fileD = d(RNCWebViewModuleImpl$MimeType.VIDEO);
            this.f25203f = fileD;
            Uri uriE = e(fileD);
            intent = new Intent("android.media.action.VIDEO_CAPTURE");
            try {
                intent.putExtra("output", uriE);
                return intent;
            } catch (IOException e11) {
                e10 = e11;
                Log.e("CREATE FILE", "Error occurred while creating the File", e10);
                e10.printStackTrace();
                return intent;
            } catch (IllegalArgumentException e12) {
                e10 = e12;
                Log.e("CREATE FILE", "Error occurred while creating the File", e10);
                e10.printStackTrace();
                return intent;
            }
        } catch (IOException | IllegalArgumentException e13) {
            intent = null;
            e10 = e13;
        }
    }

    /* JADX WARN: Code duplicated, block: B:41:0x0097  */
    @Override // com.facebook.react.bridge.ActivityEventListener
    public final void onActivityResult(Activity activity, int i3, int i10, Intent intent) {
        Uri[] result;
        if (this.f25201d == null && this.c == null) {
            return;
        }
        File file = this.f25202e;
        boolean z10 = file != null && file.length() > 0;
        File file2 = this.f25203f;
        boolean z11 = file2 != null && file2.length() > 0;
        if (i3 != 1) {
            if (i3 == 3) {
                if (i10 != -1) {
                    this.c.onReceiveValue(null);
                } else if (z10) {
                    this.c.onReceiveValue(e(this.f25202e));
                } else if (z11) {
                    this.c.onReceiveValue(e(this.f25203f));
                } else {
                    this.c.onReceiveValue(intent.getData());
                }
            }
        } else if (i10 != -1) {
            ValueCallback valueCallback = this.f25201d;
            if (valueCallback != null) {
                valueCallback.onReceiveValue(null);
            }
        } else if (z10) {
            this.f25201d.onReceiveValue(new Uri[]{e(this.f25202e)});
        } else if (z11) {
            this.f25201d.onReceiveValue(new Uri[]{e(this.f25203f)});
        } else {
            ValueCallback valueCallback2 = this.f25201d;
            if (intent == null) {
                result = null;
            } else if (intent.getClipData() != null) {
                int itemCount = intent.getClipData().getItemCount();
                result = new Uri[itemCount];
                for (int i11 = 0; i11 < itemCount; i11++) {
                    result[i11] = intent.getClipData().getItemAt(i11).getUri();
                }
            } else if (intent.getData() == null || i10 != -1) {
                result = null;
            } else {
                result = WebChromeClient.FileChooserParams.parseResult(i10, intent);
            }
            valueCallback2.onReceiveValue(result);
        }
        File file3 = this.f25202e;
        if (file3 != null && !z10) {
            file3.delete();
        }
        File file4 = this.f25203f;
        if (file4 != null && !z11) {
            file4.delete();
        }
        this.f25201d = null;
        this.c = null;
        this.f25202e = null;
        this.f25203f = null;
    }

    @Override // com.facebook.react.bridge.ActivityEventListener
    public final void onNewIntent(Intent intent) {
    }
}
