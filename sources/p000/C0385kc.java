package p000;

import java.util.ArrayList;

/* JADX INFO: renamed from: kc */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0385kc implements m83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f17582i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ j39 f17583j;

    public /* synthetic */ C0385kc(j39 j39Var, byte b) {
        this.f17582i = b;
        this.f17583j = j39Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f17582i;
        lb5 lb5Var = lb5.f19503i;
        dc9 dc9Var = dc9.f5870a;
        j39 j39Var = this.f17583j;
        switch (b) {
            case 0:
                k93 k93Var = (k93) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!k93Var.m6053T(iIntValue & 1, (iIntValue & 3) != 2)) {
                    k93Var.m6056W();
                } else {
                    pw8.m8565b(j39Var.f15653c, null, bc1.f2451e, 0L, null, null, cp4.m1997D(k93Var), 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var, 384, 0, 262010);
                }
                break;
            case 1:
                k93 k93Var2 = (k93) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if (!k93Var2.m6053T(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    k93Var2.m6056W();
                } else {
                    pr3 pr3VarM8125e = tt4.f34648a;
                    if (pr3VarM8125e == null) {
                        or3 or3Var = new or3("Filled.MoreHoriz", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                        int i = hi9.f12865a;
                        te8 te8Var = new te8(bc1.f2448b);
                        vk1 vk1VarM7216d = ml1.m7216d(6.0f, 10.0f);
                        vk1VarM7216d.m11066y(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
                        vk1VarM7216d.m11056J(0.9f, 2.0f, 2.0f, 2.0f);
                        vk1VarM7216d.m11056J(2.0f, -0.9f, 2.0f, -2.0f);
                        vk1VarM7216d.m11056J(-0.9f, -2.0f, -2.0f, -2.0f);
                        vk1VarM7216d.m11064w();
                        vk1VarM7216d.m11052F(18.0f, 10.0f);
                        vk1VarM7216d.m11066y(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
                        vk1VarM7216d.m11056J(0.9f, 2.0f, 2.0f, 2.0f);
                        vk1VarM7216d.m11056J(2.0f, -0.9f, 2.0f, -2.0f);
                        vk1VarM7216d.m11056J(-0.9f, -2.0f, -2.0f, -2.0f);
                        vk1VarM7216d.m11064w();
                        vk1VarM7216d.m11052F(12.0f, 10.0f);
                        vk1VarM7216d.m11066y(-1.1f, 0.0f, -2.0f, 0.9f, -2.0f, 2.0f);
                        vk1VarM7216d.m11056J(0.9f, 2.0f, 2.0f, 2.0f);
                        vk1VarM7216d.m11056J(2.0f, -0.9f, 2.0f, -2.0f);
                        vk1VarM7216d.m11056J(-0.9f, -2.0f, -2.0f, -2.0f);
                        vk1VarM7216d.m11064w();
                        or3.m8122d(or3Var, (ArrayList) vk1VarM7216d.f37208i, te8Var);
                        pr3VarM8125e = or3Var.m8125e();
                        tt4.f34648a = pr3VarM8125e;
                    }
                    lq3.m6935a(pr3VarM8125e, ec4.m2880a((dl8) tk8.f34237H0.getValue(), new Object[]{j39Var.f15653c}, k93Var2), ob8.m7970n(lb5Var, 22.0f), bc1.f2451e, k93Var2, 3456, 0);
                }
                break;
            case 2:
                k93 k93Var3 = (k93) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                if (!k93Var3.m6053T(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    k93Var3.m6056W();
                } else {
                    pw8.m8565b(j39Var.f15653c, null, bc1.f2451e, 0L, null, null, cp4.m1997D(k93Var3), 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var3, 384, 0, 262010);
                }
                break;
            default:
                k93 k93Var4 = (k93) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                if (!k93Var4.m6053T(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                    k93Var4.m6056W();
                } else {
                    lq3.m6935a(du4.m2566z(), ec4.m2880a((dl8) tk8.f34237H0.getValue(), new Object[]{j39Var.f15653c}, k93Var4), ob8.m7970n(lb5Var, 25.0f), bc1.f2451e, k93Var4, 3456, 0);
                }
                break;
        }
        return dc9Var;
    }
}
