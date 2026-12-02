package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class hi3 implements n83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f12842i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ f98 f12843j;

    public /* synthetic */ hi3(f98 f98Var, byte b) {
        this.f12842i = b;
        this.f12843j = f98Var;
    }

    @Override // p000.n83
    /* JADX INFO: renamed from: g */
    public final Object mo25g(Object obj, Object obj2, Object obj3) {
        byte b = this.f12842i;
        dc9 dc9Var = dc9.f5870a;
        f98 f98Var = this.f12843j;
        k93 k93Var = (k93) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        ((pg4) obj).getClass();
        int i = iIntValue & 17;
        switch (b) {
            case 0:
                if (!k93Var.m6053T(iIntValue & 1, i != 16)) {
                    k93Var.m6056W();
                } else {
                    lh3.m6816a(8, k93Var, ni0.m7533T(ob8.m7962f(lb5.f19503i, 1.0f), 26.0f, 24.0f, 26.0f, 0.0f, 8), f98Var);
                }
                break;
            case 1:
                if (!k93Var.m6053T(iIntValue & 1, i != 16)) {
                    k93Var.m6056W();
                } else {
                    ar4.m550a(f98Var, 6, k93Var, 56);
                }
                break;
            case 2:
                if (!k93Var.m6053T(iIntValue & 1, i != 16)) {
                    k93Var.m6056W();
                } else {
                    ar4.m550a(f98Var, 2, k93Var, 56);
                }
                break;
            case 3:
                if (!k93Var.m6053T(iIntValue & 1, i != 16)) {
                    k93Var.m6056W();
                } else {
                    zn5.m13070e(f98Var, 2, k93Var, 56);
                }
                break;
            case 4:
                if (!k93Var.m6053T(iIntValue & 1, i != 16)) {
                    k93Var.m6056W();
                } else {
                    zn5.m13070e(f98Var, 4, k93Var, 56);
                }
                break;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                if (!k93Var.m6053T(iIntValue & 1, i != 16)) {
                    k93Var.m6056W();
                } else {
                    e77.m2835b(f98Var, 2, k93Var, 56);
                }
                break;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                if (!k93Var.m6053T(iIntValue & 1, i != 16)) {
                    k93Var.m6056W();
                } else {
                    e77.m2835b(f98Var, 7, k93Var, 56);
                }
                break;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                if (!k93Var.m6053T(iIntValue & 1, i != 16)) {
                    k93Var.m6056W();
                } else {
                    s29.m9561e(f98Var, 3, k93Var, 56);
                }
                break;
            default:
                if (!k93Var.m6053T(iIntValue & 1, i != 16)) {
                    k93Var.m6056W();
                } else {
                    s29.m9561e(f98Var, 1, k93Var, 56);
                }
                break;
        }
        return dc9Var;
    }
}
