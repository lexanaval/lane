package p000;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-670ba34b60640566484aad4cdd5d426a4ee646d05bc8a1d3c7352f5264d31066 */
/* JADX INFO: loaded from: classes.dex */
public final class xd0 extends AbstractC0745u1 {
    public static final Parcelable.Creator<xd0> CREATOR = new kz9((byte) 21);

    /* JADX INFO: renamed from: i */
    public final vh9 f40125i;

    /* JADX INFO: renamed from: j */
    public final e2a f40126j;

    /* JADX INFO: renamed from: k */
    public final yd0 f40127k;

    /* JADX INFO: renamed from: l */
    public final r2a f40128l;

    /* JADX INFO: renamed from: m */
    public final String f40129m;

    public xd0(vh9 vh9Var, e2a e2aVar, yd0 yd0Var, r2a r2aVar, String str) {
        this.f40125i = vh9Var;
        this.f40126j = e2aVar;
        this.f40127k = yd0Var;
        this.f40128l = r2aVar;
        this.f40129m = str;
    }

    /* JADX INFO: renamed from: b */
    public final JSONObject m12091b() {
        try {
            JSONObject jSONObject = new JSONObject();
            yd0 yd0Var = this.f40127k;
            if (yd0Var != null) {
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("rk", yd0Var.f41698i);
                    jSONObject.put("credProps", jSONObject2);
                } catch (JSONException e) {
                    throw new RuntimeException("Error encoding AuthenticationExtensionsCredPropsOutputs to JSON object", e);
                }
            }
            vh9 vh9Var = this.f40125i;
            if (vh9Var != null) {
                jSONObject.put("uvm", vh9Var.m11032b());
            }
            r2a r2aVar = this.f40128l;
            if (r2aVar != null) {
                jSONObject.put("prf", r2aVar.m9144b());
            }
            String str = this.f40129m;
            if (str != null) {
                jSONObject.put("txAuthSimple", str);
            }
            return jSONObject;
        } catch (JSONException e2) {
            b85.m943m("Error encoding AuthenticationExtensionsClientOutputs to JSON object", e2);
            return null;
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof xd0)) {
            return false;
        }
        xd0 xd0Var = (xd0) obj;
        return sd5.m9716B(this.f40125i, xd0Var.f40125i) && sd5.m9716B(this.f40126j, xd0Var.f40126j) && sd5.m9716B(this.f40127k, xd0Var.f40127k) && sd5.m9716B(this.f40128l, xd0Var.f40128l) && sd5.m9716B(this.f40129m, xd0Var.f40129m);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.f40125i, this.f40126j, this.f40127k, this.f40128l, this.f40129m});
    }

    public final String toString() {
        return ml1.m7224l("AuthenticationExtensionsClientOutputs{", m12091b().toString(), "}");
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iM5849E = jt4.m5849E(parcel, 20293);
        jt4.m5877y(parcel, 1, this.f40125i, i);
        jt4.m5877y(parcel, 2, this.f40126j, i);
        jt4.m5877y(parcel, 3, this.f40127k, i);
        jt4.m5877y(parcel, 4, this.f40128l, i);
        jt4.m5878z(parcel, 5, this.f40129m);
        jt4.m5850F(parcel, iM5849E);
    }
}
