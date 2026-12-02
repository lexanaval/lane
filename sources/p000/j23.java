package p000;

import android.app.Application;
import android.content.ComponentCallbacks;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.util.Log;
import android.util.SparseArray;
import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.gms.auth.api.signin.internal.SignInHubActivity;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public abstract class j23 implements ComponentCallbacks, View.OnCreateContextMenuListener, mn4, pk9, qe3, nw7 {

    /* JADX INFO: renamed from: a0 */
    public static final Object f15562a0 = new Object();

    /* JADX INFO: renamed from: A */
    public int f15563A;

    /* JADX INFO: renamed from: B */
    public w23 f15564B;

    /* JADX INFO: renamed from: C */
    public l23 f15565C;

    /* JADX INFO: renamed from: E */
    public j23 f15567E;

    /* JADX INFO: renamed from: F */
    public int f15568F;

    /* JADX INFO: renamed from: G */
    public int f15569G;

    /* JADX INFO: renamed from: H */
    public String f15570H;

    /* JADX INFO: renamed from: I */
    public boolean f15571I;

    /* JADX INFO: renamed from: J */
    public boolean f15572J;

    /* JADX INFO: renamed from: K */
    public boolean f15573K;

    /* JADX INFO: renamed from: M */
    public boolean f15575M;

    /* JADX INFO: renamed from: N */
    public ViewGroup f15576N;

    /* JADX INFO: renamed from: O */
    public boolean f15577O;

    /* JADX INFO: renamed from: Q */
    public i23 f15579Q;

    /* JADX INFO: renamed from: R */
    public boolean f15580R;

    /* JADX INFO: renamed from: S */
    public boolean f15581S;

    /* JADX INFO: renamed from: T */
    public String f15582T;

    /* JADX INFO: renamed from: U */
    public en4 f15583U;

    /* JADX INFO: renamed from: V */
    public qn4 f15584V;

    /* JADX INFO: renamed from: W */
    public final fe5 f15585W;

    /* JADX INFO: renamed from: X */
    public dz3 f15586X;

    /* JADX INFO: renamed from: Y */
    public final ArrayList f15587Y;

    /* JADX INFO: renamed from: Z */
    public final g23 f15588Z;

    /* JADX INFO: renamed from: j */
    public Bundle f15590j;

    /* JADX INFO: renamed from: k */
    public SparseArray f15591k;

    /* JADX INFO: renamed from: l */
    public Bundle f15592l;

    /* JADX INFO: renamed from: n */
    public Bundle f15594n;

    /* JADX INFO: renamed from: o */
    public j23 f15595o;

    /* JADX INFO: renamed from: q */
    public int f15597q;

    /* JADX INFO: renamed from: s */
    public boolean f15599s;

    /* JADX INFO: renamed from: t */
    public boolean f15600t;

    /* JADX INFO: renamed from: u */
    public boolean f15601u;

    /* JADX INFO: renamed from: v */
    public boolean f15602v;

    /* JADX INFO: renamed from: w */
    public boolean f15603w;

    /* JADX INFO: renamed from: x */
    public boolean f15604x;

    /* JADX INFO: renamed from: y */
    public boolean f15605y;

    /* JADX INFO: renamed from: z */
    public boolean f15606z;

    /* JADX INFO: renamed from: i */
    public int f15589i = -1;

    /* JADX INFO: renamed from: m */
    public String f15593m = UUID.randomUUID().toString();

    /* JADX INFO: renamed from: p */
    public String f15596p = null;

    /* JADX INFO: renamed from: r */
    public Boolean f15598r = null;

    /* JADX INFO: renamed from: D */
    public w23 f15566D = new w23();

    /* JADX INFO: renamed from: L */
    public final boolean f15574L = true;

    /* JADX INFO: renamed from: P */
    public boolean f15578P = true;

    public j23() {
        new RunnableC0318ij(this, (byte) 4);
        this.f15583U = en4.f8027m;
        this.f15585W = new fe5();
        this.f15587Y = new ArrayList();
        this.f15588Z = new g23(this);
        m5492k();
    }

    /* JADX INFO: renamed from: a */
    public abstract e65 mo4442a();

    @Override // p000.qe3
    /* JADX INFO: renamed from: c */
    public final yd5 mo1182c() {
        Application application;
        Context applicationContext = m5497y().getApplicationContext();
        while (true) {
            if (!(applicationContext instanceof ContextWrapper)) {
                application = null;
                break;
            }
            if (applicationContext instanceof Application) {
                application = (Application) applicationContext;
                break;
            }
            applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
        }
        if (application == null && w23.m11260J(3)) {
            Log.d("FragmentManager", "Could not find Application instance from Context " + m5497y().getApplicationContext() + ", you will not be able to use AndroidViewModel with the default ViewModelProvider.Factory");
        }
        yd5 yd5Var = new yd5(0);
        LinkedHashMap linkedHashMap = yd5Var.f18503a;
        if (application != null) {
            linkedHashMap.put(jk9.f16379d, application);
        }
        linkedHashMap.put(ds7.f6629k, this);
        linkedHashMap.put(ds7.f6630l, this);
        Bundle bundle = this.f15594n;
        if (bundle != null) {
            linkedHashMap.put(ds7.f6631m, bundle);
        }
        return yd5Var;
    }

    /* JADX INFO: renamed from: d */
    public final i23 m5488d() {
        i23 i23Var = this.f15579Q;
        if (i23Var != null) {
            return i23Var;
        }
        i23 i23Var2 = new i23();
        Object obj = f15562a0;
        i23Var2.f13650f = obj;
        i23Var2.f13651g = obj;
        i23Var2.f13652h = obj;
        i23Var2.f13653i = null;
        this.f15579Q = i23Var2;
        return i23Var2;
    }

    @Override // p000.pk9
    /* JADX INFO: renamed from: e */
    public final ok9 mo1183e() {
        if (this.f15564B == null) {
            fr2.m3619r("Can't access ViewModels from detached fragment");
            return null;
        }
        if (m5490i() == 1) {
            fr2.m3619r("Calling getViewModelStore() before a Fragment reaches onCreate() when using setMaxLifecycle(INITIALIZED) is not supported");
            return null;
        }
        HashMap map = this.f15564B.f38001O.f42736d;
        ok9 ok9Var = (ok9) map.get(this.f15593m);
        if (ok9Var != null) {
            return ok9Var;
        }
        ok9 ok9Var2 = new ok9();
        map.put(this.f15593m, ok9Var2);
        return ok9Var2;
    }

    public final boolean equals(Object obj) {
        return this == obj;
    }

    @Override // p000.nw7
    /* JADX INFO: renamed from: f */
    public final ep3 mo1184f() {
        return (ep3) this.f15586X.f6938k;
    }

    @Override // p000.mn4
    /* JADX INFO: renamed from: g */
    public final qn4 mo1185g() {
        return this.f15584V;
    }

    /* JADX INFO: renamed from: h */
    public final w23 m5489h() {
        if (this.f15565C != null) {
            return this.f15566D;
        }
        bf2.m1139i(this, " has not been attached yet.", "Fragment ");
        return null;
    }

    /* JADX INFO: renamed from: i */
    public final int m5490i() {
        en4 en4Var = this.f15583U;
        return (en4Var == en4.f8024j || this.f15567E == null) ? en4Var.ordinal() : Math.min(en4Var.ordinal(), this.f15567E.m5490i());
    }

    /* JADX INFO: renamed from: j */
    public final w23 m5491j() {
        w23 w23Var = this.f15564B;
        if (w23Var != null) {
            return w23Var;
        }
        bf2.m1139i(this, " not associated with a fragment manager.", "Fragment ");
        return null;
    }

    /* JADX INFO: renamed from: k */
    public final void m5492k() {
        this.f15584V = new qn4(this, true);
        this.f15586X = new dz3(new j45(this, new mw7(this, (byte) 0)));
        ArrayList arrayList = this.f15587Y;
        g23 g23Var = this.f15588Z;
        if (arrayList.contains(g23Var)) {
            return;
        }
        if (this.f15589i < 0) {
            arrayList.add(g23Var);
            return;
        }
        j23 j23Var = g23Var.f10381a;
        j23Var.f15586X.m2709w();
        ds7.m2504w(j23Var);
        Bundle bundle = j23Var.f15590j;
        j23Var.f15586X.m2710x(bundle != null ? bundle.getBundle("registryState") : null);
    }

    /* JADX INFO: renamed from: l */
    public final void m5493l() {
        m5492k();
        this.f15582T = this.f15593m;
        this.f15593m = UUID.randomUUID().toString();
        this.f15599s = false;
        this.f15600t = false;
        this.f15602v = false;
        this.f15603w = false;
        this.f15605y = false;
        this.f15563A = 0;
        this.f15564B = null;
        this.f15566D = new w23();
        this.f15565C = null;
        this.f15568F = 0;
        this.f15569G = 0;
        this.f15570H = null;
        this.f15571I = false;
        this.f15572J = false;
    }

    /* JADX INFO: renamed from: m */
    public final boolean m5494m() {
        if (this.f15571I) {
            return true;
        }
        if (this.f15564B != null) {
            j23 j23Var = this.f15567E;
            if (j23Var == null ? false : j23Var.m5494m()) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: n */
    public final boolean m5495n() {
        return this.f15563A > 0;
    }

    /* JADX INFO: renamed from: o */
    public final void m5496o(int i, int i2, Intent intent) {
        if (w23.m11260J(2)) {
            Log.v("FragmentManager", "Fragment " + this + " received the following in onActivityResult(): requestCode: " + i + " resultCode: " + i2 + " data: " + intent);
        }
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        this.f15575M = true;
    }

    @Override // android.view.View.OnCreateContextMenuListener
    public final void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        l23 l23Var = this.f15565C;
        SignInHubActivity signInHubActivity = l23Var == null ? null : l23Var.f18989v;
        if (signInHubActivity != null) {
            signInHubActivity.onCreateContextMenu(contextMenu, view, contextMenuInfo);
        } else {
            bf2.m1139i(this, " not attached to an activity.", "Fragment ");
        }
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
        this.f15575M = true;
    }

    /* JADX INFO: renamed from: p */
    public void mo4443p(SignInHubActivity signInHubActivity) {
        this.f15575M = true;
        l23 l23Var = this.f15565C;
        if ((l23Var == null ? null : l23Var.f18989v) != null) {
            this.f15575M = true;
        }
    }

    /* JADX INFO: renamed from: q */
    public abstract void mo4444q(Bundle bundle);

    /* JADX INFO: renamed from: r */
    public abstract void mo4445r();

    /* JADX INFO: renamed from: s */
    public abstract void mo4446s();

    /* JADX INFO: renamed from: t */
    public LayoutInflater mo4447t(Bundle bundle) {
        l23 l23Var = this.f15565C;
        if (l23Var == null) {
            fr2.m3619r("onGetLayoutInflater() cannot be executed until the Fragment is attached to the FragmentManager.");
            return null;
        }
        SignInHubActivity signInHubActivity = l23Var.f18993z;
        LayoutInflater layoutInflaterCloneInContext = signInHubActivity.getLayoutInflater().cloneInContext(signInHubActivity);
        layoutInflaterCloneInContext.setFactory2(this.f15566D.f38008f);
        return layoutInflaterCloneInContext;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append(getClass().getSimpleName());
        sb.append("{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("} (");
        sb.append(this.f15593m);
        if (this.f15568F != 0) {
            sb.append(" id=0x");
            sb.append(Integer.toHexString(this.f15568F));
        }
        if (this.f15570H != null) {
            sb.append(" tag=");
            sb.append(this.f15570H);
        }
        sb.append(")");
        return sb.toString();
    }

    /* JADX INFO: renamed from: u */
    public abstract void mo4448u(Bundle bundle);

    /* JADX INFO: renamed from: v */
    public abstract void mo4449v();

    /* JADX INFO: renamed from: w */
    public abstract void mo4450w();

    /* JADX INFO: renamed from: x */
    public void mo4451x(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.f15566D.m11275P();
        this.f15606z = true;
        mo1183e();
    }

    /* JADX INFO: renamed from: y */
    public final Context m5497y() {
        l23 l23Var = this.f15565C;
        SignInHubActivity signInHubActivity = l23Var == null ? null : l23Var.f18990w;
        if (signInHubActivity != null) {
            return signInHubActivity;
        }
        bf2.m1139i(this, " not attached to a context.", "Fragment ");
        return null;
    }

    /* JADX INFO: renamed from: z */
    public final void m5498z(int i, int i2, int i3, int i4) {
        if (this.f15579Q == null && i == 0 && i2 == 0 && i3 == 0 && i4 == 0) {
            return;
        }
        m5488d().f13646b = i;
        m5488d().f13647c = i2;
        m5488d().f13648d = i3;
        m5488d().f13649e = i4;
    }
}
