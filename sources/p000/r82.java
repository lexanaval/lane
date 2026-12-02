package p000;

import android.os.Build;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import com.skiy.lane.R;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class r82 extends og1 {

    /* JADX INFO: renamed from: m */
    public w73 f30119m;

    /* JADX INFO: renamed from: n */
    public o82 f30120n;

    /* JADX INFO: renamed from: o */
    public final View f30121o;

    /* JADX INFO: renamed from: p */
    public final l82 f30122p;

    /* JADX INFO: renamed from: q */
    public boolean f30123q;

    public r82(w73 w73Var, o82 o82Var, View view, ce4 ce4Var, e42 e42Var, UUID uuid) {
        super(new ContextThemeWrapper(view.getContext(), o82Var.f24978e ? R.style.DialogWindowTheme : R.style.FloatingDialogWindowTheme), 0);
        this.f30119m = w73Var;
        this.f30120n = o82Var;
        this.f30121o = view;
        Window window = getWindow();
        if (window == null) {
            fr2.m3619r("Dialog has no window");
            throw null;
        }
        o82 o82Var2 = this.f30120n;
        Window window2 = getWindow();
        if (window2 != null) {
            WindowManager.LayoutParams attributes = window2.getAttributes();
            attributes.type = o82Var2.f24980g;
            window2.setAttributes(attributes);
        }
        window.requestFeature(1);
        window.setBackgroundDrawableResource(android.R.color.transparent);
        yy4.m12768v(window, this.f30120n.f24978e);
        window.setGravity(17);
        if (!this.f30120n.f24978e) {
            window.addFlags(65792);
            WindowManager.LayoutParams attributes2 = window.getAttributes();
            int i = Build.VERSION.SDK_INT;
            if (i >= 28) {
                C0071bu.f3238a.m1319a(attributes2);
            }
            if (i >= 30) {
                C0145du c0145du = C0145du.f6690a;
                c0145du.m2525b(attributes2, 0);
                c0145du.m2526c(attributes2, 0);
            }
            window.setAttributes(attributes2);
        }
        l82 l82Var = new l82(getContext(), window);
        setTitle(this.f30120n.f24979f);
        l82Var.setTag(R.id.compose_view_saveable_id_tag, "Dialog:" + uuid);
        l82Var.setClipChildren(false);
        l82Var.setElevation(e42Var.mo859r0(8.0f));
        l82Var.setOutlineProvider(new q82((byte) 0));
        this.f30122p = l82Var;
        View decorView = window.getDecorView();
        ViewGroup viewGroup = decorView instanceof ViewGroup ? (ViewGroup) decorView : null;
        if (viewGroup != null) {
            m9207h(viewGroup);
        }
        setContentView(l82Var);
        l82Var.setTag(R.id.view_tree_lifecycle_owner, tt4.m10395u(view));
        l82Var.setTag(R.id.view_tree_view_model_store_owner, qu4.m8955k(view));
        l82Var.setTag(R.id.view_tree_saved_state_registry_owner, du4.m2563w(view));
        m9208i(this.f30119m, this.f30120n, ce4Var);
        ur5 ur5VarMo6262b = mo6262b();
        C0690sk c0690sk = new C0690sk(this, (byte) 1);
        ur5VarMo6262b.getClass();
        ur5VarMo6262b.m10790a(new wh0(c0690sk), this);
    }

    /* JADX INFO: renamed from: h */
    public static final void m9207h(ViewGroup viewGroup) {
        viewGroup.setClipChildren(false);
        if (viewGroup instanceof l82) {
            return;
        }
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            ViewGroup viewGroup2 = childAt instanceof ViewGroup ? (ViewGroup) childAt : null;
            if (viewGroup2 != null) {
                m9207h(viewGroup2);
            }
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m9208i(w73 w73Var, o82 o82Var, ce4 ce4Var) {
        int i;
        this.f30119m = w73Var;
        this.f30120n = o82Var;
        l18 l18Var = o82Var.f24976c;
        boolean zM11591c = AbstractC0841wn.m11591c(this.f30121o);
        int iOrdinal = l18Var.ordinal();
        int i2 = 0;
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                zM11591c = true;
            } else {
                if (iOrdinal != 2) {
                    fr2.m3615n();
                    return;
                }
                zM11591c = false;
            }
        }
        Window window = getWindow();
        window.getClass();
        window.setFlags(zM11591c ? 8192 : -8193, 8192);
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
        l82 l82Var = this.f30122p;
        l82Var.setLayoutDirection(i);
        boolean z = o82Var.f24978e;
        boolean z2 = o82Var.f24977d;
        Window window2 = l82Var.f19293r;
        boolean z3 = (l82Var.f19297v && z2 == l82Var.f19295t && z == l82Var.f19296u) ? false : true;
        l82Var.f19295t = z2;
        l82Var.f19296u = z;
        if (z3) {
            WindowManager.LayoutParams attributes = window2.getAttributes();
            int i3 = z2 ? -2 : -1;
            if (i3 != attributes.width || !l82Var.f19297v) {
                window2.setLayout(i3, -2);
                l82Var.f19297v = true;
            }
        }
        setCanceledOnTouchOutside(o82Var.f24975b);
        Window window3 = getWindow();
        if (window3 != null) {
            if (!z) {
                i2 = Build.VERSION.SDK_INT < 31 ? 16 : 48;
            }
            window3.setSoftInputMode(i2);
        }
    }

    @Override // android.app.Dialog, android.view.KeyEvent.Callback
    public final boolean onKeyUp(int i, KeyEvent keyEvent) {
        if (!this.f30120n.f24974a || !keyEvent.isTracking() || keyEvent.isCanceled() || i != 111) {
            return super.onKeyUp(i, keyEvent);
        }
        this.f30119m.mo240b();
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0083  */
    @Override // android.app.Dialog
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked;
        View childAt;
        int iM5435C;
        boolean zOnTouchEvent = super.onTouchEvent(motionEvent);
        if (!this.f30120n.f24975b) {
            actionMasked = motionEvent.getActionMasked();
            if (actionMasked != 0) {
            }
            this.f30123q = false;
            return zOnTouchEvent;
        }
        l82 l82Var = this.f30122p;
        l82Var.getClass();
        if (Math.abs(motionEvent.getX()) <= Float.MAX_VALUE && Math.abs(motionEvent.getY()) <= Float.MAX_VALUE && (childAt = l82Var.getChildAt(0)) != null) {
            int left = childAt.getLeft() + l82Var.getLeft();
            int width = childAt.getWidth() + left;
            int top = childAt.getTop() + l82Var.getTop();
            int height = childAt.getHeight() + top;
            int iM5435C2 = j15.m5435C(motionEvent.getX());
            if (left <= iM5435C2 && iM5435C2 <= width && top <= (iM5435C = j15.m5435C(motionEvent.getY())) && iM5435C <= height) {
                actionMasked = motionEvent.getActionMasked();
                if (actionMasked != 0 || actionMasked == 1 || actionMasked == 3) {
                    this.f30123q = false;
                    return zOnTouchEvent;
                }
            }
        }
        int actionMasked2 = motionEvent.getActionMasked();
        if (actionMasked2 == 0) {
            this.f30123q = true;
            return true;
        }
        if (actionMasked2 != 1) {
            if (actionMasked2 == 3) {
                this.f30123q = false;
                return zOnTouchEvent;
            }
        } else if (this.f30123q) {
            this.f30119m.mo240b();
            this.f30123q = false;
            return true;
        }
        return zOnTouchEvent;
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public final void cancel() {
    }
}
