package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ap0 implements m83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f1420i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ w73 f1421j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ boolean f1422k;

    public /* synthetic */ ap0(w73 w73Var, boolean z, int i) {
        this.f1420i = (byte) 1;
        this.f1421j = w73Var;
        this.f1422k = z;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f1420i;
        w73 w73Var = this.f1421j;
        dc9 dc9Var = dc9.f5870a;
        boolean z = this.f1422k;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                zl5.m13023b(i15.m4828F(1), w73Var, (k93) obj, z);
                break;
            case 1:
                ((Integer) obj2).getClass();
                fe1.m3467c(i15.m4828F(1), w73Var, (k93) obj, z);
                break;
            case 2:
                k93 k93Var = (k93) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!k93Var.m6053T(iIntValue & 1, (iIntValue & 3) != 2)) {
                    k93Var.m6056W();
                } else {
                    qp4.m8843b(this.f1421j, ni0.m7530Q(kg3.m6292o(C0863x8.m11969p(e72.m2814h(ob8.m7975s(ob8.m7966j(lb5.f19503i, 48.0f, 0.0f, 2), 92.0f, 0.0f, 2), ot7.m8136b(24.0f)), jo7.m5801h(4280624421L), e65.f7205r), 1.0f, bc1.m1005c(0.06f, bc1.f2451e), ot7.m8136b(24.0f)), 16.0f, 12.0f), !z, null, null, e72.m2831y(296742329, new eb3((byte) 3, z), k93Var), k93Var, 196608, 24);
                }
                break;
            case 3:
                ((Integer) obj2).getClass();
                s05.m9505d(i15.m4828F(1), w73Var, (k93) obj, z);
                break;
            default:
                ((Integer) obj2).getClass();
                j59.m5521o(i15.m4828F(1), w73Var, (k93) obj, z);
                break;
        }
        return dc9Var;
    }

    public /* synthetic */ ap0(boolean z, w73 w73Var) {
        this.f1420i = (byte) 2;
        this.f1422k = z;
        this.f1421j = w73Var;
    }

    public /* synthetic */ ap0(boolean z, w73 w73Var, int i, byte b) {
        this.f1420i = b;
        this.f1422k = z;
        this.f1421j = w73Var;
    }
}
