package p000;

import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class q24 implements y73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f28261i;

    public /* synthetic */ q24(r42 r42Var) {
        this.f28261i = (byte) 11;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        byte b = this.f28261i;
        dc9 dc9Var = dc9.f5870a;
        switch (b) {
            case 0:
                ((re9) obj).getClass();
                return "friend";
            case 1:
                o38 o38Var = (o38) obj;
                o38Var.getClass();
                m38.m7089g(o38Var, jd4.m5641b(mc4.f21484Sa, new Object[0]));
                return dc9Var;
            case 2:
                o38 o38Var2 = (o38) obj;
                o38Var2.getClass();
                m38.m7093k(o38Var2, 0);
                return dc9Var;
            case 3:
                o38 o38Var3 = (o38) obj;
                o38Var3.getClass();
                m38.m7093k(o38Var3, 0);
                return dc9Var;
            case 4:
                k44 k44Var = (k44) obj;
                k44Var.getClass();
                k44Var.f17271a = true;
                k44Var.f17272b = false;
                return dc9Var;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                int iByteValue = ((Byte) obj).byteValue() & 255;
                vv6.m11125k(16);
                String string = Integer.toString(iByteValue, 16);
                string.getClass();
                return nl8.m7659u0(2, string);
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                q91 q91Var = (q91) obj;
                q91Var.getClass();
                q91Var.m8686a("JsonPrimitive", new g54(new v44((byte) 1)));
                q91Var.m8686a("JsonNull", new g54(new v44((byte) 2)));
                q91Var.m8686a("JsonLiteral", new g54(new v44((byte) 3)));
                q91Var.m8686a("JsonObject", new g54(new v44((byte) 4)));
                q91Var.m8686a("JsonArray", new g54(new v44((byte) 5)));
                return dc9Var;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                Map.Entry entry = (Map.Entry) obj;
                entry.getClass();
                String str = (String) entry.getKey();
                b54 b54Var = (b54) entry.getValue();
                StringBuilder sb = new StringBuilder();
                bl8.m1213a(sb, str);
                sb.append(':');
                sb.append(b54Var);
                return sb.toString();
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                k44 k44Var2 = (k44) obj;
                k44Var2.getClass();
                k44Var2.f17271a = true;
                k44Var2.f17274d = true;
                k44Var2.f17275e = true;
                k44Var2.f17276f = true;
                return dc9Var;
            case 9:
                return Boolean.valueOf(e72.m2825s(((Integer) obj).intValue()));
            case 10:
                km1 km1Var = (km1) obj;
                km1Var.getClass();
                l54 l54VarM12578h = yb4.m12578h(new q24((byte) 14));
                an1 an1Var = an1.f1089n;
                int i = d64.f5578a;
                an1Var.getClass();
                km1Var.f18257b.add(new jm1(new w94(l54VarM12578h), an1Var, an1Var.m420a1(wm1.f38959a) ? fv7.f10087R : new ct7(an1Var, (byte) 5)));
                return dc9Var;
            case 11:
                hp3 hp3Var = (hp3) obj;
                hp3Var.getClass();
                hp3Var.m4654c(60000L);
                hp3Var.m4653b(60000L);
                hp3Var.m4655d(60000L);
                return dc9Var;
            case 12:
                hp3 hp3Var2 = (hp3) obj;
                hp3Var2.getClass();
                hp3Var2.m4654c(30000L);
                hp3Var2.m4653b(15000L);
                hp3Var2.m4655d(15000L);
                return dc9Var;
            case 13:
                hp3 hp3Var3 = (hp3) obj;
                hp3Var3.getClass();
                hp3Var3.m4654c(12000L);
                hp3Var3.m4653b(4000L);
                hp3Var3.m4655d(5000L);
                return dc9Var;
            case 14:
                k44 k44Var3 = (k44) obj;
                k44Var3.getClass();
                k44Var3.f17273c = true;
                k44Var3.f17274d = true;
                return dc9Var;
            case 15:
                ub5 ub5Var = (ub5) obj;
                ub5Var.getClass();
                ub5Var.m10670a(new ta8(new ax0(s58.f31633p, fk7.m3566a(r42.class), null, new tu3((byte) 15), z74.f42983i)));
                return dc9Var;
            case 16:
                ub5 ub5Var2 = (ub5) obj;
                ub5Var2.getClass();
                k84 k84Var = new k84((byte) 12);
                cl8 cl8Var = s58.f31633p;
                p91 p91VarM3566a = fk7.m3566a(C0331ix.class);
                z74 z74Var = z74.f42983i;
                ub5Var2.m10670a(new ta8(new ax0(cl8Var, p91VarM3566a, null, k84Var, z74Var)));
                ub5Var2.m10670a(new ta8(new ax0(cl8Var, fk7.m3566a(C0813vw.class), null, new l84((byte) 15), z74Var)));
                ub5Var2.m10670a(new ta8(new ax0(cl8Var, fk7.m3566a(km3.class), m94.f21064b, new l84((byte) 26), z74Var)));
                ub5Var2.m10670a(new ta8(new ax0(cl8Var, fk7.m3566a(InterfaceC0626qv.class), null, new m84((byte) 7), z74Var)));
                ub5Var2.m10670a(new ta8(new ax0(cl8Var, fk7.m3566a(jv1.class), null, new m84((byte) 18), z74Var)));
                ub5Var2.m10670a(new ta8(new ax0(cl8Var, fk7.m3566a(C0552ov.class), null, new tu3((byte) 12), z74Var)));
                ub5Var2.m10670a(new ta8(new ax0(cl8Var, fk7.m3566a(l94.class), null, new tu3((byte) 13), z74Var)));
                ub5Var2.m10670a(new ta8(new ax0(cl8Var, fk7.m3566a(km3.class), null, new tu3((byte) 14), z74Var)));
                ub5Var2.m10670a(new ta8(new ax0(cl8Var, fk7.m3566a(ia4.class), null, new k84((byte) 23), z74Var)));
                ub5Var2.m10670a(new ta8(new ax0(cl8Var, fk7.m3566a(tx9.class), null, new l84((byte) 4), z74Var)));
                return dc9Var;
            case 17:
                k44 k44Var4 = (k44) obj;
                k44Var4.getClass();
                k44Var4.f17273c = true;
                k44Var4.f17271a = true;
                return dc9Var;
            case 18:
                ((String) obj).getClass();
                return dc9Var;
            case 19:
                k44 k44Var5 = (k44) obj;
                k44Var5.getClass();
                k44Var5.f17273c = true;
                return dc9Var;
            case 20:
                ((String) obj).getClass();
                return dc9Var;
            case 21:
                return Integer.valueOf(((Integer) obj).intValue() / 3);
            case 22:
                return Integer.valueOf(((Integer) obj).intValue() / 3);
            case 23:
                return Float.valueOf(((Float) obj).floatValue() * 0.4f);
            case 24:
                ((Integer) obj).getClass();
                return null;
            case 25:
            default:
                return dc9Var;
            case 26:
                List list = (List) obj;
                return new mg4(((Number) list.get(0)).intValue(), ((Number) list.get(1)).intValue());
            case 27:
                ((Integer) obj).getClass();
                return wn2.f38991i;
            case 28:
                ((Integer) obj).getClass();
                return -1;
        }
    }

    public /* synthetic */ q24(byte b) {
        this.f28261i = b;
    }
}
