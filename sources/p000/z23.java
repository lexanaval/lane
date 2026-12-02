package p000;

import android.util.Log;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class z23 extends gk9 {

    /* JADX INFO: renamed from: h */
    public static final y23 f42733h = new y23((byte) 0);

    /* JADX INFO: renamed from: e */
    public final boolean f42737e;

    /* JADX INFO: renamed from: b */
    public final HashMap f42734b = new HashMap();

    /* JADX INFO: renamed from: c */
    public final HashMap f42735c = new HashMap();

    /* JADX INFO: renamed from: d */
    public final HashMap f42736d = new HashMap();

    /* JADX INFO: renamed from: f */
    public boolean f42738f = false;

    /* JADX INFO: renamed from: g */
    public boolean f42739g = false;

    public z23(boolean z) {
        this.f42737e = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || z23.class != obj.getClass()) {
            return false;
        }
        z23 z23Var = (z23) obj;
        return this.f42734b.equals(z23Var.f42734b) && this.f42735c.equals(z23Var.f42735c) && this.f42736d.equals(z23Var.f42736d);
    }

    public final int hashCode() {
        return this.f42736d.hashCode() + ((this.f42735c.hashCode() + (this.f42734b.hashCode() * 31)) * 31);
    }

    @Override // p000.gk9
    /* JADX INFO: renamed from: s */
    public final void mo319s() {
        if (w23.m11260J(3)) {
            Log.d("FragmentManager", "onCleared called for " + this);
        }
        this.f42738f = true;
    }

    /* JADX INFO: renamed from: t */
    public final void m12863t(j23 j23Var, boolean z) {
        if (w23.m11260J(3)) {
            Log.d("FragmentManager", "Clearing non-config state for " + j23Var);
        }
        m12865v(j23Var.f15593m, z);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("FragmentManagerViewModel{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("} Fragments (");
        Iterator it = this.f42734b.values().iterator();
        while (it.hasNext()) {
            sb.append(it.next());
            if (it.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(") Child Non Config (");
        Iterator it2 = this.f42735c.keySet().iterator();
        while (it2.hasNext()) {
            sb.append((String) it2.next());
            if (it2.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(") ViewModelStores (");
        Iterator it3 = this.f42736d.keySet().iterator();
        while (it3.hasNext()) {
            sb.append((String) it3.next());
            if (it3.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(')');
        return sb.toString();
    }

    /* JADX INFO: renamed from: u */
    public final void m12864u(String str, boolean z) {
        if (w23.m11260J(3)) {
            Log.d("FragmentManager", "Clearing non-config state for saved state of Fragment " + str);
        }
        m12865v(str, z);
    }

    /* JADX INFO: renamed from: v */
    public final void m12865v(String str, boolean z) {
        HashMap map = this.f42735c;
        z23 z23Var = (z23) map.get(str);
        if (z23Var != null) {
            if (z) {
                ArrayList arrayList = new ArrayList();
                arrayList.addAll(z23Var.f42735c.keySet());
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    z23Var.m12864u((String) obj, true);
                }
            }
            z23Var.mo319s();
            map.remove(str);
        }
        HashMap map2 = this.f42736d;
        ok9 ok9Var = (ok9) map2.get(str);
        if (ok9Var != null) {
            ok9Var.m8070a();
            map2.remove(str);
        }
    }

    /* JADX INFO: renamed from: w */
    public final void m12866w(j23 j23Var) {
        if (this.f42739g) {
            if (w23.m11260J(2)) {
                Log.v("FragmentManager", "Ignoring removeRetainedFragment as the state is already saved");
            }
        } else {
            if (this.f42734b.remove(j23Var.f15593m) == null || !w23.m11260J(2)) {
                return;
            }
            Log.v("FragmentManager", "Updating retained Fragments: Removed " + j23Var);
        }
    }
}
