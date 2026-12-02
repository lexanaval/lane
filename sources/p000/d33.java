package p000;

import android.content.res.Resources;
import android.os.BadParcelableException;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import org.chromium.support_lib_boundary.ProcessGlobalConfigConstants;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class d33 {

    /* JADX INFO: renamed from: a */
    public final ep3 f5425a;

    /* JADX INFO: renamed from: b */
    public final s58 f5426b;

    /* JADX INFO: renamed from: c */
    public final j23 f5427c;

    /* JADX INFO: renamed from: d */
    public boolean f5428d = false;

    /* JADX INFO: renamed from: e */
    public int f5429e = -1;

    public d33(ep3 ep3Var, s58 s58Var, ClassLoader classLoader, q23 q23Var, Bundle bundle) {
        this.f5425a = ep3Var;
        this.f5426b = s58Var;
        c33 c33Var = (c33) bundle.getParcelable("state");
        j23 j23VarM8631a = q23Var.m8631a(c33Var.f3604i);
        j23VarM8631a.f15593m = c33Var.f3605j;
        j23VarM8631a.f15602v = c33Var.f3606k;
        j23VarM8631a.f15604x = c33Var.f3607l;
        j23VarM8631a.f15605y = true;
        j23VarM8631a.f15568F = c33Var.f3608m;
        j23VarM8631a.f15569G = c33Var.f3609n;
        j23VarM8631a.f15570H = c33Var.f3610o;
        j23VarM8631a.f15573K = c33Var.f3611p;
        j23VarM8631a.f15600t = c33Var.f3612q;
        j23VarM8631a.f15572J = c33Var.f3613r;
        j23VarM8631a.f15571I = c33Var.f3614s;
        j23VarM8631a.f15583U = en4.values()[c33Var.f3615t];
        j23VarM8631a.f15596p = c33Var.f3616u;
        j23VarM8631a.f15597q = c33Var.f3617v;
        j23VarM8631a.f15578P = c33Var.f3618w;
        this.f5427c = j23VarM8631a;
        j23VarM8631a.f15590j = bundle;
        Bundle bundle2 = bundle.getBundle("arguments");
        if (bundle2 != null) {
            bundle2.setClassLoader(classLoader);
        }
        w23 w23Var = j23VarM8631a.f15564B;
        if (w23Var != null && (w23Var.f37994H || w23Var.f37995I)) {
            fr2.m3619r("Fragment already added and state has been saved");
            throw null;
        }
        j23VarM8631a.f15594n = bundle2;
        if (w23.m11260J(2)) {
            Log.v("FragmentManager", "Instantiated fragment " + j23VarM8631a);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m2198a() {
        boolean zM11260J = w23.m11260J(3);
        j23 j23Var = this.f5427c;
        if (zM11260J) {
            Log.d("FragmentManager", "moveto ACTIVITY_CREATED: " + j23Var);
        }
        Bundle bundle = j23Var.f15590j;
        if (bundle != null) {
            bundle.getBundle("savedInstanceState");
        }
        j23Var.f15566D.m11275P();
        j23Var.f15589i = 3;
        j23Var.f15575M = false;
        j23Var.f15575M = true;
        if (!j23Var.f15575M) {
            bf2.m1138h(j23Var, " did not call through to super.onActivityCreated()");
            return;
        }
        if (w23.m11260J(3)) {
            Log.d("FragmentManager", "moveto RESTORE_VIEW_STATE: " + j23Var);
        }
        j23Var.f15590j = null;
        w23 w23Var = j23Var.f15566D;
        w23Var.f37994H = false;
        w23Var.f37995I = false;
        w23Var.f38001O.f42739g = false;
        w23Var.m11310u(4);
        this.f5425a.m3131x(j23Var, false);
    }

    /* JADX INFO: renamed from: b */
    public final void m2199b() {
        d33 d33Var;
        boolean zM11260J = w23.m11260J(3);
        j23 j23Var = this.f5427c;
        if (zM11260J) {
            Log.d("FragmentManager", "moveto ATTACHED: " + j23Var);
        }
        j23 j23Var2 = j23Var.f15595o;
        s58 s58Var = this.f5426b;
        if (j23Var2 != null) {
            d33Var = (d33) ((HashMap) s58Var.f31636k).get(j23Var2.f15593m);
            if (d33Var == null) {
                StringBuilder sb = new StringBuilder("Fragment ");
                sb.append(j23Var);
                j23 j23Var3 = j23Var.f15595o;
                sb.append(" declared target fragment ");
                sb.append(j23Var3);
                sb.append(" that does not belong to this FragmentManager!");
                throw new IllegalStateException(sb.toString());
            }
            j23Var.f15596p = j23Var.f15595o.f15593m;
            j23Var.f15595o = null;
        } else {
            String str = j23Var.f15596p;
            if (str != null) {
                d33Var = (d33) ((HashMap) s58Var.f31636k).get(str);
                if (d33Var == null) {
                    StringBuilder sb2 = new StringBuilder("Fragment ");
                    sb2.append(j23Var);
                    sb2.append(" declared target fragment ");
                    fr2.m3619r(ov6.m8187o(sb2, j23Var.f15596p, " that does not belong to this FragmentManager!"));
                    return;
                }
            } else {
                d33Var = null;
            }
        }
        if (d33Var != null) {
            d33Var.m2207j();
        }
        w23 w23Var = j23Var.f15564B;
        j23Var.f15565C = w23Var.f38025w;
        j23Var.f15567E = w23Var.f38027y;
        ep3 ep3Var = this.f5425a;
        ep3Var.m3090D(j23Var, false);
        ArrayList arrayList = j23Var.f15587Y;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            j23 j23Var4 = ((g23) obj).f10381a;
            j23Var4.f15586X.m2709w();
            ds7.m2504w(j23Var4);
            Bundle bundle = j23Var4.f15590j;
            j23Var4.f15586X.m2710x(bundle != null ? bundle.getBundle("registryState") : null);
        }
        arrayList.clear();
        j23Var.f15566D.m11288b(j23Var.f15565C, j23Var.mo4442a(), j23Var);
        j23Var.f15589i = 0;
        j23Var.f15575M = false;
        j23Var.mo4443p(j23Var.f15565C.f18990w);
        if (!j23Var.f15575M) {
            bf2.m1138h(j23Var, " did not call through to super.onAttach()");
            return;
        }
        Iterator it = j23Var.f15564B.f38018p.iterator();
        while (it.hasNext()) {
            ((a33) it.next()).mo91a();
        }
        w23 w23Var2 = j23Var.f15566D;
        w23Var2.f37994H = false;
        w23Var2.f37995I = false;
        w23Var2.f38001O.f42739g = false;
        w23Var2.m11310u(0);
        ep3Var.m3132y(j23Var, false);
    }

    /* JADX INFO: renamed from: c */
    public final int m2200c() {
        j23 j23Var = this.f5427c;
        if (j23Var.f15564B == null) {
            return j23Var.f15589i;
        }
        int iMin = this.f5429e;
        int iOrdinal = j23Var.f15583U.ordinal();
        if (iOrdinal == 1) {
            iMin = Math.min(iMin, 0);
        } else if (iOrdinal == 2) {
            iMin = Math.min(iMin, 1);
        } else if (iOrdinal == 3) {
            iMin = Math.min(iMin, 5);
        } else if (iOrdinal != 4) {
            iMin = Math.min(iMin, -1);
        }
        if (j23Var.f15602v) {
            boolean z = j23Var.f15603w;
            int i = this.f5429e;
            if (z) {
                iMin = Math.max(i, 2);
            } else {
                iMin = i < 4 ? Math.min(iMin, j23Var.f15589i) : Math.min(iMin, 1);
            }
        }
        if (j23Var.f15604x && j23Var.f15576N == null) {
            iMin = Math.min(iMin, 4);
        }
        if (!j23Var.f15599s) {
            iMin = Math.min(iMin, 1);
        }
        ViewGroup viewGroup = j23Var.f15576N;
        if (viewGroup != null) {
            l22 l22VarM6499c = l22.m6499c(viewGroup, j23Var.m5491j());
            Iterator it = l22VarM6499c.f18985b.iterator();
            if (it.hasNext()) {
                throw null;
            }
            Iterator it2 = l22VarM6499c.f18986c.iterator();
            if (it2.hasNext()) {
                throw null;
            }
        }
        if (j23Var.f15600t) {
            iMin = j23Var.m5495n() ? Math.min(iMin, 1) : Math.min(iMin, -1);
        }
        if (j23Var.f15577O && j23Var.f15589i < 5) {
            iMin = Math.min(iMin, 4);
        }
        if (j23Var.f15601u) {
            iMin = Math.max(iMin, 3);
        }
        if (w23.m11260J(2)) {
            Log.v("FragmentManager", "computeExpectedState() of " + iMin + " for " + j23Var);
        }
        return iMin;
    }

    /* JADX INFO: renamed from: d */
    public final void m2201d() {
        Bundle bundle;
        boolean zM11260J = w23.m11260J(3);
        j23 j23Var = this.f5427c;
        if (zM11260J) {
            Log.d("FragmentManager", "moveto CREATED: " + j23Var);
        }
        Bundle bundle2 = j23Var.f15590j;
        Bundle bundle3 = bundle2 != null ? bundle2.getBundle("savedInstanceState") : null;
        if (j23Var.f15581S) {
            j23Var.f15589i = 1;
            Bundle bundle4 = j23Var.f15590j;
            if (bundle4 == null || (bundle = bundle4.getBundle("childFragmentManager")) == null) {
                return;
            }
            j23Var.f15566D.m11280U(bundle);
            w23 w23Var = j23Var.f15566D;
            w23Var.f37994H = false;
            w23Var.f37995I = false;
            w23Var.f38001O.f42739g = false;
            w23Var.m11310u(1);
            return;
        }
        ep3 ep3Var = this.f5425a;
        ep3Var.m3091E(j23Var, false);
        j23Var.f15566D.m11275P();
        j23Var.f15589i = 1;
        j23Var.f15575M = false;
        j23Var.f15584V.m8800a(new h23());
        j23Var.mo4444q(bundle3);
        j23Var.f15581S = true;
        if (!j23Var.f15575M) {
            bf2.m1138h(j23Var, " did not call through to super.onCreate()");
        } else {
            j23Var.f15584V.m8803d(dn4.ON_CREATE);
            ep3Var.m3133z(j23Var, false);
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m2202e() {
        String resourceName;
        j23 j23Var = this.f5427c;
        if (j23Var.f15602v) {
            return;
        }
        if (w23.m11260J(3)) {
            Log.d("FragmentManager", "moveto CREATE_VIEW: " + j23Var);
        }
        Bundle bundle = j23Var.f15590j;
        ViewGroup viewGroup = null;
        Bundle bundle2 = bundle != null ? bundle.getBundle("savedInstanceState") : null;
        LayoutInflater layoutInflaterMo4447t = j23Var.mo4447t(bundle2);
        ViewGroup viewGroup2 = j23Var.f15576N;
        if (viewGroup2 != null) {
            viewGroup = viewGroup2;
        } else {
            int i = j23Var.f15569G;
            if (i != 0) {
                if (i == -1) {
                    b85.m952v(j23Var, " for a container view with no id", "Cannot create fragment ");
                    return;
                }
                viewGroup = (ViewGroup) j23Var.f15564B.f38026x.mo2802I(i);
                if (viewGroup == null) {
                    if (!j23Var.f15605y && !j23Var.f15604x) {
                        try {
                            resourceName = j23Var.m5497y().getResources().getResourceName(j23Var.f15569G);
                        } catch (Resources.NotFoundException unused) {
                            resourceName = "unknown";
                        }
                        throw new IllegalArgumentException("No view found for id 0x" + Integer.toHexString(j23Var.f15569G) + " (" + resourceName + ") for fragment " + j23Var);
                    }
                } else if (!(viewGroup instanceof m23)) {
                    e33 e33Var = f33.f8776a;
                    f33.m3298b(new b33(j23Var, "Attempting to add fragment " + j23Var + " to container " + viewGroup + " which is not a FragmentContainerView"));
                    f33.m3297a(j23Var).getClass();
                }
            }
        }
        j23Var.f15576N = viewGroup;
        j23Var.mo4451x(layoutInflaterMo4447t, viewGroup, bundle2);
        j23Var.f15589i = 2;
    }

    /* JADX INFO: renamed from: f */
    public final void m2203f() {
        j23 j23VarM9595C;
        boolean zM11260J = w23.m11260J(3);
        j23 j23Var = this.f5427c;
        if (zM11260J) {
            Log.d("FragmentManager", "movefrom CREATED: " + j23Var);
        }
        int i = 0;
        boolean z = j23Var.f15600t && !j23Var.m5495n();
        s58 s58Var = this.f5426b;
        if (z) {
            s58Var.m9615Y(j23Var.f15593m, null);
        } else {
            z23 z23Var = (z23) s58Var.f31638m;
            if (!((z23Var.f42734b.containsKey(j23Var.f15593m) && z23Var.f42737e) ? z23Var.f42738f : true)) {
                String str = j23Var.f15596p;
                if (str != null && (j23VarM9595C = s58Var.m9595C(str)) != null && j23VarM9595C.f15573K) {
                    j23Var.f15595o = j23VarM9595C;
                }
                j23Var.f15589i = 0;
                return;
            }
        }
        l23 l23Var = j23Var.f15565C;
        boolean z2 = l23Var != null ? ((z23) s58Var.f31638m).f42738f : !l23Var.f18990w.isChangingConfigurations();
        if (z || z2) {
            ((z23) s58Var.f31638m).m12863t(j23Var, false);
        }
        j23Var.f15566D.m11301l();
        j23Var.f15584V.m8803d(dn4.ON_DESTROY);
        j23Var.f15589i = 0;
        j23Var.f15575M = false;
        j23Var.f15581S = false;
        j23Var.f15575M = true;
        if (!j23Var.f15575M) {
            bf2.m1138h(j23Var, " did not call through to super.onDestroy()");
            return;
        }
        this.f5425a.m3087A(j23Var, false);
        ArrayList arrayListM9601I = s58Var.m9601I();
        int size = arrayListM9601I.size();
        while (i < size) {
            Object obj = arrayListM9601I.get(i);
            i++;
            d33 d33Var = (d33) obj;
            if (d33Var != null) {
                j23 j23Var2 = d33Var.f5427c;
                if (j23Var.f15593m.equals(j23Var2.f15596p)) {
                    j23Var2.f15595o = j23Var;
                    j23Var2.f15596p = null;
                }
            }
        }
        String str2 = j23Var.f15596p;
        if (str2 != null) {
            j23Var.f15595o = s58Var.m9595C(str2);
        }
        s58Var.m9609R(this);
    }

    /* JADX INFO: renamed from: g */
    public final void m2204g() {
        boolean zM11260J = w23.m11260J(3);
        j23 j23Var = this.f5427c;
        if (zM11260J) {
            Log.d("FragmentManager", "movefrom CREATE_VIEW: " + j23Var);
        }
        j23Var.f15566D.m11310u(1);
        j23Var.f15589i = 1;
        j23Var.f15575M = false;
        j23Var.mo4445r();
        if (!j23Var.f15575M) {
            bf2.m1138h(j23Var, " did not call through to super.onDestroyView()");
            return;
        }
        jf8 jf8Var = ((tr4) d65.m2245l(j23Var).f5581k).f34572b;
        int iM5694e = jf8Var.m5694e();
        for (int i = 0; i < iM5694e; i++) {
            ((sr4) jf8Var.m5695f(i)).m9918i();
        }
        j23Var.f15606z = false;
        this.f5425a.m3096J(j23Var, false);
        j23Var.f15576N = null;
        j23Var.f15585W.m3478h(null);
        j23Var.f15603w = false;
    }

    /* JADX INFO: renamed from: h */
    public final void m2205h() {
        boolean zM11260J = w23.m11260J(3);
        j23 j23Var = this.f5427c;
        if (zM11260J) {
            Log.d("FragmentManager", "movefrom ATTACHED: " + j23Var);
        }
        j23Var.f15589i = -1;
        j23Var.f15575M = false;
        j23Var.mo4446s();
        if (!j23Var.f15575M) {
            bf2.m1138h(j23Var, " did not call through to super.onDetach()");
            return;
        }
        w23 w23Var = j23Var.f15566D;
        if (!w23Var.f37996J) {
            w23Var.m11301l();
            j23Var.f15566D = new w23();
        }
        this.f5425a.m3088B(j23Var, false);
        j23Var.f15589i = -1;
        j23Var.f15565C = null;
        j23Var.f15567E = null;
        j23Var.f15564B = null;
        if (!j23Var.f15600t || j23Var.m5495n()) {
            z23 z23Var = (z23) this.f5426b.f31638m;
            if (!((z23Var.f42734b.containsKey(j23Var.f15593m) && z23Var.f42737e) ? z23Var.f42738f : true)) {
                return;
            }
        }
        if (w23.m11260J(3)) {
            Log.d("FragmentManager", "initState called for fragment: " + j23Var);
        }
        j23Var.m5493l();
    }

    /* JADX INFO: renamed from: i */
    public final void m2206i() {
        j23 j23Var = this.f5427c;
        if (j23Var.f15602v && j23Var.f15603w && !j23Var.f15606z) {
            if (w23.m11260J(3)) {
                Log.d("FragmentManager", "moveto CREATE_VIEW: " + j23Var);
            }
            Bundle bundle = j23Var.f15590j;
            Bundle bundle2 = bundle != null ? bundle.getBundle("savedInstanceState") : null;
            j23Var.mo4451x(j23Var.mo4447t(bundle2), null, bundle2);
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m2207j() {
        s58 s58Var = this.f5426b;
        boolean z = this.f5428d;
        j23 j23Var = this.f5427c;
        if (z) {
            if (w23.m11260J(2)) {
                Log.v("FragmentManager", "Ignoring re-entrant call to moveToExpectedState() for " + j23Var);
                return;
            }
            return;
        }
        try {
            this.f5428d = true;
            boolean z2 = false;
            while (true) {
                int iM2200c = m2200c();
                int i = j23Var.f15589i;
                if (iM2200c == i) {
                    if (!z2 && i == -1 && j23Var.f15600t && !j23Var.m5495n()) {
                        if (w23.m11260J(3)) {
                            Log.d("FragmentManager", "Cleaning up state of never attached fragment: " + j23Var);
                        }
                        ((z23) s58Var.f31638m).m12863t(j23Var, true);
                        s58Var.m9609R(this);
                        if (w23.m11260J(3)) {
                            Log.d("FragmentManager", "initState called for fragment: " + j23Var);
                        }
                        j23Var.m5493l();
                    }
                    if (j23Var.f15580R) {
                        w23 w23Var = j23Var.f15564B;
                        if (w23Var != null && j23Var.f15599s && w23.m11261K(j23Var)) {
                            w23Var.f37993G = true;
                        }
                        j23Var.f15580R = false;
                        j23Var.f15566D.m11304o();
                    }
                    return;
                }
                if (iM2200c <= i) {
                    switch (i - 1) {
                        case ProcessGlobalConfigConstants.UI_THREAD_STARTUP_MODE_DEFAULT /* -1 */:
                            m2205h();
                            break;
                        case 0:
                            m2203f();
                            break;
                        case 1:
                            m2204g();
                            j23Var.f15589i = 1;
                            break;
                        case 2:
                            j23Var.f15603w = false;
                            j23Var.f15589i = 2;
                            break;
                        case 3:
                            if (w23.m11260J(3)) {
                                Log.d("FragmentManager", "movefrom ACTIVITY_CREATED: " + j23Var);
                            }
                            j23Var.f15589i = 3;
                            break;
                        case 4:
                            m2212o();
                            break;
                        case pv6.STRING_FIELD_NUMBER /* 5 */:
                            j23Var.f15589i = 5;
                            break;
                        case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                            m2208k();
                            break;
                    }
                } else {
                    switch (i + 1) {
                        case 0:
                            m2199b();
                            break;
                        case 1:
                            m2201d();
                            break;
                        case 2:
                            m2206i();
                            m2202e();
                            break;
                        case 3:
                            m2198a();
                            break;
                        case 4:
                            j23Var.f15589i = 4;
                            break;
                        case pv6.STRING_FIELD_NUMBER /* 5 */:
                            m2211n();
                            break;
                        case pv6.STRING_SET_FIELD_NUMBER /* 6 */:
                            j23Var.f15589i = 6;
                            break;
                        case pv6.DOUBLE_FIELD_NUMBER /* 7 */:
                            m2210m();
                            break;
                    }
                }
                z2 = true;
            }
        } finally {
            this.f5428d = false;
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m2208k() {
        boolean zM11260J = w23.m11260J(3);
        j23 j23Var = this.f5427c;
        if (zM11260J) {
            Log.d("FragmentManager", "movefrom RESUMED: " + j23Var);
        }
        j23Var.f15566D.m11310u(5);
        j23Var.f15584V.m8803d(dn4.ON_PAUSE);
        j23Var.f15589i = 6;
        j23Var.f15575M = true;
        this.f5425a.m3089C(j23Var, false);
    }

    /* JADX INFO: renamed from: l */
    public final void m2209l(ClassLoader classLoader) {
        j23 j23Var = this.f5427c;
        Bundle bundle = j23Var.f15590j;
        if (bundle != null) {
            bundle.setClassLoader(classLoader);
            if (j23Var.f15590j.getBundle("savedInstanceState") == null) {
                j23Var.f15590j.putBundle("savedInstanceState", new Bundle());
            }
            try {
                j23Var.f15591k = j23Var.f15590j.getSparseParcelableArray("viewState");
                j23Var.f15592l = j23Var.f15590j.getBundle("viewRegistryState");
                c33 c33Var = (c33) j23Var.f15590j.getParcelable("state");
                if (c33Var != null) {
                    j23Var.f15596p = c33Var.f3616u;
                    j23Var.f15597q = c33Var.f3617v;
                    j23Var.f15578P = c33Var.f3618w;
                }
                if (j23Var.f15578P) {
                    return;
                }
                j23Var.f15577O = true;
            } catch (BadParcelableException e) {
                throw new IllegalStateException("Failed to restore view hierarchy state for fragment " + j23Var, e);
            }
        }
    }

    /* JADX INFO: renamed from: m */
    public final void m2210m() {
        boolean zM11260J = w23.m11260J(3);
        j23 j23Var = this.f5427c;
        if (zM11260J) {
            Log.d("FragmentManager", "moveto RESUMED: " + j23Var);
        }
        i23 i23Var = j23Var.f15579Q;
        View view = i23Var == null ? null : i23Var.f13653i;
        if (view != null) {
            for (ViewParent parent = view.getParent(); parent != null; parent = parent.getParent()) {
            }
        }
        j23Var.m5488d().f13653i = null;
        j23Var.f15566D.m11275P();
        j23Var.f15566D.m11265A(true);
        j23Var.f15589i = 7;
        j23Var.f15575M = false;
        j23Var.f15575M = true;
        if (!j23Var.f15575M) {
            bf2.m1138h(j23Var, " did not call through to super.onResume()");
            return;
        }
        j23Var.f15584V.m8803d(dn4.ON_RESUME);
        w23 w23Var = j23Var.f15566D;
        w23Var.f37994H = false;
        w23Var.f37995I = false;
        w23Var.f38001O.f42739g = false;
        w23Var.m11310u(7);
        this.f5425a.m3092F(j23Var, false);
        this.f5426b.m9615Y(j23Var.f15593m, null);
        j23Var.f15590j = null;
        j23Var.f15591k = null;
        j23Var.f15592l = null;
    }

    /* JADX INFO: renamed from: n */
    public final void m2211n() {
        boolean zM11260J = w23.m11260J(3);
        j23 j23Var = this.f5427c;
        if (zM11260J) {
            Log.d("FragmentManager", "moveto STARTED: " + j23Var);
        }
        j23Var.f15566D.m11275P();
        j23Var.f15566D.m11265A(true);
        j23Var.f15589i = 5;
        j23Var.f15575M = false;
        j23Var.mo4449v();
        if (!j23Var.f15575M) {
            bf2.m1138h(j23Var, " did not call through to super.onStart()");
            return;
        }
        j23Var.f15584V.m8803d(dn4.ON_START);
        w23 w23Var = j23Var.f15566D;
        w23Var.f37994H = false;
        w23Var.f37995I = false;
        w23Var.f38001O.f42739g = false;
        w23Var.m11310u(5);
        this.f5425a.m3094H(j23Var, false);
    }

    /* JADX INFO: renamed from: o */
    public final void m2212o() {
        boolean zM11260J = w23.m11260J(3);
        j23 j23Var = this.f5427c;
        if (zM11260J) {
            Log.d("FragmentManager", "movefrom STARTED: " + j23Var);
        }
        w23 w23Var = j23Var.f15566D;
        w23Var.f37995I = true;
        w23Var.f38001O.f42739g = true;
        w23Var.m11310u(4);
        j23Var.f15584V.m8803d(dn4.ON_STOP);
        j23Var.f15589i = 4;
        j23Var.f15575M = false;
        j23Var.mo4450w();
        if (j23Var.f15575M) {
            this.f5425a.m3095I(j23Var, false);
        } else {
            bf2.m1138h(j23Var, " did not call through to super.onStop()");
        }
    }

    public d33(ep3 ep3Var, s58 s58Var, j23 j23Var) {
        this.f5425a = ep3Var;
        this.f5426b = s58Var;
        this.f5427c = j23Var;
    }

    public d33(ep3 ep3Var, s58 s58Var, j23 j23Var, Bundle bundle) {
        this.f5425a = ep3Var;
        this.f5426b = s58Var;
        this.f5427c = j23Var;
        j23Var.f15591k = null;
        j23Var.f15592l = null;
        j23Var.f15563A = 0;
        j23Var.f15603w = false;
        j23Var.f15599s = false;
        j23 j23Var2 = j23Var.f15595o;
        j23Var.f15596p = j23Var2 != null ? j23Var2.f15593m : null;
        j23Var.f15595o = null;
        j23Var.f15590j = bundle;
        j23Var.f15594n = bundle.getBundle("arguments");
    }
}
