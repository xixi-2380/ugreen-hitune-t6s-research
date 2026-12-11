package com.ReactNativeBlobUtil;

import android.os.AsyncTask;
import androidx.appcompat.widget.d1;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.Callback;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.WritableArray;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class e extends AsyncTask {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f14503a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Callback f14504b;

    public /* synthetic */ e(Callback callback, int i3) {
        this.f14503a = i3;
        this.f14504b = callback;
    }

    @Override // android.os.AsyncTask
    public final Object doInBackground(Object[] objArr) {
        switch (this.f14503a) {
            case 0:
                String[] strArr = (String[]) objArr;
                WritableArray writableArrayCreateArray = Arguments.createArray();
                String str = strArr[0];
                Callback callback = this.f14504b;
                if (str == null) {
                    callback.invoke("the path specified for lstat is either `null` or `undefined`.");
                } else {
                    File file = new File(strArr[0]);
                    if (file.exists()) {
                        if (file.isDirectory()) {
                            for (String str2 : file.list()) {
                                writableArrayCreateArray.pushMap(g.g(file.getPath() + "/" + str2));
                            }
                        } else {
                            writableArrayCreateArray.pushMap(g.g(file.getAbsolutePath()));
                        }
                        callback.invoke(null, writableArrayCreateArray);
                    } else {
                        callback.invoke(d1.p(strArr[0], "` because it does not exist or it is not a folder", new StringBuilder("failed to lstat path `")));
                    }
                }
                return 0;
            default:
                ReadableArray[] readableArrayArr = (ReadableArray[]) objArr;
                Callback callback2 = this.f14504b;
                try {
                    ArrayList arrayList = new ArrayList();
                    for (int i3 = 0; i3 < readableArrayArr[0].size(); i3++) {
                        String string = readableArrayArr[0].getString(i3);
                        File file2 = new File(string);
                        if (file2.exists() && !file2.delete()) {
                            arrayList.add(string);
                        }
                    }
                    if (arrayList.isEmpty()) {
                        callback2.invoke(null, Boolean.TRUE);
                    } else {
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append("Failed to delete: ");
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            sb2.append((String) it.next());
                            sb2.append(", ");
                        }
                        callback2.invoke(sb2.toString());
                    }
                } catch (Exception e10) {
                    callback2.invoke(e10.getLocalizedMessage());
                }
                return Integer.valueOf(readableArrayArr[0].size());
        }
    }
}
