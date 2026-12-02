package p000;

import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class gv2 implements ki0 {

    /* JADX INFO: renamed from: a */
    public static final AtomicReference f11846a = new AtomicReference();

    @Override // p000.ki0
    /* JADX INFO: renamed from: a */
    public final void mo2625a(boolean z) {
        synchronized (iv2.f15251j) {
            ArrayList arrayList = new ArrayList(iv2.f15252k.values());
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                iv2 iv2Var = (iv2) obj;
                if (iv2Var.f15257e.get()) {
                    Log.d("FirebaseApp", "Notifying background state change listeners.");
                    Iterator it = iv2Var.f15261i.iterator();
                    while (it.hasNext()) {
                        iv2 iv2Var2 = ((fv2) it.next()).f10061a;
                        if (!z) {
                            ((s02) iv2Var2.f15260h.get()).m9485b();
                        }
                    }
                }
            }
        }
    }
}
