package p000;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class wl5 implements y73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f38935i;

    public /* synthetic */ wl5(byte b) {
        this.f38935i = b;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        String str;
        String str2;
        String str3;
        byte b = this.f38935i;
        dc9 dc9Var = dc9.f5870a;
        switch (b) {
            case 0:
                xh2 xh2Var = ((xl5) obj).f40555a;
                if (xh2Var != null) {
                    xh2Var.mo240b();
                }
                return dc9Var;
            case 1:
                im5 im5Var = (im5) obj;
                te4 te4Var = im5Var.f14787C;
                try {
                    if (im5Var.mo669z()) {
                        im5Var.m5161K1(true);
                        break;
                    }
                    return dc9Var;
                } catch (Throwable th) {
                    te4Var.m10228b0(th);
                    throw null;
                }
            case 2:
                zv5 zv5Var = ((im5) obj).f14812b0;
                if (zv5Var != null) {
                    ((gd3) zv5Var).m4032c();
                }
                return dc9Var;
            case 3:
                ((Long) obj).getClass();
                return dc9Var;
            case 4:
                k44 k44Var = (k44) obj;
                k44Var.getClass();
                k44Var.f17273c = true;
                return dc9Var;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                o38 o38Var = (o38) obj;
                o38Var.getClass();
                m38.m7084b(o38Var);
                return dc9Var;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                in5 in5Var = (in5) obj;
                in5Var.getClass();
                return wv8.m11686e("notification:", in5Var.f14903a);
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                in5 in5Var2 = (in5) obj;
                in5Var2.getClass();
                return in5Var2.f14904b;
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                o38 o38Var2 = (o38) obj;
                o38Var2.getClass();
                m38.m7093k(o38Var2, 0);
                return dc9Var;
            case 9:
                o38 o38Var3 = (o38) obj;
                o38Var3.getClass();
                m38.m7093k(o38Var3, 0);
                return dc9Var;
            case 10:
                o38 o38Var4 = (o38) obj;
                o38Var4.getClass();
                m38.m7089g(o38Var4, jd4.m5641b(mc4.f21406N7, new Object[0]));
                return dc9Var;
            case 11:
                o38 o38Var5 = (o38) obj;
                o38Var5.getClass();
                m38.m7100r(o38Var5, jd4.m5641b(mc4.f21616b8, new Object[0]));
                return dc9Var;
            case 12:
                fo5 fo5Var = (fo5) obj;
                fo5Var.getClass();
                return fo5Var;
            case 13:
                k44 k44Var2 = (k44) obj;
                k44Var2.getClass();
                k44Var2.f17273c = true;
                return dc9Var;
            case 14:
                jp5 jp5Var = (jp5) obj;
                if (jp5Var.mo669z()) {
                    jp5Var.f16591i.mo3222B0();
                }
                return dc9Var;
            case 15:
                j39 j39Var = (j39) obj;
                j39Var.getClass();
                return wv8.m11687f("track:", lq4.m6950j(j39Var).f31526a, ":", j39Var.f15651a);
            case 16:
                ((j39) obj).getClass();
                return "track";
            case 17:
                eb2 eb2Var = (eb2) obj;
                eb2Var.getClass();
                za4 za4Var = eb2Var.f7414d;
                if (za4Var != null) {
                    str = za4Var.f43074c;
                    str2 = za4Var.f43073b;
                    str3 = "album:";
                } else {
                    jk4 jk4Var = eb2Var.f7411a;
                    str = jk4Var.f16358h;
                    str2 = jk4Var.f16351a;
                    str3 = "playlist:";
                }
                return wv8.m11687f(str3, str, ":", str2);
            case 18:
                ((eb2) obj).getClass();
                return "collection";
            case 19:
                lp5 lp5Var = (lp5) obj;
                lp5Var.getClass();
                return lp5Var.name();
            case 20:
                o38 o38Var6 = (o38) obj;
                o38Var6.getClass();
                m38.m7093k(o38Var6, 0);
                return dc9Var;
            case 21:
                o38 o38Var7 = (o38) obj;
                o38Var7.getClass();
                m38.m7084b(o38Var7);
                return dc9Var;
            case 22:
                o38 o38Var8 = (o38) obj;
                o38Var8.getClass();
                m38.m7089g(o38Var8, jd4.m5641b(mc4.f21454Qa, new Object[0]));
                return dc9Var;
            case 23:
                dr5 dr5Var = (dr5) obj;
                dr5Var.getClass();
                dr5Var.f6575i = false;
                dr5Var.f6576j = false;
                dr5Var.f6572f = true;
                return dc9Var;
            case 24:
                ((er5) obj).getClass();
                return dc9Var;
            case 25:
                return Integer.valueOf(((Integer) obj).intValue() / 2);
            case 26:
                u41 u41Var = (u41) obj;
                u41Var.getClass();
                long j = bc1.f2454h;
                List listM13005E = zl5.m13005E(new bc1(j), new bc1(bc1.m1005c(0.75f, jo7.m5801h(4279374354L))), new bc1(jo7.m5801h(4279374354L)));
                float fIntBitsToFloat = Float.intBitsToFloat((int) (u41Var.f35073i.mo4499h() >> 32)) / 2.0f;
                float fIntBitsToFloat2 = Float.intBitsToFloat((int) (u41Var.f35073i.mo4499h() & 4294967295L)) / 2.0f;
                return u41Var.m10604c(new mw4(C0958zt.m13105B(listM13005E, (((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2)) & 4294967295L), Math.max(Float.intBitsToFloat((int) (u41Var.f35073i.mo4499h() >> 32)), Float.intBitsToFloat((int) (u41Var.f35073i.mo4499h() & 4294967295L))) * 0.55f, 8), C0958zt.m13108E(new ox5[]{new ox5(Float.valueOf(0.0f), new bc1(bc1.m1005c(0.98f, jo7.m5801h(4279374354L)))), new ox5(Float.valueOf(0.3f), new bc1(j)), new ox5(Float.valueOf(0.75f), new bc1(j)), new ox5(Float.valueOf(1.0f), new bc1(bc1.m1005c(0.2f, bc1.f2451e)))}, Float.intBitsToFloat((int) (u41Var.f35073i.mo4499h() & 4294967295L)), 8), (byte) 16));
            case 27:
                ((hg4) obj).getClass();
                return new pd3(ds7.m2487f(hg4.f12764b));
            case 28:
                ls5 ls5Var = (ls5) obj;
                ls5Var.getClass();
                return ls5Var.f20328a;
            default:
                ar7 ar7Var = (ar7) obj;
                ar7Var.getClass();
                ar7Var.m562c(0.99f);
                return dc9Var;
        }
    }
}
