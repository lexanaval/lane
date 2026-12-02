package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class yn5 implements m83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f42099i = 1;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ boolean f42100j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ boolean f42101k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ w73 f42102l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ int f42103m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ Object f42104n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ Object f42105o;

    public /* synthetic */ yn5(int i, w73 w73Var, ob5 ob5Var, String str, boolean z, boolean z2) {
        this.f42100j = z;
        this.f42104n = str;
        this.f42101k = z2;
        this.f42102l = w73Var;
        this.f42105o = ob5Var;
        this.f42103m = i;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f42099i;
        dc9 dc9Var = dc9.f5870a;
        int i = this.f42103m;
        Object obj3 = this.f42105o;
        Object obj4 = this.f42104n;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iM4828F = i15.m4828F(i | 1);
                zn5.m13069d((kn5) obj4, this.f42100j, this.f42101k, (y73) obj3, this.f42102l, (k93) obj, iM4828F);
                break;
            default:
                k93 k93Var = (k93) obj;
                ((Integer) obj2).getClass();
                int iM4828F2 = i15.m4828F(i | 1);
                w73 w73Var = this.f42102l;
                vz6.m11213a(iM4828F2, w73Var, k93Var, (ob5) obj3, (String) obj4, this.f42100j, this.f42101k);
                break;
        }
        return dc9Var;
    }

    public /* synthetic */ yn5(kn5 kn5Var, boolean z, boolean z2, y73 y73Var, w73 w73Var, int i) {
        this.f42104n = kn5Var;
        this.f42100j = z;
        this.f42101k = z2;
        this.f42105o = y73Var;
        this.f42102l = w73Var;
        this.f42103m = i;
    }
}
