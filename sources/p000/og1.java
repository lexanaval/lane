package p000;

import android.app.Dialog;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.window.OnBackInvokedDispatcher;
import com.skiy.lane.R;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public class og1 extends Dialog implements mn4, vr5, lj5, nw7 {

    /* JADX INFO: renamed from: i */
    public qn4 f25335i;

    /* JADX INFO: renamed from: j */
    public final dz3 f25336j;

    /* JADX INFO: renamed from: k */
    public final rp8 f25337k;

    /* JADX INFO: renamed from: l */
    public final rp8 f25338l;

    public og1(Context context, int i) {
        super(context, i);
        final byte b = 0;
        this.f25336j = new dz3(new j45(this, new mw7(this, (byte) 0)));
        this.f25337k = new rp8(new w73(this) { // from class: ng1

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ og1 f23779j;

            {
                this.f23779j = this;
            }

            @Override // p000.w73
            /* JADX INFO: renamed from: b */
            public final Object mo240b() {
                byte b2 = b;
                og1 og1Var = this.f23779j;
                switch (b2) {
                    case 0:
                        a92 a92Var = new a92();
                        og1Var.mo6261a().m9621k(a92Var);
                        return a92Var;
                    default:
                        return new ur5(new RunnableC0001a0(og1Var, (byte) 10));
                }
            }
        });
        final byte b2 = 1;
        this.f25338l = new rp8(new w73(this) { // from class: ng1

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ og1 f23779j;

            {
                this.f23779j = this;
            }

            @Override // p000.w73
            /* JADX INFO: renamed from: b */
            public final Object mo240b() {
                byte b3 = b2;
                og1 og1Var = this.f23779j;
                switch (b3) {
                    case 0:
                        a92 a92Var = new a92();
                        og1Var.mo6261a().m9621k(a92Var);
                        return a92Var;
                    default:
                        return new ur5(new RunnableC0001a0(og1Var, (byte) 10));
                }
            }
        });
    }

    /* JADX INFO: renamed from: e */
    public static final void m8010e(og1 og1Var) {
        super.onBackPressed();
    }

    @Override // p000.lj5
    /* JADX INFO: renamed from: a */
    public final s58 mo6261a() {
        return mo6262b().m10791b().f32766c;
    }

    @Override // android.app.Dialog
    public final void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        view.getClass();
        m8012d();
        super.addContentView(view, layoutParams);
    }

    @Override // p000.vr5
    /* JADX INFO: renamed from: b */
    public final ur5 mo6262b() {
        return (ur5) this.f25338l.getValue();
    }

    /* JADX INFO: renamed from: c */
    public final qn4 m8011c() {
        qn4 qn4Var = this.f25335i;
        if (qn4Var != null) {
            return qn4Var;
        }
        qn4 qn4Var2 = new qn4(this, true);
        this.f25335i = qn4Var2;
        return qn4Var2;
    }

    /* JADX INFO: renamed from: d */
    public final void m8012d() {
        Window window = getWindow();
        window.getClass();
        View decorView = window.getDecorView();
        decorView.getClass();
        decorView.setTag(R.id.view_tree_lifecycle_owner, this);
        Window window2 = getWindow();
        window2.getClass();
        View decorView2 = window2.getDecorView();
        decorView2.getClass();
        decorView2.setTag(R.id.view_tree_on_back_pressed_dispatcher_owner, this);
        Window window3 = getWindow();
        window3.getClass();
        View decorView3 = window3.getDecorView();
        decorView3.getClass();
        decorView3.setTag(R.id.view_tree_saved_state_registry_owner, this);
        Window window4 = getWindow();
        window4.getClass();
        View decorView4 = window4.getDecorView();
        decorView4.getClass();
        decorView4.setTag(R.id.view_tree_navigation_event_dispatcher_owner, this);
    }

    @Override // p000.nw7
    /* JADX INFO: renamed from: f */
    public final ep3 mo1184f() {
        return (ep3) this.f25336j.f6938k;
    }

    @Override // p000.mn4
    /* JADX INFO: renamed from: g */
    public final qn4 mo1185g() {
        return m8011c();
    }

    @Override // android.app.Dialog
    public final void onBackPressed() {
        ((a92) this.f25337k.getValue()).m8044a();
    }

    @Override // android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (Build.VERSION.SDK_INT >= 33) {
            ur5 ur5VarMo6262b = mo6262b();
            OnBackInvokedDispatcher onBackInvokedDispatcher = getOnBackInvokedDispatcher();
            onBackInvokedDispatcher.getClass();
            ur5VarMo6262b.m10792c(onBackInvokedDispatcher);
        }
        this.f25336j.m2710x(bundle);
        m8011c().m8803d(dn4.ON_CREATE);
    }

    @Override // android.app.Dialog
    public final Bundle onSaveInstanceState() {
        Bundle bundleOnSaveInstanceState = super.onSaveInstanceState();
        bundleOnSaveInstanceState.getClass();
        this.f25336j.m2711y(bundleOnSaveInstanceState);
        return bundleOnSaveInstanceState;
    }

    @Override // android.app.Dialog
    public final void onStart() {
        super.onStart();
        m8011c().m8803d(dn4.ON_RESUME);
    }

    @Override // android.app.Dialog
    public final void onStop() {
        m8011c().m8803d(dn4.ON_DESTROY);
        this.f25335i = null;
        super.onStop();
    }

    @Override // android.app.Dialog
    public final void setContentView(View view) {
        view.getClass();
        m8012d();
        super.setContentView(view);
    }

    @Override // android.app.Dialog
    public final void setContentView(int i) {
        m8012d();
        super.setContentView(i);
    }

    @Override // android.app.Dialog
    public final void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        view.getClass();
        m8012d();
        super.setContentView(view, layoutParams);
    }
}
