package p000;

import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class tx6 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f34830m;

    /* JADX INFO: renamed from: n */
    public boolean f34831n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ vx6 f34832o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ tx6(vx6 vx6Var, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f34830m = b;
        this.f34832o = vx6Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f34830m;
        dc9 dc9Var = dc9.f5870a;
        zo1 zo1Var = (zo1) obj;
        nn1 nn1Var = (nn1) obj2;
        switch (b) {
            case 0:
                ((tx6) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
                return ap1.f1423i;
            default:
                return ((tx6) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        byte b = this.f34830m;
        vx6 vx6Var = this.f34832o;
        switch (b) {
            case 0:
                return new tx6(vx6Var, nn1Var, (byte) 0);
            default:
                return new tx6(vx6Var, nn1Var, (byte) 1);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        byte b = this.f34830m;
        vx6 vx6Var = this.f34832o;
        ap1 ap1Var = ap1.f1423i;
        switch (b) {
            case 0:
                boolean z = this.f34831n;
                if (z) {
                    if (z) {
                        throw ov6.m8176d(obj);
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                se7 se7Var = vx6Var.f37783b;
                C0005a4 c0005a4 = new C0005a4(vx6Var, (byte) 29);
                this.f34831n = true;
                se7Var.mo418a(c0005a4, this);
                return ap1Var;
            default:
                boolean z2 = this.f34831n;
                if (z2) {
                    if (z2) {
                        yy4.m12769w(obj);
                        return obj;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                m83 m83Var = vx6Var.f37790i;
                Set set = wx6.f39430a;
                this.f34831n = true;
                Object objMo5o = m83Var.mo5o(set, this);
                return objMo5o == ap1Var ? ap1Var : objMo5o;
        }
    }
}
