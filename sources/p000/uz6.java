package p000;

import android.graphics.DashPathEffect;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class uz6 implements y73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f36325i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ boolean f36326j;

    public /* synthetic */ uz6(byte b, boolean z) {
        this.f36325i = b;
        this.f36326j = z;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        long j;
        float f;
        byte b = this.f36325i;
        float f2 = 1.0f;
        dc9 dc9Var = dc9.f5870a;
        boolean z = this.f36326j;
        switch (b) {
            case 0:
                o38 o38Var = (o38) obj;
                o38Var.getClass();
                m38.m7098p(o38Var, z);
                return dc9Var;
            case 1:
                ar7 ar7Var = (ar7) obj;
                ar7Var.getClass();
                ar7Var.m562c(z ? 1.0f : 0.45f);
                return dc9Var;
            case 2:
                u41 u41Var = (u41) obj;
                u41Var.getClass();
                return u41Var.m10604c(new zh0(z, new vl8(u41Var.mo184b() * 1.0f, 0.0f, 0, 0, new C0024an(new DashPathEffect(new float[]{u41Var.mo184b() * 12.0f, u41Var.mo184b() * 8.0f}, 0.0f)), 14), (byte) 8));
            case 3:
                return w67.m11397a((w67) obj, z, false, null, 111);
            case 4:
                ci7 ci7Var = (ci7) obj;
                ci7Var.getClass();
                return ci7.m1746b(ci7Var, this.f36326j, null, null, null, null, 30);
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                md2 md2Var = (md2) obj;
                md2Var.getClass();
                if (z) {
                    j = bc1.f2451e;
                    f = 0.72f;
                } else {
                    j = um7.f35892b;
                    f = 0.4f;
                }
                long jM1005c = bc1.m1005c(f, j);
                Iterator it = zl5.m13005E(Float.valueOf(0.34f), Float.valueOf(0.66f)).iterator();
                while (it.hasNext()) {
                    float fFloatValue = ((Number) it.next()).floatValue();
                    md2.m7139F0(md2Var, jM1005c, (((long) Float.floatToRawIntBits(md2Var.mo859r0(f2))) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (md2Var.mo7155h() & 4294967295L)) * fFloatValue)) & 4294967295L), (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (md2Var.mo7155h() >> 32)) - md2Var.mo859r0(f2))) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (md2Var.mo7155h() & 4294967295L)) * fFloatValue)) & 4294967295L), md2Var.mo859r0(1.5f), 1, 480);
                    f2 = f2;
                }
                return dc9Var;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                o38 o38Var2 = (o38) obj;
                o38Var2.getClass();
                m38.m7098p(o38Var2, z);
                return dc9Var;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                o38 o38Var3 = (o38) obj;
                o38Var3.getClass();
                m38.m7100r(o38Var3, z ? jd4.m5641b(mc4.f21512U8, new Object[0]) : jd4.m5641b(mc4.f21273E9, new Object[0]));
                return dc9Var;
            default:
                o38 o38Var4 = (o38) obj;
                o38Var4.getClass();
                m38.m7098p(o38Var4, z);
                return dc9Var;
        }
    }
}
