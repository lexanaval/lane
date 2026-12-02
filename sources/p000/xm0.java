package p000;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class xm0 implements m83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f40585i = 1;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ boolean f40586j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ boolean f40587k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ Object f40588l;

    public /* synthetic */ xm0(boolean z, n52 n52Var, boolean z2) {
        this.f40586j = z;
        this.f40588l = n52Var;
        this.f40587k = z2;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f40585i;
        dc9 dc9Var = dc9.f5870a;
        Object obj3 = this.f40588l;
        boolean z = this.f40587k;
        boolean z2 = this.f40586j;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                gn0.m4172h(z2, z, (f98) obj3, (k93) obj, i15.m4828F(513));
                break;
            case 1:
                n52 n52Var = (n52) obj3;
                k93 k93Var = (k93) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!k93Var.m6053T(iIntValue & 1, (iIntValue & 3) != 2)) {
                    k93Var.m6056W();
                } else {
                    lb5 lb5Var = lb5.f19503i;
                    if (!z2) {
                        k93Var.m6065c0(-916899739);
                        pr3 pr3VarM8125e = du4.f6703a;
                        if (pr3VarM8125e == null) {
                            or3 or3Var = new or3("AutoMirrored.Outlined.Logout", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, true, 96);
                            int i = hi9.f12865a;
                            te8 te8Var = new te8(bc1.f2448b);
                            vk1 vk1Var = new vk1((byte) 14);
                            vk1Var.m11052F(17.0f, 8.0f);
                            vk1Var.m11050D(-1.41f, 1.41f);
                            vk1Var.m11049C(17.17f, 11.0f);
                            vk1Var.m11047A(9.0f);
                            vk1Var.m11061O(2.0f);
                            vk1Var.m11048B(8.17f);
                            vk1Var.m11050D(-1.58f, 1.58f);
                            vk1Var.m11049C(17.0f, 16.0f);
                            vk1Var.m11050D(4.0f, -4.0f);
                            vk1Var.m11049C(17.0f, 8.0f);
                            vk1Var.m11064w();
                            vk1Var.m11052F(5.0f, 5.0f);
                            vk1Var.m11048B(7.0f);
                            vk1Var.m11060N(3.0f);
                            vk1Var.m11047A(5.0f);
                            vk1Var.m11065x(3.9f, 3.0f, 3.0f, 3.9f, 3.0f, 5.0f);
                            vk1Var.m11061O(14.0f);
                            vk1Var.m11066y(0.0f, 1.1f, 0.9f, 2.0f, 2.0f, 2.0f);
                            vk1Var.m11048B(7.0f);
                            vk1Var.m11061O(-2.0f);
                            vk1Var.m11047A(5.0f);
                            vk1Var.m11060N(5.0f);
                            vk1Var.m11064w();
                            or3.m8122d(or3Var, (ArrayList) vk1Var.f37208i, te8Var);
                            pr3VarM8125e = or3Var.m8125e();
                            du4.f6703a = pr3VarM8125e;
                        }
                        lq3.m6935a(pr3VarM8125e, ec4.m2880a((dl8) xj8.f40416F.getValue(), new Object[]{n52Var.f23254c}, k93Var), ob8.m7970n(lb5Var, 22.0f), bc1.m1005c(z ? 1.0f : 0.5f, s52.f31601b), k93Var, 384, 0);
                        k93Var.m6090p(false);
                    } else {
                        k93Var.m6065c0(-916903604);
                        la7.m6675a(ob8.m7970n(lb5Var, 18.0f), s52.f31601b, 2.0f, 0L, 0, 0.0f, k93Var, 438, 56);
                        k93Var.m6090p(false);
                    }
                }
                break;
            default:
                bh1 bh1Var = (bh1) obj3;
                k93 k93Var2 = (k93) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if (!k93Var2.m6053T(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    k93Var2.m6056W();
                } else {
                    yb4.m12572b(xl1.f40532a.mo1659a(new bc1((z2 || z) ? hq6.f13222b : bc1.m1005c(0.35f, hq6.f13222b))), bh1Var, k93Var2, 8);
                }
                break;
        }
        return dc9Var;
    }

    public /* synthetic */ xm0(boolean z, boolean z2, bh1 bh1Var) {
        this.f40586j = z;
        this.f40587k = z2;
        this.f40588l = bh1Var;
    }

    public /* synthetic */ xm0(boolean z, boolean z2, f98 f98Var, int i) {
        this.f40586j = z;
        this.f40587k = z2;
        this.f40588l = f98Var;
    }
}
