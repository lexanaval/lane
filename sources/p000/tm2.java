package p000;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class tm2 implements Runnable {

    /* JADX INFO: renamed from: i */
    public final ArrayList f34377i;

    /* JADX INFO: renamed from: j */
    public final byte f34378j;

    /* JADX WARN: Multi-variable type inference failed */
    public tm2(List list, int i, Throwable th) {
        bv4.m1343k(list, "initCallbacks cannot be null");
        this.f34377i = new ArrayList(list);
        this.f34378j = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ArrayList arrayList = this.f34377i;
        int size = arrayList.size();
        int i = 0;
        if (this.f34378j != 1) {
            while (i < size) {
                ((sm2) arrayList.get(i)).mo9904a();
                i++;
            }
        } else {
            while (i < size) {
                ((sm2) arrayList.get(i)).mo1821b();
                i++;
            }
        }
    }
}
