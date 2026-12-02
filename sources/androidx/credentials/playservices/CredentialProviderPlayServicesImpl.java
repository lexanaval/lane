package androidx.credentials.playservices;

import android.content.Context;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.os.ResultReceiver;
import android.util.Log;
import androidx.credentials.playservices.CredentialProviderPlayServicesImpl;
import com.google.android.gms.identitycredentials.GetCredentialRequest;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;
import p000.C0161e9;
import p000.C0437lr;
import p000.C0442lw;
import p000.InterfaceC0921yt;
import p000.RunnableC0172ek;
import p000.aa1;
import p000.as1;
import p000.ba8;
import p000.cc3;
import p000.ck7;
import p000.ct7;
import p000.cv7;
import p000.da3;
import p000.dc9;
import p000.ds7;
import p000.ea3;
import p000.ec3;
import p000.fr2;
import p000.fy5;
import p000.ga3;
import p000.hy9;
import p000.i07;
import p000.ic3;
import p000.j15;
import p000.kt2;
import p000.lp1;
import p000.lr1;
import p000.mp1;
import p000.mr1;
import p000.n14;
import p000.na3;
import p000.nr1;
import p000.ok1;
import p000.oz9;
import p000.qr1;
import p000.rg2;
import p000.uq8;
import p000.vr1;
import p000.wq8;
import p000.xr1;
import p000.y73;
import p000.y91;
import p000.yb1;
import p000.yr5;
import p000.z3a;
import p000.z91;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class CredentialProviderPlayServicesImpl implements nr1 {
    public static final as1 Companion = new as1();
    public static final int MIN_GMS_APK_VERSION = 230815045;
    public static final int MIN_GMS_APK_VERSION_DIGITAL_CRED = 243100000;
    public static final int MIN_GMS_APK_VERSION_RESTORE_CRED = 242200000;
    public static final int MIN_GMS_APK_VERSION_SIGNAL_API = 254625000;
    public static final int PRE_U_MIN_GMS_APK_VERSION = 252400000;
    private static final String TAG = "PlayServicesImpl";
    private final Context context;
    private ec3 googleApiAvailability;

    public CredentialProviderPlayServicesImpl(Context context) {
        context.getClass();
        this.context = context;
        this.googleApiAvailability = ec3.f7504d;
    }

    private final int isGooglePlayServicesAvailable(Context context, int i) {
        return this.googleApiAvailability.m3384b(context, i);
    }

    private static final dc9 onClearCredential$lambda$0(Executor executor, lr1 lr1Var) {
        executor.execute(new xr1(lr1Var, (byte) 0));
        return dc9.f5870a;
    }

    public static final void onClearCredential$lambda$0$0(lr1 lr1Var) {
        lr1Var.mo6981a(new y91("androidx.credentials.TYPE_CLEAR_CREDENTIAL_PROVIDER_CONFIGURATION_EXCEPTION", "clearCredentialStateAsync no provider dependencies found - please ensure the desired provider dependencies are added"));
    }

    private static final dc9 onClearCredential$lambda$1(CancellationSignal cancellationSignal, Executor executor, lr1 lr1Var, Boolean bool) {
        Companion.getClass();
        if (!as1.m580a(cancellationSignal)) {
            onClearCredential$lambda$1$0(executor, lr1Var);
        }
        return dc9.f5870a;
    }

    private static final dc9 onClearCredential$lambda$1$0(Executor executor, lr1 lr1Var) {
        Log.i(TAG, "Cleared restore credential successfully!");
        executor.execute(new xr1(lr1Var, (byte) 2));
        return dc9.f5870a;
    }

    private static final void onClearCredential$lambda$3(CancellationSignal cancellationSignal, Executor executor, lr1 lr1Var, Exception exc) {
        exc.getClass();
        Log.w(TAG, "Clearing restore credential failed", exc);
        ck7 ck7Var = new ck7();
        ck7Var.f4584i = new y91("Clear restore credential failed for unknown reason.");
        if ((exc instanceof C0442lw) && ((C0442lw) exc).f20456i.f4791i == 40201) {
            ck7Var.f4584i = new y91("The restore credential internal service had a failure.");
        }
        Companion.getClass();
        if (as1.m580a(cancellationSignal)) {
            return;
        }
        onClearCredential$lambda$3$0(executor, lr1Var, ck7Var);
    }

    private static final dc9 onClearCredential$lambda$3$0(Executor executor, lr1 lr1Var, ck7 ck7Var) {
        executor.execute(new RunnableC0172ek(lr1Var, ck7Var, (byte) 14));
        return dc9.f5870a;
    }

    public static final void onClearCredential$lambda$3$0$0(lr1 lr1Var, ck7 ck7Var) {
        lr1Var.mo6981a(ck7Var.f4584i);
    }

    private static final dc9 onClearCredential$lambda$4(CancellationSignal cancellationSignal, Executor executor, lr1 lr1Var, aa1 aa1Var) {
        Companion.getClass();
        if (!as1.m580a(cancellationSignal)) {
            onClearCredential$lambda$4$0(executor, lr1Var);
        }
        return dc9.f5870a;
    }

    private static final dc9 onClearCredential$lambda$4$0(Executor executor, lr1 lr1Var) {
        Log.i(TAG, "During clear credential, signed out successfully!");
        executor.execute(new xr1(lr1Var, (byte) 6));
        return dc9.f5870a;
    }

    private static final void onClearCredential$lambda$6(CredentialProviderPlayServicesImpl credentialProviderPlayServicesImpl, z91 z91Var, CancellationSignal cancellationSignal, Executor executor, lr1 lr1Var, Exception exc) {
        exc.getClass();
        Log.e(TAG, "GMS Clear credential flow failed, calling fallback");
        credentialProviderPlayServicesImpl.runFallbackClearCredFlow(z91Var, cancellationSignal, executor, lr1Var);
    }

    private static final dc9 onCreateCredential$lambda$0(Executor executor, lr1 lr1Var) {
        executor.execute(new xr1(lr1Var, (byte) 1));
        return dc9.f5870a;
    }

    public static final void onCreateCredential$lambda$0$0(lr1 lr1Var) {
        lr1Var.mo6981a(new lp1("createCredentialAsync no provider dependencies found - please ensure the desired provider dependencies are added", "androidx.credentials.TYPE_CREATE_CREDENTIAL_PROVIDER_CONFIGURATION_EXCEPTION"));
    }

    private static final dc9 onGetCredential$lambda$0(Executor executor, lr1 lr1Var) {
        executor.execute(new xr1(lr1Var, (byte) 5));
        return dc9.f5870a;
    }

    public static final void onGetCredential$lambda$0$0(lr1 lr1Var) {
        lr1Var.mo6981a(new ea3("this device requires a Google Play Services update for the given feature to be supported", (byte) 2));
    }

    private static final dc9 onGetCredential$lambda$1(Executor executor, lr1 lr1Var) {
        executor.execute(new xr1(lr1Var, (byte) 4));
        return dc9.f5870a;
    }

    public static final void onGetCredential$lambda$1$0(lr1 lr1Var) {
        lr1Var.mo6981a(new ea3("getCredentialAsync no provider dependencies found - please ensure the desired provider dependencies are added", (byte) 2));
    }

    private final void runFallbackClearCredFlow(z91 z91Var, final CancellationSignal cancellationSignal, final Executor executor, final lr1 lr1Var) {
        oz9 oz9VarM5461q = j15.m5461q(this.context);
        oz9VarM5461q.f5832a.getSharedPreferences("com.google.android.gms.signin", 0).edit().clear().apply();
        Set set = hy9.f13506b;
        synchronized (set) {
        }
        Iterator it = set.iterator();
        if (it.hasNext()) {
            ((hy9) it.next()).getClass();
            fr2.m3607c();
            return;
        }
        ic3.m4959a();
        uq8 uq8VarM10788b = uq8.m10788b();
        uq8VarM10788b.f36030a = new kt2[]{fy5.f10228m};
        uq8VarM10788b.f36033d = new rg2(oz9VarM5461q, (byte) 28);
        uq8VarM10788b.f36031b = false;
        uq8VarM10788b.f36032c = (char) 1554;
        z3a z3aVarM2330b = oz9VarM5461q.m2330b(1, uq8VarM10788b.m10789a());
        C0161e9 c0161e9 = new C0161e9(new y73() { // from class: zr1
            @Override // p000.y73
            /* JADX INFO: renamed from: c */
            public final Object mo37c(Object obj) {
                return CredentialProviderPlayServicesImpl.runFallbackClearCredFlow$lambda$0(cancellationSignal, executor, lr1Var, (Void) obj);
            }
        }, (byte) 6);
        cv7 cv7Var = wq8.f39155a;
        z3aVarM2330b.m12875c(cv7Var, c0161e9);
        z3aVarM2330b.m12874b(cv7Var, new yr5() { // from class: yr1
            @Override // p000.yr5
            /* JADX INFO: renamed from: p */
            public final void mo1647p(Exception exc) {
                CredentialProviderPlayServicesImpl.runFallbackClearCredFlow$lambda$2(this.f42270i, cancellationSignal, executor, lr1Var, exc);
            }
        });
    }

    public static final dc9 runFallbackClearCredFlow$lambda$0(CancellationSignal cancellationSignal, Executor executor, lr1 lr1Var, Void r3) {
        Companion.getClass();
        if (!as1.m580a(cancellationSignal)) {
            runFallbackClearCredFlow$lambda$0$0(executor, lr1Var);
        }
        return dc9.f5870a;
    }

    private static final dc9 runFallbackClearCredFlow$lambda$0$0(Executor executor, lr1 lr1Var) {
        Log.i(TAG, "During clear credential, signed out successfully!");
        executor.execute(new xr1(lr1Var, (byte) 3));
        return dc9.f5870a;
    }

    public static final void runFallbackClearCredFlow$lambda$2(CredentialProviderPlayServicesImpl credentialProviderPlayServicesImpl, CancellationSignal cancellationSignal, Executor executor, lr1 lr1Var, Exception exc) {
        exc.getClass();
        Companion.getClass();
        if (as1.m580a(cancellationSignal)) {
            return;
        }
        runFallbackClearCredFlow$lambda$2$0$0(exc, executor, lr1Var);
    }

    private static final dc9 runFallbackClearCredFlow$lambda$2$0$0(Exception exc, Executor executor, lr1 lr1Var) {
        Log.w(TAG, "During clear credential sign out failed with " + exc);
        executor.execute(new RunnableC0172ek(lr1Var, exc, (byte) 15));
        return dc9.f5870a;
    }

    public static final void runFallbackClearCredFlow$lambda$2$0$0$0(lr1 lr1Var, Exception exc) {
        lr1Var.mo6981a(new y91(exc.getMessage()));
    }

    public final ec3 getGoogleApiAvailability() {
        return this.googleApiAvailability;
    }

    public final boolean isAvailableOnDevice(int i) {
        int iIsGooglePlayServicesAvailable = isGooglePlayServicesAvailable(this.context, i);
        boolean z = iIsGooglePlayServicesAvailable == 0;
        if (!z) {
            Log.w(TAG, "Connection with Google Play Services was not successful. Connection result is: " + new ok1(iIsGooglePlayServicesAvailable, null, null));
        }
        return z;
    }

    public void onClearCredential(z91 z91Var, CancellationSignal cancellationSignal, Executor executor, lr1 lr1Var) {
        throw null;
    }

    public void onCreateCredential(Context context, mp1 mp1Var, CancellationSignal cancellationSignal, Executor executor, lr1 lr1Var) {
        context.getClass();
        throw null;
    }

    @Override // p000.nr1
    public void onGetCredential(Context context, final ga3 ga3Var, final CancellationSignal cancellationSignal, final Executor executor, final lr1 lr1Var) {
        context.getClass();
        ga3Var.getClass();
        List<na3> list = ga3Var.f10757a;
        executor.getClass();
        lr1Var.getClass();
        Companion.getClass();
        if (as1.m580a(cancellationSignal)) {
            return;
        }
        for (na3 na3Var : list) {
        }
        Companion.getClass();
        for (na3 na3Var2 : list) {
        }
        if (!isAvailableOnDevice(PRE_U_MIN_GMS_APK_VERSION)) {
            Companion.getClass();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (((na3) it.next()) instanceof na3) {
                    new vr1(context).m11100e(ga3Var, cancellationSignal, executor, lr1Var);
                    return;
                }
            }
            new qr1(context).m8878e(ga3Var, cancellationSignal, executor, lr1Var);
            return;
        }
        final da3 da3Var = new da3(context);
        da3Var.f5767f = cancellationSignal;
        da3Var.f5765d = lr1Var;
        da3Var.f5766e = executor;
        Companion.getClass();
        if (as1.m580a(cancellationSignal)) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putBoolean("androidx.credentials.BUNDLE_KEY_PREFER_IDENTITY_DOC_UI", false);
        bundle.putBoolean("androidx.credentials.BUNDLE_KEY_PREFER_IMMEDIATELY_AVAILABLE_CREDENTIALS", false);
        bundle.putParcelable("androidx.credentials.BUNDLE_KEY_PREFER_UI_BRANDING_COMPONENT_NAME", null);
        ArrayList arrayList = new ArrayList(yb1.m12566V(list, 10));
        for (na3 na3Var3 : list) {
            na3Var3.getClass();
            arrayList.add(new mr1("com.google.android.libraries.identity.googleid.TYPE_GOOGLE_ID_TOKEN_CREDENTIAL", na3Var3.f23476a, na3Var3.f23477b, "", "", ""));
        }
        GetCredentialRequest getCredentialRequest = new GetCredentialRequest(arrayList, bundle, null, new ResultReceiver(null));
        Context context2 = da3Var.f5764c;
        context2.getClass();
        n14 n14Var = new n14(context2, n14.f23108l, InterfaceC0921yt.f42317a, cc3.f4063c);
        uq8 uq8VarM10788b = uq8.m10788b();
        uq8VarM10788b.f36030a = new kt2[]{ds7.f6632n};
        uq8VarM10788b.f36033d = new ct7(getCredentialRequest, (byte) 29);
        uq8VarM10788b.f36032c = (char) 32701;
        z3a z3aVarM2330b = n14Var.m2330b(0, uq8VarM10788b.m10789a());
        C0161e9 c0161e9 = new C0161e9(new C0437lr(cancellationSignal, da3Var, executor, lr1Var, (byte) 8), (byte) 7);
        cv7 cv7Var = wq8.f39155a;
        z3aVarM2330b.m12875c(cv7Var, c0161e9);
        z3aVarM2330b.m12874b(cv7Var, new yr5() { // from class: ca3
            @Override // p000.yr5
            /* JADX INFO: renamed from: p */
            public final void mo1647p(Exception exc) {
                lr1 lr1Var2;
                Executor executor2;
                CancellationSignal cancellationSignal2;
                Context context3 = da3Var.f5764c;
                CredentialProviderPlayServicesImpl.Companion.getClass();
                ga3 ga3Var2 = ga3Var;
                ga3Var2.getClass();
                Iterator it2 = ga3Var2.f10757a.iterator();
                do {
                    boolean zHasNext = it2.hasNext();
                    lr1Var2 = lr1Var;
                    executor2 = executor;
                    cancellationSignal2 = cancellationSignal;
                    if (!zHasNext) {
                        Log.w("GetCredentialController", "Pre-u credman get flow failed; retrying with gis flow");
                        new qr1(context3).m8878e(ga3Var2, cancellationSignal2, executor2, lr1Var2);
                        return;
                    }
                } while (!(((na3) it2.next()) instanceof na3));
                Log.w("GetCredentialController", "Pre-u credman get flow failed for get sign in intent; retrying with gis flow");
                new vr1(context3).m11100e(ga3Var2, cancellationSignal2, executor2, lr1Var2);
            }
        });
    }

    public void onPrepareCredential(ga3 ga3Var, CancellationSignal cancellationSignal, Executor executor, lr1 lr1Var) {
        ga3Var.getClass();
        executor.getClass();
        lr1Var.getClass();
    }

    public void onSignalCredentialState(ba8 ba8Var, Executor executor, lr1 lr1Var) {
        throw null;
    }

    public final void setGoogleApiAvailability(ec3 ec3Var) {
        ec3Var.getClass();
        this.googleApiAvailability = ec3Var;
    }

    public static /* synthetic */ void getGoogleApiAvailability$annotations() {
    }

    @Override // p000.nr1
    public boolean isAvailableOnDevice() {
        return isAvailableOnDevice(MIN_GMS_APK_VERSION);
    }

    public void onGetCredential(Context context, i07 i07Var, CancellationSignal cancellationSignal, Executor executor, lr1 lr1Var) {
        context.getClass();
        throw null;
    }
}
