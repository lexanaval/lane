package p000;

import android.os.Bundle;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class xb6 {

    /* JADX INFO: renamed from: b */
    public static final xb6 f40067b = new wb6().m11452b();

    /* JADX INFO: renamed from: c */
    public static final String f40068c;

    /* JADX INFO: renamed from: a */
    public final mw2 f40069a;

    static {
        String str = fh9.f9454a;
        f40068c = "0";
    }

    public xb6(mw2 mw2Var) {
        this.f40069a = mw2Var;
    }

    /* JADX INFO: renamed from: b */
    public static xb6 m12076b(Bundle bundle) {
        ArrayList<Integer> integerArrayList = bundle.getIntegerArrayList(f40068c);
        if (integerArrayList == null) {
            return f40067b;
        }
        wb6 wb6Var = new wb6();
        for (int i = 0; i < integerArrayList.size(); i++) {
            wb6Var.m11451a(integerArrayList.get(i).intValue());
        }
        return wb6Var.m11452b();
    }

    /* JADX INFO: renamed from: a */
    public final boolean m12077a(int i) {
        return this.f40069a.f22858a.get(i);
    }

    /* JADX INFO: renamed from: c */
    public final Bundle m12078c() {
        Bundle bundle = new Bundle();
        ArrayList<Integer> arrayList = new ArrayList<>();
        int i = 0;
        while (true) {
            mw2 mw2Var = this.f40069a;
            if (i >= mw2Var.f22858a.size()) {
                bundle.putIntegerArrayList(f40068c, arrayList);
                return bundle;
            }
            arrayList.add(Integer.valueOf(mw2Var.m7341b(i)));
            i++;
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof xb6) {
            return this.f40069a.equals(((xb6) obj).f40069a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f40069a.f22858a.hashCode();
    }
}
