package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class pz0 implements m83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f28141i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ byte f28142j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ ob5 f28143k;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ pz0(int i, int i2, ob5 ob5Var) {
        this.f28141i = (byte) 1;
        this.f28142j = i;
        this.f28143k = ob5Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f28141i;
        dc9 dc9Var = dc9.f5870a;
        byte b2 = this.f28142j;
        ob5 ob5Var = this.f28143k;
        k93 k93Var = (k93) obj;
        ((Integer) obj2).getClass();
        switch (b) {
            case 0:
                qz0.m9034a(ob5Var, k93Var, i15.m4828F(b2 | 1));
                break;
            case 1:
                mw6.m7353c(b2, i15.m4828F(49), k93Var, ob5Var);
                break;
            default:
                le9.m6787b(ob5Var, k93Var, i15.m4828F(b2 | 1));
                break;
        }
        return dc9Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ pz0(ob5 ob5Var, int i, byte b) {
        this.f28141i = b;
        this.f28143k = ob5Var;
        this.f28142j = i;
    }
}
