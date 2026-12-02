package p000;

import android.view.View;
import android.view.ViewTreeObserver;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class d71 implements ViewTreeObserver.OnGlobalLayoutListener {

    /* JADX INFO: renamed from: i */
    public final /* synthetic */ byte f5614i;

    /* JADX INFO: renamed from: j */
    public final /* synthetic */ g95 f5615j;

    public /* synthetic */ d71(g95 g95Var, byte b) {
        this.f5614i = b;
        this.f5615j = g95Var;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        byte b = this.f5614i;
        g95 g95Var = this.f5615j;
        switch (b) {
            case 0:
                g71 g71Var = (g71) g95Var;
                ArrayList arrayList = g71Var.f10659p;
                if (g71Var.mo3954d() && arrayList.size() > 0) {
                    int i = 0;
                    if (!((f71) arrayList.get(0)).f8925a.f27635C) {
                        View view = g71Var.f10666w;
                        if (view != null && view.isShown()) {
                            int size = arrayList.size();
                            while (i < size) {
                                Object obj = arrayList.get(i);
                                i++;
                                ((f71) obj).f8925a.mo3955e();
                            }
                        } else {
                            g71Var.dismiss();
                        }
                    }
                    break;
                }
                break;
            default:
                zf8 zf8Var = (zf8) g95Var;
                m95 m95Var = zf8Var.f43309p;
                if (zf8Var.mo3954d() && !m95Var.f27635C) {
                    View view2 = zf8Var.f43314u;
                    if (view2 != null && view2.isShown()) {
                        m95Var.mo3955e();
                    } else {
                        zf8Var.dismiss();
                    }
                    break;
                }
                break;
        }
    }
}
