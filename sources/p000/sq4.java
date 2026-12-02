package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class sq4 implements n83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f32731i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ uk5 f32732j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ w73 f32733k;

    public /* synthetic */ sq4(uk5 uk5Var, w73 w73Var, byte b) {
        this.f32731i = b;
        this.f32732j = uk5Var;
        this.f32733k = w73Var;
    }

    @Override // p000.n83
    /* JADX INFO: renamed from: g */
    public final Object mo25g(Object obj, Object obj2, Object obj3) {
        byte b = this.f32731i;
        dc9 dc9Var = dc9.f5870a;
        w73 w73Var = this.f32733k;
        uk5 uk5Var = this.f32732j;
        k93 k93Var = (k93) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        ((pg4) obj).getClass();
        int i = iIntValue & 17;
        switch (b) {
            case 0:
                if (!k93Var.m6053T(iIntValue & 1, i != 16)) {
                    k93Var.m6056W();
                } else {
                    ar4.m552c(uk5Var, w73Var, k93Var, 0);
                }
                break;
            case 1:
                if (!k93Var.m6053T(iIntValue & 1, i != 16)) {
                    k93Var.m6056W();
                } else {
                    ar4.m552c(uk5Var, w73Var, k93Var, 0);
                }
                break;
            case 2:
                if (!k93Var.m6053T(iIntValue & 1, i != 16)) {
                    k93Var.m6056W();
                } else {
                    zn5.m13071f(uk5Var, ec4.m2880a((dl8) tj8.f34161t.getValue(), new Object[0], k93Var), w73Var, k93Var, 0);
                }
                break;
            case 3:
                if (!k93Var.m6053T(iIntValue & 1, i != 16)) {
                    k93Var.m6056W();
                } else {
                    zn5.m13071f(uk5Var, ec4.m2880a((dl8) oj8.f25630R0.getValue(), new Object[0], k93Var), w73Var, k93Var, 0);
                }
                break;
            case 4:
                if (!k93Var.m6053T(iIntValue & 1, i != 16)) {
                    k93Var.m6056W();
                } else {
                    zn5.m13071f(uk5Var, ec4.m2880a((dl8) tj8.f34155q.getValue(), new Object[0], k93Var), w73Var, k93Var, 0);
                }
                break;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                if (!k93Var.m6053T(iIntValue & 1, i != 16)) {
                    k93Var.m6056W();
                } else {
                    e77.m2836c(uk5Var, w73Var, k93Var, 0);
                }
                break;
            default:
                if (!k93Var.m6053T(iIntValue & 1, i != 16)) {
                    k93Var.m6056W();
                } else {
                    e77.m2836c(uk5Var, w73Var, k93Var, 0);
                }
                break;
        }
        return dc9Var;
    }
}
