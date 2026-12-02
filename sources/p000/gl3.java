package p000;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class gl3 extends cl3 {

    /* JADX INFO: renamed from: m */
    public boolean f11443m;

    @Override // p000.cl3, p000.ze8
    /* JADX INFO: renamed from: L */
    public final long mo1811L(long j, s01 s01Var) throws IOException {
        s01Var.getClass();
        if (j < 0) {
            fr2.m3611j(ml1.m7221i(j, "byteCount < 0: "));
            return 0L;
        }
        if (this.f4608k) {
            fr2.m3619r("closed");
            return 0L;
        }
        if (this.f11443m) {
            return -1L;
        }
        long jMo1811L = super.mo1811L(j, s01Var);
        if (jMo1811L != -1) {
            return jMo1811L;
        }
        this.f11443m = true;
        m1813f(af3.f691j);
        return -1L;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.f4608k) {
            return;
        }
        if (!this.f11443m) {
            m1813f(hl3.f12965f);
        }
        this.f4608k = true;
    }
}
