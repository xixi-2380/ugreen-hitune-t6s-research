package kotlin.reflect.jvm.internal.impl.incremental.components;

import D0.c;
import java.io.Serializable;
import tc.d;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes5.dex */
public final class Position implements Serializable {
    public static final d Companion = new d();
    private static final Position NO_POSITION = new Position(-1, -1);
    private final int column;
    private final int line;

    public Position(int i3, int i10) {
        this.line = i3;
        this.column = i10;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Position)) {
            return false;
        }
        Position position = (Position) obj;
        return this.line == position.line && this.column == position.column;
    }

    public int hashCode() {
        return Integer.hashCode(this.column) + (Integer.hashCode(this.line) * 31);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("Position(line=");
        sb2.append(this.line);
        sb2.append(", column=");
        return c.m(sb2, this.column, ')');
    }
}
