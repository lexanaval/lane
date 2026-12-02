package p000;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class fd8 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public zj7 f9249m;

    /* JADX INFO: renamed from: n */
    public byte f9250n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ id8 f9251o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ float f9252p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ y73 f9253q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ iy7 f9254r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fd8(id8 id8Var, float f, y73 y73Var, iy7 iy7Var, nn1 nn1Var) {
        super(2, nn1Var);
        this.f9251o = id8Var;
        this.f9252p = f;
        this.f9253q = y73Var;
        this.f9254r = iy7Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        return ((fd8) mo6u((nn1) obj2, (zo1) obj)).mo7w(dc9.f5870a);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        return new fd8(this.f9251o, this.f9252p, this.f9253q, this.f9254r, nn1Var);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        zj7 zj7Var;
        Object objM5041d;
        id8 id8Var = this.f9251o;
        ld8 ld8Var = id8Var.f14405a;
        byte b = this.f9250n;
        y73 y73Var = this.f9253q;
        ap1 ap1Var = ap1.f1423i;
        if (b == 0) {
            yy4.m12769w(obj);
            kz1 kz1Var = id8Var.f14406b;
            float f = this.f9252p;
            float fMo2248a = ld8Var.mo2248a(f, dz0.m2633M(kz1Var, 0.0f, f));
            if (Float.isNaN(fMo2248a)) {
                vy3.m11159c("calculateApproachOffset returned NaN. Please use a valid value.");
            }
            zj7Var = new zj7();
            float fSignum = Math.signum(f) * Math.abs(fMo2248a);
            zj7Var.f43474i = fSignum;
            y73Var.mo37c(new Float(fSignum));
            float f2 = zj7Var.f43474i;
            ed8 ed8Var = new ed8(zj7Var, y73Var, (byte) 0);
            this.f9249m = zj7Var;
            this.f9250n = (byte) 1;
            objM5041d = id8Var.m5041d(this.f9254r, f2, this.f9252p, ed8Var, this);
            if (objM5041d != ap1Var) {
            }
        }
        if (b != 1) {
            if (b == 2) {
                yy4.m12769w(obj);
                return obj;
            }
            fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        zj7 zj7Var2 = this.f9249m;
        yy4.m12769w(obj);
        zj7Var = zj7Var2;
        objM5041d = obj;
        C0255gt c0255gt = (C0255gt) objM5041d;
        float fMo2249b = ld8Var.mo2249b(((Number) c0255gt.m4292a()).floatValue());
        if (Float.isNaN(fMo2249b)) {
            vy3.m11159c("calculateSnapOffset returned NaN. Please use a valid value.");
        }
        zj7Var.f43474i = fMo2249b;
        C0255gt c0255gtM11863q = C0860x5.m11863q(c0255gt, 0.0f, 0.0f, 30);
        InterfaceC0181et interfaceC0181et = id8Var.f14407c;
        ed8 ed8Var2 = new ed8(zj7Var, y73Var, (byte) 1);
        this.f9249m = null;
        this.f9250n = (byte) 2;
        Object objM9748u = sd5.m9748u(this.f9254r, fMo2249b, fMo2249b, c0255gtM11863q, interfaceC0181et, ed8Var2, this);
        return objM9748u == ap1Var ? ap1Var : objM9748u;
    }
}
