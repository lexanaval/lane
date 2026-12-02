package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b57 implements m83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f2116i = 1;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ String f2117j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ pr3 f2118k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ w73 f2119l;

    public /* synthetic */ b57(pr3 pr3Var, String str, w73 w73Var, int i) {
        this.f2118k = pr3Var;
        this.f2117j = str;
        this.f2119l = w73Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f2116i;
        dc9 dc9Var = dc9.f5870a;
        w73 w73Var = this.f2119l;
        pr3 pr3Var = this.f2118k;
        String str = this.f2117j;
        k93 k93Var = (k93) obj;
        ((Integer) obj2).getClass();
        switch (b) {
            case 0:
                bv4.m1336d(i15.m4828F(1), w73Var, k93Var, pr3Var, str);
                break;
            default:
                de9.m2377a(i15.m4828F(1), w73Var, k93Var, pr3Var, str);
                break;
        }
        return dc9Var;
    }

    public /* synthetic */ b57(String str, pr3 pr3Var, w73 w73Var, int i) {
        this.f2117j = str;
        this.f2118k = pr3Var;
        this.f2119l = w73Var;
    }
}
