package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class gz5 implements jk1 {

    /* JADX INFO: renamed from: i */
    public final lu7 f11973i;

    /* JADX INFO: renamed from: j */
    public final String f11974j;

    /* JADX INFO: renamed from: k */
    public final m83 f11975k;

    /* JADX INFO: renamed from: l */
    public final rp8 f11976l = new rp8(new zj5(this, 8));

    public gz5(lu7 lu7Var, String str, m83 m83Var) {
        this.f11973i = lu7Var;
        this.f11974j = str;
        this.f11975k = m83Var;
    }

    @Override // p000.jk1
    /* JADX INFO: renamed from: F */
    public final Object mo4332F(boolean z, m83 m83Var, nn1 nn1Var) {
        fz5 fz5Var = (fz5) nn1Var.mo914q().mo89O(fz5.f10264j);
        nn1 nn1Var2 = null;
        ez5 ez5Var = fz5Var != null ? fz5Var.f10265i : null;
        if (ez5Var != null) {
            return m83Var.mo5o(ez5Var, nn1Var);
        }
        ez5 ez5Var2 = new ez5(this.f11975k, (ku7) this.f11976l.getValue());
        return e65.m2782O(new fz5(ez5Var2), new tw3(m83Var, ez5Var2, nn1Var2, (byte) 26), nn1Var);
    }

    @Override // java.lang.AutoCloseable
    public final void close() throws Exception {
        rp8 rp8Var = this.f11976l;
        if (rp8Var.mo3196a()) {
            ((ku7) rp8Var.getValue()).close();
        }
    }
}
