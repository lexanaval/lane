package p000;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import org.json.JSONArray;
import org.json.JSONException;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class vh9 extends AbstractC0745u1 {
    public static final Parcelable.Creator<vh9> CREATOR = new kz9(18);

    /* JADX INFO: renamed from: i */
    public final ArrayList f37109i;

    public vh9(ArrayList arrayList) {
        this.f37109i = arrayList;
    }

    /* JADX INFO: renamed from: b */
    public final JSONArray m11032b() {
        try {
            JSONArray jSONArray = new JSONArray();
            ArrayList arrayList = this.f37109i;
            if (arrayList != null) {
                for (int i = 0; i < arrayList.size(); i++) {
                    wh9 wh9Var = (wh9) arrayList.get(i);
                    JSONArray jSONArray2 = new JSONArray();
                    jSONArray2.put((int) wh9Var.f38780k);
                    jSONArray2.put((int) wh9Var.f38779j);
                    jSONArray2.put((int) wh9Var.f38780k);
                    jSONArray.put(i, jSONArray2);
                }
            }
            return jSONArray;
        } catch (JSONException e) {
            b85.m943m("Error encoding UvmEntries to JSON object", e);
            return null;
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof vh9)) {
            return false;
        }
        ArrayList arrayList = ((vh9) obj).f37109i;
        ArrayList arrayList2 = this.f37109i;
        if (arrayList2 == null) {
            return arrayList == null;
        }
        return arrayList != null && arrayList2.containsAll(arrayList) && arrayList.containsAll(arrayList2);
    }

    public final int hashCode() {
        ArrayList arrayList = this.f37109i;
        return Arrays.hashCode(new Object[]{arrayList == null ? null : new HashSet(arrayList)});
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM5849E = jt4.m5849E(parcel, 20293);
        jt4.m5846B(parcel, 1, this.f37109i);
        jt4.m5850F(parcel, iM5849E);
    }
}
