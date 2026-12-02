package p000;

import android.graphics.Bitmap;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class di9 extends xh9 {

    /* JADX INFO: renamed from: b */
    public final rd3 f6223b;

    /* JADX INFO: renamed from: c */
    public String f6224c;

    /* JADX INFO: renamed from: d */
    public boolean f6225d;

    /* JADX INFO: renamed from: e */
    public final fs0 f6226e;

    /* JADX INFO: renamed from: f */
    public w73 f6227f;

    /* JADX INFO: renamed from: g */
    public final ky5 f6228g;

    /* JADX INFO: renamed from: h */
    public yx0 f6229h;

    /* JADX INFO: renamed from: i */
    public final ky5 f6230i;

    /* JADX INFO: renamed from: j */
    public long f6231j;

    /* JADX INFO: renamed from: k */
    public float f6232k;

    /* JADX INFO: renamed from: l */
    public float f6233l;

    /* JADX INFO: renamed from: m */
    public final ci9 f6234m;

    public di9(rd3 rd3Var) {
        this.f6223b = rd3Var;
        rd3Var.f30317i = new ci9(this, (byte) 0);
        this.f6224c = "";
        this.f6225d = true;
        this.f6226e = new fs0();
        this.f6227f = new ug9((byte) 6);
        this.f6228g = i15.m4847q(null);
        this.f6230i = i15.m4847q(new ib8(0L));
        this.f6231j = 9205357640488583168L;
        this.f6232k = 1.0f;
        this.f6233l = 1.0f;
        this.f6234m = new ci9(this, (byte) 1);
    }

    @Override // p000.xh9
    /* JADX INFO: renamed from: a */
    public final void mo2409a(md2 md2Var) {
        m2410e(md2Var, 1.0f, null);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0040  */
    /* JADX WARN: Code duplicated, block: B:31:0x0061 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:32:0x0063  */
    /* JADX WARN: Code duplicated, block: B:34:0x0071  */
    /* JADX WARN: Code duplicated, block: B:36:0x007b  */
    /* JADX WARN: Code duplicated, block: B:47:0x0111  */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX INFO: renamed from: e */
    public final void m2410e(md2 md2Var, float f, fc1 fc1Var) {
        ?? r3;
        yx0 yx0Var;
        C0765ul c0765ulM13025d;
        char c;
        long j;
        long jM1005c;
        fc1 fc1Var2;
        int i;
        int i2;
        rd3 rd3Var = this.f6223b;
        boolean z = rd3Var.f30312d;
        ky5 ky5Var = this.f6228g;
        if (!z || rd3Var.f30313e == 16) {
            r3 = 0;
        } else {
            fc1 fc1Var3 = (fc1) ky5Var.getValue();
            int i3 = hi9.f12865a;
            if (!(fc1Var3 instanceof yx0) ? fc1Var3 == null : (i2 = ((yx0) fc1Var3).f42488c) == 5 || i2 == 3) {
                r3 = 0;
            } else if (!(fc1Var instanceof yx0) ? fc1Var == null : (i = ((yx0) fc1Var).f42488c) == 5 || i == 3) {
                r3 = 0;
            } else {
                r3 = 1;
            }
        }
        boolean z2 = this.f6225d;
        fs0 fs0Var = this.f6226e;
        if (z2 || !ib8.m4952a(this.f6231j, md2Var.mo7155h())) {
            if (r3 == 1) {
                jM1005c = rd3Var.f30313e;
                int i4 = hi9.f12865a;
                if (bc1.m1006d(jM1005c) != 1.0f) {
                    jM1005c = bc1.m1005c(1.0f, jM1005c);
                }
                yx0Var = new yx0(jM1005c, 5);
            } else {
                yx0Var = null;
            }
            this.f6229h = yx0Var;
            float fIntBitsToFloat = Float.intBitsToFloat((int) (md2Var.mo7155h() >> 32));
            ky5 ky5Var2 = this.f6230i;
            this.f6232k = fIntBitsToFloat / Float.intBitsToFloat((int) (((ib8) ky5Var2.getValue()).f14199a >> 32));
            this.f6233l = Float.intBitsToFloat((int) (md2Var.mo7155h() & 4294967295L)) / Float.intBitsToFloat((int) (((ib8) ky5Var2.getValue()).f14199a & 4294967295L));
            long jCeil = (((long) ((int) Math.ceil(Float.intBitsToFloat((int) (md2Var.mo7155h() >> 32))))) << 32) | (((long) ((int) Math.ceil(Float.intBitsToFloat((int) (md2Var.mo7155h() & 4294967295L))))) & 4294967295L);
            ce4 layoutDirection = md2Var.getLayoutDirection();
            c0765ulM13025d = (C0765ul) fs0Var.f9905c;
            C0725ti c0725tiM10713a = (C0725ti) fs0Var.f9906d;
            if (c0765ulM13025d != null || c0725tiM10713a == null) {
                c = ' ';
                j = 4294967295L;
            } else {
                int i5 = (int) (jCeil >> 32);
                Bitmap bitmap = c0765ulM13025d.f35826a;
                c = ' ';
                j = 4294967295L;
                if (i5 > bitmap.getWidth() || ((int) (jCeil & 4294967295L)) > bitmap.getHeight() || fs0Var.f9904b != r3) {
                }
                fs0Var.f9903a = jCeil;
                a71 a71Var = (a71) fs0Var.f9907e;
                z61 z61Var = a71Var.f300i;
                long jM11778O = x11.m11778O(jCeil);
                e42 e42Var = z61Var.f42957a;
                ce4 ce4Var = z61Var.f42958b;
                x61 x61Var = z61Var.f42959c;
                C0725ti c0725ti = c0725tiM10713a;
                long j2 = z61Var.f42960d;
                z61Var.f42957a = md2Var;
                z61Var.f42958b = layoutDirection;
                z61Var.f42959c = c0725ti;
                z61Var.f42960d = jM11778O;
                c0725ti.mo9341i();
                md2.m7146Y(a71Var, bc1.f2448b, 0L, 0L, 0.0f, null, null, 62);
                this.f6234m.mo37c(a71Var);
                c0725ti.mo9349q();
                z61Var.f42957a = e42Var;
                z61Var.f42958b = ce4Var;
                z61Var.f42959c = x61Var;
                z61Var.f42960d = j2;
                c0765ulM13025d.f35826a.prepareToDraw();
                this.f6225d = false;
                this.f6231j = md2Var.mo7155h();
            }
            c0765ulM13025d = zl5.m13025d((int) (jCeil >> c), (int) (jCeil & j), r3, 24);
            c0725tiM10713a = AbstractC0762ui.m10713a(c0765ulM13025d);
            fs0Var.f9905c = c0765ulM13025d;
            fs0Var.f9906d = c0725tiM10713a;
            fs0Var.f9904b = r3;
            fs0Var.f9903a = jCeil;
            a71 a71Var2 = (a71) fs0Var.f9907e;
            z61 z61Var2 = a71Var2.f300i;
            long jM11778O2 = x11.m11778O(jCeil);
            e42 e42Var2 = z61Var2.f42957a;
            ce4 ce4Var2 = z61Var2.f42958b;
            x61 x61Var2 = z61Var2.f42959c;
            C0725ti c0725ti2 = c0725tiM10713a;
            long j3 = z61Var2.f42960d;
            z61Var2.f42957a = md2Var;
            z61Var2.f42958b = layoutDirection;
            z61Var2.f42959c = c0725ti2;
            z61Var2.f42960d = jM11778O2;
            c0725ti2.mo9341i();
            md2.m7146Y(a71Var2, bc1.f2448b, 0L, 0L, 0.0f, null, null, 62);
            this.f6234m.mo37c(a71Var2);
            c0725ti2.mo9349q();
            z61Var2.f42957a = e42Var2;
            z61Var2.f42958b = ce4Var2;
            z61Var2.f42959c = x61Var2;
            z61Var2.f42960d = j3;
            c0765ulM13025d.f35826a.prepareToDraw();
            this.f6225d = false;
            this.f6231j = md2Var.mo7155h();
        } else {
            C0765ul c0765ul = (C0765ul) fs0Var.f9905c;
            if (r3 != (c0765ul != null ? c0765ul.m10743a() : 0)) {
                if (r3 == 1) {
                    jM1005c = rd3Var.f30313e;
                    int i6 = hi9.f12865a;
                    if (bc1.m1006d(jM1005c) != 1.0f) {
                        jM1005c = bc1.m1005c(1.0f, jM1005c);
                    }
                    yx0Var = new yx0(jM1005c, 5);
                } else {
                    yx0Var = null;
                }
                this.f6229h = yx0Var;
                float fIntBitsToFloat2 = Float.intBitsToFloat((int) (md2Var.mo7155h() >> 32));
                ky5 ky5Var3 = this.f6230i;
                this.f6232k = fIntBitsToFloat2 / Float.intBitsToFloat((int) (((ib8) ky5Var3.getValue()).f14199a >> 32));
                this.f6233l = Float.intBitsToFloat((int) (md2Var.mo7155h() & 4294967295L)) / Float.intBitsToFloat((int) (((ib8) ky5Var3.getValue()).f14199a & 4294967295L));
                long jCeil2 = (((long) ((int) Math.ceil(Float.intBitsToFloat((int) (md2Var.mo7155h() >> 32))))) << 32) | (((long) ((int) Math.ceil(Float.intBitsToFloat((int) (md2Var.mo7155h() & 4294967295L))))) & 4294967295L);
                ce4 layoutDirection2 = md2Var.getLayoutDirection();
                c0765ulM13025d = (C0765ul) fs0Var.f9905c;
                C0725ti c0725tiM10713a2 = (C0725ti) fs0Var.f9906d;
                if (c0765ulM13025d != null) {
                    c = ' ';
                    j = 4294967295L;
                    c0765ulM13025d = zl5.m13025d((int) (jCeil2 >> c), (int) (jCeil2 & j), r3, 24);
                    c0725tiM10713a2 = AbstractC0762ui.m10713a(c0765ulM13025d);
                    fs0Var.f9905c = c0765ulM13025d;
                    fs0Var.f9906d = c0725tiM10713a2;
                    fs0Var.f9904b = r3;
                } else {
                    c = ' ';
                    j = 4294967295L;
                    c0765ulM13025d = zl5.m13025d((int) (jCeil2 >> c), (int) (jCeil2 & j), r3, 24);
                    c0725tiM10713a2 = AbstractC0762ui.m10713a(c0765ulM13025d);
                    fs0Var.f9905c = c0765ulM13025d;
                    fs0Var.f9906d = c0725tiM10713a2;
                    fs0Var.f9904b = r3;
                }
                fs0Var.f9903a = jCeil2;
                a71 a71Var3 = (a71) fs0Var.f9907e;
                z61 z61Var3 = a71Var3.f300i;
                long jM11778O3 = x11.m11778O(jCeil2);
                e42 e42Var3 = z61Var3.f42957a;
                ce4 ce4Var3 = z61Var3.f42958b;
                x61 x61Var3 = z61Var3.f42959c;
                C0725ti c0725ti3 = c0725tiM10713a2;
                long j4 = z61Var3.f42960d;
                z61Var3.f42957a = md2Var;
                z61Var3.f42958b = layoutDirection2;
                z61Var3.f42959c = c0725ti3;
                z61Var3.f42960d = jM11778O3;
                c0725ti3.mo9341i();
                md2.m7146Y(a71Var3, bc1.f2448b, 0L, 0L, 0.0f, null, null, 62);
                this.f6234m.mo37c(a71Var3);
                c0725ti3.mo9349q();
                z61Var3.f42957a = e42Var3;
                z61Var3.f42958b = ce4Var3;
                z61Var3.f42959c = x61Var3;
                z61Var3.f42960d = j4;
                c0765ulM13025d.f35826a.prepareToDraw();
                this.f6225d = false;
                this.f6231j = md2Var.mo7155h();
            }
        }
        if (fc1Var != null) {
            fc1Var2 = fc1Var;
        } else {
            fc1Var2 = ((fc1) ky5Var.getValue()) != null ? (fc1) ky5Var.getValue() : this.f6229h;
        }
        C0765ul c0765ul2 = (C0765ul) fs0Var.f9905c;
        if (c0765ul2 == null) {
            sy3.m9965b("drawCachedImage must be invoked first before attempting to draw the result into another destination");
        }
        md2.m7152n0(md2Var, c0765ul2, 0L, fs0Var.f9903a, 0L, 0L, f, fc1Var2, 0, 858);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Params: \tname: ");
        sb.append(this.f6224c);
        sb.append("\n\tviewportWidth: ");
        ky5 ky5Var = this.f6230i;
        sb.append(Float.intBitsToFloat((int) (((ib8) ky5Var.getValue()).f14199a >> 32)));
        sb.append("\n\tviewportHeight: ");
        sb.append(Float.intBitsToFloat((int) (((ib8) ky5Var.getValue()).f14199a & 4294967295L)));
        sb.append("\n");
        return sb.toString();
    }
}
