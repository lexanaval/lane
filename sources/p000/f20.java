package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class f20 implements m83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f8733i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ String f8734j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ w73 f8735k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ int f8736l;

    public /* synthetic */ f20(String str, w73 w73Var, int i, byte b) {
        this.f8733i = b;
        this.f8734j = str;
        this.f8735k = w73Var;
        this.f8736l = i;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f8733i;
        dc9 dc9Var = dc9.f5870a;
        int i = this.f8736l;
        w73 w73Var = this.f8735k;
        String str = this.f8734j;
        k93 k93Var = (k93) obj;
        ((Integer) obj2).intValue();
        int i2 = i | 1;
        switch (b) {
            case 0:
                n20.m7410d(str, w73Var, k93Var, i15.m4828F(i2));
                break;
            case 1:
                xi3.m12185g(str, w73Var, k93Var, i15.m4828F(i2));
                break;
            case 2:
                zy6.m13162c(str, w73Var, k93Var, i15.m4828F(i2));
                break;
            default:
                o67.m7803a(str, w73Var, k93Var, i15.m4828F(i2));
                break;
        }
        return dc9Var;
    }
}
