package p000;

import java.util.Map;

/* JADX INFO: renamed from: ok */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0541ok implements y73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f25693i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ long f25694j;

    public /* synthetic */ C0541ok(byte b, long j) {
        this.f25693i = b;
        this.f25694j = j;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        t61 t61Var;
        Object oq7Var;
        byte b = this.f25693i;
        dc9 dc9Var = dc9.f5870a;
        long j = this.f25694j;
        switch (b) {
            case 0:
                u41 u41Var = (u41) obj;
                float fIntBitsToFloat = Float.intBitsToFloat((int) (u41Var.f35073i.mo4499h() >> 32)) / 2.0f;
                return u41Var.m10605d(new C0578pk(fIntBitsToFloat, ds7.m2502u(u41Var, fIntBitsToFloat), new yx0(j, 5), (byte) 0));
            case 1:
                n01 n01Var = (n01) obj;
                y73 y73Var = n01Var.f23072b;
                if (y73Var != null && (t61Var = n01Var.f23071a) != null) {
                    try {
                        oq7Var = y73Var.mo37c(Long.valueOf(j));
                    } catch (Throwable th) {
                        oq7Var = new oq7(th);
                    }
                    t61Var.mo913k(oq7Var);
                    break;
                }
                return dc9Var;
            case 2:
                ((o38) obj).mo1515a(w28.f38054a, new v28(ce3.f4126i, this.f25694j, u28.f35025j, true));
                return dc9Var;
            case 3:
                u41 u41Var2 = (u41) obj;
                u41Var2.getClass();
                Float fValueOf = Float.valueOf(0.0f);
                long j2 = bc1.f2451e;
                return u41Var2.m10604c(new fk0(j, C0958zt.m13104A(new ox5[]{new ox5(fValueOf, new bc1(bc1.m1005c(0.065f, j2))), new ox5(Float.valueOf(0.55f), new bc1(bc1.m1005c(0.022f, j2))), new ox5(Float.valueOf(1.0f), new bc1(bc1.m1005c(0.01f, j2)))}, 0L, (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (u41Var2.f35073i.mo4499h() >> 32)))) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (u41Var2.f35073i.mo4499h() & 4294967295L)))) & 4294967295L)), (byte) 2));
            case 4:
                ((te5) obj).m10261e(lf3.f19675b, Long.valueOf(j));
                return null;
            default:
                Map.Entry entry = (Map.Entry) obj;
                entry.getClass();
                return Boolean.valueOf(!((za6) entry.getValue()).m12908a(j));
        }
    }
}
