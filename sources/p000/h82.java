package p000;

import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.os.Handler;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import com.google.android.gms.auth.api.signin.internal.SignInHubActivity;
import com.skiy.lane.R;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public class h82 extends j23 implements DialogInterface.OnCancelListener, DialogInterface.OnDismissListener {

    /* JADX INFO: renamed from: b0 */
    public final e82 f12349b0;

    /* JADX INFO: renamed from: c0 */
    public final f82 f12350c0;

    /* JADX INFO: renamed from: d0 */
    public int f12351d0;

    /* JADX INFO: renamed from: e0 */
    public int f12352e0;

    /* JADX INFO: renamed from: f0 */
    public boolean f12353f0;

    /* JADX INFO: renamed from: g0 */
    public boolean f12354g0;

    /* JADX INFO: renamed from: h0 */
    public int f12355h0;

    /* JADX INFO: renamed from: i0 */
    public boolean f12356i0;

    /* JADX INFO: renamed from: j0 */
    public final b0a f12357j0;

    /* JADX INFO: renamed from: k0 */
    public Dialog f12358k0;

    /* JADX INFO: renamed from: l0 */
    public boolean f12359l0;

    /* JADX INFO: renamed from: m0 */
    public boolean f12360m0;

    /* JADX INFO: renamed from: n0 */
    public boolean f12361n0;

    /* JADX INFO: renamed from: o0 */
    public boolean f12362o0;

    public h82() {
        new RunnableC0318ij((Object) this, (byte) 2);
        this.f12349b0 = new e82(this);
        this.f12350c0 = new f82(this);
        this.f12351d0 = 0;
        this.f12352e0 = 0;
        this.f12353f0 = true;
        this.f12354g0 = true;
        this.f12355h0 = -1;
        this.f12357j0 = new b0a(this);
        this.f12362o0 = false;
    }

    /* JADX INFO: renamed from: A */
    public Dialog mo4220A() {
        if (w23.m11260J(3)) {
            Log.d("FragmentManager", "onCreateDialog called for DialogFragment " + this);
        }
        return new og1(m5497y(), this.f12352e0);
    }

    @Override // p000.j23
    /* JADX INFO: renamed from: a */
    public final e65 mo4442a() {
        return new g82(this, new g82(this));
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        if (this.f12359l0) {
            return;
        }
        if (w23.m11260J(3)) {
            Log.d("FragmentManager", "onDismiss called for DialogFragment " + this);
        }
        if (this.f12360m0) {
            return;
        }
        this.f12360m0 = true;
        this.f12361n0 = false;
        Dialog dialog = this.f12358k0;
        if (dialog != null) {
            dialog.setOnDismissListener(null);
            this.f12358k0.dismiss();
        }
        this.f12359l0 = true;
        if (this.f12355h0 >= 0) {
            w23 w23VarM5491j = m5491j();
            int i = this.f12355h0;
            if (i < 0) {
                fr2.m3618q(ov6.m8185m(i, "Bad id: "));
                return;
            } else {
                w23VarM5491j.m11314y(new u23(w23VarM5491j, i), true);
                this.f12355h0 = -1;
                return;
            }
        }
        ei0 ei0Var = new ei0(m5491j());
        ei0Var.f7721o = true;
        w23 w23Var = this.f15564B;
        if (w23Var == null || w23Var == ei0Var.f7723q) {
            ei0Var.m2908b(new g33(3, this));
            ei0Var.m2911e(true, true);
        } else {
            throw new IllegalStateException("Cannot remove Fragment attached to a different FragmentManager. Fragment " + toString() + " is already attached to a FragmentManager.");
        }
    }

    @Override // p000.j23
    /* JADX INFO: renamed from: p */
    public final void mo4443p(SignInHubActivity signInHubActivity) {
        super.mo4443p(signInHubActivity);
        fe5 fe5Var = this.f15585W;
        fe5Var.getClass();
        fe5.m3471a("observeForever");
        b0a b0aVar = this.f12357j0;
        jr4 jr4Var = new jr4(fe5Var, b0aVar);
        lr4 lr4Var = (lr4) fe5Var.f9274b.m647a(b0aVar, jr4Var);
        if (lr4Var instanceof kr4) {
            fr2.m3618q("Cannot add the same observer with different lifecycles");
            return;
        }
        if (lr4Var == null) {
            jr4Var.m6986a(true);
        }
        if (this.f12361n0) {
            return;
        }
        this.f12360m0 = false;
    }

    @Override // p000.j23
    /* JADX INFO: renamed from: q */
    public final void mo4444q(Bundle bundle) {
        Bundle bundle2;
        this.f15575M = true;
        Bundle bundle3 = this.f15590j;
        if (bundle3 != null && (bundle2 = bundle3.getBundle("childFragmentManager")) != null) {
            this.f15566D.m11280U(bundle2);
            w23 w23Var = this.f15566D;
            w23Var.f37994H = false;
            w23Var.f37995I = false;
            w23Var.f38001O.f42739g = false;
            w23Var.m11310u(1);
        }
        w23 w23Var2 = this.f15566D;
        if (w23Var2.f38024v < 1) {
            w23Var2.f37994H = false;
            w23Var2.f37995I = false;
            w23Var2.f38001O.f42739g = false;
            w23Var2.m11310u(1);
        }
        new Handler();
        this.f12354g0 = this.f15569G == 0;
        if (bundle != null) {
            this.f12351d0 = bundle.getInt("android:style", 0);
            this.f12352e0 = bundle.getInt("android:theme", 0);
            this.f12353f0 = bundle.getBoolean("android:cancelable", true);
            this.f12354g0 = bundle.getBoolean("android:showsDialog", this.f12354g0);
            this.f12355h0 = bundle.getInt("android:backStackId", -1);
        }
    }

    @Override // p000.j23
    /* JADX INFO: renamed from: r */
    public final void mo4445r() {
        this.f15575M = true;
        Dialog dialog = this.f12358k0;
        if (dialog != null) {
            this.f12359l0 = true;
            dialog.setOnDismissListener(null);
            this.f12358k0.dismiss();
            if (!this.f12360m0) {
                onDismiss(this.f12358k0);
            }
            this.f12358k0 = null;
            this.f12362o0 = false;
        }
    }

    @Override // p000.j23
    /* JADX INFO: renamed from: s */
    public final void mo4446s() {
        this.f15575M = true;
        if (!this.f12361n0 && !this.f12360m0) {
            this.f12360m0 = true;
        }
        this.f15585W.mo3477g(this.f12357j0);
    }

    @Override // p000.j23
    /* JADX INFO: renamed from: t */
    public final LayoutInflater mo4447t(Bundle bundle) {
        LayoutInflater layoutInflaterMo4447t = super.mo4447t(bundle);
        boolean z = this.f12354g0;
        if (z && !this.f12356i0) {
            if (z && !this.f12362o0) {
                try {
                    this.f12356i0 = true;
                    Dialog dialogMo4220A = mo4220A();
                    this.f12358k0 = dialogMo4220A;
                    if (this.f12354g0) {
                        int i = this.f12351d0;
                        if (i == 1 || i == 2) {
                            dialogMo4220A.requestWindowFeature(1);
                        } else if (i == 3) {
                            Window window = dialogMo4220A.getWindow();
                            if (window != null) {
                                window.addFlags(24);
                            }
                            dialogMo4220A.requestWindowFeature(1);
                        }
                        l23 l23Var = this.f15565C;
                        SignInHubActivity signInHubActivity = l23Var != null ? l23Var.f18990w : null;
                        if (signInHubActivity != null) {
                            this.f12358k0.setOwnerActivity(signInHubActivity);
                        }
                        this.f12358k0.setCancelable(this.f12353f0);
                        this.f12358k0.setOnCancelListener(this.f12349b0);
                        this.f12358k0.setOnDismissListener(this.f12350c0);
                        this.f12362o0 = true;
                    } else {
                        this.f12358k0 = null;
                    }
                    this.f12356i0 = false;
                } catch (Throwable th) {
                    this.f12356i0 = false;
                    throw th;
                }
            }
            if (w23.m11260J(2)) {
                Log.d("FragmentManager", "get layout inflater for DialogFragment " + this + " from dialog context");
            }
            Dialog dialog = this.f12358k0;
            if (dialog != null) {
                return layoutInflaterMo4447t.cloneInContext(dialog.getContext());
            }
        } else if (w23.m11260J(2)) {
            String str = "getting layout inflater for DialogFragment " + this;
            if (!this.f12354g0) {
                Log.d("FragmentManager", "mShowsDialog = false: ".concat(str));
                return layoutInflaterMo4447t;
            }
            Log.d("FragmentManager", "mCreatingDialog = true: ".concat(str));
        }
        return layoutInflaterMo4447t;
    }

    @Override // p000.j23
    /* JADX INFO: renamed from: u */
    public final void mo4448u(Bundle bundle) {
        Dialog dialog = this.f12358k0;
        if (dialog != null) {
            Bundle bundleOnSaveInstanceState = dialog.onSaveInstanceState();
            bundleOnSaveInstanceState.putBoolean("android:dialogShowing", false);
            bundle.putBundle("android:savedDialogState", bundleOnSaveInstanceState);
        }
        int i = this.f12351d0;
        if (i != 0) {
            bundle.putInt("android:style", i);
        }
        int i2 = this.f12352e0;
        if (i2 != 0) {
            bundle.putInt("android:theme", i2);
        }
        boolean z = this.f12353f0;
        if (!z) {
            bundle.putBoolean("android:cancelable", z);
        }
        boolean z2 = this.f12354g0;
        if (!z2) {
            bundle.putBoolean("android:showsDialog", z2);
        }
        int i3 = this.f12355h0;
        if (i3 != -1) {
            bundle.putInt("android:backStackId", i3);
        }
    }

    @Override // p000.j23
    /* JADX INFO: renamed from: v */
    public final void mo4449v() {
        this.f15575M = true;
        Dialog dialog = this.f12358k0;
        if (dialog != null) {
            this.f12359l0 = false;
            dialog.show();
            View decorView = this.f12358k0.getWindow().getDecorView();
            decorView.getClass();
            decorView.setTag(R.id.view_tree_lifecycle_owner, this);
            decorView.setTag(R.id.view_tree_view_model_store_owner, this);
            decorView.setTag(R.id.view_tree_saved_state_registry_owner, this);
        }
    }

    @Override // p000.j23
    /* JADX INFO: renamed from: w */
    public final void mo4450w() {
        this.f15575M = true;
        Dialog dialog = this.f12358k0;
        if (dialog != null) {
            dialog.hide();
        }
    }

    @Override // p000.j23
    /* JADX INFO: renamed from: x */
    public final void mo4451x(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        Bundle bundle2;
        super.mo4451x(layoutInflater, viewGroup, bundle);
        if (this.f12358k0 == null || bundle == null || (bundle2 = bundle.getBundle("android:savedDialogState")) == null) {
            return;
        }
        this.f12358k0.onRestoreInstanceState(bundle2);
    }

    public void onCancel(DialogInterface dialogInterface) {
    }
}
