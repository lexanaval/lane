package p000;

/* JADX INFO: renamed from: mk */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0467mk implements m83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f22341i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ ob5 f22342j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ long f22343k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ short f22344l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f22345m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ Object f22346n;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ C0467mk(Object obj, ob5 ob5Var, long j, int i, int i2, byte b) {
        this.f22341i = b;
        this.f22346n = obj;
        this.f22342j = ob5Var;
        this.f22343k = j;
        this.f22344l = i;
        this.f22345m = i2;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f22341i;
        dc9 dc9Var = dc9.f5870a;
        short s = this.f22344l;
        Object obj3 = this.f22346n;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iM4828F = i15.m4828F(s | 1);
                AbstractC0615qk.m8738a((yq5) obj3, this.f22342j, this.f22343k, (k93) obj, iM4828F, this.f22345m);
                break;
            default:
                ((Integer) obj2).getClass();
                int iM4828F2 = i15.m4828F(s | 1);
                le9.m6789d((String) obj3, this.f22342j, this.f22343k, (k93) obj, iM4828F2, this.f22345m);
                break;
        }
        return dc9Var;
    }
}
