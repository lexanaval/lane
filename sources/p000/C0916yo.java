package p000;

import android.graphics.Bitmap;
import java.util.concurrent.CancellationException;

/* JADX INFO: renamed from: yo */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0916yo extends zo8 implements m83 {

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ byte f42117m;

    /* JADX INFO: renamed from: n */
    public boolean f42118n;

    /* JADX INFO: renamed from: o */
    public final /* synthetic */ C0953zo f42119o;

    /* JADX INFO: renamed from: p */
    public final /* synthetic */ String f42120p;

    /* JADX INFO: renamed from: q */
    public final /* synthetic */ long f42121q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0916yo(C0953zo c0953zo, String str, long j, nn1 nn1Var, byte b) {
        super(2, nn1Var);
        this.f42117m = b;
        this.f42119o = c0953zo;
        this.f42120p = str;
        this.f42121q = j;
    }

    @Override // p000.m83
    /* JADX INFO: renamed from: o */
    public final Object mo5o(Object obj, Object obj2) {
        byte b = this.f42117m;
        dc9 dc9Var = dc9.f5870a;
        zo1 zo1Var = (zo1) obj;
        nn1 nn1Var = (nn1) obj2;
        switch (b) {
            case 0:
                break;
        }
        return ((C0916yo) mo6u(nn1Var, zo1Var)).mo7w(dc9Var);
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: u */
    public final nn1 mo6u(nn1 nn1Var, Object obj) {
        switch (this.f42117m) {
            case 0:
                return new C0916yo(this.f42119o, this.f42120p, this.f42121q, nn1Var, (byte) 0);
            default:
                return new C0916yo(this.f42119o, this.f42120p, this.f42121q, nn1Var, (byte) 1);
        }
    }

    @Override // p000.ev0
    /* JADX INFO: renamed from: w */
    public final Object mo7w(Object obj) {
        byte b = this.f42117m;
        ap1 ap1Var = ap1.f1423i;
        switch (b) {
            case 0:
                boolean z = this.f42118n;
                try {
                    if (!z) {
                        yy4.m12769w(obj);
                        n83 n83Var = (n83) this.f42119o.f43662c;
                        String str = this.f42120p;
                        Long l = new Long(this.f42121q);
                        this.f42118n = true;
                        obj = n83Var.mo25g(str, l, this);
                        if (obj == ap1Var) {
                            return ap1Var;
                        }
                    } else {
                        if (!z) {
                            fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                            return null;
                        }
                        yy4.m12769w(obj);
                    }
                    return (Bitmap) obj;
                } catch (CancellationException e) {
                    throw e;
                } catch (Exception unused) {
                }
                break;
            default:
                boolean z2 = this.f42118n;
                if (z2) {
                    if (z2) {
                        yy4.m12769w(obj);
                        return obj;
                    }
                    fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                yy4.m12769w(obj);
                C0953zo c0953zo = this.f42119o;
                so1 so1Var = (so1) c0953zo.f43664e;
                C0916yo c0916yo = new C0916yo(c0953zo, this.f42120p, this.f42121q, null, (byte) 0);
                this.f42118n = true;
                Object objM2782O = e65.m2782O(so1Var, c0916yo, this);
                return objM2782O == ap1Var ? ap1Var : objM2782O;
        }
    }
}
