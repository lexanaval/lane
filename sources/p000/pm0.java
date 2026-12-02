package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class pm0 implements m83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f27484i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ ob5 f27485j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ int f27486k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ byte f27487l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ Object f27488m;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ pm0(Object obj, ob5 ob5Var, int i, int i2, byte b) {
        this.f27484i = b;
        this.f27488m = obj;
        this.f27485j = ob5Var;
        this.f27486k = i;
        this.f27487l = i2;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f27484i;
        dc9 dc9Var = dc9.f5870a;
        byte b2 = this.f27487l;
        int i = this.f27486k;
        ob5 ob5Var = this.f27485j;
        Object obj3 = this.f27488m;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                gn0.m4167c((w73) obj3, ob5Var, (k93) obj, i15.m4828F(i | 1), b2);
                break;
            case 1:
                ((Integer) obj2).getClass();
                tb1.m10136d((re9) obj3, ob5Var, (k93) obj, i15.m4828F(i | 1), b2);
                break;
            default:
                ((Integer) obj2).getClass();
                int iM4828F = i15.m4828F(i | 1);
                lk2.m6863a(iM4828F, b2, (k93) obj, ob5Var, (String) obj3);
                break;
        }
        return dc9Var;
    }
}
