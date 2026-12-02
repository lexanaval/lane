package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class d52 extends gk9 {

    /* JADX INFO: renamed from: b */
    public final C0552ov f5526b;

    /* JADX INFO: renamed from: c */
    public final String f5527c;

    /* JADX INFO: renamed from: d */
    public final se7 f5528d;

    /* JADX INFO: renamed from: e */
    public xf8 f5529e;

    /* JADX INFO: renamed from: f */
    public ee1 f5530f;

    public d52(C0552ov c0552ov, C0331ix c0331ix) {
        C0663ru c0663ru;
        lo2 lo2Var = c0552ov.f26328z;
        se7 se7Var = c0552ov.f26327y;
        this.f5526b = c0552ov;
        c0331ix = c0331ix.f15326b ? null : c0331ix;
        String str = (c0331ix == null || (c0663ru = (C0663ru) xb1.m12030J0(c0331ix.f15325a)) == null) ? null : c0663ru.f31136a;
        this.f5527c = str;
        this.f5528d = ni0.m7553i0(new C0203fe(se7Var, lo2Var, new c52(this, null, (byte) 0), (byte) 2), r00.m9066R(this), new gg8(5000L), r00.m9051C((C0259gx) se7Var.f32186i.getValue(), (C0663ru) lo2Var.getValue(), str));
    }

    /* JADX INFO: renamed from: t */
    public final void m2231t(String str) {
        xf8 xf8Var = this.f5529e;
        if (xf8Var == null || !xf8Var.mo892g()) {
            this.f5530f = null;
            this.f5529e = e65.m2776G(r00.m9066R(this), null, null, new eo1(this, str, null, (byte) 8), 3);
        }
    }
}
