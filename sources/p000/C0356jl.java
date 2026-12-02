package p000;

import android.content.Context;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: jl */
/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class C0356jl implements um2 {

    /* JADX INFO: renamed from: a */
    public final Context f16381a;

    public C0356jl(Context context, byte b) {
        switch (b) {
            case 1:
                this.f16381a = context.getApplicationContext();
                break;
            default:
                this.f16381a = context.getApplicationContext();
                break;
        }
    }

    @Override // p000.um2
    /* JADX INFO: renamed from: a */
    public final void mo5727a(mr9 mr9Var) {
        tj1 tj1Var = new tj1("EmojiCompatInitializer");
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 15L, TimeUnit.SECONDS, new LinkedBlockingDeque(), tj1Var);
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        threadPoolExecutor.execute(new RunnableC0065bo(this, mr9Var, threadPoolExecutor, (byte) 4));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: b */
    public final Object m5728b(C0206fh c0206fh, pn1 pn1Var) {
        C0320il c0320il;
        if (pn1Var instanceof C0320il) {
            c0320il = (C0320il) pn1Var;
            int i = c0320il.f14716n;
            if ((i & Integer.MIN_VALUE) != 0) {
                c0320il.f14716n = i - Integer.MIN_VALUE;
            } else {
                c0320il = new C0320il(this, pn1Var);
            }
        } else {
            c0320il = new C0320il(this, pn1Var);
        }
        Object obj = c0320il.f14714l;
        int i2 = c0320il.f14716n;
        if (i2 == 0) {
            yy4.m12769w(obj);
            if (!(c0206fh instanceof C0206fh)) {
                bf2.m1140k(c0206fh, "Unknown font type: ");
                return null;
            }
            c0320il.f14716n = 1;
            px7.m8575l("All preloaded fonts are blocking.");
            return null;
        }
        if (i2 == 1) {
            yy4.m12769w(obj);
            return obj;
        }
        if (i2 != 2) {
            fr2.m3619r("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        yy4.m12769w(obj);
        throw null;
    }
}
