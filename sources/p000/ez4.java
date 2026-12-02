package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ez4 implements y73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ boolean f8617i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ uz4 f8618j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ y73 f8619k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ long f8620l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ long f8621m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ String f8622n;

    public /* synthetic */ ez4(boolean z, uz4 uz4Var, y73 y73Var, long j, long j2, String str) {
        this.f8617i = z;
        this.f8618j = uz4Var;
        this.f8619k = y73Var;
        this.f8620l = j;
        this.f8621m = j2;
        this.f8622n = str;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        uk5 uk5Var = (uk5) obj;
        uk5Var.getClass();
        long j = this.f8620l;
        long j2 = this.f8621m;
        uz4 uz4Var = this.f8618j;
        String str = this.f8622n;
        boolean zM10837v = uz4.m10837v(j, j2, uz4Var, str);
        dc9 dc9Var = dc9.f5870a;
        if (zM10837v && !uk5Var.equals(sk5.f32500i)) {
            boolean z = this.f8617i;
            y73 y73Var = this.f8619k;
            if (z && y95.m12509F(uk5Var)) {
                uz4Var.f36321m = e65.m2776G(r00.m9066R(uz4Var), null, null, new nz4(uz4Var, (sa6) uz4Var.f36317i.f32186i.getValue(), y73Var, j, j2, str, (nn1) null), 3);
                return dc9Var;
            }
            y73Var.mo37c(uk5Var.equals(qk5.f28926i) ? jd4.m5641b(mc4.f21272E8, new Object[0]) : jd4.m5641b(mc4.f21657e4, new Object[0]));
        }
        return dc9Var;
    }
}
