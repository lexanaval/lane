package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class jj4 implements dm9 {

    /* JADX INFO: renamed from: a */
    public C0083c6 f16312a;

    /* JADX INFO: renamed from: b */
    public ky5 f16313b;

    /* JADX INFO: renamed from: c */
    public final ky5 f16314c = i15.m4847q(Boolean.FALSE);

    /* JADX INFO: renamed from: a */
    public final long m5718a() {
        ky5 ky5VarM4847q = this.f16313b;
        if (ky5VarM4847q == null) {
            C0083c6 c0083c6 = this.f16312a;
            ky5VarM4847q = i15.m4847q(c0083c6 != null ? (n42) c0083c6.mo240b() : n42.f23207c);
            this.f16313b = ky5VarM4847q;
            this.f16312a = null;
        }
        return ((n42) ky5VarM4847q.getValue()).f23208a;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m5719b() {
        return ((Boolean) this.f16314c.getValue()).booleanValue();
    }
}
