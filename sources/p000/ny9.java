package p000;

import android.accounts.Account;
import android.content.Context;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ny9 extends cy9 implements gc3, hc3 {

    /* JADX INFO: renamed from: l */
    public static final l14 f24578l = qy9.f29579a;

    /* JADX INFO: renamed from: e */
    public final Context f24579e;

    /* JADX INFO: renamed from: f */
    public final gz9 f24580f;

    /* JADX INFO: renamed from: g */
    public final l14 f24581g;

    /* JADX INFO: renamed from: h */
    public final Set f24582h;

    /* JADX INFO: renamed from: i */
    public final dc1 f24583i;

    /* JADX INFO: renamed from: j */
    public w98 f24584j;

    /* JADX INFO: renamed from: k */
    public vw5 f24585k;

    public ny9(Context context, gz9 gz9Var, dc1 dc1Var) {
        super("com.google.android.gms.signin.internal.ISignInCallbacks", (byte) 0);
        this.f24579e = context;
        this.f24580f = gz9Var;
        this.f24583i = dc1Var;
        this.f24582h = (Set) dc1Var.f5823i;
        this.f24581g = f24578l;
    }

    @Override // p000.gc3
    /* JADX INFO: renamed from: P */
    public final void mo3842P(int i) {
        vw5 vw5Var = this.f24585k;
        fy9 fy9Var = (fy9) ((ic3) vw5Var.f37711n).f14277j.get((C0590pw) vw5Var.f37708k);
        if (fy9Var != null) {
            if (fy9Var.f10248l) {
                fy9Var.m3853j(new ok1(17, null, null));
            } else {
                fy9Var.mo3842P(i);
            }
        }
    }

    @Override // p000.gc3
    /* JADX INFO: renamed from: R */
    public final void mo3843R() {
        w98 w98Var = this.f24584j;
        w98Var.getClass();
        boolean z = false;
        try {
            w98Var.f38406A.getClass();
            Account account = new Account("<<default account>>", "com.google");
            GoogleSignInAccount googleSignInAccountM4532b = "<<default account>>".equals(account.name) ? hh8.m4530a(w98Var.f4808c).m4532b() : null;
            Integer num = w98Var.f38408C;
            tt4.m10387m(num);
            jz9 jz9Var = new jz9(2, account, num.intValue(), googleSignInAccountM4532b);
            sy9 sy9Var = (sy9) w98Var.m1946h();
            Parcel parcelObtain = Parcel.obtain();
            parcelObtain.writeInterfaceToken(sy9Var.f41047f);
            int i = ly9.f20587a;
            parcelObtain.writeInt(1);
            int iM5849E = jt4.m5849E(parcelObtain, 20293);
            jt4.m5848D(parcelObtain, 1, 4);
            parcelObtain.writeInt(1);
            jt4.m5877y(parcelObtain, 2, jz9Var, 0);
            jt4.m5850F(parcelObtain, iM5849E);
            parcelObtain.writeStrongBinder(this);
            Parcel parcelObtain2 = Parcel.obtain();
            try {
                sy9Var.f41046e.transact(12, parcelObtain, parcelObtain2, 0);
                parcelObtain2.readException();
            } finally {
                parcelObtain.recycle();
                parcelObtain2.recycle();
            }
        } catch (RemoteException e) {
            Log.w("SignInClientImpl", "Remote service probably died when signIn is called");
            try {
                this.f24580f.post(new a93(this, new ez9(1, new ok1(8, null, null), null), z, (byte) 11));
            } catch (RemoteException unused) {
                Log.wtf("SignInClientImpl", "ISignInCallbacks#onSignInComplete should be executed from the same process, unexpected RemoteException.", e);
            }
        }
    }

    @Override // p000.hc3
    /* JADX INFO: renamed from: k */
    public final void mo3854k(ok1 ok1Var) {
        this.f24585k.m11148b(ok1Var);
    }
}
