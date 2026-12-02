package p000;

import android.graphics.Typeface;
import android.text.Spannable;
import androidx.compose.p002ui.input.pointer.PointerInputEventHandler;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class t87 implements n83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f33543i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ Object f33544j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ Object f33545k;

    public /* synthetic */ t87(Object obj, Object obj2, byte b) {
        this.f33543i = b;
        this.f33544j = obj;
        this.f33545k = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:113:0x0415  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v2, types: [boolean, byte] */
    /* JADX WARN: Type inference failed for: r12v3 */
    @Override // p000.n83
    /* JADX INFO: renamed from: g */
    public final Object mo25g(Object obj, Object obj2, Object obj3) {
        ?? r12;
        Object objM7218f;
        boolean z;
        ev2 ev2VarM11780Q;
        boolean z2;
        boolean z3;
        Typeface typeface;
        boolean z4;
        String strM5641b;
        pr3 pr3VarM8957m;
        long jM5801h;
        byte b = this.f33543i;
        dc4 dc4Var = te4.f33812a0;
        Object obj4 = ti1.f33974a;
        lb5 lb5Var = lb5.f19503i;
        dc9 dc9Var = dc9.f5870a;
        Object obj5 = this.f33545k;
        Object obj6 = this.f33544j;
        switch (b) {
            case 0:
                String str = (String) obj6;
                hy5 hy5Var = (hy5) obj5;
                InterfaceC0883xs interfaceC0883xs = (InterfaceC0883xs) obj;
                k93 k93Var = (k93) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                interfaceC0883xs.getClass();
                if ((iIntValue & 6) == 0) {
                    iIntValue |= (iIntValue & 8) == 0 ? k93Var.m6070f(interfaceC0883xs) : k93Var.m6074h(interfaceC0883xs) ? 4 : 2;
                }
                if (k93Var.m6053T(iIntValue & 1, (iIntValue & 19) != 18)) {
                    b89 b89VarMo2450a = interfaceC0883xs.mo2450a();
                    l99 l99Var = kg3.f17821B;
                    boolean zM963h = b89VarMo2450a.m963h();
                    iv0 iv0Var = b89VarMo2450a.f2274a;
                    if (zM963h) {
                        r12 = 0;
                        objM7218f = ml1.m7218f(k93Var, 1666827533, false, iv0Var);
                    } else {
                        k93Var.m6065c0(1666573488);
                        boolean zM6070f = k93Var.m6070f(b89VarMo2450a);
                        objM7218f = k93Var.m6051Q();
                        if (zM6070f || objM7218f == obj4) {
                            nd8 nd8VarM4155c = gm7.m4155c();
                            y73 y73VarMo1705e = nd8VarM4155c != null ? nd8VarM4155c.mo1705e() : null;
                            nd8 nd8VarM4156d = gm7.m4156d(nd8VarM4155c);
                            try {
                                Object objMo5295h1 = iv0Var.mo5295h1();
                                gm7.m4158f(nd8VarM4155c, nd8VarM4156d, y73VarMo1705e);
                                k93Var.m6083l0(objMo5295h1);
                                objM7218f = objMo5295h1;
                            } catch (Throwable th) {
                                gm7.m4158f(nd8VarM4155c, nd8VarM4156d, y73VarMo1705e);
                                throw th;
                            }
                        }
                        r12 = 0;
                        k93Var.m6090p(false);
                    }
                    ep2 ep2Var = (ep2) objM7218f;
                    k93Var.m6065c0(1487183016);
                    ep2 ep2Var2 = ep2.f8159i;
                    float f = ep2Var == ep2Var2 ? 0.0f : 1.0f;
                    k93Var.m6090p(r12);
                    Float fValueOf = Float.valueOf(f);
                    boolean zM6070f2 = k93Var.m6070f(b89VarMo2450a);
                    Object objM6051Q = k93Var.m6051Q();
                    if (zM6070f2 || objM6051Q == obj4) {
                        objM6051Q = ae8.m271b(new v87(b89VarMo2450a, r12));
                        k93Var.m6083l0(objM6051Q);
                    }
                    ep2 ep2Var3 = (ep2) ((jg8) objM6051Q).getValue();
                    k93Var.m6065c0(1487183016);
                    float f2 = ep2Var3 == ep2Var2 ? 0.0f : 1.0f;
                    k93Var.m6090p(r12);
                    Float fValueOf2 = Float.valueOf(f2);
                    boolean zM6070f3 = k93Var.m6070f(b89VarMo2450a);
                    Object objM6051Q2 = k93Var.m6051Q();
                    if (zM6070f3 || objM6051Q2 == obj4) {
                        objM6051Q2 = ae8.m271b(new v87(b89VarMo2450a, (byte) 1));
                        k93Var.m6083l0(objM6051Q2);
                    }
                    w79 w79Var = (w79) ((jg8) objM6051Q2).getValue();
                    w79Var.getClass();
                    k93Var.m6065c0(-686734982);
                    if (w79Var.mo6383d() == ep2.f8160j) {
                        ev2VarM11780Q = x11.m11775L(0.85f, 400.0f, null, 4);
                        z = false;
                    } else {
                        z = false;
                        ev2VarM11780Q = x11.m11780Q(150, 0, null, 6);
                    }
                    ev2 ev2Var = ev2VarM11780Q;
                    k93Var.m6090p(z);
                    y79 y79VarM6468p = l14.m6468p(b89VarMo2450a, fValueOf, fValueOf2, ev2Var, l99Var, k93Var, 196608);
                    Object objM6051Q3 = k93Var.m6051Q();
                    if (objM6051Q3 == obj4) {
                        objM6051Q3 = new hx4(hy5Var, (byte) 1);
                        k93Var.m6083l0(objM6051Q3);
                    }
                    w73 w73Var = (w73) objM6051Q3;
                    boolean zM6070f4 = k93Var.m6070f(y79VarM6468p);
                    Object objM6051Q4 = k93Var.m6051Q();
                    if (zM6070f4 || objM6051Q4 == obj4) {
                        objM6051Q4 = new eg6(y79VarM6468p, hy5Var, (byte) 24);
                        k93Var.m6083l0(objM6051Q4);
                    }
                    s85.m9655b(str, w73Var, z14.m12788B(lb5Var, (y73) objM6051Q4), k93Var, 48);
                } else {
                    k93Var.m6056W();
                }
                return dc9Var;
            case 1:
                lh7 lh7Var = (lh7) obj6;
                w73 w73Var2 = (w73) obj5;
                k93 k93Var2 = (k93) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((InterfaceC0883xs) obj).getClass();
                if (k93Var2.m6053T(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    ob5 ob5VarM7530Q = ni0.m7530Q(ds7.m2498q(e72.m2814h(ob8.m7966j(lb5Var, 48.0f, 0.0f, 2), ot7.m8136b(24.0f)), !lh7Var.f19771c, null, new tr7(0), w73Var2, 10), 12.0f, 8.0f);
                    cu7 cu7VarM628a = au7.m628a(new C0964zz(8.0f, true, new fr2((byte) 3)), fv7.f10115t, k93Var2, 54);
                    int iHashCode = Long.hashCode(k93Var2.f17470T);
                    n16 n16VarM6082l = k93Var2.m6082l();
                    ob5 ob5VarM11941P = C0863x8.m11941P(k93Var2, ob5VarM7530Q);
                    ni1.f23866d.getClass();
                    k93Var2.m6071f0();
                    if (k93Var2.f17469S) {
                        k93Var2.m6080k(dc4Var);
                    } else {
                        k93Var2.m6089o0();
                    }
                    tt4.m10372G(fv7.f10075F, k93Var2, cu7VarM628a);
                    tt4.m10372G(fv7.f10074E, k93Var2, n16VarM6082l);
                    tt4.m10372G(fv7.f10076G, k93Var2, Integer.valueOf(iHashCode));
                    tt4.m10369D(k93Var2);
                    tt4.m10372G(fv7.f10073D, k93Var2, ob5VarM11941P);
                    long jM1005c = bc1.m1005c(lh7Var.f19771c ? 0.45f : 1.0f, bc1.f2451e);
                    lq3.m6935a(du4.m2532C(), null, ob8.m7970n(lb5Var, 20.0f), jM1005c, k93Var2, 432, 0);
                    pw8.m8565b(ec4.m2880a((dl8) ok8.f25728E.getValue(), new Object[0], k93Var2), null, jM1005c, qu4.m8959o(15), null, null, cp4.m1997D(k93Var2), 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var2, 24576, 0, 261994);
                    k93Var2.m6090p(true);
                } else {
                    k93Var2.m6056W();
                }
                return dc9Var;
            case 2:
                ni7 ni7Var = (ni7) obj6;
                oi7 oi7Var = (oi7) obj5;
                k93 k93Var3 = (k93) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                ((pg4) obj).getClass();
                if (k93Var3.m6053T(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                    ob5 ob5VarM7531R = ni0.m7531R(lb5Var, 20.0f, 0.0f, 2);
                    xc1 xc1VarM11457a = wc1.m11457a(new C0964zz(8.0f, true, new fr2((byte) 3)), fv7.f10117v, k93Var3, 6);
                    int iHashCode2 = Long.hashCode(k93Var3.f17470T);
                    n16 n16VarM6082l2 = k93Var3.m6082l();
                    ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var3, ob5VarM7531R);
                    ni1.f23866d.getClass();
                    k93Var3.m6071f0();
                    if (k93Var3.f17469S) {
                        k93Var3.m6080k(dc4Var);
                    } else {
                        k93Var3.m6089o0();
                    }
                    tt4.m10372G(fv7.f10075F, k93Var3, xc1VarM11457a);
                    tt4.m10372G(fv7.f10074E, k93Var3, n16VarM6082l2);
                    tt4.m10372G(fv7.f10076G, k93Var3, Integer.valueOf(iHashCode2));
                    tt4.m10369D(k93Var3);
                    tt4.m10372G(fv7.f10073D, k93Var3, ob5VarM11941P2);
                    ji7.m5716c(ec4.m2880a((dl8) xj8.f40452c0.getValue(), new Object[0], k93Var3), k93Var3, 0);
                    String strM2880a = ec4.m2880a((dl8) ok8.f25804s0.getValue(), new Object[0], k93Var3);
                    we2 we2Var = h15.f12043a;
                    pw8.m8565b(strM2880a, null, ((e15) k93Var3.m6078j(we2Var)).f7018a.f23608s, qu4.m8959o(14), null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var3, 24576, 0, 262122);
                    boolean z5 = ni7Var.f23890f;
                    String str2 = ni7Var.f23891g;
                    if (z5) {
                        k93Var3.m6065c0(464829490);
                        la7.m6675a(ob8.m7970n(lb5Var, 24.0f), 0L, 2.0f, 0L, 0, 0.0f, k93Var3, 390, 58);
                        z2 = false;
                    } else {
                        z2 = false;
                        k93Var3.m6065c0(1524876691);
                    }
                    k93Var3.m6090p(z2);
                    if (str2 == null) {
                        k93Var3.m6065c0(1524923252);
                        k93Var3.m6090p(z2);
                    } else {
                        k93Var3.m6065c0(1524923253);
                        pw8.m8565b(str2, null, ((e15) k93Var3.m6078j(we2Var)).f7018a.f23612w, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var3, 0, 0, 262138);
                        boolean zM6070f5 = k93Var3.m6070f(oi7Var);
                        Object objM6051Q5 = k93Var3.m6051Q();
                        if (zM6070f5 || objM6051Q5 == obj4) {
                            objM6051Q5 = new v57(0, oi7Var, bi7.class, "reloadPlaylists", "reloadPlaylists()V", 0, (byte) 26);
                            k93Var3.m6083l0(objM6051Q5);
                        }
                        o99.m7873s((w73) ((x83) objM6051Q5), null, !z5, null, null, null, AbstractC0021ak.f940r, k93Var3, 805306368, 506);
                        k93Var3.m6090p(false);
                    }
                    if (!z5 && ni7Var.m7581c().isEmpty() && str2 == null) {
                        k93Var3.m6065c0(1525284434);
                        pw8.m8565b(ec4.m2880a((dl8) gk8.f11366O0.getValue(), new Object[0], k93Var3), null, ((e15) k93Var3.m6078j(we2Var)).f7018a.f23608s, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var3, 0, 0, 262138);
                        k93Var3.m6090p(false);
                    } else {
                        k93Var3.m6065c0(1525439155);
                        k93Var3.m6090p(false);
                    }
                    k93Var3.m6090p(true);
                } else {
                    k93Var3.m6056W();
                }
                return dc9Var;
            case 3:
                s58 s58Var = (s58) obj5;
                int iIntValue4 = ((Integer) obj).intValue();
                String str3 = (String) obj2;
                jj5 jj5Var = (jj5) obj3;
                str3.getClass();
                jj5Var.getClass();
                Object obj7 = ((Map) obj6).get(str3);
                obj7.getClass();
                List list = (List) obj7;
                int iOrdinal = (((jj5Var instanceof wb1) || ((a74) s58Var.f31636k).mo24e().mo3931k(iIntValue4)) ? st7.f32856j : st7.f32855i).ordinal();
                if (iOrdinal != 0) {
                    if (iOrdinal != 1) {
                        fr2.m3615n();
                        return null;
                    }
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        s58Var.m9623m(str3, (String) it.next());
                    }
                } else {
                    if (list.size() != 1) {
                        StringBuilder sbM8188p = ov6.m8188p("Expected one value for argument ", str3, ", found ");
                        sbM8188p.append(list.size());
                        sbM8188p.append("values instead.");
                        throw new IllegalArgumentException(sbM8188p.toString().toString());
                    }
                    s58Var.f31637l = ((String) s58Var.f31637l) + '/' + ((String) xb1.m12058i0(list));
                }
                return dc9Var;
            case 4:
                w73 w73Var3 = (w73) obj6;
                y73 y73Var = (y73) obj5;
                k93 k93Var4 = (k93) obj2;
                ((Integer) obj3).getClass();
                k93Var4.m6065c0(759876635);
                Object objM6051Q6 = k93Var4.m6051Q();
                if (objM6051Q6 == obj4) {
                    objM6051Q6 = ae8.m271b(w73Var3);
                    k93Var4.m6083l0(objM6051Q6);
                }
                jg8 jg8Var = (jg8) objM6051Q6;
                Object objM6051Q7 = k93Var4.m6051Q();
                if (objM6051Q7 == obj4) {
                    nq5 nq5Var = (nq5) jg8Var.getValue();
                    long j = nq5Var.f24231a;
                    objM6051Q7 = new C0585pr(nq5Var, x11.f39566o, new nq5(4333543705419175690L), 8);
                    k93Var4.m6083l0(objM6051Q7);
                }
                C0585pr c0585pr = (C0585pr) objM6051Q7;
                boolean zM6074h = k93Var4.m6074h(c0585pr);
                Object objM6051Q8 = k93Var4.m6051Q();
                if (zM6074h || objM6051Q8 == obj4) {
                    objM6051Q8 = new j27(jg8Var, c0585pr, (nn1) null, (byte) 12);
                    k93Var4.m6083l0(objM6051Q8);
                }
                ni0.m7556k((m83) objM6051Q8, k93Var4, dc9Var);
                C0255gt c0255gt = c0585pr.f27702c;
                boolean zM6070f6 = k93Var4.m6070f(c0255gt);
                Object objM6051Q9 = k93Var4.m6051Q();
                if (zM6070f6 || objM6051Q9 == obj4) {
                    z3 = false;
                    objM6051Q9 = new x28(c0255gt, (byte) 0);
                    k93Var4.m6083l0(objM6051Q9);
                } else {
                    z3 = false;
                }
                ob5 ob5Var = (ob5) y73Var.mo37c((w73) objM6051Q9);
                k93Var4.m6090p(z3);
                return ob5Var;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                Spannable spannable = (Spannable) obj6;
                C0803vm c0803vm = (C0803vm) obj5;
                ff8 ff8Var = (ff8) obj;
                int iIntValue5 = ((Integer) obj2).intValue();
                int iIntValue6 = ((Integer) obj3).intValue();
                k03 k03Var = ff8Var.f9321f;
                p13 p13Var = ff8Var.f9318c;
                if (p13Var == null) {
                    p13Var = p13.f26601m;
                }
                j13 j13Var = ff8Var.f9319d;
                int i = j13Var != null ? j13Var.f15492a : 0;
                k13 k13Var = ff8Var.f9320e;
                int i2 = k13Var != null ? k13Var.f17131a : 65535;
                C0840wm c0840wm = (C0840wm) c0803vm.f37259j;
                da9 da9VarM7394c = ((n03) c0840wm.f38947m).m7394c(k03Var, p13Var, i, i2);
                if (da9VarM7394c instanceof ca9) {
                    Object obj8 = ((ca9) da9VarM7394c).f3990i;
                    obj8.getClass();
                    typeface = (Typeface) obj8;
                } else {
                    j05 j05Var = new j05(da9VarM7394c, c0840wm.f38952r);
                    c0840wm.f38952r = j05Var;
                    Object obj9 = j05Var.f15464l;
                    obj9.getClass();
                    typeface = (Typeface) obj9;
                }
                spannable.setSpan(new p03(typeface, (byte) 1), iIntValue5, iIntValue6, 33);
                return dc9Var;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                qh1 qh1Var = fv7.f10073D;
                qh1 qh1Var2 = fv7.f10076G;
                boolean z6 = true;
                qh1 qh1Var3 = fv7.f10074E;
                qh1 qh1Var4 = fv7.f10075F;
                yh8 yh8Var = (yh8) obj6;
                y73 y73Var2 = (y73) obj5;
                k93 k93Var5 = (k93) obj2;
                int iIntValue7 = ((Integer) obj3).intValue();
                ((yc1) obj).getClass();
                if (!k93Var5.m6053T(iIntValue7 & 1, (iIntValue7 & 17) != 16)) {
                    k93Var5.m6056W();
                    return dc9Var;
                }
                pw8.m8565b(ec4.m2880a((dl8) ok8.f25723B0.getValue(), new Object[0], k93Var5), null, jo7.m5801h(4286940549L), qu4.m8959o(14), null, null, cp4.m1997D(k93Var5), 0L, null, null, qu4.m8959o(22), 0, false, 0, 0, null, null, k93Var5, 24960, 48, 259946);
                ob5 ob5VarM4228G = gp4.m4228G(C0863x8.m11969p(e72.m2814h(ov6.m8180h(lb5Var, 20.0f, k93Var5, lb5Var, 1.0f), ot7.m8136b(24.0f)), jo7.m5801h(4279308561L), e65.f7205r));
                xc1 xc1VarM11457a2 = wc1.m11457a(r00.f29642c, fv7.f10117v, k93Var5, 0);
                int iHashCode3 = Long.hashCode(k93Var5.f17470T);
                n16 n16VarM6082l3 = k93Var5.m6082l();
                ob5 ob5VarM11941P3 = C0863x8.m11941P(k93Var5, ob5VarM4228G);
                ni1.f23866d.getClass();
                k93Var5.m6071f0();
                if (k93Var5.f17469S) {
                    k93Var5.m6080k(dc4Var);
                } else {
                    k93Var5.m6089o0();
                }
                tt4.m10372G(qh1Var4, k93Var5, xc1VarM11457a2);
                tt4.m10372G(qh1Var3, k93Var5, n16VarM6082l3);
                ml1.m7232t(iHashCode3, k93Var5, qh1Var2, k93Var5);
                tt4.m10372G(qh1Var, k93Var5, ob5VarM11941P3);
                k93Var5.m6065c0(-1299274642);
                cq2 cq2Var = ih8.f14599l;
                Iterator it2 = cq2Var.iterator();
                int i3 = 0;
                while (it2.hasNext()) {
                    Object next = it2.next();
                    int i4 = i3 + 1;
                    if (i3 < 0) {
                        zl5.m13018R();
                        throw null;
                    }
                    ih8 ih8Var = (ih8) next;
                    boolean z7 = ih8Var == yh8Var.f41891d ? z6 : false;
                    cq2 cq2Var2 = cq2Var;
                    dc9 dc9Var2 = dc9Var;
                    Iterator it3 = it2;
                    ob5 ob5VarM7966j = ob8.m7966j(ob8.m7962f(lb5Var, 1.0f), 56.0f, 0.0f, 2);
                    boolean z8 = (yh8Var.f41892e || yh8Var.f41888a) ? false : z6;
                    tr7 tr7Var = new tr7(3);
                    boolean zM6070f7 = k93Var5.m6070f(y73Var2) | k93Var5.m6066d(ih8Var.ordinal());
                    Object objM6051Q10 = k93Var5.m6051Q();
                    if (zM6070f7 || objM6051Q10 == obj4) {
                        objM6051Q10 = new my6(y73Var2, ih8Var, (byte) 20);
                        k93Var5.m6083l0(objM6051Q10);
                    }
                    boolean z9 = z7;
                    ob5 ob5VarM7530Q2 = ni0.m7530Q(hz0.m4742C0(ob5VarM7966j, z7, z8, tr7Var, (w73) objM6051Q10, 8), 18.0f, 16.0f);
                    cu7 cu7VarM628a2 = au7.m628a(r00.f29640a, fv7.f10115t, k93Var5, 48);
                    y73 y73Var3 = y73Var2;
                    int iHashCode4 = Long.hashCode(k93Var5.f17470T);
                    n16 n16VarM6082l4 = k93Var5.m6082l();
                    ob5 ob5VarM11941P4 = C0863x8.m11941P(k93Var5, ob5VarM7530Q2);
                    ni1.f23866d.getClass();
                    k93Var5.m6071f0();
                    if (k93Var5.f17469S) {
                        k93Var5.m6080k(dc4Var);
                    } else {
                        k93Var5.m6089o0();
                    }
                    tt4.m10372G(qh1Var4, k93Var5, cu7VarM628a2);
                    tt4.m10372G(qh1Var3, k93Var5, n16VarM6082l4);
                    ml1.m7232t(iHashCode4, k93Var5, qh1Var2, k93Var5);
                    tt4.m10372G(qh1Var, k93Var5, ob5VarM11941P4);
                    Integer num = ih8Var.f14600i;
                    if (num != null) {
                        strM5641b = jd4.m5641b(mc4.f21674f6, Integer.valueOf(num.intValue()));
                        if (strM5641b == null) {
                            strM5641b = jd4.m5641b(mc4.f21347J8, new Object[0]);
                        }
                    } else {
                        strM5641b = jd4.m5641b(mc4.f21347J8, new Object[0]);
                    }
                    String str4 = strM5641b;
                    long j2 = bc1.f2451e;
                    pw8.m8565b(str4, new if4(1.0f, z6), j2, qu4.m8959o(14), null, null, cp4.m1997D(k93Var5), 0L, null, null, qu4.m8959o(22), 0, false, 0, 0, null, null, k93Var5, 24960, 48, 259944);
                    xo4.m12268c(k93Var5, ob8.m7974r(lb5Var, 16.0f));
                    if (z9) {
                        pr3VarM8957m = ld0.m6771x();
                        jM5801h = j2;
                    } else {
                        pr3VarM8957m = qu4.m8957m();
                        jM5801h = jo7.m5801h(4286940549L);
                    }
                    lq3.m6935a(pr3VarM8957m, null, ob8.m7970n(lb5Var, 18.0f), jM5801h, k93Var5, 432, 0);
                    k93Var5.m6090p(true);
                    if (i3 < zl5.m13046y(cq2Var2)) {
                        k93Var5.m6065c0(975479839);
                        fy5.m3815d(null, 0.5f, bc1.m1005c(0.025f, j2), k93Var5, 432, 1);
                        k93Var5.m6090p(false);
                    } else {
                        k93Var5.m6065c0(975573614);
                        k93Var5.m6090p(false);
                    }
                    cq2Var = cq2Var2;
                    i3 = i4;
                    it2 = it3;
                    dc9Var = dc9Var2;
                    y73Var2 = y73Var3;
                    z6 = true;
                }
                dc9 dc9Var3 = dc9Var;
                k93Var5.m6090p(false);
                k93Var5.m6090p(true);
                String str5 = yh8Var.f41893f;
                if (str5 == null) {
                    k93Var5.m6065c0(-1688298538);
                    k93Var5.m6090p(false);
                    z4 = false;
                } else {
                    tc5.m10179v(k93Var5, -1688298537, lb5Var, 16.0f, k93Var5);
                    long jM5801h2 = jo7.m5801h(4294941343L);
                    q03 q03VarM1997D = cp4.m1997D(k93Var5);
                    long jM8959o = qu4.m8959o(12);
                    long jM8959o2 = qu4.m8959o(18);
                    Object objM6051Q11 = k93Var5.m6051Q();
                    if (objM6051Q11 == obj4) {
                        objM6051Q11 = new a78((byte) 4);
                        k93Var5.m6083l0(objM6051Q11);
                    }
                    pw8.m8565b(str5, e38.m2744b(lb5Var, false, (y73) objM6051Q11), jM5801h2, jM8959o, null, null, q03VarM1997D, 0L, null, null, jM8959o2, 0, false, 0, 0, null, null, k93Var5, 24960, 48, 259944);
                    z4 = false;
                    k93Var5.m6090p(false);
                }
                String str6 = yh8Var.f41894g;
                if (str6 == null) {
                    k93Var5.m6065c0(-1688017802);
                    k93Var5.m6090p(z4);
                    return dc9Var3;
                }
                tc5.m10179v(k93Var5, -1688017801, lb5Var, 16.0f, k93Var5);
                long jM5801h3 = jo7.m5801h(4286940549L);
                q03 q03VarM1997D2 = cp4.m1997D(k93Var5);
                long jM8959o3 = qu4.m8959o(12);
                long jM8959o4 = qu4.m8959o(18);
                Object objM6051Q12 = k93Var5.m6051Q();
                if (objM6051Q12 == obj4) {
                    objM6051Q12 = new a78((byte) 5);
                    k93Var5.m6083l0(objM6051Q12);
                }
                pw8.m8565b(str6, e38.m2744b(lb5Var, false, (y73) objM6051Q12), jM5801h3, jM8959o3, null, null, q03VarM1997D2, 0L, null, null, jM8959o4, 0, false, 0, 0, null, null, k93Var5, 24960, 48, 259944);
                k93Var5.m6090p(false);
                return dc9Var3;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                h43 h43Var = (h43) obj6;
                ee5 ee5Var = (ee5) obj5;
                k93 k93Var6 = (k93) obj2;
                ((Integer) obj3).getClass();
                k93Var6.m6065c0(-102778667);
                Object objM6051Q13 = k93Var6.m6051Q();
                if (objM6051Q13 == obj4) {
                    objM6051Q13 = ni0.m7578z(k93Var6);
                    k93Var6.m6083l0(objM6051Q13);
                }
                zo1 zo1Var = (zo1) objM6051Q13;
                Object objM6051Q14 = k93Var6.m6051Q();
                if (objM6051Q14 == obj4) {
                    objM6051Q14 = i15.m4847q(null);
                    k93Var6.m6083l0(objM6051Q14);
                }
                ef5 ef5Var = (ef5) objM6051Q14;
                ef5 ef5VarM4851u = i15.m4851u(h43Var, k93Var6);
                boolean zM6070f8 = k93Var6.m6070f(ee5Var);
                Object objM6051Q15 = k93Var6.m6051Q();
                if (zM6070f8 || objM6051Q15 == obj4) {
                    objM6051Q15 = new xw7(ef5Var, ee5Var, (byte) 9);
                    k93Var6.m6083l0(objM6051Q15);
                }
                ni0.m7542b(ee5Var, (y73) objM6051Q15, k93Var6);
                boolean zM6074h2 = k93Var6.m6074h(zo1Var) | k93Var6.m6070f(ee5Var) | k93Var6.m6070f(ef5VarM4851u);
                Object objM6051Q16 = k93Var6.m6051Q();
                if (zM6074h2 || objM6051Q16 == obj4) {
                    objM6051Q16 = new yg6(zo1Var, ef5Var, ee5Var, ef5VarM4851u);
                    k93Var6.m6083l0(objM6051Q16);
                }
                ob5 ob5VarM1243a = bp8.m1243a(lb5Var, ee5Var, (PointerInputEventHandler) objM6051Q16);
                k93Var6.m6090p(false);
                return ob5VarM1243a;
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                d39 d39Var = (d39) obj6;
                c29 c29Var = (c29) obj5;
                k93 k93Var7 = (k93) obj2;
                int iIntValue8 = ((Integer) obj3).intValue();
                ((pg4) obj).getClass();
                if (k93Var7.m6053T(iIntValue8 & 1, (iIntValue8 & 17) != 16)) {
                    String str7 = d39Var.f5454h;
                    boolean zM6074h3 = k93Var7.m6074h(c29Var);
                    Object objM6051Q17 = k93Var7.m6051Q();
                    if (zM6074h3 || objM6051Q17 == obj4) {
                        objM6051Q17 = new bs7(0, c29Var, q19.class, "retry", "retry()V", 0, (byte) 17);
                        k93Var7.m6083l0(objM6051Q17);
                    }
                    s29.m9558b(str7, (w73) ((x83) objM6051Q17), ni0.m7531R(lb5Var, 0.0f, 20.0f, 1), k93Var7, 384, 0);
                } else {
                    k93Var7.m6056W();
                }
                return dc9Var;
            case 9:
                String str8 = (String) obj6;
                ef5 ef5Var2 = (ef5) obj5;
                m83 m83Var = (m83) obj;
                k93 k93Var8 = (k93) obj2;
                int iIntValue9 = ((Integer) obj3).intValue();
                m83Var.getClass();
                if ((iIntValue9 & 6) == 0) {
                    iIntValue9 |= k93Var8.m6074h(m83Var) ? 4 : 2;
                }
                if (k93Var8.m6053T(iIntValue9 & 1, (iIntValue9 & 19) != 18)) {
                    ob5 ob5VarM7530Q3 = ni0.m7530Q(kg3.m6292o(C0863x8.m11969p(ob8.m7966j(ob8.m7962f(lb5Var, 1.0f), 54.0f, 0.0f, 2), jo7.m5801h(4279440147L), ot7.m8136b(28.0f)), 1.0f, bc1.m1005c(0.1f, bc1.f2451e), ot7.m8136b(28.0f)), 20.0f, 15.0f);
                    s15 s15VarM9036c = qz0.m9036c(fv7.f10108m, false);
                    int iHashCode5 = Long.hashCode(k93Var8.f17470T);
                    n16 n16VarM6082l5 = k93Var8.m6082l();
                    ob5 ob5VarM11941P5 = C0863x8.m11941P(k93Var8, ob5VarM7530Q3);
                    ni1.f23866d.getClass();
                    k93Var8.m6071f0();
                    if (k93Var8.f17469S) {
                        k93Var8.m6080k(dc4Var);
                    } else {
                        k93Var8.m6089o0();
                    }
                    tt4.m10372G(fv7.f10075F, k93Var8, s15VarM9036c);
                    tt4.m10372G(fv7.f10074E, k93Var8, n16VarM6082l5);
                    tt4.m10372G(fv7.f10076G, k93Var8, Integer.valueOf(iHashCode5));
                    tt4.m10369D(k93Var8);
                    tt4.m10372G(fv7.f10073D, k93Var8, ob5VarM11941P5);
                    if (((String) ef5Var2.getValue()).length() == 0) {
                        k93Var8.m6065c0(-813067380);
                        pw8.m8565b(str8, null, jp9.f16649b, qu4.m8959o(14), null, null, cp4.m1997D(k93Var8), 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var8, 24576, 0, 261994);
                    } else {
                        k93Var8.m6065c0(-812987617);
                    }
                    k93Var8.m6090p(false);
                    ml1.m7231s(iIntValue9 & 14, m83Var, k93Var8, true);
                } else {
                    k93Var8.m6056W();
                }
                return dc9Var;
            case 10:
                wo9 wo9Var = (wo9) obj6;
                w73 w73Var4 = (w73) obj5;
                k93 k93Var9 = (k93) obj2;
                int iIntValue10 = ((Integer) obj3).intValue();
                ((pg4) obj).getClass();
                if (k93Var9.m6053T(iIntValue10 & 1, (iIntValue10 & 17) != 16)) {
                    jp9.m5825a(wo9Var, w73Var4, k93Var9, wo9.f39083f);
                } else {
                    k93Var9.m6056W();
                }
                return dc9Var;
            default:
                kp9 kp9Var = (kp9) obj6;
                y73 y73Var4 = (y73) obj5;
                k93 k93Var10 = (k93) obj2;
                int iIntValue11 = ((Integer) obj3).intValue();
                ((pg4) obj).getClass();
                if (k93Var10.m6053T(iIntValue11 & 1, (iIntValue11 & 17) != 16)) {
                    jp9.m5827c(kp9Var.f18443d, y73Var4, k93Var10, 0);
                } else {
                    k93Var10.m6056W();
                }
                return dc9Var;
        }
    }
}
