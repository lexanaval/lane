package p000;

import android.text.Layout;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ty0 implements y73 {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f34843i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ long f34844j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ Object f34845k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ Object f34846l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ Object f34847m;

    public /* synthetic */ ty0(v80 v80Var, ao4[] ao4VarArr, y80 y80Var, long j) {
        this.f34843i = (byte) 3;
        this.f34845k = v80Var;
        this.f34846l = ao4VarArr;
        this.f34847m = y80Var;
        this.f34844j = j;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        int i;
        long j;
        float[] fArr;
        boolean z;
        boolean z2;
        float fM5721a;
        float fM5721a2;
        byte b = this.f34843i;
        long j2 = this.f34844j;
        dc9 dc9Var = dc9.f5870a;
        Object obj2 = this.f34847m;
        Object obj3 = this.f34846l;
        Object obj4 = this.f34845k;
        switch (b) {
            case 0:
                uj7 uj7Var = (uj7) obj4;
                ck7 ck7Var = (ck7) obj3;
                long j3 = this.f34844j;
                yx0 yx0Var = (yx0) obj2;
                ve4 ve4Var = (ve4) obj;
                ve4Var.m11009a();
                float f = uj7Var.f35799a;
                float f2 = uj7Var.f35800b;
                a71 a71Var = ve4Var.f36969i;
                ((ct7) a71Var.f301j.f25076j).m2131x(f, f2);
                try {
                    md2.m7152n0(ve4Var, (C0765ul) ck7Var.f4584i, 0L, j3, 0L, 0L, 0.0f, yx0Var, 0, 890);
                    return dc9Var;
                } finally {
                    ((ct7) a71Var.f301j.f25076j).m2131x(-f, -f2);
                }
            case 1:
                Long l = (Long) obj4;
                v27 v27Var = (v27) obj3;
                iy5 iy5Var = (iy5) obj2;
                md2 md2Var = (md2) obj;
                md2Var.getClass();
                float fMo859r0 = md2Var.mo859r0(2.5f);
                float f3 = fMo859r0 / 2.0f;
                float fM4954c = ib8.m4954c(md2Var.mo7155h()) - fMo859r0;
                long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(fM4954c)) << 32) | (((long) Float.floatToRawIntBits(fM4954c)) & 4294967295L);
                long j4 = this.f34844j;
                md2.m7143Q(md2Var, bc1.m1005c(0.23f, j4), -90.0f, 360.0f, (((long) Float.floatToRawIntBits(f3)) << 32) | (((long) Float.floatToRawIntBits(f3)) & 4294967295L), jFloatToRawIntBits, 0.0f, new vl8(fMo859r0, 0.0f, 1, 0, null, 26), 832);
                if (l != null) {
                    float fM7750i = (float) nv4.m7750i(v27Var.m10937a(iy5Var.m5328h()) / l.longValue(), 0.0d, 1.0d);
                    if (fM7750i > 0.0f) {
                        md2.m7143Q(md2Var, j4, -90.0f, fM7750i * 360.0f, (((long) Float.floatToRawIntBits(f3)) << 32) | (((long) Float.floatToRawIntBits(f3)) & 4294967295L), jFloatToRawIntBits, 0.0f, new vl8(fMo859r0, 0.0f, 1, 0, null, 26), 832);
                    }
                }
                return dc9Var;
            case 2:
                pv3 pv3Var = (pv3) obj4;
                y73 y73Var = (y73) obj3;
                w73 w73Var = (w73) obj2;
                mi4 mi4Var = (mi4) obj;
                mi4Var.getClass();
                mi4.m7188S(mi4Var, "header", new bh1(-241621645, true, new C0012ab(pv3Var, j2, (byte) 2)), 2);
                C0668rz c0668rz = pv3Var.f27941w;
                boolean z3 = pv3Var.f27931m;
                List list = pv3Var.f27926h;
                if (c0668rz != null) {
                    mi4.m7188S(mi4Var, "applied", new bh1(-2039151439, true, new C0821w3(c0668rz, y73Var, (byte) 11)), 2);
                }
                mi4Var.m7191T(list.size(), new C0236ga(new tu3((byte) 0), list, (byte) 29), new C0791va(list, (byte) 19), new bh1(2039820996, true, new t10(list, (byte) 1)));
                if (z3) {
                    mi4.m7188S(mi4Var, "loading", b04.f1912j, 2);
                }
                String str = pv3Var.f27940v;
                if (str == null) {
                    str = pv3Var.f27932n;
                }
                if (str != null) {
                    i = 2;
                    mi4.m7188S(mi4Var, "error", new bh1(73469537, true, new um0(str, w73Var, (byte) 3)), 2);
                } else {
                    i = 2;
                }
                if (list.isEmpty() && !z3 && str == null) {
                    mi4.m7188S(mi4Var, "empty", b04.f1914l, i);
                }
                return dc9Var;
            case 3:
                v80 v80Var = (v80) obj4;
                y80 y80Var = (y80) obj2;
                ve4 ve4Var2 = (ve4) obj;
                ve4Var2.getClass();
                v80Var.f36736a.m4727h();
                ao4 ao4Var = ((ao4[]) obj3)[0];
                if (ao4Var != null) {
                    ao4Var.m520a(v80Var, y80Var, j2);
                }
                ve4Var2.m11009a();
                return dc9Var;
            case 4:
                float[] fArr2 = (float[]) obj4;
                ak7 ak7Var = (ak7) obj3;
                zj7 zj7Var = (zj7) obj2;
                tx5 tx5Var = (tx5) obj;
                int i2 = tx5Var.f34824b;
                C0692sm c0692sm = tx5Var.f34823a;
                int iM2613f = tx5Var.f34825c;
                int iM2614g = i2 > dx8.m2614g(j2) ? tx5Var.f34824b : dx8.m2614g(j2);
                if (iM2613f >= dx8.m2613f(j2)) {
                    iM2613f = dx8.m2613f(j2);
                }
                long jM8900c = qr4.m8900c(tx5Var.m10429b(iM2614g), tx5Var.m10429b(iM2613f));
                int i3 = ak7Var.f987i;
                qw8 qw8Var = c0692sm.f32532d;
                int iM2614g2 = dx8.m2614g(jM8900c);
                int iM2613f2 = dx8.m2613f(jM8900c);
                Layout layout = qw8Var.f29478f;
                int length = layout.getText().length();
                if (iM2614g2 < 0) {
                    ty3.m10581a("startOffset must be > 0");
                }
                if (iM2614g2 >= length) {
                    ty3.m10581a("startOffset must be less than text length");
                }
                if (iM2613f2 <= iM2614g2) {
                    ty3.m10581a("endOffset must be greater than startOffset");
                }
                if (iM2613f2 > length) {
                    ty3.m10581a("endOffset must be smaller or equal to text length");
                }
                if (fArr2.length - i3 < ((iM2613f2 - iM2614g2) << 2)) {
                    ty3.m10581a("array.size - arrayStart must be greater or equal than (endOffset - startOffset) * 4");
                }
                int iM9002g = qw8Var.m9002g(iM2614g2);
                int iM9002g2 = qw8Var.m9002g(iM2613f2 - 1);
                jk3 jk3Var = new jk3(qw8Var);
                if (iM9002g <= iM9002g2) {
                    while (true) {
                        int lineStart = layout.getLineStart(iM9002g);
                        j = jM8900c;
                        int iM9001f = qw8Var.m9001f(iM9002g);
                        int iMax = Math.max(iM2614g2, lineStart);
                        int iMin = Math.min(iM2613f2, iM9001f);
                        float fM9004i = qw8Var.m9004i(iM9002g);
                        float fM9000e = qw8Var.m9000e(iM9002g);
                        fArr = fArr2;
                        boolean z4 = true;
                        boolean z5 = layout.getParagraphDirection(iM9002g) == 1;
                        int i4 = i3;
                        int i5 = iMax;
                        while (i5 < iMin) {
                            boolean zIsRtlCharAt = layout.isRtlCharAt(i5);
                            int i6 = iMin;
                            if (!z5) {
                                z = z5;
                                z2 = false;
                                if (zIsRtlCharAt) {
                                    float fM5721a3 = jk3Var.m5721a(i5, false, false, z4);
                                    fM5721a = jk3Var.m5721a(i5 + 1, z4, z4, z4);
                                    fM5721a2 = fM5721a3;
                                } else {
                                    float fM5721a4 = jk3Var.m5721a(i5, z2, z2, z2);
                                    fM5721a2 = jk3Var.m5721a(i5 + 1, z4, z4, z2);
                                    fM5721a = fM5721a4;
                                }
                            } else if (!zIsRtlCharAt) {
                                float fM5721a5 = jk3Var.m5721a(i5, false, false, z4);
                                fM5721a2 = jk3Var.m5721a(i5 + 1, z4, z4, z4);
                                z = z5;
                                fM5721a = fM5721a5;
                            } else if (zIsRtlCharAt) {
                                float fM5721a6 = jk3Var.m5721a(i5, false, false, false);
                                z = z5;
                                fM5721a = jk3Var.m5721a(i5 + 1, z4, z4, false);
                                fM5721a2 = fM5721a6;
                            } else {
                                z = z5;
                                z2 = false;
                                float fM5721a7 = jk3Var.m5721a(i5, z2, z2, z2);
                                fM5721a2 = jk3Var.m5721a(i5 + 1, z4, z4, z2);
                                fM5721a = fM5721a7;
                            }
                            fArr[i4] = fM5721a;
                            fArr[i4 + 1] = fM9004i;
                            fArr[i4 + 2] = fM5721a2;
                            fArr[i4 + 3] = fM9000e;
                            i4 += 4;
                            i5++;
                            iMin = i6;
                            z5 = z;
                            z4 = true;
                        }
                        if (iM9002g != iM9002g2) {
                            iM9002g++;
                            jM8900c = j;
                            i3 = i4;
                            fArr2 = fArr;
                        }
                    }
                } else {
                    j = jM8900c;
                    fArr = fArr2;
                }
                int iM2612e = ak7Var.f987i + (dx8.m2612e(j) << 2);
                for (int i7 = ak7Var.f987i; i7 < iM2612e; i7 += 4) {
                    int i8 = i7 + 1;
                    float f4 = fArr[i8];
                    float f5 = zj7Var.f43474i;
                    fArr[i8] = f4 + f5;
                    int i9 = i7 + 3;
                    fArr[i9] = fArr[i9] + f5;
                }
                ak7Var.f987i = iM2612e;
                zj7Var.f43474i += c0692sm.f32534f;
                return dc9Var;
            case pv6.STRING_FIELD_NUMBER /* 5 */:
                long j5 = this.f34844j;
                C0951zm c0951zm = (C0951zm) obj2;
                md2 md2Var2 = (md2) obj;
                float fMo10983b = ((yw2) obj4).mo10983b();
                float fMax = (Math.max(Math.min(1.0f, fMo10983b) - 0.4f, 0.0f) * 5.0f) / 3.0f;
                float fM7751j = nv4.m7751j(Math.abs(fMo10983b) - 1.0f, 0.0f, 2.0f);
                float fPow = (((0.4f * fMax) - 0.25f) + (fM7751j - (((float) Math.pow(fM7751j, 2.0d)) / 4.0f))) * 0.5f;
                float f6 = fPow * 360.0f;
                float f7 = ((0.8f * fMax) + fPow) * 360.0f;
                s00 s00Var = new s00(fPow, f6, f7, Math.min(1.0f, fMax));
                float fFloatValue = ((Number) ((jg8) obj3).getValue()).floatValue();
                long jMo7154K0 = md2Var2.mo7154K0();
                oa1 oa1VarMo194y0 = md2Var2.mo194y0();
                long jM7889E = oa1VarMo194y0.m7889E();
                oa1VarMo194y0.m7923v().mo9341i();
                try {
                    ((ct7) oa1VarMo194y0.f25076j).m2127t(fPow, jMo7154K0);
                    float fMo859r1 = (md2Var2.mo859r0(2.5f) / 2.0f) + md2Var2.mo859r0(5.5f);
                    long jM10396v = tt4.m10396v(md2Var2.mo7155h());
                    int i10 = (int) (jM10396v >> 32);
                    int i11 = (int) (jM10396v & 4294967295L);
                    uj7 uj7Var2 = new uj7(Float.intBitsToFloat(i10) - fMo859r1, Float.intBitsToFloat(i11) - fMo859r1, Float.intBitsToFloat(i10) + fMo859r1, Float.intBitsToFloat(i11) + fMo859r1);
                    md2.m7143Q(md2Var2, j5, f6, f7 - f6, uj7Var2.m10734h(), uj7Var2.m10733g(), fFloatValue, new vl8(md2Var2.mo859r0(2.5f), 0.0f, 0, 0, null, 26), 768);
                    ac7.m233b(md2Var2, c0951zm, uj7Var2, j5, fFloatValue, s00Var);
                    return dc9Var;
                } finally {
                    ov6.m8194v(oa1VarMo194y0, jM7889E);
                }
            default:
                List list2 = (List) obj3;
                u41 u41Var = (u41) obj;
                u41Var.getClass();
                long jMo4499h = u41Var.f35073i.mo4499h();
                List list3 = (List) ((w73) obj4).mo240b();
                ((Number) ((w73) obj2).mo240b()).floatValue();
                return u41Var.m10604c(new oe8(m15.m7057r(jMo4499h, this.f34844j, list3, list2), (byte) 0));
        }
    }

    public /* synthetic */ ty0(long j, Object obj, Object obj2, Object obj3, byte b) {
        this.f34843i = b;
        this.f34844j = j;
        this.f34845k = obj;
        this.f34846l = obj2;
        this.f34847m = obj3;
    }

    public /* synthetic */ ty0(pv3 pv3Var, long j, y73 y73Var, w73 w73Var) {
        this.f34843i = (byte) 2;
        this.f34845k = pv3Var;
        this.f34844j = j;
        this.f34846l = y73Var;
        this.f34847m = w73Var;
    }

    public /* synthetic */ ty0(Object obj, Object obj2, long j, Object obj3, byte b) {
        this.f34843i = b;
        this.f34845k = obj;
        this.f34846l = obj2;
        this.f34844j = j;
        this.f34847m = obj3;
    }
}
