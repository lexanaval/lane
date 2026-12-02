package p000;

import android.view.WindowInsets;
import android.view.WindowInsetsAnimation;
import android.view.WindowInsetsAnimation$Callback;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class mm9 extends WindowInsetsAnimation$Callback {

    /* JADX INFO: renamed from: a */
    public final nb1 f22490a;

    /* JADX INFO: renamed from: b */
    public List f22491b;

    /* JADX INFO: renamed from: c */
    public ArrayList f22492c;

    /* JADX INFO: renamed from: d */
    public final HashMap f22493d;

    public mm9(nb1 nb1Var) {
        super(nb1Var.f23494i);
        this.f22493d = new HashMap();
        this.f22490a = nb1Var;
    }

    /* JADX INFO: renamed from: a */
    public final pm9 m7245a(WindowInsetsAnimation windowInsetsAnimation) {
        HashMap map = this.f22493d;
        pm9 pm9Var = (pm9) map.get(windowInsetsAnimation);
        if (pm9Var != null) {
            return pm9Var;
        }
        pm9 pm9Var2 = new pm9(0, null, 0L);
        pm9Var2.f27526a = new nm9(windowInsetsAnimation);
        map.put(windowInsetsAnimation, pm9Var2);
        return pm9Var2;
    }

    public final void onEnd(WindowInsetsAnimation windowInsetsAnimation) {
        this.f22490a.mo7463d(m7245a(windowInsetsAnimation));
        this.f22493d.remove(windowInsetsAnimation);
    }

    public final void onPrepare(WindowInsetsAnimation windowInsetsAnimation) {
        this.f22490a.mo7464e(m7245a(windowInsetsAnimation));
    }

    public final WindowInsets onProgress(WindowInsets windowInsets, List list) {
        ArrayList arrayList = this.f22492c;
        if (arrayList == null) {
            ArrayList arrayList2 = new ArrayList(list.size());
            this.f22492c = arrayList2;
            this.f22491b = Collections.unmodifiableList(arrayList2);
        } else {
            arrayList.clear();
        }
        for (int size = list.size() - 1; size >= 0; size--) {
            WindowInsetsAnimation windowInsetsAnimationM10031j = AbstractC0709t2.m10031j(list.get(size));
            pm9 pm9VarM7245a = m7245a(windowInsetsAnimationM10031j);
            pm9VarM7245a.f27526a.mo7674e(windowInsetsAnimationM10031j.getFraction());
            this.f22492c.add(pm9VarM7245a);
        }
        return this.f22490a.mo1308f(jn9.m5773c(null, windowInsets), this.f22491b).m5774b();
    }

    public final WindowInsetsAnimation.Bounds onStart(WindowInsetsAnimation windowInsetsAnimation, WindowInsetsAnimation.Bounds bounds) {
        gm9 gm9VarMo1309g = this.f22490a.mo1309g(m7245a(windowInsetsAnimation), new gm9(bounds));
        gm9VarMo1309g.getClass();
        AbstractC0709t2.m10035n();
        return AbstractC0709t2.m10029h(((nz3) gm9VarMo1309g.f11497b).m7783d(), ((nz3) gm9VarMo1309g.f11498c).m7783d());
    }
}
