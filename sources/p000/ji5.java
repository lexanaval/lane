package p000;

import java.util.Iterator;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class ji5 extends gk9 {

    /* JADX INFO: renamed from: b */
    public final LinkedHashMap f16275b = new LinkedHashMap();

    @Override // p000.gk9
    /* JADX INFO: renamed from: s */
    public final void mo319s() {
        LinkedHashMap linkedHashMap = this.f16275b;
        Iterator it = linkedHashMap.values().iterator();
        while (it.hasNext()) {
            ((ok9) it.next()).m8070a();
        }
        linkedHashMap.clear();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("NavControllerViewModel{");
        int iIdentityHashCode = System.identityHashCode(this);
        vv6.m11125k(16);
        sb.append(jt4.m5874v(16, ((long) iIdentityHashCode) & 4294967295L));
        sb.append("} ViewModelStores (");
        Iterator it = this.f16275b.keySet().iterator();
        while (it.hasNext()) {
            sb.append((String) it.next());
            if (it.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(')');
        return sb.toString();
    }
}
