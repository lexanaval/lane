package p000;

/* JADX INFO: renamed from: nk */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0504nk implements m83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f23958i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ boolean f23959j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ ob5 f23960k;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ C0504nk(int i, int i2, ob5 ob5Var) {
        this.f23958i = (byte) 0;
        this.f23960k = ob5Var;
        this.f23959j = i2;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f23958i;
        dc9 dc9Var = dc9.f5870a;
        ob5 ob5Var = this.f23960k;
        boolean z = this.f23959j;
        k93 k93Var = (k93) obj;
        ((Integer) obj2).getClass();
        switch (b) {
            case 0:
                AbstractC0615qk.m8739b(i15.m4828F(1), z ? 1 : 0, k93Var, ob5Var);
                break;
            case 1:
                fe1.m3468d(i15.m4828F(49), k93Var, ob5Var, z);
                break;
            case 2:
                dz0.m2626F(i15.m4828F(1), k93Var, ob5Var, z);
                break;
            case 3:
                iz1.m5359f(i15.m4828F(1), k93Var, ob5Var, z);
                break;
            case 4:
                fy6.m3840c(i15.m4828F(1), k93Var, ob5Var, z);
                break;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                zy6.m13161b(i15.m4828F(49), k93Var, ob5Var, z);
                break;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                nz6.m7784a(i15.m4828F(1), k93Var, ob5Var, z);
                break;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                d07.m2189a(i15.m4828F(1), k93Var, ob5Var, z);
                break;
            default:
                vb9.m10988d(i15.m4828F(49), k93Var, ob5Var, z);
                break;
        }
        return dc9Var;
    }

    public /* synthetic */ C0504nk(ob5 ob5Var, boolean z, int i, byte b) {
        this.f23958i = b;
        this.f23960k = ob5Var;
        this.f23959j = z;
    }

    public /* synthetic */ C0504nk(boolean z, ob5 ob5Var, int i, byte b) {
        this.f23958i = b;
        this.f23959j = z;
        this.f23960k = ob5Var;
    }
}
