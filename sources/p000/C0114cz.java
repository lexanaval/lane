package p000;

/* JADX INFO: renamed from: cz */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0114cz implements m83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f5280i = 1;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ Object f5281j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ Object f5282k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ Object f5283l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ i83 f5284m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ byte f5285n;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ C0114cz(re9 re9Var, z24 z24Var, y73 y73Var, y73 y73Var2, int i) {
        this.f5281j = re9Var;
        this.f5282k = z24Var;
        this.f5284m = y73Var;
        this.f5283l = y73Var2;
        this.f5285n = i;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f5280i;
        dc9 dc9Var = dc9.f5870a;
        Object obj3 = this.f5283l;
        i83 i83Var = this.f5284m;
        Object obj4 = this.f5282k;
        Object obj5 = this.f5281j;
        switch (b) {
            case 0:
                pr3 pr3Var = (pr3) obj3;
                ((Integer) obj2).getClass();
                int iM4828F = i15.m4828F(1);
                byte b2 = this.f5285n;
                AbstractC0298hz.m4736e(iM4828F, b2, (w73) i83Var, (k93) obj, pr3Var, (String) obj5, (String) obj4);
                break;
            case 1:
                w73 w73Var = (w73) i83Var;
                k93 k93Var = (k93) obj;
                ((Integer) obj2).getClass();
                int iM4828F2 = i15.m4828F(1);
                byte b3 = this.f5285n;
                z68.m12893b(iM4828F2, b3, w73Var, k93Var, (pr3) obj3, (String) obj5, (String) obj4);
                break;
            default:
                ((Integer) obj2).getClass();
                kg3.m6290m((re9) obj5, (z24) obj4, (y73) i83Var, (y73) obj3, (k93) obj, i15.m4828F(this.f5285n | 1));
                break;
        }
        return dc9Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ C0114cz(String str, w73 w73Var, String str2, pr3 pr3Var, int i, int i2) {
        this.f5281j = str;
        this.f5284m = w73Var;
        this.f5282k = str2;
        this.f5283l = pr3Var;
        this.f5285n = i2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ C0114cz(String str, String str2, pr3 pr3Var, w73 w73Var, int i, int i2) {
        this.f5281j = str;
        this.f5282k = str2;
        this.f5283l = pr3Var;
        this.f5284m = w73Var;
        this.f5285n = i2;
    }
}
