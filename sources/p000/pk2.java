package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class pk2 implements m83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f27400i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ int f27401j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ ob5 f27402k;

    public /* synthetic */ pk2(int i, ob5 ob5Var, int i2, byte b) {
        this.f27400i = b;
        this.f27401j = i;
        this.f27402k = ob5Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f27400i;
        dc9 dc9Var = dc9.f5870a;
        ob5 ob5Var = this.f27402k;
        int i = this.f27401j;
        k93 k93Var = (k93) obj;
        ((Integer) obj2).getClass();
        switch (b) {
            case 0:
                sk2.m9878d(i, i15.m4828F(49), k93Var, ob5Var);
                break;
            default:
                qx6.m9018c(i, i15.m4828F(1), k93Var, ob5Var);
                break;
        }
        return dc9Var;
    }
}
