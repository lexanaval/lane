package p000;

import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ui3 extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f35704m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ boolean f35705n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ ef5 f35706o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ui3(boolean z, ef5 ef5Var, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f35704m = b;
        this.f35705n = z;
        this.f35706o = ef5Var;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f35704m;
        dc9 dc9Var = dc9.f5870a;
        zo1 zo1Var = (zo1) obj;
        nn1 nn1Var = (nn1) obj2;
        switch (b) {
            case 0:
                ((ui3) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
                break;
            default:
                ((ui3) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
                break;
        }
        return dc9Var;
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        byte b = this.f35704m;
        ef5 ef5Var = this.f35706o;
        boolean z = this.f35705n;
        switch (b) {
            case 0:
                return new ui3(z, ef5Var, nn1Var, (byte) 0);
            default:
                return new ui3(z, ef5Var, nn1Var, (byte) 1);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        byte b = this.f35704m;
        dc9 dc9Var = dc9.f5870a;
        boolean z = this.f35705n;
        ef5 ef5Var = this.f35706o;
        switch (b) {
            case 0:
                yy4.m12769w(obj);
                if (!z) {
                    Set set = xi3.f40358b;
                    ef5Var.setValue(Boolean.FALSE);
                }
                break;
            default:
                yy4.m12769w(obj);
                int i = c18.f3538d;
                ((y73) ef5Var.getValue()).mo37c(Boolean.valueOf(z));
                break;
        }
        return dc9Var;
    }
}
