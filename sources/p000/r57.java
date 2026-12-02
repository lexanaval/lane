package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class r57 implements o83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f30030i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ z57 f30031j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ n57 f30032k;

    public /* synthetic */ r57(z57 z57Var, n57 n57Var, byte b) {
        this.f30030i = b;
        this.f30031j = z57Var;
        this.f30032k = n57Var;
    }

    @Override // p000.o83
    /* JADX INFO: renamed from: m */
    public final Object mo272m(Object obj, Object obj2, Object obj3, Object obj4) {
        int i;
        byte b = this.f30030i;
        dc9 dc9Var = dc9.f5870a;
        switch (b) {
            case 0:
                f57 f57Var = (f57) obj2;
                k93 k93Var = (k93) obj3;
                int iIntValue = ((Integer) obj4).intValue();
                ((C0143ds) obj).getClass();
                f57Var.getClass();
                if ((iIntValue & 48) == 0) {
                    iIntValue |= k93Var.m6066d(f57Var.ordinal()) ? 32 : 16;
                }
                if (k93Var.m6053T(iIntValue & 1, (iIntValue & 145) != 144)) {
                    int iOrdinal = f57Var.ordinal();
                    z57 z57Var = this.f30031j;
                    n57 n57Var = this.f30032k;
                    if (iOrdinal == 0) {
                        k93Var.m6065c0(1662233927);
                        x57.m11893o(z57Var, n57Var, k93Var, z57.f42930u);
                        k93Var.m6090p(false);
                    } else if (iOrdinal == 1) {
                        k93Var.m6065c0(1662236487);
                        x57.m11894p(z57Var, n57Var, k93Var, z57.f42930u);
                        k93Var.m6090p(false);
                    } else {
                        if (iOrdinal != 2) {
                            throw tc5.m10163f(1662232218, k93Var, false);
                        }
                        k93Var.m6065c0(1662239086);
                        x57.m11892n(z57Var, n57Var, k93Var, z57.f42930u);
                        k93Var.m6090p(false);
                    }
                } else {
                    k93Var.m6056W();
                }
                return dc9Var;
            default:
                int iIntValue2 = ((Integer) obj).intValue();
                ob5 ob5Var = (ob5) obj2;
                k93 k93Var2 = (k93) obj3;
                int iIntValue3 = ((Integer) obj4).intValue();
                ob5Var.getClass();
                if ((iIntValue3 & 6) == 0) {
                    i = (k93Var2.m6066d(iIntValue2) ? 4 : 2) | iIntValue3;
                } else {
                    i = iIntValue3;
                }
                if ((iIntValue3 & 48) == 0) {
                    i |= k93Var2.m6070f(ob5Var) ? 32 : 16;
                }
                if (k93Var2.m6053T(i & 1, (i & 147) != 146)) {
                    ox5 ox5Var = (ox5) x57.m11897s().get(iIntValue2);
                    x57.m11890l(this.f30031j, new ch0(eh0.f7671l, zl5.m13004D((String) ox5Var.f26457j), 4), (String) ox5Var.f26456i, this.f30032k, ob5Var, k93Var2, z57.f42930u | 64 | ((i << 9) & 57344));
                } else {
                    k93Var2.m6056W();
                }
                return dc9Var;
        }
    }
}
