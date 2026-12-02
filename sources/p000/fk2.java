package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class fk2 implements m83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f9528i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ boolean f9529j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ int f9530k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ Object f9531l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ Object f9532m;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ fk2(ob5 ob5Var, m83 m83Var, int i, int i2) {
        this.f9528i = (byte) 7;
        this.f9532m = ob5Var;
        this.f9531l = m83Var;
        this.f9530k = i;
        this.f9529j = i2;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f9528i;
        dc9 dc9Var = dc9.f5870a;
        boolean z = this.f9529j;
        int i = this.f9530k;
        Object obj3 = this.f9531l;
        Object obj4 = this.f9532m;
        switch (b) {
            case 0:
                ((Integer) obj2).intValue();
                gk2.m4123d((C0765ul) obj3, z, (ob5) obj4, (k93) obj, i15.m4828F(i | 1));
                break;
            case 1:
                ((Integer) obj2).getClass();
                bv4.m1334b((zc6) obj3, z, (w73) obj4, (k93) obj, i15.m4828F(i | 1));
                break;
            case 2:
                ((Integer) obj2).getClass();
                zg6.m12962d((bg6) obj3, z, (ob5) obj4, (k93) obj, i15.m4828F(i | 1));
                break;
            case 3:
                ((Integer) obj2).getClass();
                zg6.m12967i((j39) obj3, (if4) obj4, z, (k93) obj, i15.m4828F(i | 1));
                break;
            case 4:
                ((Integer) obj2).getClass();
                qj6.m8728b((jk4) obj3, (ob5) obj4, z, (k93) obj, i15.m4828F(i | 1));
                break;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                ((Integer) obj2).getClass();
                vz4.m11190d((fj0) obj3, (sq0) obj4, z, (k93) obj, i15.m4828F(i | 1));
                break;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                ((Integer) obj2).intValue();
                k97.m6111j((o97) obj3, z, (y73) obj4, (k93) obj, i15.m4828F(i | 1));
                break;
            default:
                ((Integer) obj2).getClass();
                zl5.m13029h((ob5) obj4, (m83) obj3, (k93) obj, i15.m4828F(i | 1), z ? 1 : 0);
                break;
        }
        return dc9Var;
    }

    public /* synthetic */ fk2(Object obj, Object obj2, boolean z, int i, byte b) {
        this.f9528i = b;
        this.f9531l = obj;
        this.f9532m = obj2;
        this.f9529j = z;
        this.f9530k = i;
    }

    public /* synthetic */ fk2(Object obj, boolean z, Object obj2, int i, byte b) {
        this.f9528i = b;
        this.f9531l = obj;
        this.f9529j = z;
        this.f9532m = obj2;
        this.f9530k = i;
    }
}
