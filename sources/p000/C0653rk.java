package p000;

import java.io.File;
import java.io.IOException;

/* JADX INFO: renamed from: rk */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0653rk extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f30660m;

    /* JADX INFO: renamed from: n */
    public final /* synthetic */ ep3 f30661n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ String f30662o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0653rk(ep3 ep3Var, String str, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f30660m = b;
        this.f30661n = ep3Var;
        this.f30662o = str;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) throws IOException {
        byte b = this.f30660m;
        dc9 dc9Var = dc9.f5870a;
        zo1 zo1Var = (zo1) obj;
        nn1 nn1Var = (nn1) obj2;
        switch (b) {
            case 0:
                return ((C0653rk) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
            default:
                ((C0653rk) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
                return dc9Var;
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        byte b = this.f30660m;
        String str = this.f30662o;
        ep3 ep3Var = this.f30661n;
        switch (b) {
            case 0:
                return new C0653rk(ep3Var, str, nn1Var, (byte) 0);
            default:
                return new C0653rk(ep3Var, str, nn1Var, (byte) 1);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) throws IOException {
        byte b = this.f30660m;
        String str = this.f30662o;
        ep3 ep3Var = this.f30661n;
        switch (b) {
            case 0:
                yy4.m12769w(obj);
                File file = new File((File) ep3Var.f8166j, str);
                if (!file.isFile()) {
                    return null;
                }
                long length = file.length();
                if (1 > length || length >= 1048577) {
                    return null;
                }
                return tu2.m10404W(file, z81.f43002a);
            default:
                yy4.m12769w(obj);
                File file2 = new File((File) ep3Var.f8166j, str);
                if (!file2.exists() || file2.delete()) {
                    return dc9.f5870a;
                }
                bf2.m1141l("Cannot remove diagnostic journal");
                return null;
        }
    }
}
