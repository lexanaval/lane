package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class cv3 implements n83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f5142i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ boolean f5143j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ String f5144k;

    public /* synthetic */ cv3(boolean z, String str, byte b) {
        this.f5142i = b;
        this.f5143j = z;
        this.f5144k = str;
    }

    @Override // p000.n83
    /* JADX INFO: renamed from: g */
    public final Object mo25g(Object obj, Object obj2, Object obj3) {
        byte b = this.f5142i;
        dc9 dc9Var = dc9.f5870a;
        boolean z = this.f5143j;
        lb5 lb5Var = lb5.f19503i;
        switch (b) {
            case 0:
                k93 k93Var = (k93) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((du7) obj).getClass();
                if (!k93Var.m6053T(iIntValue & 1, (iIntValue & 17) != 16)) {
                    k93Var.m6056W();
                } else if (!z) {
                    k93Var.m6065c0(1581571571);
                    pw8.m8565b(this.f5144k, null, 0L, qu4.m8959o(14), null, null, cp4.m1997D(k93Var), 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var, 24576, 0, 261998);
                    k93Var.m6090p(false);
                } else {
                    k93Var.m6065c0(1581442301);
                    la7.m6675a(ob8.m7970n(lb5Var, 20.0f), nv3.f24433a, 2.0f, 0L, 0, 0.0f, k93Var, 390, 56);
                    k93Var.m6090p(false);
                }
                break;
            default:
                k93 k93Var2 = (k93) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((tz0) obj).getClass();
                if (!k93Var2.m6053T(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    k93Var2.m6056W();
                } else if (!z) {
                    k93Var2.m6065c0(1068959487);
                    pw8.m8565b(this.f5144k, ni0.m7530Q(lb5Var, 12.0f, 10.0f), jo7.m5801h(4279570444L), qu4.m8959o(15), null, p13.f26603o, cp4.m1997D(k93Var2), 0L, null, new ir8(3), 0L, 0, false, 0, 0, null, null, k93Var2, 1597872, 0, 260904);
                    k93Var2.m6090p(false);
                } else {
                    k93Var2.m6065c0(-1073899487);
                    la7.m6675a(ob8.m7970n(lb5Var, 20.0f), bc1.f2448b, 2.0f, 0L, 0, 0.0f, k93Var2, 438, 56);
                    k93Var2.m6090p(false);
                }
                break;
        }
        return dc9Var;
    }
}
