package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class wo3 implements y38 {

    /* JADX INFO: renamed from: a */
    public final int f39040a;

    /* JADX INFO: renamed from: b */
    public final km3 f39041b;

    /* JADX INFO: renamed from: c */
    public int f39042c;

    /* JADX INFO: renamed from: d */
    public nm3 f39043d;

    public wo3(int i, km3 km3Var) {
        this.f39040a = i;
        this.f39041b = km3Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p000.y38
    /* JADX INFO: renamed from: a */
    public final Object mo11610a(ho3 ho3Var, pn1 pn1Var) {
        vo3 vo3Var;
        if (pn1Var instanceof vo3) {
            vo3Var = (vo3) pn1Var;
            int i = vo3Var.f37358n;
            if ((i & Integer.MIN_VALUE) != 0) {
                vo3Var.f37358n = i - Integer.MIN_VALUE;
            } else {
                vo3Var = new vo3(this, pn1Var);
            }
        } else {
            vo3Var = new vo3(this, pn1Var);
        }
        Object objM93a = vo3Var.f37356l;
        int i2 = vo3Var.f37358n;
        if (i2 == 0) {
            yy4.m12769w(objM93a);
            nm3 nm3Var = this.f39043d;
            if (nm3Var != null) {
                iz1.m5366m(nm3Var, null);
            }
            int i3 = this.f39042c;
            int i4 = this.f39040a;
            if (i3 >= i4) {
                throw new ia1(tc5.m10168k(i4, "Max send count ", " exceeded. Consider increasing the property maxSendCount if more is required."), (byte) 6);
            }
            this.f39042c = i3 + 1;
            bo3 bo3Var = this.f39041b.f18269n;
            Object obj = ho3Var.f13111d;
            vo3Var.f37358n = 1;
            objM93a = bo3Var.m93a(ho3Var, obj, vo3Var);
            ap1 ap1Var = ap1.f1423i;
            if (objM93a == ap1Var) {
                return ap1Var;
            }
        } else {
            if (i2 != 1) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            yy4.m12769w(objM93a);
        }
        nm3 nm3Var2 = objM93a instanceof nm3 ? (nm3) objM93a : null;
        if (nm3Var2 != null) {
            this.f39043d = nm3Var2;
            return nm3Var2;
        }
        fr2.m3619r(ov6.m8186n(objM93a, "Failed to execute send pipeline. Expected [HttpClientCall], but received "));
        return null;
    }
}
