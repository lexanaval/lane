package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class fm0 implements m83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f9580i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ boolean f9581j;

    public /* synthetic */ fm0(byte b, boolean z) {
        this.f9580i = b;
        this.f9581j = z;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        String strM2880a;
        byte b = this.f9580i;
        dc9 dc9Var = dc9.f5870a;
        boolean z = this.f9581j;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                jm0.m5747e(i15.m4828F(1), (k93) obj, z);
                break;
            case 1:
                ((Integer) obj2).getClass();
                jm0.m5748f(i15.m4828F(1), (k93) obj, z);
                break;
            case 2:
                k93 k93Var = (k93) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!k93Var.m6053T(iIntValue & 1, (iIntValue & 3) != 2)) {
                    k93Var.m6056W();
                } else {
                    lq3.m6935a(hz0.m4781o0(), ec4.m2880a((dl8) tj8.f34128c0.getValue(), new Object[0], k93Var), null, bc1.m1005c(z ? 1.0f : 0.4f, bc1.f2451e), k93Var, 0, 4);
                }
                break;
            case 3:
                ((Integer) obj2).getClass();
                na6.m7460d(i15.m4828F(1), (k93) obj, z);
                break;
            case 4:
                k93 k93Var2 = (k93) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if (!k93Var2.m6053T(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    k93Var2.m6056W();
                } else {
                    if (z) {
                        k93Var2.m6065c0(1345000146);
                        strM2880a = ec4.m2880a((dl8) ok8.f25787k.getValue(), new Object[0], k93Var2);
                    } else {
                        k93Var2.m6065c0(1345002373);
                        strM2880a = ec4.m2880a((dl8) ok8.f25789l.getValue(), new Object[0], k93Var2);
                    }
                    k93Var2.m6090p(false);
                    pw8.m8565b(strM2880a, null, bc1.f2451e, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var2, 384, 0, 262138);
                }
                break;
            default:
                ((Integer) obj2).getClass();
                qx6.m9020e(i15.m4828F(7), (k93) obj, z);
                break;
        }
        return dc9Var;
    }

    public /* synthetic */ fm0(boolean z, int i, byte b) {
        this.f9580i = b;
        this.f9581j = z;
    }
}
