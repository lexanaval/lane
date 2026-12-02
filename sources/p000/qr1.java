package p000;

import android.content.Context;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import androidx.credentials.playservices.CredentialProviderPlayServicesImpl;
import java.util.LinkedHashMap;
import java.util.concurrent.Executor;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class qr1 extends rr1 {

    /* JADX INFO: renamed from: c */
    public final Context f29247c;

    /* JADX INFO: renamed from: d */
    public lr1 f29248d;

    /* JADX INFO: renamed from: e */
    public Executor f29249e;

    /* JADX INFO: renamed from: f */
    public CancellationSignal f29250f;

    /* JADX INFO: renamed from: g */
    public final pr1 f29251g;

    public qr1(Context context) {
        context.getClass();
        this.f29247c = context;
        this.f29251g = new pr1(this, new Handler(Looper.getMainLooper()), (byte) 0);
    }

    /* JADX INFO: renamed from: b */
    public final ha3 m8875b(x98 x98Var) throws ba3, ea3, ka3 {
        Object obj;
        String string;
        AbstractC0375k2 t82Var;
        ob7 ob7Var = x98Var.f39996q;
        String str = x98Var.f39994o;
        String str2 = x98Var.f39988i;
        String str3 = x98Var.f39993n;
        boolean z = true;
        if (str3 != null) {
            str2.getClass();
            Bundle bundle = new Bundle();
            bundle.putString("androidx.credentials.BUNDLE_KEY_ID", str2);
            bundle.putString("androidx.credentials.BUNDLE_KEY_PASSWORD", str3);
            t82Var = new t82(str3, bundle, (byte) 1);
        } else {
            lc3 lc3Var = null;
            JSONObject jSONObject = null;
            if (str != null) {
                str2.getClass();
                String str4 = x98Var.f39989j;
                String str5 = str4 != null ? str4 : null;
                String str6 = x98Var.f39990k;
                String str7 = str6 != null ? str6 : null;
                String str8 = x98Var.f39991l;
                String str9 = str8 != null ? str8 : null;
                String str10 = x98Var.f39995p;
                String str11 = str10 != null ? str10 : null;
                Uri uri = x98Var.f39992m;
                lc3Var = new lc3(str2, str, str5, str9, str7, uri != null ? uri : null, str11);
            } else if (ob7Var != null) {
                be0 be0Var = ob7Var.f25149n;
                zd0 zd0Var = ob7Var.f25148m;
                ae0 ae0Var = ob7Var.f25147l;
                LinkedHashMap linkedHashMap = pb7.f27083a;
                JSONObject jSONObject2 = new JSONObject();
                if (ae0Var != null) {
                    obj = ae0Var;
                } else if (zd0Var != null) {
                    obj = zd0Var;
                } else {
                    if (be0Var == null) {
                        fr2.m3619r("No response set.");
                        return null;
                    }
                    obj = be0Var;
                }
                if (obj instanceof be0) {
                    be0 be0Var2 = (be0) obj;
                    ar2 ar2Var = be0Var2.f2544i;
                    ar2Var.getClass();
                    String str12 = be0Var2.f2545j;
                    C0188f c0188f = (C0188f) pb7.f27083a.get(ar2Var);
                    if (c0188f == null) {
                        throw new ka3(new C0188f((byte) 26), wv8.m11686e("unknown fido gms exception - ", str12));
                    }
                    if (ar2Var == ar2.f1519t && str12 != null && nl8.m7641c0(str12, "Unable to get sync account", false)) {
                        throw new ba3("Passkey retrieval was cancelled by the user.");
                    }
                    throw new ka3(c0188f, str12);
                }
                if (obj instanceof zd0) {
                    try {
                        q2a q2aVar = ob7Var.f25146k;
                        try {
                            JSONObject jSONObject3 = new JSONObject();
                            if (q2aVar != null && q2aVar.m8635k().length > 0) {
                                jSONObject3.put("rawId", ds7.m2505x(q2aVar.m8635k()));
                            }
                            String str13 = ob7Var.f25151p;
                            if (str13 != null) {
                                jSONObject3.put("authenticatorAttachment", str13);
                            }
                            String str14 = ob7Var.f25145j;
                            if (str14 != null && be0Var == null) {
                                jSONObject3.put("type", str14);
                            }
                            String str15 = ob7Var.f25144i;
                            if (str15 != null) {
                                jSONObject3.put("id", str15);
                            }
                            String str16 = "response";
                            if (zd0Var != null) {
                                jSONObject = zd0Var.m12917b();
                            } else if (ae0Var != null) {
                                jSONObject = ae0Var.m258b();
                            } else {
                                if (be0Var != null) {
                                    try {
                                        jSONObject = new JSONObject();
                                        jSONObject.put("code", (int) be0Var.f2544i.f1522i);
                                        String str17 = be0Var.f2545j;
                                        if (str17 != null) {
                                            jSONObject.put("message", str17);
                                        }
                                        str16 = "error";
                                    } catch (JSONException e) {
                                        throw new RuntimeException("Error encoding AuthenticatorErrorResponse to JSON object", e);
                                    }
                                }
                                z = false;
                            }
                            if (jSONObject != null) {
                                jSONObject3.put(str16, jSONObject);
                            }
                            xd0 xd0Var = ob7Var.f25150o;
                            if (xd0Var != null) {
                                jSONObject3.put("clientExtensionResults", xd0Var.m12091b());
                            } else if (z) {
                                jSONObject3.put("clientExtensionResults", new JSONObject());
                            }
                            string = jSONObject3.toString();
                            string.getClass();
                        } catch (JSONException e2) {
                            throw new RuntimeException("Error encoding PublicKeyCredential to JSON object", e2);
                        }
                    } catch (Throwable th) {
                        throw new ea3("The PublicKeyCredential response json had an unexpected exception when parsing: " + th.getMessage(), (byte) 3);
                    }
                } else {
                    Log.e("PublicKeyUtility", "AuthenticatorResponse expected assertion response but got: ".concat(obj.getClass().getName()));
                    string = jSONObject2.toString();
                    string.getClass();
                }
                Bundle bundle2 = new Bundle();
                bundle2.putString("androidx.credentials.BUNDLE_KEY_AUTHENTICATION_RESPONSE_JSON", string);
                t82Var = new t82(string, bundle2, (byte) 2);
            } else {
                Log.w("BeginSignIn", "Credential returned but no google Id or password or passkey found");
            }
            t82Var = lc3Var;
        }
        if (t82Var != null) {
            return new ha3(t82Var);
        }
        throw new ea3("When attempting to convert get response, null credential found", (byte) 3);
    }

    /* JADX INFO: renamed from: c */
    public final lr1 m8876c() {
        lr1 lr1Var = this.f29248d;
        if (lr1Var != null) {
            return lr1Var;
        }
        z14.m12800N("callback");
        throw null;
    }

    /* JADX INFO: renamed from: d */
    public final Executor m8877d() {
        Executor executor = this.f29249e;
        if (executor != null) {
            return executor;
        }
        z14.m12800N("executor");
        throw null;
    }

    /* JADX INFO: renamed from: e */
    public final void m8878e(ga3 ga3Var, CancellationSignal cancellationSignal, Executor executor, lr1 lr1Var) {
        ga3Var.getClass();
        lr1Var.getClass();
        executor.getClass();
        this.f29250f = cancellationSignal;
        this.f29248d = lr1Var;
        this.f29249e = executor;
        CredentialProviderPlayServicesImpl.Companion.getClass();
        if (as1.m580a(cancellationSignal)) {
            return;
        }
        Context context = this.f29247c;
        context.getClass();
        ex0 ex0Var = new ex0(false);
        bx0 bx0Var = new bx0(false, null, null, true, null, null, false);
        dx0 dx0Var = new dx0(null, false, null);
        cx0 cx0Var = new cx0(false, null);
        PackageManager packageManager = context.getPackageManager();
        packageManager.getClass();
        int i = packageManager.getPackageInfo("com.google.android.gms", 0).versionCode;
        for (na3 na3Var : ga3Var.f10757a) {
        }
        oz9 oz9VarM5461q = j15.m5461q(context);
        new bx0(false, null, null, true, null, null, false);
        fx0 fx0Var = new fx0(ex0Var, bx0Var, oz9VarM5461q.f26542l, false, 0, dx0Var, cx0Var, false);
        uq8 uq8VarM10788b = uq8.m10788b();
        uq8VarM10788b.f36030a = new kt2[]{new kt2(8L, "auth_api_credentials_begin_sign_in")};
        uq8VarM10788b.f36033d = new jl9(oz9VarM5461q, fx0Var);
        uq8VarM10788b.f36031b = false;
        uq8VarM10788b.f36032c = (char) 1553;
        z3a z3aVarM2330b = oz9VarM5461q.m2330b(0, uq8VarM10788b.m10789a());
        C0161e9 c0161e9 = new C0161e9((Object) new C0483n(cancellationSignal, this, (byte) 22), (byte) 4);
        cv7 cv7Var = wq8.f39155a;
        z3aVarM2330b.m12875c(cv7Var, c0161e9);
        z3aVarM2330b.m12874b(cv7Var, new rg1(this, cancellationSignal, (byte) 1));
    }
}
