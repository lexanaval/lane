package p000;

import android.os.Build;
import android.view.View;
import com.skiy.lane.R;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class kh4 implements n83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f17900i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ Object f17901j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ Object f17902k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ Object f17903l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ Object f17904m;

    public /* synthetic */ kh4(ob5 ob5Var, jq6 jq6Var, e42 e42Var, String str) {
        this.f17900i = (byte) 12;
        this.f17902k = ob5Var;
        this.f17901j = jq6Var;
        this.f17903l = e42Var;
        this.f17904m = str;
    }

    /* JADX INFO: renamed from: a */
    private final Object m6306a(Object obj, Object obj2, Object obj3) {
        C0769up c0769up;
        jy7 jy7Var = (jy7) this.f17901j;
        z57 z57Var = (z57) this.f17902k;
        n57 n57Var = (n57) this.f17903l;
        ef5 ef5Var = (ef5) this.f17904m;
        k93 k93Var = (k93) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        ((tz0) obj).getClass();
        if (k93Var.m6053T(iIntValue & 1, (iIntValue & 17) != 16)) {
            lb5 lb5Var = lb5.f19503i;
            ob5 ob5VarM7532S = ni0.m7532S(j15.m5440H(ds7.m2477S(ld0.m6747Q(ob8.m7960d(lb5Var, 1.0f), jy7Var, false, 14), "profile_frame_list")), 24.0f, 108.0f, 24.0f, 148.0f);
            xc1 xc1VarM11457a = wc1.m11457a(r00.f29642c, fv7.f10117v, k93Var, 0);
            int iHashCode = Long.hashCode(k93Var.f17470T);
            n16 n16VarM6082l = k93Var.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var, ob5VarM7532S);
            ni1.f23866d.getClass();
            k93Var.m6071f0();
            boolean z = k93Var.f17469S;
            dc4 dc4Var = te4.f33812a0;
            if (z) {
                k93Var.m6080k(dc4Var);
            } else {
                k93Var.m6089o0();
            }
            qh1 qh1Var = fv7.f10075F;
            tt4.m10372G(qh1Var, k93Var, xc1VarM11457a);
            qh1 qh1Var2 = fv7.f10074E;
            tt4.m10372G(qh1Var2, k93Var, n16VarM6082l);
            Integer numValueOf = Integer.valueOf(iHashCode);
            qh1 qh1Var3 = fv7.f10076G;
            tt4.m10372G(qh1Var3, k93Var, numValueOf);
            tt4.m10369D(k93Var);
            qh1 qh1Var4 = fv7.f10073D;
            tt4.m10372G(qh1Var4, k93Var, ob5VarM11941P);
            byte b = z57.f42930u;
            x57.m11881c(z57Var, n57Var, k93Var, b);
            if (z57Var.f42931a) {
                k93Var.m6065c0(1946543981);
                k93Var.m6090p(false);
            } else {
                k93Var.m6065c0(1943441873);
                String str = z57Var.f42935e;
                String str2 = z57Var.f42934d;
                ch0 ch0Var = z57Var.f42937g;
                List list = z57Var.f42938h;
                ob5 ob5VarM7970n = ob8.m7970n(lb5Var, 88.0f);
                bh0 bh0Var = ch0.Companion;
                m15.m7047h(str, str2, ch0Var, list, ob5VarM7970n, k93Var, 25088, 0);
                xo4.m12268c(k93Var, ob8.m7964h(lb5Var, 24.0f));
                mt7 mt7VarM8135a = ot7.m8135a(50);
                ob5 ob5VarM7962f = ob8.m7962f(lb5Var, 1.0f);
                tr7 tr7Var = new tr7(0);
                boolean zM6074h = k93Var.m6074h(n57Var);
                Object objM6051Q = k93Var.m6051Q();
                C0769up c0769up2 = ti1.f33974a;
                if (zM6074h || objM6051Q == c0769up2) {
                    c0769up = c0769up2;
                    uh6 uh6Var = new uh6(0, n57Var, n57.class, "openSlots", "openSlots()V", 0, (byte) 29);
                    k93Var.m6083l0(uh6Var);
                    objM6051Q = uh6Var;
                } else {
                    c0769up = c0769up2;
                }
                ob5 ob5VarM8834C = qp4.m8834C(ob5VarM7962f, 0.985f, false, null, tr7Var, (w73) ((x83) objM6051Q), 6);
                long j = bc1.f2451e;
                e72.m2809c(null, mt7VarM8135a, ob5VarM8834C, null, bc1.m1005c(0.015f, j), zl5.f43545f, k93Var, 221190, 8);
                xo4.m12268c(k93Var, ob8.m7964h(lb5Var, 20.0f));
                fy5.m3815d(null, 0.0f, bc1.m1005c(0.07f, j), k93Var, 384, 3);
                xo4.m12268c(k93Var, ob8.m7964h(lb5Var, 24.0f));
                x57.m11884f(ec4.m2880a((dl8) tj8.f34076A0.getValue(), new Object[0], k93Var), null, k93Var, 0);
                xo4.m12268c(k93Var, ob8.m7964h(lb5Var, 22.0f));
                x57.m11890l(z57Var, new ch0(eh0.f7670k, (List) null, 6), ec4.m2880a((dl8) tj8.f34172y0.getValue(), new Object[0], k93Var), n57Var, ob8.m7970n(lb5Var, 88.0f), k93Var, b | 24640);
                ob5 ob5VarM8180h = ov6.m8180h(lb5Var, 24.0f, k93Var, lb5Var, 1.0f);
                cu7 cu7VarM628a = au7.m628a(r00.f29640a, fv7.f10115t, k93Var, 48);
                int iHashCode2 = Long.hashCode(k93Var.f17470T);
                n16 n16VarM6082l2 = k93Var.m6082l();
                ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var, ob5VarM8180h);
                k93Var.m6071f0();
                if (k93Var.f17469S) {
                    k93Var.m6080k(dc4Var);
                } else {
                    k93Var.m6089o0();
                }
                tt4.m10372G(qh1Var, k93Var, cu7VarM628a);
                tt4.m10372G(qh1Var2, k93Var, n16VarM6082l2);
                ml1.m7232t(iHashCode2, k93Var, qh1Var3, k93Var);
                tt4.m10372G(qh1Var4, k93Var, ob5VarM11941P2);
                x57.m11885g(ec4.m2880a((dl8) tk8.f34246M.getValue(), new Object[0], k93Var), null, 0L, 14, false, k93Var, 3072, 22);
                xo4.m12268c(k93Var, new if4(1.0f, true));
                String strM2880a = ec4.m2880a((dl8) gk8.f11346E0.getValue(), new Object[0], k93Var);
                long j2 = x57.f39770b;
                q03 q03VarM1997D = cp4.m1997D(k93Var);
                long jM8959o = qu4.m8959o(12);
                tr7 tr7Var2 = new tr7(0);
                boolean zM6074h2 = k93Var.m6074h(n57Var);
                Object objM6051Q2 = k93Var.m6051Q();
                if (zM6074h2 || objM6051Q2 == c0769up) {
                    objM6051Q2 = new zj5(n57Var, (byte) 21);
                    k93Var.m6083l0(objM6051Q2);
                }
                pw8.m8565b(strM2880a, ni0.m7531R(qp4.m8834C(lb5Var, 0.0f, false, null, tr7Var2, (w73) objM6051Q2, 7), 0.0f, 10.0f, 1), j2, jM8959o, null, null, q03VarM1997D, 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var, 24960, 0, 261992);
                k93Var = k93Var;
                k93Var.m6090p(true);
                xo4.m12268c(k93Var, ob8.m7964h(lb5Var, 14.0f));
                x57.m11889k(x57.m11897s().size(), e72.m2831y(1301420319, new r57(z57Var, n57Var, (byte) 1), k93Var), k93Var, 48);
                xo4.m12268c(k93Var, ob8.m7964h(lb5Var, 28.0f));
                x57.m11884f(ec4.m2880a((dl8) bk8.f2881p.getValue(), new Object[0], k93Var), null, k93Var, 0);
                x57.m11885g("Premium", null, j2, 14, false, k93Var, 3462, 18);
                xo4.m12268c(k93Var, ob8.m7964h(lb5Var, 22.0f));
                x57.m11889k(6, e72.m2831y(159771656, new fo0(z57Var, n57Var, ef5Var, (byte) 3), k93Var), k93Var, 54);
                k93Var.m6090p(false);
            }
            k93Var.m6090p(true);
        } else {
            k93Var.m6056W();
        }
        return dc9.f5870a;
    }

    /* JADX INFO: renamed from: e */
    private final Object m6307e(Object obj, Object obj2, Object obj3) {
        w73 w73Var;
        w73 w73Var2 = (w73) this.f17901j;
        bz0 bz0Var = (bz0) this.f17902k;
        w73 w73Var3 = (w73) this.f17903l;
        w73 w73Var4 = (w73) this.f17904m;
        k93 k93Var = (k93) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        ((yc1) obj).getClass();
        if (k93Var.m6053T(iIntValue & 1, (iIntValue & 17) != 16)) {
            C0769up c0769up = ti1.f33974a;
            if (w73Var2 == null) {
                k93Var.m6065c0(1794839891);
                k93Var.m6090p(false);
                w73Var = null;
            } else {
                k93Var.m6065c0(1794839892);
                boolean zM6070f = k93Var.m6070f(bz0Var) | k93Var.m6070f(w73Var3) | k93Var.m6070f(w73Var2);
                Object objM6051Q = k93Var.m6051Q();
                if (zM6070f || objM6051Q == c0769up) {
                    objM6051Q = new C0274hb(w73Var2, bz0Var, w73Var3, (byte) 19);
                    k93Var.m6083l0(objM6051Q);
                }
                k93Var.m6090p(false);
                w73Var = (w73) objM6051Q;
            }
            k93Var.m6065c0(1794911315);
            k93Var.m6090p(false);
            ob5 ob5VarM5470z = j15.m5470z(lb5.f19503i);
            boolean zM6070f2 = k93Var.m6070f(bz0Var) | k93Var.m6070f(w73Var3) | k93Var.m6070f(w73Var4);
            Object objM6051Q2 = k93Var.m6051Q();
            if (zM6070f2 || objM6051Q2 == c0769up) {
                objM6051Q2 = new C0274hb(w73Var4, bz0Var, w73Var3, (byte) 20);
                k93Var.m6083l0(objM6051Q2);
            }
            s05.m9506e((w73) objM6051Q2, ob5VarM5470z, w73Var, null, k93Var, 0);
        } else {
            k93Var.m6056W();
        }
        return dc9.f5870a;
    }

    /* JADX INFO: renamed from: h */
    private final Object m6308h(Object obj, Object obj2, Object obj3) {
        fj0 fj0Var = (fj0) this.f17901j;
        String str = (String) this.f17902k;
        y73 y73Var = (y73) this.f17903l;
        w73 w73Var = (w73) this.f17904m;
        ob5 ob5Var = (ob5) obj;
        k93 k93Var = (k93) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        ob5Var.getClass();
        if ((iIntValue & 6) == 0) {
            iIntValue |= k93Var.m6070f(ob5Var) ? 4 : 2;
        }
        if (k93Var.m6053T(iIntValue & 1, (iIntValue & 19) != 18)) {
            ej0 ej0Var = fj0.Companion;
            yq0.m12705a(fj0Var, ob5Var, str, y73Var, w73Var, null, false, k93Var, (iIntValue << 3) & 112, 96);
        } else {
            k93Var.m6056W();
        }
        return dc9.f5870a;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x018f  */
    /* JADX WARN: Code duplicated, block: B:30:0x0193  */
    /* JADX WARN: Code duplicated, block: B:33:0x01b6  */
    /* JADX WARN: Code duplicated, block: B:34:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:37:0x01f3  */
    /* JADX WARN: Code duplicated, block: B:38:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:41:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:42:0x0201  */
    /* JADX WARN: Code duplicated, block: B:45:0x0209  */
    /* JADX WARN: Code duplicated, block: B:46:0x020e  */
    /* JADX WARN: Code duplicated, block: B:49:0x0237  */
    /* JADX WARN: Code duplicated, block: B:50:0x0239  */
    /* JADX WARN: Code duplicated, block: B:53:0x0245  */
    /* JADX WARN: Code duplicated, block: B:55:0x024a  */
    /* JADX INFO: renamed from: i */
    private final Object m6309i(Object obj, Object obj2, Object obj3) {
        Object c0533oc;
        boolean z;
        long j;
        long j2;
        long j3;
        nc1 nc1Var;
        ae7 ae7Var;
        long j4;
        long j5;
        long j6;
        long j7;
        long j8;
        p13 p13Var;
        qh1 qh1Var = fv7.f10073D;
        qh1 qh1Var2 = fv7.f10076G;
        qh1 qh1Var3 = fv7.f10074E;
        qh1 qh1Var4 = fv7.f10075F;
        g08 g08Var = (g08) this.f17901j;
        bz0 bz0Var = (bz0) this.f17902k;
        y73 y73Var = (y73) this.f17903l;
        ef5 ef5Var = (ef5) this.f17904m;
        k93 k93Var = (k93) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        ((yc1) obj).getClass();
        if (k93Var.m6053T(iIntValue & 1, (iIntValue & 17) != 16)) {
            lb5 lb5Var = lb5.f19503i;
            ob5 ob5VarM7533T = ni0.m7533T(gp4.m4228G(ob8.m7962f(lb5Var, 1.0f)), 24.0f, 0.0f, 24.0f, 48.0f, 2);
            xc1 xc1VarM11457a = wc1.m11457a(r00.f29642c, fv7.f10117v, k93Var, 0);
            bz0 bz0Var2 = bz0Var;
            int iHashCode = Long.hashCode(k93Var.f17470T);
            n16 n16VarM6082l = k93Var.m6082l();
            ob5 ob5VarM11941P = C0863x8.m11941P(k93Var, ob5VarM7533T);
            ni1.f23866d.getClass();
            k93Var.m6071f0();
            boolean z2 = k93Var.f17469S;
            dc4 dc4Var = te4.f33812a0;
            if (z2) {
                k93Var.m6080k(dc4Var);
            } else {
                k93Var.m6089o0();
            }
            tt4.m10372G(qh1Var4, k93Var, xc1VarM11457a);
            tt4.m10372G(qh1Var3, k93Var, n16VarM6082l);
            ml1.m7232t(iHashCode, k93Var, qh1Var2, k93Var);
            tt4.m10372G(qh1Var, k93Var, ob5VarM11941P);
            String strM2880a = ec4.m2880a((dl8) kk8.f18170W.getValue(), new Object[0], k93Var);
            long j9 = bc1.f2451e;
            q03 q03VarM1997D = cp4.m1997D(k93Var);
            dc4 dc4Var2 = dc4Var;
            boolean z3 = false;
            pw8.m8565b(strM2880a, null, j9, qu4.m8959o(22), null, p13.f26603o, q03VarM1997D, 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var, 1597824, 0, 261930);
            k93 k93Var2 = k93Var;
            xo4.m12268c(k93Var2, ob8.m7964h(lb5Var, 22.0f));
            k93Var2.m6065c0(-1412193589);
            for (g08 g08Var2 : g08.f10327m) {
                boolean z4 = g08Var2 == g08Var ? true : z3;
                ob5 ob5VarM7964h = ob8.m7964h(ob8.m7962f(lb5Var, 1.0f), 60.0f);
                tr7 tr7Var = new tr7(3);
                bz0 bz0Var3 = bz0Var2;
                boolean zM6070f = k93Var2.m6070f(bz0Var3) | k93Var2.m6070f(y73Var) | k93Var2.m6066d(g08Var2.ordinal());
                Object objM6051Q = k93Var2.m6051Q();
                lb5 lb5Var2 = lb5Var;
                if (zM6070f) {
                    bz0Var2 = bz0Var3;
                } else {
                    bz0Var2 = bz0Var3;
                    if (objM6051Q != ti1.f33974a) {
                        c0533oc = objM6051Q;
                    }
                    ob5 ob5VarM4742C0 = hz0.m4742C0(ob5VarM7964h, z4, false, tr7Var, (w73) c0533oc, 10);
                    z = z4;
                    g08 g08Var3 = g08Var;
                    cu7 cu7VarM628a = au7.m628a(new C0964zz(12.0f, true, new fr2((byte) 3)), fv7.f10115t, k93Var2, 54);
                    int iHashCode2 = Long.hashCode(k93Var2.f17470T);
                    n16 n16VarM6082l2 = k93Var2.m6082l();
                    ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var2, ob5VarM4742C0);
                    ni1.f23866d.getClass();
                    k93Var2.m6071f0();
                    if (k93Var2.f17469S) {
                        k93Var2.m6080k(dc4Var2);
                    } else {
                        k93Var2.m6089o0();
                    }
                    tt4.m10372G(qh1Var4, k93Var2, cu7VarM628a);
                    tt4.m10372G(qh1Var3, k93Var2, n16VarM6082l2);
                    ml1.m7232t(iHashCode2, k93Var2, qh1Var2, k93Var2);
                    tt4.m10372G(qh1Var, k93Var2, ob5VarM11941P2);
                    j = bc1.f2451e;
                    j2 = c18.f3536b;
                    j3 = bc1.f2455i;
                    nc1Var = ((e15) k93Var2.m6078j(h15.f12043a)).f7018a;
                    ae7Var = nc1Var.f23588b0;
                    if (ae7Var == null) {
                        ae7Var = new ae7(pc1.m8381b(nc1Var, j15.f15528w), pc1.m8381b(nc1Var, j15.f15529x), bc1.m1005c(0.38f, pc1.m8381b(nc1Var, j15.f15525t)), bc1.m1005c(0.38f, pc1.m8381b(nc1Var, j15.f15526u)));
                        nc1Var.f23588b0 = ae7Var;
                    }
                    if (j != 16) {
                        j4 = j;
                    } else {
                        j4 = ae7Var.f647a;
                    }
                    if (j2 != 16) {
                        j5 = j2;
                    } else {
                        j5 = ae7Var.f648b;
                    }
                    if (j3 != 16) {
                        j7 = j3;
                        j6 = j7;
                    } else {
                        long j10 = ae7Var.f649c;
                        j6 = ae7Var.f650d;
                        j7 = j10;
                    }
                    k93 k93Var3 = k93Var2;
                    du4.m2544d(z, null, false, new ae7(j4, j5, j7, j6), k93Var3, 48, 44);
                    String strM2880a2 = ec4.m2880a(g08Var2.f10328i, new Object[0], k93Var3);
                    if (z) {
                        j8 = j;
                    } else {
                        j8 = j2;
                    }
                    q03 q03VarM1997D2 = cp4.m1997D(k93Var3);
                    long jM8959o = qu4.m8959o(16);
                    if (z) {
                        p13Var = p13.f26603o;
                    } else {
                        p13Var = p13.f26602n;
                    }
                    pw8.m8565b(strM2880a2, null, j8, jM8959o, null, p13Var, q03VarM1997D2, 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var3, 24576, 0, 261930);
                    k93Var2 = k93Var3;
                    k93Var2.m6090p(true);
                    lb5Var = lb5Var2;
                    dc4Var2 = dc4Var2;
                    g08Var = g08Var3;
                    qh1Var = qh1Var;
                    qh1Var2 = qh1Var2;
                    z3 = false;
                }
                c0533oc = new C0533oc((Object) bz0Var2, (Object) y73Var, (Object) g08Var2, ef5Var, (byte) 25);
                k93Var2.m6083l0(c0533oc);
                ob5 ob5VarM4742C1 = hz0.m4742C0(ob5VarM7964h, z4, false, tr7Var, (w73) c0533oc, 10);
                z = z4;
                g08 g08Var4 = g08Var;
                cu7 cu7VarM628a2 = au7.m628a(new C0964zz(12.0f, true, new fr2((byte) 3)), fv7.f10115t, k93Var2, 54);
                int iHashCode3 = Long.hashCode(k93Var2.f17470T);
                n16 n16VarM6082l3 = k93Var2.m6082l();
                ob5 ob5VarM11941P3 = C0863x8.m11941P(k93Var2, ob5VarM4742C1);
                ni1.f23866d.getClass();
                k93Var2.m6071f0();
                if (k93Var2.f17469S) {
                    k93Var2.m6080k(dc4Var2);
                } else {
                    k93Var2.m6089o0();
                }
                tt4.m10372G(qh1Var4, k93Var2, cu7VarM628a2);
                tt4.m10372G(qh1Var3, k93Var2, n16VarM6082l3);
                ml1.m7232t(iHashCode3, k93Var2, qh1Var2, k93Var2);
                tt4.m10372G(qh1Var, k93Var2, ob5VarM11941P3);
                j = bc1.f2451e;
                j2 = c18.f3536b;
                j3 = bc1.f2455i;
                nc1Var = ((e15) k93Var2.m6078j(h15.f12043a)).f7018a;
                ae7Var = nc1Var.f23588b0;
                if (ae7Var == null) {
                    ae7Var = new ae7(pc1.m8381b(nc1Var, j15.f15528w), pc1.m8381b(nc1Var, j15.f15529x), bc1.m1005c(0.38f, pc1.m8381b(nc1Var, j15.f15525t)), bc1.m1005c(0.38f, pc1.m8381b(nc1Var, j15.f15526u)));
                    nc1Var.f23588b0 = ae7Var;
                }
                if (j != 16) {
                    j4 = j;
                } else {
                    j4 = ae7Var.f647a;
                }
                if (j2 != 16) {
                    j5 = j2;
                } else {
                    j5 = ae7Var.f648b;
                }
                if (j3 != 16) {
                    j7 = j3;
                    j6 = j7;
                } else {
                    long j11 = ae7Var.f649c;
                    j6 = ae7Var.f650d;
                    j7 = j11;
                }
                k93 k93Var4 = k93Var2;
                du4.m2544d(z, null, false, new ae7(j4, j5, j7, j6), k93Var4, 48, 44);
                String strM2880a3 = ec4.m2880a(g08Var2.f10328i, new Object[0], k93Var4);
                if (z) {
                    j8 = j;
                } else {
                    j8 = j2;
                }
                q03 q03VarM1997D3 = cp4.m1997D(k93Var4);
                long jM8959o2 = qu4.m8959o(16);
                if (z) {
                    p13Var = p13.f26603o;
                } else {
                    p13Var = p13.f26602n;
                }
                pw8.m8565b(strM2880a3, null, j8, jM8959o2, null, p13Var, q03VarM1997D3, 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var4, 24576, 0, 261930);
                k93Var2 = k93Var4;
                k93Var2.m6090p(true);
                lb5Var = lb5Var2;
                dc4Var2 = dc4Var2;
                g08Var = g08Var4;
                qh1Var = qh1Var;
                qh1Var2 = qh1Var2;
                z3 = false;
            }
            k93Var2.m6090p(z3);
            k93Var2.m6090p(true);
        } else {
            k93Var.m6056W();
        }
        return dc9.f5870a;
    }

    @Override // p000.n83
    /* JADX INFO: renamed from: g */
    public final Object mo25g(Object obj, Object obj2, Object obj3) {
        ob5 ob5VarMo6714D;
        Object obj4;
        boolean z;
        final hd4 hd4Var;
        boolean z2;
        ob5 ob5Var;
        byte b = this.f17900i;
        dc4 dc4Var = te4.f33812a0;
        lb5 lb5Var = lb5.f19503i;
        C0769up c0769up = ti1.f33974a;
        dc9 dc9Var = dc9.f5870a;
        Object obj5 = this.f17904m;
        Object obj6 = this.f17903l;
        Object obj7 = this.f17902k;
        Object obj8 = this.f17901j;
        switch (b) {
            case 0:
                xh4 xh4Var = (xh4) obj8;
                ob5 ob5Var2 = (ob5) obj7;
                mh4 mh4Var = (mh4) obj6;
                ef5 ef5Var = (ef5) obj5;
                hv7 hv7Var = (hv7) obj;
                k93 k93Var = (k93) obj2;
                ((Integer) obj3).getClass();
                Object objM6051Q = k93Var.m6051Q();
                if (objM6051Q == c0769up) {
                    objM6051Q = new ih4(hv7Var, new lh4(ef5Var, (byte) 0));
                    k93Var.m6083l0(objM6051Q);
                }
                ih4 ih4Var = (ih4) objM6051Q;
                Object objM6051Q2 = k93Var.m6051Q();
                if (objM6051Q2 == c0769up) {
                    objM6051Q2 = new vm8(new ep3(ih4Var));
                    k93Var.m6083l0(objM6051Q2);
                }
                vm8 vm8Var = (vm8) objM6051Q2;
                if (xh4Var != null) {
                    k93Var.m6065c0(1743490539);
                    k93Var.m6065c0(887527095);
                    String str = Build.FINGERPRINT;
                    if (str == null || !str.equals("robolectric")) {
                        k93Var.m6065c0(1345729441);
                        View view = (View) k93Var.m6078j(AbstractC0097ck.f4517f);
                        boolean zM6070f = k93Var.m6070f(view);
                        Object objM6051Q3 = k93Var.m6051Q();
                        if (zM6070f || objM6051Q3 == c0769up) {
                            Object tag = view.getTag(R.id.compose_prefetch_scheduler);
                            sv6 viewOnAttachStateChangeListenerC0952zn = tag instanceof sv6 ? (sv6) tag : null;
                            if (viewOnAttachStateChangeListenerC0952zn == null) {
                                viewOnAttachStateChangeListenerC0952zn = new ViewOnAttachStateChangeListenerC0952zn(view);
                                view.setTag(R.id.compose_prefetch_scheduler, viewOnAttachStateChangeListenerC0952zn);
                            }
                            objM6051Q3 = viewOnAttachStateChangeListenerC0952zn;
                            k93Var.m6083l0(objM6051Q3);
                        }
                        obj4 = (sv6) objM6051Q3;
                        z = false;
                        k93Var.m6090p(false);
                    } else {
                        k93Var.m6065c0(1345548711);
                        Object objM6051Q4 = k93Var.m6051Q();
                        if (objM6051Q4 == c0769up) {
                            objM6051Q4 = new tv6();
                            k93Var.m6083l0(objM6051Q4);
                        }
                        obj4 = (tv6) objM6051Q4;
                        z = false;
                        k93Var.m6090p(false);
                    }
                    Object obj9 = obj4;
                    k93Var.m6090p(z);
                    Object[] objArr = {xh4Var, ih4Var, vm8Var, obj9};
                    boolean zM6070f2 = k93Var.m6070f(xh4Var) | k93Var.m6074h(ih4Var) | k93Var.m6074h(vm8Var) | k93Var.m6074h(obj9);
                    Object objM6051Q5 = k93Var.m6051Q();
                    if (zM6070f2 || objM6051Q5 == c0769up) {
                        C0437lr c0437lr = new C0437lr(xh4Var, ih4Var, vm8Var, obj9, (byte) 12);
                        k93Var.m6083l0(c0437lr);
                        objM6051Q5 = c0437lr;
                    }
                    ni0.m7552i(objArr, (y73) objM6051Q5, k93Var);
                    k93Var.m6090p(false);
                } else {
                    k93Var.m6065c0(1744076749);
                    k93Var.m6090p(false);
                }
                int i = yh4.f41881a;
                if (xh4Var != null && (ob5VarMo6714D = ob5Var2.mo6714D(new n89(xh4Var))) != null) {
                    ob5Var2 = ob5VarMo6714D;
                }
                boolean zM6070f3 = k93Var.m6070f(ih4Var) | k93Var.m6070f(mh4Var);
                Object objM6051Q6 = k93Var.m6051Q();
                if (zM6070f3 || objM6051Q6 == c0769up) {
                    objM6051Q6 = new iw3(ih4Var, mh4Var, (byte) 4);
                    k93Var.m6083l0(objM6051Q6);
                }
                zl5.m13030i(vm8Var, ob5Var2, (m83) objM6051Q6, k93Var, 8);
                return dc9Var;
            case 1:
                List list = (List) obj8;
                List list2 = (List) obj7;
                bz0 bz0Var = (bz0) obj6;
                y73 y73Var = (y73) obj5;
                k93 k93Var2 = (k93) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                ((yc1) obj).getClass();
                if (k93Var2.m6053T(iIntValue & 1, (iIntValue & 17) != 16)) {
                    ob5 ob5VarM5965v = k15.m5965v(ob8.m7966j(ob8.m7962f(lb5Var, 1.0f), 0.0f, 520.0f, 1), jo7.m5801h(4279242768L), list, null, 12);
                    iw5 iw5Var = new iw5(24.0f, 30.0f, 24.0f, 48.0f);
                    C0964zz c0964zz = new C0964zz(12.0f, true, new fr2((byte) 3));
                    boolean zM6074h = k93Var2.m6074h(list2) | k93Var2.m6070f(bz0Var) | k93Var2.m6070f(y73Var);
                    Object objM6051Q7 = k93Var2.m6051Q();
                    if (zM6074h || objM6051Q7 == c0769up) {
                        objM6051Q7 = new C0643ra(list2, bz0Var, y73Var, (byte) 0);
                        k93Var2.m6083l0(objM6051Q7);
                    }
                    zl5.m13026e(ob5VarM5965v, null, iw5Var, c0964zz, null, null, false, null, (y73) objM6051Q7, k93Var2, 24576, 490);
                } else {
                    k93Var2.m6056W();
                }
                return dc9Var;
            case 2:
                w73 w73Var = (w73) obj8;
                w73 w73Var2 = (w73) obj6;
                ob5 ob5Var3 = (ob5) obj7;
                ef5 ef5Var2 = (ef5) obj5;
                k93 k93Var3 = (k93) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((pg4) obj).getClass();
                if (k93Var3.m6053T(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    String strM2880a = ec4.m2880a((dl8) tj8.f34147m.getValue(), new Object[0], k93Var3);
                    if (!((Boolean) ef5Var2.getValue()).booleanValue()) {
                        w73Var = w73Var2;
                    }
                    AbstractC0498ne.m7478h(strM2880a, w73Var, ob5Var3, k93Var3, 0);
                } else {
                    k93Var3.m6056W();
                }
                return dc9Var;
            case 3:
                w73 w73Var3 = (w73) obj8;
                w73 w73Var4 = (w73) obj7;
                ef5 ef5Var3 = (ef5) obj5;
                ef5 ef5Var4 = (ef5) obj6;
                k93 k93Var4 = (k93) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                ((yc1) obj).getClass();
                if (k93Var4.m6053T(iIntValue3 & 1, (iIntValue3 & 17) != 16)) {
                    AbstractC0298hz.m4736e(0, 8, w73Var3, k93Var4, null, ec4.m2880a((dl8) cj8.f4463c0.getValue(), new Object[0], k93Var4), ec4.m2880a((dl8) cj8.f4467e0.getValue(), new Object[]{AbstractC0298hz.m4739h((cc6) ef5Var3.getValue(), k93Var4)}, k93Var4));
                    AbstractC0298hz.m4736e(0, 8, w73Var4, k93Var4, null, ec4.m2880a((dl8) cj8.f4441P.getValue(), new Object[0], k93Var4), ec4.m2880a((dl8) cj8.f4443Q.getValue(), new Object[]{AbstractC0298hz.m4738g((EnumC0218ft) ef5Var4.getValue(), k93Var4)}, k93Var4));
                } else {
                    k93Var4.m6056W();
                }
                return dc9Var;
            case 4:
                yi4 yi4Var = (yi4) obj8;
                o20 o20Var = (o20) obj7;
                w73 w73Var5 = (w73) obj6;
                w73 w73Var6 = (w73) obj5;
                k93 k93Var5 = (k93) obj2;
                int iIntValue4 = ((Integer) obj3).intValue();
                ((yc1) obj).getClass();
                if (k93Var5.m6053T(iIntValue4 & 1, (iIntValue4 & 17) != 16)) {
                    ob5 ob5VarM5470z = j15.m5470z(ni0.m7531R(ob8.m7966j(ob8.m7962f(lb5Var, 1.0f), 0.0f, 620.0f, 1), 22.0f, 0.0f, 2));
                    iw5 iw5VarM7566p = ni0.m7566p(0.0f, 0.0f, 0.0f, 20.0f, 7);
                    C0964zz c0964zz2 = new C0964zz(20.0f, true, new fr2((byte) 3));
                    boolean zM6074h2 = k93Var5.m6074h(o20Var) | k93Var5.m6070f(w73Var5) | k93Var5.m6070f(w73Var6);
                    Object objM6051Q8 = k93Var5.m6051Q();
                    if (zM6074h2 || objM6051Q8 == c0769up) {
                        objM6051Q8 = new C0643ra(o20Var, w73Var5, w73Var6, (byte) 2);
                        k93Var5.m6083l0(objM6051Q8);
                    }
                    zl5.m13026e(ob5VarM5470z, yi4Var, iw5VarM7566p, c0964zz2, null, null, false, null, (y73) objM6051Q8, k93Var5, 24960, 488);
                } else {
                    k93Var5.m6056W();
                }
                return dc9Var;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                fj0 fj0Var = (fj0) obj8;
                String str2 = (String) obj7;
                w73 w73Var7 = (w73) obj6;
                ef5 ef5Var5 = (ef5) obj5;
                ob5 ob5Var4 = (ob5) obj;
                k93 k93Var6 = (k93) obj2;
                int iIntValue5 = ((Integer) obj3).intValue();
                ob5Var4.getClass();
                if ((iIntValue5 & 6) == 0) {
                    iIntValue5 |= k93Var6.m6070f(ob5Var4) ? 4 : 2;
                }
                if (k93Var6.m6053T(iIntValue5 & 1, (iIntValue5 & 19) != 18)) {
                    boolean zM6070f4 = k93Var6.m6070f(w73Var7);
                    Object objM6051Q9 = k93Var6.m6051Q();
                    if (zM6070f4 || objM6051Q9 == c0769up) {
                        objM6051Q9 = new C0790v9(w73Var7, (byte) 3);
                        k93Var6.m6083l0(objM6051Q9);
                    }
                    y73 y73Var2 = (y73) objM6051Q9;
                    boolean zM6070f5 = k93Var6.m6070f(ef5Var5);
                    Object objM6051Q10 = k93Var6.m6051Q();
                    if (zM6070f5 || objM6051Q10 == c0769up) {
                        objM6051Q10 = new C0126da(ef5Var5, (byte) 27);
                        k93Var6.m6083l0(objM6051Q10);
                    }
                    w73 w73Var8 = (w73) objM6051Q10;
                    ej0 ej0Var = fj0.Companion;
                    yq0.m12705a(fj0Var, ob5Var4, str2, y73Var2, w73Var8, null, false, k93Var6, (iIntValue5 << 3) & 112, 96);
                } else {
                    k93Var6.m6056W();
                }
                return dc9Var;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                m83 m83Var = (m83) obj8;
                jn1 jn1Var = (jn1) obj7;
                n83 n83Var = (n83) obj6;
                w73 w73Var9 = (w73) obj5;
                in1 in1Var = (in1) obj;
                k93 k93Var7 = (k93) obj2;
                int iIntValue6 = ((Integer) obj3).intValue();
                if ((iIntValue6 & 6) == 0) {
                    iIntValue6 |= k93Var7.m6070f(in1Var) ? 4 : 2;
                }
                if (k93Var7.m6053T(iIntValue6 & 1, (iIntValue6 & 19) != 18)) {
                    String str3 = (String) m83Var.mo5o(k93Var7, 0);
                    if (nl8.m7654p0(str3)) {
                        vy3.m11159c("Label must not be blank");
                    }
                    jn1Var.getClass();
                    ds7.f6619a.mo1164f(lb5.f19503i, str3, Boolean.TRUE, in1Var, n83Var, w73Var9, k93Var7, Integer.valueOf((iIntValue6 << 9) & 7168));
                } else {
                    k93Var7.m6056W();
                }
                return dc9Var;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                pv3 pv3Var = (pv3) obj8;
                bz0 bz0Var2 = (bz0) obj7;
                w73 w73Var10 = (w73) obj6;
                w73 w73Var11 = (w73) obj5;
                k93 k93Var8 = (k93) obj2;
                int iIntValue7 = ((Integer) obj3).intValue();
                ((pg4) obj).getClass();
                if (k93Var8.m6053T(iIntValue7 & 1, (iIntValue7 & 17) != 16)) {
                    lb5 lb5Var2 = lb5.f19503i;
                    ob5 ob5VarM7962f = ob8.m7962f(lb5Var2, 1.0f);
                    boolean z3 = (pv3Var.f27938t || pv3Var.f27939u != null || bz0Var2.m1382b()) ? false : true;
                    tr7 tr7Var = new tr7(0);
                    boolean zM6070f6 = k93Var8.m6070f(bz0Var2) | k93Var8.m6070f(w73Var10) | k93Var8.m6070f(w73Var11);
                    Object objM6051Q11 = k93Var8.m6051Q();
                    if (zM6070f6 || objM6051Q11 == c0769up) {
                        objM6051Q11 = new C0274hb(w73Var11, bz0Var2, w73Var10, (byte) 4);
                        k93Var8.m6083l0(objM6051Q11);
                    }
                    ob5 ob5VarM7531R = ni0.m7531R(ds7.m2498q(ob5VarM7962f, z3, null, tr7Var, (w73) objM6051Q11, 10), 0.0f, 14.0f, 1);
                    cu7 cu7VarM628a = au7.m628a(r00.f29640a, fv7.f10115t, k93Var8, 48);
                    int iHashCode = Long.hashCode(k93Var8.f17470T);
                    n16 n16VarM6082l = k93Var8.m6082l();
                    ob5 ob5VarM11941P = C0863x8.m11941P(k93Var8, ob5VarM7531R);
                    ni1.f23866d.getClass();
                    k93Var8.m6071f0();
                    if (k93Var8.f17469S) {
                        k93Var8.m6080k(dc4Var);
                    } else {
                        k93Var8.m6089o0();
                    }
                    tt4.m10372G(fv7.f10075F, k93Var8, cu7VarM628a);
                    tt4.m10372G(fv7.f10074E, k93Var8, n16VarM6082l);
                    tt4.m10372G(fv7.f10076G, k93Var8, Integer.valueOf(iHashCode));
                    tt4.m10369D(k93Var8);
                    tt4.m10372G(fv7.f10073D, k93Var8, ob5VarM11941P);
                    pr3 pr3VarM57k = a25.m57k();
                    long j = bc1.f2451e;
                    lq3.m6935a(pr3VarM57k, null, ni0.m7529P(ob8.m7970n(lb5Var2, 44.0f), 10.0f), j, k93Var8, 3504, 0);
                    pw8.m8565b(ec4.m2880a((dl8) gk8.f11405k0.getValue(), new Object[0], k93Var8), ni0.m7533T(lb5Var2, 12.0f, 0.0f, 0.0f, 0.0f, 14), j, 0L, null, null, cp4.m1997D(k93Var8), 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var8, 432, 0, 262008);
                    k93Var8.m6090p(true);
                } else {
                    k93Var8.m6056W();
                }
                return dc9Var;
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                hd4 hd4Var2 = (hd4) obj8;
                final y73 y73Var3 = (y73) obj7;
                final y73 y73Var4 = (y73) obj6;
                ef5 ef5Var6 = (ef5) obj5;
                k93 k93Var9 = (k93) obj2;
                int iIntValue8 = ((Integer) obj3).intValue();
                ((InterfaceC0883xs) obj).getClass();
                if (k93Var9.m6053T(iIntValue8 & 1, (iIntValue8 & 17) != 16)) {
                    if (hd4Var2 == null) {
                        hd4 hd4Var3 = (hd4) ef5Var6.getValue();
                        if (hd4Var3 != null) {
                            hd4Var = hd4Var3;
                        }
                    } else {
                        hd4Var = hd4Var2;
                    }
                    k93Var9.m6061a0(1412750020, hd4Var);
                    boolean z4 = hd4Var2 == hd4Var;
                    boolean zM6070f7 = k93Var9.m6070f(y73Var3) | k93Var9.m6074h(hd4Var);
                    Object objM6051Q12 = k93Var9.m6051Q();
                    if (zM6070f7 || objM6051Q12 == c0769up) {
                        final byte b2 = 0;
                        objM6051Q12 = new w73() { // from class: fd4
                            @Override // p000.w73
                            /* JADX INFO: renamed from: b */
                            public final Object mo240b() {
                                byte b3 = b2;
                                dc9 dc9Var2 = dc9.f5870a;
                                hd4 hd4Var4 = hd4Var;
                                y73 y73Var5 = y73Var3;
                                switch (b3) {
                                    case 0:
                                        y73Var5.mo37c(hd4Var4);
                                        break;
                                    default:
                                        y73Var5.mo37c(hd4Var4);
                                        break;
                                }
                                return dc9Var2;
                            }
                        };
                        k93Var9.m6083l0(objM6051Q12);
                    }
                    w73 w73Var12 = (w73) objM6051Q12;
                    boolean zM6070f8 = k93Var9.m6070f(y73Var4) | k93Var9.m6074h(hd4Var);
                    Object objM6051Q13 = k93Var9.m6051Q();
                    if (zM6070f8 || objM6051Q13 == c0769up) {
                        final byte b3 = 1;
                        objM6051Q13 = new w73() { // from class: fd4
                            @Override // p000.w73
                            /* JADX INFO: renamed from: b */
                            public final Object mo240b() {
                                byte b4 = b3;
                                dc9 dc9Var2 = dc9.f5870a;
                                hd4 hd4Var4 = hd4Var;
                                y73 y73Var5 = y73Var4;
                                switch (b4) {
                                    case 0:
                                        y73Var5.mo37c(hd4Var4);
                                        break;
                                    default:
                                        y73Var5.mo37c(hd4Var4);
                                        break;
                                }
                                return dc9Var2;
                            }
                        };
                        k93Var9.m6083l0(objM6051Q13);
                    }
                    gd4.m4037a(hd4Var, z4, w73Var12, (w73) objM6051Q13, k93Var9, 0);
                    k93Var9.m6090p(false);
                } else {
                    k93Var9.m6056W();
                }
                return dc9Var;
            case 9:
                qh1 qh1Var = fv7.f10073D;
                qh1 qh1Var2 = fv7.f10076G;
                qh1 qh1Var3 = fv7.f10074E;
                qh1 qh1Var4 = fv7.f10075F;
                sm4 sm4Var = (sm4) obj8;
                bz0 bz0Var3 = (bz0) obj7;
                y73 y73Var5 = (y73) obj6;
                y73 y73Var6 = (y73) obj5;
                k93 k93Var10 = (k93) obj2;
                int iIntValue9 = ((Integer) obj3).intValue();
                ((yc1) obj).getClass();
                if (!k93Var10.m6053T(iIntValue9 & 1, (iIntValue9 & 17) != 16)) {
                    k93Var10.m6056W();
                    return dc9Var;
                }
                ob5 ob5VarM7531R2 = ni0.m7531R(j15.m5470z(ld0.m6747Q(ob8.m7962f(lb5Var, 1.0f), ld0.m6740H(k93Var10), false, 14)), 24.0f, 0.0f, 2);
                C0890xz c0890xz = r00.f29642c;
                kx0 kx0Var = fv7.f10117v;
                xc1 xc1VarM11457a = wc1.m11457a(c0890xz, kx0Var, k93Var10, 0);
                y73 y73Var7 = y73Var5;
                int iHashCode2 = Long.hashCode(k93Var10.f17470T);
                n16 n16VarM6082l2 = k93Var10.m6082l();
                ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var10, ob5VarM7531R2);
                ni1.f23866d.getClass();
                k93Var10.m6071f0();
                y73 y73Var8 = y73Var6;
                if (k93Var10.f17469S) {
                    k93Var10.m6080k(dc4Var);
                } else {
                    k93Var10.m6089o0();
                }
                tt4.m10372G(qh1Var4, k93Var10, xc1VarM11457a);
                tt4.m10372G(qh1Var3, k93Var10, n16VarM6082l2);
                ml1.m7232t(iHashCode2, k93Var10, qh1Var2, k93Var10);
                tt4.m10372G(qh1Var, k93Var10, ob5VarM11941P2);
                ob5 ob5VarM7533T = ni0.m7533T(ob8.m7962f(lb5Var, 1.0f), 0.0f, 20.0f, 0.0f, 34.0f, 5);
                s15 s15VarM9036c = qz0.m9036c(fv7.f10109n, false);
                int iHashCode3 = Long.hashCode(k93Var10.f17470T);
                n16 n16VarM6082l3 = k93Var10.m6082l();
                ob5 ob5VarM11941P3 = C0863x8.m11941P(k93Var10, ob5VarM7533T);
                k93Var10.m6071f0();
                if (k93Var10.f17469S) {
                    k93Var10.m6080k(dc4Var);
                } else {
                    k93Var10.m6089o0();
                }
                tt4.m10372G(qh1Var4, k93Var10, s15VarM9036c);
                tt4.m10372G(qh1Var3, k93Var10, n16VarM6082l3);
                ml1.m7232t(iHashCode3, k93Var10, qh1Var2, k93Var10);
                tt4.m10372G(qh1Var, k93Var10, ob5VarM11941P3);
                ob5 ob5VarM2814h = e72.m2814h(ob8.m7971o(lb5Var, 36.0f, 4.0f), ot7.m8136b(2.0f));
                long j2 = bc1.f2451e;
                qz0.m9034a(C0863x8.m11969p(ob5VarM2814h, bc1.m1005c(0.5f, j2), e65.f7205r), k93Var10, 0);
                k93Var10.m6090p(true);
                String strM2880a2 = ec4.m2880a((dl8) tk8.f34226C.getValue(), new Object[0], k93Var10);
                Object objM6051Q14 = k93Var10.m6051Q();
                if (objM6051Q14 == c0769up) {
                    objM6051Q14 = new ui4((byte) 12);
                    k93Var10.m6083l0(objM6051Q14);
                }
                pw8.m8565b(strM2880a2, e38.m2744b(lb5Var, false, (y73) objM6051Q14), j2, qu4.m8959o(22), null, p13.f26603o, cp4.m1997D(k93Var10), 0L, null, null, qu4.m8959o(28), 0, false, 0, 0, null, null, k93Var10, 1597824, 48, 259880);
                xo4.m12268c(k93Var10, ob8.m7964h(lb5Var, 16.0f));
                ob5 ob5VarM4228G = gp4.m4228G(ob8.m7962f(lb5Var, 1.0f));
                xc1 xc1VarM11457a2 = wc1.m11457a(c0890xz, kx0Var, k93Var10, 0);
                int iHashCode4 = Long.hashCode(k93Var10.f17470T);
                n16 n16VarM6082l4 = k93Var10.m6082l();
                ob5 ob5VarM11941P4 = C0863x8.m11941P(k93Var10, ob5VarM4228G);
                k93Var10.m6071f0();
                if (k93Var10.f17469S) {
                    k93Var10.m6080k(dc4Var);
                } else {
                    k93Var10.m6089o0();
                }
                tt4.m10372G(qh1Var4, k93Var10, xc1VarM11457a2);
                tt4.m10372G(qh1Var3, k93Var10, n16VarM6082l4);
                ml1.m7232t(iHashCode4, k93Var10, qh1Var2, k93Var10);
                tt4.m10372G(qh1Var, k93Var10, ob5VarM11941P4);
                k93Var10.m6065c0(-1643696313);
                Iterator it = sm4.f32552l.iterator();
                while (it.hasNext()) {
                    sm4 sm4Var2 = (sm4) it.next();
                    boolean z5 = sm4Var == sm4Var2;
                    ob5 ob5VarM7966j = ob8.m7966j(ob8.m7962f(lb5Var, 1.0f), 52.0f, 0.0f, 2);
                    boolean z6 = !bz0Var3.m1382b();
                    tr7 tr7Var2 = new tr7(3);
                    y73 y73Var9 = y73Var7;
                    y73 y73Var10 = y73Var8;
                    boolean zM6070f9 = k93Var10.m6070f(y73Var9) | k93Var10.m6070f(y73Var10) | k93Var10.m6066d(sm4Var2.ordinal());
                    Object objM6051Q15 = k93Var10.m6051Q();
                    if (zM6070f9 || objM6051Q15 == c0769up) {
                        objM6051Q15 = new C0053bc(y73Var9, y73Var10, sm4Var2, (byte) 28);
                        k93Var10.m6083l0(objM6051Q15);
                    }
                    boolean z7 = z5;
                    Iterator it2 = it;
                    ob5 ob5VarM7531R3 = ni0.m7531R(hz0.m4742C0(ob5VarM7966j, z5, z6, tr7Var2, (w73) objM6051Q15, 8), 0.0f, 12.0f, 1);
                    cu7 cu7VarM628a2 = au7.m628a(r00.f29640a, fv7.f10115t, k93Var10, 48);
                    y73Var7 = y73Var9;
                    int iHashCode5 = Long.hashCode(k93Var10.f17470T);
                    n16 n16VarM6082l5 = k93Var10.m6082l();
                    ob5 ob5VarM11941P5 = C0863x8.m11941P(k93Var10, ob5VarM7531R3);
                    ni1.f23866d.getClass();
                    k93Var10.m6071f0();
                    if (k93Var10.f17469S) {
                        k93Var10.m6080k(dc4Var);
                    } else {
                        k93Var10.m6089o0();
                    }
                    tt4.m10372G(qh1Var4, k93Var10, cu7VarM628a2);
                    tt4.m10372G(qh1Var3, k93Var10, n16VarM6082l5);
                    ml1.m7232t(iHashCode5, k93Var10, qh1Var2, k93Var10);
                    tt4.m10372G(qh1Var, k93Var10, ob5VarM11941P5);
                    pw8.m8565b(tm4.m10340b(sm4Var2), new if4(1.0f, true), z7 ? bc1.f2451e : tm4.f34384b, qu4.m8959o(16), null, z7 ? p13.f26604p : p13.f26602n, cp4.m1997D(k93Var10), 0L, null, null, qu4.m8959o(24), 0, false, 0, 0, null, null, k93Var10, 24576, 48, 259880);
                    if (z7) {
                        k93Var10.m6065c0(783125846);
                        lq3.m6935a(hz0.m4781o0(), null, ob8.m7970n(lb5Var, 24.0f), bc1.f2451e, k93Var10, 3504, 0);
                        k93Var10.m6090p(false);
                    } else {
                        k93Var10.m6065c0(783417835);
                        k93Var10.m6090p(false);
                    }
                    k93Var10.m6090p(true);
                    it = it2;
                    y73Var8 = y73Var10;
                }
                xo4.m12268c(k93Var10, ov6.m8179g(k93Var10, false, true, lb5Var, 8.0f));
                k93Var10.m6090p(true);
                return dc9Var;
            case 10:
                ok6 ok6Var = (ok6) obj8;
                y73 y73Var11 = (y73) obj7;
                bz0 bz0Var4 = (bz0) obj6;
                w73 w73Var13 = (w73) obj5;
                k93 k93Var11 = (k93) obj2;
                int iIntValue10 = ((Integer) obj3).intValue();
                ((yc1) obj).getClass();
                if (k93Var11.m6053T(iIntValue10 & 1, (iIntValue10 & 17) != 16)) {
                    boolean zM6070f10 = k93Var11.m6070f(bz0Var4) | k93Var11.m6070f(w73Var13);
                    Object objM6051Q16 = k93Var11.m6051Q();
                    if (zM6070f10 || objM6051Q16 == c0769up) {
                        objM6051Q16 = new r20(bz0Var4, w73Var13, (byte) 6);
                        k93Var11.m6083l0(objM6051Q16);
                    }
                    mk6.m7211b(ok6Var, y73Var11, (w73) objM6051Q16, null, !bz0Var4.m1382b(), k93Var11, 0);
                } else {
                    k93Var11.m6056W();
                }
                return dc9Var;
            case 11:
                w73 w73Var14 = (w73) obj8;
                es6 es6Var = (es6) obj7;
                w73 w73Var15 = (w73) obj6;
                w73 w73Var16 = (w73) obj5;
                k93 k93Var12 = (k93) obj2;
                int iIntValue11 = ((Integer) obj3).intValue();
                ((tz0) obj).getClass();
                if (k93Var12.m6053T(iIntValue11 & 1, (iIntValue11 & 17) != 16)) {
                    cu7 cu7VarM628a3 = au7.m628a(r00.f29640a, fv7.f10114s, k93Var12, 0);
                    int iHashCode6 = Long.hashCode(k93Var12.f17470T);
                    n16 n16VarM6082l6 = k93Var12.m6082l();
                    ob5 ob5VarM11941P6 = C0863x8.m11941P(k93Var12, lb5Var);
                    ni1.f23866d.getClass();
                    k93Var12.m6071f0();
                    if (k93Var12.f17469S) {
                        k93Var12.m6080k(dc4Var);
                    } else {
                        k93Var12.m6089o0();
                    }
                    qh1 qh1Var5 = fv7.f10075F;
                    tt4.m10372G(qh1Var5, k93Var12, cu7VarM628a3);
                    qh1 qh1Var6 = fv7.f10074E;
                    tt4.m10372G(qh1Var6, k93Var12, n16VarM6082l6);
                    Integer numValueOf = Integer.valueOf(iHashCode6);
                    qh1 qh1Var7 = fv7.f10076G;
                    tt4.m10372G(qh1Var7, k93Var12, numValueOf);
                    tt4.m10369D(k93Var12);
                    qh1 qh1Var8 = fv7.f10073D;
                    tt4.m10372G(qh1Var8, k93Var12, ob5VarM11941P6);
                    ob5 ob5VarM7970n = ob8.m7970n(lb5Var, 46.0f);
                    boolean z8 = w73Var14 != null;
                    tr7 tr7Var3 = new tr7(0);
                    boolean zM6070f11 = k93Var12.m6070f(w73Var14);
                    Object objM6051Q17 = k93Var12.m6051Q();
                    if (zM6070f11 || objM6051Q17 == c0769up) {
                        objM6051Q17 = new C0346jb(w73Var14, (byte) 24);
                        k93Var12.m6083l0(objM6051Q17);
                    }
                    ob5 ob5VarM8834C = qp4.m8834C(ob5VarM7970n, 0.0f, z8, null, tr7Var3, (w73) objM6051Q17, 5);
                    boolean zM6066d = k93Var12.m6066d(es6Var.ordinal());
                    Object objM6051Q18 = k93Var12.m6051Q();
                    if (zM6066d || objM6051Q18 == c0769up) {
                        objM6051Q18 = new oy4(es6Var, (byte) 23);
                        k93Var12.m6083l0(objM6051Q18);
                    }
                    ob5 ob5VarM2744b = e38.m2744b(ob5VarM8834C, false, (y73) objM6051Q18);
                    s15 s15VarM9036c2 = qz0.m9036c(fv7.f10109n, false);
                    int iHashCode7 = Long.hashCode(k93Var12.f17470T);
                    n16 n16VarM6082l7 = k93Var12.m6082l();
                    ob5 ob5VarM11941P7 = C0863x8.m11941P(k93Var12, ob5VarM2744b);
                    k93Var12.m6071f0();
                    if (k93Var12.f17469S) {
                        k93Var12.m6080k(dc4Var);
                    } else {
                        k93Var12.m6089o0();
                    }
                    tt4.m10372G(qh1Var5, k93Var12, s15VarM9036c2);
                    tt4.m10372G(qh1Var6, k93Var12, n16VarM6082l7);
                    ml1.m7232t(iHashCode7, k93Var12, qh1Var7, k93Var12);
                    tt4.m10372G(qh1Var8, k93Var12, ob5VarM11941P7);
                    lq3.m6935a(s85.m9671r(), ec4.m2880a((dl8) tk8.f34232F.getValue(), new Object[0], k93Var12), null, w73Var14 != null ? bc1.f2451e : hq6.f13222b, k93Var12, 0, 4);
                    k93Var12.m6090p(true);
                    boolean z9 = w73Var15 != null;
                    ob5 ob5VarM7970n2 = ob8.m7970n(lb5Var, 46.0f);
                    boolean zM6070f12 = k93Var12.m6070f(w73Var15);
                    Object objM6051Q19 = k93Var12.m6051Q();
                    if (zM6070f12 || objM6051Q19 == c0769up) {
                        objM6051Q19 = new C0346jb(w73Var15, (byte) 25);
                        k93Var12.m6083l0(objM6051Q19);
                    }
                    z14.m12806d((w73) objM6051Q19, ob5VarM7970n2, z9, null, null, e72.m2831y(1207990240, new C0202fd(w73Var15, (byte) 7), k93Var12), k93Var12, 1572912, 56);
                    boolean z10 = w73Var16 != null;
                    ob5 ob5VarM7970n3 = ob8.m7970n(lb5Var, 46.0f);
                    boolean zM6070f13 = k93Var12.m6070f(w73Var16);
                    Object objM6051Q20 = k93Var12.m6051Q();
                    if (zM6070f13 || objM6051Q20 == c0769up) {
                        objM6051Q20 = new C0346jb(w73Var16, (byte) 26);
                        k93Var12.m6083l0(objM6051Q20);
                    }
                    z14.m12806d((w73) objM6051Q20, ob5VarM7970n3, z10, null, null, e72.m2831y(-1966491703, new C0202fd(w73Var16, (byte) 8), k93Var12), k93Var12, 1572912, 56);
                    k93Var12.m6090p(true);
                } else {
                    k93Var12.m6056W();
                }
                return dc9Var;
            case 12:
                ob5 ob5Var5 = (ob5) obj7;
                jq6 jq6Var = (jq6) obj8;
                e42 e42Var = (e42) obj6;
                String str4 = (String) obj5;
                k93 k93Var13 = (k93) obj2;
                int iIntValue12 = ((Integer) obj3).intValue();
                ((pg4) obj).getClass();
                if (k93Var13.m6053T(iIntValue12 & 1, (iIntValue12 & 17) != 16)) {
                    boolean zM6070f14 = k93Var13.m6070f(jq6Var) | k93Var13.m6070f(e42Var);
                    Object objM6051Q21 = k93Var13.m6051Q();
                    if (zM6070f14 || objM6051Q21 == c0769up) {
                        objM6051Q21 = new ap6(jq6Var, e42Var, (byte) 5);
                        k93Var13.m6083l0(objM6051Q21);
                    }
                    pw8.m8565b(str4, mr9.m7311u(ob5Var5, (y73) objM6051Q21), jo7.m5801h(4293964466L), qu4.m8959o(13), null, null, cp4.m1997D(k93Var13), 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var13, 24960, 0, 261992);
                } else {
                    k93Var13.m6056W();
                }
                return dc9Var;
            case 13:
                return m6306a(obj, obj2, obj3);
            case 14:
                return m6307e(obj, obj2, obj3);
            case 15:
                return m6308h(obj, obj2, obj3);
            case 16:
                return m6309i(obj, obj2, obj3);
            case 17:
                qz6 qz6Var = (qz6) obj8;
                sn8 sn8Var = (sn8) obj7;
                w73 w73Var17 = (w73) obj6;
                String str5 = (String) obj5;
                k93 k93Var14 = (k93) obj2;
                int iIntValue13 = ((Integer) obj3).intValue();
                ((yc1) obj).getClass();
                if (k93Var14.m6053T(iIntValue13 & 1, (iIntValue13 & 17) != 16)) {
                    rn8.m9366g(qz6Var, false, e72.m2831y(782780160, new on8(qz6Var, (byte) 0), k93Var14), k93Var14, 432, 0);
                    rn8.m9367h(sn8Var, w73Var17, str5 == null, k93Var14, 0);
                } else {
                    k93Var14.m6056W();
                }
                return dc9Var;
            default:
                te8 te8Var = (te8) obj8;
                sj4 sj4Var = (sj4) obj7;
                bw8 bw8Var = (bw8) obj6;
                long j3 = bw8Var.f3362b;
                wq5 wq5Var = (wq5) obj5;
                ob5 ob5Var6 = (ob5) obj;
                k93 k93Var15 = (k93) obj2;
                ((Integer) obj3).getClass();
                k93Var15.m6065c0(-84507373);
                boolean zBooleanValue = ((Boolean) k93Var15.m6078j(oj1.f25542y)).booleanValue();
                boolean zM6072g = k93Var15.m6072g(zBooleanValue);
                Object objM6051Q22 = k93Var15.m6051Q();
                if (zM6072g || objM6051Q22 == c0769up) {
                    objM6051Q22 = new hu1(zBooleanValue);
                    k93Var15.m6083l0(objM6051Q22);
                }
                hu1 hu1Var = (hu1) objM6051Q22;
                boolean z11 = te8Var.f33868a != 16;
                if (((jj4) ((dm9) k93Var15.m6078j(oj1.f25538u))).m5719b() && sj4Var.m9869b() && dx8.m2611d(j3) && z11) {
                    k93Var15.m6065c0(-707487962);
                    C0699st c0699st = bw8Var.f3361a;
                    dx8 dx8Var = new dx8(j3);
                    boolean zM6074h3 = k93Var15.m6074h(hu1Var);
                    Object objM6051Q23 = k93Var15.m6051Q();
                    if (zM6074h3 || objM6051Q23 == c0769up) {
                        objM6051Q23 = new w05(hu1Var, null, (byte) 26);
                        k93Var15.m6083l0(objM6051Q23);
                    }
                    ni0.m7558l(c0699st, dx8Var, (m83) objM6051Q23, k93Var15);
                    boolean zM6074h4 = k93Var15.m6074h(hu1Var) | k93Var15.m6074h(wq5Var) | k93Var15.m6070f(bw8Var) | k93Var15.m6074h(sj4Var) | k93Var15.m6070f(te8Var);
                    Object objM6051Q24 = k93Var15.m6051Q();
                    if (zM6074h4 || objM6051Q24 == c0769up) {
                        objM6051Q24 = new C0125d9(hu1Var, wq5Var, bw8Var, sj4Var, te8Var, (byte) 18);
                        k93Var15.m6083l0(objM6051Q24);
                    }
                    ob5 ob5VarM6766s = ld0.m6766s(ob5Var6, (y73) objM6051Q24);
                    z2 = false;
                    k93Var15.m6090p(false);
                    ob5Var = ob5VarM6766s;
                } else {
                    z2 = false;
                    k93Var15.m6065c0(-705473241);
                    k93Var15.m6090p(false);
                    ob5Var = lb5Var;
                }
                k93Var15.m6090p(z2);
                return ob5Var;
        }
    }

    public /* synthetic */ kh4(w73 w73Var, w73 w73Var2, ef5 ef5Var, ef5 ef5Var2) {
        this.f17900i = (byte) 3;
        this.f17901j = w73Var;
        this.f17902k = w73Var2;
        this.f17904m = ef5Var;
        this.f17903l = ef5Var2;
    }

    public /* synthetic */ kh4(m83 m83Var, jn1 jn1Var, n83 n83Var, w73 w73Var) {
        this.f17900i = (byte) 6;
        this.f17901j = m83Var;
        this.f17902k = jn1Var;
        this.f17903l = n83Var;
        this.f17904m = w73Var;
    }

    public /* synthetic */ kh4(w73 w73Var, w73 w73Var2, ob5 ob5Var, ef5 ef5Var) {
        this.f17900i = (byte) 2;
        this.f17901j = w73Var;
        this.f17903l = w73Var2;
        this.f17902k = ob5Var;
        this.f17904m = ef5Var;
    }

    public /* synthetic */ kh4(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.f17900i = b;
        this.f17901j = obj;
        this.f17902k = obj2;
        this.f17903l = obj3;
        this.f17904m = obj4;
    }
}
