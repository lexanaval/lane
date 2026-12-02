package p000;

import android.graphics.RectF;
import com.google.android.filament.gltfio.Animator;
import com.skiy.lane.R;

/* JADX INFO: renamed from: z */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0928z implements m83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f42552i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ Object f42553j;

    public /* synthetic */ C0928z(Object obj, byte b) {
        this.f42552i = b;
        this.f42553j = obj;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        boolean zM10737k;
        String strM2880a;
        byte b = this.f42552i;
        lb5 lb5Var = lb5.f19503i;
        dc9 dc9Var = dc9.f5870a;
        Object obj3 = this.f42553j;
        switch (b) {
            case 0:
                AbstractC0041b0 abstractC0041b0 = (AbstractC0041b0) obj3;
                k93 k93Var = (k93) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (k93Var.m6053T(iIntValue & 1, (iIntValue & 3) != 2)) {
                    abstractC0041b0.mo214a(0, k93Var);
                } else {
                    k93Var.m6056W();
                }
                return dc9Var;
            case 1:
                ty7 ty7Var = (ty7) obj3;
                e65.m2776G(ty7Var.m7465b1(), null, null, new C0782v1(ty7Var, ((Float) obj).floatValue(), ((Float) obj2).floatValue(), null), 3);
                return Boolean.TRUE;
            case 2:
                ((C0131df) obj3).m2380t(((Integer) obj).intValue(), ((Boolean) obj2).booleanValue());
                return dc9Var;
            case 3:
                C0943ze c0943ze = (C0943ze) obj3;
                k93 k93Var2 = (k93) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if (k93Var2.m6053T(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    lq3.m6935a(c0943ze.f43213k ? C0863x8.m11936K() : z14.m12787A(), null, null, 0L, k93Var2, 48, 12);
                } else {
                    k93Var2.m6056W();
                }
                return dc9Var;
            case 4:
                uj7 uj7VarM10881M = v15.m10881M((RectF) obj);
                uj7 uj7VarM10881M2 = v15.m10881M((RectF) obj2);
                switch (((px7) obj3).f28110i) {
                    case 13:
                        zM10737k = uj7VarM10881M.m10737k(uj7VarM10881M2);
                        break;
                    default:
                        zM10737k = uj7VarM10881M2.m10728a(uj7VarM10881M.m10732f());
                        break;
                }
                return Boolean.valueOf(zM10737k);
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                C0471mo c0471mo = (C0471mo) obj3;
                int iIntValue3 = ((Integer) obj).intValue();
                float fFloatValue = ((Float) obj2).floatValue();
                c0471mo.f22522c.m2904a();
                Animator animator = c0471mo.f22533n;
                if (animator != null) {
                    animator.m1905a(iIntValue3, fFloatValue);
                }
                return dc9Var;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                ((Integer) obj2).getClass();
                kf2.m6221a((C0616ql) obj3, (k93) obj, i15.m4828F(9));
                return dc9Var;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                ((Integer) obj2).getClass();
                p30.m8304e((if4) obj3, (k93) obj, i15.m4828F(1));
                return dc9Var;
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                int iIntValue4 = ((Integer) obj).intValue();
                wa4 wa4Var = (wa4) obj2;
                wa4Var.getClass();
                String strName = ((u30) obj3).f35038a.name();
                String str = wa4Var.f38439c;
                String str2 = wa4Var.f38438b;
                StringBuilder sbM7228p = ml1.m7228p("release:", strName, ":", str, ":");
                sbM7228p.append(str2);
                sbM7228p.append(":");
                sbM7228p.append(iIntValue4);
                return sbM7228p.toString();
            case 9:
                Integer num = (Integer) obj;
                num.getClass();
                ((fe8) obj3).put(num, (g80) obj2);
                return dc9Var;
            case 10:
                ((Integer) obj2).getClass();
                xr0.m12306b((rr0) obj3, (k93) obj, i15.m4828F(1));
                return dc9Var;
            case 11:
                n83 n83Var = (n83) obj3;
                k93 k93Var3 = (k93) obj;
                int iIntValue5 = ((Integer) obj2).intValue();
                if (k93Var3.m6053T(iIntValue5 & 1, (iIntValue5 & 3) != 2)) {
                    if (n83Var == null) {
                        k93Var3.m6065c0(1785882679);
                    } else {
                        k93Var3.m6065c0(-635127542);
                        n83Var.mo25g(uz0.f36301a.mo10593a(lb5Var), k93Var3, 0);
                    }
                    k93Var3.m6090p(false);
                } else {
                    k93Var3.m6056W();
                }
                return dc9Var;
            case 12:
                ((Integer) obj2).getClass();
                ((oi1) obj3).mo214a(i15.m4828F(1), (k93) obj);
                return dc9Var;
            case 13:
                k93 k93Var4 = (k93) obj3;
                ob5 ob5Var = (ob5) obj;
                ob5 ob5VarM11940O = (mb5) obj2;
                if (ob5VarM11940O instanceof si1) {
                    n83 n83Var2 = ((si1) ob5VarM11940O).f32334G;
                    o99.m7877w(3, n83Var2);
                    ob5VarM11940O = C0863x8.m11940O(k93Var4, (ob5) n83Var2.mo25g(lb5Var, k93Var4, 0));
                }
                return ob5Var.mo6714D(ob5VarM11940O);
            case 14:
                xl7 xl7Var = (xl7) obj3;
                ((Integer) obj).getClass();
                if (obj2 instanceof bi1) {
                    bi1 bi1Var = (bi1) obj2;
                    ye5 ye5Var = xl7Var.f40564h;
                    if (ye5Var == null) {
                        ye5 ye5Var2 = hx7.f13446a;
                        ye5Var = new ye5();
                        xl7Var.f40564h = ye5Var;
                    }
                    ye5Var.m12620k(bi1Var);
                    xl7Var.f40562f.m6248b(bi1Var);
                }
                if (obj2 instanceof o93) {
                    xl7Var.m12237e((o93) obj2);
                }
                if (obj2 instanceof hj7) {
                    ((hj7) obj2).m4576c();
                }
                return dc9Var;
            case 15:
                ((Integer) obj2).getClass();
                dz0.m2632L((yu8) obj3, (k93) obj, i15.m4828F(1));
                return dc9Var;
            case 16:
                s58 s58Var = (s58) obj3;
                k93 k93Var5 = (k93) obj;
                int iIntValue6 = ((Integer) obj2).intValue();
                if (k93Var5.m6053T(iIntValue6 & 1, (iIntValue6 & 3) != 2)) {
                    String strM3346n = f95.m3346n(R.string.m3c_dialog, k93Var5);
                    ob5 ob5Var2 = (ob5) s58Var.f31636k;
                    iw5 iw5Var = AbstractC0573pf.f27206a;
                    ob5 ob5VarM7973q = ob8.m7973q(ob5Var2, 280.0f, 560.0f, 10);
                    boolean zM6070f = k93Var5.m6070f(strM3346n);
                    Object objM6051Q = k93Var5.m6051Q();
                    if (zM6070f || objM6051Q == ti1.f33974a) {
                        objM6051Q = new C0712t5(strM3346n, (byte) 12);
                        k93Var5.m6083l0(objM6051Q);
                    }
                    ob5 ob5VarMo6714D = ob5VarM7973q.mo6714D(e38.m2744b(lb5Var, false, (y73) objM6051Q));
                    s15 s15VarM9036c = qz0.m9036c(fv7.f10105j, true);
                    int iHashCode = Long.hashCode(k93Var5.f17470T);
                    n16 n16VarM6082l = k93Var5.m6082l();
                    ob5 ob5VarM11941P = C0863x8.m11941P(k93Var5, ob5VarMo6714D);
                    ni1.f23866d.getClass();
                    k93Var5.m6071f0();
                    if (k93Var5.f17469S) {
                        k93Var5.m6080k(te4.f33812a0);
                    } else {
                        k93Var5.m6089o0();
                    }
                    tt4.m10372G(fv7.f10075F, k93Var5, s15VarM9036c);
                    tt4.m10372G(fv7.f10074E, k93Var5, n16VarM6082l);
                    tt4.m10372G(fv7.f10076G, k93Var5, Integer.valueOf(iHashCode));
                    tt4.m10369D(k93Var5);
                    tt4.m10372G(fv7.f10073D, k93Var5, ob5VarM11941P);
                    ml1.m7230r(0, (bh1) s58Var.f31638m, k93Var5, true);
                } else {
                    k93Var5.m6056W();
                }
                return dc9Var;
            case 17:
                k93 k93Var6 = (k93) obj;
                ((Integer) obj2).getClass();
                k93Var6.m6065c0(666084174);
                String str3 = ((cs8) obj3).f5057b;
                k93Var6.m6090p(false);
                return str3;
            case 18:
                k52 k52Var = (k52) obj3;
                k93 k93Var7 = (k93) obj;
                int iIntValue7 = ((Integer) obj2).intValue();
                if (k93Var7.m6053T(iIntValue7 & 1, (iIntValue7 & 3) != 2)) {
                    if (z14.m12812k(k52Var, i52.f13778a)) {
                        k93Var7.m6065c0(2126627968);
                        strM2880a = ec4.m2880a((dl8) xj8.f40412D.getValue(), new Object[0], k93Var7);
                    } else {
                        k93Var7.m6065c0(2126629721);
                        strM2880a = ec4.m2880a((dl8) xj8.f40414E.getValue(), new Object[0], k93Var7);
                    }
                    k93Var7.m6090p(false);
                    pw8.m8565b(strM2880a, null, bc1.f2451e, qu4.m8959o(20), null, null, cp4.m1997D(k93Var7), 0L, null, null, 0L, 0, false, 0, 0, null, null, k93Var7, 24960, 0, 261994);
                } else {
                    k93Var7.m6056W();
                }
                return dc9Var;
            case 19:
                ((Integer) obj2).getClass();
                yb4.m12576f((n82) obj3, (k93) obj, i15.m4828F(1));
                return dc9Var;
            case 20:
                ((Integer) obj2).getClass();
                ((l82) obj3).mo214a(i15.m4828F(1), (k93) obj);
                return dc9Var;
            case 21:
                ((Integer) obj2).getClass();
                sk2.m9877c((ak2) obj3, (k93) obj, i15.m4828F(1));
                return dc9Var;
            case 22:
                ((Integer) obj2).getClass();
                q53.m8651b((xc6) obj3, (k93) obj, i15.m4828F(1));
                return dc9Var;
            case 23:
                ((Float) obj2).getClass();
                ((ar7) obj).getClass();
                return Float.valueOf(((Number) ((tc6) obj3).f33711c.getValue()).floatValue());
            case 24:
                hc6 hc6Var = (hc6) obj3;
                k93 k93Var8 = (k93) obj;
                int iIntValue8 = ((Integer) obj2).intValue();
                if (k93Var8.m6053T(iIntValue8 & 1, (iIntValue8 & 3) != 2)) {
                    q53.m8654e(hc6Var.f12536c, null, k93Var8, 48);
                } else {
                    k93Var8.m6056W();
                }
                return dc9Var;
            case 25:
                k93 k93Var9 = (k93) obj;
                int iIntValue9 = ((Integer) obj2).intValue();
                if (k93Var9.m6053T(iIntValue9 & 1, (iIntValue9 & 3) != 2)) {
                    throw null;
                }
                k93Var9.m6056W();
                return dc9Var;
            case 26:
                ((Integer) obj2).getClass();
                xa3.m12006f((ua3) obj3, (k93) obj, i15.m4828F(9));
                return dc9Var;
            case 27:
                ((Integer) obj2).getClass();
                mb3.m7135b((db3) obj3, (k93) obj, i15.m4828F(1));
                return dc9Var;
            case 28:
                ((Integer) obj2).getClass();
                ck3.m1794b((el9) obj3, (k93) obj, i15.m4828F(1));
                return dc9Var;
            default:
                so3 so3Var = (so3) obj;
                Integer num2 = (Integer) obj2;
                num2.getClass();
                so3Var.getClass();
                return Long.valueOf(Math.max(((Number) ((qh1) obj3).mo5o(so3Var, num2)).longValue(), 0L));
        }
    }

    public /* synthetic */ C0928z(Object obj, int i, byte b) {
        this.f42552i = b;
        this.f42553j = obj;
    }
}
