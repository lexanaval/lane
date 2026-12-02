package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class jt5 implements y73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f16764i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ zz2 f16765j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ zz2 f16766k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ byte f16767l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ C0643ra f16768m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ Object f16769n;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ jt5(zz2 zz2Var, zz2 zz2Var2, Object obj, int i, C0643ra c0643ra, byte b) {
        this.f16764i = b;
        this.f16765j = zz2Var;
        this.f16766k = zz2Var2;
        this.f16769n = obj;
        this.f16767l = i;
        this.f16768m = c0643ra;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        byte b = this.f16764i;
        C0643ra c0643ra = this.f16768m;
        byte b2 = this.f16767l;
        Object obj2 = this.f16769n;
        zz2 zz2Var = this.f16766k;
        zz2 zz2Var2 = this.f16765j;
        switch (b) {
            case 0:
                zz2 zz2Var3 = (zz2) obj2;
                hx0 hx0Var = (hx0) obj;
                if (zz2Var2 != ((mz2) C0823w5.m11356S(zz2Var).getFocusOwner()).m7376g()) {
                    return Boolean.TRUE;
                }
                boolean zM6128Q = ka5.m6128Q(zz2Var, zz2Var3, b2, c0643ra);
                Boolean boolValueOf = Boolean.valueOf(zM6128Q);
                if (zM6128Q || !hx0Var.mo4720a()) {
                    return boolValueOf;
                }
                return null;
            default:
                uj7 uj7Var = (uj7) obj2;
                hx0 hx0Var2 = (hx0) obj;
                if (zz2Var2 != ((mz2) C0823w5.m11356S(zz2Var).getFocusOwner()).m7376g()) {
                    return Boolean.TRUE;
                }
                boolean zM9650E = s85.m9650E(b2, c0643ra, zz2Var, uj7Var);
                Boolean boolValueOf2 = Boolean.valueOf(zM9650E);
                if (zM9650E || !hx0Var2.mo4720a()) {
                    return boolValueOf2;
                }
                return null;
        }
    }
}
