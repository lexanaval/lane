package p000;

import java.io.File;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class iq2 implements y73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f15020i;

    public /* synthetic */ iq2(byte b) {
        this.f15020i = b;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        byte b = this.f15020i;
        dc9 dc9Var = dc9.f5870a;
        switch (b) {
            case 0:
                o38 o38Var = (o38) obj;
                o38Var.getClass();
                m38.m7084b(o38Var);
                return dc9Var;
            case 1:
                o38 o38Var2 = (o38) obj;
                o38Var2.getClass();
                m38.m7093k(o38Var2, 0);
                return dc9Var;
            case 2:
                o38 o38Var3 = (o38) obj;
                o38Var3.getClass();
                m38.m7084b(o38Var3);
                return dc9Var;
            case 3:
                return dc9Var;
            case 4:
                nt1 nt1Var = (nt1) obj;
                nt1Var.getClass();
                return "[" + nt1Var + ']';
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                k44 k44Var = (k44) obj;
                k44Var.getClass();
                k44Var.f17273c = true;
                return dc9Var;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                File file = (File) obj;
                file.getClass();
                String absolutePath = file.getCanonicalFile().getAbsolutePath();
                absolutePath.getClass();
                return new wa8(absolutePath);
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                k44 k44Var2 = (k44) obj;
                k44Var2.getClass();
                k44Var2.f17273c = true;
                k44Var2.f17271a = true;
                return dc9Var;
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                z3a z3aVar = (z3a) obj;
                z3aVar.getClass();
                return (String) z3aVar.m12879g();
            case 9:
                ((z3a) obj).getClass();
                return dc9Var;
            case 10:
            case 11:
                return dc9Var;
            case 12:
            case 13:
                return dc9Var;
            case 14:
                return dc9Var;
            case 15:
                return dc9Var;
            case 16:
                c43 c43Var = (c43) obj;
                c43Var.getClass();
                return wv8.m11686e("friend:", c43Var.f3686a);
            case 17:
                o38 o38Var4 = (o38) obj;
                o38Var4.getClass();
                m38.m7084b(o38Var4);
                return dc9Var;
            case 18:
                o38 o38Var5 = (o38) obj;
                o38Var5.getClass();
                m38.m7089g(o38Var5, jd4.m5641b(mc4.f21391M7, new Object[0]));
                return dc9Var;
            case 19:
                c43 c43Var2 = (c43) obj;
                c43Var2.getClass();
                return c43Var2.f3686a;
            case 20:
                o38 o38Var6 = (o38) obj;
                o38Var6.getClass();
                m38.m7089g(o38Var6, jd4.m5641b(mc4.f21301G7, new Object[0]));
                return dc9Var;
            case 21:
                o38 o38Var7 = (o38) obj;
                o38Var7.getClass();
                m38.m7084b(o38Var7);
                return dc9Var;
            case 22:
                ar7 ar7Var = (ar7) obj;
                ar7Var.getClass();
                float fMo184b = ar7Var.f1547B.mo184b() * 96.0f;
                ar7Var.m568j(new gy0(fMo184b, fMo184b, 0));
                ar7Var.m572q(1.12f);
                ar7Var.m573r(1.12f);
                return dc9Var;
            case 23:
                ar7 ar7Var2 = (ar7) obj;
                ar7Var2.getClass();
                ar7Var2.m567i(1);
                return dc9Var;
            case 24:
                u41 u41Var = (u41) obj;
                u41Var.getClass();
                float fIntBitsToFloat = 2.0f / Float.intBitsToFloat((int) (u41Var.f35073i.mo4499h() & 4294967295L));
                if (fIntBitsToFloat > 0.05f) {
                    fIntBitsToFloat = 0.05f;
                }
                Float fValueOf = Float.valueOf(0.0f);
                long j = bc1.f2454h;
                ox5 ox5Var = new ox5(fValueOf, new bc1(j));
                ox5 ox5Var2 = new ox5(Float.valueOf(fIntBitsToFloat), new bc1(j));
                Float fValueOf2 = Float.valueOf(0.1f);
                long j2 = bc1.f2448b;
                oo4 oo4VarM13108E = C0958zt.m13108E(new ox5[]{ox5Var, ox5Var2, new ox5(fValueOf2, new bc1(bc1.m1005c(0.22f, j2))), new ox5(Float.valueOf(0.3f), new bc1(j2)), new ox5(Float.valueOf(0.65f), new bc1(j2)), new ox5(Float.valueOf(0.9f), new bc1(bc1.m1005c(0.22f, j2))), new ox5(Float.valueOf(1.0f - fIntBitsToFloat), new bc1(j)), new ox5(Float.valueOf(1.0f), new bc1(j))}, Float.intBitsToFloat((int) (u41Var.f35073i.mo4499h() & 4294967295L)), 10);
                float fCeil = (float) Math.ceil(Float.intBitsToFloat((int) (u41Var.f35073i.mo4499h() & 4294967295L)) * 0.3f);
                float fFloor = (float) Math.floor(Float.intBitsToFloat((int) (u41Var.f35073i.mo4499h() & 4294967295L)) * 0.65f);
                if (fFloor < fCeil) {
                    fFloor = fCeil;
                }
                return u41Var.m10605d(new l53(oo4VarM13108E, Float.intBitsToFloat((int) (u41Var.f35073i.mo4499h() >> 32)) + 4.0f, fCeil, fFloor));
            case 25:
                ((o38) obj).getClass();
                return dc9Var;
            case 26:
                ar7 ar7Var3 = (ar7) obj;
                ar7Var3.getClass();
                ar7Var3.m575u(ot7.f26218a);
                ar7Var3.m565f(true);
                return dc9Var;
            case 27:
                ((o38) obj).getClass();
                return dc9Var;
            case 28:
                ((o38) obj).getClass();
                return dc9Var;
            default:
                ((InterfaceC0180es) obj).getClass();
                return iz1.m5348R(op2.m8099d(x11.m11780Q(300, 0, null, 6), 2), op2.m8100e(x11.m11780Q(200, 0, null, 6), 2));
        }
    }
}
