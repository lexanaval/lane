package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class df8 implements jr3 {

    /* JADX INFO: renamed from: i */
    public final ku2 f6063i;

    /* JADX INFO: renamed from: j */
    public final mr9 f6064j;

    /* JADX INFO: renamed from: k */
    public final Object f6065k = new Object();

    /* JADX INFO: renamed from: l */
    public boolean f6066l;

    /* JADX INFO: renamed from: m */
    public final j11 f6067m;

    public df8(j11 j11Var, ku2 ku2Var, mr9 mr9Var) {
        this.f6063i = ku2Var;
        this.f6064j = mr9Var;
        this.f6067m = j11Var;
    }

    @Override // p000.jr3
    /* JADX INFO: renamed from: N */
    public final hz5 mo2381N() {
        synchronized (this.f6065k) {
            if (this.f6066l) {
                throw new IllegalStateException("closed");
            }
        }
        return null;
    }

    @Override // p000.jr3
    /* JADX INFO: renamed from: T */
    public final j11 mo2382T() {
        j11 j11Var;
        synchronized (this.f6065k) {
            if (this.f6066l) {
                throw new IllegalStateException("closed");
            }
            j11Var = this.f6067m;
            if (j11Var == null) {
                throw null;
            }
        }
        return j11Var;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        synchronized (this.f6065k) {
            this.f6066l = true;
            j11 j11Var = this.f6067m;
            if (j11Var != null) {
                try {
                    j11Var.close();
                } catch (RuntimeException e) {
                    throw e;
                } catch (Exception unused) {
                }
            }
        }
    }

    @Override // p000.jr3
    public final ku2 getFileSystem() {
        return this.f6063i;
    }

    @Override // p000.jr3
    /* JADX INFO: renamed from: v */
    public final mr9 mo2383v() {
        return this.f6064j;
    }
}
