package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class f09 {

    /* JADX INFO: renamed from: a */
    public ls8 f8673a;

    /* JADX INFO: renamed from: b */
    public e09 f8674b = e09.f6994i;

    /* JADX INFO: renamed from: a */
    public final void m3230a() {
        fs8 fs8Var;
        if (this.f8674b == e09.f6994i) {
            vy3.m11159c("ToolbarRequester is not initialized.");
        }
        ls8 ls8Var = this.f8673a;
        if (ls8Var == null || !ls8Var.f23514v) {
            return;
        }
        xf8 xf8Var = ls8Var.f20341C;
        if ((xf8Var == null || !xf8Var.mo892g()) && (fs8Var = (fs8) z14.m12822v(ls8Var, gs8.f11758b)) != null) {
            ls8Var.f20341C = e65.m2776G(ls8Var.m7465b1(), null, cp1.f4897l, new C0177ep(ls8Var, fs8Var, null, (byte) 24), 1);
        }
    }
}
