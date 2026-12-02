package p000;

import android.content.Intent;
import android.content.IntentSender;
import android.os.RemoteException;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.ExecutionException;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class hg1 implements Runnable {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f12740i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ Object f12741j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ int f12742k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ Object f12743l;

    public /* synthetic */ hg1(r35 r35Var, up4 up4Var, int i) {
        this.f12740i = (byte) 3;
        this.f12741j = r35Var;
        this.f12743l = up4Var;
        this.f12742k = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        b68 b68Var;
        byte b = this.f12740i;
        int i = this.f12742k;
        Object obj = this.f12743l;
        Object obj2 = this.f12741j;
        switch (b) {
            case 0:
                ig1 ig1Var = (ig1) obj2;
                Object obj3 = ((C0826w8) obj).f38345a;
                String str = (String) ig1Var.f14511a.get(Integer.valueOf(i));
                if (str != null) {
                    C0010a9 c0010a9 = (C0010a9) ig1Var.f14515e.get(str);
                    if ((c0010a9 != null ? c0010a9.f375a : null) == null) {
                        ig1Var.f14517g.remove(str);
                        ig1Var.f14516f.put(str, obj3);
                    } else {
                        InterfaceC0789v8 interfaceC0789v8 = c0010a9.f375a;
                        if (ig1Var.f14514d.remove(str)) {
                            interfaceC0789v8.mo2117g(obj3);
                        }
                    }
                }
                break;
            case 1:
                ((ig1) obj2).m5056a(i, 0, new Intent().setAction("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST").putExtra("androidx.activity.result.contract.extra.SEND_INTENT_EXCEPTION", (IntentSender.SendIntentException) obj));
                break;
            case 2:
                xp4 xp4Var = (xp4) obj;
                for (zp4 zp4Var : (CopyOnWriteArraySet) obj2) {
                    if (!zp4Var.f43724d) {
                        if (i != -1) {
                            zp4Var.f43722b.m11993a(i);
                        }
                        zp4Var.f43723c = true;
                        xp4Var.mo843c(zp4Var.f43721a);
                    }
                }
                break;
            default:
                r35 r35Var = (r35) obj2;
                try {
                    b68Var = (b68) ((up4) obj).get();
                    du4.m2557q(b68Var, "SessionResult must not be null");
                } catch (InterruptedException e) {
                    e = e;
                    C0863x8.m11954b0("MCImplBase", "Session operation failed", e);
                    b68Var = new b68(-1);
                } catch (CancellationException e2) {
                    C0863x8.m11954b0("MCImplBase", "Session operation cancelled", e2);
                    b68Var = new b68(1);
                } catch (ExecutionException e3) {
                    e = e3;
                    C0863x8.m11954b0("MCImplBase", "Session operation failed", e);
                    b68Var = new b68(-1);
                }
                dq3 dq3Var = r35Var.f29886C;
                if (dq3Var != null) {
                    try {
                        dq3Var.mo1269e(r35Var.f29894c, i, b68Var.m924b());
                    } catch (RemoteException unused) {
                        C0863x8.m11952a0("MCImplBase", "Error in sending");
                    }
                }
                break;
        }
    }

    public /* synthetic */ hg1(Object obj, int i, Object obj2, byte b) {
        this.f12740i = b;
        this.f12741j = obj;
        this.f12742k = i;
        this.f12743l = obj2;
    }
}
