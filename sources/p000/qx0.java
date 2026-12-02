package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class qx0 implements sz1 {

    /* JADX INFO: renamed from: a */
    public final jr3 f29498a;

    /* JADX INFO: renamed from: b */
    public final yu5 f29499b;

    /* JADX INFO: renamed from: c */
    public final t38 f29500c;

    /* JADX INFO: renamed from: d */
    public final is2 f29501d;

    public qx0(jr3 jr3Var, yu5 yu5Var, t38 t38Var, is2 is2Var) {
        this.f29498a = jr3Var;
        this.f29499b = yu5Var;
        this.f29500c = t38Var;
        this.f29501d = is2Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p000.sz1
    /* JADX INFO: renamed from: a */
    public final Object mo8341a(nn1 nn1Var) throws Throwable {
        px0 px0Var;
        t38 t38Var;
        Throwable th;
        t38 t38Var2;
        if (nn1Var instanceof px0) {
            px0Var = (px0) nn1Var;
            int i = px0Var.f28042o;
            if ((i & Integer.MIN_VALUE) != 0) {
                px0Var.f28042o = i - Integer.MIN_VALUE;
            } else {
                px0Var = new px0(this, (pn1) nn1Var);
            }
        } else {
            px0Var = new px0(this, (pn1) nn1Var);
        }
        Object obj = px0Var.f28040m;
        int i2 = px0Var.f28042o;
        ap1 ap1Var = ap1.f1423i;
        try {
            if (i2 == 0) {
                yy4.m12769w(obj);
                t38Var = this.f29500c;
                px0Var.f28039l = t38Var;
                px0Var.f28042o = 1;
                if (t38Var.m9574a(px0Var) != ap1Var) {
                }
                return ap1Var;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                t38Var2 = px0Var.f28039l;
                try {
                    yy4.m12769w(obj);
                    mz1 mz1Var = (mz1) obj;
                    t38Var2.m9576c();
                    return mz1Var;
                } catch (Throwable th2) {
                    th = th2;
                    t38Var2.m9576c();
                    throw th;
                }
            }
            t38 t38Var3 = px0Var.f28039l;
            yy4.m12769w(obj);
            t38Var = t38Var3;
            C0083c6 c0083c6 = new C0083c6(this, (byte) 15);
            px0Var.f28039l = t38Var;
            px0Var.f28042o = 2;
            Object objM11841J = C0860x5.m11841J(c0083c6, px0Var);
            if (objM11841J != ap1Var) {
                t38 t38Var4 = t38Var;
                obj = objM11841J;
                t38Var2 = t38Var4;
                mz1 mz1Var2 = (mz1) obj;
                t38Var2.m9576c();
                return mz1Var2;
            }
            return ap1Var;
        } catch (Throwable th3) {
            t38 t38Var5 = t38Var;
            th = th3;
            t38Var2 = t38Var5;
            t38Var2.m9576c();
            throw th;
        }
    }
}
