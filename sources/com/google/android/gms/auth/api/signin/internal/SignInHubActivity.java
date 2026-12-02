package com.google.android.gms.auth.api.signin.internal;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.Looper;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MenuItem;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.auth.api.signin.SignInAccount;
import com.google.android.gms.auth.api.signin.internal.SignInHubActivity;
import com.google.android.gms.common.api.Status;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.reflect.Modifier;
import java.util.Set;
import p000.b0a;
import p000.ct7;
import p000.d65;
import p000.dg1;
import p000.dn4;
import p000.eg1;
import p000.en1;
import p000.en4;
import p000.ep3;
import p000.fr2;
import p000.hh8;
import p000.hy9;
import p000.j15;
import p000.j23;
import p000.jf8;
import p000.kg1;
import p000.l23;
import p000.m23;
import p000.mn4;
import p000.qn4;
import p000.sr4;
import p000.sz9;
import p000.tr4;
import p000.ul1;
import p000.w23;
import p000.xa1;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public class SignInHubActivity extends kg1 {

    /* JADX INFO: renamed from: M */
    public static boolean f4771M = false;

    /* JADX INFO: renamed from: E */
    public boolean f4774E;

    /* JADX INFO: renamed from: F */
    public boolean f4775F;

    /* JADX INFO: renamed from: H */
    public boolean f4777H;

    /* JADX INFO: renamed from: I */
    public SignInConfiguration f4778I;

    /* JADX INFO: renamed from: J */
    public boolean f4779J;

    /* JADX INFO: renamed from: K */
    public int f4780K;

    /* JADX INFO: renamed from: L */
    public Intent f4781L;

    /* JADX INFO: renamed from: C */
    public final b0a f4772C = new b0a(new l23(this));

    /* JADX INFO: renamed from: D */
    public final qn4 f4773D = new qn4(this, true);

    /* JADX INFO: renamed from: G */
    public boolean f4776G = true;

    public SignInHubActivity() {
        final byte b = 1;
        ((ep3) this.f17804l.f6938k).m3109W("android:support:lifecycle", new dg1(this, (byte) 2));
        final byte b2 = 0;
        this.f17810r.add(new ul1(this) { // from class: k23

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ SignInHubActivity f17173b;

            {
                this.f17173b = this;
            }

            @Override // p000.ul1
            public final void accept(Object obj) {
                byte b3 = b2;
                SignInHubActivity signInHubActivity = this.f17173b;
                switch (b3) {
                    case 0:
                        signInHubActivity.f4772C.m813v();
                        break;
                    default:
                        signInHubActivity.f4772C.m813v();
                        break;
                }
            }
        });
        this.f17812t.add(new ul1(this) { // from class: k23

            /* JADX INFO: renamed from: b */
            public final /* synthetic */ SignInHubActivity f17173b;

            {
                this.f17173b = this;
            }

            @Override // p000.ul1
            public final void accept(Object obj) {
                byte b3 = b;
                SignInHubActivity signInHubActivity = this.f17173b;
                switch (b3) {
                    case 0:
                        signInHubActivity.f4772C.m813v();
                        break;
                    default:
                        signInHubActivity.f4772C.m813v();
                        break;
                }
            }
        });
        eg1 eg1Var = new eg1(this, (byte) 1);
        en1 en1Var = this.f17802j;
        en1Var.getClass();
        kg1 kg1Var = en1Var.f8014b;
        if (kg1Var != null) {
            eg1Var.m2892a(kg1Var);
        }
        en1Var.f8013a.add(eg1Var);
        this.f4777H = false;
    }

    /* JADX INFO: renamed from: j */
    public static boolean m1931j(w23 w23Var) {
        boolean zM1931j = false;
        for (j23 j23Var : w23Var.f38005c.m9603K()) {
            if (j23Var != null) {
                l23 l23Var = j23Var.f15565C;
                if ((l23Var == null ? null : l23Var.f18993z) != null) {
                    zM1931j |= m1931j(j23Var.m5489h());
                }
                if (j23Var.f15584V.f29073h.compareTo(en4.f8026l) >= 0) {
                    j23Var.f15584V.m8806g(en4.f8025k);
                    zM1931j = true;
                }
            }
        }
        return zM1931j;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        return true;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:22:0x003c  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // android.app.Activity
    public final void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.dump(str, fileDescriptor, printWriter, strArr);
        if (strArr != null && strArr.length != 0) {
            String str2 = strArr[0];
            switch (str2.hashCode()) {
                case -645125871:
                    if (str2.equals("--translation") && Build.VERSION.SDK_INT >= 31) {
                    }
                    break;
                case 100470631:
                    if (str2.equals("--dump-dumpable")) {
                        if (Build.VERSION.SDK_INT >= 33) {
                        }
                    }
                    break;
                case 472614934:
                    if (str2.equals("--list-dumpables")) {
                        if (Build.VERSION.SDK_INT >= 33) {
                        }
                    }
                    break;
                case 1159329357:
                    if (str2.equals("--contentcapture") && Build.VERSION.SDK_INT >= 29) {
                    }
                    break;
                case 1455016274:
                    if (str2.equals("--autofill")) {
                    }
                    break;
            }
            return;
        }
        printWriter.print(str);
        printWriter.print("Local FragmentActivity ");
        printWriter.print(Integer.toHexString(System.identityHashCode(this)));
        printWriter.println(" State:");
        String str3 = str + "  ";
        printWriter.print(str3);
        printWriter.print("mCreated=");
        printWriter.print(this.f4774E);
        printWriter.print(" mResumed=");
        printWriter.print(this.f4775F);
        printWriter.print(" mStopped=");
        printWriter.print(this.f4776G);
        if (getApplication() != null) {
            d65.m2245l(this).m2255j(str3, printWriter);
        }
        ((l23) this.f4772C.f1944i).f18992y.m11312w(str, fileDescriptor, printWriter, strArr);
    }

    /* JADX INFO: renamed from: k */
    public final void m1932k(Bundle bundle) {
        super.onCreate(bundle);
        this.f4773D.m8803d(dn4.ON_CREATE);
        w23 w23Var = ((l23) this.f4772C.f1944i).f18992y;
        w23Var.f37994H = false;
        w23Var.f37995I = false;
        w23Var.f38001O.f42739g = false;
        w23Var.m11310u(1);
    }

    /* JADX INFO: renamed from: l */
    public final void m1933l() {
        super.onDestroy();
        ((l23) this.f4772C.f1944i).f18992y.m11301l();
        this.f4773D.m8803d(dn4.ON_DESTROY);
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
    /* JADX INFO: renamed from: m */
    public final void m1934m() {
        d65 d65VarM2245l = d65.m2245l(this);
        ct7 ct7Var = new ct7(this, (byte) 28);
        mn4 mn4Var = (mn4) d65VarM2245l.f5580j;
        tr4 tr4Var = (tr4) d65VarM2245l.f5581k;
        boolean z = tr4Var.f34573c;
        jf8 jf8Var = tr4Var.f34572b;
        if (z) {
            fr2.m3619r("Called while creating a loader");
            return;
        }
        if (Looper.getMainLooper() != Looper.myLooper()) {
            fr2.m3619r("initLoader must be called on the main thread");
            return;
        }
        jf8Var.getClass();
        sr4 sr4Var = (sr4) j15.m5455k(jf8Var, 0);
        if (sr4Var == null) {
            try {
                tr4Var.f34573c = true;
                Set set = hy9.f13506b;
                synchronized (set) {
                }
                sz9 sz9Var = new sz9(this, set);
                if (sz9.class.isMemberClass() && !Modifier.isStatic(sz9.class.getModifiers())) {
                    throw new IllegalArgumentException("Object returned from onCreateLoader must not be a non-static inner member class: " + sz9Var);
                }
                sr4 sr4Var2 = new sr4(sz9Var);
                jf8Var.m5693d(0, sr4Var2);
                tr4Var.f34573c = false;
                xa1 xa1Var = new xa1(sr4Var2.f32763l, ct7Var);
                sr4Var2.m3474d(mn4Var, xa1Var);
                xa1 xa1Var2 = sr4Var2.f32765n;
                if (xa1Var2 != null) {
                    sr4Var2.mo3477g(xa1Var2);
                }
                sr4Var2.f32764m = mn4Var;
                sr4Var2.f32765n = xa1Var;
            } catch (Throwable th) {
                tr4Var.f34573c = false;
                throw th;
            }
        } else {
            xa1 xa1Var3 = new xa1(sr4Var.f32763l, ct7Var);
            sr4Var.m3474d(mn4Var, xa1Var3);
            xa1 xa1Var4 = sr4Var.f32765n;
            if (xa1Var4 != null) {
                sr4Var.mo3477g(xa1Var4);
            }
            sr4Var.f32764m = mn4Var;
            sr4Var.f32765n = xa1Var3;
        }
        f4771M = false;
    }

    /* JADX INFO: renamed from: n */
    public final void m1935n(int i) {
        Status status = new Status(i, null, null, null);
        Intent intent = new Intent();
        intent.putExtra("googleSignInStatus", status);
        setResult(0, intent);
        finish();
        f4771M = false;
    }

    @Override // p000.kg1, android.app.Activity
    public final void onActivityResult(int i, int i2, Intent intent) {
        GoogleSignInAccount googleSignInAccount;
        if (this.f4777H) {
            return;
        }
        setResult(0);
        if (i != 40962) {
            return;
        }
        if (intent != null) {
            SignInAccount signInAccount = (SignInAccount) intent.getParcelableExtra("signInAccount");
            if (signInAccount != null && (googleSignInAccount = signInAccount.f4767j) != null) {
                b0a b0aVarM793z = b0a.m793z(this);
                GoogleSignInOptions googleSignInOptions = this.f4778I.f4770j;
                synchronized (b0aVarM793z) {
                    ((hh8) b0aVarM793z.f1944i).m4533c(googleSignInAccount, googleSignInOptions);
                }
                intent.removeExtra("signInAccount");
                intent.putExtra("googleSignInAccount", googleSignInAccount);
                this.f4779J = true;
                this.f4780K = i2;
                this.f4781L = intent;
                m1934m();
                return;
            }
            if (intent.hasExtra("errorCode")) {
                int intExtra = intent.getIntExtra("errorCode", 8);
                if (intExtra == 13) {
                    intExtra = 12501;
                }
                m1935n(intExtra);
                return;
            }
        }
        m1935n(8);
    }

    @Override // p000.kg1, p000.jg1, android.app.Activity
    public final void onCreate(Bundle bundle) {
        m1932k(bundle);
        Intent intent = getIntent();
        String action = intent.getAction();
        if (action == null) {
            Log.e("AuthSignInClient", "Null action");
            m1935n(12500);
            return;
        }
        if (action.equals("com.google.android.gms.auth.NO_IMPL")) {
            Log.e("AuthSignInClient", "Action not implemented");
            m1935n(12500);
            return;
        }
        if (!action.equals("com.google.android.gms.auth.GOOGLE_SIGN_IN") && !action.equals("com.google.android.gms.auth.APPAUTH_SIGN_IN")) {
            Log.e("AuthSignInClient", "Unknown action: ".concat(String.valueOf(intent.getAction())));
            finish();
            return;
        }
        Bundle bundleExtra = intent.getBundleExtra("config");
        if (bundleExtra == null) {
            Log.e("AuthSignInClient", "Activity started with no configuration.");
            setResult(0);
            finish();
            return;
        }
        SignInConfiguration signInConfiguration = (SignInConfiguration) bundleExtra.getParcelable("config");
        if (signInConfiguration == null) {
            Log.e("AuthSignInClient", "Activity started with invalid configuration.");
            setResult(0);
            finish();
            return;
        }
        this.f4778I = signInConfiguration;
        if (bundle != null) {
            boolean z = bundle.getBoolean("signingInGoogleApiClients");
            this.f4779J = z;
            if (z) {
                this.f4780K = bundle.getInt("signInResultCode");
                Intent intent2 = (Intent) bundle.getParcelable("signInResultData");
                if (intent2 != null) {
                    this.f4781L = intent2;
                    m1934m();
                    return;
                } else {
                    Log.e("AuthSignInClient", "Sign in result data cannot be null");
                    setResult(0);
                    finish();
                    return;
                }
            }
            return;
        }
        if (f4771M) {
            setResult(0);
            m1935n(12502);
            return;
        }
        f4771M = true;
        Intent intent3 = new Intent(action);
        if (action.equals("com.google.android.gms.auth.GOOGLE_SIGN_IN")) {
            intent3.setPackage("com.google.android.gms");
        } else {
            intent3.setPackage(getPackageName());
        }
        intent3.putExtra("config", this.f4778I);
        try {
            startActivityForResult(intent3, 40962);
        } catch (ActivityNotFoundException unused) {
            this.f4777H = true;
            Log.w("AuthSignInClient", "Could not launch sign in Intent. Google Play Service is probably being updated...");
            m1935n(17);
        }
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory
    public final View onCreateView(String str, Context context, AttributeSet attributeSet) {
        m23 m23Var = (m23) ((l23) this.f4772C.f1944i).f18992y.f38008f.onCreateView(null, str, context, attributeSet);
        return m23Var == null ? super.onCreateView(str, context, attributeSet) : m23Var;
    }

    @Override // android.app.Activity
    public final void onDestroy() {
        m1933l();
        f4771M = false;
    }

    @Override // p000.kg1, android.app.Activity, android.view.Window.Callback
    public final boolean onMenuItemSelected(int i, MenuItem menuItem) {
        if (super.onMenuItemSelected(i, menuItem)) {
            return true;
        }
        if (i == 6) {
            return ((l23) this.f4772C.f1944i).f18992y.m11299j();
        }
        return false;
    }

    @Override // android.app.Activity
    public final void onPause() {
        super.onPause();
        this.f4775F = false;
        ((l23) this.f4772C.f1944i).f18992y.m11310u(5);
        this.f4773D.m8803d(dn4.ON_PAUSE);
    }

    @Override // android.app.Activity
    public final void onPostResume() {
        super.onPostResume();
        this.f4773D.m8803d(dn4.ON_RESUME);
        w23 w23Var = ((l23) this.f4772C.f1944i).f18992y;
        w23Var.f37994H = false;
        w23Var.f37995I = false;
        w23Var.f38001O.f42739g = false;
        w23Var.m11310u(7);
    }

    @Override // p000.kg1, android.app.Activity
    public final void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        this.f4772C.m813v();
        super.onRequestPermissionsResult(i, strArr, iArr);
    }

    @Override // android.app.Activity
    public final void onResume() {
        b0a b0aVar = this.f4772C;
        b0aVar.m813v();
        super.onResume();
        this.f4775F = true;
        ((l23) b0aVar.f1944i).f18992y.m11265A(true);
    }

    @Override // p000.kg1, p000.jg1, android.app.Activity
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putBoolean("signingInGoogleApiClients", this.f4779J);
        if (this.f4779J) {
            bundle.putInt("signInResultCode", this.f4780K);
            bundle.putParcelable("signInResultData", this.f4781L);
        }
    }

    @Override // android.app.Activity
    public final void onStart() {
        b0a b0aVar = this.f4772C;
        b0aVar.m813v();
        l23 l23Var = (l23) b0aVar.f1944i;
        super.onStart();
        this.f4776G = false;
        if (!this.f4774E) {
            this.f4774E = true;
            w23 w23Var = l23Var.f18992y;
            w23Var.f37994H = false;
            w23Var.f37995I = false;
            w23Var.f38001O.f42739g = false;
            w23Var.m11310u(4);
        }
        l23Var.f18992y.m11265A(true);
        this.f4773D.m8803d(dn4.ON_START);
        w23 w23Var2 = l23Var.f18992y;
        w23Var2.f37994H = false;
        w23Var2.f37995I = false;
        w23Var2.f38001O.f42739g = false;
        w23Var2.m11310u(5);
    }

    @Override // android.app.Activity
    public final void onStateNotSaved() {
        this.f4772C.m813v();
    }

    @Override // android.app.Activity
    public final void onStop() {
        b0a b0aVar;
        super.onStop();
        this.f4776G = true;
        do {
            b0aVar = this.f4772C;
        } while (m1931j(((l23) b0aVar.f1944i).f18992y));
        w23 w23Var = ((l23) b0aVar.f1944i).f18992y;
        w23Var.f37995I = true;
        w23Var.f38001O.f42739g = true;
        w23Var.m11310u(4);
        this.f4773D.m8803d(dn4.ON_STOP);
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory2
    public final View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        m23 m23Var = (m23) ((l23) this.f4772C.f1944i).f18992y.f38008f.onCreateView(view, str, context, attributeSet);
        return m23Var == null ? super.onCreateView(view, str, context, attributeSet) : m23Var;
    }
}
