package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class zt2 implements jr3 {

    /* JADX INFO: renamed from: i */
    public final hz5 f43907i;

    /* JADX INFO: renamed from: j */
    public final ku2 f43908j;

    /* JADX INFO: renamed from: k */
    public final String f43909k;

    /* JADX INFO: renamed from: l */
    public final AutoCloseable f43910l;

    /* JADX INFO: renamed from: m */
    public final Object f43911m = new Object();

    /* JADX INFO: renamed from: n */
    public boolean f43912n;

    /* JADX INFO: renamed from: o */
    public ue7 f43913o;

    public zt2(hz5 hz5Var, ku2 ku2Var, String str, AutoCloseable autoCloseable) {
        this.f43907i = hz5Var;
        this.f43908j = ku2Var;
        this.f43909k = str;
        this.f43910l = autoCloseable;
    }

    @Override // p000.jr3
    /* JADX INFO: renamed from: N */
    public final hz5 mo2381N() {
        hz5 hz5Var;
        synchronized (this.f43911m) {
            if (this.f43912n) {
                throw new IllegalStateException("closed");
            }
            hz5Var = this.f43907i;
        }
        return hz5Var;
    }

    @Override // p000.jr3
    /* JADX INFO: renamed from: T */
    public final j11 mo2382T() {
        ue7 ue7VarM10902m;
        synchronized (this.f43911m) {
            if (this.f43912n) {
                throw new IllegalStateException("closed");
            }
            ue7VarM10902m = this.f43913o;
            if (ue7VarM10902m == null) {
                ue7VarM10902m = v15.m10902m(this.f43908j.mo3977K(this.f43907i));
                this.f43913o = ue7VarM10902m;
            }
        }
        return ue7VarM10902m;
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        synchronized (this.f43911m) {
            try {
                this.f43912n = true;
                ue7 ue7Var = this.f43913o;
                if (ue7Var != null) {
                    try {
                        ue7Var.close();
                    } catch (RuntimeException e) {
                        throw e;
                    } catch (Exception unused) {
                    }
                }
                AutoCloseable autoCloseable = this.f43910l;
                if (autoCloseable != null) {
                    try {
                        wv8.m11690i(autoCloseable);
                    } catch (RuntimeException e2) {
                        throw e2;
                    } catch (Exception unused2) {
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p000.jr3
    public final ku2 getFileSystem() {
        return this.f43908j;
    }

    @Override // p000.jr3
    /* JADX INFO: renamed from: v */
    public final mr9 mo2383v() {
        return null;
    }
}
