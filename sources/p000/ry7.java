package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ry7 implements yj5 {

    /* JADX INFO: renamed from: i */
    public final zy7 f31324i;

    /* JADX INFO: renamed from: j */
    public boolean f31325j;

    public ry7(zy7 zy7Var, boolean z) {
        this.f31324i = zy7Var;
        this.f31325j = z;
    }

    @Override // p000.yj5
    /* JADX INFO: renamed from: I */
    public final long mo589I(long j, int i, long j2) {
        if (!this.f31325j) {
            return 0L;
        }
        zy7 zy7Var = this.f31324i;
        if (zy7Var.f44106a.mo2590a()) {
            return 0L;
        }
        return zy7Var.m13174i(zy7Var.m13170e(zy7Var.f44106a.mo2594e(zy7Var.m13170e(zy7Var.m13173h(j2)))));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p000.yj5
    /* JADX INFO: renamed from: J */
    public final Object mo4127J(long j, long j2, nn1 nn1Var) throws Throwable {
        qy7 qy7Var;
        long jM11537d;
        if (nn1Var instanceof qy7) {
            qy7Var = (qy7) nn1Var;
            int i = qy7Var.f29578o;
            if ((i & Integer.MIN_VALUE) != 0) {
                qy7Var.f29578o = i - Integer.MIN_VALUE;
            } else {
                qy7Var = new qy7(this, (pn1) nn1Var);
            }
        } else {
            qy7Var = new qy7(this, (pn1) nn1Var);
        }
        Object objM13166a = qy7Var.f29576m;
        int i2 = qy7Var.f29578o;
        if (i2 == 0) {
            yy4.m12769w(objM13166a);
            jM11537d = 0;
            if (this.f31325j) {
                zy7 zy7Var = this.f31324i;
                if (!zy7Var.f44114i) {
                    qy7Var.f29575l = j2;
                    qy7Var.f29578o = 1;
                    objM13166a = zy7Var.m13166a(j2, qy7Var);
                    ap1 ap1Var = ap1.f1423i;
                    if (objM13166a == ap1Var) {
                        return ap1Var;
                    }
                }
                jM11537d = wi9.m11537d(j2, jM11537d);
            }
            return new wi9(jM11537d);
        }
        if (i2 != 1) {
            fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        j2 = qy7Var.f29575l;
        yy4.m12769w(objM13166a);
        jM11537d = ((wi9) objM13166a).f38829a;
        jM11537d = wi9.m11537d(j2, jM11537d);
        return new wi9(jM11537d);
    }
}
