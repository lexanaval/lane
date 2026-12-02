package p000;

import android.database.sqlite.SQLiteProgram;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public class s33 implements mo8 {

    /* JADX INFO: renamed from: i */
    public final SQLiteProgram f31514i;

    public s33(SQLiteProgram sQLiteProgram) {
        this.f31514i = sQLiteProgram;
    }

    @Override // p000.mo8
    /* JADX INFO: renamed from: C */
    public final void mo7264C(int i, byte[] bArr) {
        this.f31514i.bindBlob(i, bArr);
    }

    @Override // p000.mo8
    /* JADX INFO: renamed from: I */
    public final void mo7265I(int i) {
        this.f31514i.bindNull(i);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.f31514i.close();
    }

    @Override // p000.mo8
    /* JADX INFO: renamed from: d */
    public final void mo7266d(int i, long j) {
        this.f31514i.bindLong(i, j);
    }

    @Override // p000.mo8
    /* JADX INFO: renamed from: h */
    public final void mo7267h() {
        this.f31514i.clearBindings();
    }

    @Override // p000.mo8
    /* JADX INFO: renamed from: m */
    public final void mo7268m(int i, String str) {
        str.getClass();
        this.f31514i.bindString(i, str);
    }

    @Override // p000.mo8
    /* JADX INFO: renamed from: o */
    public final void mo7269o(int i, double d) {
        this.f31514i.bindDouble(i, d);
    }
}
