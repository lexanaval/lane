package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class xs3 implements m83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f40832i = 1;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ byte f40833j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ boolean f40834k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ Object f40835l;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ xs3(int i, int i2, w73 w73Var, boolean z) {
        this.f40835l = w73Var;
        this.f40834k = z;
        this.f40833j = i2;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f40832i;
        dc9 dc9Var = dc9.f5870a;
        boolean z = this.f40834k;
        byte b2 = this.f40833j;
        Object obj3 = this.f40835l;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                C0860x5.m11852e(i15.m4828F(1), b2, (w73) obj3, (k93) obj, z);
                break;
            default:
                ((Integer) obj2).getClass();
                int iM4828F = i15.m4828F(b2 | 1);
                int i = z ? 1 : 0;
                rn8.m9362c(iM4828F, i, (k93) obj, (ob5) obj3);
                break;
        }
        return dc9Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ xs3(int i, int i2, ob5 ob5Var) {
        this.f40835l = ob5Var;
        this.f40833j = i;
        this.f40834k = i2;
    }
}
