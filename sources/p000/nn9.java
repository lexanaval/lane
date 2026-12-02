package p000;

import android.graphics.Path;
import android.os.Build;
import android.view.View;
import com.skiy.lane.R;
import java.lang.reflect.Field;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class nn9 {

    /* JADX INFO: renamed from: w */
    public static final WeakHashMap f24117w = new WeakHashMap();

    /* JADX INFO: renamed from: a */
    public final C0363jr f24118a;

    /* JADX INFO: renamed from: b */
    public final C0363jr f24119b;

    /* JADX INFO: renamed from: c */
    public final C0363jr f24120c;

    /* JADX INFO: renamed from: d */
    public final C0363jr f24121d;

    /* JADX INFO: renamed from: e */
    public final C0363jr f24122e;

    /* JADX INFO: renamed from: f */
    public final C0363jr f24123f;

    /* JADX INFO: renamed from: g */
    public final C0363jr f24124g;

    /* JADX INFO: renamed from: h */
    public final C0363jr f24125h;

    /* JADX INFO: renamed from: i */
    public final C0363jr f24126i;

    /* JADX INFO: renamed from: j */
    public final bi9 f24127j;

    /* JADX INFO: renamed from: k */
    public final ky5 f24128k;

    /* JADX INFO: renamed from: l */
    public final ac9 f24129l;

    /* JADX INFO: renamed from: m */
    public final bi9 f24130m;

    /* JADX INFO: renamed from: n */
    public final bi9 f24131n;

    /* JADX INFO: renamed from: o */
    public final bi9 f24132o;

    /* JADX INFO: renamed from: p */
    public final bi9 f24133p;

    /* JADX INFO: renamed from: q */
    public final bi9 f24134q;

    /* JADX INFO: renamed from: r */
    public final bi9 f24135r;

    /* JADX INFO: renamed from: s */
    public final bi9 f24136s;

    /* JADX INFO: renamed from: t */
    public final boolean f24137t;

    /* JADX INFO: renamed from: u */
    public int f24138u;

    /* JADX INFO: renamed from: v */
    public final rz3 f24139v;

    public nn9(View view) {
        C0363jr c0363jr = new C0363jr(4, "captionBar");
        this.f24118a = c0363jr;
        C0363jr c0363jr2 = new C0363jr(128, "displayCutout");
        this.f24119b = c0363jr2;
        C0363jr c0363jr3 = new C0363jr(8, "ime");
        this.f24120c = c0363jr3;
        C0363jr c0363jr4 = new C0363jr(32, "mandatorySystemGestures");
        this.f24121d = c0363jr4;
        C0363jr c0363jr5 = new C0363jr(2, "navigationBars");
        this.f24122e = c0363jr5;
        C0363jr c0363jr6 = new C0363jr(1, "statusBars");
        this.f24123f = c0363jr6;
        C0363jr c0363jr7 = new C0363jr(519, "systemBars");
        this.f24124g = c0363jr7;
        C0363jr c0363jr8 = new C0363jr(16, "systemGestures");
        this.f24125h = c0363jr8;
        C0363jr c0363jr9 = new C0363jr(64, "tappableElement");
        this.f24126i = c0363jr9;
        bi9 bi9Var = new bi9(new wz3(0, 0, 0, 0), "waterfall");
        this.f24127j = bi9Var;
        this.f24128k = i15.m4847q(null);
        ac9 ac9Var = new ac9(new ac9(c0363jr7, c0363jr3), c0363jr2);
        this.f24129l = ac9Var;
        new ac9(ac9Var, new ac9(new ac9(new ac9(c0363jr9, c0363jr4), c0363jr8), bi9Var));
        this.f24130m = s05.m9499N(4, "captionBarIgnoringVisibility");
        this.f24131n = s05.m9499N(2, "navigationBarsIgnoringVisibility");
        this.f24132o = s05.m9499N(1, "statusBarsIgnoringVisibility");
        this.f24133p = s05.m9499N(519, "systemBarsIgnoringVisibility");
        this.f24134q = s05.m9499N(64, "tappableElementIgnoringVisibility");
        this.f24135r = new bi9(new wz3(0, 0, 0, 0), "imeAnimationTarget");
        this.f24136s = new bi9(new wz3(0, 0, 0, 0), "imeAnimationSource");
        Object parent = view.getParent();
        View view2 = parent instanceof View ? (View) parent : null;
        Object tag = view2 != null ? view2.getTag(R.id.consume_window_insets_tag) : null;
        Boolean bool = tag instanceof Boolean ? (Boolean) tag : null;
        this.f24137t = bool != null ? bool.booleanValue() : false;
        this.f24139v = new rz3(this);
        Field field = xj9.f40499a;
        jn9 jn9VarM9874a = sj9.m9874a(view);
        if (jn9VarM9874a != null) {
            gn9 gn9Var = jn9VarM9874a.f16496a;
            c0363jr.m5834f(gn9Var.mo1828u(4));
            c0363jr2.m5834f(gn9Var.mo1828u(128));
            c0363jr3.m5834f(gn9Var.mo1828u(8));
            c0363jr4.m5834f(gn9Var.mo1828u(32));
            c0363jr5.m5834f(gn9Var.mo1828u(2));
            c0363jr6.m5834f(gn9Var.mo1828u(1));
            c0363jr7.m5834f(gn9Var.mo1828u(519));
            c0363jr8.m5834f(gn9Var.mo1828u(16));
            c0363jr9.m5834f(gn9Var.mo1828u(64));
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m7676b(nn9 nn9Var, jn9 jn9Var) {
        boolean z = false;
        nn9Var.f24118a.m5835g(jn9Var, 0);
        nn9Var.f24120c.m5835g(jn9Var, 0);
        nn9Var.f24119b.m5835g(jn9Var, 0);
        nn9Var.f24122e.m5835g(jn9Var, 0);
        nn9Var.f24123f.m5835g(jn9Var, 0);
        nn9Var.f24124g.m5835g(jn9Var, 0);
        nn9Var.f24125h.m5835g(jn9Var, 0);
        nn9Var.f24126i.m5835g(jn9Var, 0);
        nn9Var.f24121d.m5835g(jn9Var, 0);
        nn9Var.f24130m.m1187f(k15.m5968y(jn9Var.f16496a.mo1827j(4)));
        nn9Var.f24131n.m1187f(k15.m5968y(jn9Var.f16496a.mo1827j(2)));
        nn9Var.f24132o.m1187f(k15.m5968y(jn9Var.f16496a.mo1827j(1)));
        nn9Var.f24133p.m1187f(k15.m5968y(jn9Var.f16496a.mo1827j(519)));
        nn9Var.f24134q.m1187f(k15.m5968y(jn9Var.f16496a.mo1827j(64)));
        q92 q92VarMo431h = jn9Var.f16496a.mo431h();
        nn9Var.f24127j.m1187f(k15.m5968y(q92VarMo431h != null ? q92VarMo431h.m8687a() : nz3.f24591e));
        C0951zm c0951zm = null;
        if (q92VarMo431h != null) {
            Path pathM3560c = Build.VERSION.SDK_INT >= 31 ? AbstractC0209fk.m3560c(q92VarMo431h.f28538a) : null;
            if (pathM3560c != null) {
                c0951zm = new C0951zm(pathM3560c);
            }
        }
        nn9Var.f24128k.setValue(c0951zm);
        synchronized (sd8.f32154c) {
            ye5 ye5Var = sd8.f32161j.f4177h;
            if (ye5Var != null && ye5Var.m12617h()) {
                z = true;
            }
        }
        if (z) {
            sd8.m9756c();
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m7677a(View view) {
        if (this.f24138u == 0) {
            rz3 rz3Var = this.f24139v;
            rz3Var.f31343l = false;
            rz3Var.f31344m = false;
            rz3Var.f31345n = null;
            Field field = xj9.f40499a;
            rj9.m9303c(view, rz3Var);
            if (view.isAttachedToWindow()) {
                view.requestApplyInsets();
            }
            view.addOnAttachStateChangeListener(rz3Var);
            pm9.m8453a(view, rz3Var);
        }
        this.f24138u++;
    }
}
