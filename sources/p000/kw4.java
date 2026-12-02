package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class kw4 implements y73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f18633i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ xi5 f18634j;

    public /* synthetic */ kw4(xi5 xi5Var, byte b) {
        this.f18633i = b;
        this.f18634j = xi5Var;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        boolean zM3776s0;
        byte b = this.f18633i;
        dc9 dc9Var = dc9.f5870a;
        xi5 xi5Var = this.f18634j;
        switch (b) {
            case 0:
                String str = (String) obj;
                str.getClass();
                xi5Var.m12194b(new dx4((byte) 9), new tl0(str));
                return dc9Var;
            case 1:
                rr0 rr0Var = (rr0) obj;
                rr0Var.getClass();
                xi5Var.m12194b(new gx4((byte) 18), rr0Var);
                return dc9Var;
            case 2:
                String str2 = (String) obj;
                str2.getClass();
                fy4.m3780u0(xi5Var, str2);
                return dc9Var;
            case 3:
                sp0 sp0Var = (sp0) obj;
                sp0Var.getClass();
                xi5Var.m12194b(new dx4((byte) 5), new fp0(sp0Var.name()));
                return dc9Var;
            case 4:
                String str3 = (String) obj;
                str3.getClass();
                fy4.m3780u0(xi5Var, str3);
                return dc9Var;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                jv3 jv3Var = (jv3) obj;
                jv3Var.getClass();
                xi5Var.m12194b(new gx4((byte) 9), new dt3(jv3Var.name()));
                return dc9Var;
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                String str4 = (String) obj;
                str4.getClass();
                xi5Var.m12194b(new gx4((byte) 2), new tl0(str4));
                return dc9Var;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                rr0 rr0Var2 = (rr0) obj;
                rr0Var2.getClass();
                xi5Var.m12194b(new dx4((byte) 27), rr0Var2);
                return dc9Var;
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                String str5 = (String) obj;
                str5.getClass();
                xi5.m12192c(xi5Var, new c97(str5));
                return dc9Var;
            case 9:
                String str6 = (String) obj;
                str6.getClass();
                fy4.m3780u0(xi5Var, str6);
                return dc9Var;
            case 10:
                String str7 = (String) obj;
                str7.getClass();
                xi5Var.m12194b(new dx4((byte) 4), new a77(str7, true));
                return dc9Var;
            case 11:
                String str8 = (String) obj;
                str8.getClass();
                xi5Var.m12194b(new gx4((byte) 13), new a77(str8, false));
                return dc9Var;
            case 12:
                sp0 sp0Var2 = (sp0) obj;
                sp0Var2.getClass();
                xi5Var.m12194b(new dx4((byte) 20), new fp0(sp0Var2.name()));
                return dc9Var;
            case 13:
                String str9 = (String) obj;
                str9.getClass();
                fy4.m3780u0(xi5Var, str9);
                return dc9Var;
            case 14:
                String str10 = (String) obj;
                str10.getClass();
                xi5Var.m12194b(new gx4((byte) 7), new xl6(str10));
                return dc9Var;
            case 15:
                String str11 = (String) obj;
                str11.getClass();
                fy4.m3780u0(xi5Var, str11);
                return dc9Var;
            case 16:
                String str12 = (String) obj;
                str12.getClass();
                xi5Var.m12194b(new dx4((byte) 21), new c20(str12));
                return dc9Var;
            case 17:
                String str13 = (String) obj;
                str13.getClass();
                fy4.m3774r0(xi5Var, str13, null, null);
                return dc9Var;
            case 18:
                String str14 = (String) obj;
                str14.getClass();
                fy4.m3780u0(xi5Var, str14);
                return dc9Var;
            case 19:
                fb4 fb4Var = (fb4) obj;
                fb4Var.getClass();
                zM3776s0 = fy4.m3776s0(xi5Var, fb4Var.f9151b, null, null);
                break;
            case 20:
                wa4 wa4Var = (wa4) obj;
                wa4Var.getClass();
                zM3776s0 = fy4.m3774r0(xi5Var, wa4Var.f38438b, null, null);
                break;
            default:
                fj5 fj5Var = (fj5) obj;
                fj5Var.getClass();
                int i = ti5.f33995o;
                fj5Var.m3545a(f95.m3340h(xi5Var.f40371b.m5115h()).f28868j.f29492a);
                fj5Var.f9512e = false;
                fj5Var.f9513f = false;
                fj5Var.f9509b = true;
                fj5Var.f9510c = false;
                return dc9Var;
        }
        return Boolean.valueOf(zM3776s0);
    }
}
