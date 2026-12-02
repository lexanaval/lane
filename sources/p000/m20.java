package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class m20 implements m83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f20695i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ boolean f20696j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ int f20697k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ Object f20698l;

    public /* synthetic */ m20(int i, boolean z, n57 n57Var, int i2) {
        this.f20695i = (byte) 2;
        this.f20697k = i;
        this.f20696j = z;
        this.f20698l = n57Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        Object objValueOf;
        byte b = this.f20695i;
        dc9 dc9Var = dc9.f5870a;
        int i = this.f20697k;
        boolean z = this.f20696j;
        Object obj3 = this.f20698l;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                n20.m7409c((fb4) obj3, z, (k93) obj, i15.m4828F(i | 1));
                break;
            case 1:
                ((Integer) obj2).getClass();
                nv4.m7742a(i15.m4828F(i | 1), (m83) obj3, (k93) obj, z);
                break;
            case 2:
                ((Integer) obj2).getClass();
                x57.m11887i(i, z, (n57) obj3, (k93) obj, i15.m4828F(1));
                break;
            case 3:
                ((Integer) obj2).intValue();
                um7.m10766b(i15.m4828F(i | 1), (w73) obj3, (k93) obj, z);
                break;
            case 4:
                j39 j39Var = (j39) obj3;
                k93 k93Var = (k93) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!k93Var.m6053T(iIntValue & 1, (iIntValue & 3) != 2)) {
                    k93Var.m6056W();
                } else {
                    pr3 pr3VarM5333A = iz1.m5333A();
                    dl8 dl8Var = (dl8) ok8.f25795o.getValue();
                    if (j39Var == null || (objValueOf = j39Var.f15653c) == null) {
                        objValueOf = Integer.valueOf(i + 1);
                    }
                    lq3.m6935a(pr3VarM5333A, ec4.m2880a(dl8Var, new Object[]{objValueOf}, k93Var), ob8.m7970n(lb5.f19503i, 21.0f), bc1.m1005c(z ? 1.0f : 0.4f, um7.f35893c), k93Var, 384, 0);
                }
                break;
            default:
                ((Integer) obj2).getClass();
                um7.m10769e(i15.m4828F(i | 1), (k93) obj, (String) obj3, z);
                break;
        }
        return dc9Var;
    }

    public /* synthetic */ m20(j39 j39Var, int i, boolean z) {
        this.f20695i = (byte) 4;
        this.f20698l = j39Var;
        this.f20697k = i;
        this.f20696j = z;
    }

    public /* synthetic */ m20(Object obj, boolean z, int i, byte b) {
        this.f20695i = b;
        this.f20698l = obj;
        this.f20696j = z;
        this.f20697k = i;
    }

    public /* synthetic */ m20(boolean z, i83 i83Var, int i, byte b) {
        this.f20695i = b;
        this.f20696j = z;
        this.f20698l = i83Var;
        this.f20697k = i;
    }
}
