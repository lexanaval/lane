package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class wk1 implements qu7 {

    /* JADX INFO: renamed from: i */
    public final qu7 f38859i;

    public wk1(qu7 qu7Var) {
        this.f38859i = qu7Var;
    }

    @Override // p000.qu7
    /* JADX INFO: renamed from: G */
    public final String mo2567G(int i) {
        return this.f38859i.mo2567G(i);
    }

    @Override // p000.qu7
    /* JADX INFO: renamed from: U */
    public final boolean mo2568U() {
        return this.f38859i.mo2568U();
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        qu7 qu7Var = this.f38859i;
        qu7Var.reset();
        qu7Var.mo2570h();
    }

    @Override // p000.qu7
    /* JADX INFO: renamed from: d */
    public final void mo2569d(int i, long j) {
        this.f38859i.mo2569d(i, j);
    }

    @Override // p000.qu7
    public final int getColumnCount() {
        return this.f38859i.getColumnCount();
    }

    @Override // p000.qu7
    public final String getColumnName(int i) {
        return this.f38859i.getColumnName(i);
    }

    @Override // p000.qu7
    public final long getLong(int i) {
        return this.f38859i.getLong(i);
    }

    @Override // p000.qu7
    /* JADX INFO: renamed from: h */
    public final void mo2570h() {
        this.f38859i.mo2570h();
    }

    @Override // p000.qu7
    public final boolean isNull(int i) {
        return this.f38859i.isNull(i);
    }

    @Override // p000.qu7
    /* JADX INFO: renamed from: q */
    public final void mo2571q() {
        this.f38859i.mo2571q();
    }

    @Override // p000.qu7
    public final void reset() {
        this.f38859i.reset();
    }

    @Override // p000.qu7
    /* JADX INFO: renamed from: x */
    public final void mo2572x(int i, String str) {
        str.getClass();
        this.f38859i.mo2572x(i, str);
    }

    @Override // p000.qu7
    /* JADX INFO: renamed from: z */
    public final boolean mo8095z() {
        return this.f38859i.mo8095z();
    }
}
