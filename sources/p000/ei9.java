package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ei9 implements y73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f7789i;

    public /* synthetic */ ei9(byte b) {
        this.f7789i = b;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        byte b = this.f7789i;
        dc9 dc9Var = dc9.f5870a;
        switch (b) {
            case 0:
                return new gb2(((C0292ht) obj).f13289a);
            case 1:
                ib2 ib2Var = (ib2) obj;
                return new C0365jt(ib2.m4924a(ib2Var.f14183a), ib2.m4925b(ib2Var.f14183a));
            case 2:
                C0365jt c0365jt = (C0365jt) obj;
                return new ib2((((long) Float.floatToRawIntBits(c0365jt.f16753a)) << 32) | (((long) Float.floatToRawIntBits(c0365jt.f16754b)) & 4294967295L));
            case 3:
                ib8 ib8Var = (ib8) obj;
                return new C0365jt(Float.intBitsToFloat((int) (ib8Var.f14199a >> 32)), Float.intBitsToFloat((int) (ib8Var.f14199a & 4294967295L)));
            case 4:
                C0365jt c0365jt2 = (C0365jt) obj;
                return new ib8((((long) Float.floatToRawIntBits(c0365jt2.f16753a)) << 32) | (((long) Float.floatToRawIntBits(c0365jt2.f16754b)) & 4294967295L));
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                nq5 nq5Var = (nq5) obj;
                return new C0365jt(Float.intBitsToFloat((int) (nq5Var.f24231a >> 32)), Float.intBitsToFloat((int) (nq5Var.f24231a & 4294967295L)));
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                C0365jt c0365jt3 = (C0365jt) obj;
                return new nq5((((long) Float.floatToRawIntBits(c0365jt3.f16753a)) << 32) | (((long) Float.floatToRawIntBits(c0365jt3.f16754b)) & 4294967295L));
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                long j = ((p04) obj).f26552a;
                return new C0365jt((int) (j >> 32), (int) (j & 4294967295L));
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                C0365jt c0365jt4 = (C0365jt) obj;
                return new p04((((long) Math.round(c0365jt4.f16753a)) << 32) | (((long) Math.round(c0365jt4.f16754b)) & 4294967295L));
            case 9:
                long j2 = ((x04) obj).f39501a;
                return new C0365jt((int) (j2 >> 32), (int) (j2 & 4294967295L));
            case 10:
                C0365jt c0365jt5 = (C0365jt) obj;
                int iRound = Math.round(c0365jt5.f16753a);
                if (iRound < 0) {
                    iRound = 0;
                }
                int iRound2 = Math.round(c0365jt5.f16754b);
                return new x04((((long) iRound) << 32) | (((long) (iRound2 >= 0 ? iRound2 : 0)) & 4294967295L));
            case 11:
                uj7 uj7Var = (uj7) obj;
                return new C0439lt(uj7Var.f35799a, uj7Var.f35800b, uj7Var.f35801c, uj7Var.f35802d);
            case 12:
                C0439lt c0439lt = (C0439lt) obj;
                return new uj7(c0439lt.f20349a, c0439lt.f20350b, c0439lt.f20351c, c0439lt.f20352d);
            case 13:
                return Float.valueOf(((C0292ht) obj).f13289a);
            case 14:
                return ((nn9) obj).f24129l;
            case 15:
                return ((nn9) obj).f24123f;
            case 16:
                return ((nn9) obj).f24120c;
            case 17:
                return ((nn9) obj).f24122e;
            case 18:
                un9 un9Var = (un9) obj;
                un9Var.getClass();
                return un9Var;
            case 19:
                o38 o38Var = (o38) obj;
                o38Var.getClass();
                m38.m7084b(o38Var);
                return dc9Var;
            case 20:
                o38 o38Var2 = (o38) obj;
                o38Var2.getClass();
                m38.m7084b(o38Var2);
                return dc9Var;
            case 21:
                ((o38) obj).getClass();
                return dc9Var;
            case 22:
                u41 u41Var = (u41) obj;
                u41Var.getClass();
                C0951zm c0951zmM1818a = AbstractC0100cn.m1818a();
                ko9.m6370f(u41Var, c0951zmM1818a, 0.19f, 0.23f, 0.23f);
                ko9.m6370f(u41Var, c0951zmM1818a, 0.57f, 0.14f, 0.11f);
                ko9.m6370f(u41Var, c0951zmM1818a, 0.08f, 0.77f, 0.11f);
                ko9.m6370f(u41Var, c0951zmM1818a, 0.5f, 0.89f, 0.25f);
                ko9.m6370f(u41Var, c0951zmM1818a, 0.91f, 0.77f, 0.12f);
                return u41Var.m10604c(new es8(c0951zmM1818a, (byte) 11));
            case 23:
                wo9 wo9Var = (wo9) obj;
                wo9Var.getClass();
                return wo9Var.f39088e;
            case 24:
                zo9 zo9Var = (zo9) obj;
                zo9Var.getClass();
                return zo9Var.f43694a;
            case 25:
                zo9 zo9Var2 = (zo9) obj;
                zo9Var2.getClass();
                return zo9Var2.f43697d;
            case 26:
                fj5 fj5Var = (fj5) obj;
                fj5Var.getClass();
                fj5Var.f9509b = true;
                return dc9Var;
            case 27:
                fj5 fj5Var2 = (fj5) obj;
                fj5Var2.getClass();
                fj5Var2.f9509b = true;
                return dc9Var;
            case 28:
                o38 o38Var3 = (o38) obj;
                o38Var3.getClass();
                m38.m7084b(o38Var3);
                return dc9Var;
            default:
                o38 o38Var4 = (o38) obj;
                o38Var4.getClass();
                m38.m7093k(o38Var4, 0);
                return dc9Var;
        }
    }
}
