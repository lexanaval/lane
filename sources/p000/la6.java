package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class la6 implements m83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f19461i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ boolean f19462j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ boolean f19463k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ Object f19464l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ Object f19465m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ Object f19466n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ Object f19467o;

    public /* synthetic */ la6(uw6 uw6Var, boolean z, boolean z2, w73 w73Var, w73 w73Var2, jf5 jf5Var) {
        this.f19461i = (byte) 1;
        this.f19464l = uw6Var;
        this.f19462j = z;
        this.f19463k = z2;
        this.f19465m = w73Var;
        this.f19466n = w73Var2;
        this.f19467o = jf5Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f19461i;
        dc9 dc9Var = dc9.f5870a;
        Object obj3 = this.f19467o;
        Object obj4 = this.f19466n;
        Object obj5 = this.f19465m;
        Object obj6 = this.f19464l;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                na6.m7461e((String) obj6, (String) obj5, this.f19462j, this.f19463k, (String) obj4, (y73) obj3, (k93) obj, i15.m4828F(24577));
                break;
            case 1:
                uw6 uw6Var = (uw6) obj6;
                w73 w73Var = (w73) obj5;
                w73 w73Var2 = (w73) obj4;
                jf5 jf5Var = (jf5) obj3;
                k93 k93Var = (k93) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!k93Var.m6053T(iIntValue & 1, (iIntValue & 3) != 2)) {
                    k93Var.m6056W();
                } else {
                    yy4.m12754g(uw6Var, this.f19462j, this.f19463k, w73Var, w73Var2, null, jf5Var, k93Var, 0);
                }
                break;
            case 2:
                ((Integer) obj2).getClass();
                vz4.m11191e((fj0) obj6, (jf5) obj5, this.f19462j, this.f19463k, (ff6) obj4, (bh1) obj3, (k93) obj, i15.m4828F(196609));
                break;
            case 3:
                ((Integer) obj2).getClass();
                vz6.m11214b((qz6) obj6, (xe9) obj5, this.f19462j, this.f19463k, (w73) obj4, (ob5) obj3, (k93) obj, i15.m4828F(196609));
                break;
            default:
                ((Integer) obj2).getClass();
                jh7.m5703a((String) obj6, (String) obj5, (pr3) obj4, this.f19462j, this.f19463k, (w73) obj3, (k93) obj, i15.m4828F(1));
                break;
        }
        return dc9Var;
    }

    public /* synthetic */ la6(Object obj, Object obj2, boolean z, boolean z2, Object obj3, Object obj4, int i, byte b) {
        this.f19461i = b;
        this.f19464l = obj;
        this.f19465m = obj2;
        this.f19462j = z;
        this.f19463k = z2;
        this.f19466n = obj3;
        this.f19467o = obj4;
    }

    public /* synthetic */ la6(String str, String str2, pr3 pr3Var, boolean z, boolean z2, w73 w73Var, int i) {
        this.f19461i = (byte) 4;
        this.f19464l = str;
        this.f19465m = str2;
        this.f19466n = pr3Var;
        this.f19462j = z;
        this.f19463k = z2;
        this.f19467o = w73Var;
    }
}
