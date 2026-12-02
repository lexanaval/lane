package p000;

/* JADX INFO: renamed from: js */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0364js extends ne4 {

    /* JADX INFO: renamed from: A */
    public l36 f16718A;

    /* JADX INFO: renamed from: B */
    public long f16719B = 0;

    /* JADX INFO: renamed from: C */
    public long f16720C = 0;

    /* JADX INFO: renamed from: D */
    public final C0291hs f16721D = new C0291hs(this, (byte) 1);

    /* JADX INFO: renamed from: E */
    public final C0291hs f16722E = new C0291hs(this, (byte) 0);

    /* JADX INFO: renamed from: F */
    public long f16723F = -9223372034707292160L;

    /* JADX INFO: renamed from: w */
    public u79 f16724w;

    /* JADX INFO: renamed from: x */
    public ef5 f16725x;

    /* JADX INFO: renamed from: y */
    public C0401ks f16726y;

    /* JADX INFO: renamed from: z */
    public l36 f16727z;

    public C0364js(u79 u79Var, ef5 ef5Var, C0401ks c0401ks) {
        this.f16724w = u79Var;
        this.f16725x = ef5Var;
        this.f16726y = c0401ks;
    }

    @Override // p000.ke4
    /* JADX INFO: renamed from: e */
    public final t15 mo241e(u15 u15Var, o15 o15Var, long j) {
        long j2;
        l36 l36VarMo30s = o15Var.mo30s(j);
        if (u15Var.mo1151o0()) {
            j2 = (((long) l36VarMo30s.f19043i) << 32) | (((long) l36VarMo30s.f19044j) & 4294967295L);
        } else {
            u79 u79Var = this.f16724w;
            int i = l36VarMo30s.f19043i;
            if (u79Var == null) {
                j2 = (((long) i) << 32) | (((long) l36VarMo30s.f19044j) & 4294967295L);
                this.f16723F = j2;
            } else {
                long j3 = (((long) i) << 32) | (((long) l36VarMo30s.f19044j) & 4294967295L);
                t79 t79VarM10657a = u79Var.m10657a(new C0327is(this, j3, (byte) 0), null, null, new C0327is(this, j3, (byte) 1));
                j2 = ((x04) t79VarM10657a.getValue()).f39501a;
                this.f16723F = ((x04) t79VarM10657a.getValue()).f39501a;
            }
        }
        boolean zMo1151o0 = u15Var.mo1151o0();
        xn2 xn2Var = xn2.f40641i;
        if (zMo1151o0) {
            this.f16727z = l36VarMo30s;
            this.f16719B = j2;
            return u15Var.mo7507T((int) (j2 >> 32), (int) (j2 & 4294967295L), xn2Var, this.f16721D);
        }
        this.f16718A = l36VarMo30s;
        this.f16720C = j2;
        return u15Var.mo7507T((int) (j2 >> 32), (int) (j2 & 4294967295L), xn2Var, this.f16722E);
    }

    @Override // p000.nb5
    /* JADX INFO: renamed from: h1 */
    public final void mo3223h1() {
        this.f16723F = -9223372034707292160L;
    }
}
