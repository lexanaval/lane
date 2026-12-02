package p000;

import android.content.Context;
import android.net.Uri;
import android.os.CancellationSignal;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import androidx.credentials.playservices.CredentialProviderPlayServicesImpl;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class vr1 extends rr1 {

    /* JADX INFO: renamed from: c */
    public final Context f37473c;

    /* JADX INFO: renamed from: d */
    public lr1 f37474d;

    /* JADX INFO: renamed from: e */
    public Executor f37475e;

    /* JADX INFO: renamed from: f */
    public CancellationSignal f37476f;

    /* JADX INFO: renamed from: g */
    public final pr1 f37477g;

    public vr1(Context context) {
        context.getClass();
        this.f37473c = context;
        this.f37477g = new pr1(this, new Handler(Looper.getMainLooper()), (byte) 1);
    }

    /* JADX INFO: renamed from: b */
    public final ha3 m11097b(x98 x98Var) throws ea3 {
        String str = x98Var.f39994o;
        lc3 lc3Var = null;
        if (str != null) {
            String str2 = x98Var.f39988i;
            str2.getClass();
            String str3 = x98Var.f39989j;
            String str4 = str3 != null ? str3 : null;
            String str5 = x98Var.f39990k;
            String str6 = str5 != null ? str5 : null;
            String str7 = x98Var.f39991l;
            String str8 = str7 != null ? str7 : null;
            String str9 = x98Var.f39995p;
            String str10 = str9 != null ? str9 : null;
            Uri uri = x98Var.f39992m;
            lc3Var = new lc3(str2, str, str4, str8, str6, uri != null ? uri : null, str10);
        } else {
            Log.w("GetSignInIntent", "Credential returned but no google Id found");
        }
        if (lc3Var != null) {
            return new ha3(lc3Var);
        }
        throw new ea3("When attempting to convert get response, null credential found", (byte) 3);
    }

    /* JADX INFO: renamed from: c */
    public final lr1 m11098c() {
        lr1 lr1Var = this.f37474d;
        if (lr1Var != null) {
            return lr1Var;
        }
        z14.m12800N("callback");
        throw null;
    }

    /* JADX INFO: renamed from: d */
    public final Executor m11099d() {
        Executor executor = this.f37475e;
        if (executor != null) {
            return executor;
        }
        z14.m12800N("executor");
        throw null;
    }

    /* JADX INFO: renamed from: e */
    public final void m11100e(ga3 ga3Var, CancellationSignal cancellationSignal, Executor executor, lr1 lr1Var) {
        ga3Var.getClass();
        lr1Var.getClass();
        executor.getClass();
        this.f37476f = cancellationSignal;
        this.f37474d = lr1Var;
        this.f37475e = executor;
        CredentialProviderPlayServicesImpl.Companion.getClass();
        if (as1.m580a(cancellationSignal)) {
            return;
        }
        try {
            List list = ga3Var.f10757a;
            if (list.size() != 1) {
                throw new ia3("GetSignInWithGoogleOption cannot be combined with other options.");
            }
            Object obj = list.get(0);
            obj.getClass();
            oz9 oz9VarM5461q = j15.m5461q(this.f37473c);
            ma3 ma3Var = new ma3("367346473273-ubfsttuiugsdr69ph1k8lic38inemchq.apps.googleusercontent.com", null, oz9VarM5461q.f26542l, null, false, 0);
            uq8 uq8VarM10788b = uq8.m10788b();
            uq8VarM10788b.f36030a = new kt2[]{fy5.f10229n};
            uq8VarM10788b.f36033d = new fz9(oz9VarM5461q, ma3Var);
            uq8VarM10788b.f36032c = (char) 1555;
            z3a z3aVarM2330b = oz9VarM5461q.m2330b(0, uq8VarM10788b.m10789a());
            C0161e9 c0161e9 = new C0161e9((Object) new C0483n(cancellationSignal, this, (byte) 23), (byte) 5);
            cv7 cv7Var = wq8.f39155a;
            z3aVarM2330b.m12875c(cv7Var, c0161e9);
            z3aVarM2330b.m12874b(cv7Var, new rg1(this, cancellationSignal, (byte) 2));
        } catch (ia3 e) {
            CredentialProviderPlayServicesImpl.Companion.getClass();
            if (as1.m580a(cancellationSignal)) {
                return;
            }
            m11099d().execute(new RunnableC0172ek((Object) this, (Object) e, (byte) 12));
        }
    }
}
