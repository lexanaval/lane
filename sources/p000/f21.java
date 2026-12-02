package p000;

import androidx.sqlite.driver.bundled.BundledSQLiteStatementKt;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class f21 implements qu7 {

    /* JADX INFO: renamed from: i */
    public final long f8737i;

    /* JADX INFO: renamed from: j */
    public volatile boolean f8738j;

    public f21(long j) {
        this.f8737i = j;
    }

    @Override // p000.qu7
    /* JADX INFO: renamed from: G */
    public final String mo2567G(int i) {
        m3281f();
        return BundledSQLiteStatementKt.nativeGetText(this.f8737i, i);
    }

    @Override // p000.qu7
    /* JADX INFO: renamed from: U */
    public final boolean mo2568U() {
        m3281f();
        return BundledSQLiteStatementKt.nativeStep(this.f8737i);
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        if (this.f8738j) {
            return;
        }
        this.f8738j = true;
        BundledSQLiteStatementKt.nativeClose(this.f8737i);
    }

    @Override // p000.qu7
    /* JADX INFO: renamed from: d */
    public final void mo2569d(int i, long j) {
        m3281f();
        BundledSQLiteStatementKt.nativeBindLong(this.f8737i, i, j);
    }

    /* JADX INFO: renamed from: f */
    public final void m3281f() {
        if (this.f8738j) {
            rq4.m9407y(21, "statement is closed");
            throw null;
        }
    }

    @Override // p000.qu7
    public final int getColumnCount() {
        m3281f();
        return BundledSQLiteStatementKt.nativeGetColumnCount(this.f8737i);
    }

    @Override // p000.qu7
    public final String getColumnName(int i) {
        m3281f();
        return BundledSQLiteStatementKt.nativeGetColumnName(this.f8737i, i);
    }

    @Override // p000.qu7
    public final long getLong(int i) {
        m3281f();
        return BundledSQLiteStatementKt.nativeGetLong(this.f8737i, i);
    }

    @Override // p000.qu7
    /* JADX INFO: renamed from: h */
    public final void mo2570h() {
        m3281f();
        BundledSQLiteStatementKt.nativeClearBindings(this.f8737i);
    }

    @Override // p000.qu7
    public final boolean isNull(int i) {
        m3281f();
        return BundledSQLiteStatementKt.nativeGetColumnType(this.f8737i, i) == 5;
    }

    @Override // p000.qu7
    /* JADX INFO: renamed from: q */
    public final void mo2571q() {
        m3281f();
        BundledSQLiteStatementKt.nativeBindNull(this.f8737i, 6);
    }

    @Override // p000.qu7
    public final void reset() {
        m3281f();
        BundledSQLiteStatementKt.nativeReset(this.f8737i);
    }

    @Override // p000.qu7
    /* JADX INFO: renamed from: x */
    public final void mo2572x(int i, String str) {
        str.getClass();
        m3281f();
        BundledSQLiteStatementKt.nativeBindText(this.f8737i, i, str);
    }
}
