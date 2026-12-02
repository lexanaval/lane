package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class wp5 implements m83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f39103i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ Object f39104j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ boolean f39105k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ boolean f39106l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ Object f39107m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ byte f39108n;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ wp5(boolean z, ob5 ob5Var, boolean z2, ae7 ae7Var, int i, int i2) {
        this.f39103i = (byte) 2;
        this.f39105k = z;
        this.f39104j = ob5Var;
        this.f39106l = z2;
        this.f39107m = ae7Var;
        this.f39108n = i2;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f39103i;
        byte b2 = this.f39108n;
        dc9 dc9Var = dc9.f5870a;
        Object obj3 = this.f39107m;
        Object obj4 = this.f39104j;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iM4828F = i15.m4828F(b2 | 1);
                cq5.m2057e((j39) obj4, this.f39105k, this.f39106l, (w73) obj3, (k93) obj, iM4828F);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int iM4828F2 = i15.m4828F(b2 | 1);
                qj6.m8734h((j39) obj4, this.f39105k, this.f39106l, (w73) obj3, (k93) obj, iM4828F2);
                break;
            default:
                ((Integer) obj2).getClass();
                int iM4828F3 = i15.m4828F(49);
                du4.m2544d(this.f39105k, (ob5) obj4, this.f39106l, (ae7) obj3, (k93) obj, iM4828F3, this.f39108n);
                break;
        }
        return dc9Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ wp5(j39 j39Var, boolean z, boolean z2, w73 w73Var, int i, byte b) {
        this.f39103i = b;
        this.f39104j = j39Var;
        this.f39105k = z;
        this.f39106l = z2;
        this.f39107m = w73Var;
        this.f39108n = i;
    }
}
