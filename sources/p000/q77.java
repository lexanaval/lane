package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class q77 implements m83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f28477i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ y77 f28478j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ o77 f28479k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ ob5 f28480l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ jy7 f28481m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ int f28482n;

    public /* synthetic */ q77(y77 y77Var, o77 o77Var, ob5 ob5Var, jy7 jy7Var, int i, byte b) {
        this.f28477i = b;
        this.f28478j = y77Var;
        this.f28479k = o77Var;
        this.f28480l = ob5Var;
        this.f28481m = jy7Var;
        this.f28482n = i;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f28477i;
        dc9 dc9Var = dc9.f5870a;
        int i = this.f28482n;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iM4828F = i15.m4828F(i | 1);
                u77.m10656g(this.f28478j, this.f28479k, this.f28480l, this.f28481m, (k93) obj, iM4828F);
                break;
            default:
                ((Integer) obj2).intValue();
                int iM4828F2 = i15.m4828F(i | 1);
                u77.m10652c(this.f28478j, this.f28479k, this.f28480l, this.f28481m, (k93) obj, iM4828F2);
                break;
        }
        return dc9Var;
    }
}
