package p000;

import android.view.View;

/* JADX INFO: renamed from: kf */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0388kf implements m83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f17739i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ bh1 f17740j;

    public /* synthetic */ C0388kf(bh1 bh1Var, byte b) {
        this.f17739i = b;
        this.f17740j = bh1Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f17739i;
        lb5 lb5Var = lb5.f19503i;
        dc4 dc4Var = te4.f33812a0;
        dc9 dc9Var = dc9.f5870a;
        bh1 bh1Var = this.f17740j;
        k93 k93Var = (k93) obj;
        Integer num = (Integer) obj2;
        switch (b) {
            case 0:
                int iIntValue = num.intValue();
                if (!k93Var.m6053T(iIntValue & 1, (iIntValue & 3) != 2)) {
                    k93Var.m6056W();
                } else {
                    ob5 ob5VarMo6714D = ni0.m7528O(lb5Var, AbstractC0573pf.f27207b).mo6714D(new gk3(fv7.f10117v));
                    s15 s15VarM9036c = qz0.m9036c(fv7.f10105j, false);
                    int iHashCode = Long.hashCode(k93Var.f17470T);
                    n16 n16VarM6082l = k93Var.m6082l();
                    ob5 ob5VarM11941P = C0863x8.m11941P(k93Var, ob5VarMo6714D);
                    ni1.f23866d.getClass();
                    k93Var.m6071f0();
                    if (k93Var.f17469S) {
                        k93Var.m6080k(dc4Var);
                    } else {
                        k93Var.m6089o0();
                    }
                    tt4.m10372G(fv7.f10075F, k93Var, s15VarM9036c);
                    tt4.m10372G(fv7.f10074E, k93Var, n16VarM6082l);
                    tt4.m10372G(fv7.f10076G, k93Var, Integer.valueOf(iHashCode));
                    tt4.m10369D(k93Var);
                    tt4.m10372G(fv7.f10073D, k93Var, ob5VarM11941P);
                    ml1.m7230r(0, bh1Var, k93Var, true);
                }
                break;
            case 1:
                int iIntValue2 = num.intValue();
                if (!k93Var.m6053T(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    k93Var.m6056W();
                } else {
                    ob5 ob5VarMo6714D2 = ni0.m7528O(new if4(1.0f, false), AbstractC0573pf.f27208c).mo6714D(new gk3(fv7.f10117v));
                    s15 s15VarM9036c2 = qz0.m9036c(fv7.f10105j, false);
                    int iHashCode2 = Long.hashCode(k93Var.f17470T);
                    n16 n16VarM6082l2 = k93Var.m6082l();
                    ob5 ob5VarM11941P2 = C0863x8.m11941P(k93Var, ob5VarMo6714D2);
                    ni1.f23866d.getClass();
                    k93Var.m6071f0();
                    if (k93Var.f17469S) {
                        k93Var.m6080k(dc4Var);
                    } else {
                        k93Var.m6089o0();
                    }
                    tt4.m10372G(fv7.f10075F, k93Var, s15VarM9036c2);
                    tt4.m10372G(fv7.f10074E, k93Var, n16VarM6082l2);
                    tt4.m10372G(fv7.f10076G, k93Var, Integer.valueOf(iHashCode2));
                    tt4.m10369D(k93Var);
                    tt4.m10372G(fv7.f10073D, k93Var, ob5VarM11941P2);
                    ml1.m7230r(0, bh1Var, k93Var, true);
                }
                break;
            case 2:
                int iIntValue3 = num.intValue();
                if (!k93Var.m6053T(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    k93Var.m6056W();
                } else {
                    bh1Var.mo25g(wy2.f39443a, k93Var, 6);
                }
                break;
            case 3:
                num.getClass();
                kf2.m6226f(bh1Var, k93Var, i15.m4828F(7));
                break;
            case 4:
                num.getClass();
                vu6.m11108a(bh1Var, k93Var, i15.m4828F(7));
                break;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                int iIntValue4 = num.intValue();
                if (!k93Var.m6053T(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                    k93Var.m6056W();
                } else {
                    View view = (View) k93Var.m6078j(AbstractC0097ck.f4517f);
                    boolean zM6074h = k93Var.m6074h(view);
                    Object objM6051Q = k93Var.m6051Q();
                    if (zM6074h || objM6051Q == ti1.f33974a) {
                        objM6051Q = new zj5(view, (byte) 20);
                        k93Var.m6083l0(objM6051Q);
                    }
                    ni0.m7568q((w73) objM6051Q, k93Var);
                    bh1Var.mo5o(k93Var, 0);
                }
                break;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                int iIntValue5 = num.intValue();
                if (!k93Var.m6053T(iIntValue5 & 1, (iIntValue5 & 3) != 2)) {
                    k93Var.m6056W();
                } else {
                    s15 s15VarM9036c3 = qz0.m9036c(fv7.f10105j, false);
                    int iHashCode3 = Long.hashCode(k93Var.f17470T);
                    n16 n16VarM6082l3 = k93Var.m6082l();
                    ob5 ob5VarM11941P3 = C0863x8.m11941P(k93Var, lb5Var);
                    ni1.f23866d.getClass();
                    k93Var.m6071f0();
                    if (k93Var.f17469S) {
                        k93Var.m6080k(dc4Var);
                    } else {
                        k93Var.m6089o0();
                    }
                    tt4.m10372G(fv7.f10075F, k93Var, s15VarM9036c3);
                    tt4.m10372G(fv7.f10074E, k93Var, n16VarM6082l3);
                    tt4.m10372G(fv7.f10076G, k93Var, Integer.valueOf(iHashCode3));
                    tt4.m10369D(k93Var);
                    tt4.m10372G(fv7.f10073D, k93Var, ob5VarM11941P3);
                    ml1.m7230r(0, bh1Var, k93Var, true);
                }
                break;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                int iIntValue6 = num.intValue();
                if (!k93Var.m6053T(iIntValue6 & 1, (iIntValue6 & 3) != 2)) {
                    k93Var.m6056W();
                } else {
                    s15 s15VarM9036c4 = qz0.m9036c(fv7.f10105j, false);
                    int iHashCode4 = Long.hashCode(k93Var.f17470T);
                    n16 n16VarM6082l4 = k93Var.m6082l();
                    ob5 ob5VarM11941P4 = C0863x8.m11941P(k93Var, lb5Var);
                    ni1.f23866d.getClass();
                    k93Var.m6071f0();
                    if (k93Var.f17469S) {
                        k93Var.m6080k(dc4Var);
                    } else {
                        k93Var.m6089o0();
                    }
                    tt4.m10372G(fv7.f10075F, k93Var, s15VarM9036c4);
                    tt4.m10372G(fv7.f10074E, k93Var, n16VarM6082l4);
                    tt4.m10372G(fv7.f10076G, k93Var, Integer.valueOf(iHashCode4));
                    tt4.m10369D(k93Var);
                    tt4.m10372G(fv7.f10073D, k93Var, ob5VarM11941P4);
                    ml1.m7230r(0, bh1Var, k93Var, true);
                }
                break;
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                int iIntValue7 = num.intValue();
                if (!k93Var.m6053T(iIntValue7 & 1, (iIntValue7 & 3) != 2)) {
                    k93Var.m6056W();
                } else {
                    s15 s15VarM9036c5 = qz0.m9036c(fv7.f10105j, false);
                    int iHashCode5 = Long.hashCode(k93Var.f17470T);
                    n16 n16VarM6082l5 = k93Var.m6082l();
                    ob5 ob5VarM11941P5 = C0863x8.m11941P(k93Var, lb5Var);
                    ni1.f23866d.getClass();
                    k93Var.m6071f0();
                    if (k93Var.f17469S) {
                        k93Var.m6080k(dc4Var);
                    } else {
                        k93Var.m6089o0();
                    }
                    tt4.m10372G(fv7.f10075F, k93Var, s15VarM9036c5);
                    tt4.m10372G(fv7.f10074E, k93Var, n16VarM6082l5);
                    tt4.m10372G(fv7.f10076G, k93Var, Integer.valueOf(iHashCode5));
                    tt4.m10369D(k93Var);
                    tt4.m10372G(fv7.f10073D, k93Var, ob5VarM11941P5);
                    ml1.m7230r(0, bh1Var, k93Var, true);
                }
                break;
            case 9:
                int iIntValue8 = num.intValue();
                if (!k93Var.m6053T(iIntValue8 & 1, (iIntValue8 & 3) != 2)) {
                    k93Var.m6056W();
                } else {
                    s15 s15VarM9036c6 = qz0.m9036c(fv7.f10105j, false);
                    int iHashCode6 = Long.hashCode(k93Var.f17470T);
                    n16 n16VarM6082l6 = k93Var.m6082l();
                    ob5 ob5VarM11941P6 = C0863x8.m11941P(k93Var, lb5Var);
                    ni1.f23866d.getClass();
                    k93Var.m6071f0();
                    if (k93Var.f17469S) {
                        k93Var.m6080k(dc4Var);
                    } else {
                        k93Var.m6089o0();
                    }
                    tt4.m10372G(fv7.f10075F, k93Var, s15VarM9036c6);
                    tt4.m10372G(fv7.f10074E, k93Var, n16VarM6082l6);
                    tt4.m10372G(fv7.f10076G, k93Var, Integer.valueOf(iHashCode6));
                    tt4.m10369D(k93Var);
                    tt4.m10372G(fv7.f10073D, k93Var, ob5VarM11941P6);
                    ml1.m7230r(0, bh1Var, k93Var, true);
                }
                break;
            case 10:
                num.getClass();
                z68.m12892a(bh1Var, k93Var, i15.m4828F(7));
                break;
            default:
                int iIntValue9 = num.intValue();
                if (!k93Var.m6053T(iIntValue9 & 1, (iIntValue9 & 3) != 2)) {
                    k93Var.m6056W();
                } else {
                    ob5 ob5VarM7960d = ob8.m7960d(lb5Var, 1.0f);
                    s15 s15VarM9036c7 = qz0.m9036c(fv7.f10105j, false);
                    int iHashCode7 = Long.hashCode(k93Var.f17470T);
                    n16 n16VarM6082l7 = k93Var.m6082l();
                    ob5 ob5VarM11941P7 = C0863x8.m11941P(k93Var, ob5VarM7960d);
                    ni1.f23866d.getClass();
                    k93Var.m6071f0();
                    if (k93Var.f17469S) {
                        k93Var.m6080k(dc4Var);
                    } else {
                        k93Var.m6089o0();
                    }
                    tt4.m10372G(fv7.f10075F, k93Var, s15VarM9036c7);
                    tt4.m10372G(fv7.f10074E, k93Var, n16VarM6082l7);
                    tt4.m10372G(fv7.f10076G, k93Var, Integer.valueOf(iHashCode7));
                    tt4.m10369D(k93Var);
                    tt4.m10372G(fv7.f10073D, k93Var, ob5VarM11941P7);
                    ml1.m7230r(0, bh1Var, k93Var, true);
                }
                break;
        }
        return dc9Var;
    }

    public /* synthetic */ C0388kf(bh1 bh1Var, int i, byte b) {
        this.f17739i = b;
        this.f17740j = bh1Var;
    }
}
