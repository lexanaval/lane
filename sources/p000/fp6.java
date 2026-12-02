package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class fp6 implements m83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f9770i = 1;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ boolean f9771j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ boolean f9772k;

    public /* synthetic */ fp6(int i, boolean z, boolean z2) {
        this.f9771j = z;
        this.f9772k = z2;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f9770i;
        dc9 dc9Var = dc9.f5870a;
        boolean z = this.f9772k;
        boolean z2 = this.f9771j;
        switch (b) {
            case 0:
                k93 k93Var = (k93) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!k93Var.m6053T(iIntValue & 1, (iIntValue & 3) != 2)) {
                    k93Var.m6056W();
                } else if (z2) {
                    k93Var.m6065c0(1436153304);
                    la7.m6675a(ob8.m7970n(lb5.f19503i, 20.0f), bc1.f2451e, 2.0f, 0L, 0, 0.0f, k93Var, 438, 56);
                    k93Var.m6090p(false);
                } else if (!z) {
                    k93Var.m6065c0(184881813);
                    lq3.m6935a(ds7.m2463E(), null, null, 0L, k93Var, 48, 12);
                    k93Var.m6090p(false);
                } else {
                    k93Var.m6065c0(184878932);
                    lq3.m6935a(e72.m2820n(), null, null, jo7.m5801h(4294927723L), k93Var, 3120, 4);
                    k93Var.m6090p(false);
                }
                break;
            default:
                ((Integer) obj2).getClass();
                ko9.m6367c(z2, z, (k93) obj, i15.m4828F(1));
                break;
        }
        return dc9Var;
    }

    public /* synthetic */ fp6(boolean z, boolean z2) {
        this.f9771j = z;
        this.f9772k = z2;
    }
}
