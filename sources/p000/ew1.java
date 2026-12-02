package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ew1 {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ vf5 f8485a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ xj7 f8486b;

    /* JADX INFO: renamed from: c */
    public final /* synthetic */ ck7 f8487c;

    /* JADX INFO: renamed from: d */
    public final /* synthetic */ sw1 f8488d;

    public ew1(vf5 vf5Var, xj7 xj7Var, ck7 ck7Var, sw1 sw1Var) {
        this.f8485a = vf5Var;
        this.f8486b = xj7Var;
        this.f8487c = ck7Var;
        this.f8488d = sw1Var;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x00a7 A[Catch: all -> 0x00c5, TRY_LEAVE, TryCatch #2 {all -> 0x00c5, blocks: (B:19:0x004b, B:29:0x009f, B:31:0x00a7), top: B:53:0x004b }] */
    /* JADX WARN: Code duplicated, block: B:34:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:36:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: a */
    public final Object m3198a(C0349je c0349je, pn1 pn1Var) throws Throwable {
        dw1 dw1Var;
        vf5 vf5Var;
        xj7 xj7Var;
        ck7 ck7Var;
        sw1 sw1Var;
        m83 m83Var;
        vf5 vf5Var2;
        vf5 vf5Var3;
        ck7 ck7Var2;
        Object obj;
        if (pn1Var instanceof dw1) {
            dw1Var = (dw1) pn1Var;
            int i = dw1Var.f6771s;
            if ((i & Integer.MIN_VALUE) != 0) {
                dw1Var.f6771s = i - Integer.MIN_VALUE;
            } else {
                dw1Var = new dw1(this, pn1Var);
            }
        } else {
            dw1Var = new dw1(this, pn1Var);
        }
        Object obj2 = dw1Var.f6769q;
        int i2 = dw1Var.f6771s;
        ap1 ap1Var = ap1.f1423i;
        try {
            if (i2 == 0) {
                yy4.m12769w(obj2);
                dw1Var.f6764l = c0349je;
                vf5Var = this.f8485a;
                dw1Var.f6765m = vf5Var;
                xj7Var = this.f8486b;
                dw1Var.f6766n = xj7Var;
                ck7Var = this.f8487c;
                dw1Var.f6767o = ck7Var;
                sw1Var = this.f8488d;
                dw1Var.f6768p = sw1Var;
                dw1Var.f6771s = 1;
                m83Var = c0349je;
                if (vf5Var.mo11012f(dw1Var) != ap1Var) {
                }
                return ap1Var;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 3) {
                        fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    obj = dw1Var.f6766n;
                    ck7Var2 = (ck7) dw1Var.f6765m;
                    vf5Var2 = (vf5) dw1Var.f6764l;
                    try {
                        yy4.m12769w(obj2);
                        ck7Var2.f4584i = obj;
                        Object obj3 = ck7Var2.f4584i;
                        vf5Var2.mo11013g(null);
                        return obj3;
                    } catch (Throwable th) {
                        th = th;
                        vf5Var2.mo11013g(null);
                        throw th;
                    }
                }
                sw1Var = (sw1) dw1Var.f6766n;
                ck7Var2 = (ck7) dw1Var.f6765m;
                vf5Var3 = (vf5) dw1Var.f6764l;
                try {
                    yy4.m12769w(obj2);
                    if (!z14.m12812k(obj2, ck7Var2.f4584i)) {
                        dw1Var.f6764l = vf5Var3;
                        dw1Var.f6765m = ck7Var2;
                        dw1Var.f6766n = obj2;
                        dw1Var.f6771s = 3;
                        if (sw1Var.m9947i(obj2, false, dw1Var) != ap1Var) {
                            obj = obj2;
                            vf5Var2 = vf5Var3;
                            ck7Var2.f4584i = obj;
                        }
                        return ap1Var;
                    }
                    vf5Var2 = vf5Var3;
                    Object obj4 = ck7Var2.f4584i;
                    vf5Var2.mo11013g(null);
                    return obj4;
                } catch (Throwable th2) {
                    th = th2;
                    vf5Var2 = vf5Var3;
                    vf5Var2.mo11013g(null);
                    throw th;
                }
            }
            sw1Var = dw1Var.f6768p;
            ck7 ck7Var3 = dw1Var.f6767o;
            xj7Var = (xj7) dw1Var.f6766n;
            vf5 vf5Var4 = (vf5) dw1Var.f6765m;
            m83 m83Var2 = (m83) dw1Var.f6764l;
            yy4.m12769w(obj2);
            ck7Var = ck7Var3;
            m83Var = m83Var2;
            vf5Var = vf5Var4;
            if (xj7Var.f40405i) {
                throw new IllegalStateException("InitializerApi.updateData should not be called after initialization is complete.");
            }
            Object obj5 = ck7Var.f4584i;
            dw1Var.f6764l = vf5Var;
            dw1Var.f6765m = ck7Var;
            dw1Var.f6766n = sw1Var;
            dw1Var.f6767o = null;
            dw1Var.f6768p = null;
            dw1Var.f6771s = 2;
            Object objMo5o = m83Var.mo5o(obj5, dw1Var);
            if (objMo5o != ap1Var) {
                vf5Var3 = vf5Var;
                obj2 = objMo5o;
                ck7Var2 = ck7Var;
                if (!z14.m12812k(obj2, ck7Var2.f4584i)) {
                    dw1Var.f6764l = vf5Var3;
                    dw1Var.f6765m = ck7Var2;
                    dw1Var.f6766n = obj2;
                    dw1Var.f6771s = 3;
                    if (sw1Var.m9947i(obj2, false, dw1Var) != ap1Var) {
                        obj = obj2;
                        vf5Var2 = vf5Var3;
                        ck7Var2.f4584i = obj;
                    }
                } else {
                    vf5Var2 = vf5Var3;
                }
                Object obj6 = ck7Var2.f4584i;
                vf5Var2.mo11013g(null);
                return obj6;
            }
            return ap1Var;
        } catch (Throwable th3) {
            th = th3;
            vf5Var2 = vf5Var;
            vf5Var2.mo11013g(null);
            throw th;
        }
    }
}
