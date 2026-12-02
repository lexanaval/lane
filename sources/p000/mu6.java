package p000;

import android.view.View;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class mu6 implements y73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f22794i;

    public /* synthetic */ mu6(byte b) {
        this.f22794i = b;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        byte b = this.f22794i;
        dc9 dc9Var = dc9.f5870a;
        switch (b) {
            case 0:
                nu6 nu6Var = (nu6) obj;
                if (nu6Var.isAttachedToWindow()) {
                    nu6Var.m7715r();
                }
                return dc9Var;
            case 1:
                md2 md2Var = (md2) obj;
                md2Var.getClass();
                float fMo859r0 = md2Var.mo859r0(16.0f);
                float f = fMo859r0 / 2.0f;
                for (float f2 = f; f2 < Float.intBitsToFloat((int) (md2Var.mo7155h() & 4294967295L)); f2 += fMo859r0) {
                    for (float f3 = f; f3 < Float.intBitsToFloat((int) (md2Var.mo7155h() >> 32)); f3 += fMo859r0) {
                        md2.m7150h0(md2Var, bc1.m1005c(0.045f, bc1.f2451e), md2Var.mo859r0(0.65f), (((long) Float.floatToRawIntBits(f3)) << 32) | (((long) Float.floatToRawIntBits(f2)) & 4294967295L), 0.0f, null, 120);
                    }
                }
                return dc9Var;
            case 2:
                o38 o38Var = (o38) obj;
                o38Var.getClass();
                m38.m7084b(o38Var);
                return dc9Var;
            case 3:
                o38 o38Var2 = (o38) obj;
                o38Var2.getClass();
                m38.m7089g(o38Var2, jd4.m5641b(mc4.f21688g5, new Object[0]));
                return dc9Var;
            case 4:
                o38 o38Var3 = (o38) obj;
                o38Var3.getClass();
                m38.m7089g(o38Var3, jd4.m5641b(mc4.f21821oe, new Object[0]));
                return dc9Var;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                View view = (View) obj;
                view.getClass();
                Object parent = view.getParent();
                if (parent instanceof View) {
                    return (View) parent;
                }
                return null;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                ((o38) obj).getClass();
                return dc9Var;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                o38 o38Var4 = (o38) obj;
                o38Var4.getClass();
                m38.m7089g(o38Var4, jd4.m5641b(mc4.f21241C7, new Object[0]));
                return dc9Var;
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                ((Long) obj).getClass();
                return dc9Var;
            case 9:
                o38 o38Var5 = (o38) obj;
                o38Var5.getClass();
                m38.m7094l(o38Var5, jd4.m5641b(mc4.f21399N0, new Object[0]));
                return dc9Var;
            case 10:
                return Integer.valueOf(((Integer) obj).intValue() / 24);
            case 11:
                return Integer.valueOf(((Integer) obj).intValue() / 24);
            case 12:
                o38 o38Var6 = (o38) obj;
                o38Var6.getClass();
                m38.m7084b(o38Var6);
                return dc9Var;
            case 13:
                o38 o38Var7 = (o38) obj;
                o38Var7.getClass();
                m38.m7084b(o38Var7);
                return dc9Var;
            case 14:
                Integer num = (Integer) obj;
                num.intValue();
                return num;
            case 15:
                return Integer.valueOf(ce7.f4136j.mo1129d(((Integer) obj).intValue()));
            case 16:
                o38 o38Var8 = (o38) obj;
                o38Var8.getClass();
                m38.m7089g(o38Var8, jd4.m5641b(mc4.f21704h6, new Object[0]));
                return dc9Var;
            case 17:
                ((o38) obj).getClass();
                return dc9Var;
            case 18:
                md2 md2Var2 = (md2) obj;
                md2Var2.getClass();
                C0951zm c0951zmM1818a = AbstractC0100cn.m1818a();
                c0951zmM1818a.m13056h(Float.intBitsToFloat((int) (md2Var2.mo7155h() >> 32)) * 0.5f, Float.intBitsToFloat((int) (md2Var2.mo7155h() & 4294967295L)) * 0.85f);
                c0951zmM1818a.m13053e(0.15f * (-Float.intBitsToFloat((int) (md2Var2.mo7155h() >> 32))), Float.intBitsToFloat((int) (md2Var2.mo7155h() & 4294967295L)) * 0.45f, Float.intBitsToFloat((int) (md2Var2.mo7155h() >> 32)) * 0.2f, (-Float.intBitsToFloat((int) (md2Var2.mo7155h() & 4294967295L))) * 0.05f, Float.intBitsToFloat((int) (md2Var2.mo7155h() >> 32)) * 0.5f, Float.intBitsToFloat((int) (md2Var2.mo7155h() & 4294967295L)) * 0.3f);
                c0951zmM1818a.m13053e(Float.intBitsToFloat((int) (md2Var2.mo7155h() >> 32)) * 0.8f, (-Float.intBitsToFloat((int) (md2Var2.mo7155h() & 4294967295L))) * 0.05f, Float.intBitsToFloat((int) (md2Var2.mo7155h() >> 32)) * 1.15f, Float.intBitsToFloat((int) (md2Var2.mo7155h() & 4294967295L)) * 0.45f, Float.intBitsToFloat((int) (md2Var2.mo7155h() >> 32)) * 0.5f, Float.intBitsToFloat((int) (md2Var2.mo7155h() & 4294967295L)) * 0.85f);
                c0951zmM1818a.m13052d();
                md2.m7147Z0(md2Var2, c0951zmM1818a, jo7.m5801h(4294038954L), 0.0f, null, 60);
                return dc9Var;
            case 19:
                md2 md2Var3 = (md2) obj;
                md2Var3.getClass();
                C0951zm c0951zmM1818a2 = AbstractC0100cn.m1818a();
                c0951zmM1818a2.m13056h(Float.intBitsToFloat((int) (md2Var3.mo7155h() >> 32)) * 0.12f, Float.intBitsToFloat((int) (md2Var3.mo7155h() & 4294967295L)) * 0.52f);
                c0951zmM1818a2.m13055g(Float.intBitsToFloat((int) (md2Var3.mo7155h() >> 32)) * 0.4f, Float.intBitsToFloat((int) (md2Var3.mo7155h() & 4294967295L)) * 0.8f);
                c0951zmM1818a2.m13055g(Float.intBitsToFloat((int) (md2Var3.mo7155h() >> 32)) * 0.9f, Float.intBitsToFloat((int) (md2Var3.mo7155h() & 4294967295L)) * 0.2f);
                md2.m7147Z0(md2Var3, c0951zmM1818a2, jo7.m5801h(4292471773L), 0.0f, new vl8(md2Var3.mo859r0(1.6f), 0.0f, 1, 1, null, 18), 52);
                return dc9Var;
            case 20:
                ((o38) obj).getClass();
                return dc9Var;
            case 21:
                return Integer.valueOf(((Integer) obj).intValue() / 24);
            case 22:
                return Integer.valueOf(((Integer) obj).intValue() / 24);
            case 23:
                return Integer.valueOf(((Integer) obj).intValue() / 20);
            case 24:
                return Integer.valueOf(((Integer) obj).intValue() / 20);
            case 25:
                o38 o38Var9 = (o38) obj;
                o38Var9.getClass();
                m38.m7084b(o38Var9);
                return dc9Var;
            case 26:
                o38 o38Var10 = (o38) obj;
                o38Var10.getClass();
                m38.m7093k(o38Var10, 0);
                return dc9Var;
            case 27:
                o38 o38Var11 = (o38) obj;
                o38Var11.getClass();
                m38.m7089g(o38Var11, jd4.m5641b(mc4.f21749k6, new Object[0]));
                return dc9Var;
            case 28:
                o38 o38Var12 = (o38) obj;
                o38Var12.getClass();
                m38.m7093k(o38Var12, 0);
                return dc9Var;
            default:
                o38 o38Var13 = (o38) obj;
                o38Var13.getClass();
                m38.m7089g(o38Var13, jd4.m5641b(mc4.f21864r9, new Object[0]));
                return dc9Var;
        }
    }
}
