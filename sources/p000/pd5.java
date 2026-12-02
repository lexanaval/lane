package p000;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class pd5 extends iv0 {

    /* JADX INFO: renamed from: j */
    public final xe5 f27154j;

    /* JADX INFO: renamed from: k */
    public final ArrayList f27155k;

    /* JADX INFO: renamed from: l */
    public final xe5 f27156l;

    /* JADX INFO: renamed from: m */
    public final C0161e9 f27157m;

    public pd5() {
        super((byte) 5);
        this.f27154j = i15.m4839i();
        this.f27155k = new ArrayList();
        this.f27156l = new xe5();
        pt3 pt3Var = new pt3((Object) this, (byte) 13);
        sd8.m9755b(sd8.f32152a);
        synchronized (sd8.f32154c) {
            sd8.f32159h = xb1.m12074y0(sd8.f32159h, pt3Var);
        }
        this.f27157m = new C0161e9((Object) pt3Var, (byte) 20);
    }

    @Override // p000.iv0
    /* JADX INFO: renamed from: X0 */
    public final void mo5286X0(u71 u71Var) {
        this.f27155k.add(new nd5(u71Var));
    }

    @Override // p000.iv0
    /* JADX INFO: renamed from: Y0 */
    public final void mo5287Y0() {
        synchronized (this.f15247i) {
            ArrayList arrayList = this.f27155k;
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                od5 od5Var = (od5) arrayList.get(i);
                if (od5Var instanceof md5) {
                    i15.m4835e(this.f27154j, ((md5) od5Var).f22073a, ((md5) od5Var).f22074b);
                } else {
                    if (!(od5Var instanceof nd5)) {
                        throw new sf1();
                    }
                    i15.m4853w(this.f27154j, ((nd5) od5Var).f23689a);
                }
            }
        }
        this.f27155k.clear();
    }

    @Override // p000.iv0
    /* JADX INFO: renamed from: a1 */
    public final void mo5289a1() {
        this.f27157m.m2865m();
        this.f27155k.clear();
        this.f27156l.m12110a();
        synchronized (this.f15247i) {
            this.f27154j.m12110a();
        }
    }

    @Override // p000.iv0
    /* JADX INFO: renamed from: t1 */
    public final y73 mo5308t1(u71 u71Var) {
        xe5 xe5Var = this.f27156l;
        y73 mw4Var = (y73) xe5Var.m12116g(u71Var);
        if (mw4Var == null) {
            mw4Var = new mw4(this, u71Var, (byte) 8);
            int iM12115f = xe5Var.m12115f(u71Var);
            if (iM12115f < 0) {
                iM12115f = ~iM12115f;
            }
            Object[] objArr = xe5Var.f40202c;
            Object obj = objArr[iM12115f];
            xe5Var.f40201b[iM12115f] = u71Var;
            objArr[iM12115f] = mw4Var;
        }
        return mw4Var;
    }

    @Override // p000.iv0
    /* JADX INFO: renamed from: u1 */
    public final void mo5309u1(u71 u71Var) {
        this.f27156l.m12120k(u71Var);
        mo5286X0(u71Var);
        mo5287Y0();
    }
}
