package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class cb7 {

    /* JADX INFO: renamed from: a */
    public final ij4 f4046a;

    public cb7(w73 w73Var) {
        this.f4046a = new ij4(w73Var);
    }

    /* JADX INFO: renamed from: a */
    public fb7 mo1659a(Object obj) {
        return new fb7(this, obj, obj == null, null, null, true);
    }

    /* JADX INFO: renamed from: b */
    public ai9 mo1660b() {
        return this.f4046a;
    }

    /* JADX INFO: renamed from: c */
    public final fb7 m1661c(y73 y73Var) {
        return new fb7(this, null, false, null, y73Var, false);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0041 A[PHI: r4
  0x0041: PHI (r4v2 ai9) = (r4v6 ai9), (r4v7 ai9) binds: [B:21:0x003f, B:16:0x0032] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX INFO: renamed from: d */
    public final ai9 m1662d(fb7 fb7Var, ai9 ai9Var) {
        ai9 ai9Var2;
        ai9 ai9Var3 = null;
        ai9Var3 = null;
        ai9Var3 = null;
        ai9Var3 = null;
        ai9Var3 = null;
        ai9Var3 = null;
        if (ai9Var instanceof xe2) {
            if (fb7Var.f9173e) {
                xe2 xe2Var = (xe2) ai9Var;
                xe2Var.f40180a.setValue(fb7Var.m3383a());
                ai9Var3 = xe2Var;
            }
        } else if (ai9Var instanceof ah8) {
            if ((fb7Var.f9170b || fb7Var.f9174f != null) && !fb7Var.f9173e) {
                ah8 ah8Var = (ah8) ai9Var;
                boolean zM12812k = z14.m12812k(fb7Var.m3383a(), ah8Var.f814a);
                ai9Var2 = ah8Var;
                if (zM12812k) {
                    ai9Var3 = ai9Var2;
                }
            }
        } else if (ai9Var instanceof qj1) {
            y73 y73Var = fb7Var.f9172d;
            qj1 qj1Var = (qj1) ai9Var;
            y73 y73Var2 = qj1Var.f28881a;
            ai9Var2 = qj1Var;
            if (y73Var == y73Var2) {
                ai9Var3 = ai9Var2;
            }
        }
        if (ai9Var3 != null) {
            return ai9Var3;
        }
        if (!fb7Var.f9173e) {
            y73 y73Var3 = fb7Var.f9172d;
            return y73Var3 != null ? new qj1(y73Var3) : new ah8(fb7Var.m3383a());
        }
        Object obj = fb7Var.f9174f;
        zd8 zd8Var = fb7Var.f9171c;
        if (zd8Var == null) {
            zd8Var = fv7.f10100e0;
        }
        return new xe2(new ky5(obj, zd8Var));
    }
}
