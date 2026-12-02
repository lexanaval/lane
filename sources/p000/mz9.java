package p000;

import android.app.AppOpsManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Binder;
import android.os.Build;
import android.os.Looper;
import android.os.Parcel;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.auth.api.signin.RevocationBoundService;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import org.json.JSONException;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class mz9 extends cy9 {

    /* JADX INFO: renamed from: e */
    public final /* synthetic */ byte f23058e;

    /* JADX INFO: renamed from: f */
    public final Object f23059f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mz9(vq8 vq8Var, byte b) {
        super("com.google.android.gms.auth.api.identity.internal.IBeginSignInCallback", (byte) 1);
        this.f23058e = b;
        switch (b) {
            case 1:
                this.f23059f = vq8Var;
                super("com.google.android.gms.auth.api.identity.internal.IGetSignInIntentCallback", (byte) 1);
                break;
            default:
                this.f23059f = vq8Var;
                break;
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // p000.cy9
    /* JADX INFO: renamed from: B0 */
    public final boolean mo2177B0(int i, Parcel parcel, Parcel parcel2) {
        BasePendingResult basePendingResult;
        BasePendingResult basePendingResult2;
        String strM4535e;
        byte b = this.f23058e;
        Object obj = this.f23059f;
        byte b2 = 1;
        switch (b) {
            case 0:
                if (i != 1) {
                    return false;
                }
                Status status = (Status) tz9.m10594a(parcel, Status.CREATOR);
                gx0 gx0Var = (gx0) tz9.m10594a(parcel, gx0.CREATOR);
                tz9.m10595b(parcel);
                tt4.m10373H(status, gx0Var, (vq8) obj);
                return true;
            case 1:
                if (i != 1) {
                    return false;
                }
                Status status2 = (Status) tz9.m10594a(parcel, Status.CREATOR);
                PendingIntent pendingIntent = (PendingIntent) tz9.m10594a(parcel, PendingIntent.CREATOR);
                tz9.m10595b(parcel);
                tt4.m10373H(status2, pendingIntent, (vq8) obj);
                return true;
            default:
                RevocationBoundService revocationBoundService = (RevocationBoundService) obj;
                if (i == 1) {
                    m7380D0();
                    hh8 hh8VarM4530a = hh8.m4530a(revocationBoundService);
                    GoogleSignInAccount googleSignInAccountM4532b = hh8VarM4530a.m4532b();
                    GoogleSignInOptions googleSignInOptionsM1929b = GoogleSignInOptions.f4751s;
                    if (googleSignInAccountM4532b != null) {
                        String strM4535e2 = hh8VarM4530a.m4535e("defaultGoogleSignInAccount");
                        if (TextUtils.isEmpty(strM4535e2) || (strM4535e = hh8VarM4530a.m4535e(hh8.m4531f("googleSignInOptions", strM4535e2))) == null) {
                            googleSignInOptionsM1929b = null;
                        } else {
                            try {
                                googleSignInOptionsM1929b = GoogleSignInOptions.m1929b(strM4535e);
                            } catch (JSONException unused) {
                                googleSignInOptionsM1929b = null;
                            }
                        }
                    }
                    tt4.m10387m(googleSignInOptionsM1929b);
                    n14 n14Var = new n14(revocationBoundService, ob0.f25129a, googleSignInOptionsM1929b, new cc3(new C0769up(b2), Looper.getMainLooper()));
                    Context context = n14Var.f5832a;
                    hy9 hy9Var = n14Var.f5840i;
                    if (googleSignInAccountM4532b != null) {
                        boolean z = n14Var.m7399c() == 3;
                        C0950zl c0950zl = a0a.f24a;
                        if (c0950zl.f43516j <= 3) {
                            Log.d((String) c0950zl.f43517k, ((String) c0950zl.f43518l).concat("Revoking access"));
                        }
                        String strM4535e3 = hh8.m4530a(context).m4535e("refreshToken");
                        a0a.m20a(context);
                        if (!z) {
                            zz9 zz9Var = new zz9(hy9Var, (byte) 1);
                            hy9Var.m4731a(zz9Var);
                            basePendingResult2 = zz9Var;
                        } else if (strM4535e3 == null) {
                            C0950zl c0950zl2 = rz9.f31363k;
                            Status status3 = new Status(4, null, null, null);
                            tt4.m10382h("Status code must not be SUCCESS", !false);
                            py9 py9Var = new py9(status3);
                            py9Var.m1941e(status3);
                            basePendingResult2 = py9Var;
                        } else {
                            rz9 rz9Var = new rz9(strM4535e3);
                            new Thread(rz9Var).start();
                            basePendingResult2 = rz9Var.f31365j;
                        }
                        basePendingResult2.m1937a(new hz9(basePendingResult2, new vq8(), new de7((byte) 13)));
                    } else {
                        boolean z2 = n14Var.m7399c() == 3;
                        C0950zl c0950zl3 = a0a.f24a;
                        if (c0950zl3.f43516j <= 3) {
                            Log.d((String) c0950zl3.f43517k, ((String) c0950zl3.f43518l).concat("Signing out"));
                        }
                        a0a.m20a(context);
                        if (z2) {
                            bh8 bh8Var = new bh8(hy9Var);
                            bh8Var.m1941e(Status.f4786m);
                            basePendingResult = bh8Var;
                        } else {
                            zz9 zz9Var2 = new zz9(hy9Var, (byte) 0);
                            hy9Var.m4731a(zz9Var2);
                            basePendingResult = zz9Var2;
                        }
                        basePendingResult.m1937a(new hz9(basePendingResult, new vq8(), new de7((byte) 13)));
                    }
                } else {
                    if (i != 2) {
                        return false;
                    }
                    m7380D0();
                    b0a.m793z(revocationBoundService).m794A();
                }
                return true;
        }
    }

    /* JADX INFO: renamed from: D0 */
    public final void m7380D0() {
        RevocationBoundService revocationBoundService = (RevocationBoundService) this.f23059f;
        int callingUid = Binder.getCallingUid();
        try {
            AppOpsManager appOpsManager = (AppOpsManager) lq9.m6968a(revocationBoundService).f36134a.getSystemService("appops");
            if (appOpsManager == null) {
                throw new NullPointerException("context.getSystemService(Context.APP_OPS_SERVICE) is null");
            }
            appOpsManager.checkPackage(callingUid, "com.google.android.gms");
            try {
                PackageInfo packageInfo = revocationBoundService.getPackageManager().getPackageInfo("com.google.android.gms", 64);
                wc3 wc3VarM11458a = wc3.m11458a(revocationBoundService);
                if (packageInfo != null) {
                    if (wc3.m11460c(packageInfo, false)) {
                        return;
                    }
                    if (wc3.m11460c(packageInfo, true)) {
                        Context context = wc3VarM11458a.f38510a;
                        try {
                            if (!pc3.f27103c) {
                                PackageInfo packageInfo2 = lq9.m6968a(context).f36134a.getPackageManager().getPackageInfo("com.google.android.gms", Build.VERSION.SDK_INT >= 28 ? 134217792 : 64);
                                wc3.m11458a(context);
                                if (packageInfo2 == null || wc3.m11460c(packageInfo2, false) || !wc3.m11460c(packageInfo2, true)) {
                                    pc3.f27102b = false;
                                } else {
                                    pc3.f27102b = true;
                                }
                            }
                        } catch (PackageManager.NameNotFoundException e) {
                            Log.w("GooglePlayServicesUtil", "Cannot find Google Play services package name.", e);
                        } finally {
                            pc3.f27103c = true;
                        }
                        if (pc3.f27102b || !"user".equals(Build.TYPE)) {
                            return;
                        } else {
                            Log.w("GoogleSignatureVerifier", "Test-keys aren't accepted on this build.");
                        }
                    }
                }
            } catch (PackageManager.NameNotFoundException unused) {
                if (Log.isLoggable("UidVerifier", 3)) {
                    Log.d("UidVerifier", "Package manager can't find google play services package, defaulting to false");
                }
            }
            throw new SecurityException(tc5.m10168k(Binder.getCallingUid(), "Calling UID ", " is not Google Play services."));
        } catch (SecurityException unused2) {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mz9(RevocationBoundService revocationBoundService) {
        super("com.google.android.gms.auth.api.signin.internal.IRevocationService", (byte) 1);
        this.f23058e = (byte) 2;
        this.f23059f = revocationBoundService;
    }
}
