package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class zh0 implements y73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f43379i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ boolean f43380j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ Object f43381k;

    public /* synthetic */ zh0(Object obj, boolean z, byte b) {
        this.f43379i = b;
        this.f43381k = obj;
        this.f43380j = z;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        byte b = this.f43379i;
        byte b2 = 2;
        dc9 dc9Var = dc9.f5870a;
        Object obj2 = this.f43381k;
        boolean z = this.f43380j;
        switch (b) {
            case 0:
                sh1 sh1Var = (sh1) obj2;
                ((wh0) sh1Var.f17149j).m11515e(z);
                ((vh0) sh1Var.f17150k).m7209f(z);
                return new ai0((wn4) obj, sh1Var, (byte) 0);
            case 1:
                StringBuilder sb = (StringBuilder) obj2;
                Byte b3 = (Byte) obj;
                byte bByteValue = b3.byteValue();
                if (kb1.f17554a.contains(b3) || kb1.f17558e.contains(b3)) {
                    sb.append((char) bByteValue);
                } else if (z && bByteValue == 32) {
                    sb.append('+');
                } else {
                    sb.append(kb1.m6166h(bByteValue));
                }
                return dc9Var;
            case 2:
                nj3 nj3Var = (nj3) obj2;
                sn4 sn4Var = (sn4) obj;
                sn4Var.getClass();
                nj3Var.m7589v(z);
                return new C0710t3(sn4Var, nj3Var, (byte) 2);
            case 3:
                aw3 aw3Var = (aw3) obj2;
                sn4 sn4Var2 = (sn4) obj;
                sn4Var2.getClass();
                aw3Var.f1757m.m7181m(null, Boolean.valueOf(z));
                return new ey4(sn4Var2, aw3Var, (byte) 1);
            case 4:
                ad7 ad7Var = (ad7) obj2;
                sn4 sn4Var3 = (sn4) obj;
                sn4Var3.getClass();
                ad7Var.m254f(z);
                return new C0710t3(sn4Var3, ad7Var, (byte) 3);
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                ei1 ei1Var = (ei1) obj2;
                ei1Var.m2918a1(z);
                return new ai0((wn4) obj, ei1Var, (byte) 1);
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                zz6 zz6Var = (zz6) obj2;
                ((x92) obj).getClass();
                if (z) {
                    zz6Var.m13188A();
                } else {
                    zz6Var.m13194w();
                }
                return new C0198f9(zz6Var, (byte) 25);
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                ef5 ef5Var = (ef5) obj2;
                ar7 ar7Var = (ar7) obj;
                ar7Var.getClass();
                ar7Var.m559B(z ? Float.intBitsToFloat((int) (((nq5) ef5Var.getValue()).f24231a >> 32)) : 0.0f);
                ar7Var.m560D(z ? Float.intBitsToFloat((int) (((nq5) ef5Var.getValue()).f24231a & 4294967295L)) : 0.0f);
                ar7Var.m562c(z ? 0.92f : 1.0f);
                return dc9Var;
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                vl8 vl8Var = (vl8) obj2;
                md2 md2Var = (md2) obj;
                md2Var.getClass();
                long jM1005c = bc1.m1005c(z ? 0.6f : 0.18f, bc1.f2451e);
                float fMo859r0 = md2Var.mo859r0(24.0f);
                md2.m7142N0(md2Var, jM1005c, 0L, 0L, (((long) Float.floatToRawIntBits(fMo859r0)) << 32) | (((long) Float.floatToRawIntBits(fMo859r0)) & 4294967295L), vl8Var, 230);
                return dc9Var;
            case 9:
                dc8 dc8Var = (dc8) obj2;
                o38 o38Var = (o38) obj;
                if (!z) {
                    z64[] z64VarArr = m38.f20786a;
                    o38Var.mo1515a(l38.f19080j, dc9Var);
                }
                m38.m7100r(o38Var, String.valueOf(j15.m5435C(dc8Var.f5854d.m4324h() * 100.0f) / 100.0f));
                m38.m7095m(o38Var, new xb8(dc8Var, b2));
                return dc9Var;
            default:
                EnumC0218ft enumC0218ft = (EnumC0218ft) obj2;
                InterfaceC0180es interfaceC0180es = (InterfaceC0180es) obj;
                interfaceC0180es.getClass();
                return interfaceC0180es.mo3159a(iz1.m5348R(tp2.f34482b, op2.m8100e(x11.m11780Q(z ? 0 : qc4.m8695a(enumC0218ft, 190), 0, null, 6), 2)), null);
        }
    }

    public /* synthetic */ zh0(boolean z, Object obj, byte b) {
        this.f43379i = b;
        this.f43380j = z;
        this.f43381k = obj;
    }
}
