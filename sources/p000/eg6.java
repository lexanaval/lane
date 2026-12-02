package p000;

import android.view.MotionEvent;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class eg6 implements y73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f7650i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ Object f7651j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ Object f7652k;

    public /* synthetic */ eg6(String str, nc7 nc7Var, id7 id7Var) {
        this.f7650i = (byte) 25;
        this.f7651j = str;
        this.f7652k = id7Var;
    }

    /* JADX WARN: Code duplicated, block: B:112:0x03fc  */
    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        Object value;
        Object value2;
        boolean z = false;
        ae9 ae9Var = null;
        switch (this.f7650i) {
            case 0:
                ud7 ud7Var = (ud7) this.f7651j;
                mm7 mm7Var = (mm7) this.f7652k;
                ((x92) obj).getClass();
                return new f90(ud7Var, mm7Var, (byte) 13);
            case 1:
                ai6 ai6Var = (ai6) this.f7651j;
                String str = (String) this.f7652k;
                ((sn4) obj).getClass();
                str.getClass();
                ai6Var.f860b.m3024e(str);
                return new ja0((byte) 7);
            case 2:
                hi6 hi6Var = (hi6) this.f7651j;
                gs1 gs1Var = (gs1) this.f7652k;
                ((x92) obj).getClass();
                hi6Var.f12850a = true;
                return new f90(hi6Var, gs1Var, (byte) 14);
            case 3:
                hi6 hi6Var2 = (hi6) this.f7651j;
                ef5 ef5Var = (ef5) this.f7652k;
                b45 b45Var = (b45) obj;
                hi6Var2.f12851b = null;
                if (hi6Var2.f12850a && b45Var != null) {
                    ((y73) ef5Var.getValue()).mo37c(b45Var);
                }
                return dc9.f5870a;
            case 4:
                ej6 ej6Var = (ej6) this.f7651j;
                gj6 gj6Var = (gj6) this.f7652k;
                ku7 ku7Var = (ku7) obj;
                ku7Var.getClass();
                ej6Var.f7847b.m3115c0(ku7Var, gj6Var);
                return dc9.f5870a;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                ej6 ej6Var2 = (ej6) this.f7651j;
                ArrayList arrayList = (ArrayList) this.f7652k;
                ku7 ku7Var2 = (ku7) obj;
                ku7Var2.getClass();
                ej6Var2.f7848c.m3116d0(ku7Var2, arrayList);
                return dc9.f5870a;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                yi4 yi4Var = (yi4) this.f7651j;
                ef5 ef5Var2 = (ef5) this.f7652k;
                float fFloatValue = ((Float) obj).floatValue();
                if (Math.abs(fFloatValue) <= Float.MAX_VALUE) {
                    ((iq6) ((w73) ef5Var2.getValue()).mo240b()).m5240a(yi4Var, fFloatValue);
                    z = true;
                }
                return Boolean.valueOf(z);
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                jo5 jo5Var = (jo5) this.f7651j;
                nk6 nk6Var = (nk6) this.f7652k;
                ((x92) obj).getClass();
                return new f90(jo5Var, nk6Var, (byte) 15);
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                il6 il6Var = (il6) this.f7651j;
                kl6 kl6Var = (kl6) this.f7652k;
                ku7 ku7Var3 = (ku7) obj;
                ku7Var3.getClass();
                il6Var.f14744c.m3115c0(ku7Var3, kl6Var);
                return dc9.f5870a;
            case 9:
                il6 il6Var2 = (il6) this.f7651j;
                as6 as6Var = (as6) this.f7652k;
                ku7 ku7Var4 = (ku7) obj;
                ku7Var4.getClass();
                il6Var2.f14746e.m3115c0(ku7Var4, as6Var);
                return dc9.f5870a;
            case 10:
                String str2 = (String) this.f7651j;
                es6 es6Var = (es6) this.f7652k;
                dn6 dn6Var = (dn6) obj;
                dn6Var.getClass();
                if (z14.m12812k(dn6Var.f6406a, str2) && dn6Var.f6409d == es6Var) {
                    z = true;
                }
                return Boolean.valueOf(z);
            case 11:
                sq6 sq6Var = (sq6) this.f7651j;
                ef5 ef5Var3 = (ef5) this.f7652k;
                ((x92) obj).getClass();
                return new f90(sq6Var, ef5Var3, (byte) 16);
            case 12:
                String str3 = (String) this.f7651j;
                ms6 ms6Var = (ms6) this.f7652k;
                Set set = (Set) obj;
                set.getClass();
                if (set.contains(str3)) {
                    ms6Var.m7327v();
                }
                return dc9.f5870a;
            case 13:
                s58 s58Var = (s58) this.f7651j;
                tt6 tt6Var = (tt6) this.f7652k;
                MotionEvent motionEvent = (MotionEvent) obj;
                if (motionEvent.getActionMasked() == 0) {
                    s58Var.f31636k = ((Boolean) ((C0955zq) tt6Var.m10401a()).mo37c(motionEvent)).booleanValue() ? st6.f32852j : st6.f32853k;
                } else {
                    ((C0955zq) tt6Var.m10401a()).mo37c(motionEvent);
                }
                return dc9.f5870a;
            case 14:
                xh0 xh0Var = (xh0) this.f7651j;
                ei1 ei1Var = (ei1) this.f7652k;
                xh0Var.m12142a(ei1Var);
                return new f90(xh0Var, ei1Var, (byte) 17);
            case 15:
                qn4 qn4Var = (qn4) this.f7651j;
                C0400kr c0400kr = (C0400kr) this.f7652k;
                ((x92) obj).getClass();
                dr0 dr0Var = new dr0(qn4Var, c0400kr);
                qn4Var.m8800a(dr0Var);
                return new f90(qn4Var, dr0Var, (byte) 18);
            case 16:
                l12 l12Var = (l12) this.f7651j;
                ef5 ef5Var4 = (ef5) this.f7652k;
                ar7 ar7Var = (ar7) obj;
                ar7Var.getClass();
                float fM2599k = (4 - l12Var.m2599k()) - l12Var.m2600l();
                boolean zBooleanValue = ((Boolean) ef5Var4.getValue()).booleanValue();
                long j = ar7Var.f1570z >> 32;
                ar7Var.m559B(zBooleanValue ? Float.intBitsToFloat((int) j) * 2.0f : Float.intBitsToFloat((int) j) * fM2599k);
                ar7Var.m560D(ar7Var.f1547B.mo184b() * 8.0f * nv4.m7751j(Math.abs(fM2599k), 0.0f, 1.0f));
                return dc9.f5870a;
            case 17:
                jz6 jz6Var = (jz6) this.f7651j;
                fz6 fz6Var = (fz6) this.f7652k;
                ((x92) obj).getClass();
                if (jz6Var != null) {
                    mg8 mg8Var = fz6Var.f10268d;
                    String str4 = jz6Var.f17053a;
                    t07 t07Var = (t07) fz6Var.f10266b.f32186i.getValue();
                    if (t07Var == null || nl8.m7654p0(str4)) {
                        fz6Var.m3867u();
                    } else if (z14.m12812k(fz6Var.f10270f, t07Var)) {
                        jz6 jz6Var2 = ((az6) mg8Var.getValue()).f1879a;
                        if (z14.m12812k(jz6Var2 != null ? jz6Var2.f17053a : null, str4)) {
                            do {
                                value = mg8Var.getValue();
                            } while (!mg8Var.m7179k(value, az6.m718a((az6) value, jz6Var, null, null, 14)));
                        } else {
                            fz6Var.m3867u();
                            fz6Var.f10270f = t07Var;
                            long j2 = fz6Var.f10271g + 1;
                            fz6Var.f10271g = j2;
                            az6 az6Var = new az6(jz6Var, j2, 6);
                            mg8Var.getClass();
                            mg8Var.m7181m(null, az6Var);
                            fz6Var.f10273i.m13188A();
                            fz6Var.m3868v();
                        }
                    } else {
                        fz6Var.m3867u();
                        fz6Var.f10270f = t07Var;
                        long j3 = fz6Var.f10271g + 1;
                        fz6Var.f10271g = j3;
                        az6 az6Var2 = new az6(jz6Var, j3, 6);
                        mg8Var.getClass();
                        mg8Var.m7181m(null, az6Var2);
                        fz6Var.f10273i.m13188A();
                        fz6Var.m3868v();
                    }
                }
                return new C0198f9(fz6Var, (byte) 24);
            case 18:
                fz6 fz6Var2 = (fz6) this.f7651j;
                az6 az6Var3 = (az6) this.f7652k;
                String str5 = (String) obj;
                str5.getClass();
                long j4 = az6Var3.f1882d;
                mg8 mg8Var2 = fz6Var2.f10268d;
                if (fz6Var2.m3866t() && ((az6) mg8Var2.getValue()).f1882d == j4 && !((wz6) fz6Var2.f10273i.f44145h.f32186i.getValue()).f39481d && str5.length() <= 1000) {
                    do {
                        value2 = mg8Var2.getValue();
                    } while (!mg8Var2.m7179k(value2, az6.m718a((az6) value2, null, str5, null, 13)));
                }
                return dc9.f5870a;
            case 19:
                n57 n57Var = (n57) this.f7651j;
                ef5 ef5Var5 = (ef5) this.f7652k;
                ch0 ch0Var = (ch0) obj;
                ch0Var.getClass();
                n57Var.m7418e(ch0Var);
                ef5Var5.setValue(Boolean.FALSE);
                return dc9.f5870a;
            case 20:
                ch0 ch0Var2 = (ch0) this.f7651j;
                List list = (List) this.f7652k;
                md2 md2Var = (md2) obj;
                md2Var.getClass();
                float fMo859r0 = md2Var.mo859r0(1.5f);
                double d = (((double) ch0Var2.f4275c) * 3.141592653589793d) / 180.0d;
                long jM7696h = nq5.m7696h(Float.intBitsToFloat((int) (md2Var.mo7155h() >> 32)) / 2.0f, (((long) Float.floatToRawIntBits((float) Math.cos(d))) << 32) | (((long) Float.floatToRawIntBits((float) Math.sin(d))) & 4294967295L));
                md2.m7151m(md2Var, new oo4(list, null, nq5.m7694f(md2Var.mo7154K0(), jM7696h), nq5.m7695g(md2Var.mo7154K0(), jM7696h), 0), (ib8.m4954c(md2Var.mo7155h()) / 2.0f) - (fMo859r0 / 2.0f), 0L, new vl8(fMo859r0, 0.0f, 0, 0, null, 30), 108);
                return dc9.f5870a;
            case 21:
                k87 k87Var = (k87) this.f7651j;
                gs1 gs1Var2 = (gs1) this.f7652k;
                ((x92) obj).getClass();
                k87Var.f17425a = true;
                return new f90(k87Var, gs1Var2, (byte) 19);
            case 22:
                k87 k87Var2 = (k87) this.f7651j;
                ef5 ef5Var6 = (ef5) this.f7652k;
                b45 b45Var2 = (b45) obj;
                k87Var2.f17426b = null;
                if (k87Var2.f17425a && b45Var2 != null) {
                    ((y73) ef5Var6.getValue()).mo37c(b45Var2);
                }
                return dc9.f5870a;
            case 23:
                w73 w73Var = (w73) this.f7651j;
                C0951zm c0951zm = (C0951zm) this.f7652k;
                md2 md2Var2 = (md2) obj;
                md2Var2.getClass();
                float fM7751j = nv4.m7751j(((Number) w73Var.mo240b()).intValue(), md2Var2.mo859r0(14.0f), Float.intBitsToFloat((int) (md2Var2.mo7155h() >> 32)) - md2Var2.mo859r0(14.0f));
                float fMo859r1 = md2Var2.mo859r0(8.0f);
                c0951zm.m13058j();
                c0951zm.m13056h(fM7751j - fMo859r1, -1.0f);
                c0951zm.m13055g(fM7751j - md2Var2.mo859r0(2.0f), Float.intBitsToFloat((int) (md2Var2.mo7155h() & 4294967295L)) - md2Var2.mo859r0(1.0f));
                c0951zm.f43576a.quadTo(fM7751j, md2Var2.mo859r0(1.0f) + Float.intBitsToFloat((int) (md2Var2.mo7155h() & 4294967295L)), md2Var2.mo859r0(2.0f) + fM7751j, Float.intBitsToFloat((int) (md2Var2.mo7155h() & 4294967295L)) - md2Var2.mo859r0(1.0f));
                c0951zm.m13055g(fM7751j + fMo859r1, -1.0f);
                c0951zm.m13052d();
                md2.m7147Z0(md2Var2, c0951zm, bc1.f2451e, 0.0f, null, 60);
                return dc9.f5870a;
            case 24:
                y79 y79Var = (y79) this.f7651j;
                hy5 hy5Var = (hy5) this.f7652k;
                ar7 ar7Var2 = (ar7) obj;
                ar7Var2.getClass();
                float fFloatValue2 = (((Number) y79Var.f41490r.getValue()).floatValue() * 0.14f) + 0.86f;
                ar7Var2.m572q(fFloatValue2);
                ar7Var2.m573r(fFloatValue2);
                float fMin = Math.min(ar7Var2.f1547B.mo184b() * 14.0f, Float.intBitsToFloat((int) (ar7Var2.f1570z >> 32)) / 2.0f);
                ar7Var2.m577z(yy4.m12756i(Float.intBitsToFloat((int) (ar7Var2.f1570z >> 32)) > 0.0f ? nv4.m7751j(hy5Var.m4727h(), fMin, Float.intBitsToFloat((int) (ar7Var2.f1570z >> 32)) - fMin) / Float.intBitsToFloat((int) (ar7Var2.f1570z >> 32)) : 0.5f, 1.0f));
                return dc9.f5870a;
            case 25:
                String str6 = (String) this.f7651j;
                id7 id7Var = (id7) this.f7652k;
                String str7 = (String) obj;
                str7.getClass();
                l54 l54Var = id7.f14395h;
                l54Var.getClass();
                ed7 ed7Var = (ed7) l54Var.m2762b(ed7.Companion.serializer(), str7);
                if (ed7Var.f7551a == 2 && !nl8.m7654p0(ed7Var.f7552b) && z14.m12812k(ed7Var.f7553c, str6) && z14.m12812k(ed7Var.f7554d, "fcm") && z14.m12812k(ed7Var.f7555e, "android") && ed7Var.f7556f && ed7Var.f7557g > 0) {
                    return new pq7(dc9.f5870a);
                }
                id7Var.getClass();
                return new nq7(new rk5("Invalid push registration receipt"));
            case 26:
                hj1 hj1Var = (hj1) this.f7651j;
                ye5 ye5Var = (ye5) this.f7652k;
                hj1Var.m4566z(obj);
                if (ye5Var != null) {
                    ye5Var.m12610a(obj);
                }
                return dc9.f5870a;
            case 27:
                oj7 oj7Var = (oj7) this.f7651j;
                Throwable th = (Throwable) this.f7652k;
                Throwable th2 = (Throwable) obj;
                synchronized (oj7Var.f25572c) {
                    if (th == null) {
                        th = null;
                    } else if (th2 != null) {
                        if (th2 instanceof CancellationException) {
                            th2 = null;
                        }
                        if (th2 != null) {
                            kf2.m6228h(th, th2);
                        }
                    }
                    oj7Var.f25574e = th;
                    mg8 mg8Var3 = oj7Var.f25590u;
                    lj7 lj7Var = lj7.f19949i;
                    mg8Var3.getClass();
                    mg8Var3.m7181m(null, lj7Var);
                }
                return dc9.f5870a;
            case 28:
                xi5 xi5Var = (xi5) this.f7651j;
                it7 it7Var = (it7) this.f7652k;
                ui5 ui5Var = (ui5) obj;
                dc9 dc9Var = dc9.f5870a;
                xn2 xn2Var = xn2.f40641i;
                ui5Var.getClass();
                rb0 rb0Var = it7Var.f15191b.f14331y;
                if (rb0Var != null) {
                    if (!rb0Var.f30254h) {
                        rb0Var = null;
                    }
                    if (rb0Var != null) {
                        ae9Var = rb0Var.f30255i;
                    }
                }
                xi5Var.getClass();
                ui5 ui5Var2 = new ui5(ui5Var.f35708g, ae9Var != null ? new os5(ae9Var.f655b, ae9Var.f656c, ae9Var.f660g) : ut4.INSTANCE, fk7.m3566a(vb0.class), xn2Var);
                y95.m12544v(ui5Var2, fk7.m3566a(ut4.class), new bh1(844649320, true, new wb0(xi5Var, (byte) 0)));
                y95.m12544v(ui5Var2, fk7.m3566a(os5.class), z14.f42692b);
                ui5Var.f35710i.add(ui5Var2.m10720c());
                return dc9Var;
            default:
                it7 it7Var2 = (it7) this.f7651j;
                ef5 ef5Var7 = (ef5) this.f7652k;
                ((sn4) obj).getClass();
                if (z14.m12812k((Boolean) ef5Var7.getValue(), Boolean.TRUE) && it7Var2.f15191b.f14320n.f32186i.getValue() != null) {
                    e65.m2776G(r00.m9066R(it7Var2), null, null, new et7(it7Var2, null, (byte) 5), 3);
                }
                return new ja0((byte) 10);
        }
    }

    public /* synthetic */ eg6(Object obj, Object obj2, byte b) {
        this.f7650i = b;
        this.f7651j = obj;
        this.f7652k = obj2;
    }
}
