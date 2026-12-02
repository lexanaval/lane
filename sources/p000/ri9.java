package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ri9 implements ni9 {

    /* JADX INFO: renamed from: i */
    public final be5 f30612i;

    /* JADX INFO: renamed from: j */
    public final ce5 f30613j;

    /* JADX INFO: renamed from: k */
    public final int f30614k;

    /* JADX INFO: renamed from: l */
    public final bf2 f30615l;

    /* JADX INFO: renamed from: m */
    public int[] f30616m = mi9.f22297a;

    /* JADX INFO: renamed from: n */
    public float[] f30617n;

    /* JADX INFO: renamed from: o */
    public AbstractC0476mt f30618o;

    /* JADX INFO: renamed from: p */
    public AbstractC0476mt f30619p;

    /* JADX INFO: renamed from: q */
    public AbstractC0476mt f30620q;

    /* JADX INFO: renamed from: r */
    public AbstractC0476mt f30621r;

    /* JADX INFO: renamed from: s */
    public float[] f30622s;

    /* JADX INFO: renamed from: t */
    public float[] f30623t;

    /* JADX INFO: renamed from: u */
    public vk1 f30624u;

    public ri9(be5 be5Var, ce5 ce5Var, int i, bf2 bf2Var) {
        this.f30612i = be5Var;
        this.f30613j = ce5Var;
        this.f30614k = i;
        this.f30615l = bf2Var;
        float[] fArr = mi9.f22298b;
        this.f30617n = fArr;
        this.f30622s = fArr;
        this.f30623t = fArr;
        this.f30624u = mi9.f22299c;
    }

    /* JADX INFO: renamed from: b */
    public final int m9294b(int i) {
        int i2;
        be5 be5Var = this.f30612i;
        int i3 = be5Var.f2555b;
        int i4 = 0;
        if (i3 <= 0) {
            fr2.m3616o("");
            return 0;
        }
        int i5 = i3 - 1;
        while (true) {
            if (i4 <= i5) {
                i2 = (i4 + i5) >>> 1;
                int i6 = be5Var.f2554a[i2];
                if (i6 >= i) {
                    if (i6 <= i) {
                        break;
                    }
                    i5 = i2 - 1;
                } else {
                    i4 = i2 + 1;
                }
            } else {
                i2 = -(i4 + 1);
                break;
            }
        }
        return i2 < -1 ? -(i2 + 2) : i2;
    }

    /* JADX INFO: renamed from: c */
    public final float m9295c(int i, int i2, boolean z) {
        ze2 ze2Var;
        float f;
        be5 be5Var = this.f30612i;
        if (i >= be5Var.f2555b - 1) {
            f = i2;
        } else {
            int iM1124c = be5Var.m1124c(i);
            int iM1124c2 = be5Var.m1124c(i + 1);
            if (i2 != iM1124c) {
                int i3 = iM1124c2 - iM1124c;
                qi9 qi9Var = (qi9) this.f30613j.m7396b(iM1124c);
                if (qi9Var == null || (ze2Var = qi9Var.f28875b) == null) {
                    ze2Var = this.f30615l;
                }
                float f2 = i3;
                float fMo1146a = ze2Var.mo1146a((i2 - iM1124c) / f2);
                return z ? fMo1146a : ((f2 * fMo1146a) + iM1124c) / 1000.0f;
            }
            f = iM1124c;
        }
        return f / 1000.0f;
    }

    /* JADX INFO: renamed from: e */
    public final void m9296e(AbstractC0476mt abstractC0476mt, AbstractC0476mt abstractC0476mt2, AbstractC0476mt abstractC0476mt3) {
        float[] fArr;
        boolean z = this.f30624u != mi9.f22299c;
        AbstractC0476mt abstractC0476mt4 = this.f30618o;
        ce5 ce5Var = this.f30613j;
        be5 be5Var = this.f30612i;
        if (abstractC0476mt4 == null) {
            this.f30618o = abstractC0476mt.mo5843c();
            this.f30619p = abstractC0476mt3.mo5843c();
            int i = be5Var.f2555b;
            float[] fArr2 = new float[i];
            for (int i2 = 0; i2 < i; i2++) {
                fArr2[i2] = be5Var.m1124c(i2) / 1000.0f;
            }
            this.f30617n = fArr2;
            int i3 = be5Var.f2555b;
            int[] iArr = new int[i3];
            for (int i4 = 0; i4 < i3; i4++) {
                iArr[i4] = 0;
            }
            this.f30616m = iArr;
        }
        if (z) {
            if (this.f30624u != mi9.f22299c && z14.m12812k(this.f30620q, abstractC0476mt) && z14.m12812k(this.f30621r, abstractC0476mt2)) {
                return;
            }
            this.f30620q = abstractC0476mt;
            this.f30621r = abstractC0476mt2;
            int iMo5842b = abstractC0476mt.mo5842b() + (abstractC0476mt.mo5842b() % 2);
            this.f30622s = new float[iMo5842b];
            this.f30623t = new float[iMo5842b];
            int i5 = be5Var.f2555b;
            float[][] fArr3 = new float[i5][];
            for (int i6 = 0; i6 < i5; i6++) {
                int iM1124c = be5Var.m1124c(i6);
                qi9 qi9Var = (qi9) ce5Var.m7396b(iM1124c);
                if (iM1124c == 0 && qi9Var == null) {
                    fArr = new float[iMo5842b];
                    for (int i7 = 0; i7 < iMo5842b; i7++) {
                        fArr[i7] = abstractC0476mt.mo4703a(i7);
                    }
                } else if (iM1124c == this.f30614k && qi9Var == null) {
                    fArr = new float[iMo5842b];
                    for (int i8 = 0; i8 < iMo5842b; i8++) {
                        fArr[i8] = abstractC0476mt2.mo4703a(i8);
                    }
                } else {
                    qi9Var.getClass();
                    AbstractC0476mt abstractC0476mt5 = qi9Var.f28874a;
                    float[] fArr4 = new float[iMo5842b];
                    for (int i9 = 0; i9 < iMo5842b; i9++) {
                        fArr4[i9] = abstractC0476mt5.mo4703a(i9);
                    }
                    fArr = fArr4;
                }
                fArr3[i6] = fArr;
            }
            this.f30624u = new vk1(this.f30616m, this.f30617n, fArr3);
        }
    }

    @Override // p000.li9
    /* JADX INFO: renamed from: h */
    public final AbstractC0476mt mo1729h(long j, AbstractC0476mt abstractC0476mt, AbstractC0476mt abstractC0476mt2, AbstractC0476mt abstractC0476mt3) {
        long j2 = j / 1000000;
        int[] iArr = mi9.f22297a;
        long j3 = this.f30614k;
        if (j2 < 0) {
            j2 = 0;
        }
        long j4 = j2 > j3 ? j3 : j2;
        if (j4 < 0) {
            return abstractC0476mt3;
        }
        m9296e(abstractC0476mt, abstractC0476mt2, abstractC0476mt3);
        AbstractC0476mt abstractC0476mt4 = this.f30619p;
        abstractC0476mt4.getClass();
        int i = 0;
        if (this.f30624u != mi9.f22299c) {
            int i2 = (int) j4;
            float fM9295c = m9295c(m9294b(i2), i2, false);
            float[] fArr = this.f30623t;
            C0742tz[][] c0742tzArr = (C0742tz[][]) this.f30624u.f37208i;
            float f = c0742tzArr[0][0].f34874a;
            float f2 = c0742tzArr[c0742tzArr.length - 1][0].f34875b;
            if (fM9295c < f) {
                fM9295c = f;
            }
            if (fM9295c <= f2) {
                f2 = fM9295c;
            }
            int length = fArr.length;
            boolean z = false;
            for (C0742tz[] c0742tzArr2 : c0742tzArr) {
                int i3 = 0;
                int i4 = 0;
                while (i3 < length - 1) {
                    C0742tz c0742tz = c0742tzArr2[i4];
                    if (f2 <= c0742tz.f34875b) {
                        if (c0742tz.f34889p) {
                            fArr[i3] = c0742tz.f34890q;
                            fArr[i3 + 1] = c0742tz.f34891r;
                        } else {
                            c0742tz.m10592c(f2);
                            fArr[i3] = c0742tz.m10590a();
                            fArr[i3 + 1] = c0742tz.m10591b();
                        }
                        z = true;
                    }
                    i3 += 2;
                    i4++;
                }
                if (z) {
                    break;
                }
            }
            int length2 = fArr.length;
            while (i < length2) {
                abstractC0476mt4.mo4705e(i, fArr[i]);
                i++;
            }
        } else {
            AbstractC0476mt abstractC0476mtMo1730u = mo1730u((j4 - 1) * 1000000, abstractC0476mt, abstractC0476mt2, abstractC0476mt3);
            AbstractC0476mt abstractC0476mtMo1730u2 = mo1730u(j4 * 1000000, abstractC0476mt, abstractC0476mt2, abstractC0476mt3);
            int iMo5842b = abstractC0476mtMo1730u.mo5842b();
            while (i < iMo5842b) {
                abstractC0476mt4.mo4705e(i, (abstractC0476mtMo1730u.mo4703a(i) - abstractC0476mtMo1730u2.mo4703a(i)) * 1000.0f);
                i++;
            }
        }
        return abstractC0476mt4;
    }

    @Override // p000.ni9
    /* JADX INFO: renamed from: r */
    public final int mo7583r() {
        return 0;
    }

    @Override // p000.ni9
    /* JADX INFO: renamed from: t */
    public final int mo7584t() {
        return this.f30614k;
    }

    @Override // p000.li9
    /* JADX INFO: renamed from: u */
    public final AbstractC0476mt mo1730u(long j, AbstractC0476mt abstractC0476mt, AbstractC0476mt abstractC0476mt2, AbstractC0476mt abstractC0476mt3) {
        AbstractC0476mt abstractC0476mt4;
        AbstractC0476mt abstractC0476mt5;
        AbstractC0476mt abstractC0476mt6 = abstractC0476mt;
        long j2 = j / 1000000;
        int[] iArr = mi9.f22297a;
        int i = this.f30614k;
        long j3 = i;
        if (j2 < 0) {
            j2 = 0;
        }
        if (j2 <= j3) {
            j3 = j2;
        }
        int i2 = (int) j3;
        ce5 ce5Var = this.f30613j;
        qi9 qi9Var = (qi9) ce5Var.m7396b(i2);
        if (qi9Var != null) {
            return qi9Var.f28874a;
        }
        if (i2 >= i) {
            return abstractC0476mt2;
        }
        if (i2 <= 0) {
            return abstractC0476mt6;
        }
        m9296e(abstractC0476mt6, abstractC0476mt2, abstractC0476mt3);
        AbstractC0476mt abstractC0476mt7 = this.f30618o;
        abstractC0476mt7.getClass();
        int i3 = 0;
        if (this.f30624u != mi9.f22299c) {
            float fM9295c = m9295c(m9294b(i2), i2, false);
            float[] fArr = this.f30622s;
            C0742tz[][] c0742tzArr = (C0742tz[][]) this.f30624u.f37208i;
            int length = c0742tzArr.length - 1;
            float f = c0742tzArr[0][0].f34874a;
            float f2 = c0742tzArr[length][0].f34875b;
            int length2 = fArr.length;
            if (fM9295c >= f && fM9295c <= f2) {
                int length3 = c0742tzArr.length;
                int i4 = 0;
                boolean z = false;
                while (i4 < length3) {
                    int i5 = i3;
                    int i6 = i5;
                    while (i5 < length2 - 1) {
                        C0742tz c0742tz = c0742tzArr[i4][i6];
                        if (fM9295c <= c0742tz.f34875b) {
                            if (c0742tz.f34889p) {
                                float f3 = c0742tz.f34874a;
                                float f4 = c0742tz.f34884k;
                                float f5 = c0742tz.f34876c;
                                fArr[i5] = ov6.m8174b(c0742tz.f34878e, f5, (fM9295c - f3) * f4, f5);
                                float f6 = c0742tz.f34877d;
                                fArr[i5 + 1] = ov6.m8174b(c0742tz.f34879f, f6, (fM9295c - f3) * f4, f6);
                            } else {
                                c0742tz.m10592c(fM9295c);
                                fArr[i5] = (c0742tz.f34887n * c0742tz.f34881h) + c0742tz.f34890q;
                                fArr[i5 + 1] = (c0742tz.f34888o * c0742tz.f34882i) + c0742tz.f34891r;
                            }
                            z = true;
                        }
                        i5 += 2;
                        i6++;
                    }
                    if (z) {
                        break;
                    }
                    i4++;
                    i3 = 0;
                }
            } else {
                if (fM9295c > f2) {
                    f = f2;
                } else {
                    length = 0;
                }
                float f7 = fM9295c - f;
                int i7 = 0;
                int i8 = 0;
                while (i7 < length2 - 1) {
                    C0742tz c0742tz2 = c0742tzArr[length][i8];
                    boolean z2 = c0742tz2.f34889p;
                    float f8 = c0742tz2.f34891r;
                    float f9 = c0742tz2.f34890q;
                    if (z2) {
                        float f10 = c0742tz2.f34874a;
                        float f11 = c0742tz2.f34884k;
                        float f12 = c0742tz2.f34876c;
                        fArr[i7] = (f9 * f7) + ov6.m8174b(c0742tz2.f34878e, f12, (f - f10) * f11, f12);
                        float f13 = (f - f10) * f11;
                        float f14 = c0742tz2.f34877d;
                        fArr[i7 + 1] = (f8 * f7) + ov6.m8174b(c0742tz2.f34879f, f14, f13, f14);
                    } else {
                        c0742tz2.m10592c(f);
                        fArr[i7] = (c0742tz2.m10590a() * f7) + (c0742tz2.f34887n * c0742tz2.f34881h) + f9;
                        fArr[i7 + 1] = (c0742tz2.m10591b() * f7) + (c0742tz2.f34888o * c0742tz2.f34882i) + f8;
                    }
                    i7 += 2;
                    i8++;
                    c0742tzArr = c0742tzArr;
                }
            }
            int length4 = fArr.length;
            for (int i9 = 0; i9 < length4; i9++) {
                abstractC0476mt7.mo4705e(i9, fArr[i9]);
            }
        } else {
            int iM9294b = m9294b(i2);
            float fM9295c2 = m9295c(iM9294b, i2, true);
            be5 be5Var = this.f30612i;
            qi9 qi9Var2 = (qi9) ce5Var.m7396b(be5Var.m1124c(iM9294b));
            if (qi9Var2 != null && (abstractC0476mt5 = qi9Var2.f28874a) != null) {
                abstractC0476mt6 = abstractC0476mt5;
            }
            qi9 qi9Var3 = (qi9) ce5Var.m7396b(be5Var.m1124c(iM9294b + 1));
            if (qi9Var3 == null || (abstractC0476mt4 = qi9Var3.f28874a) == null) {
                abstractC0476mt4 = abstractC0476mt2;
            }
            int iMo5842b = abstractC0476mt7.mo5842b();
            for (int i10 = 0; i10 < iMo5842b; i10++) {
                abstractC0476mt7.mo4705e(i10, (abstractC0476mt4.mo4703a(i10) * fM9295c2) + ((1.0f - fM9295c2) * abstractC0476mt6.mo4703a(i10)));
            }
        }
        return abstractC0476mt7;
    }
}
