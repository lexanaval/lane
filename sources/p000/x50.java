package p000;

import android.graphics.DashPathEffect;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class x50 implements y73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f39748i;

    public /* synthetic */ x50(byte b) {
        this.f39748i = b;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        byte b = this.f39748i;
        dc9 dc9Var = dc9.f5870a;
        switch (b) {
            case 0:
                ((Integer) obj).getClass();
                return "track";
            case 1:
                CharSequence charSequence = (CharSequence) obj;
                charSequence.getClass();
                return Integer.valueOf(charSequence.length());
            case 2:
                return (h80) obj;
            case 3:
                o38 o38Var = (o38) obj;
                o38Var.getClass();
                m38.m7093k(o38Var, 0);
                return dc9Var;
            case 4:
                o38 o38Var2 = (o38) obj;
                o38Var2.getClass();
                m38.m7084b(o38Var2);
                return dc9Var;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                o38 o38Var3 = (o38) obj;
                o38Var3.getClass();
                m38.m7084b(o38Var3);
                return dc9Var;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                md2 md2Var = (md2) obj;
                md2Var.getClass();
                for (int i = 0; i < 4; i++) {
                    float f = i;
                    float fMo859r0 = md2Var.mo859r0((f * 4.0f) + 1.5f);
                    float fIntBitsToFloat = Float.intBitsToFloat((int) (md2Var.mo7155h() & 4294967295L)) - md2Var.mo859r0(2.0f);
                    md2.m7139F0(md2Var, bc1.f2451e, (((long) Float.floatToRawIntBits(fMo859r0)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat)) & 4294967295L), (((long) Float.floatToRawIntBits(fMo859r0)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat - md2Var.mo859r0((f * 2.1f) + 4.0f))) & 4294967295L), md2Var.mo859r0(1.8f), 1, 480);
                }
                return dc9Var;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                k44 k44Var = (k44) obj;
                k44Var.getClass();
                k44Var.f17273c = true;
                return dc9Var;
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                k44 k44Var2 = (k44) obj;
                k44Var2.getClass();
                k44Var2.f17273c = true;
                return dc9Var;
            case 9:
                Map.Entry entry = (Map.Entry) obj;
                return entry.getKey() + "=" + xb1.m12058i0((List) entry.getValue());
            case 10:
                qi0 qi0Var = (qi0) obj;
                qi0Var.getClass();
                x11.m11768C(qi0Var);
                return dc9Var;
            case 11:
                ((qi0) obj).m8722p1();
                return dc9Var;
            case 12:
                md2 md2Var2 = (md2) obj;
                md2Var2.getClass();
                long jM1005c = bc1.m1005c(0.18f, bc1.f2451e);
                float fMo859r1 = md2Var2.mo859r0(22.0f);
                md2.m7142N0(md2Var2, jM1005c, 0L, 0L, (((long) Float.floatToRawIntBits(fMo859r1)) << 32) | (((long) Float.floatToRawIntBits(fMo859r1)) & 4294967295L), new vl8(md2Var2.mo859r0(0.5f), 0.0f, 0, 0, new C0024an(new DashPathEffect(new float[]{md2Var2.mo859r0(7.0f), md2Var2.mo859r0(7.0f)}, 0.0f)), 14), 230);
                return dc9Var;
            case 13:
                o38 o38Var4 = (o38) obj;
                o38Var4.getClass();
                m38.m7084b(o38Var4);
                return dc9Var;
            case 14:
                u41 u41Var = (u41) obj;
                u41Var.getClass();
                C0951zm c0951zmM1818a = AbstractC0100cn.m1818a();
                gl0.m4140e(c0951zmM1818a, (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (u41Var.f35073i.mo4499h() >> 32)) * 0.07f)) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (u41Var.f35073i.mo4499h() & 4294967295L)) * 0.29f)) & 4294967295L), Float.intBitsToFloat((int) (u41Var.f35073i.mo4499h() >> 32)) * 0.33f, Float.intBitsToFloat((int) (u41Var.f35073i.mo4499h() & 4294967295L)) * 0.49f, 1.2d);
                gl0.m4140e(c0951zmM1818a, (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (u41Var.f35073i.mo4499h() >> 32)) * 0.51f)) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (u41Var.f35073i.mo4499h() & 4294967295L)) * 0.08f)) & 4294967295L), Float.intBitsToFloat((int) (u41Var.f35073i.mo4499h() >> 32)) * 0.24f, Float.intBitsToFloat((int) (u41Var.f35073i.mo4499h() & 4294967295L)) * 0.51f, 2.8d);
                gl0.m4140e(c0951zmM1818a, (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (u41Var.f35073i.mo4499h() >> 32)) * 0.91f)) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (u41Var.f35073i.mo4499h() & 4294967295L)) * 0.39f)) & 4294967295L), Float.intBitsToFloat((int) (u41Var.f35073i.mo4499h() >> 32)) * 0.29f, Float.intBitsToFloat((int) (u41Var.f35073i.mo4499h() & 4294967295L)) * 0.45f, 4.1d);
                return u41Var.m10604c(new C0437lr(c0951zmM1818a, new vl8(2.2f * u41Var.mo184b(), 0.0f, 0, 0, null, 30), C0958zt.m13104A(new ox5[]{new ox5(Float.valueOf(0.0f), new bc1(bc1.m1005c(0.1f, jo7.m5801h(4289569195L)))), new ox5(Float.valueOf(0.28f), new bc1(bc1.m1005c(0.15f, jo7.m5801h(4289503409L)))), new ox5(Float.valueOf(0.55f), new bc1(bc1.m1005c(0.075f, jo7.m5801h(4286805897L)))), new ox5(Float.valueOf(0.78f), new bc1(bc1.m1005c(0.12f, jo7.m5801h(4288774800L)))), new ox5(Float.valueOf(1.0f), new bc1(bc1.m1005c(0.03f, jo7.m5801h(4289897390L))))}, 0L, (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (u41Var.f35073i.mo4499h() >> 32)))) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (u41Var.f35073i.mo4499h() & 4294967295L)) * 0.82f)) & 4294967295L)), new vl8(0.65f * u41Var.mo184b(), 0.0f, 0, 0, null, 30), (byte) 2));
            case 15:
                o38 o38Var5 = (o38) obj;
                o38Var5.getClass();
                m38.m7084b(o38Var5);
                return dc9Var;
            case 16:
                ((o38) obj).getClass();
                return dc9Var;
            case 17:
                o38 o38Var6 = (o38) obj;
                o38Var6.getClass();
                m38.m7084b(o38Var6);
                return dc9Var;
            case 18:
                ((Long) obj).getClass();
                return dc9Var;
            case 19:
                o38 o38Var7 = (o38) obj;
                o38Var7.getClass();
                m38.m7084b(o38Var7);
                return dc9Var;
            case 20:
                kl0 kl0Var = (kl0) obj;
                kl0Var.getClass();
                return wv8.m11686e("collection:", kl0Var.f18227a);
            case 21:
                List list = (List) obj;
                list.getClass();
                return wv8.m11686e("drop:", ((lo0) xb1.m12058i0(list)).f20106a);
            case 22:
                o38 o38Var8 = (o38) obj;
                o38Var8.getClass();
                m38.m7089g(o38Var8, jd4.m5641b(mc4.f21494T5, new Object[0]));
                return dc9Var;
            case 23:
                o38 o38Var9 = (o38) obj;
                o38Var9.getClass();
                m38.m7084b(o38Var9);
                return dc9Var;
            case 24:
                lo0 lo0Var = (lo0) obj;
                lo0Var.getClass();
                return lo0Var.f20109d.f30860n;
            case 25:
                o38 o38Var10 = (o38) obj;
                o38Var10.getClass();
                m38.m7084b(o38Var10);
                return dc9Var;
            case 26:
                md2 md2Var3 = (md2) obj;
                md2Var3.getClass();
                long jM1005c2 = bc1.m1005c(0.18f, bc1.f2451e);
                float fMo859r2 = md2Var3.mo859r0(22.0f);
                md2.m7142N0(md2Var3, jM1005c2, 0L, 0L, (((long) Float.floatToRawIntBits(fMo859r2)) << 32) | (((long) Float.floatToRawIntBits(fMo859r2)) & 4294967295L), new vl8(md2Var3.mo859r0(0.5f), 0.0f, 0, 0, new C0024an(new DashPathEffect(new float[]{md2Var3.mo859r0(7.0f), md2Var3.mo859r0(7.0f)}, 0.0f)), 14), 230);
                return dc9Var;
            case 27:
                ((o38) obj).getClass();
                return dc9Var;
            case 28:
                o38 o38Var11 = (o38) obj;
                o38Var11.getClass();
                m38.m7084b(o38Var11);
                return dc9Var;
            default:
                ar7 ar7Var = (ar7) obj;
                ar7Var.getClass();
                ar7Var.m562c(0.2f);
                ar7Var.m567i(1);
                return dc9Var;
        }
    }
}
