package androidx.compose.foundation.text;

import android.view.KeyCharacterMap;
import android.view.KeyEvent;

/* JADX INFO: renamed from: androidx.compose.foundation.text.l, reason: case insensitive filesystem */
/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public final class C0505l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Integer f9248a;

    public final Integer a(KeyEvent keyEvent) {
        int unicodeChar = keyEvent.getUnicodeChar();
        if ((Integer.MIN_VALUE & unicodeChar) != 0) {
            this.f9248a = Integer.valueOf(unicodeChar & Integer.MAX_VALUE);
            return null;
        }
        Integer num = this.f9248a;
        if (num == null) {
            return Integer.valueOf(unicodeChar);
        }
        this.f9248a = null;
        int deadChar = KeyCharacterMap.getDeadChar(num.intValue(), unicodeChar);
        Integer numValueOf = deadChar != 0 ? Integer.valueOf(deadChar) : null;
        return numValueOf == null ? Integer.valueOf(unicodeChar) : numValueOf;
    }
}
