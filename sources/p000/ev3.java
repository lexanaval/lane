package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ev3 implements m83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f8440i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ w73 f8441j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ ob5 f8442k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ int f8443l;

    public /* synthetic */ ev3(w73 w73Var, ob5 ob5Var, int i, byte b) {
        this.f8440i = b;
        this.f8441j = w73Var;
        this.f8442k = ob5Var;
        this.f8443l = i;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f8440i;
        dc9 dc9Var = dc9.f5870a;
        int i = this.f8443l;
        ob5 ob5Var = this.f8442k;
        w73 w73Var = this.f8441j;
        k93 k93Var = (k93) obj;
        ((Integer) obj2).getClass();
        int i2 = i | 1;
        switch (b) {
            case 0:
                fv3.m3676a(i15.m4828F(i2), w73Var, k93Var, ob5Var);
                break;
            default:
                k97.m6103b(i15.m4828F(i2), w73Var, k93Var, ob5Var);
                break;
        }
        return dc9Var;
    }
}
