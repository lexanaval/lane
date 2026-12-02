package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class jk3 {

    /* JADX INFO: renamed from: a */
    public int f16346a;

    /* JADX INFO: renamed from: b */
    public float f16347b;

    /* JADX INFO: renamed from: c */
    public final Object f16348c;

    public jk3(qw8 qw8Var) {
        this.f16348c = qw8Var;
        this.f16346a = -1;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001e  */
    /* JADX INFO: renamed from: a */
    public final float m5721a(int i, boolean z, boolean z2, boolean z3) {
        boolean z4;
        qw8 qw8Var = (qw8) this.f16348c;
        int i2 = 1;
        if (z) {
            int iM738B = b04.m738B(qw8Var.f29478f, i, z);
            int lineStart = qw8Var.f29478f.getLineStart(iM738B);
            int iM9001f = qw8Var.m9001f(iM738B);
            if (i == lineStart || i == iM9001f) {
                z4 = true;
            } else {
                z4 = false;
            }
        } else {
            z4 = false;
        }
        int i3 = i << 2;
        if (!z3) {
            i2 = z4 ? 2 : 3;
        } else if (z4) {
            i2 = 0;
        }
        int i4 = i3 + i2;
        if (this.f16346a == i4) {
            return this.f16347b;
        }
        float fM9005j = z3 ? qw8Var.m9005j(i, z) : qw8Var.m9006k(i, z);
        if (z2) {
            this.f16346a = i4;
            this.f16347b = fM9005j;
        }
        return fM9005j;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: b */
    public final Object m5722b(float f, pn1 pn1Var) {
        ul7 ul7Var;
        if (pn1Var instanceof ul7) {
            ul7Var = (ul7) pn1Var;
            int i = ul7Var.f35869n;
            if ((i & Integer.MIN_VALUE) != 0) {
                ul7Var.f35869n = i - Integer.MIN_VALUE;
            } else {
                ul7Var = new ul7(this, pn1Var);
            }
        } else {
            ul7Var = new ul7(this, pn1Var);
        }
        Object objMo5o = ul7Var.f35867l;
        int i2 = ul7Var.f35869n;
        if (i2 == 0) {
            yy4.m12769w(objMo5o);
            ii1 ii1Var = (ii1) this.f16348c;
            Float f2 = new Float(f);
            ul7Var.f35869n = 1;
            objMo5o = ii1Var.mo5o(f2, ul7Var);
            ap1 ap1Var = ap1.f1423i;
            if (objMo5o == ap1Var) {
                return ap1Var;
            }
        } else {
            if (i2 != 1) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            yy4.m12769w(objMo5o);
        }
        this.f16347b += ((Number) objMo5o).floatValue();
        return dc9.f5870a;
    }

    public jk3(int i, ii1 ii1Var) {
        this.f16346a = i;
        this.f16348c = ii1Var;
    }
}
