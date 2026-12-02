package p000;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Base64;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class r2a extends AbstractC0745u1 {
    public static final Parcelable.Creator<r2a> CREATOR = new kz9(26);

    /* JADX INFO: renamed from: i */
    public final boolean f29859i;

    /* JADX INFO: renamed from: j */
    public final q2a f29860j;

    public r2a(boolean z, q2a q2aVar) {
        this.f29859i = z;
        this.f29860j = q2aVar;
    }

    /* JADX INFO: renamed from: b */
    public final JSONObject m9144b() {
        try {
            JSONObject jSONObject = new JSONObject();
            if (this.f29859i) {
                jSONObject.put("enabled", true);
            }
            q2a q2aVar = this.f29860j;
            byte[] bArrM8635k = q2aVar == null ? null : q2aVar.m8635k();
            if (bArrM8635k != null) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("first", Base64.encodeToString(Arrays.copyOf(bArrM8635k, 32), 11));
                if (bArrM8635k.length == 64) {
                    jSONObject2.put("second", Base64.encodeToString(Arrays.copyOfRange(bArrM8635k, 32, 64), 11));
                }
                jSONObject.put("results", jSONObject2);
            }
            return jSONObject;
        } catch (JSONException e) {
            b85.m943m("Error encoding AuthenticationExtensionsPrfOutputs to JSON object", e);
            return null;
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof r2a)) {
            return false;
        }
        r2a r2aVar = (r2a) obj;
        return this.f29859i == r2aVar.f29859i && sd5.m9716B(this.f29860j, r2aVar.f29860j);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{Boolean.valueOf(this.f29859i), this.f29860j});
    }

    public final String toString() {
        return ml1.m7224l("AuthenticationExtensionsPrfOutputs{", m9144b().toString(), "}");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM5849E = jt4.m5849E(parcel, 20293);
        jt4.m5848D(parcel, 1, 4);
        parcel.writeInt(this.f29859i ? 1 : 0);
        q2a q2aVar = this.f29860j;
        jt4.m5876x(parcel, 2, q2aVar == null ? null : q2aVar.m8635k());
        jt4.m5850F(parcel, iM5849E);
    }
}
