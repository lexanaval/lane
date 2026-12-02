package p000;

import android.os.Handler;
import android.os.Message;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class wp4 implements Handler.Callback {

    /* JADX INFO: renamed from: a */
    public final /* synthetic */ byte f39101a;

    /* JADX INFO: renamed from: b */
    public final /* synthetic */ Object f39102b;

    public /* synthetic */ wp4(Object obj, byte b) {
        this.f39101a = b;
        this.f39102b = obj;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        byte b = this.f39101a;
        Object obj = this.f39102b;
        switch (b) {
            case 0:
                aq4 aq4Var = (aq4) obj;
                yp4 yp4Var = aq4Var.f1476c;
                yp4Var.getClass();
                for (zp4 zp4Var : aq4Var.f1477d) {
                    if (!zp4Var.f43724d && zp4Var.f43723c) {
                        mw2 mw2VarM11996d = zp4Var.f43722b.m11996d();
                        zp4Var.f43722b = new xa1((byte) 2);
                        zp4Var.f43723c = false;
                        yp4Var.mo1147b(zp4Var.f43721a, mw2VarM11996d);
                    }
                    vp8 vp8Var = aq4Var.f1475b;
                    vp8Var.getClass();
                    if (vp8Var.f37426a.hasMessages(1)) {
                        break;
                    }
                }
                break;
            default:
                dz3 dz3Var = (dz3) obj;
                if (message.what == 1) {
                    dz3Var.m2700l();
                }
                break;
        }
        return true;
    }
}
