package p000;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class hm7 extends AbstractC0745u1 {
    public static final Parcelable.Creator<hm7> CREATOR = new b65(17);

    /* JADX INFO: renamed from: i */
    public final Bundle f13016i;

    /* JADX INFO: renamed from: j */
    public n00 f13017j;

    /* JADX INFO: renamed from: k */
    public gm7 f13018k;

    public hm7(Bundle bundle) {
        this.f13016i = bundle;
    }

    /* JADX INFO: renamed from: b */
    public final HashMap m4620b() {
        if (this.f13017j == null) {
            n00 n00Var = new n00(0);
            Bundle bundle = this.f13016i;
            for (String str : bundle.keySet()) {
                Object obj = bundle.get(str);
                if (obj instanceof String) {
                    String str2 = (String) obj;
                    if (!str.startsWith("google.") && !str.startsWith("gcm.") && !str.equals("from") && !str.equals("message_type") && !str.equals("collapse_key")) {
                        n00Var.put(str, str2);
                    }
                }
            }
            this.f13017j = n00Var;
        }
        return new HashMap(this.f13017j);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM5849E = jt4.m5849E(parcel, 20293);
        jt4.m5875w(parcel, 2, this.f13016i);
        jt4.m5850F(parcel, iM5849E);
    }
}
