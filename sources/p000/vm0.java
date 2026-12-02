package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class vm0 implements m83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f37260i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ w73 f37261j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ ob5 f37262k;

    public /* synthetic */ vm0(ob5 ob5Var, w73 w73Var, int i) {
        this.f37260i = (byte) 3;
        this.f37262k = ob5Var;
        this.f37261j = w73Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f37260i;
        dc9 dc9Var = dc9.f5870a;
        w73 w73Var = this.f37261j;
        ob5 ob5Var = this.f37262k;
        k93 k93Var = (k93) obj;
        ((Integer) obj2).getClass();
        switch (b) {
            case 0:
                gn0.m4171g(i15.m4828F(49), w73Var, k93Var, ob5Var);
                break;
            case 1:
                gc6.m4000c(i15.m4828F(49), w73Var, k93Var, ob5Var);
                break;
            case 2:
                mw6.m7352b(i15.m4828F(1), w73Var, k93Var, ob5Var);
                break;
            default:
                v68.m10963d(i15.m4828F(1), w73Var, k93Var, ob5Var);
                break;
        }
        return dc9Var;
    }

    public /* synthetic */ vm0(w73 w73Var, ob5 ob5Var, int i, byte b) {
        this.f37260i = b;
        this.f37261j = w73Var;
        this.f37262k = ob5Var;
    }
}
