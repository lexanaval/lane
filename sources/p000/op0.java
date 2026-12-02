package p000;

import android.content.Context;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class op0 implements y73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f26032i;

    public /* synthetic */ op0(byte b) {
        this.f26032i = b;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        byte b = this.f26032i;
        dc9 dc9Var = dc9.f5870a;
        switch (b) {
            case 0:
                u41 u41Var = (u41) obj;
                u41Var.getClass();
                Float fValueOf = Float.valueOf(0.0f);
                long j = bc1.f2451e;
                return u41Var.m10605d(new i30(C0958zt.m13108E(new ox5[]{new ox5(fValueOf, new bc1(j)), new ox5(Float.valueOf(0.55f), new bc1(j)), new ox5(Float.valueOf(1.0f), new bc1(bc1.f2454h))}, 0.0f, 14), (byte) 1));
            case 1:
                ((o38) obj).getClass();
                return dc9Var;
            case 2:
                pm3 pm3Var = (pm3) obj;
                pm3Var.getClass();
                pm3Var.m8451a(kp3.f18408b, new op0((byte) 4));
                return dc9Var;
            case 3:
                int iByteValue = ((Byte) obj).byteValue() & 255;
                vv6.m11125k(16);
                String string = Integer.toString(iByteValue, 16);
                string.getClass();
                return nl8.m7659u0(2, string);
            case 4:
                hp3 hp3Var = (hp3) obj;
                hp3Var.getClass();
                hp3Var.m4653b(10000L);
                hp3Var.m4655d(15000L);
                hp3Var.m4654c(45000L);
                return dc9Var;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                o38 o38Var = (o38) obj;
                o38Var.getClass();
                m38.m7093k(o38Var, 0);
                return dc9Var;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                ((o38) obj).getClass();
                return dc9Var;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                lr0 lr0Var = (lr0) obj;
                lr0Var.getClass();
                return wv8.m11686e("owner:", lr0Var.f20255a);
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                ((lr0) obj).getClass();
                return "owner";
            case 9:
                ((o38) obj).getClass();
                return dc9Var;
            case 10:
                ar7 ar7Var = (ar7) obj;
                ar7Var.getClass();
                ar7Var.m567i(1);
                return dc9Var;
            case 11:
                k44 k44Var = (k44) obj;
                k44Var.getClass();
                k44Var.f17273c = true;
                return dc9Var;
            case 12:
                return ((lo0) obj).f20109d.f30860n;
            case 13:
                ((o38) obj).getClass();
                return dc9Var;
            case 14:
                ((o38) obj).getClass();
                return dc9Var;
            case 15:
                ((o38) obj).getClass();
                return dc9Var;
            case 16:
                ((Long) obj).getClass();
                return dc9Var;
            case 17:
                return dc9Var;
            case 18:
                p91 p91Var = (p91) obj;
                p91Var.getClass();
                return q64.m8660a(p91Var);
            case 19:
                na1 na1Var = (na1) obj;
                na1Var.getClass();
                na1Var.m7452a(ko3.f18354j, new C0085c8(3, (nn1) null, (byte) 1));
                na1Var.m7452a(hf3.f12684j, new C0650rh(2, null, (byte) 7));
                return dc9Var;
            case 20:
                ((ve4) obj).m11009a();
                return dc9Var;
            case 21:
            case 22:
                return dc9Var;
            case 23:
                if (((Context) ((ij1) obj).mo524v0(AbstractC0097ck.f4513b)).getPackageManager().hasSystemFeature("android.software.leanback")) {
                    return m01.f20626b;
                }
                k01.f17097a.getClass();
                return j01.f15459c;
            case 24:
                m38.m7097o((o38) obj, 0);
                return dc9Var;
            case 25:
                rn3 rn3Var = (rn3) obj;
                rn3Var.getClass();
                return Integer.valueOf(rn3Var.f30818a.length());
            case 26:
                return dc9Var;
            case 27:
                m89 m89Var = (m89) obj;
                m89Var.getClass();
                ny5 ny5Var = (ny5) m89Var;
                ny5Var.f24566x = false;
                tt4.m10367B(ny5Var);
                return Boolean.FALSE;
            case 28:
                o38 o38Var2 = (o38) obj;
                o38Var2.getClass();
                m38.m7093k(o38Var2, 0);
                return dc9Var;
            default:
                o38 o38Var3 = (o38) obj;
                o38Var3.getClass();
                m38.m7093k(o38Var3, 0);
                return dc9Var;
        }
    }
}
