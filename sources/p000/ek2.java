package p000;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ek2 implements m83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f7862i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ Object f7863j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ Object f7864k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ Object f7865l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ Object f7866m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ Object f7867n;

    public /* synthetic */ ek2(zo1 zo1Var, td1 td1Var, g39 g39Var, String str, ef5 ef5Var) {
        this.f7862i = (byte) 14;
        this.f7864k = zo1Var;
        this.f7866m = td1Var;
        this.f7867n = g39Var;
        this.f7865l = str;
        this.f7863j = ef5Var;
    }

    /* JADX WARN: Code duplicated, block: B:41:0x02dd  */
    /* JADX WARN: Code duplicated, block: B:43:0x02e9  */
    /* JADX WARN: Code duplicated, block: B:44:0x02ed  */
    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        String lowerCase;
        boolean zBooleanValue;
        j39 j39Var;
        byte b = this.f7862i;
        C0769up c0769up = ti1.f33974a;
        b45Var = null;
        b45Var = null;
        b45 b45Var = null;
        w73 w73Var = null;
        Object obj3 = this.f7867n;
        Object obj4 = this.f7866m;
        dc9 dc9Var = dc9.f5870a;
        Object obj5 = this.f7863j;
        Object obj6 = this.f7865l;
        Object obj7 = this.f7864k;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                gk2.m4120a((ff2) obj7, (String) obj6, (Long) obj4, (C0765ul) obj3, (ob5) obj5, (k93) obj, i15.m4828F(9));
                return dc9Var;
            case 1:
                ((Integer) obj2).getClass();
                lq2.m6930b((List) obj7, (m83) obj6, (w73) obj4, (w73) obj3, (ob5) obj5, (k93) obj, i15.m4828F(3457));
                return dc9Var;
            case 2:
                qc6 qc6Var = (qc6) obj7;
                hy5 hy5Var = ((tc6) obj6).f33718j;
                ox5 ox5Var = (ox5) obj4;
                se7 se7Var = (se7) obj3;
                xc6 xc6Var = (xc6) obj5;
                k93 k93Var = (k93) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (k93Var.m6053T(iIntValue & 1, (iIntValue & 3) != 2)) {
                    q53.m8654e(qc6Var.f28615c, hy5Var.m4727h() == 0 ? ec4.m2880a((dl8) tj8.f34095K.getValue(), new Object[0], k93Var) : null, k93Var, 0);
                    if (hy5Var.m4727h() == 0 && z14.m12812k(ox5Var, qc6Var.f28613a) && ((sa6) se7Var.f32186i.getValue()).f32008b == qc6Var.f28614b) {
                        k93Var.m6065c0(880367251);
                        q53.m8655f(xc6Var, qc6Var.f28618f, k93Var, 0);
                        k93Var.m6090p(false);
                    } else {
                        k93Var.m6065c0(880469117);
                        k93Var.m6090p(false);
                    }
                } else {
                    k93Var.m6056W();
                }
                return dc9Var;
            case 3:
                ((Integer) obj2).getClass();
                b04.m768f((se7) obj7, (y73) obj6, (ob5) obj5, (eh6) obj4, (bh1) obj3, (k93) obj, i15.m4828F(28673));
                return dc9Var;
            case 4:
                ((Integer) obj2).getClass();
                dz0.m2630J((jv3) obj7, (String) obj6, (w73) obj4, (ob5) obj5, (w73) obj3, (k93) obj, i15.m4828F(1));
                return dc9Var;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                ((Integer) obj2).getClass();
                b04.m769g((pv3) obj7, (w73) obj6, (y73) obj4, (w73) obj3, (w73) obj5, (k93) obj, i15.m4828F(1));
                return dc9Var;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                ob5 ob5Var = (ob5) obj5;
                ef5 ef5Var = (ef5) obj7;
                bh1 bh1Var = (bh1) obj6;
                sv0 sv0Var = (sv0) obj4;
                w73 w73Var2 = (w73) obj3;
                k93 k93Var2 = (k93) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if (k93Var2.m6053T(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    Object objM6051Q = k93Var2.m6051Q();
                    if (objM6051Q == c0769up) {
                        objM6051Q = new v26(ef5Var, (byte) 3);
                        k93Var2.m6083l0(objM6051Q);
                    }
                    ob5 ob5VarM2470L = ds7.m2470L(ob5Var, (y73) objM6051Q);
                    s15 s15VarM9036c = qz0.m9036c(fv7.f10105j, true);
                    int iHashCode = Long.hashCode(k93Var2.f17470T);
                    n16 n16VarM6082l = k93Var2.m6082l();
                    ob5 ob5VarM11941P = C0863x8.m11941P(k93Var2, ob5VarM2470L);
                    ni1.f23866d.getClass();
                    k93Var2.m6071f0();
                    if (k93Var2.f17469S) {
                        k93Var2.m6080k(te4.f33812a0);
                    } else {
                        k93Var2.m6089o0();
                    }
                    tt4.m10372G(fv7.f10075F, k93Var2, s15VarM9036c);
                    tt4.m10372G(fv7.f10074E, k93Var2, n16VarM6082l);
                    tt4.m10372G(fv7.f10076G, k93Var2, Integer.valueOf(iHashCode));
                    tt4.m10369D(k93Var2);
                    tt4.m10372G(fv7.f10073D, k93Var2, ob5VarM11941P);
                    bh1Var.mo5o(k93Var2, 0);
                    sv0Var.m9932b(6, w73Var2, k93Var2);
                    k93Var2.m6090p(true);
                } else {
                    k93Var2.m6056W();
                }
                return dc9Var;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                ((Integer) obj2).getClass();
                zg6.m12966h((String) obj6, (String) obj7, (w73) obj4, (w73) obj3, (w73) obj5, (k93) obj, i15.m4828F(1));
                return dc9Var;
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                ((Integer) obj2).getClass();
                cp4.m2019b((String) obj6, (w73) obj7, (w73) obj4, (y73) obj3, (ai6) obj5, (k93) obj, i15.m4828F(1));
                return dc9Var;
            case 9:
                ((Integer) obj2).getClass();
                qu4.m8947c((String) obj6, (w73) obj7, (y73) obj4, (sh6) obj3, (id0) obj5, (k93) obj, i15.m4828F(1));
                return dc9Var;
            case 10:
                j39 j39Var2 = (j39) obj7;
                lh6 lh6Var = (lh6) obj6;
                xm6 xm6Var = (xm6) obj4;
                y73 y73Var = (y73) obj3;
                y73 y73Var2 = (y73) obj5;
                k93 k93Var3 = (k93) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                if (k93Var3.m6053T(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    boolean z = lh6Var != null && lh6Var.m6821a(j39Var2);
                    boolean zM12812k = z14.m12812k(xm6Var.f40605e, j39Var2.f15651a);
                    boolean z2 = !xm6Var.f40603c && xm6Var.f40605e == null;
                    boolean zM6070f = k93Var3.m6070f(y73Var) | k93Var3.m6074h(j39Var2);
                    Object objM6051Q2 = k93Var3.m6051Q();
                    if (zM6070f || objM6051Q2 == c0769up) {
                        objM6051Q2 = new f30(y73Var, j39Var2, (byte) 1);
                        k93Var3.m6083l0(objM6051Q2);
                    }
                    w73 w73Var3 = (w73) objM6051Q2;
                    if (y73Var2 == null) {
                        k93Var3.m6065c0(788793449);
                    } else {
                        k93Var3.m6065c0(788793450);
                        boolean zM6070f2 = k93Var3.m6070f(y73Var2) | k93Var3.m6074h(j39Var2);
                        Object objM6051Q3 = k93Var3.m6051Q();
                        if (zM6070f2 || objM6051Q3 == c0769up) {
                            objM6051Q3 = new f30(y73Var2, j39Var2, (byte) 2);
                            k93Var3.m6083l0(objM6051Q3);
                        }
                        w73Var = (w73) objM6051Q3;
                    }
                    k93Var3.m6090p(false);
                    yy4.m12751d(j39Var2, z, zM12812k, z2, w73Var3, w73Var, k93Var3, j39.f15649n);
                } else {
                    k93Var3.m6056W();
                }
                return dc9Var;
            case 11:
                k87 k87Var = (k87) obj7;
                gs1 gs1Var = (gs1) obj6;
                cs1 cs1Var = (cs1) obj4;
                ef5 ef5Var2 = (ef5) obj3;
                ef5 ef5Var3 = (ef5) obj5;
                byte[] bArr = (byte[]) obj;
                String str = (String) obj2;
                if (k87Var.f17425a && bArr != null) {
                    if (bArr.length != 0 && bArr.length <= 20971520) {
                        if (str != null) {
                            lowerCase = nl8.m7634G0(str, ';').toLowerCase(Locale.ROOT);
                            lowerCase.getClass();
                        } else {
                            lowerCase = null;
                        }
                        String str2 = lowerCase == null ? "" : lowerCase;
                        nl8.m7641c0(str2, "gif", true);
                        if (ul8.m10755S(nl8.m7639L0(nl8.m7634G0(str2, ';')).toString(), "image/gif", true) || (bArr.length >= 6 && r00.m9108q0(new String[]{"GIF87a", "GIF89a"}).contains(ul8.m10751O(Arrays.copyOf(bArr, 6))))) {
                            lowerCase = "image/gif";
                        }
                        if (xb1.m12051b0(j87.f15904a, lowerCase)) {
                            if (lowerCase == null) {
                                fr2.m3618q("Required value was null.");
                                return null;
                            }
                            b45Var = new b45(bArr, lowerCase);
                        }
                    }
                    if (b45Var == null) {
                        ((w73) ef5Var2.getValue()).mo240b();
                    } else {
                        k87Var.f17426b = b45Var;
                        gs1Var.m4265b(b45Var, cs1Var, new eg6(k87Var, ef5Var3, (byte) 22));
                    }
                }
                return dc9Var;
            case 12:
                m83 m83Var = (m83) obj6;
                y73 y73Var3 = (y73) obj4;
                y73 y73Var4 = (y73) obj3;
                y73 y73Var5 = (y73) obj5;
                wb4 wb4Var = (wb4) obj;
                b08 b08Var = (b08) obj2;
                wb4Var.getClass();
                ((w73) obj7).mo240b();
                if (wb4Var instanceof vb4) {
                    if (b08Var != null) {
                        bp4 bp4Var = b08Var.f1937a;
                        if (bp4Var.isEmpty()) {
                            j39Var = ((vb4) wb4Var).f36830b;
                            if (nl8.m7654p0(j39Var.f15651a)) {
                                zBooleanValue = false;
                            } else {
                                y73Var3.mo37c(j39Var);
                            }
                        } else {
                            m83Var.mo5o(bp4Var, Integer.valueOf(b08Var.f1938b));
                        }
                        zBooleanValue = true;
                    } else {
                        j39Var = ((vb4) wb4Var).f36830b;
                        if (nl8.m7654p0(j39Var.f15651a)) {
                            y73Var3.mo37c(j39Var);
                            zBooleanValue = true;
                        } else {
                            zBooleanValue = false;
                        }
                    }
                } else if (wb4Var instanceof rb4) {
                    zBooleanValue = ((Boolean) y73Var4.mo37c(((rb4) wb4Var).f30268b)).booleanValue();
                } else {
                    if (!(wb4Var instanceof ob4)) {
                        fr2.m3615n();
                        return null;
                    }
                    zBooleanValue = ((Boolean) y73Var5.mo37c(((ob4) wb4Var).f25141b)).booleanValue();
                }
                return Boolean.valueOf(zBooleanValue);
            case 13:
                w73 w73Var4 = (w73) obj7;
                w73 w73Var5 = (w73) obj6;
                w73 w73Var6 = (w73) obj4;
                w73 w73Var7 = (w73) obj3;
                w73 w73Var8 = (w73) obj5;
                k93 k93Var4 = (k93) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                if (k93Var4.m6053T(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                    z68.m12893b(0, 4, w73Var4, k93Var4, null, ec4.m2880a((dl8) cj8.f4479k0.getValue(), new Object[0], k93Var4), ec4.m2880a((dl8) cj8.f4453V.getValue(), new Object[0], k93Var4));
                    String strM2880a = ec4.m2880a((dl8) tk8.f34258S.getValue(), new Object[0], k93Var4);
                    String strM2880a2 = ec4.m2880a((dl8) gk8.f11395f0.getValue(), new Object[0], k93Var4);
                    pr3 pr3VarM8125e = du4.f6709g;
                    if (pr3VarM8125e == null) {
                        or3 or3Var = new or3("Filled.Storage", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                        int i = hi9.f12865a;
                        te8 te8Var = new te8(bc1.f2448b);
                        vk1 vk1Var = new vk1((byte) 14);
                        vk1Var.m11052F(2.0f, 20.0f);
                        vk1Var.m11048B(20.0f);
                        vk1Var.m11061O(-4.0f);
                        vk1Var.m11049C(2.0f, 16.0f);
                        vk1Var.m11061O(4.0f);
                        vk1Var.m11064w();
                        vk1Var.m11052F(4.0f, 17.0f);
                        vk1Var.m11048B(2.0f);
                        vk1Var.m11061O(2.0f);
                        vk1Var.m11049C(4.0f, 19.0f);
                        vk1Var.m11061O(-2.0f);
                        vk1Var.m11064w();
                        vk1Var.m11052F(2.0f, 4.0f);
                        vk1Var.m11061O(4.0f);
                        vk1Var.m11048B(20.0f);
                        vk1Var.m11049C(22.0f, 4.0f);
                        vk1Var.m11049C(2.0f, 4.0f);
                        vk1Var.m11064w();
                        vk1Var.m11052F(6.0f, 7.0f);
                        vk1Var.m11049C(4.0f, 7.0f);
                        vk1Var.m11049C(4.0f, 5.0f);
                        vk1Var.m11048B(2.0f);
                        vk1Var.m11061O(2.0f);
                        vk1Var.m11064w();
                        vk1Var.m11052F(2.0f, 14.0f);
                        vk1Var.m11048B(20.0f);
                        vk1Var.m11061O(-4.0f);
                        vk1Var.m11049C(2.0f, 10.0f);
                        vk1Var.m11061O(4.0f);
                        vk1Var.m11064w();
                        vk1Var.m11052F(4.0f, 11.0f);
                        vk1Var.m11048B(2.0f);
                        vk1Var.m11061O(2.0f);
                        vk1Var.m11049C(4.0f, 13.0f);
                        vk1Var.m11061O(-2.0f);
                        vk1Var.m11064w();
                        or3.m8122d(or3Var, (ArrayList) vk1Var.f37208i, te8Var);
                        pr3VarM8125e = or3Var.m8125e();
                        du4.f6709g = pr3VarM8125e;
                    }
                    z68.m12893b(0, 0, w73Var5, k93Var4, pr3VarM8125e, strM2880a, strM2880a2);
                    z68.m12893b(0, 0, w73Var6, k93Var4, bz4.m1394h(), ec4.m2880a((dl8) kk8.f18135E0.getValue(), new Object[0], k93Var4), ec4.m2880a((dl8) gk8.f11345E.getValue(), new Object[0], k93Var4));
                    z68.m12893b(0, 0, w73Var7, k93Var4, nv4.m7761t(), ec4.m2880a((dl8) kk8.f18181d0.getValue(), new Object[0], k93Var4), ec4.m2880a((dl8) tj8.f34091I.getValue(), new Object[0], k93Var4));
                    z68.m12893b(0, 4, w73Var8, k93Var4, null, ec4.m2880a((dl8) cj8.f4462c.getValue(), new Object[0], k93Var4), ec4.m2880a((dl8) gj8.f11217A.getValue(), new Object[0], k93Var4));
                } else {
                    k93Var4.m6056W();
                }
                return dc9Var;
            case 14:
                e65.m2776G((zo1) obj7, null, null, new d29((td1) obj4, (byte[]) obj, (g39) obj3, (String) obj2, (String) obj6, (ef5) obj5, null), 3);
                return dc9Var;
            case 15:
                c69 c69Var = (c69) obj7;
                ef5 ef5Var4 = (ef5) obj6;
                b69 b69Var = (b69) obj4;
                ef5 ef5Var5 = (ef5) obj3;
                ef5 ef5Var6 = (ef5) obj5;
                j39 j39Var3 = (j39) obj;
                y73 y73Var6 = (y73) obj2;
                j39Var3.getClass();
                y73Var6.getClass();
                if (!((d69) c69Var.f3779c.f32186i.getValue()).f5608a) {
                    ef5Var4.setValue(j39Var3);
                    m98 m98Var = new m98(b69Var, null, (byte) 12);
                    ib0 ib0Var = new ib0(y73Var6, ef5Var5, null, (byte) 4);
                    h19 h19Var = new h19(ef5Var6, (byte) 8);
                    mg8 mg8Var = c69Var.f3778b;
                    if (c69Var.f3780d && !c69Var.f3781e && c69Var.f3783g == null) {
                        if (nl8.m7654p0(j39Var3.f15651a)) {
                            mg8Var.m7181m(null, new d69(1, jd4.m5641b(mc4.f21663ea, new Object[0])));
                        } else {
                            long j = c69Var.f3782f;
                            mg8Var.m7181m(null, new d69(2, (String) null));
                            xf8 xf8VarM2776G = e65.m2776G(c69Var.f3777a, null, cp1.f4895j, new C0160e8(c69Var, j, h19Var, ib0Var, m98Var, j39Var3, (nn1) null), 1);
                            c69Var.f3783g = xf8VarM2776G;
                            xf8VarM2776G.start();
                        }
                    }
                }
                return dc9Var;
            default:
                ((Integer) obj2).getClass();
                l14.m6458e((b89) obj7, (y79) obj6, this.f7866m, this.f7867n, (ev2) obj5, (k93) obj, i15.m4828F(1));
                return dc9Var;
        }
    }

    public /* synthetic */ ek2(jv3 jv3Var, String str, w73 w73Var, ob5 ob5Var, w73 w73Var2, int i) {
        this.f7862i = (byte) 4;
        this.f7864k = jv3Var;
        this.f7865l = str;
        this.f7866m = w73Var;
        this.f7863j = ob5Var;
        this.f7867n = w73Var2;
    }

    public /* synthetic */ ek2(ob5 ob5Var, ef5 ef5Var, bh1 bh1Var, sv0 sv0Var, w73 w73Var) {
        this.f7862i = (byte) 6;
        this.f7863j = ob5Var;
        this.f7864k = ef5Var;
        this.f7865l = bh1Var;
        this.f7866m = sv0Var;
        this.f7867n = w73Var;
    }

    public /* synthetic */ ek2(se7 se7Var, y73 y73Var, ob5 ob5Var, eh6 eh6Var, bh1 bh1Var, int i) {
        this.f7862i = (byte) 3;
        this.f7864k = se7Var;
        this.f7865l = y73Var;
        this.f7863j = ob5Var;
        this.f7866m = eh6Var;
        this.f7867n = bh1Var;
    }

    public /* synthetic */ ek2(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, byte b) {
        this.f7862i = b;
        this.f7864k = obj;
        this.f7865l = obj2;
        this.f7866m = obj3;
        this.f7867n = obj4;
        this.f7863j = obj5;
    }

    public /* synthetic */ ek2(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, int i, byte b) {
        this.f7862i = b;
        this.f7864k = obj;
        this.f7865l = obj2;
        this.f7866m = obj3;
        this.f7867n = obj4;
        this.f7863j = obj5;
    }

    public /* synthetic */ ek2(String str, Object obj, i83 i83Var, Object obj2, Object obj3, int i, byte b) {
        this.f7862i = b;
        this.f7865l = str;
        this.f7864k = obj;
        this.f7866m = i83Var;
        this.f7867n = obj2;
        this.f7863j = obj3;
    }
}
