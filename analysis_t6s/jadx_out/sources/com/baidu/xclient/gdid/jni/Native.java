package com.baidu.xclient.gdid.jni;

import android.content.Context;
import com.baidu.xclient.gdid.e.d;
import com.baidu.xclient.gdid.e.g;
import com.facebook.react.views.textinput.ReactEditTextInputConnectionWrapper;

/* JADX INFO: loaded from: classes.dex */
public class Native {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f19241a;

    public Native(Context context) {
        this.f19241a = "";
        try {
            System.loadLibrary("tiny_magic");
        } catch (Throwable th) {
            try {
                this.f19241a = g.b(th).replaceAll("\t", ";").replaceAll(ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE, ";");
            } catch (Throwable th2) {
                d.a(th2);
            }
        }
    }

    public String a() {
        return this.f19241a;
    }

    public native Object jnictl(int i3, Object obj, Object obj2, Object obj3);
}
