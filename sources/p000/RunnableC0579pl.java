package p000;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import java.util.concurrent.CountDownLatch;

/* JADX INFO: renamed from: pl */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC0579pl implements Runnable {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f27417i;

    /* JADX INFO: renamed from: j */
    public Object f27418j;

    /* JADX INFO: renamed from: k */
    public Object f27419k;

    /* JADX INFO: renamed from: l */
    public Object f27420l;

    public /* synthetic */ RunnableC0579pl(Object obj, Object obj2, Object obj3, byte b) {
        this.f27417i = b;
        this.f27418j = obj;
        this.f27419k = obj2;
        this.f27420l = obj3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i;
        z3a z3aVarM12433h;
        Object objCall = null;
        switch (this.f27417i) {
            case 0:
                kc3 kc3Var = (kc3) this.f27418j;
                kc3Var.setBaseContext(kc3Var.f17593a);
                qn4 qn4Var = ((C0616ql) this.f27419k).f28929a.f16181i;
                Object obj = ((ck7) this.f27420l).f4584i;
                if (obj != null) {
                    qn4Var.m8805f((jn4) obj);
                    return;
                } else {
                    z14.m12800N("lifecycleObserver");
                    throw null;
                }
            case 1:
                try {
                    objCall = ((x03) this.f27418j).call();
                    break;
                } catch (Exception unused) {
                }
                ((Handler) this.f27420l).post(new a93((y03) this.f27419k, objCall, (byte) 7));
                return;
            case 2:
                t61 t61Var = (t61) this.f27418j;
                try {
                    zl5.m13016P(t61Var.f33424m.mo87A(fv7.f10078I), new rh6((cs7) this.f27419k, t61Var, (qu1) this.f27420l, null, (byte) 9));
                    return;
                } catch (Throwable th) {
                    t61Var.mo9633a(th);
                    return;
                }
            default:
                jb1 jb1Var = (jb1) this.f27419k;
                Intent intent = jb1Var.f15982i;
                String stringExtra = intent.getStringExtra("google.message_id");
                if (stringExtra == null) {
                    stringExtra = intent.getStringExtra("message_id");
                }
                if (TextUtils.isEmpty(stringExtra)) {
                    z3aVarM12433h = du4.m2562v(null);
                } else {
                    Bundle bundle = new Bundle();
                    Intent intent2 = jb1Var.f15982i;
                    String stringExtra2 = intent2.getStringExtra("google.message_id");
                    if (stringExtra2 == null) {
                        stringExtra2 = intent2.getStringExtra("message_id");
                    }
                    bundle.putString("google.message_id", stringExtra2);
                    Intent intent3 = jb1Var.f15982i;
                    Integer numValueOf = intent3.hasExtra("google.product_id") ? Integer.valueOf(intent3.getIntExtra("google.product_id", 0)) : null;
                    if (numValueOf != null) {
                        bundle.putInt("google.product_id", numValueOf.intValue());
                    }
                    Context context = (Context) this.f27418j;
                    bundle.putBoolean("supports_message_handled", true);
                    y3a y3aVarM12429g = y3a.m12429g(context);
                    synchronized (y3aVarM12429g) {
                        i = y3aVarM12429g.f41258b;
                        y3aVarM12429g.f41258b = i + 1;
                    }
                    z3aVarM12433h = y3aVarM12429g.m12433h(new w3a(i, 2, bundle, (byte) 0));
                }
                z3aVarM12433h.m12873a(m0a.f20653k, new jl9((CountDownLatch) this.f27420l, (byte) 29));
                return;
        }
    }

    public /* synthetic */ RunnableC0579pl() {
        this.f27417i = (byte) 1;
    }
}
