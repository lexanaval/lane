package p000;

import java.util.concurrent.CancellationException;

/* JADX INFO: renamed from: mr */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0474mr extends zo8 implements y73 {

    /* JADX INFO: renamed from: m */
    public C0255gt f22649m;

    /* JADX INFO: renamed from: n */
    public xj7 f22650n;

    /* JADX INFO: renamed from: o */
    public boolean f22651o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ C0585pr f22652p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ Object f22653q;

    /* JADX INFO: renamed from: r */
    public final /* synthetic */ rq8 f22654r;

    /* JADX INFO: renamed from: s */
    public final /* synthetic */ long f22655s;

    /* JADX INFO: renamed from: t */
    public final /* synthetic */ y73 f22656t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0474mr(C0585pr c0585pr, Object obj, rq8 rq8Var, long j, y73 y73Var, nn1 nn1Var) {
        super(1, nn1Var);
        this.f22652p = c0585pr;
        this.f22653q = obj;
        this.f22654r = rq8Var;
        this.f22655s = j;
        this.f22656t = y73Var;
    }

    @Override // p000.y73
    /* JADX INFO: renamed from: c */
    public final Object mo37c(Object obj) {
        return ((C0474mr) mo38t((nn1) obj)).mo7w(dc9.f5870a);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: t */
    public final nn1 mo38t(nn1 nn1Var) {
        return new C0474mr(this.f22652p, this.f22653q, this.f22654r, this.f22655s, this.f22656t, nn1Var);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        C0585pr c0585pr;
        C0255gt c0255gt;
        xj7 xj7Var;
        CancellationException cancellationException;
        rq8 rq8Var = this.f22654r;
        boolean z = this.f22651o;
        C0585pr c0585pr2 = this.f22652p;
        if (!z) {
            yy4.m12769w(obj);
            try {
                c0585pr2.f27702c.f11764k = (AbstractC0476mt) c0585pr2.f27700a.f19430a.mo37c(this.f22653q);
                c0585pr2.f27704e.setValue(rq8Var.f31017c);
                c0585pr2.f27703d.setValue(Boolean.TRUE);
                C0255gt c0255gt2 = c0585pr2.f27702c;
                C0255gt c0255gt3 = new C0255gt(c0255gt2.f11762i, c0255gt2.f11763j.getValue(), C0823w5.m11379o(c0255gt2.f11764k), c0255gt2.f11765l, Long.MIN_VALUE, c0255gt2.f11767n);
                xj7 xj7Var2 = new xj7();
                long j = this.f22655s;
                C0437lr c0437lr = new C0437lr(c0585pr2, c0255gt3, this.f22656t, xj7Var2, (byte) 0);
                c0585pr = c0585pr2;
                try {
                    this.f22649m = c0255gt3;
                    this.f22650n = xj7Var2;
                    this.f22651o = true;
                    Object objM2031n = cp4.m2031n(c0255gt3, rq8Var, j, c0437lr, this);
                    ap1 ap1Var = ap1.f1423i;
                    if (objM2031n == ap1Var) {
                        return ap1Var;
                    }
                    c0255gt = c0255gt3;
                    xj7Var = xj7Var2;
                } catch (CancellationException e) {
                    e = e;
                    cancellationException = e;
                    c0585pr.m8477d();
                    throw cancellationException;
                }
            } catch (CancellationException e2) {
                e = e2;
                c0585pr = c0585pr2;
                cancellationException = e;
                c0585pr.m8477d();
                throw cancellationException;
            }
        } else {
            if (!z) {
                fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            xj7Var = this.f22650n;
            c0255gt = this.f22649m;
            try {
                yy4.m12769w(obj);
                c0585pr = c0585pr2;
            } catch (CancellationException e3) {
                cancellationException = e3;
                c0585pr = c0585pr2;
                c0585pr.m8477d();
                throw cancellationException;
            }
        }
        EnumC0033at enumC0033at = xj7Var.f40405i ? EnumC0033at.f1615i : EnumC0033at.f1616j;
        c0585pr.m8477d();
        return new C0108ct(c0255gt, enumC0033at);
    }
}
