package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ib5 implements m83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f14192i = 1;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ long f14193j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ int f14194k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ Object f14195l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ Object f14196m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ Object f14197n;

    public /* synthetic */ ib5(w73 w73Var, long j, gb5 gb5Var, bh1 bh1Var, int i) {
        this.f14195l = w73Var;
        this.f14193j = j;
        this.f14196m = gb5Var;
        this.f14197n = bh1Var;
        this.f14194k = i;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f14192i;
        dc9 dc9Var = dc9.f5870a;
        int i = this.f14194k;
        Object obj3 = this.f14197n;
        Object obj4 = this.f14196m;
        Object obj5 = this.f14195l;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iM4828F = i15.m4828F(i | 1);
                qp4.m8842a((w73) obj5, this.f14193j, (gb5) obj4, (bh1) obj3, (k93) obj, iM4828F);
                break;
            default:
                ((Integer) obj2).intValue();
                int iM4828F2 = i15.m4828F(i | 1);
                k97.m6107f((nb3) obj5, (jy7) obj4, this.f14193j, (ob5) obj3, (k93) obj, iM4828F2);
                break;
        }
        return dc9Var;
    }

    public /* synthetic */ ib5(nb3 nb3Var, jy7 jy7Var, long j, ob5 ob5Var, int i) {
        this.f14195l = nb3Var;
        this.f14196m = jy7Var;
        this.f14193j = j;
        this.f14197n = ob5Var;
        this.f14194k = i;
    }
}
