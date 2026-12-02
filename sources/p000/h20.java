package p000;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class h20 implements y73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f12061i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ boolean f12062j;

    public /* synthetic */ h20(byte b, boolean z) {
        this.f12061i = b;
        this.f12062j = z;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        int iIntValue;
        byte b = this.f12061i;
        dc9 dc9Var = dc9.f5870a;
        boolean z = this.f12062j;
        switch (b) {
            case 0:
                ((InterfaceC0180es) obj).getClass();
                return iz1.m5348R(op2.m8099d(x11.m11780Q(z ? 0 : 280, 0, null, 6), 2), op2.m8100e(x11.m11780Q(z ? 0 : 160, 0, null, 6), 2));
            case 1:
                o38 o38Var = (o38) obj;
                o38Var.getClass();
                m38.m7098p(o38Var, z);
                return dc9Var;
            case 2:
                o38 o38Var2 = (o38) obj;
                o38Var2.getClass();
                m38.m7098p(o38Var2, z);
                return dc9Var;
            case 3:
                o38 o38Var3 = (o38) obj;
                o38Var3.getClass();
                m38.m7089g(o38Var3, z ? jd4.m5641b(mc4.f21733j5, new Object[0]) : jd4.m5641b(mc4.f21752k9, new Object[0]));
                m38.m7100r(o38Var3, z ? jd4.m5641b(mc4.f21659e6, new Object[0]) : jd4.m5641b(mc4.f21442Pd, new Object[0]));
                return dc9Var;
            case 4:
                md2 md2Var = (md2) obj;
                md2Var.getClass();
                float fIntBitsToFloat = Float.intBitsToFloat((int) (md2Var.mo7155h() >> 32)) * 0.23f;
                float fMo859r0 = md2Var.mo859r0(2.0f);
                float fMo859r1 = md2Var.mo859r0(1.0f);
                Iterator it = zl5.m13005E(new nq5((((long) Float.floatToRawIntBits(fMo859r1)) << 32) | (((long) Float.floatToRawIntBits(fMo859r1)) & 4294967295L)), new nq5((((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (md2Var.mo7155h() >> 32)) - fMo859r1)) << 32) | (((long) Float.floatToRawIntBits(fMo859r1)) & 4294967295L)), new nq5((((long) Float.floatToRawIntBits(fMo859r1)) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (md2Var.mo7155h() & 4294967295L)) - fMo859r1)) & 4294967295L)), new nq5((((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (md2Var.mo7155h() >> 32)) - fMo859r1)) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (md2Var.mo7155h() & 4294967295L)) - fMo859r1)) & 4294967295L))).iterator();
                while (it.hasNext()) {
                    long jM7695g = ((nq5) it.next()).f24231a;
                    float f = -1.0f;
                    float f2 = Float.intBitsToFloat((int) (jM7695g >> 32)) < Float.intBitsToFloat((int) (md2Var.mo7155h() >> 32)) / 2.0f ? 1.0f : -1.0f;
                    float f3 = Float.intBitsToFloat((int) (jM7695g & 4294967295L)) < Float.intBitsToFloat((int) (md2Var.mo7155h() & 4294967295L)) / 2.0f ? 1.0f : -1.0f;
                    if (z) {
                        jM7695g = nq5.m7695g(jM7695g, (((long) Float.floatToRawIntBits(f2 * fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(f3 * fIntBitsToFloat)) & 4294967295L));
                    } else {
                        f = 1.0f;
                    }
                    long j = jM7695g;
                    long j2 = zu0.f43937a;
                    md2.m7139F0(md2Var, j2, j, nq5.m7695g(j, ((long) Float.floatToRawIntBits((f2 * fIntBitsToFloat) * f)) << 32), fMo859r0, 1, 480);
                    md2.m7139F0(md2Var, j2, j, nq5.m7695g(j, ((long) Float.floatToRawIntBits(f3 * fIntBitsToFloat * f)) & 4294967295L), fMo859r0, 1, 480);
                }
                return dc9Var;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                o38 o38Var4 = (o38) obj;
                o38Var4.getClass();
                m38.m7098p(o38Var4, z);
                return dc9Var;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                o38 o38Var5 = (o38) obj;
                o38Var5.getClass();
                m38.m7098p(o38Var5, z);
                return dc9Var;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                o38 o38Var6 = (o38) obj;
                o38Var6.getClass();
                m38.m7098p(o38Var6, z);
                return dc9Var;
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                o38 o38Var7 = (o38) obj;
                o38Var7.getClass();
                m38.m7098p(o38Var7, z);
                return dc9Var;
            case 9:
                o38 o38Var8 = (o38) obj;
                o38Var8.getClass();
                m38.m7098p(o38Var8, z);
                return dc9Var;
            case 10:
                o38 o38Var9 = (o38) obj;
                o38Var9.getClass();
                m38.m7098p(o38Var9, z);
                return dc9Var;
            case 11:
                o38 o38Var10 = (o38) obj;
                o38Var10.getClass();
                m38.m7100r(o38Var10, z ? jd4.m5641b(mc4.f21405N6, new Object[0]) : jd4.m5641b(mc4.f21589Za, new Object[0]));
                return dc9Var;
            case 12:
                o38 o38Var11 = (o38) obj;
                o38Var11.getClass();
                m38.m7100r(o38Var11, z ? jd4.m5641b(mc4.f21748k5, new Object[0]) : jd4.m5641b(mc4.f21549X0, new Object[0]));
                return dc9Var;
            case 13:
                iIntValue = ((Integer) obj).intValue();
                if (z) {
                    iIntValue = (-iIntValue) / 3;
                }
                break;
            case 14:
                iIntValue = ((Integer) obj).intValue();
                if (!z) {
                    iIntValue = (-iIntValue) / 3;
                }
                break;
            case 15:
                o38 o38Var12 = (o38) obj;
                o38Var12.getClass();
                m38.m7098p(o38Var12, z);
                return dc9Var;
            case 16:
                o38 o38Var13 = (o38) obj;
                o38Var13.getClass();
                m38.m7100r(o38Var13, z ? jd4.m5641b(mc4.f21617b9, new Object[0]) : jd4.m5641b(mc4.f21572Y8, new Object[0]));
                return dc9Var;
            case 17:
                md2 md2Var2 = (md2) obj;
                md2Var2.getClass();
                md2.m7150h0(md2Var2, z ? bc1.f2451e : na6.f23484b, 0.0f, 0L, 0.0f, null, 126);
                return dc9Var;
            case 18:
                md2 md2Var3 = (md2) obj;
                md2Var3.getClass();
                md2.m7139F0(md2Var3, na6.f23484b, ((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (md2Var3.mo7155h() & 4294967295L)) / 2.0f)) & 4294967295L, (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (md2Var3.mo7155h() >> 32)))) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (md2Var3.mo7155h() & 4294967295L)) / 2.0f)) & 4294967295L), Float.intBitsToFloat((int) (md2Var3.mo7155h() & 4294967295L)), 1, 480);
                q04 q04VarM7739C = nv4.m7739C(2, nv4.m7740D(2, 12));
                int i = q04VarM7739C.f28185i;
                int i2 = q04VarM7739C.f28186j;
                int i3 = q04VarM7739C.f28187k;
                if ((i3 > 0 && i <= i2) || (i3 < 0 && i2 <= i)) {
                    while (true) {
                        float fIntBitsToFloat2 = (Float.intBitsToFloat((int) (md2Var3.mo7155h() >> 32)) * i) / 12.0f;
                        md2.m7139F0(md2Var3, bc1.m1005c(z ? 0.7f : 0.25f, bc1.f2451e), ((long) Float.floatToRawIntBits(fIntBitsToFloat2)) << 32, (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (md2Var3.mo7155h() & 4294967295L)))) & 4294967295L), md2Var3.mo859r0(0.5f), 0, 496);
                        if (i != i2) {
                            i += i3;
                        }
                    }
                }
                return dc9Var;
            case 19:
                v56 v56Var = (v56) obj;
                v56Var.getClass();
                return v56.m10956a(v56Var, false, 0L, this.f12062j, false, null, 27);
            case 20:
                v56 v56Var2 = (v56) obj;
                v56Var2.getClass();
                return v56.m10956a(v56Var2, this.f12062j, 0L, false, false, null, 30);
            case 21:
                v56 v56Var3 = (v56) obj;
                v56Var3.getClass();
                return v56.m10956a(v56Var3, false, 0L, false, this.f12062j, null, 23);
            case 22:
                o38 o38Var14 = (o38) obj;
                o38Var14.getClass();
                m38.m7100r(o38Var14, z ? jd4.m5641b(mc4.f21512U8, new Object[0]) : jd4.m5641b(mc4.f21273E9, new Object[0]));
                return dc9Var;
            case 23:
                o38 o38Var15 = (o38) obj;
                o38Var15.getClass();
                m38.m7100r(o38Var15, z ? jd4.m5641b(mc4.f21617b9, new Object[0]) : jd4.m5641b(mc4.f21572Y8, new Object[0]));
                return dc9Var;
            case 24:
                o38 o38Var16 = (o38) obj;
                o38Var16.getClass();
                if (z) {
                    m38.m7093k(o38Var16, 0);
                }
                return dc9Var;
            case 25:
                o38 o38Var17 = (o38) obj;
                o38Var17.getClass();
                m38.m7089g(o38Var17, z ? jd4.m5641b(mc4.f21373L4, new Object[0]) : jd4.m5641b(mc4.f21529Va, new Object[0]));
                return dc9Var;
            case 26:
                o38 o38Var18 = (o38) obj;
                o38Var18.getClass();
                if (z) {
                    m38.m7100r(o38Var18, jd4.m5641b(mc4.f21604ab, new Object[0]));
                }
                return dc9Var;
            case 27:
                o38 o38Var19 = (o38) obj;
                o38Var19.getClass();
                m38.m7100r(o38Var19, z ? jd4.m5641b(mc4.f21353K, new Object[0]) : jd4.m5641b(mc4.f21418O4, new Object[0]));
                return dc9Var;
            case 28:
                o38 o38Var20 = (o38) obj;
                o38Var20.getClass();
                m38.m7098p(o38Var20, z);
                return dc9Var;
            default:
                o38 o38Var21 = (o38) obj;
                o38Var21.getClass();
                m38.m7098p(o38Var21, z);
                return dc9Var;
        }
        return Integer.valueOf(iIntValue);
    }
}
