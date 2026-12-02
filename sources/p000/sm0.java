package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class sm0 implements n83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f32536i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ boolean f32537j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ boolean f32538k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ Object f32539l;

    public /* synthetic */ sm0(boolean z, boolean z2, Object obj, byte b) {
        this.f32536i = b;
        this.f32537j = z;
        this.f32538k = z2;
        this.f32539l = obj;
    }

    @Override // p000.n83
    /* JADX INFO: renamed from: g */
    public final Object mo25g(Object obj, Object obj2, Object obj3) {
        String strM2880a;
        byte b = this.f32536i;
        lb5 lb5Var = lb5.f19503i;
        boolean z = this.f32538k;
        boolean z2 = this.f32537j;
        dc9 dc9Var = dc9.f5870a;
        Object obj4 = this.f32539l;
        switch (b) {
            case 0:
                f98 f98Var = (f98) obj4;
                k93 k93Var = (k93) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((pg4) obj).getClass();
                if (!k93Var.m6053T(iIntValue & 1, (iIntValue & 17) != 16)) {
                    k93Var.m6056W();
                } else {
                    gn0.m4172h(z2, z, f98Var, k93Var, 512);
                }
                break;
            case 1:
                hy5 hy5Var = (hy5) obj4;
                k93 k93Var2 = (k93) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((tz0) obj).getClass();
                if (!k93Var2.m6053T(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    k93Var2.m6056W();
                } else {
                    if (z2) {
                        k93Var2.m6065c0(-1903597150);
                        strM2880a = ec4.m2880a((dl8) tj8.f34111S.getValue(), new Object[0], k93Var2);
                        k93Var2.m6090p(false);
                    } else if (hy5Var.m4727h() > 0) {
                        k93Var2.m6065c0(-1903594444);
                        strM2880a = ec4.m2880a((dl8) tj8.f34105P.getValue(), new Object[]{Integer.valueOf(hy5Var.m4727h())}, k93Var2);
                        k93Var2.m6090p(false);
                    } else {
                        k93Var2.m6065c0(-1903591712);
                        strM2880a = ec4.m2880a((dl8) tj8.f34103O.getValue(), new Object[0], k93Var2);
                        k93Var2.m6090p(false);
                    }
                    pw8.m8565b(strM2880a, null, jo7.m5801h(z ? 4294937740L : 4288183420L), qu4.m8959o(14), null, p13.f26603o, cp4.m1997D(k93Var2), 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var2, 1597440, 0, 261930);
                }
                break;
            case 2:
                pr3 pr3Var = (pr3) obj4;
                k93 k93Var3 = (k93) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                ((tz0) obj).getClass();
                if (!k93Var3.m6053T(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                    k93Var3.m6056W();
                } else if (!z2) {
                    k93Var3.m6065c0(-826433095);
                    lq3.m6935a(pr3Var, null, ob8.m7970n(lb5Var, 18.0f), bc1.m1005c(z ? 1.0f : 0.94f, bc1.f2451e), k93Var3, 432, 0);
                    k93Var3.m6090p(false);
                } else {
                    k93Var3.m6065c0(-826576904);
                    la7.m6675a(ob8.m7970n(lb5Var, 18.0f), bc1.f2451e, 2.0f, 0L, 0, 0.0f, k93Var3, 438, 56);
                    k93Var3.m6090p(false);
                }
                break;
            default:
                List list = (List) obj4;
                wz0 wz0Var = (wz0) obj;
                k93 k93Var4 = (k93) obj2;
                int iIntValue4 = ((Integer) obj3).intValue();
                wz0Var.getClass();
                long j = wz0Var.f39464b;
                if ((iIntValue4 & 6) == 0) {
                    iIntValue4 |= k93Var4.m6070f(wz0Var) ? 4 : 2;
                }
                if (!k93Var4.m6053T(iIntValue4 & 1, (iIntValue4 & 19) != 18)) {
                    k93Var4.m6056W();
                } else {
                    boolean z3 = this.f32537j;
                    boolean z4 = this.f32538k;
                    vb9.m10988d(48, k93Var4, ob8.m7960d(lb5Var, 1.0f), z3 && z4);
                    if (!list.isEmpty()) {
                        k93Var4.m6065c0(2043537495);
                        vb9.m10987c(list, (((long) nl1.m7603h(j)) << 32) | (((long) nl1.m7602g(j)) & 4294967295L), z3, z4, k93Var4, 0);
                        k93Var4.m6090p(false);
                    } else {
                        k93Var4.m6065c0(2043681645);
                        k93Var4.m6090p(false);
                    }
                }
                break;
        }
        return dc9Var;
    }
}
