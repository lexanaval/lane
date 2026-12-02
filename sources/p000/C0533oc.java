package p000;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;

/* JADX INFO: renamed from: oc */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0533oc implements w73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f25168i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ Object f25169j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ Object f25170k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ Object f25171l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ Object f25172m;

    public /* synthetic */ C0533oc(ef5 ef5Var, pd4 pd4Var, ef5 ef5Var2, ef5 ef5Var3) {
        this.f25168i = (byte) 28;
        this.f25170k = ef5Var;
        this.f25169j = pd4Var;
        this.f25171l = ef5Var2;
        this.f25172m = ef5Var3;
    }

    /* JADX WARN: Code duplicated, block: B:278:0x0724  */
    /* JADX WARN: Code duplicated, block: B:280:0x0727  */
    /* JADX WARN: Code duplicated, block: B:79:0x021b  */
    /* JADX WARN: Code duplicated, block: B:81:0x021e  */
    @Override // p000.w73
    /* JADX INFO: renamed from: b */
    public final Object mo240b() {
        Integer numValueOf;
        ls0 ls0Var;
        cj0 cj0Var;
        String str;
        Object value;
        Comparable comparable;
        Integer numValueOf2;
        int iIntValue = -1;
        int i = 0;
        str = null;
        String str2 = null;
        switch (this.f25168i) {
            case 0:
                C0943ze c0943ze = (C0943ze) this.f25169j;
                ef5 ef5Var = (ef5) this.f25170k;
                j39 j39Var = (j39) this.f25171l;
                m83 m83Var = (m83) this.f25172m;
                ef5Var.setValue(null);
                for (j39 j39Var2 : c0943ze.f43205c) {
                    if (z14.m12812k(j39Var2.f15652b, j39Var.f15652b) && z14.m12812k(j39Var2.f15651a, j39Var.f15651a)) {
                        iIntValue = i;
                        numValueOf = iIntValue >= 0 ? Integer.valueOf(iIntValue) : null;
                        if (numValueOf != null) {
                            m83Var.mo5o(Integer.valueOf(numValueOf.intValue()), Boolean.FALSE);
                        }
                        return dc9.f5870a;
                    }
                    i++;
                }
                if (iIntValue >= 0) {
                }
                if (numValueOf != null) {
                    m83Var.mo5o(Integer.valueOf(numValueOf.intValue()), Boolean.FALSE);
                }
                return dc9.f5870a;
            case 1:
                ChoreographerFrameCallbackC0539oi choreographerFrameCallbackC0539oi = (ChoreographerFrameCallbackC0539oi) this.f25169j;
                xj7 xj7Var = (xj7) this.f25170k;
                xj7 xj7Var2 = (xj7) this.f25171l;
                xj7 xj7Var3 = (xj7) this.f25172m;
                boolean z = xj7Var.f40405i;
                boolean z2 = xj7Var2.f40405i;
                boolean z3 = xj7Var3.f40405i;
                choreographerFrameCallbackC0539oi.f25407E = false;
                if (!choreographerFrameCallbackC0539oi.f25403A) {
                    if (z3) {
                        choreographerFrameCallbackC0539oi.m8028n(false);
                        choreographerFrameCallbackC0539oi.f25423k.mo240b();
                    } else {
                        if (z && !choreographerFrameCallbackC0539oi.f25409G) {
                            choreographerFrameCallbackC0539oi.f25409G = true;
                            choreographerFrameCallbackC0539oi.m8015a();
                            choreographerFrameCallbackC0539oi.f25424l.mo240b();
                        }
                        if (!z || z2 || choreographerFrameCallbackC0539oi.f25408F || choreographerFrameCallbackC0539oi.f25429q.m8431a()) {
                            choreographerFrameCallbackC0539oi.m8024j();
                        } else {
                            choreographerFrameCallbackC0539oi.f25410H = 0L;
                            choreographerFrameCallbackC0539oi.m8032r(false);
                        }
                    }
                }
                return dc9.f5870a;
            case 2:
                ((r82) this.f25169j).m9208i((w73) this.f25170k, (o82) this.f25171l, (ce4) this.f25172m);
                return dc9.f5870a;
            case 3:
                e65.m2776G((zo1) this.f25169j, null, null, new C0314ie((m83) this.f25172m, this.f25171l, (ef5) this.f25170k, (nn1) null), 3);
                return dc9.f5870a;
            case 4:
                e10 e10Var = (e10) this.f25169j;
                m83 m83Var2 = (m83) this.f25172m;
                kz2 kz2Var = (kz2) this.f25171l;
                ef5 ef5Var2 = (ef5) this.f25170k;
                if (e10Var.f7003c || e10Var.f7005e != null) {
                    m83Var2.mo5o((String) ef5Var2.getValue(), Boolean.TRUE);
                }
                kz2.m6429a(kz2Var);
                return dc9.f5870a;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                w73 w73Var = (w73) this.f25169j;
                w73 w73Var2 = (w73) this.f25171l;
                ef5 ef5Var3 = (ef5) this.f25170k;
                ef5 ef5Var4 = (ef5) this.f25172m;
                w73Var.mo240b();
                w73Var2.mo240b();
                ef5Var3.setValue(null);
                ef5Var4.setValue(new Object());
                return dc9.f5870a;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                y73 y73Var = (y73) this.f25169j;
                pq7 pq7Var = (pq7) this.f25171l;
                ef5 ef5Var5 = (ef5) this.f25170k;
                ef5 ef5Var6 = (ef5) this.f25172m;
                float f = i60.f13818b;
                ef5Var5.setValue(null);
                try {
                    y73Var.mo37c(pq7Var.f27693a);
                    break;
                } catch (CancellationException e) {
                    throw e;
                } catch (Exception unused) {
                    ef5Var6.setValue(jd4.m5641b(mc4.f21656e3, new Object[0]));
                    ef5Var5.setValue(new Object());
                }
                return dc9.f5870a;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                ((y73) this.f25169j).mo37c(new C0053bc((r90) this.f25170k, (m83) this.f25172m, (db0) this.f25171l, (byte) 9));
                return dc9.f5870a;
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                r90 r90Var = (r90) this.f25169j;
                r90 r90Var2 = (r90) this.f25170k;
                m83 m83Var3 = (m83) this.f25172m;
                db0 db0Var = (db0) this.f25171l;
                if (r90Var != r90Var2) {
                    m83Var3.mo5o(db0Var, r90Var);
                }
                return dc9.f5870a;
            case 9:
                ((y73) this.f25169j).mo37c(new C0053bc((mc5) this.f25170k, (s90) this.f25171l, (y73) this.f25172m, (byte) 10));
                return dc9.f5870a;
            case 10:
                cm0 cm0Var = (cm0) this.f25169j;
                un0 un0Var = (un0) this.f25170k;
                y73 y73Var2 = (y73) this.f25171l;
                String str3 = (String) this.f25172m;
                lo0 lo0Var = cm0Var.f4636a;
                ro0 ro0Var = lo0Var.f20109d;
                qn0 qn0Var = un0Var.f35913d;
                mg8 mg8Var = qn0Var.f29045l;
                cm0 cm0Var2 = ((rn0) mg8Var.getValue()).f30792p;
                if (cm0Var2 != null && qn0Var.f29049p && z14.m12812k(qn0Var.f29047n, qn0Var.f29035b.f32186i.getValue())) {
                    qn0Var.f29024E = true;
                    do {
                        value = mg8Var.getValue();
                    } while (!mg8Var.m7179k(value, rn0.m9332a((rn0) value, 0L, null, null, null, null, null, null, false, false, false, false, null, null, null, cm0.m1815a(cm0Var2, null, null, null, null, 127), 32767)));
                }
                String str4 = lo0Var.f20106a;
                String strM4634g = ho0.m4634g(ro0Var.f30851e);
                int i2 = lo0Var.f20110e;
                int i3 = ro0Var.f30853g;
                fj0 fj0Var = cm0Var.f4638c;
                String str5 = (fj0Var == null || (cj0Var = fj0Var.f9497g) == null || (str = cj0Var.f4382e) == null) ? str3 : str;
                if (fj0Var != null && (ls0Var = fj0Var.f9498h) != null) {
                    str2 = ls0Var.f20316m;
                }
                y73Var2.mo37c(new rr0(i2, i3, str4, strM4634g, str5, str2));
                return dc9.f5870a;
            case 11:
                v11 v11Var = (v11) this.f25169j;
                y73 y73Var3 = (y73) this.f25170k;
                y73 y73Var4 = (y73) this.f25171l;
                w73 w73Var3 = (w73) this.f25172m;
                if (!v11Var.f36394k) {
                    v11Var.m10866a();
                }
                w11 w11Var = (w11) v11Var.f36392i.f32186i.getValue();
                if (!w11Var.f37934i) {
                    y73Var3.mo37c(w11Var.f37929d);
                }
                if (w11Var.f37934i || !w11Var.f37932g) {
                    w73Var3.mo240b();
                } else {
                    y73Var4.mo37c(w11Var.f37928c);
                }
                return dc9.f5870a;
            case 12:
                e65.m2776G((zo1) this.f25169j, null, null, new x42((c82) this.f25171l, (y73) this.f25172m, (ef5) this.f25170k, (nn1) null, (byte) 0), 3);
                return dc9.f5870a;
            case 13:
                gs1 gs1Var = (gs1) this.f25169j;
                hm2 hm2Var = (hm2) this.f25170k;
                y73 y73Var5 = (y73) this.f25171l;
                w73 w73Var4 = (w73) this.f25172m;
                if (gs1Var.f11704b.f32186i.getValue() == null) {
                    jk4 jk4Var = ((fm2) hm2Var.f13004c.f32186i.getValue()).f9588g;
                    hm2Var.f13003b.m2050f();
                    if (jk4Var != null) {
                        y73Var5.mo37c(jk4Var);
                    } else {
                        w73Var4.mo240b();
                    }
                }
                return dc9.f5870a;
            case 14:
                lq2.m6931c((qe8) this.f25169j, (kz2) this.f25170k, (w73) this.f25171l, (w73) this.f25172m, false);
                return dc9.f5870a;
            case 15:
                yi4 yi4Var = (yi4) this.f25169j;
                ef5 ef5Var7 = (ef5) this.f25170k;
                ef5 ef5Var8 = (ef5) this.f25171l;
                ef5 ef5Var9 = (ef5) this.f25172m;
                Set set = xi3.f40358b;
                hj3 hj3Var = (hj3) ef5Var7.getValue();
                ri4 ri4VarM12646j = yi4Var.m12646j();
                vg3 vg3Var = (vg3) ef5Var8.getValue();
                yu2 yu2Var = new yu2(d48.m2226G0(new zu2(new q00(ri4VarM12646j.f30566l, (byte) 1), true, new ks1(ri4VarM12646j.f30568n - ((Number) ef5Var9.getValue()).floatValue(), ri4VarM12646j, (byte) 3)), new mi3(vg3Var, (byte) 1)));
                if (yu2Var.hasNext()) {
                    comparable = (Comparable) yu2Var.next();
                    while (yu2Var.hasNext()) {
                        Comparable comparable2 = (Comparable) yu2Var.next();
                        if (comparable.compareTo(comparable2) < 0) {
                            comparable = comparable2;
                        }
                    }
                } else {
                    comparable = null;
                }
                Integer num = (Integer) comparable;
                iIntValue = num != null ? num.intValue() : -1;
                int iM12644h = yi4Var.m12644h();
                int iM12645i = yi4Var.m12645i();
                boolean zMo2590a = yi4Var.f41921j.mo2590a();
                int size = (vg3Var.f37017a.size() - iIntValue) - 1;
                int i4 = size < 0 ? 0 : size;
                oe9 oe9Var = hj3Var.f12894a;
                boolean z4 = hj3Var.f12901h;
                boolean z5 = hj3Var.f12900g;
                String str6 = oe9Var != null ? oe9Var.f25271j : null;
                boolean z6 = (str6 == null || nl8.m7654p0(str6) || z5 || z4 || hj3Var.f12904k || hj3Var.m4571b() || hj3Var.f12905l != null || hj3Var.f12907n != null) ? false : true;
                oe9 oe9Var2 = hj3Var.f12894a;
                String str7 = oe9Var2 != null ? oe9Var2.f25264c : null;
                if (str7 == null) {
                    str7 = "";
                }
                return new nh3(iM12644h, iM12645i, zMo2590a, i4, z6, str7, oe9Var2 != null ? oe9Var2.f25271j : null, xi3.m12191m(ri4VarM12646j, vg3Var), z5 || z4);
            case 16:
                Float f2 = (Float) this.f25169j;
                by3 by3Var = (by3) this.f25170k;
                Float f3 = (Float) this.f25171l;
                ay3 ay3Var = (ay3) this.f25172m;
                if (!f2.equals(by3Var.f3433i) || !f3.equals(by3Var.f3434j)) {
                    by3Var.f3433i = f2;
                    by3Var.f3434j = f3;
                    by3Var.f3436l = new rq8(ay3Var, kg3.f17821B, f2, f3, null);
                    by3Var.f3440p.f5263b.setValue(Boolean.TRUE);
                    by3Var.f3437m = false;
                    by3Var.f3438n = true;
                }
                return dc9.f5870a;
            case 17:
                aw3 aw3Var = (aw3) this.f25169j;
                hu3 hu3Var = (hu3) this.f25171l;
                ef5 ef5Var10 = (ef5) this.f25170k;
                ef5 ef5Var11 = (ef5) this.f25172m;
                if (((pv3) ef5Var10.getValue()).f27939u != null) {
                    ef5Var11.setValue(Boolean.TRUE);
                    aw3Var.m655C();
                } else {
                    hu3Var.m4714y((pv3) ef5Var10.getValue());
                }
                return dc9.f5870a;
            case 18:
                zj7 zj7Var = (zj7) this.f25169j;
                rt6 rt6Var = (rt6) this.f25171l;
                ef5 ef5Var12 = (ef5) this.f25170k;
                ef5 ef5Var13 = (ef5) this.f25172m;
                fp8 fp8Var = (fp8) rt6Var;
                if (zj7Var.f43474i > fp8Var.mo184b() * 48.0f) {
                    int i5 = zg6.f43368d;
                    w73 w73Var5 = (w73) ef5Var12.getValue();
                    if (w73Var5 != null) {
                        w73Var5.mo240b();
                    }
                } else if (zj7Var.f43474i < (-(fp8Var.mo184b() * 24.0f))) {
                    int i6 = zg6.f43368d;
                    ((w73) ef5Var13.getValue()).mo240b();
                }
                return dc9.f5870a;
            case 19:
                jo5 jo5Var = (jo5) this.f25169j;
                nk6 nk6Var = (nk6) this.f25171l;
                ef5 ef5Var14 = (ef5) this.f25170k;
                ef5 ef5Var15 = (ef5) this.f25172m;
                ef5Var14.setValue(Boolean.TRUE);
                jo5Var.m5775t(nk6Var.f23997a);
                ((w73) ef5Var15.getValue()).mo240b();
                return dc9.f5870a;
            case 20:
                ms6 ms6Var = (ms6) this.f25169j;
                l86 l86Var = (l86) this.f25171l;
                r96 r96Var = (r96) this.f25172m;
                ((ef5) this.f25170k).setValue(null);
                ms6Var.f22710c.m3626a();
                int iOrdinal = jt4.m5872t(((fs6) ms6Var.f22716i.f32186i.getValue()).f9924b, (sa6) l86Var.f19399y.f32186i.getValue(), r96Var).ordinal();
                if (iOrdinal == 0) {
                    ms6Var.m7325t(false);
                } else {
                    if (iOrdinal != 1 && iOrdinal != 2) {
                        fr2.m3615n();
                        return null;
                    }
                    l86Var.m6667x0();
                }
                return dc9.f5870a;
            case 21:
                fs6 fs6Var = (fs6) this.f25169j;
                ef5 ef5Var16 = (ef5) this.f25170k;
                j39 j39Var3 = (j39) this.f25171l;
                m83 m83Var4 = (m83) this.f25172m;
                ef5Var16.setValue(null);
                for (j39 j39Var4 : fs6Var.f9924b) {
                    if (z14.m12812k(j39Var4.f15652b, j39Var3.f15652b) && z14.m12812k(j39Var4.f15651a, j39Var3.f15651a)) {
                        iIntValue = i;
                        numValueOf2 = iIntValue >= 0 ? Integer.valueOf(iIntValue) : null;
                        if (numValueOf2 != null) {
                            m83Var4.mo5o(Integer.valueOf(numValueOf2.intValue()), Boolean.FALSE);
                        }
                        return dc9.f5870a;
                    }
                    i++;
                }
                if (iIntValue >= 0) {
                }
                if (numValueOf2 != null) {
                    m83Var4.mo5o(Integer.valueOf(numValueOf2.intValue()), Boolean.FALSE);
                }
                return dc9.f5870a;
            case 22:
                kz2 kz2Var2 = (kz2) this.f25169j;
                w73 w73Var6 = (w73) this.f25171l;
                w73 w73Var7 = (w73) this.f25172m;
                ef5 ef5Var17 = (ef5) this.f25170k;
                kz2.m6429a(kz2Var2);
                if (((rq6) ef5Var17.getValue()).f31008a) {
                    w73Var6.mo240b();
                } else {
                    w73Var7.mo240b();
                }
                return dc9.f5870a;
            case 23:
                y73 y73Var6 = (y73) this.f25169j;
                vv8 vv8Var = (vv8) this.f25170k;
                qe8 qe8Var = (qe8) this.f25171l;
                w73 w73Var8 = (w73) this.f25172m;
                y73Var6.mo37c(vv8Var.m11142b().f37527k.toString());
                if (qe8Var != null) {
                    ((u32) qe8Var).m10600a();
                }
                w73Var8.mo240b();
                return dc9.f5870a;
            case 24:
                z57 z57Var = (z57) this.f25169j;
                bz0 bz0Var = (bz0) this.f25171l;
                ef5 ef5Var18 = (ef5) this.f25170k;
                y73 y73Var7 = (y73) this.f25172m;
                eh0 eh0Var = eh0.f7672m;
                List list = (List) ef5Var18.getValue();
                ArrayList arrayList = new ArrayList(yb1.m12566V(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(v15.m10903n(((bc1) it.next()).f2457a));
                }
                bz0Var.m1383c(true, new my6(y73Var7, new ch0(eh0Var, arrayList, z57Var.f42937g.f4275c), (byte) 6));
                return dc9.f5870a;
            case 25:
                bz0 bz0Var2 = (bz0) this.f25169j;
                y73 y73Var8 = (y73) this.f25171l;
                g08 g08Var = (g08) this.f25172m;
                if (bz0Var2.m1383c(true, new pp6((ef5) this.f25170k, (byte) 24))) {
                    y73Var8.mo37c(g08Var);
                }
                return dc9.f5870a;
            case 26:
                c98 c98Var = (c98) this.f25169j;
                zo1 zo1Var = (zo1) this.f25170k;
                C0585pr c0585pr = (C0585pr) this.f25171l;
                w73 w73Var9 = (w73) this.f25172m;
                if (c98Var.m1635c() == d98.f5743j && c98Var.f3937e.m10299c().m4810c(d98.f5744k)) {
                    e65.m2776G(zo1Var, null, null, new pc4(c98Var, null, (byte) 5), 3);
                    e65.m2776G(zo1Var, null, null, new w05(c0585pr, null, (byte) 22), 3);
                } else {
                    e65.m2776G(zo1Var, null, null, new pc4(c98Var, null, (byte) 6), 3).mo878S(new fb5(c98Var, w73Var9, (byte) 1));
                }
                return dc9.f5870a;
            case 27:
                zz6 zz6Var = (zz6) this.f25169j;
                ef5 ef5Var19 = (ef5) this.f25170k;
                Map map = (Map) this.f25171l;
                iy5 iy5Var = (iy5) this.f25172m;
                qz6 qz6Var = (qz6) ef5Var19.getValue();
                if (qz6Var != null) {
                }
                ef5Var19.setValue(null);
                iy5Var.m5329i(iy5Var.m5328h() + 1);
                zz6Var.m13188A();
                return dc9.f5870a;
            case 28:
                dc9 dc9Var = dc9.f5870a;
                ef5 ef5Var20 = (ef5) this.f25170k;
                pd4 pd4Var = (pd4) this.f25169j;
                ef5 ef5Var21 = (ef5) this.f25171l;
                ef5 ef5Var22 = (ef5) this.f25172m;
                String str8 = pd4Var.f27138a;
                pd4 pd4Var2 = (pd4) ef5Var21.getValue();
                if (z14.m12812k(pd4Var2 != null ? pd4Var2.f27138a : null, str8)) {
                    ef5Var21.setValue(null);
                }
                pd4 pd4Var3 = ((d39) ef5Var22.getValue()).f5442F;
                if (z14.m12812k(pd4Var3 != null ? pd4Var3.f27138a : null, str8)) {
                    ((q19) ef5Var20.getValue()).mo1505f();
                }
                return dc9Var;
            default:
                w73 w73Var10 = (w73) this.f25169j;
                pd4 pd4Var4 = (pd4) this.f25171l;
                ef5 ef5Var23 = (ef5) this.f25170k;
                ef5 ef5Var24 = (ef5) this.f25172m;
                String str9 = pd4Var4.f27138a;
                pd4 pd4Var5 = (pd4) ef5Var23.getValue();
                if (z14.m12812k(pd4Var5 != null ? pd4Var5.f27138a : null, str9)) {
                    ef5Var23.setValue(null);
                }
                pd4 pd4Var6 = ((d39) ef5Var24.getValue()).f5442F;
                if (z14.m12812k(pd4Var6 != null ? pd4Var6.f27138a : null, str9)) {
                    w73Var10.mo240b();
                }
                return dc9.f5870a;
        }
    }

    public /* synthetic */ C0533oc(Object obj, r90 r90Var, m83 m83Var, db0 db0Var, byte b) {
        this.f25168i = b;
        this.f25169j = obj;
        this.f25170k = r90Var;
        this.f25172m = m83Var;
        this.f25171l = db0Var;
    }

    public /* synthetic */ C0533oc(Object obj, m83 m83Var, Object obj2, ef5 ef5Var, byte b) {
        this.f25168i = b;
        this.f25169j = obj;
        this.f25172m = m83Var;
        this.f25171l = obj2;
        this.f25170k = ef5Var;
    }

    public /* synthetic */ C0533oc(Object obj, Object obj2, ef5 ef5Var, Object obj3, byte b) {
        this.f25168i = b;
        this.f25169j = obj;
        this.f25171l = obj2;
        this.f25170k = ef5Var;
        this.f25172m = obj3;
    }

    public /* synthetic */ C0533oc(Object obj, Object obj2, Object obj3, ef5 ef5Var, byte b) {
        this.f25168i = b;
        this.f25169j = obj;
        this.f25171l = obj2;
        this.f25172m = obj3;
        this.f25170k = ef5Var;
    }

    public /* synthetic */ C0533oc(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.f25168i = b;
        this.f25169j = obj;
        this.f25170k = obj2;
        this.f25171l = obj3;
        this.f25172m = obj4;
    }
}
