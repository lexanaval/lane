package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class vz0 implements m83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f37838i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ int f37839j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ byte f37840k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ Object f37841l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ Object f37842m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ i83 f37843n;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ vz0(Object obj, Object obj2, i83 i83Var, int i, int i2, byte b) {
        this.f37838i = b;
        this.f37841l = obj;
        this.f37842m = obj2;
        this.f37843n = i83Var;
        this.f37839j = i;
        this.f37840k = i2;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f37838i;
        dc9 dc9Var = dc9.f5870a;
        int i = this.f37839j;
        i83 i83Var = this.f37843n;
        Object obj3 = this.f37842m;
        Object obj4 = this.f37841l;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                C0863x8.m11953b((ob5) obj4, (InterfaceC0648rf) obj3, (bh1) i83Var, (k93) obj, i15.m4828F(i | 1), this.f37840k);
                break;
            default:
                ((Integer) obj2).getClass();
                g16.m3902c((String) obj4, (String) obj3, (w73) i83Var, (k93) obj, i15.m4828F(i | 1), this.f37840k);
                break;
        }
        return dc9Var;
    }
}
