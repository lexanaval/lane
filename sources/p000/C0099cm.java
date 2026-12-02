package p000;

import java.util.Arrays;
import java.util.List;

/* JADX INFO: renamed from: cm */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0099cm implements y73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f4634i;

    public /* synthetic */ C0099cm(byte b) {
        this.f4634i = b;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        byte b = this.f4634i;
        dc9 dc9Var = dc9.f5870a;
        switch (b) {
            case 0:
            case 2:
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                ((Long) obj).getClass();
                return dc9Var;
            case 1:
                z64[] z64VarArr = m38.f20786a;
                ((o38) obj).mo1515a(l38.f19094x, dc9Var);
                return dc9Var;
            case 3:
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                return dc9Var;
            case 4:
                Byte b2 = (Byte) obj;
                b2.byteValue();
                return String.format("%02x", Arrays.copyOf(new Object[]{b2}, 1));
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                AbstractC0179er abstractC0179er = (AbstractC0179er) obj;
                abstractC0179er.getHandler().post(new RunnableC0001a0(abstractC0179er.f8242z, (byte) 7));
                return dc9Var;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                return dc9Var;
            case 9:
                return dc9Var;
            case 10:
                return Boolean.valueOf(!(((InterfaceC0550ot) obj) instanceof xx5));
            case 11:
                return Long.valueOf(ce7.f4136j.mo1132g(0L, (((Long) obj).longValue() / 10) + 1));
            case 12:
                k44 k44Var = (k44) obj;
                k44Var.getClass();
                k44Var.f17273c = true;
                return dc9Var;
            case 13:
                C0702sw c0702sw = (C0702sw) obj;
                c0702sw.getClass();
                return Long.valueOf(z14.m12812k(c0702sw.f32949a, Boolean.FALSE) ? 750L : 250L);
            case 14:
                o38 o38Var = (o38) obj;
                o38Var.getClass();
                m38.m7093k(o38Var, 0);
                return dc9Var;
            case 15:
                w00 w00Var = (w00) obj;
                w00Var.getClass();
                return w00Var.f37886a;
            case 16:
                o38 o38Var2 = (o38) obj;
                o38Var2.getClass();
                m38.m7084b(o38Var2);
                return dc9Var;
            case 17:
                ((o38) obj).getClass();
                return dc9Var;
            case 18:
                o38 o38Var3 = (o38) obj;
                o38Var3.getClass();
                m38.m7084b(o38Var3);
                return dc9Var;
            case 19:
                o38 o38Var4 = (o38) obj;
                o38Var4.getClass();
                m38.m7089g(o38Var4, jd4.m5641b(mc4.f21499Ta, new Object[0]));
                return dc9Var;
            case 20:
                o38 o38Var5 = (o38) obj;
                o38Var5.getClass();
                m38.m7084b(o38Var5);
                return dc9Var;
            case 21:
                ar7 ar7Var = (ar7) obj;
                ar7Var.getClass();
                ar7Var.m567i(1);
                return dc9Var;
            case 22:
                u41 u41Var = (u41) obj;
                u41Var.getClass();
                List listM13005E = zl5.m13005E(new bc1(bc1.f2448b), new bc1(bc1.f2454h));
                float fIntBitsToFloat = Float.intBitsToFloat((int) (u41Var.f35073i.mo4499h() >> 32)) - (u41Var.mo184b() * 24.0f);
                if (fIntBitsToFloat < 0.0f) {
                    fIntBitsToFloat = 0.0f;
                }
                return u41Var.m10605d(new i30(new oo4(listM13005E, null, ((long) Float.floatToRawIntBits(fIntBitsToFloat)) << 32, ((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (u41Var.f35073i.mo4499h() >> 32)))) << 32, 0), (byte) 0));
            case 23:
                o38 o38Var6 = (o38) obj;
                o38Var6.getClass();
                m38.m7084b(o38Var6);
                return dc9Var;
            case 24:
                return ov6.m8185m(((Integer) obj).intValue(), "loading_");
            case 25:
                ((Integer) obj).getClass();
                return "loading";
            case 26:
                o38 o38Var7 = (o38) obj;
                o38Var7.getClass();
                m38.m7084b(o38Var7);
                return dc9Var;
            case 27:
                ((o38) obj).getClass();
                return dc9Var;
            case 28:
                o38 o38Var8 = (o38) obj;
                o38Var8.getClass();
                m38.m7089g(o38Var8, jd4.m5641b(mc4.f21271E7, new Object[0]));
                m38.m7096n(o38Var8, da7.f5780d);
                return dc9Var;
            default:
                return ov6.m8185m(((Integer) obj).intValue(), "top_track_");
        }
    }
}
