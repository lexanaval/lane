package p000;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class iw1 implements ex2 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f15296i;

    /* JADX INFO: renamed from: j */
    public final Object f15297j;

    public /* synthetic */ iw1(Object obj, byte b) {
        this.f15296i = b;
        this.f15297j = obj;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0180  */
    /* JADX WARN: Code duplicated, block: B:121:0x01c5  */
    /* JADX WARN: Code duplicated, block: B:131:0x01df  */
    /* JADX WARN: Code duplicated, block: B:154:0x0248  */
    /* JADX WARN: Code duplicated, block: B:167:0x0281  */
    /* JADX WARN: Code duplicated, block: B:23:0x0062  */
    /* JADX WARN: Code duplicated, block: B:52:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:65:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:81:0x0132  */
    /* JADX WARN: Code duplicated, block: B:9:0x0023  */
    @Override // p000.ex2
    /* JADX INFO: renamed from: a */
    public final Object mo418a(fx2 fx2Var, nn1 nn1Var) throws Throwable {
        zw1 zw1Var;
        yk2 yk2Var;
        jx2 jx2Var;
        Iterator it;
        fx2 fx2Var2;
        xx2 xx2Var;
        Object obj;
        C0225g e;
        a94 a94Var;
        g94 g94Var;
        wo7 wo7Var;
        C0300i0 c0300i0;
        su7 su7Var;
        Throwable th;
        dg8 dg8Var;
        byte b = this.f15296i;
        dc9 dc9Var = dc9.f5870a;
        Object obj2 = this.f15297j;
        ap1 ap1Var = ap1.f1423i;
        switch (b) {
            case 0:
                Object objMo418a = ((ux2) obj2).mo418a(new y90(fx2Var, (byte) 3), nn1Var);
                return objMo418a == ap1Var ? objMo418a : dc9Var;
            case 1:
                if (nn1Var instanceof zw1) {
                    zw1Var = (zw1) nn1Var;
                    int i = zw1Var.f44005m;
                    if ((i & Integer.MIN_VALUE) != 0) {
                        zw1Var.f44005m = i - Integer.MIN_VALUE;
                    } else {
                        zw1Var = new zw1(this, nn1Var);
                    }
                } else {
                    zw1Var = new zw1(this, nn1Var);
                }
                Object obj3 = zw1Var.f44004l;
                int i2 = zw1Var.f44005m;
                if (i2 == 0) {
                    yy4.m12769w(obj3);
                    y90 y90Var = new y90(fx2Var, (byte) 4);
                    zw1Var.f44005m = 1;
                    if (((ov1) obj2).mo418a(y90Var, zw1Var) == ap1Var) {
                        return ap1Var;
                    }
                } else {
                    if (i2 != 1) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    yy4.m12769w(obj3);
                }
                return dc9Var;
            case 2:
                if (nn1Var instanceof yk2) {
                    yk2Var = (yk2) nn1Var;
                    int i3 = yk2Var.f41985m;
                    if ((i3 & Integer.MIN_VALUE) != 0) {
                        yk2Var.f41985m = i3 - Integer.MIN_VALUE;
                    } else {
                        yk2Var = new yk2(this, nn1Var);
                    }
                } else {
                    yk2Var = new yk2(this, nn1Var);
                }
                Object obj4 = yk2Var.f41984l;
                int i4 = yk2Var.f41985m;
                if (i4 != 0) {
                    if (i4 == 1) {
                        yy4.m12769w(obj4);
                        return dc9Var;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj4);
                y90 y90Var2 = new y90(fx2Var, (byte) 6);
                yk2Var.f41985m = 1;
                ((mg8) obj2).mo418a(y90Var2, yk2Var);
                return ap1Var;
            case 3:
                x42 x42Var = new x42((mx2) obj2, fx2Var, null, (byte) 3);
                hx2 hx2Var = new hx2(nn1Var, nn1Var.mo914q());
                Object objM9404v = rq4.m9404v(hx2Var, true, hx2Var, x42Var);
                return objM9404v == ap1Var ? objM9404v : dc9Var;
            case 4:
                if (nn1Var instanceof jx2) {
                    jx2Var = (jx2) nn1Var;
                    int i5 = jx2Var.f16881m;
                    if ((i5 & Integer.MIN_VALUE) != 0) {
                        jx2Var.f16881m = i5 - Integer.MIN_VALUE;
                    } else {
                        jx2Var = new jx2(this, nn1Var);
                    }
                } else {
                    jx2Var = new jx2(this, nn1Var);
                }
                Object obj5 = jx2Var.f16880l;
                int i6 = jx2Var.f16881m;
                if (i6 == 0) {
                    yy4.m12769w(obj5);
                    it = ((ArrayList) obj2).iterator();
                    fx2Var2 = fx2Var;
                } else {
                    if (i6 != 1) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    it = jx2Var.f16884p;
                    fx2 fx2Var3 = jx2Var.f16883o;
                    yy4.m12769w(obj5);
                    fx2Var2 = fx2Var3;
                }
                while (it.hasNext()) {
                    Object next = it.next();
                    jx2Var.f16883o = fx2Var2;
                    jx2Var.f16884p = it;
                    jx2Var.f16881m = 1;
                    if (fx2Var2.mo104j(next, jx2Var) == ap1Var) {
                        return ap1Var;
                    }
                }
                return dc9Var;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                Object objMo104j = fx2Var.mo104j(obj2, nn1Var);
                return objMo104j == ap1Var ? objMo104j : dc9Var;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                if (nn1Var instanceof xx2) {
                    xx2Var = (xx2) nn1Var;
                    int i7 = xx2Var.f41010m;
                    if ((i7 & Integer.MIN_VALUE) != 0) {
                        xx2Var.f41010m = i7 - Integer.MIN_VALUE;
                    } else {
                        xx2Var = new xx2(this, nn1Var);
                    }
                } else {
                    xx2Var = new xx2(this, nn1Var);
                }
                Object obj6 = xx2Var.f41009l;
                int i8 = xx2Var.f41010m;
                if (i8 != 0) {
                    if (i8 != 1) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    obj = xx2Var.f41012o;
                    try {
                        yy4.m12769w(obj6);
                    } catch (C0225g e2) {
                        e = e2;
                        if (e.f10285i != obj) {
                            throw e;
                        }
                    }
                    break;
                } else {
                    yy4.m12769w(obj6);
                    Object obj7 = new Object();
                    try {
                        C0166ee c0166ee = new C0166ee((Serializable) new ak7(), fx2Var, obj7, (byte) 8);
                        xx2Var.f41012o = obj7;
                        xx2Var.f41010m = 1;
                        if (((tv1) obj2).mo418a(c0166ee, xx2Var) == ap1Var) {
                            return ap1Var;
                        }
                    } catch (C0225g e3) {
                        obj = obj7;
                        e = e3;
                        if (e.f10285i != obj) {
                            throw e;
                        }
                    }
                }
                return dc9Var;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                Object objMo418a2 = ((iw1) obj2).mo418a(new y90(fx2Var, (byte) 7), nn1Var);
                return objMo418a2 == ap1Var ? objMo418a2 : dc9Var;
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                if (nn1Var instanceof a94) {
                    a94Var = (a94) nn1Var;
                    int i9 = a94Var.f387m;
                    if ((i9 & Integer.MIN_VALUE) != 0) {
                        a94Var.f387m = i9 - Integer.MIN_VALUE;
                    } else {
                        a94Var = new a94(this, nn1Var);
                    }
                } else {
                    a94Var = new a94(this, nn1Var);
                }
                Object obj8 = a94Var.f386l;
                int i10 = a94Var.f387m;
                if (i10 == 0) {
                    yy4.m12769w(obj8);
                    y90 y90Var3 = new y90(fx2Var, (byte) 16);
                    a94Var.f387m = 1;
                    if (((z90) obj2).mo418a(y90Var3, a94Var) == ap1Var) {
                        return ap1Var;
                    }
                } else {
                    if (i10 != 1) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    yy4.m12769w(obj8);
                }
                return dc9Var;
            case 9:
                if (nn1Var instanceof g94) {
                    g94Var = (g94) nn1Var;
                    int i11 = g94Var.f10728m;
                    if ((i11 & Integer.MIN_VALUE) != 0) {
                        g94Var.f10728m = i11 - Integer.MIN_VALUE;
                    } else {
                        g94Var = new g94(this, nn1Var);
                    }
                } else {
                    g94Var = new g94(this, nn1Var);
                }
                Object obj9 = g94Var.f10727l;
                int i12 = g94Var.f10728m;
                if (i12 == 0) {
                    yy4.m12769w(obj9);
                    y90 y90Var4 = new y90(fx2Var, (byte) 18);
                    g94Var.f10728m = 1;
                    if (((iw1) obj2).mo418a(y90Var4, g94Var) == ap1Var) {
                        return ap1Var;
                    }
                } else {
                    if (i12 != 1) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    yy4.m12769w(obj9);
                }
                return dc9Var;
            case 10:
                if (nn1Var instanceof wo7) {
                    wo7Var = (wo7) nn1Var;
                    int i13 = wo7Var.f39075m;
                    if ((i13 & Integer.MIN_VALUE) != 0) {
                        wo7Var.f39075m = i13 - Integer.MIN_VALUE;
                    } else {
                        wo7Var = new wo7(this, nn1Var);
                    }
                } else {
                    wo7Var = new wo7(this, nn1Var);
                }
                Object obj10 = wo7Var.f39074l;
                int i14 = wo7Var.f39075m;
                if (i14 != 0) {
                    if (i14 == 1) {
                        yy4.m12769w(obj10);
                        return dc9Var;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj10);
                y90 y90Var5 = new y90(fx2Var, (byte) 28);
                wo7Var.f39075m = 1;
                ((lo2) obj2).mo418a(y90Var5, wo7Var);
                return ap1Var;
            case 11:
                if (nn1Var instanceof C0300i0) {
                    c0300i0 = (C0300i0) nn1Var;
                    int i15 = c0300i0.f13567o;
                    if ((i15 & Integer.MIN_VALUE) != 0) {
                        c0300i0.f13567o = i15 - Integer.MIN_VALUE;
                    } else {
                        c0300i0 = new C0300i0(this, nn1Var);
                    }
                } else {
                    c0300i0 = new C0300i0(this, nn1Var);
                }
                Object obj11 = c0300i0.f13565m;
                int i16 = c0300i0.f13567o;
                if (i16 != 0) {
                    if (i16 != 1) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    su7Var = c0300i0.f13564l;
                    try {
                        yy4.m12769w(obj11);
                        su7Var.mo3172x();
                        return dc9Var;
                    } catch (Throwable th2) {
                        th = th2;
                        su7Var.mo3172x();
                        throw th;
                    }
                }
                yy4.m12769w(obj11);
                qo1 qo1Var = c0300i0.f27540j;
                qo1Var.getClass();
                su7 su7Var2 = new su7(fx2Var, qo1Var);
                try {
                    c0300i0.f13564l = su7Var2;
                    c0300i0.f13567o = 1;
                    Object objMo5o = ((m83) obj2).mo5o(su7Var2, c0300i0);
                    if (objMo5o != ap1Var) {
                        objMo5o = dc9Var;
                    }
                    if (objMo5o == ap1Var) {
                        return ap1Var;
                    }
                    su7Var = su7Var2;
                    su7Var.mo3172x();
                    return dc9Var;
                } catch (Throwable th3) {
                    su7Var = su7Var2;
                    th = th3;
                    su7Var.mo3172x();
                    throw th;
                }
            default:
                if (nn1Var instanceof dg8) {
                    dg8Var = (dg8) nn1Var;
                    int i17 = dg8Var.f6141m;
                    if ((i17 & Integer.MIN_VALUE) != 0) {
                        dg8Var.f6141m = i17 - Integer.MIN_VALUE;
                    } else {
                        dg8Var = new dg8(this, nn1Var);
                    }
                } else {
                    dg8Var = new dg8(this, nn1Var);
                }
                Object obj12 = dg8Var.f6140l;
                int i18 = dg8Var.f6141m;
                if (i18 != 0) {
                    if (i18 == 1) {
                        throw ov6.m8176d(obj12);
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj12);
                s10 s10Var = new s10(new xj7(), fx2Var, (byte) 22);
                dg8Var.f6141m = 1;
                ((dn8) obj2).mo418a(s10Var, dg8Var);
                return ap1Var;
        }
    }
}
