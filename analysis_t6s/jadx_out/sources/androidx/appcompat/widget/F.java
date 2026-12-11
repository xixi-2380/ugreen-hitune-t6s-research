package androidx.appcompat.widget;

import android.app.Activity;
import android.content.ClipData;
import android.os.Build;
import android.text.Selection;
import android.text.Spannable;
import android.view.DragEvent;
import android.view.View;
import android.widget.TextView;
import androidx.core.view.AbstractC0872f0;
import androidx.core.view.C0867d;
import androidx.core.view.C0871f;
import androidx.core.view.InterfaceC0869e;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class F {
    public static boolean a(DragEvent dragEvent, TextView textView, Activity activity) {
        InterfaceC0869e c0867d;
        activity.requestDragAndDropPermissions(dragEvent);
        int offsetForPosition = textView.getOffsetForPosition(dragEvent.getX(), dragEvent.getY());
        textView.beginBatchEdit();
        try {
            Selection.setSelection((Spannable) textView.getText(), offsetForPosition);
            ClipData clipData = dragEvent.getClipData();
            if (Build.VERSION.SDK_INT >= 31) {
                c0867d = new C0867d(clipData, 3);
            } else {
                C0871f c0871f = new C0871f();
                c0871f.f12741b = clipData;
                c0871f.c = 3;
                c0867d = c0871f;
            }
            AbstractC0872f0.k(textView, c0867d.build());
            return true;
        } finally {
            textView.endBatchEdit();
        }
    }

    public static boolean b(DragEvent dragEvent, View view, Activity activity) {
        InterfaceC0869e c0867d;
        activity.requestDragAndDropPermissions(dragEvent);
        ClipData clipData = dragEvent.getClipData();
        if (Build.VERSION.SDK_INT >= 31) {
            c0867d = new C0867d(clipData, 3);
        } else {
            C0871f c0871f = new C0871f();
            c0871f.f12741b = clipData;
            c0871f.c = 3;
            c0867d = c0871f;
        }
        AbstractC0872f0.k(view, c0867d.build());
        return true;
    }
}
