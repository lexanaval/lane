package p000;

import android.database.sqlite.SQLiteDatabase;
import java.io.Closeable;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class m33 implements Closeable {

    /* JADX INFO: renamed from: j */
    public static final String[] f20775j = new String[0];

    /* JADX INFO: renamed from: k */
    public static final kf4 f20776k;

    /* JADX INFO: renamed from: l */
    public static final kf4 f20777l;

    /* JADX INFO: renamed from: i */
    public final SQLiteDatabase f20778i;

    static {
        xj2 xj2Var = new xj2((byte) 17);
        hj4 hj4Var = hj4.f12910j;
        f20776k = o99.m7840K(hj4Var, xj2Var);
        f20777l = o99.m7840K(hj4Var, new xj2((byte) 18));
    }

    public m33(SQLiteDatabase sQLiteDatabase) {
        this.f20778i = sQLiteDatabase;
    }

    /* JADX INFO: renamed from: M */
    public final boolean m7079M() {
        return this.f20778i.inTransaction();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f20778i.close();
    }

    /* JADX INFO: renamed from: f */
    public final void m7080f() {
        this.f20778i.beginTransaction();
    }

    /* JADX INFO: renamed from: g */
    public final void m7081g() {
        this.f20778i.endTransaction();
    }

    public final boolean isOpen() {
        return this.f20778i.isOpen();
    }
}
