package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ax5 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public boolean f1807m;

    /* JADX INFO: renamed from: n */
    public /* synthetic */ Object f1808n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ dx5 f1809o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ int f1810p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ float f1811q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ InterfaceC0181et f1812r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ax5(dx5 dx5Var, int i, float f, InterfaceC0181et interfaceC0181et, nn1 nn1Var) {
        super(2, nn1Var);
        this.f1809o = dx5Var;
        this.f1810p = i;
        this.f1811q = f;
        this.f1812r = interfaceC0181et;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        return ((ax5) mo6u((nn1) obj2, (iy7) obj)).mo7w(dc9.f5870a);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        ax5 ax5Var = new ax5(this.f1809o, this.f1810p, this.f1811q, this.f1812r, nn1Var);
        ax5Var.f1808n = obj;
        return ax5Var;
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        int i;
        boolean z = this.f1807m;
        dc9 dc9Var = dc9.f5870a;
        if (z) {
            if (z) {
                yy4.m12769w(obj);
                return dc9Var;
            }
            fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        yy4.m12769w(obj);
        iy7 iy7Var = (iy7) this.f1808n;
        dx5 dx5Var = this.f1809o;
        ti4 ti4Var = new ti4(iy7Var, dx5Var, (byte) 1);
        this.f1807m = true;
        ex5 ex5Var = fx5.f10190a;
        int i2 = this.f1810p;
        dx5Var.f6853q.m4728i(dx5Var.m2598j(new Integer(i2).intValue()));
        boolean z2 = i2 > dx5Var.f6841e;
        int iM10317e = ti4Var.m10317e();
        int i3 = dx5Var.f6841e;
        int i4 = (iM10317e - i3) + 1;
        if (!z2 ? i2 < i3 : i2 > ti4Var.m10317e()) {
            if (Math.abs(i2 - dx5Var.f6841e) >= 3) {
                if (z2) {
                    i = i2 - i4;
                    int i5 = dx5Var.f6841e;
                    if (i < i5) {
                        i = i5;
                    }
                } else {
                    int i6 = i4 + i2;
                    i = dx5Var.f6841e;
                    if (i6 <= i) {
                        i = i6;
                    }
                }
                ti4Var.m10318f(i, 0);
            }
        }
        Object objM2032o = cp4.m2032o(0.0f, ti4Var.m10314b(i2) + this.f1811q, this.f1812r, new iw3((Object) new zj7(), (Object) ti4Var, (byte) 13), this, 4);
        ap1 ap1Var = ap1.f1423i;
        if (objM2032o != ap1Var) {
            objM2032o = dc9Var;
        }
        return objM2032o == ap1Var ? ap1Var : dc9Var;
    }
}
