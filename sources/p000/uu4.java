package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class uu4 implements w73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f36139i = 1;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ long f36140j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ long f36141k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ Object f36142l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ Object f36143m;

    public /* synthetic */ uu4(xu4 xu4Var, long j, long j2, n36 n36Var) {
        this.f36142l = xu4Var;
        this.f36140j = j;
        this.f36141k = j2;
        this.f36143m = n36Var;
    }

    @Override // p000.w73
    /* JADX INFO: renamed from: b */
    public final Object mo240b() {
        Long l;
        byte b = this.f36139i;
        boolean z = false;
        long j = this.f36141k;
        Object obj = this.f36143m;
        long j2 = this.f36140j;
        Object obj2 = this.f36142l;
        switch (b) {
            case 0:
                xu4 xu4Var = (xu4) obj2;
                xu4Var.m12319I0().f37589i = false;
                xu4Var.m12319I0().f37590j = j2;
                xu4Var.m12319I0().f37591k = j;
                y73 y73VarMo280g = ((n36) obj).f23178i.mo280g();
                if (y73VarMo280g != null) {
                    y73VarMo280g.mo37c(xu4Var.m12319I0());
                }
                return dc9.f5870a;
            default:
                t17 t17Var = (t17) obj2;
                String str = (String) obj;
                if (t17Var.f33249v == j2 && (l = (Long) t17Var.f33246s.get(str)) != null && l.longValue() == j) {
                    z = true;
                }
                return Boolean.valueOf(z);
        }
    }

    public /* synthetic */ uu4(t17 t17Var, long j, String str, long j2) {
        this.f36142l = t17Var;
        this.f36140j = j;
        this.f36143m = str;
        this.f36141k = j2;
    }
}
