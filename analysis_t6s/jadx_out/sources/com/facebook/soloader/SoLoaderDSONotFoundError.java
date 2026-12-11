package com.facebook.soloader;

import android.content.Context;
import com.facebook.react.views.textinput.ReactEditTextInputConnectionWrapper;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes3.dex */
public class SoLoaderDSONotFoundError extends SoLoaderULError {
    public SoLoaderDSONotFoundError(String str) {
        super(str);
    }

    public static SoLoaderDSONotFoundError create(String str, Context context, u[] uVarArr) {
        StringBuilder sbS = D0.c.s("couldn't find DSO to load: ", str, "\n\texisting SO sources: ");
        for (int i3 = 0; i3 < uVarArr.length; i3++) {
            sbS.append("\n\t\tSoSource ");
            sbS.append(i3);
            sbS.append(": ");
            sbS.append(uVarArr[i3].toString());
        }
        if (context != null) {
            sbS.append("\n\tNative lib dir: ");
            sbS.append(context.getApplicationInfo().nativeLibraryDir);
            sbS.append(ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE);
        }
        return new SoLoaderDSONotFoundError(str, sbS.toString());
    }

    public SoLoaderDSONotFoundError(String str, String str2) {
        super(str, str2);
    }
}
