package p000;

import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ec6 implements y73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f7509i;

    public /* synthetic */ ec6(byte b) {
        this.f7509i = b;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        byte b = this.f7509i;
        char c = ' ';
        dc9 dc9Var = dc9.f5870a;
        switch (b) {
            case 0:
                o38 o38Var = (o38) obj;
                o38Var.getClass();
                m38.m7093k(o38Var, 0);
                return dc9Var;
            case 1:
                InterfaceC0180es interfaceC0180es = (InterfaceC0180es) obj;
                interfaceC0180es.getClass();
                return interfaceC0180es.mo3159a(iz1.m5348R(op2.m8103h(x11.m11775L(1.0f, 400.0f, null, 4), new ec6((byte) 3)).m10355a(op2.m8099d(x11.m11780Q(200, 0, null, 6), 2)), op2.m8105j(x11.m11780Q(200, 0, null, 6), new ec6((byte) 4)).m6384a(op2.m8100e(x11.m11780Q(150, 0, null, 6), 2))), new rb8(false, new yi5((byte) 27)));
            case 2:
                zc6 zc6Var = (zc6) obj;
                if (zc6Var != null) {
                    return zc6Var.f43151a;
                }
                return null;
            case 3:
            case 4:
                return Integer.valueOf(-((Integer) obj).intValue());
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                ((o38) obj).getClass();
                return dc9Var;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                o38 o38Var2 = (o38) obj;
                o38Var2.getClass();
                m38.m7089g(o38Var2, "LANE");
                return dc9Var;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                md2 md2Var = (md2) obj;
                md2Var.getClass();
                float fIntBitsToFloat = Float.intBitsToFloat((int) (md2Var.mo7155h() >> 32)) / 23.0f;
                oa1 oa1VarMo194y0 = md2Var.mo194y0();
                long jM7889E = oa1VarMo194y0.m7889E();
                oa1VarMo194y0.m7923v().mo9341i();
                try {
                    ((ct7) oa1VarMo194y0.f25076j).m2128u(0L, fIntBitsToFloat, fIntBitsToFloat);
                    md2.m7147Z0(md2Var, (C0951zm) gd6.f10941f.getValue(), bc1.f2451e, 0.0f, new vl8(1.0f, 0.0f, 0, 0, null, 30), 52);
                    return dc9Var;
                } finally {
                    ov6.m8194v(oa1VarMo194y0, jM7889E);
                }
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                o38 o38Var3 = (o38) obj;
                o38Var3.getClass();
                m38.m7093k(o38Var3, 0);
                return dc9Var;
            case 9:
                o38 o38Var4 = (o38) obj;
                o38Var4.getClass();
                m38.m7093k(o38Var4, 0);
                return dc9Var;
            case 10:
                return Integer.valueOf((-((Integer) obj).intValue()) / 8);
            case 11:
                return Integer.valueOf((-((Integer) obj).intValue()) / 8);
            case 12:
                o49 o49Var = (o49) obj;
                o49Var.getClass();
                return o49Var.f24833b;
            case 13:
                ue6 ue6Var = (ue6) obj;
                ue6Var.getClass();
                return ue6Var.f35562a;
            case 14:
                ve4 ve4Var = (ve4) obj;
                ve4Var.getClass();
                ve4Var.m11009a();
                return dc9Var;
            case 15:
                o38 o38Var5 = (o38) obj;
                o38Var5.getClass();
                m38.m7089g(o38Var5, jd4.m5641b(mc4.f21376L7, new Object[0]));
                return dc9Var;
            case 16:
                ar7 ar7Var = (ar7) obj;
                ar7Var.getClass();
                ar7Var.m567i(1);
                return dc9Var;
            case 17:
                u41 u41Var = (u41) obj;
                u41Var.getClass();
                Float fValueOf = Float.valueOf(0.0f);
                long j = bc1.f2454h;
                ox5 ox5Var = new ox5(fValueOf, new bc1(j));
                Float fValueOf2 = Float.valueOf(0.06f);
                long j2 = bc1.f2448b;
                return u41Var.m10605d(new i30(C0958zt.m13108E(new ox5[]{ox5Var, new ox5(fValueOf2, new bc1(j2)), new ox5(Float.valueOf(0.77f), new bc1(j2)), new ox5(Float.valueOf(1.0f), new bc1(j))}, 0.0f, 14), (byte) 5));
            case 18:
                yf6 yf6Var = (yf6) obj;
                yf6Var.getClass();
                return Boolean.valueOf((yf6Var.f41818d || nl8.m7654p0(yf6Var.f41815a)) ? false : true);
            case 19:
                yf6 yf6Var2 = (yf6) obj;
                yf6Var2.getClass();
                return Long.valueOf(yf6Var2.f41816b);
            case 20:
                o38 o38Var6 = (o38) obj;
                o38Var6.getClass();
                m38.m7084b(o38Var6);
                return dc9Var;
            case 21:
                u41 u41Var2 = (u41) obj;
                u41Var2.getClass();
                Float fValueOf3 = Float.valueOf(0.0f);
                long j3 = zg6.f43365a;
                return u41Var2.m10604c(new i30(C0958zt.m13108E(new ox5[]{new ox5(fValueOf3, new bc1(bc1.m1005c(0.0f, j3))), new ox5(Float.valueOf(0.25f), new bc1(bc1.m1005c(0.15f, j3))), new ox5(Float.valueOf(0.6f), new bc1(bc1.m1005c(0.75f, j3))), new ox5(Float.valueOf(0.9f), new bc1(bc1.m1005c(0.98f, j3))), new ox5(Float.valueOf(1.0f), new bc1(j3))}, 0.0f, 14), (byte) 6));
            case 22:
                md2 md2Var2 = (md2) obj;
                md2Var2.getClass();
                long jM1005c = bc1.m1005c(0.56f, bc1.f2451e);
                Iterator it = zl5.m13005E(Float.valueOf(0.36f), Float.valueOf(0.64f)).iterator();
                while (it.hasNext()) {
                    float fFloatValue = ((Number) it.next()).floatValue();
                    char c2 = c;
                    md2.m7139F0(md2Var2, jM1005c, (((long) Float.floatToRawIntBits(md2Var2.mo859r0(2.0f))) << c) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (md2Var2.mo7155h() & 4294967295L)) * fFloatValue)) & 4294967295L), (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (md2Var2.mo7155h() >> c)) - md2Var2.mo859r0(2.0f))) << c2) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (md2Var2.mo7155h() & 4294967295L)) * fFloatValue)) & 4294967295L), md2Var2.mo859r0(2.0f), 1, 480);
                    c = c2;
                }
                return dc9Var;
            case 23:
                k44 k44Var = (k44) obj;
                k44Var.getClass();
                k44Var.f17273c = true;
                return dc9Var;
            case 24:
                o38 o38Var7 = (o38) obj;
                o38Var7.getClass();
                m38.m7093k(o38Var7, 0);
                return dc9Var;
            case 25:
                o38 o38Var8 = (o38) obj;
                o38Var8.getClass();
                m38.m7084b(o38Var8);
                return dc9Var;
            case 26:
                o38 o38Var9 = (o38) obj;
                o38Var9.getClass();
                m38.m7093k(o38Var9, 0);
                return dc9Var;
            case 27:
                o38 o38Var10 = (o38) obj;
                o38Var10.getClass();
                m38.m7093k(o38Var10, 0);
                return dc9Var;
            case 28:
                o38 o38Var11 = (o38) obj;
                o38Var11.getClass();
                m38.m7093k(o38Var11, 0);
                return dc9Var;
            default:
                j39 j39Var = (j39) obj;
                j39Var.getClass();
                s39 s39VarM6950j = lq4.m6950j(j39Var);
                String str = s39VarM6950j.f31526a;
                return str.length() + ":" + str + s39VarM6950j.f31527b;
        }
    }
}
