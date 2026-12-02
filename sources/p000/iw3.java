package p000;

import android.content.Context;
import android.graphics.drawable.Drawable;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class iw3 implements m83 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f15300i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ Object f15301j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ Object f15302k;

    public /* synthetic */ iw3(Object obj, ef5 ef5Var, byte b) {
        this.f15300i = b;
        this.f15302k = obj;
        this.f15301j = ef5Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f15300i;
        C0769up c0769up = ti1.f33974a;
        dx8 dx8Var = null;
        dc9 dc9Var = dc9.f5870a;
        Object obj3 = this.f15302k;
        Object obj4 = this.f15301j;
        switch (b) {
            case 0:
                gy5 gy5Var = (gy5) obj3;
                nt6 nt6Var = (nt6) obj;
                float fFloatValue = ((Float) obj2).floatValue();
                nt6Var.getClass();
                if (((Boolean) ((ef5) obj4).getValue()).booleanValue()) {
                    nt6Var.m7707a();
                    float fM4324h = gy5Var.m4324h() + fFloatValue;
                    if (fM4324h > 0.0f) {
                        fM4324h = 0.0f;
                    }
                    gy5Var.m4325i(fM4324h);
                }
                return dc9Var;
            case 1:
                uk5 uk5Var = (uk5) obj3;
                ef5 ef5Var = (ef5) obj4;
                k93 k93Var = (k93) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (!k93Var.m6053T(iIntValue & 1, (iIntValue & 3) != 2)) {
                    k93Var.m6056W();
                } else if (uk5Var != null) {
                    k93Var.m6065c0(882540379);
                    boolean zM6070f = k93Var.m6070f(ef5Var);
                    Object objM6051Q = k93Var.m6051Q();
                    if (zM6070f || objM6051Q == c0769up) {
                        objM6051Q = new zq0(ef5Var, (byte) 28);
                        k93Var.m6083l0(objM6051Q);
                    }
                    o99.m7873s((w73) objM6051Q, null, false, null, null, null, j15.f15516k, k93Var, 805306368, 510);
                    k93Var.m6090p(false);
                } else {
                    k93Var.m6065c0(1589077710);
                    k93Var.m6090p(false);
                }
                return dc9Var;
            case 2:
                ze4 ze4Var = (ze4) obj4;
                m83 m83Var = (m83) obj3;
                k93 k93Var2 = (k93) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if (k93Var2.m6053T(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    Boolean bool = (Boolean) ze4Var.f43231g.getValue();
                    boolean zBooleanValue = bool.booleanValue();
                    k93Var2.m6069e0(bool);
                    boolean zM6072g = k93Var2.m6072g(zBooleanValue);
                    if (zBooleanValue) {
                        m83Var.mo5o(k93Var2, 0);
                    } else {
                        if (k93Var2.f17483l != 0) {
                            xi1.m12177a("No nodes can be emitted before calling deactivateToEndGroup");
                        }
                        if (!k93Var2.f17469S) {
                            if (zM6072g) {
                                fc8 fc8Var = k93Var2.f17457G;
                                int i = fc8Var.f9205g;
                                int i2 = fc8Var.f9206h;
                                ui1 ui1Var = k93Var2.f17463M;
                                ui1Var.getClass();
                                ui1Var.m10718d(false);
                                ui1Var.f35686b.f28453G.m10809N(rt5.f31126c);
                                C0863x8.m11945U(k93Var2.f17490s, i, i2);
                                k93Var2.f17457G.m3405t();
                            } else {
                                k93Var2.m6055V();
                            }
                        }
                    }
                    if (k93Var2.f17496y && k93Var2.f17457G.f9207i == k93Var2.f17497z) {
                        k93Var2.f17497z = -1;
                        k93Var2.f17496y = false;
                    }
                    k93Var2.m6090p(false);
                } else {
                    k93Var2.m6056W();
                }
                return dc9Var;
            case 3:
                ih4 ih4Var = (ih4) obj4;
                hh4 hh4Var = (hh4) obj3;
                k93 k93Var3 = (k93) obj;
                int iIntValue3 = ((Integer) obj2).intValue();
                if (k93Var3.m6053T(iIntValue3 & 1, (iIntValue3 & 3) != 2)) {
                    jh4 jh4Var = (jh4) ih4Var.f14583b.mo240b();
                    int iMo5702e = hh4Var.f12803c;
                    Object obj5 = hh4Var.f12801a;
                    if ((iMo5702e >= jh4Var.mo5698a() || !jh4Var.mo5699b(iMo5702e).equals(obj5)) && (iMo5702e = jh4Var.mo5702e(obj5)) != -1) {
                        hh4Var.f12803c = iMo5702e;
                    }
                    int i3 = iMo5702e;
                    if (i3 != -1) {
                        k93Var3.m6065c0(-1664741271);
                        ni0.m7570r(jh4Var, ih4Var.f14582a, i3, hh4Var.f12801a, k93Var3, 0);
                        k93Var3.m6090p(false);
                    } else {
                        k93Var3.m6065c0(-1664505826);
                        k93Var3.m6090p(false);
                    }
                    boolean zM6074h = k93Var3.m6074h(hh4Var);
                    Object objM6051Q2 = k93Var3.m6051Q();
                    if (zM6074h || objM6051Q2 == c0769up) {
                        objM6051Q2 = new mi3(hh4Var, (byte) 20);
                        k93Var3.m6083l0(objM6051Q2);
                    }
                    ni0.m7542b(obj5, (y73) objM6051Q2, k93Var3);
                } else {
                    k93Var3.m6056W();
                }
                return dc9Var;
            case 4:
                return ((mh4) obj3).mo294a(new nh4((ih4) obj4, (wm8) obj), ((nl1) obj2).f24018a);
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                bh1 bh1Var = (bh1) obj4;
                cj4 cj4Var = (cj4) obj3;
                k93 k93Var4 = (k93) obj;
                int iIntValue4 = ((Integer) obj2).intValue();
                if (k93Var4.m6053T(iIntValue4 & 1, (iIntValue4 & 3) != 2)) {
                    bh1Var.mo25g(cj4Var, k93Var4, 0);
                } else {
                    k93Var4.m6056W();
                }
                return dc9Var;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                ((Integer) obj2).getClass();
                wt4.m11676c((wd0) obj4, (o83) obj3, (k93) obj, i15.m4828F(1));
                return dc9Var;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                ef5 ef5Var2 = (ef5) obj4;
                qh3 qh3Var = (qh3) obj2;
                if (z14.m12812k((String) obj, ((C0715t8) obj3).m10105h())) {
                    ef5Var2.setValue(qh3Var);
                }
                return dc9Var;
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                ck7 ck7Var = (ck7) obj4;
                zj7 zj7Var = (zj7) obj3;
                nt6 nt6Var2 = (nt6) obj;
                nq5 nq5Var = (nq5) obj2;
                if (ck7Var.f4584i == null) {
                    ck7Var.f4584i = Boolean.valueOf(Math.abs(Float.intBitsToFloat((int) (nq5Var.f24231a >> 32))) > Math.abs(Float.intBitsToFloat((int) (nq5Var.f24231a & 4294967295L))));
                }
                if (z14.m12812k(ck7Var.f4584i, Boolean.TRUE)) {
                    zj7Var.f43474i = Float.intBitsToFloat((int) (nq5Var.f24231a >> 32));
                    nt6Var2.m7707a();
                }
                return dc9Var;
            case 9:
                ((Integer) obj2).getClass();
                k15.m5948e((jv7) obj4, (bh1) obj3, (k93) obj, i15.m4828F(1));
                return dc9Var;
            case 10:
                im5 im5Var = (im5) obj4;
                fm5 fm5Var = (fm5) obj3;
                x61 x61Var = (x61) obj;
                dd3 dd3Var = (dd3) obj2;
                te4 te4Var = im5Var.f14787C;
                if (te4Var.m10214L()) {
                    im5Var.f14808X = x61Var;
                    im5Var.f14807W = dd3Var;
                    we4.m11489a(te4Var).getSnapshotObserver().f3348a.m4495d(fm5Var, im5.f14781e0, im5Var);
                    im5Var.f14811a0 = false;
                } else {
                    im5Var.f14811a0 = true;
                }
                return dc9Var;
            case 11:
                gs1 gs1Var = (gs1) obj4;
                it5 it5Var = (it5) obj3;
                byte[] bArr = (byte[]) obj;
                String str = (String) obj2;
                if (bArr != null && str != null) {
                    gs1Var.m4265b(new b45(str, nl8.m7641c0(str, "gif", true), bArr), null, new ps5(it5Var, (byte) 0));
                }
                return dc9Var;
            case 12:
                ((Integer) obj2).getClass();
                y95.m12538p((List) obj4, (o01) obj3, (k93) obj, i15.m4828F(1));
                return dc9Var;
            case 13:
                zj7 zj7Var2 = (zj7) obj4;
                float fFloatValue2 = ((Float) obj).floatValue();
                ((Float) obj2).getClass();
                zj7Var2.f43474i += ((ti4) obj3).f33993b.mo4360a(fFloatValue2 - zj7Var2.f43474i);
                return dc9Var;
            case 14:
                ((Integer) obj2).getClass();
                na6.m7458b((fa6) obj4, (w73) obj3, (k93) obj, i15.m4828F(1));
                return dc9Var;
            case 15:
                ((Integer) obj2).getClass();
                gc6.m3998a((w73) obj4, (C0039az) obj3, (k93) obj, i15.m4828F(1));
                return dc9Var;
            case 16:
                ((Integer) obj2).getClass();
                mw6.m7354d((C0711t4) obj4, (ob5) obj3, (k93) obj, i15.m4828F(1));
                return dc9Var;
            case 17:
                ((Integer) obj2).getClass();
                m15.m7042c((a07) obj4, (ob5) obj3, (k93) obj, i15.m4828F(1));
                return dc9Var;
            case 18:
                ((Integer) obj2).getClass();
                m15.m7041b((jg8) obj4, (ob5) obj3, (k93) obj, i15.m4828F(1));
                return dc9Var;
            case 19:
                ((Integer) obj2).getClass();
                zy6.m13164e((jz6) obj4, (ob5) obj3, (k93) obj, i15.m4828F(49));
                return dc9Var;
            case 20:
                ((Integer) obj2).getClass();
                ((rg2) obj4).mo803i((bh1) obj3, (k93) obj, i15.m4828F(7));
                return dc9Var;
            case 21:
                ((Integer) obj2).getClass();
                e77.m2834a((w67) obj4, (w73) obj3, (k93) obj, i15.m4828F(9));
                return dc9Var;
            case 22:
                ((Integer) obj2).getClass();
                u77.m10651b((String) obj4, (b45) obj3, (k93) obj, i15.m4828F(65));
                return dc9Var;
            case 23:
                Float f = (Float) obj;
                f.floatValue();
                Float f2 = (Float) obj2;
                f2.floatValue();
                ((n83) obj4).mo25g(Float.valueOf(((gy5) obj3).m4324h()), f, f2);
                return dc9Var;
            case 24:
                bh1 bh1Var2 = (bh1) obj4;
                bx7 bx7Var = (bx7) obj3;
                k93 k93Var5 = (k93) obj;
                int iIntValue5 = ((Integer) obj2).intValue();
                if (k93Var5.m6053T(iIntValue5 & 1, (iIntValue5 & 3) != 2)) {
                    s15 s15VarM9036c = qz0.m9036c(fv7.f10105j, false);
                    int iHashCode = Long.hashCode(k93Var5.f17470T);
                    n16 n16VarM6082l = k93Var5.m6082l();
                    ob5 ob5VarM11941P = C0863x8.m11941P(k93Var5, lb5.f19503i);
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
                    bh1Var2.mo25g(bx7Var, k93Var5, 6);
                    k93Var5.m6090p(true);
                } else {
                    k93Var5.m6056W();
                }
                return dc9Var;
            case 25:
                zj7 zj7Var3 = (zj7) obj4;
                float fFloatValue3 = ((Float) obj).floatValue();
                ((Float) obj2).getClass();
                float f3 = zj7Var3.f43474i;
                zj7Var3.f43474i = ((iy7) obj3).mo4360a(fFloatValue3 - f3) + f3;
                return dc9Var;
            case 26:
                String str2 = (String) obj;
                str2.getClass();
                ((w73) obj4).mo240b();
                Boolean bool2 = (Boolean) ((m83) obj3).mo5o(str2, (String) obj2);
                bool2.booleanValue();
                return bool2;
            case 27:
                ((Integer) obj2).getClass();
                ((ko3) obj4).m6362k((Drawable) obj3, (k93) obj, i15.m4828F(49));
                return dc9Var;
            case 28:
                bh1 bh1Var3 = (bh1) obj4;
                xt8 xt8Var = (xt8) obj3;
                k93 k93Var6 = (k93) obj;
                int iIntValue6 = ((Integer) obj2).intValue();
                if (k93Var6.m6053T(iIntValue6 & 1, (iIntValue6 & 3) != 2)) {
                    bh1Var3.mo25g(xt8Var, k93Var6, 6);
                } else {
                    k93Var6.m6056W();
                }
                return dc9Var;
            default:
                yu8 yu8Var = (yu8) obj4;
                zo1 zo1Var = (zo1) obj3;
                sr8 sr8Var = (sr8) obj;
                Context context = (Context) obj2;
                boolean zM12728h = yu8Var.m12728h();
                C0699st c0699stM12731k = yu8Var.m12731k();
                String str3 = c0699stM12731k != null ? c0699stM12731k.f32825j : null;
                dx8 dx8Var2 = yu8Var.f42402v;
                if (dx8Var2 != null) {
                    long j = dx8Var2.f6870a;
                    wq5 wq5Var = yu8Var.f42382b;
                    dx8Var = new dx8(qr4.m8900c(wq5Var.mo10783l((int) (j >> 32)), wq5Var.mo10783l((int) (j & 4294967295L))));
                }
                b56.m916a(sr8Var, context, zM12728h, str3, dx8Var, yu8Var.f42389i, new iv7(yu8Var, zo1Var, context, (byte) 6));
                return dc9Var;
        }
    }

    public /* synthetic */ iw3(Object obj, Object obj2, byte b) {
        this.f15300i = b;
        this.f15301j = obj;
        this.f15302k = obj2;
    }

    public /* synthetic */ iw3(Object obj, Object obj2, int i, byte b) {
        this.f15300i = b;
        this.f15301j = obj;
        this.f15302k = obj2;
    }
}
