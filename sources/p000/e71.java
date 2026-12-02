package p000;

import android.animation.ValueAnimator;
import android.os.IBinder;
import android.os.Messenger;
import android.view.View;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class e71 implements Runnable {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f7243i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ Object f7244j;

    /* JADX INFO: renamed from: k */
    public final /* synthetic */ Object f7245k;

    /* JADX INFO: renamed from: l */
    public final /* synthetic */ Object f7246l;

    /* JADX INFO: renamed from: m */
    public final /* synthetic */ Object f7247m;

    public e71(View view, pm9 pm9Var, gm9 gm9Var, ValueAnimator valueAnimator) {
        this.f7243i = (byte) 2;
        this.f7244j = view;
        this.f7245k = pm9Var;
        this.f7246l = gm9Var;
        this.f7247m = valueAnimator;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        byte b = this.f7243i;
        boolean z2 = false;
        Object obj = this.f7247m;
        Object obj2 = this.f7246l;
        Object obj3 = this.f7245k;
        Object obj4 = this.f7244j;
        switch (b) {
            case 0:
                g71 g71Var = (g71) ((vk1) obj).f37208i;
                d95 d95Var = (d95) obj3;
                f71 f71Var = (f71) obj4;
                if (f71Var != null) {
                    g71Var.f10652H = true;
                    f71Var.f8926b.m977c(false);
                    g71Var.f10652H = false;
                }
                if (d95Var.isEnabled() && d95Var.hasSubMenu()) {
                    ((b95) obj2).m990p(d95Var, null, 4);
                    return;
                }
                return;
            case 1:
                String str = (String) obj3;
                b0a b0aVar = (b0a) obj;
                c25 c25Var = (c25) ((p75) b0aVar.f1944i).f26911m.get(((Messenger) ((ct7) obj4).f5083j).getBinder());
                if (c25Var == null) {
                    C0863x8.m11952a0("MBServiceCompat", "removeSubscription for callback that isn't registered id=" + str);
                    return;
                }
                HashMap map = c25Var.f3569f;
                p75 p75Var = (p75) b0aVar.f1944i;
                IBinder iBinder = (IBinder) obj2;
                try {
                    if (iBinder == null) {
                        z = map.remove(str) != null;
                        p75Var.f26912n = null;
                    } else {
                        List list = (List) map.get(str);
                        if (list != null) {
                            Iterator it = list.iterator();
                            while (it.hasNext()) {
                                if (iBinder == ((px5) it.next()).f28103a) {
                                    it.remove();
                                    z2 = true;
                                }
                            }
                            if (list.isEmpty()) {
                                map.remove(str);
                            }
                        }
                        p75Var.f26912n = null;
                        z = z2;
                    }
                    if (z) {
                        return;
                    }
                    C0863x8.m11952a0("MBServiceCompat", "removeSubscription called for " + str + " which is not subscribed");
                    return;
                } catch (Throwable th) {
                    p75Var.f26912n = null;
                    throw th;
                }
            default:
                km9.m6342i((View) obj4, (pm9) obj3, (gm9) obj2);
                ((ValueAnimator) obj).start();
                return;
        }
    }

    public /* synthetic */ e71(Object obj, Object obj2, Object obj3, Object obj4, byte b) {
        this.f7243i = b;
        this.f7247m = obj;
        this.f7244j = obj2;
        this.f7245k = obj3;
        this.f7246l = obj4;
    }
}
