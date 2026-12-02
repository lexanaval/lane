package p000;

import android.view.MotionEvent;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class oy4 implements y73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f26486i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ Object f26487j;

    public /* synthetic */ oy4(Object obj, byte b) {
        this.f26486i = b;
        this.f26487j = obj;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        byte b = this.f26486i;
        Throwable th = null;
        dc9 dc9Var = dc9.f5870a;
        Object obj2 = this.f26487j;
        switch (b) {
            case 0:
                return Float.valueOf(((xv4) obj2).m12325a(((Float) obj).floatValue(), vv4.f37614i));
            case 1:
                return ((a15) obj2).m35c(((Integer) obj).intValue());
            case 2:
                ar7 ar7Var = (ar7) obj;
                ar7Var.getClass();
                ar7Var.m559B(((ta5) obj2).f33614b.m4324h());
                return dc9Var;
            case 3:
                bb5 bb5Var = (bb5) obj2;
                bb5Var.show();
                return new C0198f9(bb5Var, (byte) 19);
            case 4:
                ((xf5) obj2).mo11013g(null);
                return dc9Var;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                tj5 tj5Var = (tj5) obj2;
                bi5 bi5Var = (bi5) obj;
                bi5Var.getClass();
                ei5 ei5Var = bi5Var.f2697p;
                qi5 qi5Var = bi5Var.f2691j;
                if (qi5Var == null) {
                    qi5Var = null;
                }
                if (qi5Var != null) {
                    ei5Var.m2931a();
                    qi5 qi5VarMo10323c = tj5Var.mo10323c(qi5Var);
                    if (qi5VarMo10323c != null) {
                        return qi5VarMo10323c.equals(qi5Var) ? bi5Var : tj5Var.m10322b().m4106b(qi5VarMo10323c, qi5VarMo10323c.m8723a(ei5Var.m2931a()));
                    }
                }
                return null;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                ((pe5) obj2).m8393a((mb5) obj);
                return Boolean.TRUE;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                in5 in5Var = (in5) obj2;
                o38 o38Var = (o38) obj;
                o38Var.getClass();
                m38.m7100r(o38Var, in5Var.f14912j ? jd4.m5641b(mc4.f21543W9, new Object[0]) : in5Var.f14911i ? jd4.m5641b(mc4.f21678fa, new Object[0]) : jd4.m5641b(mc4.f21900td, new Object[0]));
                return dc9Var;
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                q91 q91Var = (q91) obj;
                q91Var.getClass();
                List list = (List) ((dq2) obj2).f6510c;
                list.getClass();
                q91Var.f28532b = list;
                return dc9Var;
            case 9:
                iq5 iq5Var = (iq5) obj2;
                o38 o38Var2 = (o38) obj;
                o38Var2.getClass();
                m38.m7098p(o38Var2, iq5Var.m5238b() != es6.f8336k);
                m38.m7100r(o38Var2, k15.m5953j(iq5Var.m5238b()));
                return dc9Var;
            case 10:
                ((gq7) obj2).close();
                return dc9Var;
            case 11:
                ArrayList arrayList = ((wu5) obj2).f39314c;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj3 = arrayList.get(i);
                    i++;
                    vu5 vu5Var = (vu5) obj3;
                    vu5Var.f37593a.m8344a(obj, vu5Var.f37594b);
                }
                return dc9Var;
            case 12:
                float fFloatValue = ((Float) obj).floatValue();
                l12 l12Var = ((hx5) obj2).f13437b;
                l12Var.f6853q.m4728i(l12Var.m2598j(l12Var.m2599k() + j15.m5435C(l12Var.m2604p() != 0 ? fFloatValue / l12Var.m2604p() : 0.0f)));
                return dc9Var;
            case 13:
                ((b44) ((y22) obj2)).mo895i(null);
                return dc9Var;
            case 14:
                cb6 cb6Var = (cb6) obj2;
                Map.Entry entry = (Map.Entry) obj;
                entry.getClass();
                return Boolean.valueOf(((ox5) entry.getKey()).f26457j != cb6Var && ((b44) ((y22) entry.getValue())).m887b0());
            case 15:
                ((f11) ((ep3) obj2).f8167k).m3254e(e72.m2807a("Playback storage closed", (Throwable) obj), true);
                return dc9Var;
            case 16:
                pa6 pa6Var = (pa6) obj2;
                ((sn4) obj).getClass();
                pa6Var.f27012d = null;
                e65.m2776G(r00.m9066R(pa6Var), null, null, new w05(pa6Var, null, (byte) 7), 3);
                return new ja0((byte) 5);
            case 17:
                ((sn4) obj).getClass();
                return new ja0((byte) 6);
            case 18:
                md2 md2Var = (md2) obj;
                md2Var.getClass();
                float fMo859r0 = md2Var.mo859r0(4.5f);
                char c = ' ';
                float f = 2.0f;
                float fIntBitsToFloat = Float.intBitsToFloat((int) (md2Var.mo7155h() >> 32)) - (fMo859r0 * 2.0f);
                ArrayList arrayList2 = ((s86) obj2).f31794a;
                ArrayList arrayList3 = new ArrayList(yb1.m12566V(arrayList2, 10));
                int size2 = arrayList2.size();
                int i2 = 0;
                int i3 = 0;
                while (i3 < size2) {
                    Object obj4 = arrayList2.get(i3);
                    i3++;
                    int i4 = i2 + 1;
                    if (i2 < 0) {
                        Throwable th2 = th;
                        zl5.m13018R();
                        throw th2;
                    }
                    arrayList3.add(new nq5((((long) Float.floatToRawIntBits(((i2 * fIntBitsToFloat) / 5.0f) + fMo859r0)) << 32) | (((long) Float.floatToRawIntBits(xd6.m12099d(((Number) obj4).floatValue(), Float.intBitsToFloat((int) (md2Var.mo7155h() & 4294967295L)), fMo859r0))) & 4294967295L)));
                    f = f;
                    i2 = i4;
                    dc9Var = dc9Var;
                    th = th;
                }
                float f2 = f;
                Throwable th3 = th;
                dc9 dc9Var2 = dc9Var;
                int size3 = arrayList3.size();
                int i5 = 0;
                while (i5 < size3) {
                    Object obj5 = arrayList3.get(i5);
                    i5++;
                    int i6 = (int) (((nq5) obj5).f24231a >> c);
                    char c2 = c;
                    md2.m7139F0(md2Var, jo7.m5801h(4280953386L), ((long) Float.floatToRawIntBits(Float.intBitsToFloat(i6))) << c, (((long) Float.floatToRawIntBits(Float.intBitsToFloat(i6))) << c2) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (md2Var.mo7155h() & 4294967295L)))) & 4294967295L), md2Var.mo859r0(1.0f), 0, 496);
                    arrayList3 = arrayList3;
                    c = c2;
                }
                char c3 = c;
                ArrayList arrayList4 = arrayList3;
                C0951zm c0951zmM1818a = AbstractC0100cn.m1818a();
                c0951zmM1818a.m13056h(Float.intBitsToFloat((int) (((nq5) xb1.m12058i0(arrayList4)).f24231a >> c3)), Float.intBitsToFloat((int) (((nq5) xb1.m12058i0(arrayList4)).f24231a & 4294967295L)));
                for (ox5 ox5Var : xb1.m12050a1(arrayList4)) {
                    long j = ((nq5) ox5Var.f26456i).f24231a;
                    long j2 = ((nq5) ox5Var.f26457j).f24231a;
                    int i7 = (int) (j2 >> c3);
                    float fIntBitsToFloat2 = (Float.intBitsToFloat(i7) + Float.intBitsToFloat((int) (j >> c3))) / f2;
                    int i8 = (int) (j2 & 4294967295L);
                    c0951zmM1818a.m13053e(fIntBitsToFloat2, Float.intBitsToFloat((int) (j & 4294967295L)), fIntBitsToFloat2, Float.intBitsToFloat(i8), Float.intBitsToFloat(i7), Float.intBitsToFloat(i8));
                }
                C0951zm c0951zmM1818a2 = AbstractC0100cn.m1818a();
                C0951zm.m13049a(c0951zmM1818a2, c0951zmM1818a);
                c0951zmM1818a2.m13055g(Float.intBitsToFloat((int) (((nq5) xb1.m12067r0(arrayList4)).f24231a >> c3)), Float.intBitsToFloat((int) (md2Var.mo7155h() & 4294967295L)));
                c0951zmM1818a2.m13055g(Float.intBitsToFloat((int) (((nq5) xb1.m12058i0(arrayList4)).f24231a >> c3)), Float.intBitsToFloat((int) (md2Var.mo7155h() & 4294967295L)));
                c0951zmM1818a2.m13052d();
                long j3 = bc1.f2451e;
                List listM13005E = zl5.m13005E(new bc1(bc1.m1005c(0.34f, j3)), new bc1(bc1.m1005c(0.0f, j3)));
                Iterator it = arrayList4.iterator();
                if (!it.hasNext()) {
                    bf2.m1136e();
                    return th3;
                }
                float fIntBitsToFloat3 = Float.intBitsToFloat((int) (((nq5) it.next()).f24231a & 4294967295L));
                while (it.hasNext()) {
                    fIntBitsToFloat3 = Math.min(fIntBitsToFloat3, Float.intBitsToFloat((int) (((nq5) it.next()).f24231a & 4294967295L)));
                }
                md2.m7153t(md2Var, c0951zmM1818a2, new oo4(listM13005E, null, ((long) Float.floatToRawIntBits(fIntBitsToFloat3)) & 4294967295L, ((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (md2Var.mo7155h() & 4294967295L)))) & 4294967295L, 0), 0.0f, null, null, 0, 60);
                md2.m7147Z0(md2Var, c0951zmM1818a, bc1.f2451e, 0.0f, new vl8(md2Var.mo859r0(3.0f), 0.0f, 0, 0, null, 30), 52);
                int size4 = arrayList4.size();
                int i9 = 0;
                while (i9 < size4) {
                    Object obj6 = arrayList4.get(i9);
                    i9++;
                    md2.m7150h0(md2Var, bc1.f2451e, fMo859r0, ((nq5) obj6).f24231a, 0.0f, null, 120);
                }
                return dc9Var2;
            case 19:
                md2 md2Var2 = (md2) obj;
                md2Var2.getClass();
                b04.m781s(md2Var2, (dd3) obj2);
                return dc9Var;
            case 20:
                w73 w73Var = (w73) obj;
                w73Var.getClass();
                ((ai6) obj2).f861c.m12401c();
                w73Var.mo240b();
                return dc9Var;
            case 21:
                ((x92) obj).getClass();
                return new C0198f9((al6) obj2, (byte) 21);
            case 22:
                hm6 hm6Var = (hm6) obj;
                hm6Var.getClass();
                return Boolean.valueOf(((vm6) obj2).m11079b(hm6Var.f13012a.f15651a));
            case 23:
                es6 es6Var = (es6) obj2;
                o38 o38Var3 = (o38) obj;
                o38Var3.getClass();
                m38.m7098p(o38Var3, es6Var != es6.f8336k);
                m38.m7100r(o38Var3, k15.m5953j(es6Var));
                return dc9Var;
            case 24:
                g48 g48Var = (g48) obj2;
                int iIntValue = ((Integer) obj).intValue();
                return g48Var.mo3928g(iIntValue) + ": " + g48Var.mo537j(iIntValue).mo3220a();
            case 25:
                ((C0955zq) ((tt6) obj2).m10401a()).mo37c((MotionEvent) obj);
                return dc9Var;
            case 26:
                q91 q91Var2 = (q91) obj;
                q91Var2.getClass();
                q91Var2.m8686a("type", hl8.f12991b);
                q91Var2.m8686a("value", sd5.m9750w("kotlinx.serialization.Polymorphic<" + ((yt6) obj2).f42335a.m8338d() + '>', j48.f15700d, new g48[0]));
                q91Var2.f28532b = wn2.f38991i;
                return dc9Var;
            case 27:
                C0250go c0250go = (C0250go) obj;
                c0250go.getClass();
                ((C0400kr) obj2).f18502a = null;
                c0250go.m4213b();
                return dc9Var;
            case 28:
                vx6 vx6Var = (vx6) obj2;
                ((x92) obj).getClass();
                t07 t07Var = (t07) vx6Var.f37783b.f32186i.getValue();
                if (t07Var != null) {
                    sx6 sx6Var = vx6Var.f37793l;
                    if (!z14.m12812k(sx6Var != null ? sx6Var.f33064a : null, t07Var)) {
                        vx6Var.m11154v();
                        sx6 sx6Var2 = new sx6(vx6Var.f37794m, t07Var);
                        vx6Var.f37793l = sx6Var2;
                        vx6Var.m11155w();
                        vx6Var.f37796o = e65.m2776G(r00.m9066R(vx6Var), null, null, new ux6(vx6Var, sx6Var2, null, (byte) 1), 3);
                        vx6Var.f37795n = e65.m2776G(r00.m9066R(vx6Var), null, null, new ux6(vx6Var, sx6Var2, null, (byte) 0), 3);
                    }
                }
                return new C0198f9(vx6Var, (byte) 23);
            default:
                rz6 rz6Var = (rz6) obj2;
                ar7 ar7Var2 = (ar7) obj;
                ar7Var2.getClass();
                ar7Var2.m562c(rz6Var == null ? 0.45f : 1.0f);
                return dc9Var;
        }
    }

    public /* synthetic */ oy4(Object obj, Object obj2, byte b) {
        this.f26486i = b;
        this.f26487j = obj;
    }
}
