package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class du6 implements qu7 {

    /* JADX INFO: renamed from: i */
    public final qu7 f6711i;

    /* JADX INFO: renamed from: j */
    public final long f6712j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ ju6 f6713k;

    public du6(ju6 ju6Var, qu7 qu7Var) {
        qu7Var.getClass();
        this.f6713k = ju6Var;
        this.f6711i = qu7Var;
        this.f6712j = nv4.m7759r();
    }

    @Override // p000.qu7
    /* JADX INFO: renamed from: G */
    public final String mo2567G(int i) {
        if (this.f6713k.f16797e) {
            rq4.m9407y(21, "Statement is recycled");
            throw null;
        }
        if (this.f6712j == nv4.m7759r()) {
            return this.f6711i.mo2567G(i);
        }
        rq4.m9407y(21, "Attempted to use statement on a different thread");
        throw null;
    }

    @Override // p000.qu7
    /* JADX INFO: renamed from: U */
    public final boolean mo2568U() {
        if (this.f6713k.f16797e) {
            rq4.m9407y(21, "Statement is recycled");
            throw null;
        }
        if (this.f6712j == nv4.m7759r()) {
            return this.f6711i.mo2568U();
        }
        rq4.m9407y(21, "Attempted to use statement on a different thread");
        throw null;
    }

    @Override // java.lang.AutoCloseable
    public final void close() throws Exception {
        if (this.f6713k.f16797e) {
            rq4.m9407y(21, "Statement is recycled");
            throw null;
        }
        if (this.f6712j == nv4.m7759r()) {
            this.f6711i.close();
        } else {
            rq4.m9407y(21, "Attempted to use statement on a different thread");
            throw null;
        }
    }

    @Override // p000.qu7
    /* JADX INFO: renamed from: d */
    public final void mo2569d(int i, long j) {
        if (this.f6713k.f16797e) {
            rq4.m9407y(21, "Statement is recycled");
            throw null;
        }
        if (this.f6712j == nv4.m7759r()) {
            this.f6711i.mo2569d(i, j);
        } else {
            rq4.m9407y(21, "Attempted to use statement on a different thread");
            throw null;
        }
    }

    @Override // p000.qu7
    public final int getColumnCount() {
        if (this.f6713k.f16797e) {
            rq4.m9407y(21, "Statement is recycled");
            throw null;
        }
        if (this.f6712j == nv4.m7759r()) {
            return this.f6711i.getColumnCount();
        }
        rq4.m9407y(21, "Attempted to use statement on a different thread");
        throw null;
    }

    @Override // p000.qu7
    public final String getColumnName(int i) {
        if (this.f6713k.f16797e) {
            rq4.m9407y(21, "Statement is recycled");
            throw null;
        }
        if (this.f6712j == nv4.m7759r()) {
            return this.f6711i.getColumnName(i);
        }
        rq4.m9407y(21, "Attempted to use statement on a different thread");
        throw null;
    }

    @Override // p000.qu7
    public final long getLong(int i) {
        if (this.f6713k.f16797e) {
            rq4.m9407y(21, "Statement is recycled");
            throw null;
        }
        if (this.f6712j == nv4.m7759r()) {
            return this.f6711i.getLong(i);
        }
        rq4.m9407y(21, "Attempted to use statement on a different thread");
        throw null;
    }

    @Override // p000.qu7
    /* JADX INFO: renamed from: h */
    public final void mo2570h() {
        if (this.f6713k.f16797e) {
            rq4.m9407y(21, "Statement is recycled");
            throw null;
        }
        if (this.f6712j == nv4.m7759r()) {
            this.f6711i.mo2570h();
        } else {
            rq4.m9407y(21, "Attempted to use statement on a different thread");
            throw null;
        }
    }

    @Override // p000.qu7
    public final boolean isNull(int i) {
        if (this.f6713k.f16797e) {
            rq4.m9407y(21, "Statement is recycled");
            throw null;
        }
        if (this.f6712j == nv4.m7759r()) {
            return this.f6711i.isNull(i);
        }
        rq4.m9407y(21, "Attempted to use statement on a different thread");
        throw null;
    }

    @Override // p000.qu7
    /* JADX INFO: renamed from: q */
    public final void mo2571q() {
        if (this.f6713k.f16797e) {
            rq4.m9407y(21, "Statement is recycled");
            throw null;
        }
        if (this.f6712j == nv4.m7759r()) {
            this.f6711i.mo2571q();
        } else {
            rq4.m9407y(21, "Attempted to use statement on a different thread");
            throw null;
        }
    }

    @Override // p000.qu7
    public final void reset() {
        if (this.f6713k.f16797e) {
            rq4.m9407y(21, "Statement is recycled");
            throw null;
        }
        if (this.f6712j == nv4.m7759r()) {
            this.f6711i.reset();
        } else {
            rq4.m9407y(21, "Attempted to use statement on a different thread");
            throw null;
        }
    }

    @Override // p000.qu7
    /* JADX INFO: renamed from: x */
    public final void mo2572x(int i, String str) {
        str.getClass();
        if (this.f6713k.f16797e) {
            rq4.m9407y(21, "Statement is recycled");
            throw null;
        }
        if (this.f6712j == nv4.m7759r()) {
            this.f6711i.mo2572x(i, str);
        } else {
            rq4.m9407y(21, "Attempted to use statement on a different thread");
            throw null;
        }
    }
}
