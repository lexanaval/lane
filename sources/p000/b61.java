package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class b61 extends w71 {

    /* JADX INFO: renamed from: l */
    public final m83 f2165l;

    /* JADX INFO: renamed from: m */
    public final m83 f2166m;

    public b61(m83 m83Var, qo1 qo1Var, int i, v01 v01Var) {
        super(qo1Var, i, v01Var);
        this.f2165l = m83Var;
        this.f2166m = m83Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p000.w71
    /* JADX INFO: renamed from: d */
    public final Object mo921d(y47 y47Var, nn1 nn1Var) {
        a61 a61Var;
        if (nn1Var instanceof a61) {
            a61Var = (a61) nn1Var;
            int i = a61Var.f230o;
            if ((i & Integer.MIN_VALUE) != 0) {
                a61Var.f230o = i - Integer.MIN_VALUE;
            } else {
                a61Var = new a61(this, (pn1) nn1Var);
            }
        } else {
            a61Var = new a61(this, (pn1) nn1Var);
        }
        Object obj = a61Var.f228m;
        int i2 = a61Var.f230o;
        dc9 dc9Var = dc9.f5870a;
        if (i2 == 0) {
            yy4.m12769w(obj);
            a61Var.f227l = y47Var;
            a61Var.f230o = 1;
            Object objMo5o = this.f2165l.mo5o(y47Var, a61Var);
            ap1 ap1Var = ap1.f1423i;
            if (objMo5o != ap1Var) {
                objMo5o = dc9Var;
            }
            if (objMo5o == ap1Var) {
                return ap1Var;
            }
        } else {
            if (i2 != 1) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            y47Var = a61Var.f227l;
            yy4.m12769w(obj);
        }
        if (y47Var.f41303m.m3274z()) {
            return dc9Var;
        }
        fr2.m3619r("'awaitClose { yourCallbackOrListener.cancel() }' should be used in the end of callbackFlow block.\nOtherwise, a callback/listener may leak in case of external cancellation.\nSee callbackFlow API documentation for the details.");
        return null;
    }

    @Override // p000.w71
    /* JADX INFO: renamed from: e */
    public final w71 mo922e(qo1 qo1Var, int i, v01 v01Var) {
        return new b61(this.f2166m, qo1Var, i, v01Var);
    }

    @Override // p000.w71
    public final String toString() {
        return "block[" + this.f2165l + "] -> " + super.toString();
    }
}
