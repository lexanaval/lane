package p000;

import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class jy6 implements fx2 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f17007i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ Object f17008j;

    public /* synthetic */ jy6(Object obj, byte b) {
        this.f17007i = b;
        this.f17008j = obj;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: a */
    public final Object m5899a(t07 t07Var, nn1 nn1Var) {
        j57 j57Var;
        l57 l57Var;
        xf5 xf5Var;
        if (nn1Var instanceof j57) {
            j57Var = (j57) nn1Var;
            int i = j57Var.f15741p;
            if ((i & Integer.MIN_VALUE) != 0) {
                j57Var.f15741p = i - Integer.MIN_VALUE;
            } else {
                j57Var = new j57(this, nn1Var);
            }
        } else {
            j57Var = new j57(this, nn1Var);
        }
        Object obj = j57Var.f15739n;
        int i2 = j57Var.f15741p;
        if (i2 == 0) {
            yy4.m12769w(obj);
            l57Var = (l57) this.f17008j;
            xf5 xf5Var2 = l57Var.f19160f;
            j57Var.f15737l = xf5Var2;
            j57Var.f15738m = l57Var;
            j57Var.f15741p = 1;
            Object objMo11012f = xf5Var2.mo11012f(j57Var);
            ap1 ap1Var = ap1.f1423i;
            if (objMo11012f == ap1Var) {
                return ap1Var;
            }
            xf5Var = xf5Var2;
        } else {
            if (i2 != 1) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            l57Var = j57Var.f15738m;
            xf5Var = j57Var.f15737l;
            yy4.m12769w(obj);
        }
        try {
            xk7 xk7Var = l57.f19152m;
            l57Var.m6551h();
            return dc9.f5870a;
        } finally {
            xf5Var.mo11013g(null);
        }
    }

    @Override // p000.fx2
    /* JADX INFO: renamed from: j */
    public final Object mo104j(Object obj, nn1 nn1Var) {
        uh8 uh8Var;
        byte b = this.f17007i;
        dc9 dc9Var = dc9.f5870a;
        Object obj2 = this.f17008j;
        switch (b) {
            case 0:
                t07 t07Var = (t07) obj;
                ly6 ly6Var = (ly6) obj2;
                if (!z14.m12812k(ly6Var.f20563g, t07Var)) {
                    ly6Var.f20565i++;
                    ly6Var.f20563g = t07Var;
                    xf8 xf8Var = ly6Var.f20566j;
                    if (xf8Var != null) {
                        xf8Var.mo895i(null);
                    }
                    xf8 xf8Var2 = ly6Var.f20567k;
                    if (xf8Var2 != null) {
                        xf8Var2.mo895i(null);
                    }
                    ly6Var.f20566j = null;
                    ly6Var.f20567k = null;
                    ly6Var.f20568l = false;
                    ly6Var.f20569m.clear();
                    ly6Var.f20570n.clear();
                    mg8 mg8Var = ly6Var.f20561e;
                    lz6 lz6Var = new lz6();
                    mg8Var.getClass();
                    mg8Var.m7181m(null, lz6Var);
                    ly6Var.m7020c();
                }
                return dc9Var;
            case 1:
                t07 t07Var2 = (t07) obj;
                zz6 zz6Var = (zz6) obj2;
                xz6 xz6Var = zz6Var.f44148k;
                if (xz6Var != null && (!xz6Var.f41086a.equals(t07Var2))) {
                    zz6Var.m13194w();
                }
                return dc9Var;
            case 2:
                k47 k47Var = ((n47) obj2).f23245b;
                if (k47Var.f17300h != null && !z14.m12812k(k47Var.m6022b(), k47Var.f17300h)) {
                    k47Var.m6024d();
                }
                return dc9Var;
            case 3:
                return m5899a((t07) obj, nn1Var);
            case 4:
                t07 t07Var3 = (t07) obj;
                y57 y57Var = (y57) obj2;
                if (!z14.m12812k(t07Var3, y57Var.f41361j)) {
                    y57Var.m12443h(t07Var3);
                }
                return dc9Var;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                C0561p3 c0561p3 = (C0561p3) obj;
                if (c0561p3 != null) {
                    y57 y57Var2 = ((d67) obj2).f5587b;
                    mg8 mg8Var2 = y57Var2.f41359h;
                    if (z14.m12812k(y57Var2.f41361j, y57Var2.f41353b.f32186i.getValue()) && z14.m12812k(((z57) mg8Var2.getValue()).f42933c, c0561p3.f26708c)) {
                        y57Var2.f41364m = c0561p3.f26715j;
                        mg8Var2.m7181m(null, z57.m12890a((z57) mg8Var2.getValue(), false, false, null, c0561p3.f26706a, c0561p3.f26709d, y57Var2.f41364m > ((Number) y57Var2.f41358g.mo240b()).longValue(), null, null, null, 0, null, null, false, false, null, null, false, false, false, false, 1048519));
                    }
                }
                return dc9Var;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                t07 t07Var4 = (t07) obj;
                u67 u67Var = (u67) obj2;
                if (!z14.m12812k(u67Var.f35200i, t07Var4)) {
                    u67Var.f35200i = t07Var4;
                    u67Var.f35201j = true;
                    u67Var.m10631b();
                }
                return dc9Var;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                ((l77) obj2).f19271b.m4903e();
                return dc9Var;
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                x77 x77Var = ((b87) obj2).f2272b;
                if (!x77Var.f39919v && x77Var.m11924l() && x77Var.f39918u) {
                    x77Var.m11923k();
                }
                return dc9Var;
            case 9:
                Map map = (Map) obj;
                qw3 qw3Var = (qw3) obj2;
                mg8 mg8Var3 = qw3Var.f29441b;
                Object value = mg8Var3.getValue();
                r97 r97Var = value instanceof r97 ? (r97) value : null;
                if (r97Var != null) {
                    m77 m77Var = r97Var.f30182a;
                    if (qw3Var.f29444e && z14.m12812k(m77Var.f20972a, (String) qw3Var.f29461v)) {
                        r97 r97VarM9215a = r97.m9215a(r97Var, null, false, (v27) map.get(m77Var.f20972a), false, null, 27);
                        mg8Var3.getClass();
                        mg8Var3.m7181m(null, r97VarM9215a);
                    }
                }
                return dc9Var;
            case 10:
                mi7 mi7Var = ((oi7) obj2).f25506b;
                ki7 ki7Var = mi7Var.f22284i;
                if (ki7Var != null && !z14.m12812k(mi7Var.m7193b(), ki7Var)) {
                    mi7Var.m7196e();
                }
                return dc9Var;
            case 11:
                Object objM8480g = ((C0585pr) obj2).m8480g(nn1Var, new Float(bi0.f2675a.mo1146a(((uh0) obj).f35658c)));
                return objM8480g == ap1.f1423i ? objM8480g : dc9Var;
            case 12:
                uj7 uj7Var = (uj7) obj;
                g98 g98Var = (g98) obj2;
                if (!z14.m12812k(g98Var.f10739c, uj7Var)) {
                    g98Var.f10739c = uj7Var;
                    g98Var.m3983a();
                }
                return dc9Var;
            case 13:
                xh8 xh8Var = ((ai8) obj2).f873d;
                if (!xh8Var.f40338u && (uh8Var = xh8Var.f40327j) != null && !uh8Var.equals(xh8Var.m12172h())) {
                    xh8Var.m12168d();
                }
                return dc9Var;
            case 14:
                ((ot8) obj2).f26239U.setValue(Boolean.FALSE);
                return dc9Var;
            case 15:
                ((r39) obj2).m9199m();
                return dc9Var;
            default:
                ((op9) obj2).m8110A();
                return dc9Var;
        }
    }
}
