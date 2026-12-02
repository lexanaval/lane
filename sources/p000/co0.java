package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class co0 implements m83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f4680i = 2;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ boolean f4681j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ w73 f4682k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ Object f4683l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ int f4684m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ Object f4685n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ Object f4686o;

    public /* synthetic */ co0(w73 w73Var, w73 w73Var2, w73 w73Var3, boolean z, ob5 ob5Var, int i) {
        this.f4682k = w73Var;
        this.f4683l = w73Var2;
        this.f4685n = w73Var3;
        this.f4681j = z;
        this.f4686o = ob5Var;
        this.f4684m = i;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f4680i;
        dc9 dc9Var = dc9.f5870a;
        int i = this.f4684m;
        Object obj3 = this.f4686o;
        Object obj4 = this.f4685n;
        Object obj5 = this.f4683l;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iM4828F = i15.m4828F(i | 1);
                ho0.m4629b(this.f4682k, (w73) obj5, (w73) obj4, this.f4681j, (ob5) obj3, (k93) obj, iM4828F);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int iM4828F2 = i15.m4828F(i | 1);
                b04.m767e((t07) obj4, (j07) obj3, this.f4681j, this.f4682k, (w73) obj5, (k93) obj, iM4828F2);
                break;
            case 2:
                ((Integer) obj2).intValue();
                int iM4828F3 = i15.m4828F(i | 1);
                zg6.m12964f((String) obj5, (pr3) obj4, this.f4681j, this.f4682k, (ob5) obj3, (k93) obj, iM4828F3);
                break;
            case 3:
                ((Integer) obj2).getClass();
                int iM4828F4 = i15.m4828F(i | 1);
                v15.m10893d((lz6) obj4, this.f4681j, this.f4682k, (w73) obj5, (y73) obj3, (k93) obj, iM4828F4);
                break;
            default:
                ((Integer) obj2).getClass();
                int iM4828F5 = i15.m4828F(i | 1);
                v15.m10898i((wo9) obj5, this.f4681j, (uk5) obj4, (m83) obj3, this.f4682k, (k93) obj, iM4828F5);
                break;
        }
        return dc9Var;
    }

    public /* synthetic */ co0(lz6 lz6Var, boolean z, w73 w73Var, w73 w73Var2, y73 y73Var, int i) {
        this.f4685n = lz6Var;
        this.f4681j = z;
        this.f4682k = w73Var;
        this.f4683l = w73Var2;
        this.f4686o = y73Var;
        this.f4684m = i;
    }

    public /* synthetic */ co0(t07 t07Var, j07 j07Var, boolean z, w73 w73Var, w73 w73Var2, int i) {
        this.f4685n = t07Var;
        this.f4686o = j07Var;
        this.f4681j = z;
        this.f4682k = w73Var;
        this.f4683l = w73Var2;
        this.f4684m = i;
    }

    public /* synthetic */ co0(wo9 wo9Var, boolean z, uk5 uk5Var, m83 m83Var, w73 w73Var, int i) {
        this.f4683l = wo9Var;
        this.f4681j = z;
        this.f4685n = uk5Var;
        this.f4686o = m83Var;
        this.f4682k = w73Var;
        this.f4684m = i;
    }

    public /* synthetic */ co0(String str, pr3 pr3Var, boolean z, w73 w73Var, ob5 ob5Var, int i) {
        this.f4683l = str;
        this.f4685n = pr3Var;
        this.f4681j = z;
        this.f4682k = w73Var;
        this.f4686o = ob5Var;
        this.f4684m = i;
    }
}
