package androidx.room;

/* JADX INFO: compiled from: r8-map-id-3dd4320b6ab62406cd164f4be7859b0acef9c38969c8a4cfd9184016696c1ba9 */
/* JADX INFO: loaded from: classes.dex */
public abstract class y {
    public final int version;

    public y(int i3) {
        this.version = i3;
    }

    public abstract void createAllTables(T0.a aVar);

    public abstract void dropAllTables(T0.a aVar);

    public abstract void onCreate(T0.a aVar);

    public abstract void onOpen(T0.a aVar);

    public abstract void onPostMigrate(T0.a aVar);

    public abstract void onPreMigrate(T0.a aVar);

    public abstract z onValidateSchema(T0.a aVar);

    public void validateMigration(T0.a db2) {
        kotlin.jvm.internal.h.g(db2, "db");
        throw new UnsupportedOperationException("validateMigration is deprecated");
    }
}
