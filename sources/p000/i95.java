package p000;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.Display;
import android.view.Gravity;
import android.view.View;
import android.view.WindowManager;
import com.skiy.lane.R;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public class i95 {

    /* JADX INFO: renamed from: a */
    public final Context f14101a;

    /* JADX INFO: renamed from: b */
    public final b95 f14102b;

    /* JADX INFO: renamed from: c */
    public final boolean f14103c;

    /* JADX INFO: renamed from: d */
    public final int f14104d;

    /* JADX INFO: renamed from: e */
    public View f14105e;

    /* JADX INFO: renamed from: g */
    public boolean f14107g;

    /* JADX INFO: renamed from: h */
    public p95 f14108h;

    /* JADX INFO: renamed from: i */
    public g95 f14109i;

    /* JADX INFO: renamed from: j */
    public h95 f14110j;

    /* JADX INFO: renamed from: f */
    public int f14106f = 8388611;

    /* JADX INFO: renamed from: k */
    public final h95 f14111k = new h95(this);

    public i95(Context context, b95 b95Var, View view, boolean z, int i, int i2) {
        this.f14101a = context;
        this.f14102b = b95Var;
        this.f14105e = view;
        this.f14103c = z;
        this.f14104d = i;
    }

    /* JADX INFO: renamed from: a */
    public final g95 m4917a() {
        g95 zf8Var = this.f14109i;
        if (zf8Var == null) {
            Context context = this.f14101a;
            Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
            Point point = new Point();
            defaultDisplay.getRealSize(point);
            int iMin = Math.min(point.x, point.y);
            int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.abc_cascading_menus_min_smallest_width);
            Context context2 = this.f14101a;
            if (iMin >= dimensionPixelSize) {
                zf8Var = new g71(context2, this.f14105e, this.f14104d, this.f14103c);
            } else {
                zf8Var = new zf8(context2, this.f14102b, this.f14105e, this.f14104d, this.f14103c);
            }
            zf8Var.mo3958l(this.f14102b);
            zf8Var.mo3963r(this.f14111k);
            zf8Var.mo3959n(this.f14105e);
            zf8Var.mo3956g(this.f14108h);
            zf8Var.mo3960o(this.f14107g);
            zf8Var.mo3961p(this.f14106f);
            this.f14109i = zf8Var;
        }
        return zf8Var;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m4918b() {
        g95 g95Var = this.f14109i;
        return g95Var != null && g95Var.mo3954d();
    }

    /* JADX INFO: renamed from: c */
    public void mo4919c() {
        this.f14109i = null;
        h95 h95Var = this.f14110j;
        if (h95Var != null) {
            h95Var.onDismiss();
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m4920d(int i, int i2, boolean z, boolean z2) {
        g95 g95VarM4917a = m4917a();
        g95VarM4917a.mo3964s(z2);
        if (z) {
            if ((Gravity.getAbsoluteGravity(this.f14106f, this.f14105e.getLayoutDirection()) & 7) == 5) {
                i -= this.f14105e.getWidth();
            }
            g95VarM4917a.mo3962q(i);
            g95VarM4917a.mo3965t(i2);
            int i3 = (int) ((this.f14101a.getResources().getDisplayMetrics().density * 48.0f) / 2.0f);
            g95VarM4917a.f10730i = new Rect(i - i3, i2 - i3, i + i3, i2 + i3);
        }
        g95VarM4917a.mo3955e();
    }
}
