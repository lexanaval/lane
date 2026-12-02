package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class dl3 implements fb8 {

    /* JADX INFO: renamed from: i */
    public final e23 f6323i;

    /* JADX INFO: renamed from: j */
    public boolean f6324j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ hl3 f6325k;

    public dl3(hl3 hl3Var) {
        this.f6325k = hl3Var;
        this.f6323i = new e23(((te7) hl3Var.f12968c.f25078l).f33865i.mo2419c());
    }

    @Override // p000.fb8
    /* JADX INFO: renamed from: R */
    public final void mo2418R(long j, s01 s01Var) {
        if (this.f6324j) {
            fr2.m3619r("closed");
            return;
        }
        if (j == 0) {
            return;
        }
        te7 te7Var = (te7) this.f6325k.f12968c.f25078l;
        if (te7Var.f33867k) {
            fr2.m3619r("closed");
            return;
        }
        te7Var.f33866j.m9468b0(j);
        te7Var.m10267f();
        te7Var.mo4819D("\r\n");
        te7Var.mo2418R(j, s01Var);
        te7Var.mo4819D("\r\n");
    }

    @Override // p000.fb8
    /* JADX INFO: renamed from: c */
    public final mz8 mo2419c() {
        return this.f6323i;
    }

    @Override // p000.fb8, java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        if (this.f6324j) {
            return;
        }
        this.f6324j = true;
        ((te7) this.f6325k.f12968c.f25078l).mo4819D("0\r\n\r\n");
        e23 e23Var = this.f6323i;
        mz8 mz8Var = e23Var.f7051e;
        e23Var.f7051e = mz8.f23054d;
        mz8Var.mo2736a();
        mz8Var.mo2737b();
        this.f6325k.f12969d = (byte) 3;
    }

    @Override // p000.fb8, java.io.Flushable
    public final synchronized void flush() {
        if (this.f6324j) {
            return;
        }
        ((te7) this.f6325k.f12968c.f25078l).flush();
    }
}
