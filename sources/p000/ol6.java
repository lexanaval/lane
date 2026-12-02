package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ol6 implements m83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f25845i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ String f25846j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ Object f25847k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ Object f25848l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ boolean f25849m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ byte f25850n;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ ol6(String str, Object obj, Object obj2, boolean z, int i, int i2, byte b) {
        this.f25845i = b;
        this.f25846j = str;
        this.f25847k = obj;
        this.f25848l = obj2;
        this.f25849m = z;
        this.f25850n = i2;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f25845i;
        dc9 dc9Var = dc9.f5870a;
        Object obj3 = this.f25848l;
        Object obj4 = this.f25847k;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iM4828F = i15.m4828F(1);
                rl6.m9317a(this.f25846j, (pr3) obj4, (w73) obj3, this.f25849m, (k93) obj, iM4828F, this.f25850n);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int iM4828F2 = i15.m4828F(1);
                j59.m5507a(this.f25846j, (pr3) obj4, (w73) obj3, this.f25849m, (k93) obj, iM4828F2, this.f25850n);
                break;
            default:
                ((Integer) obj2).getClass();
                int iM4828F3 = i15.m4828F(49);
                xi3.m12179a(this.f25846j, (ob5) obj4, (mt7) obj3, this.f25849m, (k93) obj, iM4828F3, this.f25850n);
                break;
        }
        return dc9Var;
    }
}
