package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class k19 implements m83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f17142i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ int f17143j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ Object f17144k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ Object f17145l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ i83 f17146m;

    public /* synthetic */ k19(Object obj, Object obj2, i83 i83Var, int i, byte b) {
        this.f17142i = b;
        this.f17144k = obj;
        this.f17145l = obj2;
        this.f17146m = i83Var;
        this.f17143j = i;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f17142i;
        dc9 dc9Var = dc9.f5870a;
        int i = this.f17143j;
        i83 i83Var = this.f17146m;
        Object obj3 = this.f17145l;
        Object obj4 = this.f17144k;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                cp4.m2026i((d39) obj4, (c29) obj3, (y73) i83Var, (k93) obj, i15.m4828F(i | 1));
                break;
            default:
                ((Integer) obj2).getClass();
                rn8.m9360a((sn8) obj4, (w73) obj3, (w73) i83Var, (k93) obj, i15.m4828F(i | 1));
                break;
        }
        return dc9Var;
    }
}
