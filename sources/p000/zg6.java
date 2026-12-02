package p000;

import androidx.compose.p002ui.input.pointer.PointerInputEventHandler;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class zg6 {

    /* JADX INFO: renamed from: a */
    public static final long f43365a = jo7.m5801h(4279242768L);

    /* JADX INFO: renamed from: b */
    public static final long f43366b = jo7.m5801h(4287532686L);

    /* JADX INFO: renamed from: c */
    public static final long f43367c = bc1.m1005c(0.1f, bc1.f2451e);

    /* JADX INFO: renamed from: d */
    public static final /* synthetic */ int f43368d = 0;

    /* JADX INFO: renamed from: a */
    public static final void m12959a(final bg6 bg6Var, final List list, final String str, final String str2, final boolean z, final t96 t96Var, final Integer num, final y73 y73Var, final m83 m83Var, final y73 y73Var2, final w73 w73Var, final w73 w73Var2, final w73 w73Var3, final ob5 ob5Var, final boolean z2, final w73 w73Var4, final w73 w73Var5, final w73 w73Var6, final w73 w73Var7, k93 k93Var, final int i) {
        List list2;
        final C0585pr c0585pr;
        list.getClass();
        str.getClass();
        t96Var.getClass();
        y73Var.getClass();
        m83Var.getClass();
        y73Var2.getClass();
        w73Var.getClass();
        w73Var2.getClass();
        w73Var3.getClass();
        k93Var.m6067d0(-42096546);
        int i2 = i | ((i & 8) == 0 ? k93Var.m6070f(bg6Var) : k93Var.m6074h(bg6Var) ? 4 : 2) | (k93Var.m6070f(list) ? 32 : 16) | (k93Var.m6070f(str) ? 256 : 128) | (k93Var.m6070f(str2) ? 2048 : 1024) | (k93Var.m6072g(z) ? 16384 : 8192) | (k93Var.m6066d(t96Var.ordinal()) ? 131072 : 65536) | (k93Var.m6070f(num) ? 1048576 : 524288) | (k93Var.m6074h(y73Var) ? 8388608 : 4194304) | (k93Var.m6074h(m83Var) ? 67108864 : 33554432) | (k93Var.m6074h(y73Var2) ? 536870912 : 268435456);
        if (k93Var.m6053T(i2 & 1, ((i2 & 306783379) == 306783378 && (((((((((0 | (k93Var.m6074h(w73Var) ? (char) 4 : (char) 2)) | (k93Var.m6074h(w73Var2) ? 32 : 16)) | (k93Var.m6074h(w73Var3) ? 256 : 128)) | (k93Var.m6070f(ob5Var) ? 2048 : 1024)) | (k93Var.m6072g(z2) ? (char) 16384 : (char) 8192)) | (k93Var.m6074h(w73Var5) ? (char) 0 : (char) 0)) | (k93Var.m6074h(w73Var6) ? (char) 0 : (char) 0)) | (k93Var.m6074h(w73Var7) ? (char) 0 : (char) 0)) & 38347923) == 38347922) ? false : true)) {
            final yi4 yi4VarM322a = aj4.m322a(0, 0, 3, k93Var);
            Object objM6051Q = k93Var.m6051Q();
            Object obj = ti1.f33974a;
            if (objM6051Q == obj) {
                objM6051Q = ni0.m7578z(k93Var);
                k93Var.m6083l0(objM6051Q);
            }
            zo1 zo1Var = (zo1) objM6051Q;
            final e42 e42Var = (e42) k93Var.m6078j(oj1.f25525h);
            k93Var.m6065c0(-1800048446);
            WeakHashMap weakHashMap = nn9.f24117w;
            float fMo854b0 = e42Var.mo854b0(s05.m9513l(k93Var).f24122e.m5833e().f24595d);
            k93Var.m6090p(false);
            final float f = 150.0f + fMo854b0;
            float fMo859r0 = e42Var.mo859r0(90.0f + fMo854b0);
            int i3 = i2 & 112;
            boolean z3 = i3 == 32;
            Object objM6051Q2 = k93Var.m6051Q();
            Object obj2 = objM6051Q2;
            if (z3 || objM6051Q2 == obj) {
                ArrayList arrayList = new ArrayList(yb1.m12566V(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(((bg6) it.next()).f2617a);
                }
                k93Var.m6083l0(arrayList);
                obj2 = arrayList;
            }
            List list3 = (List) obj2;
            boolean z4 = i3 == 32;
            Object objM6051Q3 = k93Var.m6051Q();
            if (z4 || objM6051Q3 == obj) {
                int iM9521t = s05.m9521t(yb1.m12566V(list, 10));
                LinkedHashMap linkedHashMap = new LinkedHashMap(iM9521t >= 16 ? iM9521t : 16);
                for (Object obj3 : list) {
                    linkedHashMap.put(((bg6) obj3).f2617a, obj3);
                }
                k93Var.m6083l0(linkedHashMap);
                objM6051Q3 = linkedHashMap;
            }
            final Map map = (Map) objM6051Q3;
            boolean zM6070f = k93Var.m6070f(yi4VarM322a) | k93Var.m6070f(zo1Var) | k93Var.m6070f(e42Var) | k93Var.m6064c(fMo859r0);
            Object objM6051Q4 = k93Var.m6051Q();
            if (zM6070f || objM6051Q4 == obj) {
                objM6051Q4 = new mm7(list3, yi4VarM322a, zo1Var, e42Var.mo859r0(56.0f), e42Var.mo859r0(800.0f), fMo859r0, e42Var.mo859r0(78.0f));
                list2 = list3;
                k93Var.m6083l0(objM6051Q4);
            } else {
                list2 = list3;
            }
            final mm7 mm7Var = (mm7) objM6051Q4;
            Object objM6051Q5 = k93Var.m6051Q();
            if (objM6051Q5 == obj) {
                objM6051Q5 = new ud7();
                k93Var.m6083l0(objM6051Q5);
            }
            final ud7 ud7Var = (ud7) objM6051Q5;
            final ef5 ef5VarM4851u = i15.m4851u(m83Var, k93Var);
            ef5 ef5VarM4851u2 = i15.m4851u(w73Var4, k93Var);
            boolean zM6070f2 = k93Var.m6070f(mm7Var);
            Object objM6051Q6 = k93Var.m6051Q();
            if (zM6070f2 || objM6051Q6 == obj) {
                objM6051Q6 = new vg6(mm7Var, ef5VarM4851u2);
                k93Var.m6083l0(objM6051Q6);
            }
            final vg6 vg6Var = (vg6) objM6051Q6;
            final String strM5402g = mm7Var.f22482g.m5402g();
            final String str3 = (String) mm7Var.f22483h.getValue();
            boolean z5 = (strM5402g == null && str3 == null) ? false : true;
            final jy7 jy7VarM6740H = ld0.m6740H(k93Var);
            Object objM6051Q7 = k93Var.m6051Q();
            if (objM6051Q7 == obj) {
                objM6051Q7 = l14.m6454a(1.0f);
                k93Var.m6083l0(objM6051Q7);
            }
            C0585pr c0585pr2 = (C0585pr) objM6051Q7;
            int iM8695a = qc4.m8695a((EnumC0218ft) k93Var.m6078j(qc4.f28609c), 200);
            boolean zM6070f3 = k93Var.m6070f(mm7Var);
            Object objM6051Q8 = k93Var.m6051Q();
            if (zM6070f3 || objM6051Q8 == obj) {
                objM6051Q8 = i15.m4847q(Boolean.valueOf(z));
                k93Var.m6083l0(objM6051Q8);
            }
            ef5 ef5Var = (ef5) objM6051Q8;
            Object[] objArr = {mm7Var, bg6Var != null ? bg6Var.f2617a : null, list2, Boolean.valueOf(z)};
            boolean zM6070f4 = k93Var.m6070f(ef5Var) | ((i2 & 57344) == 16384) | k93Var.m6074h(list2) | k93Var.m6070f(mm7Var) | k93Var.m6074h(ud7Var) | k93Var.m6070f(yi4VarM322a) | k93Var.m6074h(zo1Var) | k93Var.m6074h(c0585pr2) | k93Var.m6066d(iM8695a);
            Object objM6051Q9 = k93Var.m6051Q();
            if (zM6070f4 || objM6051Q9 == obj) {
                objM6051Q9 = new sg6(z, list2, mm7Var, ud7Var, yi4VarM322a, zo1Var, ef5Var, c0585pr2, iM8695a, null);
                c0585pr = c0585pr2;
                k93Var.m6083l0(objM6051Q9);
            } else {
                c0585pr = c0585pr2;
            }
            ni0.m7562n(objArr, (m83) objM6051Q9, k93Var);
            boolean zM6074h = k93Var.m6074h(ud7Var) | k93Var.m6070f(mm7Var);
            Object objM6051Q10 = k93Var.m6051Q();
            if (zM6074h || objM6051Q10 == obj) {
                objM6051Q10 = new eg6((Object) ud7Var, (Object) mm7Var, (byte) 0);
                k93Var.m6083l0(objM6051Q10);
            }
            ni0.m7542b(mm7Var, (y73) objM6051Q10, k93Var);
            final boolean z6 = z5;
            C0863x8.m11953b(C0863x8.m11969p(ob8.m7960d(ob5Var, 1.0f), f43365a, e65.f7205r), null, e72.m2831y(2043523144, new n83() { // from class: fg6
                @Override // p000.n83
                /* JADX INFO: renamed from: g */
                public final Object mo25g(Object obj4, Object obj5, Object obj6) {
                    ob5 ob5VarMo6714D;
                    boolean z7;
                    w73 w73Var8;
                    lb5 lb5Var;
                    C0769up c0769up;
                    e42 e42Var2;
                    int i4;
                    k93 k93Var2;
                    int i5;
                    wz0 wz0Var = (wz0) obj4;
                    k93 k93Var3 = (k93) obj5;
                    int iIntValue = ((Integer) obj6).intValue();
                    wz0Var.getClass();
                    if ((iIntValue & 6) == 0) {
                        iIntValue |= k93Var3.m6070f(wz0Var) ? 4 : 2;
                    }
                    byte b = 18;
                    if (k93Var3.m6053T(iIntValue & 1, (iIntValue & 19) != 18)) {
                        boolean z8 = gb2.m3990b(wz0Var.m11728c(), 480.0f) < 0;
                        lb5 lb5Var2 = lb5.f19503i;
                        ob5 ob5VarMo6714D2 = ob8.m7960d(lb5Var2, 1.0f).mo6714D(z8 ? ld0.m6741I(ds7.m2477S(lb5Var2, "queue_body_scroll"), jy7VarM6740H, true, true, false) : lb5Var2);
                        xc1 xc1VarM11457a = wc1.m11457a(r00.f29642c, fv7.f10117v, k93Var3, 0);
                        int iHashCode = Long.hashCode(k93Var3.f17470T);
                        n16 n16VarM6082l = k93Var3.m6082l();
                        ob5 ob5VarM11941P = C0863x8.m11941P(k93Var3, ob5VarMo6714D2);
                        ni1.f23866d.getClass();
                        k93Var3.m6071f0();
                        boolean z9 = k93Var3.f17469S;
                        dc4 dc4Var = te4.f33812a0;
                        if (z9) {
                            k93Var3.m6080k(dc4Var);
                        } else {
                            k93Var3.m6089o0();
                        }
                        qh1 qh1Var = fv7.f10075F;
                        tt4.m10372G(qh1Var, k93Var3, xc1VarM11457a);
                        qh1 qh1Var2 = fv7.f10074E;
                        tt4.m10372G(qh1Var2, k93Var3, n16VarM6082l);
                        Integer numValueOf = Integer.valueOf(iHashCode);
                        qh1 qh1Var3 = fv7.f10076G;
                        tt4.m10372G(qh1Var3, k93Var3, numValueOf);
                        tt4.m10369D(k93Var3);
                        qh1 qh1Var4 = fv7.f10073D;
                        tt4.m10372G(qh1Var4, k93Var3, ob5VarM11941P);
                        ob5 ob5VarM7962f = ob8.m7962f(lb5Var2, 1.0f);
                        w73 w73Var9 = w73Var6;
                        boolean zM6070f5 = k93Var3.m6070f(w73Var9);
                        Object objM6051Q11 = k93Var3.m6051Q();
                        boolean z10 = z8;
                        C0769up c0769up2 = ti1.f33974a;
                        if (zM6070f5 || objM6051Q11 == c0769up2) {
                            objM6051Q11 = new C0756uc(w73Var9, b);
                            k93Var3.m6083l0(objM6051Q11);
                        }
                        xo4.m12268c(k93Var3, l14.m6477y(ob5VarM7962f, (n83) objM6051Q11));
                        zg6.m12966h(str, str2, w73Var7, w73Var4, w73Var5, k93Var3, 0);
                        final e42 e42Var3 = e42Var;
                        int iMo849H0 = e42Var3.mo849H0(64.0f);
                        yi4 yi4Var = yi4VarM322a;
                        boolean zM6070f6 = k93Var3.m6070f(yi4Var) | k93Var3.m6066d(iMo849H0);
                        Object objM6051Q12 = k93Var3.m6051Q();
                        if (zM6070f6 || objM6051Q12 == c0769up2) {
                            objM6051Q12 = new hg6(yi4Var, iMo849H0, (byte) 0);
                            k93Var3.m6083l0(objM6051Q12);
                        }
                        w73 w73Var10 = (w73) objM6051Q12;
                        float fMo859r1 = e42Var3.mo859r0(32.0f);
                        float f2 = f;
                        if (z10) {
                            ob5 ob5VarM7962f2 = ob8.m7962f(lb5Var2, 1.0f);
                            gb2 gb2Var = new gb2(180.0f);
                            gb2 gb2Var2 = new gb2(128.0f + f2);
                            if (gb2Var.compareTo(gb2Var2) < 0) {
                                gb2Var = gb2Var2;
                            }
                            ob5VarMo6714D = ob8.m7964h(ob5VarM7962f2, gb2Var.f10801i);
                        } else {
                            ob5VarMo6714D = ob8.m7962f(lb5Var2, 1.0f).mo6714D(new if4(1.0f, true));
                        }
                        mx0 mx0Var = fv7.f10105j;
                        s15 s15VarM9036c = qz0.m9036c(mx0Var, false);
                        int iHashCode2 = Long.hashCode(k93Var3.f17470T);
                        n16 n16VarM6082l2 = k93Var3.m6082l();
                        ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var3, ob5VarMo6714D);
                        k93Var3.m6071f0();
                        if (k93Var3.f17469S) {
                            k93Var3.m6080k(dc4Var);
                        } else {
                            k93Var3.m6089o0();
                        }
                        tt4.m10372G(qh1Var, k93Var3, s15VarM9036c);
                        tt4.m10372G(qh1Var2, k93Var3, n16VarM6082l2);
                        ml1.m7232t(iHashCode2, k93Var3, qh1Var3, k93Var3);
                        tt4.m10372G(qh1Var4, k93Var3, ob5VarM11941P2);
                        ob5 ob5VarM2815i = e72.m2815i(ob8.m7960d(lb5Var2, 1.0f));
                        boolean zM6070f7 = k93Var3.m6070f(w73Var10) | k93Var3.m6064c(fMo859r1);
                        Object objM6051Q13 = k93Var3.m6051Q();
                        if (zM6070f7 || objM6051Q13 == c0769up2) {
                            z7 = false;
                            objM6051Q13 = new ig6(w73Var10, fMo859r1, (byte) 0);
                            k93Var3.m6083l0(objM6051Q13);
                        } else {
                            z7 = false;
                        }
                        ob5 ob5VarM9648C = s85.m9648C(ob5VarM2815i, w73Var10, (w73) objM6051Q13, 78.0f, zg6.f43365a, 0.0f, null, 0L, 240);
                        s15 s15VarM9036c2 = qz0.m9036c(mx0Var, z7);
                        int iHashCode3 = Long.hashCode(k93Var3.f17470T);
                        n16 n16VarM6082l3 = k93Var3.m6082l();
                        ob5 ob5VarM11941P3 = C0863x8.m11941P(k93Var3, ob5VarM9648C);
                        k93Var3.m6071f0();
                        if (k93Var3.f17469S) {
                            k93Var3.m6080k(dc4Var);
                        } else {
                            k93Var3.m6089o0();
                        }
                        tt4.m10372G(qh1Var, k93Var3, s15VarM9036c2);
                        tt4.m10372G(qh1Var2, k93Var3, n16VarM6082l3);
                        ml1.m7232t(iHashCode3, k93Var3, qh1Var3, k93Var3);
                        tt4.m10372G(qh1Var4, k93Var3, ob5VarM11941P3);
                        final mm7 mm7Var2 = mm7Var;
                        if (mm7Var2.f22482g.m5413s().isEmpty()) {
                            k93Var3.m6065c0(-431863443);
                            ob5 ob5VarM7533T = ni0.m7533T(ob8.m7960d(lb5Var2, 1.0f), 0.0f, 128.0f, 0.0f, f2, 5);
                            s15 s15VarM9036c3 = qz0.m9036c(mx0Var, false);
                            int iHashCode4 = Long.hashCode(k93Var3.f17470T);
                            n16 n16VarM6082l4 = k93Var3.m6082l();
                            ob5 ob5VarM11941P4 = C0863x8.m11941P(k93Var3, ob5VarM7533T);
                            k93Var3.m6071f0();
                            if (k93Var3.f17469S) {
                                k93Var3.m6080k(dc4Var);
                            } else {
                                k93Var3.m6089o0();
                            }
                            tt4.m10372G(qh1Var, k93Var3, s15VarM9036c3);
                            tt4.m10372G(qh1Var2, k93Var3, n16VarM6082l4);
                            ml1.m7232t(iHashCode4, k93Var3, qh1Var3, k93Var3);
                            tt4.m10372G(qh1Var4, k93Var3, ob5VarM11941P4);
                            w73Var8 = w73Var10;
                            lb5Var = lb5Var2;
                            pw8.m8565b(ec4.m2880a((dl8) kk8.f18174a.getValue(), new Object[0], k93Var3), ni0.m7529P(uz0.f36301a.m10834b(lb5Var2, fv7.f10109n), 24.0f), zg6.f43366b, qu4.m8959o(14), null, null, cp4.m1997D(k93Var3), 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var3, 24960, 0, 261992);
                            k93Var2 = k93Var3;
                            k93Var2.m6090p(true);
                            i5 = 0;
                            k93Var2.m6090p(false);
                            e42Var2 = e42Var3;
                            c0769up = c0769up2;
                            i4 = 2;
                        } else {
                            w73Var8 = w73Var10;
                            lb5Var = lb5Var2;
                            k93Var3.m6065c0(-431296453);
                            ob5 ob5VarM7960d = ob8.m7960d(lb5Var, 1.0f);
                            C0585pr c0585pr3 = c0585pr;
                            boolean zM6074h2 = k93Var3.m6074h(c0585pr3);
                            Object objM6051Q14 = k93Var3.m6051Q();
                            c0769up = c0769up2;
                            if (zM6074h2 || objM6051Q14 == c0769up) {
                                objM6051Q14 = new z63(c0585pr3, (byte) 2);
                                k93Var3.m6083l0(objM6051Q14);
                            }
                            ob5 ob5VarM2477S = ds7.m2477S(zl5.m13011K(z14.m12788B(ob5VarM7960d, (y73) objM6051Q14), vg6Var, null), "queue_upcoming");
                            iw5 iw5Var = new iw5(16.0f, 128.0f, 16.0f, f2 + 16.0f);
                            boolean zM6070f8 = k93Var3.m6070f(mm7Var2);
                            final Map map2 = map;
                            boolean zM6074h3 = zM6070f8 | k93Var3.m6074h(map2);
                            final String str4 = strM5402g;
                            boolean zM6070f9 = zM6074h3 | k93Var3.m6070f(str4);
                            final String str5 = str3;
                            boolean zM6070f10 = zM6070f9 | k93Var3.m6070f(str5) | k93Var3.m6070f(e42Var3);
                            final y73 y73Var3 = y73Var2;
                            boolean zM6070f11 = zM6070f10 | k93Var3.m6070f(y73Var3);
                            final boolean z11 = z6;
                            boolean zM6072g = zM6070f11 | k93Var3.m6072g(z11);
                            final ud7 ud7Var2 = ud7Var;
                            boolean zM6074h4 = zM6072g | k93Var3.m6074h(ud7Var2);
                            final y73 y73Var4 = y73Var;
                            boolean zM6070f12 = zM6074h4 | k93Var3.m6070f(y73Var4);
                            final ef5 ef5Var2 = ef5VarM4851u;
                            boolean zM6070f13 = zM6070f12 | k93Var3.m6070f(ef5Var2);
                            Object objM6051Q15 = k93Var3.m6051Q();
                            if (zM6070f13 || objM6051Q15 == c0769up) {
                                objM6051Q15 = new y73() { // from class: jg6
                                    @Override // p000.y73
                                    /* JADX INFO: renamed from: c */
                                    public final Object mo37c(Object obj7) {
                                        mi4 mi4Var = (mi4) obj7;
                                        mi4Var.getClass();
                                        mm7 mm7Var3 = mm7Var2;
                                        List listM5413s = mm7Var3.f22482g.m5413s();
                                        mi4Var.m7191T(listM5413s.size(), new C0791va(new ff6((byte) 2), listM5413s), new C0791va(listM5413s, (byte) 24), new bh1(2039820996, true, new wg6(listM5413s, map2, str4, str5, e42Var3, mm7Var3, y73Var3, z11, ud7Var2, y73Var4, ef5Var2)));
                                        return dc9.f5870a;
                                    }
                                };
                                k93Var3.m6083l0(objM6051Q15);
                            }
                            y73 y73Var5 = (y73) objM6051Q15;
                            e42Var2 = e42Var3;
                            i4 = 2;
                            zl5.m13026e(ob5VarM2477S, yi4Var, iw5Var, null, null, null, false, null, y73Var5, k93Var3, 100663296, 248);
                            k93Var2 = k93Var3;
                            i5 = 0;
                            k93Var2.m6090p(false);
                        }
                        String strM2880a = ec4.m2880a((dl8) gk8.f11411n0.getValue(), new Object[i5], k93Var2);
                        long j = zg6.f43366b;
                        q03 q03VarM1997D = cp4.m1997D(k93Var2);
                        p13 p13Var = p13.f26602n;
                        long jM8959o = qu4.m8959o(16);
                        ob5 ob5VarM7531R = ni0.m7531R(lb5Var, 24.0f, 0.0f, i4);
                        w73 w73Var11 = w73Var8;
                        boolean zM6070f14 = k93Var2.m6070f(w73Var11) | k93Var2.m6070f(e42Var2);
                        Object objM6051Q16 = k93Var2.m6051Q();
                        if (zM6070f14 || objM6051Q16 == c0769up) {
                            objM6051Q16 = new C0578pk((Object) w73Var11, (Object) e42Var2, 128.0f, (byte) 5);
                            k93Var2.m6083l0(objM6051Q16);
                        }
                        ob5 ob5VarM5782E = jo7.m5782E(ob5VarM7531R, (y73) objM6051Q16);
                        Object objM6051Q17 = k93Var2.m6051Q();
                        if (objM6051Q17 == c0769up) {
                            objM6051Q17 = new ec6((byte) 20);
                            k93Var2.m6083l0(objM6051Q17);
                        }
                        k93 k93Var4 = k93Var2;
                        pw8.m8565b(strM2880a, e38.m2744b(ob5VarM5782E, false, (y73) objM6051Q17), j, jM8959o, null, p13Var, q03VarM1997D, 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var4, 1597824, 0, 261928);
                        k93Var4.m6090p(true);
                        zg6.m12962d(bg6Var, z2, ob8.m7964h(ob8.m7962f(lb5Var, 1.0f), 78.0f), k93Var4, j39.f15649n | 384);
                        k93Var4.m6090p(true);
                        k93Var4.m6090p(true);
                        zg6.m12963e(z, t96Var, num, w73Var, w73Var2, w73Var3, wz0Var.m11727b(lb5Var, fv7.f10112q), k93Var4, 0);
                    } else {
                        k93Var3.m6056W();
                    }
                    return dc9.f5870a;
                }
            }, k93Var), k93Var, 3072, 6);
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new m83() { // from class: gg6
                @Override // p000.m83
                /* JADX INFO: renamed from: o */
                public final Object mo5o(Object obj4, Object obj5) {
                    ((Integer) obj5).getClass();
                    int iM4828F = i15.m4828F(i | 1);
                    zg6.m12959a(bg6Var, list, str, str2, z, t96Var, num, y73Var, m83Var, y73Var2, w73Var, w73Var2, w73Var3, ob5Var, z2, w73Var4, w73Var5, w73Var6, w73Var7, (k93) obj4, iM4828F);
                    return dc9.f5870a;
                }
            };
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m12960b(final bg6 bg6Var, final List list, final String str, final String str2, final boolean z, final t96 t96Var, final Integer num, final boolean z2, final y73 y73Var, final m83 m83Var, final y73 y73Var2, final w73 w73Var, final w73 w73Var2, final w73 w73Var3, final w73 w73Var4, final w73 w73Var5, k93 k93Var, final int i, final int i2) {
        int i3;
        Integer num2;
        int i4;
        list.getClass();
        str.getClass();
        t96Var.getClass();
        y73Var.getClass();
        m83Var.getClass();
        y73Var2.getClass();
        w73Var.getClass();
        w73Var2.getClass();
        w73Var3.getClass();
        w73Var4.getClass();
        k93Var.m6067d0(1404493023);
        if ((i & 6) == 0) {
            i3 = ((i & 8) == 0 ? k93Var.m6070f(bg6Var) : k93Var.m6074h(bg6Var) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= (i & 64) == 0 ? k93Var.m6070f(list) : k93Var.m6074h(list) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= k93Var.m6070f(str) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i3 |= k93Var.m6070f(str2) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i3 |= k93Var.m6072g(z) ? 16384 : 8192;
        }
        if ((i & 196608) == 0) {
            i3 |= k93Var.m6066d(t96Var.ordinal()) ? 131072 : 65536;
        }
        if ((1572864 & i) == 0) {
            num2 = num;
            i3 |= k93Var.m6070f(num2) ? 1048576 : 524288;
        } else {
            num2 = num;
        }
        if ((i & 12582912) == 0) {
            i3 |= k93Var.m6072g(z2) ? 8388608 : 4194304;
        }
        if ((i & 100663296) == 0) {
            i3 |= k93Var.m6074h(y73Var) ? 67108864 : 33554432;
        }
        if ((i & 805306368) == 0) {
            i3 |= k93Var.m6074h(m83Var) ? 536870912 : 268435456;
        }
        if ((i2 & 6) == 0) {
            i4 = i2 | (k93Var.m6074h(y73Var2) ? 4 : 2);
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= k93Var.m6074h(w73Var) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= k93Var.m6074h(w73Var2) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i4 |= k93Var.m6074h(w73Var3) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i4 |= k93Var.m6074h(w73Var4) ? 16384 : 8192;
        }
        if ((i2 & 196608) == 0) {
            i4 |= k93Var.m6074h(w73Var5) ? 131072 : 65536;
        }
        if (k93Var.m6053T(i3 & 1, ((i3 & 306783379) == 306783378 && (i4 & 74899) == 74898) ? false : true)) {
            Object objM6051Q = k93Var.m6051Q();
            if (objM6051Q == ti1.f33974a) {
                objM6051Q = i15.m4847q(Boolean.FALSE);
                k93Var.m6083l0(objM6051Q);
            }
            ef5 ef5Var = (ef5) objM6051Q;
            c98 c98VarM4224C = gp4.m4224C(null, k93Var, 6, 2);
            bz0 bz0VarM5341K = iz1.m5341K(c98VarM4224C, k93Var, 0);
            iz1.m5362i(w73Var4, c98VarM4224C, bz0VarM5341K, null, null, 0.0f, false, ot7.m8137c(34.0f, 34.0f, 12), f43365a, bc1.f2451e, bc1.m1005c(0.76f, bc1.f2448b), null, new ff6((byte) 1), null, e72.m2831y(1276529227, new kg6(w73Var5, AbstractC0622qr.m8873b(((Boolean) ef5Var.getValue()).booleanValue() ? 1.0f : 0.0f, x11.m11775L(1.0f, 400.0f, null, 4), "queue_sheet_expansion", k93Var, 3120, 20), bg6Var, list, str, str2, z, t96Var, num2, y73Var, m83Var, y73Var2, w73Var, w73Var2, bz0VarM5341K, w73Var3, z2, w73Var4, c98VarM4224C, ef5Var, (byte) 0), k93Var), k93Var, ((i4 >> 12) & 14) | 907542528, 197040, 17464);
        } else {
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new m83() { // from class: lg6
                @Override // p000.m83
                /* JADX INFO: renamed from: o */
                public final Object mo5o(Object obj, Object obj2) {
                    ((Integer) obj2).getClass();
                    int iM4828F = i15.m4828F(i | 1);
                    int iM4828F2 = i15.m4828F(i2);
                    zg6.m12960b(bg6Var, list, str, str2, z, t96Var, num, z2, y73Var, m83Var, y73Var2, w73Var, w73Var2, w73Var3, w73Var4, w73Var5, (k93) obj, iM4828F, iM4828F2);
                    return dc9.f5870a;
                }
            };
        }
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0053  */
    /* JADX WARN: Code duplicated, block: B:32:0x0055  */
    /* JADX WARN: Code duplicated, block: B:35:0x005e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:36:0x0060  */
    /* JADX WARN: Code duplicated, block: B:37:0x0064  */
    /* JADX WARN: Code duplicated, block: B:40:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:41:0x00ab  */
    /* JADX WARN: Code duplicated, block: B:48:0x0118  */
    /* JADX WARN: Code duplicated, block: B:50:0x0126  */
    /* JADX WARN: Code duplicated, block: B:52:0x014a  */
    /* JADX WARN: Code duplicated, block: B:54:0x015a  */
    /* JADX WARN: Code duplicated, block: B:57:0x0164  */
    /* JADX WARN: Code duplicated, block: B:59:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: c */
    public static final void m12961c(String str, float f, Boolean bool, k93 k93Var, int i, int i2) {
        int i3;
        Boolean bool2;
        int i4;
        boolean z;
        Boolean bool3;
        hj7 hj7VarM6095u;
        Boolean bool4;
        lb5 lb5Var;
        boolean z2;
        lb5 lb5Var2;
        k93Var.m6067d0(-1321447748);
        if ((i & 6) == 0) {
            i3 = (k93Var.m6070f(str) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= k93Var.m6064c(f) ? 32 : 16;
        }
        int i5 = i2 & 4;
        if (i5 == 0) {
            if ((i & 384) == 0) {
                bool2 = bool;
                i3 |= k93Var.m6070f(bool2) ? 256 : 128;
            }
            i4 = i3;
            if ((i4 & 147) != 146) {
                z = true;
            } else {
                z = false;
            }
            if (k93Var.m6053T(i4 & 1, z)) {
                if (i5 != 0) {
                    bool4 = null;
                } else {
                    bool4 = bool2;
                }
                lb5Var = lb5.f19503i;
                ob5 ob5VarM11969p = C0863x8.m11969p(e72.m2814h(ob8.m7970n(lb5Var, f), ot7.m8136b(9.0f)), jo7.m5801h(4280558628L), e65.f7205r);
                s15 s15VarM9036c = qz0.m9036c(fv7.f10109n, false);
                int iHashCode = Long.hashCode(k93Var.f17470T);
                n16 n16VarM6082l = k93Var.m6082l();
                ob5 ob5VarM11941P = C0863x8.m11941P(k93Var, ob5VarM11969p);
                ni1.f23866d.getClass();
                k93Var.m6071f0();
                if (k93Var.f17469S) {
                    k93Var.m6080k(te4.f33812a0);
                } else {
                    k93Var.m6089o0();
                }
                tt4.m10372G(fv7.f10075F, k93Var, s15VarM9036c);
                tt4.m10372G(fv7.f10074E, k93Var, n16VarM6082l);
                tt4.m10372G(fv7.f10076G, k93Var, Integer.valueOf(iHashCode));
                tt4.m10369D(k93Var);
                tt4.m10372G(fv7.f10073D, k93Var, ob5VarM11941P);
                lq3.m6935a(fy5.m3834w(), null, ob8.m7970n(lb5Var, 0.52f * f), f43366b, k93Var, 3120, 0);
                if (str != null || nl8.m7654p0(str)) {
                    z2 = false;
                    lb5Var2 = lb5Var;
                    k93Var.m6065c0(-1393134900);
                } else {
                    k93Var.m6065c0(1617625577);
                    lb5Var2 = lb5Var;
                    l14.m6457d(str, null, ob8.m7960d(lb5Var, 1.0f), null, null, null, tm1.f34371a, 0.0f, null, 0, false, null, k93Var, (i4 & 14) | 12583344, 0, 8056);
                    z2 = false;
                }
                k93Var.m6090p(z2);
                if (bool4 != null) {
                    k93Var.m6065c0(1617629214);
                    tt4.m10380f((i4 >> 6) & 14, k93Var, ds7.m2477S(uz0.f36301a.mo10593a(lb5Var2), "queue_current_indicator"), bool4.booleanValue());
                    k93Var.m6090p(z2);
                } else {
                    k93Var.m6065c0(-1393001972);
                    k93Var.m6090p(z2);
                }
                k93Var.m6090p(true);
                bool3 = bool4;
            } else {
                k93Var.m6056W();
                bool3 = bool2;
            }
            hj7VarM6095u = k93Var.m6095u();
            if (hj7VarM6095u != null) {
                hj7VarM6095u.f12920d = new g20(str, f, bool3, i, i2, (byte) 2);
            }
        }
        i3 |= 384;
        bool2 = bool;
        i4 = i3;
        if ((i4 & 147) != 146) {
            z = true;
        } else {
            z = false;
        }
        if (k93Var.m6053T(i4 & 1, z)) {
            if (i5 != 0) {
                bool4 = null;
            } else {
                bool4 = bool2;
            }
            lb5Var = lb5.f19503i;
            ob5 ob5VarM11969p2 = C0863x8.m11969p(e72.m2814h(ob8.m7970n(lb5Var, f), ot7.m8136b(9.0f)), jo7.m5801h(4280558628L), e65.f7205r);
            s15 s15VarM9036c2 = qz0.m9036c(fv7.f10109n, false);
            int iHashCode2 = Long.hashCode(k93Var.f17470T);
            n16 n16VarM6082l2 = k93Var.m6082l();
            ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var, ob5VarM11969p2);
            ni1.f23866d.getClass();
            k93Var.m6071f0();
            if (k93Var.f17469S) {
                k93Var.m6080k(te4.f33812a0);
            } else {
                k93Var.m6089o0();
            }
            tt4.m10372G(fv7.f10075F, k93Var, s15VarM9036c2);
            tt4.m10372G(fv7.f10074E, k93Var, n16VarM6082l2);
            tt4.m10372G(fv7.f10076G, k93Var, Integer.valueOf(iHashCode2));
            tt4.m10369D(k93Var);
            tt4.m10372G(fv7.f10073D, k93Var, ob5VarM11941P2);
            lq3.m6935a(fy5.m3834w(), null, ob8.m7970n(lb5Var, 0.52f * f), f43366b, k93Var, 3120, 0);
            if (str != null) {
                z2 = false;
                lb5Var2 = lb5Var;
                k93Var.m6065c0(-1393134900);
            } else {
                z2 = false;
                lb5Var2 = lb5Var;
                k93Var.m6065c0(-1393134900);
            }
            k93Var.m6090p(z2);
            if (bool4 != null) {
                k93Var.m6065c0(1617629214);
                tt4.m10380f((i4 >> 6) & 14, k93Var, ds7.m2477S(uz0.f36301a.mo10593a(lb5Var2), "queue_current_indicator"), bool4.booleanValue());
                k93Var.m6090p(z2);
            } else {
                k93Var.m6065c0(-1393001972);
                k93Var.m6090p(z2);
            }
            k93Var.m6090p(true);
            bool3 = bool4;
        } else {
            k93Var.m6056W();
            bool3 = bool2;
        }
        hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new g20(str, f, bool3, i, i2, (byte) 2);
        }
    }

    /* JADX INFO: renamed from: d */
    public static final void m12962d(bg6 bg6Var, boolean z, ob5 ob5Var, k93 k93Var, int i) {
        int i2;
        boolean z2;
        k93 k93Var2 = k93Var;
        k93Var2.m6067d0(-1801021854);
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? k93Var2.m6070f(bg6Var) : k93Var2.m6074h(bg6Var) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= k93Var2.m6072g(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= k93Var2.m6070f(ob5Var) ? 256 : 128;
        }
        if (k93Var2.m6053T(i2 & 1, (i2 & 147) != 146)) {
            ob5 ob5VarM2477S = ds7.m2477S(ob5Var, "queue_current");
            Object objM6051Q = k93Var2.m6051Q();
            C0769up c0769up = ti1.f33974a;
            if (objM6051Q == c0769up) {
                objM6051Q = vs1.f37507g;
                k93Var2.m6083l0(objM6051Q);
            }
            ob5 ob5VarM1243a = bp8.m1243a(ob5VarM2477S, dc9.f5870a, (PointerInputEventHandler) objM6051Q);
            boolean z3 = (i2 & 112) == 32;
            Object objM6051Q2 = k93Var2.m6051Q();
            if (z3 || objM6051Q2 == c0769up) {
                objM6051Q2 = new h20((byte) 22, z);
                k93Var2.m6083l0(objM6051Q2);
            }
            ob5 ob5VarM7531R = ni0.m7531R(e38.m2744b(ob5VarM1243a, false, (y73) objM6051Q2), 24.0f, 0.0f, 2);
            cu7 cu7VarM628a = au7.m628a(r00.f29640a, fv7.f10115t, k93Var2, 48);
            int iHashCode = Long.hashCode(k93Var2.f17470T);
            n16 n16VarM6082l = k93Var2.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var2, ob5VarM7531R);
            ni1.f23866d.getClass();
            k93Var2.m6071f0();
            if (k93Var2.f17469S) {
                k93Var2.m6080k(te4.f33812a0);
            } else {
                k93Var2.m6089o0();
            }
            tt4.m10372G(fv7.f10075F, k93Var2, cu7VarM628a);
            tt4.m10372G(fv7.f10074E, k93Var2, n16VarM6082l);
            tt4.m10372G(fv7.f10076G, k93Var2, Integer.valueOf(iHashCode));
            tt4.m10369D(k93Var2);
            tt4.m10372G(fv7.f10073D, k93Var2, ob5VarM11941P);
            if (bg6Var != null) {
                j39 j39Var = bg6Var.f2618b;
                k93Var2.m6065c0(-86915768);
                m12961c(j39Var.f15655e, 40.0f, Boolean.valueOf(z), k93Var2, ((i2 << 3) & 896) | 48, 0);
                m12967i(j39Var, tc5.m10165h(lb5.f19503i, 14.0f, k93Var2, 1.0f, true), true, k93Var2, j39.f15649n | 384);
                k93Var2.m6090p(false);
                z2 = true;
            } else {
                k93Var2.m6065c0(-86687887);
                pw8.m8565b(ec4.m2880a((dl8) kk8.f18186g.getValue(), new Object[0], k93Var2), null, f43366b, qu4.m8959o(14), null, null, cp4.m1997D(k93Var2), 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var, 24960, 0, 261994);
                k93Var2 = k93Var;
                k93Var2.m6090p(false);
                z2 = true;
            }
            k93Var2.m6090p(z2);
        } else {
            k93Var2.m6056W();
        }
        hj7 hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new fk2(bg6Var, z, ob5Var, i, (byte) 2);
        }
    }

    /* JADX INFO: renamed from: e */
    public static final void m12963e(boolean z, t96 t96Var, Integer num, w73 w73Var, w73 w73Var2, w73 w73Var3, ob5 ob5Var, k93 k93Var, int i) {
        t96 t96Var2;
        k93Var.m6067d0(-1213530395);
        int i2 = i | (k93Var.m6072g(z) ? 4 : 2) | (k93Var.m6066d(t96Var.ordinal()) ? 32 : 16) | (k93Var.m6070f(num) ? 256 : 128) | (k93Var.m6074h(w73Var) ? 2048 : 1024) | (k93Var.m6074h(w73Var2) ? 16384 : 8192) | (k93Var.m6074h(w73Var3) ? 131072 : 65536) | (k93Var.m6070f(ob5Var) ? 1048576 : 524288);
        if (k93Var.m6053T(i2 & 1, (599187 & i2) != 599186)) {
            ob5 ob5VarM2477S = ds7.m2477S(ob8.m7962f(ob5Var, 1.0f), "queue_footer");
            s15 s15VarM9036c = qz0.m9036c(fv7.f10105j, false);
            int iHashCode = Long.hashCode(k93Var.f17470T);
            n16 n16VarM6082l = k93Var.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var, ob5VarM2477S);
            ni1.f23866d.getClass();
            k93Var.m6071f0();
            boolean z2 = k93Var.f17469S;
            dc4 dc4Var = te4.f33812a0;
            if (z2) {
                k93Var.m6080k(dc4Var);
            } else {
                k93Var.m6089o0();
            }
            qh1 qh1Var = fv7.f10075F;
            tt4.m10372G(qh1Var, k93Var, s15VarM9036c);
            qh1 qh1Var2 = fv7.f10074E;
            tt4.m10372G(qh1Var2, k93Var, n16VarM6082l);
            Integer numValueOf = Integer.valueOf(iHashCode);
            qh1 qh1Var3 = fv7.f10076G;
            tt4.m10372G(qh1Var3, k93Var, numValueOf);
            tt4.m10369D(k93Var);
            qh1 qh1Var4 = fv7.f10073D;
            tt4.m10372G(qh1Var4, k93Var, ob5VarM11941P);
            uz0 uz0Var = uz0.f36301a;
            lb5 lb5Var = lb5.f19503i;
            ob5 ob5VarM2477S2 = ds7.m2477S(uz0Var.mo10593a(lb5Var), "queue_footer_fade");
            Object objM6051Q = k93Var.m6051Q();
            if (objM6051Q == ti1.f33974a) {
                objM6051Q = new ec6((byte) 21);
                k93Var.m6083l0(objM6051Q);
            }
            qz0.m9034a(ld0.m6765r(ob5VarM2477S2, (y73) objM6051Q), k93Var, 0);
            ob5 ob5VarM7532S = ni0.m7532S(j15.m5470z(ob8.m7962f(lb5Var, 1.0f)), 20.0f, 60.0f, 20.0f, 18.0f);
            xc1 xc1VarM11457a = wc1.m11457a(r00.f29642c, fv7.f10117v, k93Var, 0);
            int iHashCode2 = Long.hashCode(k93Var.f17470T);
            n16 n16VarM6082l2 = k93Var.m6082l();
            ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var, ob5VarM7532S);
            k93Var.m6071f0();
            if (k93Var.f17469S) {
                k93Var.m6080k(dc4Var);
            } else {
                k93Var.m6089o0();
            }
            tt4.m10372G(qh1Var, k93Var, xc1VarM11457a);
            tt4.m10372G(qh1Var2, k93Var, n16VarM6082l2);
            ml1.m7232t(iHashCode2, k93Var, qh1Var3, k93Var);
            tt4.m10372G(qh1Var4, k93Var, ob5VarM11941P2);
            ob5 ob5VarM7962f = ob8.m7962f(lb5Var, 1.0f);
            cu7 cu7VarM628a = au7.m628a(new C0964zz(9.0f, true, new fr2((byte) 3)), fv7.f10114s, k93Var, 6);
            int iHashCode3 = Long.hashCode(k93Var.f17470T);
            n16 n16VarM6082l3 = k93Var.m6082l();
            ob5 ob5VarM11941P3 = C0863x8.m11941P(k93Var, ob5VarM7962f);
            k93Var.m6071f0();
            if (k93Var.f17469S) {
                k93Var.m6080k(dc4Var);
            } else {
                k93Var.m6089o0();
            }
            tt4.m10372G(qh1Var, k93Var, cu7VarM628a);
            tt4.m10372G(qh1Var2, k93Var, n16VarM6082l3);
            ml1.m7232t(iHashCode3, k93Var, qh1Var3, k93Var);
            tt4.m10372G(qh1Var4, k93Var, ob5VarM11941P3);
            String strM2880a = ec4.m2880a((dl8) ok8.f25753Q0.getValue(), new Object[0], k93Var);
            pr3 pr3VarM9399q = rq4.m9399q();
            eu7 eu7Var = eu7.f8415a;
            m12964f(strM2880a, pr3VarM9399q, z, w73Var, ds7.m2477S(eu7Var.mo2574b(lb5Var, 1.0f, true), "queue_shuffle"), k93Var, ((i2 << 6) & 896) | (i2 & 7168));
            t96Var2 = t96Var;
            m12964f(ec4.m2880a((dl8) ok8.f25720A.getValue(), new Object[0], k93Var), t96Var2 == t96.f33584k ? tt4.m10400z() : qr4.m8918u(), t96Var2 != t96.f33582i, w73Var2, ds7.m2477S(eu7Var.mo2574b(lb5Var, 1.0f, true), "queue_repeat"), k93Var, (i2 >> 3) & 7168);
            String strM2880a2 = ec4.m2880a((dl8) tk8.f34223A0.getValue(), new Object[0], k93Var);
            pr3 pr3VarM8125e = i15.f13607a;
            if (pr3VarM8125e == null) {
                or3 or3Var = new or3("Outlined.Timer", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                int i3 = hi9.f12865a;
                te8 te8Var = new te8(bc1.f2448b);
                vk1 vk1Var = new vk1((byte) 14);
                vk1Var.m11052F(15.0f, 1.0f);
                vk1Var.m11047A(9.0f);
                vk1Var.m11061O(2.0f);
                vk1Var.m11048B(6.0f);
                vk1Var.m11060N(1.0f);
                vk1Var.m11064w();
                vk1Var.m11052F(11.0f, 14.0f);
                vk1Var.m11048B(2.0f);
                vk1Var.m11060N(8.0f);
                vk1Var.m11048B(-2.0f);
                vk1Var.m11060N(14.0f);
                vk1Var.m11064w();
                vk1Var.m11052F(19.03f, 7.39f);
                vk1Var.m11050D(1.42f, -1.42f);
                vk1Var.m11066y(-0.43f, -0.51f, -0.9f, -0.99f, -1.41f, -1.41f);
                vk1Var.m11050D(-1.42f, 1.42f);
                vk1Var.m11065x(16.07f, 4.74f, 14.12f, 4.0f, 12.0f, 4.0f);
                vk1Var.m11066y(-4.97f, 0.0f, -9.0f, 4.03f, -9.0f, 9.0f);
                vk1Var.m11056J(4.02f, 9.0f, 9.0f, 9.0f);
                vk1Var.m11056J(9.0f, -4.03f, 9.0f, -9.0f);
                vk1Var.m11065x(21.0f, 10.88f, 20.26f, 8.93f, 19.03f, 7.39f);
                vk1Var.m11064w();
                vk1Var.m11052F(12.0f, 20.0f);
                vk1Var.m11066y(-3.87f, 0.0f, -7.0f, -3.13f, -7.0f, -7.0f);
                vk1Var.m11056J(3.13f, -7.0f, 7.0f, -7.0f);
                vk1Var.m11056J(7.0f, 3.13f, 7.0f, 7.0f);
                vk1Var.m11055I(15.87f, 20.0f, 12.0f, 20.0f);
                vk1Var.m11064w();
                or3.m8122d(or3Var, (ArrayList) vk1Var.f37208i, te8Var);
                pr3VarM8125e = or3Var.m8125e();
                i15.f13607a = pr3VarM8125e;
            }
            m12964f(strM2880a2, pr3VarM8125e, num != null, w73Var3, ds7.m2477S(eu7Var.mo2574b(lb5Var, 1.0f, true), "queue_timer"), k93Var, (i2 >> 6) & 7168);
            ov6.m8196x(k93Var, true, true, true);
        } else {
            t96Var2 = t96Var;
            k93Var.m6056W();
        }
        hj7 hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new xy4(z, t96Var2, num, w73Var, w73Var2, w73Var3, ob5Var, i);
        }
    }

    /* JADX INFO: renamed from: f */
    public static final void m12964f(String str, pr3 pr3Var, boolean z, w73 w73Var, ob5 ob5Var, k93 k93Var, int i) {
        String str2;
        int i2;
        w73 w73Var2;
        k93 k93Var2 = k93Var;
        k93Var2.m6067d0(-2069356112);
        if ((i & 6) == 0) {
            str2 = str;
            i2 = (k93Var2.m6070f(str2) ? 4 : 2) | i;
        } else {
            str2 = str;
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= k93Var2.m6070f(pr3Var) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= k93Var2.m6072g(z) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            w73Var2 = w73Var;
            i2 |= k93Var2.m6074h(w73Var2) ? 2048 : 1024;
        } else {
            w73Var2 = w73Var;
        }
        if ((i & 24576) == 0) {
            i2 |= k93Var2.m6070f(ob5Var) ? 16384 : 8192;
        }
        if (k93Var2.m6053T(i2 & 1, (i2 & 9363) != 9362)) {
            ob5 ob5VarM11969p = C0863x8.m11969p(e72.m2814h(ob8.m7964h(ob5Var, 72.0f), ot7.m8136b(17.0f)), jo7.m5801h(z ? 4281348144L : 4279966491L), e65.f7205r);
            long j = bc1.f2451e;
            ob5 ob5VarM2498q = ds7.m2498q(kg3.m6292o(ob5VarM11969p, 0.5f, bc1.m1005c(0.07f, j), ot7.m8136b(17.0f)), false, null, new tr7(0), w73Var2, 11);
            boolean z2 = (i2 & 896) == 256;
            Object objM6051Q = k93Var2.m6051Q();
            if (z2 || objM6051Q == ti1.f33974a) {
                objM6051Q = new h20((byte) 23, z);
                k93Var2.m6083l0(objM6051Q);
            }
            ob5 ob5VarM2744b = e38.m2744b(ob5VarM2498q, false, (y73) objM6051Q);
            xc1 xc1VarM11457a = wc1.m11457a(r00.f29643d, fv7.f10118w, k93Var2, 54);
            int iHashCode = Long.hashCode(k93Var2.f17470T);
            n16 n16VarM6082l = k93Var2.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var2, ob5VarM2744b);
            ni1.f23866d.getClass();
            k93Var2.m6071f0();
            if (k93Var2.f17469S) {
                k93Var2.m6080k(te4.f33812a0);
            } else {
                k93Var2.m6089o0();
            }
            tt4.m10372G(fv7.f10075F, k93Var2, xc1VarM11457a);
            tt4.m10372G(fv7.f10074E, k93Var2, n16VarM6082l);
            tt4.m10372G(fv7.f10076G, k93Var2, Integer.valueOf(iHashCode));
            tt4.m10369D(k93Var2);
            tt4.m10372G(fv7.f10073D, k93Var2, ob5VarM11941P);
            long j2 = f43366b;
            long j3 = z ? j : j2;
            lb5 lb5Var = lb5.f19503i;
            lq3.m6935a(pr3Var, null, ob8.m7970n(lb5Var, 24.0f), j3, k93Var2, ((i2 >> 3) & 14) | 432, 0);
            xo4.m12268c(k93Var2, ob8.m7964h(lb5Var, 5.0f));
            pw8.m8565b(str2, null, z ? j : j2, qu4.m8959o(12), null, null, cp4.m1997D(k93Var2), 0L, null, null, 0L, 2, false, 1, 0, null, null, k93Var, (i2 & 14) | 24576, 24960, 241514);
            k93Var2 = k93Var;
            k93Var2.m6090p(true);
        } else {
            k93Var2.m6056W();
        }
        hj7 hj7VarM6095u = k93Var2.m6095u();
        if (hj7VarM6095u != null) {
            hj7VarM6095u.f12920d = new co0(str, pr3Var, z, w73Var, ob5Var, i);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:32:0x0087  */
    /* JADX WARN: Code duplicated, block: B:34:0x008d  */
    /* JADX WARN: Code duplicated, block: B:37:0x0097  */
    /* JADX WARN: Code duplicated, block: B:40:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:50:0x00cd  */
    /* JADX INFO: renamed from: g */
    public static final void m12965g(String str, k93 k93Var, int i) {
        C0239gd c0239gd;
        hj7 hj7VarM6095u;
        ae2 ae2Var;
        lb5 lb5Var;
        int iHashCode;
        k93Var.m6067d0(-771913958);
        int i2 = (k93Var.m6070f(str) ? 4 : 2) | i;
        if (k93Var.m6053T(i2 & 1, (i2 & 3) != 2)) {
            String lowerCase = nl8.m7639L0(str).toString().toLowerCase(Locale.ROOT);
            lowerCase.getClass();
            switch (lowerCase) {
                case "apple_music":
                    ae2Var = (ae2) ud2.f35471m.getValue();
                    lb5Var = lb5.f19503i;
                    xo4.m12268c(k93Var, ob8.m7974r(lb5Var, 6.0f));
                    iHashCode = lowerCase.hashCode();
                    if (iHashCode == -2099156736 ? !lowerCase.equals("apple_music") : !(iHashCode == -470191349 ? lowerCase.equals("applemusic") : iHashCode == 93029210 && lowerCase.equals("apple"))) {
                        k93Var.m6065c0(-833136907);
                        vv6.m11118d(hr3.m4698b(ae2Var, k93Var, 0), ec4.m2880a((dl8) tk8.f34240J.getValue(), new Object[]{str}, k93Var), ob8.m7970n(lb5Var, 13.0f), null, null, 0.0f, null, k93Var, 392, 120);
                        k93Var.m6090p(false);
                    } else {
                        k93Var.m6065c0(-833310972);
                        lq3.m6936b(hr3.m4698b(ae2Var, k93Var, 0), ec4.m2880a((dl8) tk8.f34242K.getValue(), new Object[0], k93Var), ob8.m7970n(lb5Var, 13.0f), bc1.f2451e, k93Var, 3464, 0);
                        k93Var.m6090p(false);
                    }
                    break;
                case "spotify":
                    ae2Var = (ae2) ud2.f35477s.getValue();
                    lb5Var = lb5.f19503i;
                    xo4.m12268c(k93Var, ob8.m7974r(lb5Var, 6.0f));
                    iHashCode = lowerCase.hashCode();
                    if (iHashCode == -2099156736) {
                        k93Var.m6065c0(-833310972);
                        lq3.m6936b(hr3.m4698b(ae2Var, k93Var, 0), ec4.m2880a((dl8) tk8.f34242K.getValue(), new Object[0], k93Var), ob8.m7970n(lb5Var, 13.0f), bc1.f2451e, k93Var, 3464, 0);
                        k93Var.m6090p(false);
                    } else {
                        k93Var.m6065c0(-833310972);
                        lq3.m6936b(hr3.m4698b(ae2Var, k93Var, 0), ec4.m2880a((dl8) tk8.f34242K.getValue(), new Object[0], k93Var), ob8.m7970n(lb5Var, 13.0f), bc1.f2451e, k93Var, 3464, 0);
                        k93Var.m6090p(false);
                    }
                    break;
                case "telegram":
                    ae2Var = (ae2) ud2.f35478t.getValue();
                    lb5Var = lb5.f19503i;
                    xo4.m12268c(k93Var, ob8.m7974r(lb5Var, 6.0f));
                    iHashCode = lowerCase.hashCode();
                    if (iHashCode == -2099156736) {
                        k93Var.m6065c0(-833310972);
                        lq3.m6936b(hr3.m4698b(ae2Var, k93Var, 0), ec4.m2880a((dl8) tk8.f34242K.getValue(), new Object[0], k93Var), ob8.m7970n(lb5Var, 13.0f), bc1.f2451e, k93Var, 3464, 0);
                        k93Var.m6090p(false);
                    } else {
                        k93Var.m6065c0(-833310972);
                        lq3.m6936b(hr3.m4698b(ae2Var, k93Var, 0), ec4.m2880a((dl8) tk8.f34242K.getValue(), new Object[0], k93Var), ob8.m7970n(lb5Var, 13.0f), bc1.f2451e, k93Var, 3464, 0);
                        k93Var.m6090p(false);
                    }
                    break;
                case "applemusic":
                    ae2Var = (ae2) ud2.f35471m.getValue();
                    lb5Var = lb5.f19503i;
                    xo4.m12268c(k93Var, ob8.m7974r(lb5Var, 6.0f));
                    iHashCode = lowerCase.hashCode();
                    if (iHashCode == -2099156736 ? !lowerCase.equals("apple_music") : !(iHashCode == -470191349 ? lowerCase.equals("applemusic") : iHashCode == 93029210 && lowerCase.equals("apple"))) {
                        k93Var.m6065c0(-833136907);
                        vv6.m11118d(hr3.m4698b(ae2Var, k93Var, 0), ec4.m2880a((dl8) tk8.f34240J.getValue(), new Object[]{str}, k93Var), ob8.m7970n(lb5Var, 13.0f), null, null, 0.0f, null, k93Var, 392, 120);
                        k93Var.m6090p(false);
                    } else {
                        k93Var.m6065c0(-833310972);
                        lq3.m6936b(hr3.m4698b(ae2Var, k93Var, 0), ec4.m2880a((dl8) tk8.f34242K.getValue(), new Object[0], k93Var), ob8.m7970n(lb5Var, 13.0f), bc1.f2451e, k93Var, 3464, 0);
                        k93Var.m6090p(false);
                    }
                    break;
                case "soundcloud":
                    ae2Var = (ae2) ud2.f35476r.getValue();
                    lb5Var = lb5.f19503i;
                    xo4.m12268c(k93Var, ob8.m7974r(lb5Var, 6.0f));
                    iHashCode = lowerCase.hashCode();
                    if (iHashCode == -2099156736) {
                        k93Var.m6065c0(-833310972);
                        lq3.m6936b(hr3.m4698b(ae2Var, k93Var, 0), ec4.m2880a((dl8) tk8.f34242K.getValue(), new Object[0], k93Var), ob8.m7970n(lb5Var, 13.0f), bc1.f2451e, k93Var, 3464, 0);
                        k93Var.m6090p(false);
                    } else {
                        k93Var.m6065c0(-833310972);
                        lq3.m6936b(hr3.m4698b(ae2Var, k93Var, 0), ec4.m2880a((dl8) tk8.f34242K.getValue(), new Object[0], k93Var), ob8.m7970n(lb5Var, 13.0f), bc1.f2451e, k93Var, 3464, 0);
                        k93Var.m6090p(false);
                    }
                    break;
                case "apple":
                    ae2Var = (ae2) ud2.f35471m.getValue();
                    lb5Var = lb5.f19503i;
                    xo4.m12268c(k93Var, ob8.m7974r(lb5Var, 6.0f));
                    iHashCode = lowerCase.hashCode();
                    if (iHashCode == -2099156736 ? !lowerCase.equals("apple_music") : !(iHashCode == -470191349 ? lowerCase.equals("applemusic") : iHashCode == 93029210 && lowerCase.equals("apple"))) {
                        k93Var.m6065c0(-833136907);
                        vv6.m11118d(hr3.m4698b(ae2Var, k93Var, 0), ec4.m2880a((dl8) tk8.f34240J.getValue(), new Object[]{str}, k93Var), ob8.m7970n(lb5Var, 13.0f), null, null, 0.0f, null, k93Var, 392, 120);
                        k93Var.m6090p(false);
                    } else {
                        k93Var.m6065c0(-833310972);
                        lq3.m6936b(hr3.m4698b(ae2Var, k93Var, 0), ec4.m2880a((dl8) tk8.f34242K.getValue(), new Object[0], k93Var), ob8.m7970n(lb5Var, 13.0f), bc1.f2451e, k93Var, 3464, 0);
                        k93Var.m6090p(false);
                    }
                    break;
                default:
                    hj7VarM6095u = k93Var.m6095u();
                    if (hj7VarM6095u != null) {
                        c0239gd = new C0239gd(str, i, (byte) 13);
                    }
            }
        }
        k93Var.m6056W();
        hj7VarM6095u = k93Var.m6095u();
        if (hj7VarM6095u != null) {
            c0239gd = new C0239gd(str, i, (byte) 14);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: h */
    public static final void m12966h(String str, String str2, w73 w73Var, w73 w73Var2, w73 w73Var3, k93 k93Var, int i) {
        ob5 ob5VarM1243a;
        long j;
        nk3 nk3Var;
        qh1 qh1Var;
        float f;
        lb5 lb5Var;
        k93 k93Var2 = k93Var;
        k93Var2.m6067d0(1987249411);
        int i2 = i | (k93Var2.m6070f(str) ? 4 : 2) | (k93Var2.m6070f(str2) ? 32 : 16) | (k93Var2.m6074h(w73Var) ? 256 : 128) | (k93Var2.m6074h(w73Var2) ? 2048 : 1024) | (k93Var2.m6074h(w73Var3) ? 16384 : 8192);
        if (k93Var2.m6053T(i2 & 1, (i2 & 9363) != 9362)) {
            ef5 ef5VarM4851u = i15.m4851u(w73Var2, k93Var2);
            ef5 ef5VarM4851u2 = i15.m4851u(w73Var3, k93Var);
            ob5 ob5VarM8834C = lb5.f19503i;
            if (w73Var3 == null) {
                k93Var2.m6065c0(-1513752597);
                k93Var2.m6090p(false);
                ob5VarM1243a = ob5VarM8834C;
            } else {
                k93Var2.m6065c0(-1513751476);
                boolean zM6070f = k93Var2.m6070f(ef5VarM4851u2) | k93Var2.m6070f(ef5VarM4851u);
                Object objM6051Q = k93Var2.m6051Q();
                if (zM6070f || objM6051Q == ti1.f33974a) {
                    objM6051Q = new gw3(ef5VarM4851u2, ef5VarM4851u, (byte) 1);
                    k93Var2.m6083l0(objM6051Q);
                }
                ob5VarM1243a = bp8.m1243a(ob5VarM8834C, dc9.f5870a, (PointerInputEventHandler) objM6051Q);
                k93Var2.m6090p(false);
            }
            ob5 ob5VarMo6714D = ob8.m7964h(ob8.m7962f(ob5VarM8834C, 1.0f), 45.0f).mo6714D(ob5VarM1243a);
            s15 s15VarM9036c = qz0.m9036c(fv7.f10109n, false);
            int iHashCode = Long.hashCode(k93Var2.f17470T);
            n16 n16VarM6082l = k93Var2.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var2, ob5VarMo6714D);
            ni1.f23866d.getClass();
            k93Var2.m6071f0();
            boolean z = k93Var2.f17469S;
            dc4 dc4Var = te4.f33812a0;
            if (z) {
                k93Var2.m6080k(dc4Var);
            } else {
                k93Var2.m6089o0();
            }
            qh1 qh1Var2 = fv7.f10075F;
            tt4.m10372G(qh1Var2, k93Var2, s15VarM9036c);
            qh1 qh1Var3 = fv7.f10074E;
            tt4.m10372G(qh1Var3, k93Var2, n16VarM6082l);
            Integer numValueOf = Integer.valueOf(iHashCode);
            qh1 qh1Var4 = fv7.f10076G;
            tt4.m10372G(qh1Var4, k93Var2, numValueOf);
            tt4.m10369D(k93Var2);
            qh1 qh1Var5 = fv7.f10073D;
            tt4.m10372G(qh1Var5, k93Var2, ob5VarM11941P);
            ob5 ob5VarM2814h = e72.m2814h(ob8.m7971o(ob5VarM8834C, 36.0f, 4.0f), ot7.m8136b(2.0f));
            long j2 = bc1.f2451e;
            long jM1005c = bc1.m1005c(0.48f, j2);
            nk3 nk3Var2 = e65.f7205r;
            qz0.m9034a(C0863x8.m11969p(ob5VarM2814h, jM1005c, nk3Var2), k93Var2, 0);
            k93Var2.m6090p(true);
            ob5 ob5VarM2477S = ds7.m2477S(ob8.m7964h(ob8.m7962f(ob5VarM8834C, 1.0f), 56.0f), "queue_source");
            if (w73Var != null) {
                k93Var2.m6065c0(319113860);
                nk3Var = nk3Var2;
                qh1Var = qh1Var4;
                f = 36.0f;
                j = j2;
                ob5VarM8834C = qp4.m8834C(ob5VarM8834C, 0.98f, false, ec4.m2880a((dl8) kk8.f18126A.getValue(), new Object[0], k93Var2), new tr7(0), w73Var, 2);
                lb5Var = ob5VarM8834C;
                k93Var2.m6090p(false);
            } else {
                j = j2;
                nk3Var = nk3Var2;
                qh1Var = qh1Var4;
                f = 36.0f;
                lb5Var = ob5VarM8834C;
                k93Var2.m6065c0(-1513719669);
                k93Var2.m6090p(false);
            }
            ob5 ob5VarM7531R = ni0.m7531R(ob5VarM2477S.mo6714D(ob5VarM8834C), 24.0f, 0.0f, 2);
            cu7 cu7VarM628a = au7.m628a(r00.f29640a, fv7.f10115t, k93Var2, 48);
            int iHashCode2 = Long.hashCode(k93Var2.f17470T);
            n16 n16VarM6082l2 = k93Var2.m6082l();
            ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var2, ob5VarM7531R);
            k93Var2.m6071f0();
            if (k93Var2.f17469S) {
                k93Var2.m6080k(dc4Var);
            } else {
                k93Var2.m6089o0();
            }
            tt4.m10372G(qh1Var2, k93Var2, cu7VarM628a);
            tt4.m10372G(qh1Var3, k93Var2, n16VarM6082l2);
            ml1.m7232t(iHashCode2, k93Var2, qh1Var, k93Var2);
            tt4.m10372G(qh1Var5, k93Var2, ob5VarM11941P2);
            m12961c(str2, f, null, k93Var2, ((i2 >> 3) & 14) | 48, 4);
            if4 if4VarM10165h = tc5.m10165h(lb5Var, 14.0f, k93Var2, 1.0f, true);
            xc1 xc1VarM11457a = wc1.m11457a(r00.f29642c, fv7.f10117v, k93Var2, 0);
            int iHashCode3 = Long.hashCode(k93Var2.f17470T);
            n16 n16VarM6082l3 = k93Var2.m6082l();
            ob5 ob5VarM11941P3 = C0863x8.m11941P(k93Var2, if4VarM10165h);
            k93Var2.m6071f0();
            if (k93Var2.f17469S) {
                k93Var2.m6080k(
                /*  JADX ERROR: Method code generation error
                    jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x020f: INVOKE (r9v0 'k93Var2' k93), (r18v0 w73) VIRTUAL call: k93.k(w73):void A[MD:(w73):void (m)] (LINE:528) in method: zg6.h(java.lang.String, java.lang.String, w73, w73, w73, k93, int):void, file: classes.dex
                    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                    	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                    	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                    	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                    	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                    	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                    	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:291)
                    	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:270)
                    	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
                    	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
                    	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
                    	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:183)
                    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
                    	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                    	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:258)
                    Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r18v0 w73
                    	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
                    */
                /*
                    Method dump skipped, instruction units count: 788
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: p000.zg6.m12966h(java.lang.String, java.lang.String, w73, w73, w73, k93, int):void");
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r2v4 */
            /* JADX WARN: Type inference failed for: r2v5, types: [boolean, int] */
            /* JADX WARN: Type inference failed for: r2v7 */
            /* JADX INFO: renamed from: i */
            public static final void m12967i(j39 j39Var, if4 if4Var, boolean z, k93 k93Var, int i) {
                int i2;
                k93 k93Var2;
                ?? r2;
                j39 j39Var2 = j39Var;
                k93 k93Var3 = k93Var;
                k93Var3.m6067d0(2136454635);
                if ((i & 6) == 0) {
                    i2 = ((i & 8) == 0 ? k93Var3.m6070f(j39Var2) : k93Var3.m6074h(j39Var2) ? 4 : 2) | i;
                } else {
                    i2 = i;
                }
                if ((i & 48) == 0) {
                    i2 |= k93Var3.m6070f(if4Var) ? 32 : 16;
                }
                if ((i & 384) == 0) {
                    i2 |= k93Var3.m6072g(z) ? 256 : 128;
                }
                if (k93Var3.m6053T(i2 & 1, (i2 & 147) != 146)) {
                    xc1 xc1VarM11457a = wc1.m11457a(new C0964zz(3.0f, true, new fr2((byte) 3)), fv7.f10117v, k93Var3, 6);
                    int iHashCode = Long.hashCode(k93Var3.f17470T);
                    n16 n16VarM6082l = k93Var3.m6082l();
                    ob5 ob5VarM11941P = C0863x8.m11941P(k93Var3, if4Var);
                    ni1.f23866d.getClass();
                    k93Var3.m6071f0();
                    boolean z2 = k93Var3.f17469S;
                    dc4 dc4Var = te4.f33812a0;
                    if (z2) {
                        k93Var3.m6080k(dc4Var);
                    } else {
                        k93Var3.m6089o0();
                    }
                    qh1 qh1Var = fv7.f10075F;
                    tt4.m10372G(qh1Var, k93Var3, xc1VarM11457a);
                    qh1 qh1Var2 = fv7.f10074E;
                    tt4.m10372G(qh1Var2, k93Var3, n16VarM6082l);
                    Integer numValueOf = Integer.valueOf(iHashCode);
                    qh1 qh1Var3 = fv7.f10076G;
                    tt4.m10372G(qh1Var3, k93Var3, numValueOf);
                    tt4.m10369D(k93Var3);
                    qh1 qh1Var4 = fv7.f10073D;
                    tt4.m10372G(qh1Var4, k93Var3, ob5VarM11941P);
                    k93Var3.m6065c0(-1513404623);
                    String strM2880a = j39Var2.f15653c;
                    if (nl8.m7654p0(strM2880a)) {
                        strM2880a = ec4.m2880a((dl8) tk8.f34229D0.getValue(), new Object[0], k93Var3);
                    }
                    k93Var3.m6090p(false);
                    long jM1005c = bc1.f2451e;
                    if (!z) {
                        jM1005c = bc1.m1005c(0.93f, jM1005c);
                    }
                    pw8.m8565b(strM2880a, null, jM1005c, qu4.m8959o(15), null, z ? p13.f26603o : p13.f26601m, cp4.m1997D(k93Var3), 0L, null, null, 0L, 2, false, 1, 0, null, null, k93Var3, 24576, 24960, 241450);
                    cu7 cu7VarM628a = au7.m628a(r00.f29640a, fv7.f10115t, k93Var3, 48);
                    int iHashCode2 = Long.hashCode(k93Var3.f17470T);
                    n16 n16VarM6082l2 = k93Var3.m6082l();
                    ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var3, lb5.f19503i);
                    k93Var3.m6071f0();
                    if (k93Var3.f17469S) {
                        k93Var3.m6080k(dc4Var);
                    } else {
                        k93Var3.m6089o0();
                    }
                    tt4.m10372G(qh1Var, k93Var3, cu7VarM628a);
                    tt4.m10372G(qh1Var2, k93Var3, n16VarM6082l2);
                    ml1.m7232t(iHashCode2, k93Var3, qh1Var3, k93Var3);
                    tt4.m10372G(qh1Var4, k93Var3, ob5VarM11941P2);
                    k93Var3.m6065c0(-616896010);
                    j39Var2 = j39Var;
                    String strM2880a2 = j39Var2.f15654d;
                    if (nl8.m7654p0(strM2880a2)) {
                        r2 = 0;
                        strM2880a2 = ec4.m2880a((dl8) cj8.f4481l0.getValue(), new Object[0], k93Var3);
                    } else {
                        r2 = 0;
                    }
                    k93Var3.m6090p(r2);
                    String str = strM2880a2;
                    pw8.m8565b(str, new if4(1.0f, r2), f43366b, qu4.m8959o(12), null, null, cp4.m1997D(k93Var3), 0L, null, null, 0L, 2, false, 1, 0, null, null, k93Var3, 24960, 24960, 241512);
                    k93 k93Var4 = k93Var3;
                    m12965g(j39Var2.f15652b, k93Var4, r2);
                    k93Var4.m6090p(true);
                    k93Var4.m6090p(true);
                    k93Var2 = k93Var4;
                } else {
                    k93Var3.m6056W();
                    k93Var2 = k93Var3;
                }
                hj7 hj7VarM6095u = k93Var2.m6095u();
                if (hj7VarM6095u != null) {
                    hj7VarM6095u.f12920d = new fk2(j39Var2, if4Var, z, i, (byte) 3);
                }
            }

            /* JADX INFO: renamed from: j */
            public static final void m12968j(bg6 bg6Var, String str, int i, List list, mm7 mm7Var, ud7 ud7Var, y73 y73Var, m83 m83Var, k93 k93Var, int i2) {
                mm7 mm7Var2;
                ud7 ud7Var2;
                k93 k93Var2;
                String str2;
                hj7 hj7VarM6095u;
                mg6 mg6Var;
                k93Var.m6067d0(-612956030);
                int i3 = i2 | ((i2 & 8) == 0 ? k93Var.m6070f(bg6Var) : k93Var.m6074h(bg6Var) ? 4 : 2) | (k93Var.m6070f(str) ? 32 : 16) | (k93Var.m6066d(i) ? 256 : 128) | (k93Var.m6070f(list) ? 2048 : 1024) | (k93Var.m6070f(mm7Var) ? 16384 : 8192) | (k93Var.m6074h(ud7Var) ? 131072 : 65536) | (k93Var.m6074h(y73Var) ? 1048576 : 524288) | (k93Var.m6074h(m83Var) ? 8388608 : 4194304);
                if (k93Var.m6053T(i3 & 1, (4793491 & i3) != 4793490)) {
                    lb5 lb5Var = lb5.f19503i;
                    if (bg6Var == null) {
                        k93Var.m6065c0(1628143892);
                        xo4.m12268c(k93Var, ob8.m7964h(ob8.m7962f(lb5Var, 1.0f), 64.0f));
                        k93Var.m6090p(false);
                        hj7VarM6095u = k93Var.m6095u();
                        if (hj7VarM6095u == null) {
                            return;
                        } else {
                            mg6Var = new mg6(bg6Var, str, i, list, mm7Var, ud7Var, y73Var, m83Var, i2, (byte) 0);
                        }
                    } else {
                        ud7Var2 = ud7Var;
                        j39 j39Var = bg6Var.f2618b;
                        k93Var.m6065c0(1628216928);
                        k93Var.m6090p(false);
                        k93Var.m6065c0(-640212366);
                        String strM2880a = j39Var.f15653c;
                        if (nl8.m7654p0(strM2880a)) {
                            strM2880a = ec4.m2880a((dl8) tk8.f34229D0.getValue(), new Object[0], k93Var);
                        }
                        k93Var.m6090p(false);
                        ef5 ef5VarM4851u = i15.m4851u(m83Var, k93Var);
                        ob5 ob5VarM2477S = ds7.m2477S(ob8.m7964h(ob8.m7962f(lb5Var, 1.0f), 64.0f), "queue_row_" + str);
                        String strM2880a2 = ec4.m2880a((dl8) kk8.f18173Z.getValue(), new Object[]{strM2880a}, k93Var);
                        tr7 tr7Var = new tr7(0);
                        int i4 = i3 & 112;
                        boolean z = ((3670016 & i3) == 1048576) | (i4 == 32);
                        Object objM6051Q = k93Var.m6051Q();
                        C0769up c0769up = ti1.f33974a;
                        if (z || objM6051Q == c0769up) {
                            objM6051Q = new hy3((byte) 1, y73Var, str);
                            k93Var.m6083l0(objM6051Q);
                        }
                        ob5 ob5VarM2498q = ds7.m2498q(ob5VarM2477S, false, strM2880a2, tr7Var, (w73) objM6051Q, 9);
                        int i5 = i3 & 57344;
                        boolean z2 = ((i3 & 896) == 256) | ((i3 & 7168) == 2048) | (i5 == 16384) | ((i3 & 29360128) == 8388608) | (i4 == 32);
                        Object objM6051Q2 = k93Var.m6051Q();
                        if (z2 || objM6051Q2 == c0769up) {
                            objM6051Q2 = new ng6(i, list, mm7Var, m83Var, str);
                            k93Var.m6083l0(objM6051Q2);
                        }
                        ob5 ob5VarM7533T = ni0.m7533T(e38.m2744b(ob5VarM2498q, true, (y73) objM6051Q2), 8.0f, 0.0f, 0.0f, 0.0f, 14);
                        cu7 cu7VarM628a = au7.m628a(r00.f29640a, fv7.f10115t, k93Var, 48);
                        int iHashCode = Long.hashCode(k93Var.f17470T);
                        n16 n16VarM6082l = k93Var.m6082l();
                        ob5 ob5VarM11941P = C0863x8.m11941P(k93Var, ob5VarM7533T);
                        ni1.f23866d.getClass();
                        k93Var.m6071f0();
                        boolean z3 = k93Var.f17469S;
                        dc4 dc4Var = te4.f33812a0;
                        if (z3) {
                            k93Var.m6080k(dc4Var);
                        } else {
                            k93Var.m6089o0();
                        }
                        qh1 qh1Var = fv7.f10075F;
                        tt4.m10372G(qh1Var, k93Var, cu7VarM628a);
                        qh1 qh1Var2 = fv7.f10074E;
                        tt4.m10372G(qh1Var2, k93Var, n16VarM6082l);
                        Integer numValueOf = Integer.valueOf(iHashCode);
                        qh1 qh1Var3 = fv7.f10076G;
                        tt4.m10372G(qh1Var3, k93Var, numValueOf);
                        tt4.m10369D(k93Var);
                        qh1 qh1Var4 = fv7.f10073D;
                        tt4.m10372G(qh1Var4, k93Var, ob5VarM11941P);
                        mm7Var2 = mm7Var;
                        k93Var2 = k93Var;
                        str2 = str;
                        m12961c(j39Var.f15655e, 40.0f, null, k93Var2, 48, 4);
                        m12967i(j39Var, tc5.m10165h(lb5Var, 12.0f, k93Var2, 1.0f, true), false, k93Var2, j39.f15649n | 384);
                        ob5 ob5VarM2477S2 = ds7.m2477S(ob8.m7971o(lb5Var, 50.0f, 56.0f), "queue_drag_" + str2);
                        Object[] objArr = {str2, mm7Var2, ud7Var2};
                        boolean zM6074h = (i5 == 16384) | (i4 == 32) | k93Var2.m6074h(ud7Var2) | k93Var2.m6070f(ef5VarM4851u);
                        Object objM6051Q3 = k93Var2.m6051Q();
                        if (zM6074h || objM6051Q3 == c0769up) {
                            objM6051Q3 = new yg6(mm7Var2, str2, ud7Var2, ef5VarM4851u);
                            k93Var2.m6083l0(objM6051Q3);
                        }
                        ob5 ob5VarM1245c = bp8.m1245c(ob5VarM2477S2, objArr, (PointerInputEventHandler) objM6051Q3);
                        s15 s15VarM9036c = qz0.m9036c(fv7.f10109n, false);
                        int iHashCode2 = Long.hashCode(k93Var2.f17470T);
                        n16 n16VarM6082l2 = k93Var2.m6082l();
                        ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var2, ob5VarM1245c);
                        k93Var2.m6071f0();
                        if (k93Var2.f17469S) {
                            k93Var2.m6080k(dc4Var);
                        } else {
                            k93Var2.m6089o0();
                        }
                        tt4.m10372G(qh1Var, k93Var2, s15VarM9036c);
                        tt4.m10372G(qh1Var2, k93Var2, n16VarM6082l2);
                        ml1.m7232t(iHashCode2, k93Var2, qh1Var3, k93Var2);
                        tt4.m10372G(qh1Var4, k93Var2, ob5VarM11941P2);
                        ob5 ob5VarM7970n = ob8.m7970n(lb5Var, 19.0f);
                        Object objM6051Q4 = k93Var2.m6051Q();
                        if (objM6051Q4 == c0769up) {
                            objM6051Q4 = new ec6((byte) 22);
                            k93Var2.m6083l0(objM6051Q4);
                        }
                        z14.m12803a(ob5VarM7970n, (y73) objM6051Q4, k93Var2, 54);
                        k93Var2.m6090p(true);
                        k93Var2.m6090p(true);
                    }
                    hj7VarM6095u.f12920d = mg6Var;
                }
                mm7Var2 = mm7Var;
                ud7Var2 = ud7Var;
                k93Var2 = k93Var;
                str2 = str;
                k93Var2.m6056W();
                hj7VarM6095u = k93Var2.m6095u();
                if (hj7VarM6095u != null) {
                    mg6Var = new mg6(bg6Var, str2, i, list, mm7Var2, ud7Var2, y73Var, m83Var, i2, (byte) 1);
                    hj7VarM6095u.f12920d = mg6Var;
                }
            }
        }
