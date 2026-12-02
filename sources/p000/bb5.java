package p000;

import android.os.Build;
import android.view.ContextThemeWrapper;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import com.skiy.lane.R;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class bb5 extends og1 {

    /* JADX INFO: renamed from: m */
    public w73 f2418m;

    /* JADX INFO: renamed from: n */
    public gb5 f2419n;

    /* JADX INFO: renamed from: o */
    public long f2420o;

    /* JADX INFO: renamed from: p */
    public final View f2421p;

    /* JADX INFO: renamed from: q */
    public final ab5 f2422q;

    public bb5(w73 w73Var, gb5 gb5Var, long j, View view, ce4 ce4Var, e42 e42Var, UUID uuid) {
        super(new ContextThemeWrapper(view.getContext(), R.style.EdgeToEdgeFloatingDialogWindowTheme), 0);
        this.f2418m = w73Var;
        this.f2419n = gb5Var;
        this.f2420o = j;
        this.f2421p = view;
        Window window = getWindow();
        if (window == null) {
            fr2.m3619r("Dialog has no window");
            throw null;
        }
        window.requestFeature(1);
        window.setBackgroundDrawableResource(android.R.color.transparent);
        yy4.m12768v(window, false);
        ab5 ab5Var = new ab5(getContext(), window);
        ab5Var.setTag(R.id.compose_view_saveable_id_tag, "Dialog:" + uuid);
        ab5Var.setClipChildren(false);
        ab5Var.setElevation(e42Var.mo859r0(8.0f));
        ab5Var.setOutlineProvider(new q82((byte) 1));
        this.f2422q = ab5Var;
        setContentView(ab5Var);
        ab5Var.setTag(R.id.view_tree_lifecycle_owner, tt4.m10395u(view));
        ab5Var.setTag(R.id.view_tree_view_model_store_owner, qu4.m8955k(view));
        ab5Var.setTag(R.id.view_tree_saved_state_registry_owner, du4.m2563w(view));
        m998h(this.f2418m, this.f2419n, this.f2420o, ce4Var);
    }

    /* JADX INFO: renamed from: h */
    public final void m998h(w73 w73Var, gb5 gb5Var, long j, ce4 ce4Var) {
        int i;
        vz4 ln9Var;
        this.f2418m = w73Var;
        this.f2419n = gb5Var;
        this.f2420o = j;
        l18 l18Var = gb5Var.f10814a;
        ViewGroup.LayoutParams layoutParams = this.f2421p.getRootView().getLayoutParams();
        WindowManager.LayoutParams layoutParams2 = layoutParams instanceof WindowManager.LayoutParams ? (WindowManager.LayoutParams) layoutParams : null;
        boolean z = (layoutParams2 == null || (layoutParams2.flags & 8192) == 0) ? false : true;
        int iOrdinal = l18Var.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                z = true;
            } else {
                if (iOrdinal != 2) {
                    fr2.m3615n();
                    return;
                }
                z = false;
            }
        }
        Window window = getWindow();
        window.getClass();
        window.setFlags(z ? 8192 : -8193, 8192);
        int iOrdinal2 = ce4Var.ordinal();
        if (iOrdinal2 == 0) {
            i = 0;
        } else {
            if (iOrdinal2 != 1) {
                fr2.m3615n();
                return;
            }
            i = 1;
        }
        this.f2422q.setLayoutDirection(i);
        Window window2 = getWindow();
        if (window2 != null) {
            window2.setLayout(-1, -1);
        }
        Window window3 = getWindow();
        if (window3 != null) {
            window3.setSoftInputMode(Build.VERSION.SDK_INT >= 30 ? 48 : 16);
        }
        Window window4 = getWindow();
        window4.getClass();
        Window window5 = getWindow();
        window5.getClass();
        window5.getDecorView();
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 35) {
            ln9Var = new mn9(window4);
        } else {
            ln9Var = i2 >= 30 ? new ln9(window4) : new kn9(window4);
        }
        long j2 = bc1.f2454h;
        ln9Var.mo6357G(!ua9.m10669a(j, j2) && ((double) jo7.m5780C(j)) <= 0.5d);
        ln9Var.mo6356F(!ua9.m10669a(j, j2) && ((double) jo7.m5780C(j)) <= 0.5d);
    }

    @Override // android.app.Dialog
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
        if (zOnTouchEvent) {
            this.f2418m.mo240b();
        }
        return zOnTouchEvent;
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public final void cancel() {
    }
}
