package p000;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e47 implements n83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f7116i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ Object f7117j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ Object f7118k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ Object f7119l;

    public /* synthetic */ e47(ep9 ep9Var, y73 y73Var, ef5 ef5Var) {
        this.f7116i = (byte) 6;
        this.f7117j = ep9Var;
        this.f7119l = y73Var;
        this.f7118k = ef5Var;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x010e  */
    /* JADX WARN: Code duplicated, block: B:31:0x0118  */
    /* JADX WARN: Code duplicated, block: B:34:0x0152  */
    /* JADX WARN: Code duplicated, block: B:35:0x0156  */
    /* JADX WARN: Code duplicated, block: B:38:0x0167  */
    /* JADX WARN: Code duplicated, block: B:39:0x018b  */
    @Override // p000.n83
    /* JADX INFO: renamed from: g */
    public final Object mo25g(Object obj, Object obj2, Object obj3) {
        k93 k93Var;
        C0769up c0769up;
        y73 y73Var;
        long jM5801h;
        k93 k93Var2;
        byte b = this.f7116i;
        lb5 lb5Var = lb5.f19503i;
        dc4 dc4Var = te4.f33812a0;
        float f = 1.0f;
        C0769up c0769up2 = ti1.f33974a;
        dc9 dc9Var = dc9.f5870a;
        boolean z = false;
        Object obj4 = this.f7118k;
        Object obj5 = this.f7119l;
        Object obj6 = this.f7117j;
        switch (b) {
            case 0:
                qh1 qh1Var = fv7.f10073D;
                qh1 qh1Var2 = fv7.f10076G;
                qh1 qh1Var3 = fv7.f10074E;
                qh1 qh1Var4 = fv7.f10075F;
                z37 z37Var = (z37) obj6;
                ArrayList arrayList = (ArrayList) obj4;
                y73 y73Var2 = (y73) obj5;
                k93 k93Var3 = (k93) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((yc1) obj).getClass();
                if (k93Var3.m6053T(iIntValue & 1, (iIntValue & 17) != 16)) {
                    ob5 ob5VarM4228G = gp4.m4228G(ni0.m7531R(ob8.m7962f(lb5Var, 1.0f), 8.0f, 0.0f, 2));
                    xc1 xc1VarM11457a = wc1.m11457a(r00.f29642c, fv7.f10117v, k93Var3, 0);
                    int iHashCode = Long.hashCode(k93Var3.f17470T);
                    n16 n16VarM6082l = k93Var3.m6082l();
                    ob5 ob5VarM11941P = C0863x8.m11941P(k93Var3, ob5VarM4228G);
                    ni1.f23866d.getClass();
                    k93Var3.m6071f0();
                    if (k93Var3.f17469S) {
                        k93Var3.m6080k(dc4Var);
                    } else {
                        k93Var3.m6089o0();
                    }
                    tt4.m10372G(qh1Var4, k93Var3, xc1VarM11457a);
                    tt4.m10372G(qh1Var3, k93Var3, n16VarM6082l);
                    ml1.m7232t(iHashCode, k93Var3, qh1Var2, k93Var3);
                    tt4.m10372G(qh1Var, k93Var3, ob5VarM11941P);
                    k93Var3.m6065c0(266893909);
                    Iterator it = z37.f42801n.iterator();
                    while (it.hasNext()) {
                        z37 z37Var2 = (z37) it.next();
                        boolean z2 = z37Var2 == z37Var;
                        boolean zContains = arrayList.contains(z37Var2);
                        ob5 ob5VarM7962f = ob8.m7962f(lb5Var, 1.0f);
                        mt7 mt7Var = ot7.f26218a;
                        ob5 ob5VarM2814h = e72.m2814h(ob5VarM7962f, mt7Var);
                        tr7 tr7Var = new tr7(3);
                        z37 z37Var3 = z37Var;
                        boolean zM6070f = k93Var3.m6070f(y73Var2) | k93Var3.m6066d(z37Var2.ordinal());
                        Object objM6051Q = k93Var3.m6051Q();
                        if (zM6070f || objM6051Q == c0769up2) {
                            objM6051Q = new my6(y73Var2, z37Var2, (byte) 2);
                            k93Var3.m6083l0(objM6051Q);
                        }
                        Iterator it2 = it;
                        boolean z3 = z2;
                        y73 y73Var3 = y73Var2;
                        qh1 qh1Var5 = qh1Var2;
                        ob5 ob5VarM7531R = ni0.m7531R(ob8.m7966j(C0863x8.m11969p(ni0.m7531R(hz0.m4742C0(ob5VarM2814h, z2, zContains, tr7Var, (w73) objM6051Q, 8), 0.0f, 4.0f, 1), z3 ? i47.f13750f : bc1.f2454h, mt7Var), 40.0f, 0.0f, 2), 8.0f, 0.0f, 2);
                        cu7 cu7VarM628a = au7.m628a(new C0964zz(6.0f, true, new fr2((byte) 3)), fv7.f10115t, k93Var3, 54);
                        ArrayList arrayList2 = arrayList;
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
                        tt4.m10372G(qh1Var4, k93Var3, cu7VarM628a);
                        tt4.m10372G(qh1Var3, k93Var3, n16VarM6082l2);
                        ml1.m7232t(iHashCode2, k93Var3, qh1Var5, k93Var3);
                        tt4.m10372G(qh1Var, k93Var3, ob5VarM11941P2);
                        if (z3) {
                            k93Var3.m6065c0(1924697004);
                            k93 k93Var4 = k93Var3;
                            lq3.m6935a(hz0.m4781o0(), null, ob8.m7970n(lb5Var, 16.0f), bc1.f2451e, k93Var4, 3504, 0);
                            k93Var = k93Var4;
                            k93Var.m6090p(false);
                        } else {
                            k93Var = k93Var3;
                            k93Var.m6065c0(1924827111);
                            xo4.m12268c(k93Var, ob8.m7974r(lb5Var, 16.0f));
                            k93Var.m6090p(false);
                        }
                        pw8.m8565b(i47.m4876h(z37Var2), null, (zContains || z3) ? bc1.f2451e : i47.f13746b, qu4.m8959o(14), null, null, cp4.m1997D(k93Var), 0L, null, null, qu4.m8959o(20), 0, false, 0, 0, null, null, k93Var, 24576, 48, 259946);
                        k93Var.m6090p(true);
                        z37Var = z37Var3;
                        k93Var3 = k93Var;
                        arrayList = arrayList2;
                        y73Var2 = y73Var3;
                        qh1Var2 = qh1Var5;
                        it = it2;
                    }
                    k93 k93Var5 = k93Var3;
                    k93Var5.m6090p(false);
                    k93Var5.m6090p(true);
                } else {
                    k93Var3.m6056W();
                }
                break;
            case 1:
                bz0 bz0Var = (bz0) obj6;
                w73 w73Var = (w73) obj4;
                w73 w73Var2 = (w73) obj5;
                k93 k93Var6 = (k93) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((yc1) obj).getClass();
                if (k93Var6.m6053T(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    ob5 ob5VarM7531R2 = ni0.m7531R(j15.m5470z(ob8.m7962f(lb5Var, 1.0f)), 28.0f, 0.0f, 2);
                    xc1 xc1VarM11457a2 = wc1.m11457a(r00.f29642c, fv7.f10117v, k93Var6, 0);
                    int iHashCode3 = Long.hashCode(k93Var6.f17470T);
                    n16 n16VarM6082l3 = k93Var6.m6082l();
                    ob5 ob5VarM11941P3 = C0863x8.m11941P(k93Var6, ob5VarM7531R2);
                    ni1.f23866d.getClass();
                    k93Var6.m6071f0();
                    if (k93Var6.f17469S) {
                        k93Var6.m6080k(dc4Var);
                    } else {
                        k93Var6.m6089o0();
                    }
                    qh1 qh1Var6 = fv7.f10075F;
                    tt4.m10372G(qh1Var6, k93Var6, xc1VarM11457a2);
                    qh1 qh1Var7 = fv7.f10074E;
                    tt4.m10372G(qh1Var7, k93Var6, n16VarM6082l3);
                    Integer numValueOf = Integer.valueOf(iHashCode3);
                    qh1 qh1Var8 = fv7.f10076G;
                    tt4.m10372G(qh1Var8, k93Var6, numValueOf);
                    tt4.m10369D(k93Var6);
                    qh1 qh1Var9 = fv7.f10073D;
                    tt4.m10372G(qh1Var9, k93Var6, ob5VarM11941P3);
                    ob5 ob5VarM7533T = ni0.m7533T(ob8.m7962f(lb5Var, 1.0f), 0.0f, 22.0f, 0.0f, 22.0f, 5);
                    s15 s15VarM9036c = qz0.m9036c(fv7.f10109n, false);
                    int iHashCode4 = Long.hashCode(k93Var6.f17470T);
                    n16 n16VarM6082l4 = k93Var6.m6082l();
                    ob5 ob5VarM11941P4 = C0863x8.m11941P(k93Var6, ob5VarM7533T);
                    k93Var6.m6071f0();
                    if (k93Var6.f17469S) {
                        k93Var6.m6080k(dc4Var);
                    } else {
                        k93Var6.m6089o0();
                    }
                    tt4.m10372G(qh1Var6, k93Var6, s15VarM9036c);
                    tt4.m10372G(qh1Var7, k93Var6, n16VarM6082l4);
                    ml1.m7232t(iHashCode4, k93Var6, qh1Var8, k93Var6);
                    tt4.m10372G(qh1Var9, k93Var6, ob5VarM11941P4);
                    qz0.m9034a(C0863x8.m11969p(e72.m2814h(ob8.m7971o(lb5Var, 36.0f, 3.0f), ot7.m8136b(2.0f)), jo7.m5801h(4285295724L), e65.f7205r), k93Var6, 0);
                    k93Var6.m6090p(true);
                    pr3 pr3VarM8125e = j15.f15500G;
                    if (pr3VarM8125e == null) {
                        or3 or3Var = new or3("Outlined.CardGiftcard", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
                        int i = hi9.f12865a;
                        te8 te8Var = new te8(bc1.f2448b);
                        vk1 vk1Var = new vk1((byte) 14);
                        vk1Var.m11052F(20.0f, 6.0f);
                        vk1Var.m11048B(-2.18f);
                        vk1Var.m11066y(0.11f, -0.31f, 0.18f, -0.65f, 0.18f, -1.0f);
                        vk1Var.m11066y(0.0f, -1.66f, -1.34f, -3.0f, -3.0f, -3.0f);
                        vk1Var.m11066y(-1.05f, 0.0f, -1.96f, 0.54f, -2.5f, 1.35f);
                        vk1Var.m11050D(-0.5f, 0.67f);
                        vk1Var.m11050D(-0.5f, -0.68f);
                        vk1Var.m11065x(10.96f, 2.54f, 10.05f, 2.0f, 9.0f, 2.0f);
                        vk1Var.m11065x(7.34f, 2.0f, 6.0f, 3.34f, 6.0f, 5.0f);
                        vk1Var.m11066y(0.0f, 0.35f, 0.07f, 0.69f, 0.18f, 1.0f);
                        vk1Var.m11049C(4.0f, 6.0f);
                        vk1Var.m11066y(-1.11f, 0.0f, -1.99f, 0.89f, -1.99f, 2.0f);
                        vk1Var.m11049C(2.0f, 19.0f);
                        vk1Var.m11066y(0.0f, 1.11f, 0.89f, 2.0f, 2.0f, 2.0f);
                        vk1Var.m11048B(16.0f);
                        vk1Var.m11066y(1.11f, 0.0f, 2.0f, -0.89f, 2.0f, -2.0f);
                        vk1Var.m11049C(22.0f, 8.0f);
                        vk1Var.m11066y(0.0f, -1.11f, -0.89f, -2.0f, -2.0f, -2.0f);
                        vk1Var.m11064w();
                        vk1Var.m11052F(15.0f, 4.0f);
                        vk1Var.m11066y(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
                        vk1Var.m11056J(-0.45f, 1.0f, -1.0f, 1.0f);
                        vk1Var.m11056J(-1.0f, -0.45f, -1.0f, -1.0f);
                        vk1Var.m11056J(0.45f, -1.0f, 1.0f, -1.0f);
                        vk1Var.m11064w();
                        vk1Var.m11052F(9.0f, 4.0f);
                        vk1Var.m11066y(0.55f, 0.0f, 1.0f, 0.45f, 1.0f, 1.0f);
                        vk1Var.m11056J(-0.45f, 1.0f, -1.0f, 1.0f);
                        vk1Var.m11056J(-1.0f, -0.45f, -1.0f, -1.0f);
                        vk1Var.m11056J(0.45f, -1.0f, 1.0f, -1.0f);
                        vk1Var.m11064w();
                        vk1Var.m11052F(20.0f, 19.0f);
                        vk1Var.m11049C(4.0f, 19.0f);
                        vk1Var.m11061O(-2.0f);
                        vk1Var.m11048B(16.0f);
                        vk1Var.m11061O(2.0f);
                        vk1Var.m11064w();
                        vk1Var.m11052F(20.0f, 14.0f);
                        vk1Var.m11049C(4.0f, 14.0f);
                        vk1Var.m11049C(4.0f, 8.0f);
                        vk1Var.m11048B(5.08f);
                        vk1Var.m11049C(7.0f, 10.83f);
                        vk1Var.m11049C(8.62f, 12.0f);
                        vk1Var.m11049C(12.0f, 7.4f);
                        vk1Var.m11050D(3.38f, 4.6f);
                        vk1Var.m11049C(17.0f, 10.83f);
                        vk1Var.m11049C(14.92f, 8.0f);
                        vk1Var.m11049C(20.0f, 8.0f);
                        vk1Var.m11061O(6.0f);
                        vk1Var.m11064w();
                        or3.m8122d(or3Var, (ArrayList) vk1Var.f37208i, te8Var);
                        pr3VarM8125e = or3Var.m8125e();
                        j15.f15500G = pr3VarM8125e;
                    }
                    String strM2880a = ec4.m2880a((dl8) bk8.f2863g.getValue(), new Object[0], k93Var6);
                    boolean zM6070f2 = k93Var6.m6070f(bz0Var) | k93Var6.m6070f(w73Var) | k93Var6.m6070f(w73Var2);
                    Object objM6051Q2 = k93Var6.m6051Q();
                    if (zM6070f2 || objM6051Q2 == c0769up2) {
                        objM6051Q2 = new C0274hb(w73Var2, bz0Var, w73Var, (byte) 18);
                        k93Var6.m6083l0(objM6051Q2);
                    }
                    bv4.m1336d(0, (w73) objM6051Q2, k93Var6, pr3VarM8125e, strM2880a);
                    k93Var6.m6065c0(-290248391);
                    k93Var6.m6090p(false);
                    k93Var6.m6065c0(-290220430);
                    k93Var6.m6090p(false);
                    k93Var6.m6065c0(-290097267);
                    k93Var6.m6090p(false);
                    xo4.m12268c(k93Var6, ob8.m7964h(lb5Var, 32.0f));
                    k93Var6.m6090p(true);
                } else {
                    k93Var6.m6056W();
                }
                break;
            case 2:
                String str = (String) obj6;
                yi4 yi4Var = (yi4) obj4;
                ef5 ef5Var = (ef5) obj5;
                k93 k93Var7 = (k93) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                ((pg4) obj).getClass();
                if (k93Var7.m6053T(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                    String strM2880a2 = ec4.m2880a((dl8) cj8.f4421F.getValue(), new Object[0], k93Var7);
                    boolean z4 = str == null;
                    boolean zM6070f3 = k93Var7.m6070f(yi4Var);
                    Object objM6051Q3 = k93Var7.m6051Q();
                    if (zM6070f3 || objM6051Q3 == c0769up2) {
                        objM6051Q3 = new bi3(yi4Var, ef5Var, (byte) 4);
                        k93Var7.m6083l0(objM6051Q3);
                    }
                    o67.m7805c(strM2880a2, z4, (w73) objM6051Q3, k93Var7, 0);
                } else {
                    k93Var7.m6056W();
                }
                break;
            case 3:
                y77 y77Var = (y77) obj6;
                w73 w73Var3 = (w73) obj4;
                o77 o77Var = (o77) obj5;
                k93 k93Var8 = (k93) obj2;
                int iIntValue4 = ((Integer) obj3).intValue();
                ((tz0) obj).getClass();
                if (k93Var8.m6053T(iIntValue4 & 1, (iIntValue4 & 17) != 16)) {
                    boolean z5 = !y77Var.f41468j;
                    ob5 ob5VarM11969p = C0863x8.m11969p(ob8.m7960d(lb5Var, 1.0f), bc1.m1005c(0.12f, bc1.f2451e), e65.f7205r);
                    boolean zM6070f4 = k93Var8.m6070f(w73Var3) | k93Var8.m6074h(o77Var);
                    Object objM6051Q4 = k93Var8.m6051Q();
                    if (zM6070f4 || objM6051Q4 == c0769up2) {
                        objM6051Q4 = new p77(w73Var3, o77Var, (byte) 2);
                        k93Var8.m6083l0(objM6051Q4);
                    }
                    qp4.m8843b((w73) objM6051Q4, ob5VarM11969p, z5, null, null, jo7.f16531e, k93Var8, 196656, 24);
                } else {
                    k93Var8.m6056W();
                }
                break;
            case 4:
                n19 n19Var = (n19) obj6;
                q19 q19Var = (q19) obj4;
                w73 w73Var4 = (w73) obj5;
                k93 k93Var9 = (k93) obj2;
                int iIntValue5 = ((Integer) obj3).intValue();
                ((InterfaceC0883xs) obj).getClass();
                if (k93Var9.m6053T(iIntValue5 & 1, (iIntValue5 & 17) != 16)) {
                    boolean zM6074h = k93Var9.m6074h(q19Var);
                    Object objM6051Q5 = k93Var9.m6051Q();
                    if (zM6074h || objM6051Q5 == c0769up2) {
                        objM6051Q5 = new tz6(1, q19Var, q19.class, "setReportReason", "setReportReason(Lcom/skiy/lane/data/model/CommentReportReason;)V", 0, (byte) 27);
                        k93Var9.m6083l0(objM6051Q5);
                    }
                    y73 y73Var4 = (y73) ((x83) objM6051Q5);
                    boolean zM6074h2 = k93Var9.m6074h(q19Var);
                    Object objM6051Q6 = k93Var9.m6051Q();
                    if (zM6074h2 || objM6051Q6 == c0769up2) {
                        objM6051Q6 = new tz6(1, q19Var, q19.class, "setReportDetails", "setReportDetails(Ljava/lang/String;)V", 0, (byte) 28);
                        k93Var9.m6083l0(objM6051Q6);
                    }
                    y73 y73Var5 = (y73) ((x83) objM6051Q6);
                    boolean zM6074h3 = k93Var9.m6074h(q19Var);
                    Object objM6051Q7 = k93Var9.m6051Q();
                    if (zM6074h3 || objM6051Q7 == c0769up2) {
                        objM6051Q7 = new bs7(0, q19Var, q19.class, "submitReport", "submitReport()V", 0, (byte) 15);
                        k93Var9.m6083l0(objM6051Q7);
                    }
                    fe1.m3465a(n19Var, y73Var4, y73Var5, (w73) ((x83) objM6051Q7), w73Var4, null, k93Var9, n19.f23124g);
                } else {
                    k93Var9.m6056W();
                }
                break;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                kp9 kp9Var = (kp9) obj6;
                w73 w73Var5 = (w73) obj4;
                w73 w73Var6 = (w73) obj5;
                k93 k93Var10 = (k93) obj2;
                int iIntValue6 = ((Integer) obj3).intValue();
                ((pg4) obj).getClass();
                if (k93Var10.m6053T(iIntValue6 & 1, (iIntValue6 & 17) != 16)) {
                    ob5 ob5VarM7533T2 = ni0.m7533T(ob8.m7962f(lb5Var, 1.0f), 0.0f, 12.0f, 0.0f, 0.0f, 13);
                    xc1 xc1VarM11457a3 = wc1.m11457a(r00.f29642c, fv7.f10118w, k93Var10, 48);
                    int iHashCode5 = Long.hashCode(k93Var10.f17470T);
                    n16 n16VarM6082l5 = k93Var10.m6082l();
                    ob5 ob5VarM11941P5 = C0863x8.m11941P(k93Var10, ob5VarM7533T2);
                    ni1.f23866d.getClass();
                    k93Var10.m6071f0();
                    if (k93Var10.f17469S) {
                        k93Var10.m6080k(dc4Var);
                    } else {
                        k93Var10.m6089o0();
                    }
                    tt4.m10372G(fv7.f10075F, k93Var10, xc1VarM11457a3);
                    tt4.m10372G(fv7.f10074E, k93Var10, n16VarM6082l5);
                    tt4.m10372G(fv7.f10076G, k93Var10, Integer.valueOf(iHashCode5));
                    tt4.m10369D(k93Var10);
                    tt4.m10372G(fv7.f10073D, k93Var10, ob5VarM11941P5);
                    pw8.m8565b(dp9.m2443b(kp9Var.f18448i, (dl8) gj8.f11255b0.getValue(), k93Var10, 0), null, jp9.f16649b, qu4.m8959o(14), null, null, cp4.m1997D(k93Var10), 0L, null, new ir8(3), 0L, 0, false, 0, 0, null, null, k93Var10, 24960, 0, 260970);
                    qp4.m8843b(kp9Var.f18449j ? w73Var5 : w73Var6, null, false, null, null, b04.f1918p, k93Var10, 196608, 30);
                    k93Var10.m6090p(true);
                } else {
                    k93Var10.m6056W();
                }
                break;
            default:
                qh1 qh1Var10 = fv7.f10073D;
                qh1 qh1Var11 = fv7.f10076G;
                qh1 qh1Var12 = fv7.f10074E;
                qh1 qh1Var13 = fv7.f10075F;
                ep9 ep9Var = (ep9) obj6;
                y73 y73Var6 = (y73) obj5;
                ef5 ef5Var2 = (ef5) obj4;
                k93 k93Var11 = (k93) obj2;
                int iIntValue7 = ((Integer) obj3).intValue();
                ((yc1) obj).getClass();
                if (k93Var11.m6053T(iIntValue7 & 1, (iIntValue7 & 17) != 16)) {
                    lb5 lb5Var2 = lb5.f19503i;
                    ob5 ob5VarM4228G2 = gp4.m4228G(ni0.m7531R(lb5Var2, 7.0f, 0.0f, 2));
                    xc1 xc1VarM11457a4 = wc1.m11457a(r00.f29642c, fv7.f10117v, k93Var11, 0);
                    C0769up c0769up3 = c0769up2;
                    int iHashCode6 = Long.hashCode(k93Var11.f17470T);
                    n16 n16VarM6082l6 = k93Var11.m6082l();
                    ob5 ob5VarM11941P6 = C0863x8.m11941P(k93Var11, ob5VarM4228G2);
                    ni1.f23866d.getClass();
                    k93Var11.m6071f0();
                    if (k93Var11.f17469S) {
                        k93Var11.m6080k(dc4Var);
                    } else {
                        k93Var11.m6089o0();
                    }
                    tt4.m10372G(qh1Var13, k93Var11, xc1VarM11457a4);
                    tt4.m10372G(qh1Var12, k93Var11, n16VarM6082l6);
                    ml1.m7232t(iHashCode6, k93Var11, qh1Var11, k93Var11);
                    tt4.m10372G(qh1Var10, k93Var11, ob5VarM11941P6);
                    k93Var11.m6065c0(-1537423577);
                    for (ep9 ep9Var2 : ep9.f8179l) {
                        ob5 ob5VarM2814h2 = e72.m2814h(ob8.m7962f(lb5Var2, f), ot7.f26218a);
                        boolean z6 = ep9Var2 == ep9Var ? true : z;
                        tr7 tr7Var2 = new tr7(3);
                        boolean zM6066d = k93Var11.m6066d(ep9Var2.ordinal()) | k93Var11.m6066d(ep9Var.ordinal()) | k93Var11.m6070f(y73Var6);
                        Object objM6051Q8 = k93Var11.m6051Q();
                        if (zM6066d) {
                            c0769up = c0769up3;
                        } else {
                            c0769up = c0769up3;
                            if (objM6051Q8 != c0769up) {
                                y73Var = y73Var6;
                            }
                            ob5 ob5VarM4742C0 = hz0.m4742C0(ob5VarM2814h2, z6, false, tr7Var2, (w73) objM6051Q8, 10);
                            if (ep9Var2 == ep9Var) {
                                jM5801h = jo7.m5801h(4279966491L);
                            } else {
                                jM5801h = bc1.f2454h;
                            }
                            ob5 ob5VarM7531R3 = ni0.m7531R(ob8.m7966j(C0863x8.m11969p(ob5VarM4742C0, jM5801h, e65.f7205r), 44.0f, 0.0f, 2), 10.0f, 0.0f, 2);
                            cu7 cu7VarM628a2 = au7.m628a(r00.f29640a, fv7.f10115t, k93Var11, 48);
                            int iHashCode7 = Long.hashCode(k93Var11.f17470T);
                            n16 n16VarM6082l7 = k93Var11.m6082l();
                            ob5 ob5VarM11941P7 = C0863x8.m11941P(k93Var11, ob5VarM7531R3);
                            ni1.f23866d.getClass();
                            k93Var11.m6071f0();
                            if (k93Var11.f17469S) {
                                k93Var11.m6080k(dc4Var);
                            } else {
                                k93Var11.m6089o0();
                            }
                            tt4.m10372G(qh1Var13, k93Var11, cu7VarM628a2);
                            tt4.m10372G(qh1Var12, k93Var11, n16VarM6082l7);
                            ml1.m7232t(iHashCode7, k93Var11, qh1Var11, k93Var11);
                            tt4.m10372G(qh1Var10, k93Var11, ob5VarM11941P7);
                            if (ep9Var2 == ep9Var) {
                                k93Var11.m6065c0(-566475089);
                                k93 k93Var12 = k93Var11;
                                lq3.m6935a(hz0.m4781o0(), null, ob8.m7970n(lb5Var2, 17.0f), bc1.f2451e, k93Var12, 3504, 0);
                                k93Var2 = k93Var12;
                                k93Var2.m6090p(false);
                            } else {
                                k93Var2 = k93Var11;
                                k93Var2.m6065c0(-566471740);
                                xo4.m12268c(k93Var2, ob8.m7974r(lb5Var2, 17.0f));
                                k93Var2.m6090p(false);
                            }
                            pw8.m8565b(jp9.m5830f(ep9Var2, k93Var2), ni0.m7533T(lb5Var2, 6.0f, 0.0f, 0.0f, 0.0f, 14), bc1.f2451e, qu4.m8959o(14), null, null, cp4.m1997D(k93Var2), 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var2, 25008, 0, 261992);
                            k93Var2.m6090p(true);
                            k93Var11 = k93Var2;
                            c0769up3 = c0769up;
                            y73Var6 = y73Var;
                            z = false;
                            f = 1.0f;
                        }
                        y73Var = y73Var6;
                        objM6051Q8 = new g29(ep9Var2, ep9Var, y73Var, ef5Var2, (byte) 3);
                        k93Var11.m6083l0(objM6051Q8);
                        ob5 ob5VarM4742C1 = hz0.m4742C0(ob5VarM2814h2, z6, false, tr7Var2, (w73) objM6051Q8, 10);
                        if (ep9Var2 == ep9Var) {
                            jM5801h = jo7.m5801h(4279966491L);
                        } else {
                            jM5801h = bc1.f2454h;
                        }
                        ob5 ob5VarM7531R4 = ni0.m7531R(ob8.m7966j(C0863x8.m11969p(ob5VarM4742C1, jM5801h, e65.f7205r), 44.0f, 0.0f, 2), 10.0f, 0.0f, 2);
                        cu7 cu7VarM628a3 = au7.m628a(r00.f29640a, fv7.f10115t, k93Var11, 48);
                        int iHashCode8 = Long.hashCode(k93Var11.f17470T);
                        n16 n16VarM6082l8 = k93Var11.m6082l();
                        ob5 ob5VarM11941P8 = C0863x8.m11941P(k93Var11, ob5VarM7531R4);
                        ni1.f23866d.getClass();
                        k93Var11.m6071f0();
                        if (k93Var11.f17469S) {
                            k93Var11.m6080k(dc4Var);
                        } else {
                            k93Var11.m6089o0();
                        }
                        tt4.m10372G(qh1Var13, k93Var11, cu7VarM628a3);
                        tt4.m10372G(qh1Var12, k93Var11, n16VarM6082l8);
                        ml1.m7232t(iHashCode8, k93Var11, qh1Var11, k93Var11);
                        tt4.m10372G(qh1Var10, k93Var11, ob5VarM11941P8);
                        if (ep9Var2 == ep9Var) {
                            k93Var11.m6065c0(-566475089);
                            k93 k93Var13 = k93Var11;
                            lq3.m6935a(hz0.m4781o0(), null, ob8.m7970n(lb5Var2, 17.0f), bc1.f2451e, k93Var13, 3504, 0);
                            k93Var2 = k93Var13;
                            k93Var2.m6090p(false);
                        } else {
                            k93Var2 = k93Var11;
                            k93Var2.m6065c0(-566471740);
                            xo4.m12268c(k93Var2, ob8.m7974r(lb5Var2, 17.0f));
                            k93Var2.m6090p(false);
                        }
                        pw8.m8565b(jp9.m5830f(ep9Var2, k93Var2), ni0.m7533T(lb5Var2, 6.0f, 0.0f, 0.0f, 0.0f, 14), bc1.f2451e, qu4.m8959o(14), null, null, cp4.m1997D(k93Var2), 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var2, 25008, 0, 261992);
                        k93Var2.m6090p(true);
                        k93Var11 = k93Var2;
                        c0769up3 = c0769up;
                        y73Var6 = y73Var;
                        z = false;
                        f = 1.0f;
                    }
                    boolean z7 = z;
                    k93 k93Var14 = k93Var11;
                    k93Var14.m6090p(z7);
                    k93Var14.m6090p(true);
                } else {
                    k93Var11.m6056W();
                }
                break;
        }
        return dc9Var;
    }

    public /* synthetic */ e47(Object obj, Object obj2, Object obj3, byte b) {
        this.f7116i = b;
        this.f7117j = obj;
        this.f7118k = obj2;
        this.f7119l = obj3;
    }
}
