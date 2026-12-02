package p000;

import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.os.Handler;
import android.os.IBinder;
import android.os.IInterface;
import android.os.ResultReceiver;
import android.util.Log;
import androidx.credentials.playservices.CredentialProviderPlayServicesImpl;
import java.lang.ref.WeakReference;
import java.util.Set;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class pr1 extends ResultReceiver {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f27712i;

    /* JADX INFO: renamed from: j */
    public final Object f27713j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pr1(n25 n25Var) {
        super(null);
        this.f27712i = (byte) 3;
        this.f27713j = new WeakReference(n25Var);
    }

    @Override // android.os.ResultReceiver
    public final void onReceiveResult(int i, Bundle bundle) throws fa3 {
        boolean z;
        boolean z2;
        fa3 fa3Var;
        boolean z3;
        Object ha3Var;
        String string;
        Bundle bundle2;
        final fa3 fa3VarM6746P;
        cq3 cq3Var;
        final byte b = 0;
        final byte b2 = 1;
        switch (this.f27712i) {
            case 0:
                bundle.getClass();
                qr1 qr1Var = (qr1) this.f27713j;
                Set set = rr1.f31051a;
                Executor executorM8877d = qr1Var.m8877d();
                lr1 lr1VarM8876c = qr1Var.m8876c();
                CancellationSignal cancellationSignal = qr1Var.f29250f;
                if (bundle.getBoolean("FAILURE_RESPONSE")) {
                    fa3 fa3VarM13115u = C0958zt.m13115u(bundle.getString("EXCEPTION_TYPE"), bundle.getString("EXCEPTION_MESSAGE"));
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (!as1.m580a(cancellationSignal)) {
                        executorM8877d.execute(new RunnableC0172ek(lr1VarM8876c, fa3VarM13115u, (byte) 9));
                    }
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    return;
                }
                int i2 = bundle.getInt("ACTIVITY_REQUEST_CODE");
                Intent intent = (Intent) bundle.getParcelable("RESULT_DATA");
                boolean z4 = rr1.f31052b;
                if (i2 != z4) {
                    Log.w("BeginSignIn", "Returned request code " + (z4 ? 1 : 0) + " which  does not match what was given " + i2);
                    return;
                }
                s11 s11Var = new s11(qr1Var, (byte) 8);
                CancellationSignal cancellationSignal2 = qr1Var.f29250f;
                if (i != -1) {
                    ck7 ck7Var = new ck7();
                    ck7Var.f4584i = new ea3(r00.m9057I(i), (byte) 3);
                    if (i == 0) {
                        ck7Var.f4584i = new ba3("activity is cancelled by the user.");
                    }
                    ee1 ee1Var = new ee1(s11Var, ck7Var, (byte) 3);
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (!as1.m580a(cancellationSignal2)) {
                        ee1Var.mo240b();
                    }
                    b = 1;
                }
                if (b == 0) {
                    try {
                        j15.m5461q(qr1Var.f29247c);
                        ha3 ha3VarM8875b = qr1Var.m8875b(oz9.m8243c(intent));
                        CancellationSignal cancellationSignal3 = qr1Var.f29250f;
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (as1.m580a(cancellationSignal3)) {
                            return;
                        }
                        qr1Var.m8877d().execute(new RunnableC0172ek(qr1Var, ha3VarM8875b, (byte) 6));
                        return;
                    } catch (fa3 e) {
                        CancellationSignal cancellationSignal4 = qr1Var.f29250f;
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (as1.m580a(cancellationSignal4)) {
                            return;
                        }
                        qr1Var.m8877d().execute(new or1(qr1Var, e, (byte) 2));
                        return;
                    } catch (C0442lw e2) {
                        ck7 ck7Var2 = new ck7();
                        ck7Var2.f4584i = new ea3(e2.getMessage(), (byte) 3);
                        int i3 = e2.f20456i.f4791i;
                        if (i3 == 16) {
                            ck7Var2.f4584i = new ba3(e2.getMessage());
                        } else if (rr1.f31051a.contains(Integer.valueOf(i3))) {
                            ck7Var2.f4584i = new ea3(e2.getMessage(), (byte) 1);
                        }
                        CancellationSignal cancellationSignal5 = qr1Var.f29250f;
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (as1.m580a(cancellationSignal5)) {
                            return;
                        }
                        qr1Var.m8877d().execute(new RunnableC0172ek(qr1Var, ck7Var2, (byte) 7));
                        return;
                    } catch (Throwable th) {
                        ea3 ea3Var = new ea3(th.getMessage(), (byte) 3);
                        CancellationSignal cancellationSignal6 = qr1Var.f29250f;
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (as1.m580a(cancellationSignal6)) {
                            return;
                        }
                        qr1Var.m8877d().execute(new RunnableC0172ek(qr1Var, ea3Var, (byte) 8));
                        return;
                    }
                }
                return;
            case 1:
                bundle.getClass();
                vr1 vr1Var = (vr1) this.f27713j;
                Set set2 = rr1.f31051a;
                Executor executorM11099d = vr1Var.m11099d();
                lr1 lr1VarM11098c = vr1Var.m11098c();
                CancellationSignal cancellationSignal7 = vr1Var.f37476f;
                if (bundle.getBoolean("FAILURE_RESPONSE")) {
                    fa3 fa3VarM13115u2 = C0958zt.m13115u(bundle.getString("EXCEPTION_TYPE"), bundle.getString("EXCEPTION_MESSAGE"));
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (!as1.m580a(cancellationSignal7)) {
                        executorM11099d.execute(new RunnableC0172ek(lr1VarM11098c, fa3VarM13115u2, (byte) 9));
                    }
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    return;
                }
                int i4 = bundle.getInt("ACTIVITY_REQUEST_CODE");
                Intent intent2 = (Intent) bundle.getParcelable("RESULT_DATA");
                boolean z5 = rr1.f31052b;
                if (i4 != z5) {
                    Log.w("GetSignInIntent", "Returned request code " + (z5 ? 1 : 0) + " which  does not match what was given " + i4);
                    return;
                }
                s11 s11Var2 = new s11(vr1Var, (byte) 9);
                CancellationSignal cancellationSignal8 = vr1Var.f37476f;
                if (i != -1) {
                    ck7 ck7Var3 = new ck7();
                    ck7Var3.f4584i = new ea3(r00.m9057I(i), (byte) 3);
                    if (i == 0) {
                        ck7Var3.f4584i = new ba3("activity is cancelled by the user.");
                    }
                    ee1 ee1Var2 = new ee1(s11Var2, ck7Var3, (byte) 3);
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (!as1.m580a(cancellationSignal8)) {
                        ee1Var2.mo240b();
                    }
                    b = 1;
                }
                if (b == 0) {
                    try {
                        j15.m5461q(vr1Var.f37473c);
                        ha3 ha3VarM11097b = vr1Var.m11097b(oz9.m8243c(intent2));
                        CancellationSignal cancellationSignal9 = vr1Var.f37476f;
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (as1.m580a(cancellationSignal9)) {
                            return;
                        }
                        vr1Var.m11099d().execute(new RunnableC0172ek(vr1Var, ha3VarM11097b, (byte) 11));
                        return;
                    } catch (fa3 e3) {
                        CancellationSignal cancellationSignal10 = vr1Var.f37476f;
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (as1.m580a(cancellationSignal10)) {
                            return;
                        }
                        vr1Var.m11099d().execute(new ur1(vr1Var, e3, (byte) 1));
                        return;
                    } catch (C0442lw e4) {
                        ck7 ck7Var4 = new ck7();
                        ck7Var4.f4584i = new ea3(e4.getMessage(), (byte) 3);
                        int i5 = e4.f20456i.f4791i;
                        if (i5 == 16) {
                            ck7Var4.f4584i = new ba3(e4.getMessage());
                        } else if (rr1.f31051a.contains(Integer.valueOf(i5))) {
                            ck7Var4.f4584i = new ea3(e4.getMessage(), (byte) 1);
                        }
                        CancellationSignal cancellationSignal11 = vr1Var.f37476f;
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (as1.m580a(cancellationSignal11)) {
                            return;
                        }
                        vr1Var.m11099d().execute(new RunnableC0172ek(vr1Var, ck7Var4, (byte) 10));
                        return;
                    } catch (Throwable th2) {
                        ea3 ea3Var2 = new ea3(th2.getMessage(), (byte) 3);
                        CancellationSignal cancellationSignal12 = vr1Var.f37476f;
                        CredentialProviderPlayServicesImpl.Companion.getClass();
                        if (as1.m580a(cancellationSignal12)) {
                            return;
                        }
                        vr1Var.m11099d().execute(new RunnableC0172ek(vr1Var, ea3Var2, (byte) 13));
                        return;
                    }
                }
                return;
            case 2:
                bundle.getClass();
                da3 da3Var = (da3) this.f27713j;
                Set set3 = rr1.f31051a;
                Executor executor = da3Var.f5766e;
                if (executor == null) {
                    z14.m12800N("executor");
                    throw null;
                }
                lr1 lr1Var = da3Var.f5765d;
                if (lr1Var == null) {
                    z14.m12800N("callback");
                    throw null;
                }
                CancellationSignal cancellationSignal13 = da3Var.f5767f;
                if (bundle.getBoolean("FAILURE_RESPONSE")) {
                    fa3Var = null;
                    fa3 fa3VarM13115u3 = C0958zt.m13115u(bundle.getString("EXCEPTION_TYPE"), bundle.getString("EXCEPTION_MESSAGE"));
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (!as1.m580a(cancellationSignal13)) {
                        executor.execute(new RunnableC0172ek(lr1Var, fa3VarM13115u3, (byte) 9));
                    }
                    z3 = true;
                } else {
                    z3 = false;
                    fa3Var = null;
                }
                if (z3) {
                    return;
                }
                int i6 = bundle.getInt("ACTIVITY_REQUEST_CODE");
                Intent intent3 = (Intent) jo7.m5818y(bundle, "RESULT_DATA", Intent.class);
                Executor executor2 = da3Var.f5766e;
                if (executor2 == null) {
                    z14.m12800N("executor");
                    throw fa3Var;
                }
                final lr1 lr1Var2 = da3Var.f5765d;
                if (lr1Var2 == null) {
                    z14.m12800N("callback");
                    throw fa3Var;
                }
                CancellationSignal cancellationSignal14 = da3Var.f5767f;
                boolean z6 = rr1.f31052b;
                if (i6 != z6) {
                    Log.w("GetCredentialController", "Returned request code " + (z6 ? 1 : 0) + " which  does not match what was given " + i6);
                    return;
                }
                if (i != -1) {
                    final fa3 ea3Var3 = new ea3(r00.m9057I(i), (byte) 3);
                    if (i == 0) {
                        ea3Var3 = new ba3("activity is cancelled by the user.");
                    }
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (as1.m580a(cancellationSignal14)) {
                        return;
                    }
                    executor2.execute(new Runnable() { // from class: iq7
                        @Override // java.lang.Runnable
                        public final void run() {
                            byte b3 = b;
                            Object ea3Var4 = ea3Var3;
                            lr1 lr1Var3 = lr1Var2;
                            switch (b3) {
                                case 0:
                                    lr1Var3.mo6981a(ea3Var4);
                                    break;
                                default:
                                    if (ea3Var4 == null) {
                                        ea3Var4 = new ea3("No provider data returned", (byte) 3);
                                    }
                                    lr1Var3.mo6981a(ea3Var4);
                                    break;
                            }
                        }
                    });
                    return;
                }
                if (intent3 == null) {
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (as1.m580a(cancellationSignal14)) {
                        return;
                    }
                    executor2.execute(new xr1(lr1Var2, (byte) 8));
                    return;
                }
                int i7 = Build.VERSION.SDK_INT;
                if (i7 >= 34) {
                    ha3Var = AbstractC0337j2.m5475b(intent3);
                } else {
                    Bundle bundleExtra = intent3.getBundleExtra("android.service.credentials.extra.GET_CREDENTIAL_RESPONSE");
                    ha3Var = (bundleExtra == null || (string = bundleExtra.getString("androidx.credentials.provider.extra.EXTRA_CREDENTIAL_TYPE")) == null || (bundle2 = bundleExtra.getBundle("androidx.credentials.provider.extra.EXTRA_CREDENTIAL_DATA")) == null) ? fa3Var : new ha3(kg3.m6296s(string, bundle2));
                }
                if (ha3Var != null) {
                    CredentialProviderPlayServicesImpl.Companion.getClass();
                    if (as1.m580a(cancellationSignal14)) {
                        return;
                    }
                    executor2.execute(new RunnableC0172ek(lr1Var2, ha3Var, (byte) 29));
                    return;
                }
                if (i7 >= 34) {
                    fa3VarM6746P = AbstractC0337j2.m5474a(intent3);
                } else {
                    int i8 = fa3.f9072i;
                    Bundle bundleExtra2 = intent3.getBundleExtra("android.service.credentials.extra.GET_CREDENTIAL_EXCEPTION");
                    if (bundleExtra2 == null) {
                        fa3VarM6746P = fa3Var;
                    } else {
                        String string2 = bundleExtra2.getString("androidx.credentials.provider.extra.CREATE_CREDENTIAL_EXCEPTION_TYPE");
                        if (string2 == null) {
                            fr2.m3618q("Bundle was missing exception type.");
                            return;
                        }
                        fa3VarM6746P = ld0.m6746P(bundleExtra2.getCharSequence("androidx.credentials.provider.extra.CREATE_CREDENTIAL_EXCEPTION_MESSAGE"), string2);
                    }
                }
                CredentialProviderPlayServicesImpl.Companion.getClass();
                if (as1.m580a(cancellationSignal14)) {
                    return;
                }
                executor2.execute(new Runnable() { // from class: iq7
                    @Override // java.lang.Runnable
                    public final void run() {
                        byte b3 = b2;
                        Object ea3Var4 = fa3VarM6746P;
                        lr1 lr1Var3 = lr1Var2;
                        switch (b3) {
                            case 0:
                                lr1Var3.mo6981a(ea3Var4);
                                break;
                            default:
                                if (ea3Var4 == null) {
                                    ea3Var4 = new ea3("No provider data returned", (byte) 3);
                                }
                                lr1Var3.mo6981a(ea3Var4);
                                break;
                        }
                    }
                });
                return;
            default:
                n25 n25Var = (n25) ((WeakReference) this.f27713j).get();
                if (n25Var == null || bundle == null) {
                    return;
                }
                synchronized (n25Var.f23145b) {
                    c65 c65Var = n25Var.f23148e;
                    IBinder binder = bundle.getBinder("android.support.v4.media.session.EXTRA_BINDER");
                    int i9 = v55.f36620e;
                    if (binder == null) {
                        cq3Var = null;
                    } else {
                        IInterface iInterfaceQueryLocalInterface = binder.queryLocalInterface("android.support.v4.media.session.IMediaSession");
                        if (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof cq3)) {
                            aq3 aq3Var = new aq3();
                            aq3Var.f1473d = binder;
                            cq3Var = aq3Var;
                        } else {
                            cq3Var = (cq3) iInterfaceQueryLocalInterface;
                        }
                    }
                    synchronized (c65Var.f3762i) {
                        try {
                            c65Var.f3764k = cq3Var;
                        } catch (Throwable th3) {
                            throw th3;
                        }
                        break;
                    }
                    c65 c65Var2 = n25Var.f23148e;
                    hj9 hj9VarM3797G = fy5.m3797G(bundle);
                    synchronized (c65Var2.f3762i) {
                        c65Var2.f3765l = hj9VarM3797G;
                        break;
                    }
                    n25Var.m7412a();
                }
                return;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ pr1(rr1 rr1Var, Handler handler, byte b) {
        super(handler);
        this.f27712i = b;
        this.f27713j = rr1Var;
    }
}
