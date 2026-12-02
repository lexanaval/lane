package p000;

import androidx.sqlite.driver.bundled.BundledSQLiteConnectionKt;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class d21 implements ku7 {

    /* JADX INFO: renamed from: i */
    public final long f5379i;

    /* JADX INFO: renamed from: j */
    public volatile boolean f5380j;

    public d21(long j) {
        this.f5379i = j;
    }

    @Override // p000.ku7
    /* JADX INFO: renamed from: M */
    public final boolean mo2193M() {
        if (!this.f5380j) {
            return BundledSQLiteConnectionKt.nativeInTransaction(this.f5379i);
        }
        rq4.m9407y(21, "connection is closed");
        throw null;
    }

    @Override // p000.ku7
    /* JADX INFO: renamed from: W */
    public final qu7 mo2194W(String str) {
        str.getClass();
        if (!this.f5380j) {
            return new f21(BundledSQLiteConnectionKt.nativePrepare(this.f5379i, str));
        }
        rq4.m9407y(21, "connection is closed");
        throw null;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        if (this.f5380j) {
            return;
        }
        this.f5380j = true;
        BundledSQLiteConnectionKt.nativeClose(this.f5379i);
    }
}
