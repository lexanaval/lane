package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class z59 implements y73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f42953i;

    public /* synthetic */ z59(r99 r99Var) {
        this.f42953i = (byte) 4;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        byte b = this.f42953i;
        dc9 dc9Var = dc9.f5870a;
        switch (b) {
            case 0:
                k44 k44Var = (k44) obj;
                k44Var.getClass();
                k44Var.f17273c = true;
                return dc9Var;
            case 1:
                qu7 qu7Var = (qu7) obj;
                qu7Var.getClass();
                return Boolean.valueOf(qu7Var.mo2568U());
            case 2:
                v18 v18Var = (v18) obj;
                long j = v18Var.f36414n;
                he8 he8Var = v18Var.f36416p;
                if (he8Var != null) {
                    he8Var.m4495d(v18Var.f36415o, l14.f18904B, v18Var);
                }
                long j2 = v18Var.f36414n;
                if (j != j2) {
                    o18 o18Var = v18Var.f36423w;
                    if (o18Var != null) {
                        if (o18Var.f24683a > j2) {
                            v18Var.m10918H1();
                        } else {
                            o18Var.f24689g = j2;
                            if (o18Var.f24684b == null) {
                                o18Var.f24690h = j15.m5436D((1.0d - ((double) o18Var.f24687e.mo4703a(0))) * v18Var.f36414n);
                            }
                        }
                    } else if (j2 != 0) {
                        v18Var.m10922M1();
                    }
                }
                return dc9Var;
            case 3:
                qu7 qu7Var2 = (qu7) obj;
                qu7Var2.getClass();
                e68 e68Var = new e68();
                while (qu7Var2.mo2568U()) {
                    e68Var.add(Integer.valueOf((int) qu7Var2.getLong(0)));
                }
                return i15.m4836f(e68Var);
            case 4:
                d74 d74Var = (d74) obj;
                d74Var.getClass();
                f74 f74Var = d74Var.f5630a;
                if (f74Var == null) {
                    return "*";
                }
                r99 r99Var = d74Var.f5631b;
                r99 r99Var2 = r99Var != null ? r99Var : null;
                String strM9216d = r99Var2 != null ? r99Var2.m9216d(true) : String.valueOf(r99Var);
                int iOrdinal = f74Var.ordinal();
                if (iOrdinal == 0) {
                    return strM9216d;
                }
                if (iOrdinal == 1) {
                    return "in ".concat(strM9216d);
                }
                if (iOrdinal == 2) {
                    return "out ".concat(strM9216d);
                }
                fr2.m3615n();
                return null;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                ox5 ox5Var = (ox5) obj;
                ox5Var.getClass();
                String str = (String) ox5Var.f26456i;
                Object obj2 = ox5Var.f26457j;
                if (obj2 == null) {
                    return str;
                }
                return str + '=' + String.valueOf(obj2);
            case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                md2 md2Var = (md2) obj;
                md2Var.getClass();
                float fIntBitsToFloat = Float.intBitsToFloat((int) (md2Var.mo7155h() >> 32));
                float fIntBitsToFloat2 = Float.intBitsToFloat((int) (md2Var.mo7155h() & 4294967295L));
                md2.m7146Y(md2Var, jo7.m5801h(4282263331L), 0L, 0L, 0.0f, null, null, 126);
                float fMo859r0 = md2Var.mo859r0(1.0f);
                float f = fMo859r0 * 2.0f;
                md2.m7146Y(md2Var, jo7.m5801h(4294964445L), (((long) Float.floatToRawIntBits(fMo859r0)) << 32) | (((long) Float.floatToRawIntBits(fMo859r0)) & 4294967295L), (((long) Float.floatToRawIntBits(fIntBitsToFloat - f)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2 - f)) & 4294967295L), 0.0f, null, null, 120);
                long jM5801h = jo7.m5801h(4287789416L);
                float f2 = fIntBitsToFloat / 2.0f;
                float f3 = 0.62f * fIntBitsToFloat2;
                md2.m7139F0(md2Var, jM5801h, (((long) Float.floatToRawIntBits(fMo859r0)) << 32) | (((long) Float.floatToRawIntBits(fMo859r0)) & 4294967295L), (((long) Float.floatToRawIntBits(f2)) << 32) | (((long) Float.floatToRawIntBits(f3)) & 4294967295L), fMo859r0, 0, 496);
                md2.m7139F0(md2Var, jM5801h, (((long) Float.floatToRawIntBits(f2)) << 32) | (((long) Float.floatToRawIntBits(f3)) & 4294967295L), (((long) Float.floatToRawIntBits(fIntBitsToFloat - fMo859r0)) << 32) | (((long) Float.floatToRawIntBits(fMo859r0)) & 4294967295L), fMo859r0, 0, 496);
                for (int i = 0; i < 6; i++) {
                    float f4 = ((i + 0.4f) * fIntBitsToFloat) / 6.0f;
                    md2.m7139F0(md2Var, jo7.m5801h(i % 2 == 0 ? 4281751684L : 4288956476L), (((long) Float.floatToRawIntBits(f4)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2 - fMo859r0)) & 4294967295L), (((long) Float.floatToRawIntBits(f4 + f)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat2 - (fMo859r0 * 3.0f))) & 4294967295L), fMo859r0, 0, 496);
                }
                return dc9Var;
            case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                u41 u41Var = (u41) obj;
                u41Var.getClass();
                float fMo184b = u41Var.mo184b() * vb9.f36837c;
                float fIntBitsToFloat3 = Float.intBitsToFloat((int) (u41Var.f35073i.mo4499h() & 4294967295L)) * 0.52f;
                float fIntBitsToFloat4 = Float.intBitsToFloat((int) (u41Var.f35073i.mo4499h() & 4294967295L)) * 0.65f;
                return u41Var.m10604c(new l53(fMo184b, fIntBitsToFloat3, fIntBitsToFloat4, m15.m7057r((((long) Float.floatToRawIntBits((2.0f * fMo184b) + Float.intBitsToFloat((int) (u41Var.f35073i.mo4499h() >> 32)))) << 32) | (((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (u41Var.f35073i.mo4499h() & 4294967295L)) + fIntBitsToFloat3 + fIntBitsToFloat4)) & 4294967295L), bc1.f2454h, vb9.f36836b, wn2.f38991i)));
            case pv6.BYTES_FIELD_NUMBER /* 8 */:
                ar7 ar7Var = (ar7) obj;
                ar7Var.getClass();
                ar7Var.m562c(0.0f);
                return dc9Var;
            case 9:
                ((hg4) obj).getClass();
                return new pd3(ds7.m2487f(hg4.f12764b));
            case 10:
                ((hg4) obj).getClass();
                return new pd3(ds7.m2487f(hg4.f12764b));
            case 11:
                ox5 ox5Var2 = (ox5) obj;
                ox5Var2.getClass();
                return "collection:" + ox5Var2.f26456i;
            case 12:
                o38 o38Var = (o38) obj;
                o38Var.getClass();
                m38.m7084b(o38Var);
                return dc9Var;
            case 13:
                yp0 yp0Var = (yp0) obj;
                yp0Var.getClass();
                return yp0Var.f42175a.f37393a;
            case 14:
                ((yp0) obj).getClass();
                return "badge";
            case 15:
                ((hg4) obj).getClass();
                return new pd3(ds7.m2487f(hg4.f12764b));
            case 16:
                sg9 sg9Var = (sg9) obj;
                sg9Var.getClass();
                sg9.m9787k(sg9Var);
                return dc9Var;
            case 17:
                sg9 sg9Var2 = (sg9) obj;
                sg9Var2.getClass();
                sg9.m9786j(sg9Var2);
                mr9.m7312v(sg9Var2, "", new z59((byte) 16));
                return dc9Var;
            case 18:
                sg9 sg9Var3 = (sg9) obj;
                sg9Var3.getClass();
                mr9.m7305m(sg9Var3, ':');
                sg9.m9787k(sg9Var3);
                return dc9Var;
            case 19:
                sg9 sg9Var4 = (sg9) obj;
                sg9Var4.getClass();
                sg9Var4.mo2099b().m5331a(new jl1("z"));
                return dc9Var;
            case 20:
                sg9 sg9Var5 = (sg9) obj;
                sg9Var5.getClass();
                mr9.m7312v(sg9Var5, "Z", new z59((byte) 23));
                return dc9Var;
            case 21:
                sg9 sg9Var6 = (sg9) obj;
                sg9Var6.getClass();
                sg9Var6.mo2099b().m5331a(new jl1("z"));
                return dc9Var;
            case 22:
                sg9 sg9Var7 = (sg9) obj;
                sg9Var7.getClass();
                mr9.m7312v(sg9Var7, "Z", new z59((byte) 24));
                return dc9Var;
            case 23:
                sg9 sg9Var8 = (sg9) obj;
                sg9Var8.getClass();
                sg9.m9785i(sg9Var8);
                mr9.m7305m(sg9Var8, ':');
                sg9.m9786j(sg9Var8);
                mr9.m7312v(sg9Var8, "", new z59((byte) 18));
                return dc9Var;
            case 24:
                sg9 sg9Var9 = (sg9) obj;
                sg9Var9.getClass();
                sg9.m9785i(sg9Var9);
                mr9.m7312v(sg9Var9, "", new z59((byte) 17));
                return dc9Var;
            case 25:
                return dc9Var;
            case 26:
                return new C0292ht(((Float) obj).floatValue());
            case 27:
                return new C0292ht(((Integer) obj).intValue());
            case 28:
                return Integer.valueOf((int) ((C0292ht) obj).f13289a);
            default:
                return new C0292ht(((gb2) obj).f10801i);
        }
    }

    public /* synthetic */ z59(byte b) {
        this.f42953i = b;
    }
}
