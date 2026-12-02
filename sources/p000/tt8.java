package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class tt8 implements m83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f34660i = 2;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ Object f34661j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ Object f34662k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ boolean f34663l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ boolean f34664m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ boolean f34665n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ Object f34666o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ Object f34667p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ Object f34668q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ i83 f34669r;

    public /* synthetic */ tt8(jh3 jh3Var, String str, boolean z, boolean z2, w73 w73Var, ob5 ob5Var, boolean z3, tj3 tj3Var, w73 w73Var2, int i) {
        this.f34661j = jh3Var;
        this.f34662k = str;
        this.f34663l = z;
        this.f34664m = z2;
        this.f34666o = w73Var;
        this.f34667p = ob5Var;
        this.f34665n = z3;
        this.f34668q = tj3Var;
        this.f34669r = w73Var2;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f34660i;
        dc9 dc9Var = dc9.f5870a;
        i83 i83Var = this.f34669r;
        Object obj3 = this.f34668q;
        Object obj4 = this.f34667p;
        Object obj5 = this.f34666o;
        Object obj6 = this.f34662k;
        Object obj7 = this.f34661j;
        switch (b) {
            case 0:
                y79 y79Var = (y79) obj7;
                ws8 ws8Var = (ws8) obj6;
                b89 b89Var = (b89) obj5;
                lx8 lx8Var = (lx8) obj4;
                lx8 lx8Var2 = (lx8) obj3;
                bh1 bh1Var = (bh1) i83Var;
                k93 k93Var = (k93) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!k93Var.m6053T(iIntValue & 1, (iIntValue & 3) != 2)) {
                    k93Var.m6056W();
                } else {
                    vz4.m11188b(y79Var, ws8Var, this.f34663l, this.f34664m, this.f34665n, b89Var, lx8Var, lx8Var2, bh1Var, k93Var, 0);
                }
                break;
            case 1:
                ((Integer) obj2).getClass();
                vz4.m11188b((y79) obj7, (ws8) obj6, this.f34663l, this.f34664m, this.f34665n, (b89) obj5, (lx8) obj4, (lx8) obj3, (bh1) i83Var, (k93) obj, i15.m4828F(1));
                break;
            default:
                ((Integer) obj2).getClass();
                yh3.m12636a((jh3) obj7, (String) obj6, this.f34663l, this.f34664m, (w73) obj5, (ob5) obj4, this.f34665n, (tj3) obj3, (w73) i83Var, (k93) obj, i15.m4828F(16777217));
                break;
        }
        return dc9Var;
    }

    public /* synthetic */ tt8(y79 y79Var, ws8 ws8Var, boolean z, boolean z2, boolean z3, b89 b89Var, lx8 lx8Var, lx8 lx8Var2, bh1 bh1Var) {
        this.f34661j = y79Var;
        this.f34662k = ws8Var;
        this.f34663l = z;
        this.f34664m = z2;
        this.f34665n = z3;
        this.f34666o = b89Var;
        this.f34667p = lx8Var;
        this.f34668q = lx8Var2;
        this.f34669r = bh1Var;
    }

    public /* synthetic */ tt8(y79 y79Var, ws8 ws8Var, boolean z, boolean z2, boolean z3, b89 b89Var, lx8 lx8Var, lx8 lx8Var2, bh1 bh1Var, int i) {
        this.f34661j = y79Var;
        this.f34662k = ws8Var;
        this.f34663l = z;
        this.f34664m = z2;
        this.f34665n = z3;
        this.f34666o = b89Var;
        this.f34667p = lx8Var;
        this.f34668q = lx8Var2;
        this.f34669r = bh1Var;
    }
}
