package p000;

/* JADX INFO: renamed from: ur */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0771ur extends qa4 implements m83 {

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ byte f36034j = 0;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ b89 f36035k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ y73 f36036l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ ob5 f36037m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ bh1 f36038n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ int f36039o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ Object f36040p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ Object f36041q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ Object f36042r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0771ur(b89 b89Var, y73 y73Var, ob5 ob5Var, tp2 tp2Var, ks2 ks2Var, m83 m83Var, bh1 bh1Var, int i) {
        super(2);
        this.f36035k = b89Var;
        this.f36036l = y73Var;
        this.f36037m = ob5Var;
        this.f36040p = tp2Var;
        this.f36041q = ks2Var;
        this.f36042r = m83Var;
        this.f36038n = bh1Var;
        this.f36039o = i;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f36034j;
        dc9 dc9Var = dc9.f5870a;
        int i = this.f36039o;
        Object obj3 = this.f36042r;
        Object obj4 = this.f36041q;
        Object obj5 = this.f36040p;
        switch (b) {
            case 0:
                ((Number) obj2).intValue();
                int iM4828F = i15.m4828F(i | 1);
                b89 b89Var = this.f36035k;
                ob5 ob5Var = this.f36037m;
                y73 y73Var = this.f36036l;
                iz1.m5356c(b89Var, ob5Var, y73Var, (mx0) obj3, (y73) obj5, (y73) obj4, this.f36038n, (k93) obj, iM4828F);
                break;
            default:
                ((Number) obj2).intValue();
                int iM4828F2 = i15.m4828F(i | 1);
                b89 b89Var2 = this.f36035k;
                y73 y73Var2 = this.f36036l;
                ob5 ob5Var2 = this.f36037m;
                hz0.m4747H(b89Var2, y73Var2, ob5Var2, (tp2) obj5, (ks2) obj4, (m83) obj3, this.f36038n, (k93) obj, iM4828F2);
                break;
        }
        return dc9Var;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0771ur(b89 b89Var, ob5 ob5Var, y73 y73Var, mx0 mx0Var, y73 y73Var2, y73 y73Var3, bh1 bh1Var, int i) {
        super(2);
        this.f36035k = b89Var;
        this.f36037m = ob5Var;
        this.f36036l = y73Var;
        this.f36042r = mx0Var;
        this.f36040p = y73Var2;
        this.f36041q = y73Var3;
        this.f36038n = bh1Var;
        this.f36039o = i;
    }
}
