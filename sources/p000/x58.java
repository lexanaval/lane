package p000;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class x58 {

    /* JADX INFO: renamed from: b */
    public static final x58 f39774b = new x58(new HashSet());

    /* JADX INFO: renamed from: c */
    public static final String f39775c;

    /* JADX INFO: renamed from: a */
    public final ps3 f39776a;

    static {
        String str = fh9.f9454a;
        f39775c = "0";
    }

    public x58(HashSet hashSet) {
        Object[] array = hashSet.toArray();
        this.f39776a = ps3.m8491k(array.length, array);
    }

    /* JADX INFO: renamed from: b */
    public static x58 m11898b(Bundle bundle) {
        ArrayList parcelableArrayList = bundle.getParcelableArrayList(f39775c);
        if (parcelableArrayList == null) {
            C0863x8.m11952a0("SessionCommands", "Missing commands. Creating an empty SessionCommands");
            return f39774b;
        }
        HashSet hashSet = new HashSet();
        for (int i = 0; i < parcelableArrayList.size(); i++) {
            hashSet.add(w58.m11395a((Bundle) parcelableArrayList.get(i)));
        }
        return new x58(hashSet);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m11899a(int i) {
        du4.m2554n("Use contains(Command) for custom command", i != 0);
        Iterator<E> it = this.f39776a.iterator();
        while (it.hasNext()) {
            if (((w58) it.next()).f38261a == i) {
                return true;
            }
        }
        return false;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof x58) {
            return this.f39776a.equals(((x58) obj).f39776a);
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(this.f39776a);
    }
}
